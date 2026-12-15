package com.example.catsgram.dao.impl;

import com.example.catsgram.dao.PostDao;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collection;

@Component
public class PostDaoImpl implements PostDao {

    private final JdbcTemplate jdbcTemplate;

    public PostDaoImpl(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }

    @Override
    public Collection<Post> findPostByUser(User user) {
        String sql = "select * from cat_post where author_id = ? order by creationDate desc";
        return jdbcTemplate.query(sql, (rs,rowNum) -> makePost(user, rs), user.getId());
    }

    private Post makePost(User user, ResultSet rs) throws SQLException {
        return new Post(
                rs.getInt("id"),
                user,
                rs.getString("description"),
                rs.getString("photoUrl"),
                rs.getObject("creationDate", LocalDate.class)
        );
    }
}
