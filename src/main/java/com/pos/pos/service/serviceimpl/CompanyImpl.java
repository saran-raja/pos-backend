package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.Communication;
import com.pos.pos.domain.Company;
import com.pos.pos.domain.ProductCategory;
import com.pos.pos.dto.CompanyResponseDTO;
import com.pos.pos.dto.CompanyValidationDTO;
import com.pos.pos.dto.ProductCatogegoryDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.CompanyMapper;
import com.pos.pos.payload.request.CompanyRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CommunicationRepo;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.UserRepository;
import com.pos.pos.service.CompanyService;
import com.pos.pos.utility.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CompanyImpl implements CompanyService {
    private final CompanyMapper companyMapper;
    private final CompanyRepo companyRepo;
    private final CommunicationRepo communicationRepo;
    private final UserRepository userRepository;
    private final EmailService emailService;

    @Override
    public CustomResponse<Company> createCompany(CompanyRequest companyRequest) {
        boolean exists = companyRepo.existsBycompanyName(companyRequest.getCompanyName());
        if (exists) {
            return CustomResponse.error("Company with this name already exists", HttpStatus.BAD_REQUEST.toString());
        }

        Company company = CompanyMapper.toEntity(companyRequest);
        Company savedCompany = companyRepo.save(company);
        Communication communication = Communication.builder()
                .company(company)
                .email(companyRequest.getCommunication().getEmail())
                .phoneNumber(companyRequest.getCommunication().getPhoneNumber())
                .website(companyRequest.getCommunication().getWebsite())
                .build();
        communicationRepo.save(communication);
        emailService.sendWelcomeEmail(
                communication.getEmail(),
                company.getCompanyName(),
                company.getCompanyCode()
        );
        return CustomResponse.success("Company created successfully", savedCompany);
    }

    @Override
    public CustomResponse<List<CompanyResponseDTO>> getAllCompanyDetails() {

        List<Company> companies = companyRepo.findAll();
        List<CompanyResponseDTO> responseList = companies.stream()
                .map(company -> {
                    Communication comm = communicationRepo.findByCompany(company);
                    return companyMapper.toResponse(company, comm);
                })
                .collect(Collectors.toList());

        return CustomResponse.success("Companies fetched successfully", responseList);
    }

    @Override
    public CustomResponse<CompanyValidationDTO> validateCompany(String companyCode) {
        Company company = companyRepo.findByCompanyCode(companyCode)
                .orElseThrow(() -> new BadRequestException("Company not found", "Company not found"));

        boolean rootUserExists = userRepository.existsByCompanyIdAndIsRootUserTrue(company.getId());
        if (rootUserExists) {
            return CustomResponse.error("Root user already exists for this company", HttpStatus.BAD_REQUEST.toString());
        }

        String email = communicationRepo.findByCompanyId(company.getId())
                .map(Communication::getEmail)
                .orElse(null);

        CompanyValidationDTO response = CompanyValidationDTO.builder()
                .companyName(company.getCompanyName())
                .email(email)
                .hasRootUser(rootUserExists ? true : false)
                .isActive(company != null ? true : false)
                .build();

        return CustomResponse.success("Company is valid", response);
    }
}


