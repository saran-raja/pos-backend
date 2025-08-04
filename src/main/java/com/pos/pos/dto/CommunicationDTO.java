package com.pos.pos.dto;

import com.pos.pos.domain.Company;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommunicationDTO {

     private String email;

     private String phoneNumber;

     private String website;

}
