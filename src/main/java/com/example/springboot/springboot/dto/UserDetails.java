package com.example.springboot.springboot.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDetails {
    private String firstName;
    private String middleName;
    private String lastName;
    private Integer age;
    private String phoneNumber;
    private String username;
}
