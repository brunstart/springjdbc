package org.example.springjdbc.jdbc01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class JDBCApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(JDBCApplication.class, args);
    }

    // JDBC 코드를 직접 만드는 것이 아니고, SpringJDBC가 제공하는
    // JDBC Template을 이용하면 반복되는 코드는 알아서 만들어 줌

    // 필드 주입을 통해서 JdbcTemplate을 얻어옴
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserDao userDao;

    @Override
    public void run(String... args) throws Exception {

        // userDao.insertUser(new User("park", "park@park.com"));

        List<User> allUsers = userDao.findAllUsers();

        for (User user : allUsers) {
            System.out.println(user);
        }

        System.out.println(allUsers.size());


        // 1. 입력 (insert)
        // String sql = "insert into users (name, email) values (?, ?)";
        // int count = jdbcTemplate.update(sql, "kang", "kang@kang.com");// ?에 대한 값을 채우면 됨
        // System.out.println(count + "건 입력 성공");

        // 2. 조회 (select)
        String selectSql = "select * from users";
        List<User> userList = jdbcTemplate.query(selectSql, new BeanPropertyRowMapper<>(User.class));

        // for (User user : userList) {
        //     System.out.println(user);
        // }


        // 3. 수정 (update)
        // userDao.updateUser(new User(4L, "yang", "yang@yang.com", LocalDateTime.now()));

        // 4. 삭제 (delete)
        // userDao.deleteUser(7L);
    }
}
