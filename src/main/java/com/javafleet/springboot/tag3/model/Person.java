package com.javafleet.springboot.tag3.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Person Model-Klasse
 * Repräsentiert eine Person mit ID, Vorname, Nachname und E-Mail
 * 
 * @author Java Fleet Systems - Elyndra Valen
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    
}
