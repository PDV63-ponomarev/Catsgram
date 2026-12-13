package com.example.catsgram.dao.impl;

import com.example.catsgram.dao.UserDao;
import com.example.catsgram.model.User;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.Optional;
import org.slf4j.Logger;

@Component
public class UserDaoImpl implements UserDao {

    private final Logger log = LoggerFactory.getLogger(UserDaoImpl.class);

    private final JdbcTemplate jdbcTemplate;

    public UserDaoImpl(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }

    @Override
    public Optional<User> findUserById(String id) {
        // запрос к бд. Резульатт попка игнорируется
        SqlRowSet userRows = jdbcTemplate.queryForRowSet(
                "select * from cat_user where id = ?"
        );

       if(userRows.next()){
           log.info("Найден пользователь: {} {}",
                   userRows.getString("id"),
                   userRows.getString("login"));
           // будет заполнение данных пользователя
           User user = new User();
           user.setId(id);
           return Optional.of(user);
       }
        else {
            return Optional.empty();
       }
    }
}
