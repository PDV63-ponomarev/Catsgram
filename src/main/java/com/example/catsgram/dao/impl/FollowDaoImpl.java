package com.example.catsgram.dao.impl;

import com.example.catsgram.dao.FollowDao;
import com.example.catsgram.dao.PostDao;
import com.example.catsgram.dao.UserDao;
import com.example.catsgram.exception.UserNotFoundException;
import com.example.catsgram.model.Follow;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class FollowDaoImpl implements FollowDao {
    private final JdbcTemplate jdbcTemplate;
    private final UserDao userDao;
    private final PostDao postDao;

    public FollowDaoImpl(JdbcTemplate jdbcTemplate, UserDao userDao, PostDao postDao){
        this.jdbcTemplate=jdbcTemplate;
        this.userDao = userDao;
        this.postDao = postDao;
    }

    @Override
    public List<Post> getFollowFeed(String userId, int max) {

        if (max <= 0) {
            return List.of();
        }

        String sql = "select id_follow_2 from cat_follow where id_follow_1 = ?";
        List<String> authorIds = jdbcTemplate.queryForList(sql, String.class, userId);

        if (authorIds.isEmpty()) {
            return List.of();
        }

        List<Post> posts = new ArrayList<>();
        for (String authorId : authorIds) {
            User author = userDao.findUserById(authorId)
                    .orElseThrow(() -> new UserNotFoundException("Пользователь не найден"));
            posts.addAll(postDao.findPostByUser(author));
        }

        return posts.stream()
                .sorted(Comparator.comparing(Post::getCreationDate).reversed())
                .limit(max)
                .collect(Collectors.toList());
    }

    private Follow makeFollow (ResultSet rs) throws SQLException{
        return new Follow(
                rs.getString("id_follow_1"),
                rs.getString("id_follow_2")
        );
    }
}
