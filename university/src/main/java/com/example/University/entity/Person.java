package com.example.University.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Person {
    private Integer id;
    private String name ;
    private String surname;
    private Long idnp;

    public Person() {
    }

}