package Week07;

import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class Mahat_Summer_2023A {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    static Scanner sc = new Scanner(System.in);
    static Random rd = new Random();

    private static Queue<Integer> q1a(int i) {
        return null;
    }

    public static void main(String[] args) {
        int ans;
        boolean bool;
        while (true) {
            System.out.println("Enter q number");
            int num = sc.nextInt();
            System.out.println("------------------------------------------");
            switch (num) {
                case 1:
                    Queue<Integer> q = q1a(5);

                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    Flower first = new Rose(20, "RED");
                    Flower second = new Flower(93);

//                    boolean b1 = first.validHeight(); //
//                    boolean b2 = second.validHeight();
//                    boolean b3 = ((Rose) first).validHeight();
//                    boolean b4 = ((Rose) second).validHeight();
//                    boolean b5 = first.getPrice() == second.price;

                    Object[] objects = new Object[10];
                    int[] price = {20, 15, 25};
                    String[] colors = {"Red", "White"};
                    Random rd = new Random();
                    for (int i = 0; i < 10; i++) {
                        int r = rd.nextInt(0, 3);
                        objects[i] = r == 0 ? new Flower(price[0]) : r == 1 ? new Rose(price[rd.nextInt(1, 3)], colors[rd.nextInt(0, 2)]) : "Hello";
                    }
                    for (int i = 0; i < objects.length; i++) {
                        System.out.println(objects[i]);
                    }
                    countObject(objects);
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                case 13:
                    break;
                case 14:
                    break;
                case -1:
                    return;

            }
        }
    }

    private static void countObject(Object[] objects) {
        int roses=0;
        int flowers=0;
        int other=0;

        for (int i = 0; i < objects.length; i++) {
            if(objects[i] instanceof Rose)
                roses++;
            else if (objects[i] instanceof Flower)
                flowers++;
            else
                other++;

        }

        System.out.println(roses);
        System.out.println(flowers);
        System.out.println(other);
    }


}


class Flower {
    protected int height;
    private int price;

    public Flower(int val) {
        this.height = val;
        this.price = 10;
    }

    public int getHeight() {
        return this.height;
    }

    public int getPrice() {
        return this.price;
    }

    @Override
    public String toString() {
        return "Flower{" +
                "height=" + height +
                ", price=" + price +
                '}';
    }
}

class Rose extends Flower {
    private String color;

    public Rose(int val, String col) {
        super(val);
        this.color = col;
    }

    public boolean validHeight() {
        return this.height > 10 && this.height < 30;
    }

    @Override
    public String toString() {
        return "Rose{" +
                "color='" + color + '\'' +
                ", height=" + height +
                '}';
    }
}

interface Dancer {
    void lonelyDance();

    void coupleDance(Dancer d);
}

interface Singer {
    void sing();
}

interface Musician {
    void play();
}

 class Actor implements Dancer, Singer, Musician
{
    private String name;
    private int age;

    public Actor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Actor(String name) {
        this.name = name;
    }

    @Override
    public void lonelyDance() {
        System.out.println("lonelyDance");
    }

    @Override
    public void coupleDance(Dancer d) {
        System.out.println("coupleDance");
    }

    @Override
    public void play() {
        System.out.println("play");
    }

    @Override
    public void sing() {
        System.out.println("sing");
    }
}