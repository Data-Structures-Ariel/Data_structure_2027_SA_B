package Week06;


class Printer {
    public void print(A a) {
        System.out.println("print(A)");
    }

    public void print(B b) {
        System.out.println("print(B)");
    }

    public void print(C c) {
        System.out.println("print(C)");
    }
}

class Test {
    public static void main(String[] args) {
        A a = new A();
        A b = new B();
        A c = new C();
        B d = new C();

        a.f();
        b.f();
        c.f();
        d.f();


//        Printer p = new Printer();
//
//        A a = new C();
//        B b = new C();
//        C c = new C();
//
//        p.print(a);
//        p.print(b);
//        p.print(c);
//
//        p.print((B) a);
//        p.print((C) a);
//        p.print((A) c);

//
//        A a = new C();
//        B b = new C();
//        C c = new C();
//
//        a.f(a);
//        a.f(b);
//        a.f(c);
//
//        b.f(a);
//        b.f(b);
//        b.f(c);
//
//        c.f(a);
//        c.f(b);
//        c.f(c);

//        A a = new C();
//        B b = new C();
//        C c = new C();
//
//        ((A) c).f(c);
//        ((B) c).f(c);
//        c.f(c);
//
//        c.f((A) c);
//        c.f((B) c);
//
//        ((C) a).f(b);
//        ((B) a).f((A) b);
//        ((A) b).f((C) a);
    }
}

class A {
    public void f() {
        System.out.println("A.f()");
    }
    public void f(A a) {
        System.out.println("A.f(A)");
    }
}

class B extends A {
    @Override
    public void f() {
        System.out.println("B.f()");
    }
    @Override
    public void f(A a) {
        System.out.println("B.f(A)");
    }

    public void f(B b) {
        System.out.println("B.f(B)");
    }
}

class C extends B {
    @Override
    public void f() {
        System.out.println("C.f()");
    }
    @Override
    public void f(A a) {
        System.out.println("C.f(A)");
    }

    public void f(C c) {
        System.out.println("C.f(C)");
    }
}
