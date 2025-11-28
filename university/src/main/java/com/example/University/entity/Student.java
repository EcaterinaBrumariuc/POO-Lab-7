package com.example.University.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Student extends Person {
    private Integer year;
    private String faculty ;

    public Student() {
        super();
    }

}