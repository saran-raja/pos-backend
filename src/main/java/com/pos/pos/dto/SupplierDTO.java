package com.pos.pos.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SupplierDTO {

    private Integer supplierId;
    private UUID guuid ;
    private Long companyId;
    private String name;
    private String contactName;
    private String phone;
    private String email;
    private String address;

}
