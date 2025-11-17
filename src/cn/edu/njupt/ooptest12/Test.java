package cn.edu.njupt.ooptest12;

public class Test {
    public static void main(String[] args) {
        // 面向对象的案例
        Movie[] movies = new Movie[6];
        movies[0] = new Movie(1, "唐顿庄园", "罗宾·怀特", 9.5);
        movies[1] = new Movie(2, "星际穿越", "瑞秋·费尔南多", 9.2);
        movies[2] = new Movie(3, "唐顿庄园2", "罗宾·怀特", 9.5);
        movies[3] = new Movie(4, "唐顿庄园3", "罗宾·怀特", 9.5);
        movies[4] = new Movie(5, "唐顿庄园4", "罗宾·怀特", 9.5);
        movies[5] = new Movie(6, "唐顿庄园5", "罗宾·怀特", 9.5);

        movieOperater mo = new movieOperater();
        mo.printMovie(movies);
        mo.searchMovies(movies);

    }
}
