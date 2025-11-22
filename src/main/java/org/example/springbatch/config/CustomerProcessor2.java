package org.example.springbatch.config;

import org.example.springbatch.dto.Customer2RequestDto;
import org.example.springbatch.enums.SignupSource;
import org.example.springbatch.model.Customer2;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class CustomerProcessor2 implements ItemProcessor<Customer2RequestDto, Customer2> {
    @Override
    public Customer2 process(Customer2RequestDto item) throws Exception {
        Customer2 customer2 = new Customer2();

        String fullName = item.getFullName();
        if(fullName!=null && fullName.trim().contains(" ")){
            String[] parts = fullName.trim().split(" ",2);
            customer2.setFirstName(parts[0].trim());
            customer2.setLastName(parts[1].trim());
        } else {
            customer2.setFirstName(item.getFullName());
            customer2.setLastName("");
        }

        String[] contact = item.getContactInfo().split("\\|");
        customer2.setPhone(contact[0]);
        customer2.setEmail(contact[1]);

        customer2.setAddress(item.getAddress());

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");//this is the date format in csv
        customer2.setDob(LocalDate.parse(item.getDateOfBirth(), dtf));

        customer2.setAnnualIncome(Double.parseDouble(item.getAnnualIncome()));
        customer2.setActive(item.getIsActive().equalsIgnoreCase("YES"));

        customer2.setSignupSource(SignupSource.valueOf(item.getSignupSource().toUpperCase()));
        return customer2;
    }
}
