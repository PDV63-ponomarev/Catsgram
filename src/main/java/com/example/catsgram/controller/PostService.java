package com.example.catsgram.controller;

import com.example.catsgram.dao.PostDao;
import com.example.catsgram.exception.IncorrectParameterException;
import com.example.catsgram.exception.InvalidEmailException;
import com.example.catsgram.exception.PostNotFoundException;
import com.example.catsgram.exception.UserNotFoundException;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.Sorts;
import com.example.catsgram.model.User;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.Logger;

@Service
public class PostService {
    private final PostDao postDao;
    private final UserService userService;

    public PostService(PostDao postDao, UserService userService) {
        this.postDao = postDao;
        this.userService = userService;
    }

    public Collection<Post> findPostsByUser(String userId){
        User user = userService.findUserById(userId)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с идентификатором не найден"));

        return postDao.findPostByUser(user);
    }

    public Collection<Post> findPostsByUser(String authorId, Integer size, String sort) {
        return findPostsByUser(authorId)
                .stream()
                .sorted((p0, p1) -> {
                    int comp = p0.getCreationDate().compareTo(p1.getCreationDate());
                    if (sort.equals("desc")) {
                        comp = -1 * comp; //обратный порядок сортировки
                    }
                    return comp;
                })
                .limit(size)
                .collect(Collectors.toList());
    }
}
