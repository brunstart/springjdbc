package org.example.springjdbc.springdatajdbc;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> ,UserDao {    // <A, B> A를 기준으로 B가 primary key라고 알려줘야함
    User findByName(String name);   // select * from users where name = ?;
    Optional<User> findByEmail(String email);   // select * from users where email = ?;
    Optional<User> findByNameAndEmail(String name, String email);   // select * from users where name = ? and email = ?;
}
