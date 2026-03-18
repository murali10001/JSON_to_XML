package com.start.initial.control;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.start.initial.service.UserService;

@RestController
@RequestMapping("/convert")
public class UserControl {

    private final UserService converter = new UserService();

    @PostMapping("/json-to-jsonx")
    public String convert(@RequestBody String json) throws Exception {
        return converter.convert(json);
    }
}