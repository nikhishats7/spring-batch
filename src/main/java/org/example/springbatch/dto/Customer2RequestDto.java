package org.example.springbatch.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer2RequestDto {
    private String fullName;
    private String contactInfo;
    private String address;
    private String dateOfBirth;
    private String annualIncome;
    private String isActive;
    private String signupSource;
}
