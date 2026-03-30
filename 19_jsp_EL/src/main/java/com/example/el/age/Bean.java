package com.example.el.age;

import lombok.*;

@NoArgsConstructor // 기본 생성자
@AllArgsConstructor   // 오버로딩 생성자
@Data       // getter, setter 자동 생성자
// lombok을 쓰면 가독성이 좋아지나요? 네!(이건 반쪽짜리 정답이다)
// 오토픽스 관점이 있다는 점을 더 중요하게 생각하고, 가독성은 크게 따지지 않음

public class Bean {

    private String name;
    private int birth;
    private int age;


}
