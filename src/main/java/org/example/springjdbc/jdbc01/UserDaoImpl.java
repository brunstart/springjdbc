package org.example.springjdbc.jdbc01;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@RequiredArgsConstructor    // 이걸 쓰면 final이 붙어있는 것들만 주입을 해줌
public class UserDaoImpl implements UserDao {
    private final JdbcTemplate jdbcTemplate;

    // public UserDaoImpl(JdbcTemplate jdbcTemplate) { // 생성자로 DI
    //     this.jdbcTemplate = jdbcTemplate;
    // }

    @Override
    public void insertUser(User user) {
        String sql = "insert into users (name, email) values (?, ?)";
        int count = jdbcTemplate.update(sql, user.getName(), user.getEmail());// ?에 대한 값을 채우면 됨
    }

    @Override
    public List<User> findAllUsers() {
        RowMapper<User> rowMapper = new RowMapper<User>() {

            @Override
            public User mapRow(ResultSet rs, int rowNum) throws SQLException {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                return user;
            }
        };
        // return jdbcTemplate.query("select * from users", new BeanPropertyRowMapper<>(User.class));
        return jdbcTemplate.query("select * from users", rowMapper);
    }

    @Override
    public void updateUser(User user)  {
        String sql = "update users set name=?,email=? where id=?";
        int count = jdbcTemplate.update(sql, user.getName(), user.getEmail(), user.getId());

        if (count == 0) {
            throw new DataAccessException("사용자를 찾을 수 없습니다. "+user.getEmail()){} ;
        }
    }

    @Override
    public void deleteUser(Long id) {
        int count = jdbcTemplate.update("delete from users where id = ?", id);

        if (count == 0) {
            throw new DataAccessException("사용자를 찾을 수 없습니다. "+id){} ;
        }
    }
}
