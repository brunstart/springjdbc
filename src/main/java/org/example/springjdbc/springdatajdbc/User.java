package org.example.springjdbc.springdatajdbc;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table("users")  // 스프링 데이터를 사용하기 위해 추가해야 하는 어노테이션, users에서 꺼낸 데이터를 User에 넣겠다는 선언
public class User {
    @Id // 키 값 위에 @Id 어노테이션 추가
    private long id;
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
