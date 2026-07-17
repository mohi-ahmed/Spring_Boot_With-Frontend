package com.sparktech.springboot;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor //It creates default constractor
@AllArgsConstructor //
public class Contact {
    private String name;
    private String email;
    private String message;
}
