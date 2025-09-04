package com.rodiugurlu.newbackend.controller;

import com.rodiugurlu.newbackend.dto.BaseEntityDto;
import com.rodiugurlu.newbackend.entity.BaseEntity;
import com.rodiugurlu.newbackend.response.Response;
import org.springframework.web.bind.annotation.*;

@RestController
public interface CrudController<Y extends BaseEntity, T extends BaseEntityDto> {


    @GetMapping("/get-all")
    Response getAll();

    @PutMapping("/update")
    Response update(@RequestBody T t);

    @DeleteMapping("/delete/{id}")
    Response delete(@PathVariable("id") int id);

//    void setEntityValues(Y y, T t);
}
