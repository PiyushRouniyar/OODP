package workshop;

interface A12 {
    default void show() {
        System.out.println("This is Interface A");
    }
}

interface B12 {
    default void show() {
        System.out.println("This is Interface B");
    }
}

class C12 implements A12, B12 {

    @Override
    public void show() {
        A12.super.show();
        B12.super.show();
    }
}

public class q12 {
    public static void main(String[] args) {

        C12 obj = new C12();

        obj.show();
    }
}
