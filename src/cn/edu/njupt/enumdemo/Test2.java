package cn.edu.njupt.enumdemo;

public class Test2 {
    public static void main(String[] args) {
        // 枚举的应用场景：信息的分类和标志
        // 模拟上下左右移动图片
        // 用常量做
        move(Constant.UP);
        move(0);
        // 用枚举做
        move(Direction.UP);
    }

    public static void move(int direction){
        switch (direction){
            case 0:
                System.out.println("向上移动");
                break;
            case 1:
                System.out.println("向下移动");
                break;
            case 2:
                System.out.println("向左移动");
                break;
            case 3:
                System.out.println("向右移动");
                break;
            default:
                System.out.println("无效的移动方向");
        }
    }

    public static void move(Direction direction){
        switch (direction){
            case UP:
                System.out.println("向上移动");
                break;
            case DOWN:
                System.out.println("向下移动");
                break;
            case LEFT:
                System.out.println("向左移动");
                break;
            case RIGHT:
                System.out.println("向右移动");
                break;
            default:
                System.out.println("无效的移动方向");
        }
    }

}
