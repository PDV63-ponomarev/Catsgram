package com.example.catsgram.controller;

import com.example.catsgram.exception.IncorrectParameterException;
import com.example.catsgram.exception.InvalidEmailException;
import com.example.catsgram.exception.PostNotFoundException;
import com.example.catsgram.model.Post;

import com.example.catsgram.model.Sorts;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@RestController
public class PostController {
    private final  PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    public Collection<Post> findAll(@RequestParam String userId){
                return postService.findPostsByUser(userId);
    }

}
