package com.cw.web_;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberDTO {
    //결과에서 뭐 쓸지 or 걍 DB봐라 좀
    private int no;
    private String name;
    private int age;


}
