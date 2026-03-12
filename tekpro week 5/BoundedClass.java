class Bound<T extends A> {
    private T objRef;

    public Bound(T obj) {
        this.objRef = obj;
    }

    public void doRunTest() {
        this.objRef.displayClass();
    }
}

class A {
    public void displayClass() {
        System.out.println("Inside super class A");
    }
}

class B extends A {
    public void displayClass() {
        System.out.println("Inside sub class B");
    }
}

class C extends A {
    public void displayClass() {
        System.out.println("Inside sub class C");
    }
}

public class BoundedClass {
    public static void main(String a[]) {
        // Objek sub class C dimasukkan ke Bound
        Bound<C> bec = new Bound<C>(new C());
        bec.doRunTest();

        // Objek sub class B dimasukkan ke Bound
        Bound<B> beb = new Bound<B>(new B());
        beb.doRunTest();

        // Objek super class A dimasukkan ke Bound
        Bound<A> bea = new Bound<A>(new A());
        bea.doRunTest();
    }
}