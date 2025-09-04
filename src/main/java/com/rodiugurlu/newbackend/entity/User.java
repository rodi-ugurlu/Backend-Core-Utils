package com.rodiugurlu.newbackend.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User extends BaseEntity{
    private String username;
    private String name;
    private String surname;
    private boolean isMarried;

}
