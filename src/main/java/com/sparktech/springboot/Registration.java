package com.sparktech.springboot;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Registration {
    private String studentName;
    private String StudentId;
    private String password;
}
