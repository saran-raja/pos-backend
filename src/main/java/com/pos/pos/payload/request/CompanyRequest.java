package com.pos.pos.payload.request;

import com.pos.pos.domain.Communication;
import com.pos.pos.dto.CommunicationDTO;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyRequest {

    private String companyName;
    private CommunicationDTO communication;

}
