package com.rodiugurlu.newbackend.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto extends BaseEntityDto {
    private String name;
    private String surname;

}
