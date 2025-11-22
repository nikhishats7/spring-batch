package org.example.springbatch.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springbatch.enums.SignupSource;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer2 {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String address;

    private LocalDate dob;
    private Double annualIncome;
    private Boolean active;

    @Enumerated(EnumType.STRING)
    private SignupSource signupSource;
}
