package com.rodiugurlu.newbackend.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateDto extends BaseEntityDto {
    private String username;
    private String name;
    private String surname;
    private boolean isMarried;

}
