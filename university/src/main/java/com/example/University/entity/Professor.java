package com.example.University.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Professor extends Person {
    private Integer experience;
    private String course ;

    public Professor() {
        super();
    }

}