package com.example.el.bmi;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BmiFin {
    private String name;
    private double height;
    private double weight;
    private double bmi;
    private String result;

}
