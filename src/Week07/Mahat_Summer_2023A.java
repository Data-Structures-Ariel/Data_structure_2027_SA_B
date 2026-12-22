package Week07;

import Structures.BinNode;
import Structures.Node;

import java.util.*;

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


    public static void main(String[] args) {
        int ans;
        boolean bool;
        while (true) {
            System.out.println("Enter q number");
            int num = sc.nextInt();
            System.out.println("------------------------------------------");
            switch (num) {
                case 1:
                    Queue<Integer> q = new LinkedList<>() {{
                        int[] arr = {1, 4, 7, 3, 12, 10, 2};
                        for (int i = arr.length - 1; i >= 0; i--) {
                            add(arr[i]);
                        }
                    }};
                    System.out.println(q);
                    putInPlace(q, 9);
                    System.out.println(q);

                    Queue<Integer> q2 = new LinkedList<>() {{
                        int[] arr = {12, 10, 8, 6, 4, 5, 2, 7};
                        for (int i = arr.length - 1; i >= 0; i--) {
                            add(arr[i]);
                        }

                    }};
                    System.out.println(q2);
                    moveToFront(q2, 5);
                    System.out.println(q2);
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
                    Node<Integer> chain = new Node<>(100, new Node<>(40, new Node<>(20, new Node<>(100, new Node<>(100, new Node<>(20, new Node<>(30, new Node<>(20, new Node<>(20)))))))));
                    printChain(chain);
                    buildFreqList(chain);
                    printChain(chain);

                    chain = new Node<>(100, new Node<>(40, new Node<>(20, new Node<>(100, new Node<>(100, new Node<>(20, new Node<>(30, new Node<>(20, new Node<>(20)))))))));
                    System.out.println(mostPopularNumber(chain));


                    chain = new Node<>(9);
                    printChain(chain);
                    buildFreqList(chain);
                    printChain(chain);

                    chain = new Node<>(9, new Node<>(9));
                    printChain(chain);
                    buildFreqList(chain);
                    printChain(chain);

                    chain = new Node<>(9, new Node<>(9, new Node<>(9)));
                    printChain(chain);
                    buildFreqList(chain);
                    printChain(chain);

                    chain = new Node<>(1, new Node<>(2, new Node<>(3)));
                    printChain(chain);
                    buildFreqList(chain);
                    printChain(chain);

                    chain = new Node<>(1, new Node<>(1, new Node<>(3)));
                    printChain(chain);
                    buildFreqList(chain);
                    printChain(chain);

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

    private static void printChain(Node<Integer> chain) {
        while (chain != null) {
            System.out.print(chain.getValue() + " -> ");
            chain = chain.getNext();
        }
        System.out.println("null");
    }

    //O(n^2)
    public static int mostPopularNumber(Node<Integer> chain) {
        if (chain == null)
            throw new NoSuchElementException();
        buildFreqList(chain);
        int max = 1;
        int value = chain.getValue();
        while (chain != null) {
            int freq = chain.getNext().getValue();
            if (freq > max) {
                max = freq;
                value = chain.getValue();
            }
            chain = chain.getNext().getNext();
        }

        return value;

    }

    public static void order(BinNode<Integer> chain) {
        if (chain == null)
            return;
        BinNode<Integer> current = chain;
        while (chain != null) {
            int value = chain.getValue();
            if (value % 2 == 0) {
                swapChainValue(chain, current);
                current = current.getRight();
            }
            chain = chain.getRight();
        }
    }

    //O(n)
    public static int putInPlace(Queue<Integer> q, int num) {
        if (q == null)
            return -1;

        int index = 0;
        Queue<Integer> bigger = new LinkedList<>();
        Queue<Integer> smaller = new LinkedList<>();

        while (!q.isEmpty()) {
            int val = q.poll();
            if (val < num) {
                smaller.add(val);
                index++;
            } else
                bigger.add(val);
        }
        while (!smaller.isEmpty())
            q.add(smaller.poll());
        q.add(num);
        index++;
        while (!bigger.isEmpty())
            q.add(bigger.poll());
        return index;
    }

    private static void swapChainValue(BinNode<Integer> n1, BinNode<Integer> n2) {
        int item = n1.getValue();
        n1.setValue(n2.getValue());
        n2.setValue(item);
    }

    //O(n)
    public static void moveToFront(Queue<Integer> q, int k) {
        if (q == null || q.isEmpty())
            return;
        Queue<Integer> copy = new LinkedList<>();
        Queue<Integer> temp = new LinkedList<>();
        int size = 0;
        while (!q.isEmpty()) {
            size++;
            copy.add(q.poll());
        }
        int d = size - k;
        for (int i = 0; i < d; i++) {
            temp.add(copy.poll());
        }
        while (!copy.isEmpty())
            q.add(copy.poll());

        while (!temp.isEmpty())
            q.add(temp.poll());
    }

    //O(n^2)
    public static void buildFreqList(Node<Integer> chain) {
        if (chain == null)
            return;

        while (chain != null) {
            Node<Integer> currentRunner = chain.getNext();
            Node<Integer> prevRunner = chain;

            int currentValue = chain.getValue();
            int count = 1;
            while (currentRunner != null) {
                if (currentValue == currentRunner.getValue()) {
                    count++;
                    prevRunner.setNext(currentRunner.getNext());
                    currentRunner = prevRunner.getNext();

                } else {
                    prevRunner = currentRunner;
                    currentRunner = currentRunner.getNext();
                }

            }
            Node<Integer> next = chain.getNext();
            chain.setNext(new Node<>(count, next));
            chain = next;
        }

    }

    private static void countObject(Object[] objects) {
        int roses = 0;
        int flowers = 0;
        int other = 0;

        for (int i = 0; i < objects.length; i++) {
            if (objects[i] instanceof Rose)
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

class Actor implements Dancer, Singer, Musician {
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