package com.example.catsgram.controller;

import com.example.catsgram.model.Post;
import com.fasterxml.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/feed")
public class PostFeedController {


//  "{\"sort\":\"desc\",\"size\":3,\"friends\":[\"puss@boots.com\",\"cat@dogs.net\",\"caty@catss.net\"]}";

    private final ObjectMapper objectMapper;

    // Внедряем ObjectMapper через конструктор
    public PostFeedController(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }


}