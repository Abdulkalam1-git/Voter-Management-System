package com.springboot.testing.Controller;

import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TestController {



    List<String> list;

             @GetMapping("/getAll")
             public List<String> get() {
                 list = Arrays.asList("sort", "sort1", "sort2");
                 return list;
             }
}
