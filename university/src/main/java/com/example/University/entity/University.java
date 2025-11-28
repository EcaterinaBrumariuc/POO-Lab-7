package com.example.University.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class University {
    private Integer id;
    private String name;
    private String adress;
    private String email;
    private String website;

    public University() {
    }
}