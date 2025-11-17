package cn.edu.njupt.ooptest12;

import java.util.Scanner;

public class movieOperater {
    public void printMovie(Movie[] movies) {
        for (int i = 0; i < movies.length; i++) {
            Movie movie = movies[i];
            System.out.println(movie.getId() + " " + movie.getName() + " " + movie.getActor() + " " + movie.getPrice());
        }
    }

    public void searchMovies(Movie[] movies) {
        System.out.println("请输入要查询的id：");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        for (int i = 0; i < movies.length; i++) {
            Movie movie = movies[i];
            if (movie.getId() == id) {
                System.out.println(movie.getId() + " " + movie.getName() + " " + movie.getActor() + " " + movie.getPrice());
                return;
            }
        }
        System.out.println("没有找到该电影");

    }
}
