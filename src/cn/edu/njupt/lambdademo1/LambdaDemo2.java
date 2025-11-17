package cn.edu.njupt.lambdademo1;

import cn.edu.njupt.nimingdemo2.Student;

import java.util.Arrays;
import java.util.Comparator;

public class LambdaDemo2 {
    public static void main(String[] args) {
        // 给数组排序
        Student[] students = new Student[6];
        students[0] = new Student("小王",35, 190, '男');
        students[1] = new Student("小张",18, 170, '女');
        students[2] = new Student("小李",20, 180, '男');
        students[3] = new Student("小黄",19, 170, '女');
        students[4] = new Student("小林",20, 180, '男');
        students[5] = new Student("小吕",18, 190, '女');


        // 按年龄升序排序，调用API直接排序
        Arrays.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getAge() - o2.getAge();     // 升序
            }
        });

//        Arrays.sort(students, (Student o1, Student o2) -> {
//                return o1.getAge() - o2.getAge();
//        });

//        Arrays.sort(students, (o1, o2) -> {
//            return o1.getAge() - o2.getAge();
//        });

        Arrays.sort(students, (o1, o2) -> o1.getAge() - o2.getAge()  );

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }
}
