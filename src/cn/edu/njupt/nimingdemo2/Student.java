package cn.edu.njupt.nimingdemo2;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    // 姓名
    private String name;
    // 年龄
    private int age;
    // 身高
    private double height;
    // 性别
    private char sex;
}
