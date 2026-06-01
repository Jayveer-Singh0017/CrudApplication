package com.singh.CrudApp.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentResponse {

    private String rollNo;
    private String name;
    private String section;

}
