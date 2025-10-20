package org.example.springjdbc.springdatajdbc;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserDaoImpl implements UserDao {   // 복잡한 메소드는 UserDao -> UserDaoImpl로 구현하고 간단한건 그냥 쿼리메소드로
    private final JdbcTemplate jdbcTemplate;    // final 키워드, @RequiredArgsConstructor 어노테이션으로 의존성 주입


    // 직접 구현
    @Override
    public Optional<User> abcUser(String email) {
        System.out.println("직접 구현한 부분이 실행됨!");
        // 직접 jdbcTemplate을 이용해서 복잡한 메소드를 직접 구현하고 실행, 결과를 가져옴
        return Optional.empty();
    }


}
