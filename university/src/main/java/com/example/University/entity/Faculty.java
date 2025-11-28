package com.example.University.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Faculty {
    private Integer id;
    private String name ;
    private Integer universityId;

    public Faculty() {
    }

}