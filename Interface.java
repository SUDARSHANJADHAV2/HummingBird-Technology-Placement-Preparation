interface A {
    int num1 = 10;
    int num4 = 40;
    int num5 = 50;
}

interface B {
    int num2 = 20;
    int num4 = 80;
    int num5 = 100;
}

interface C {
    int num3 = 30;
    int num4 = 120;
}

public class Interface {
    public static void main(String args[]) {
        System.out.println("Value of num1 from interface A num1: " + A.num1);
        System.out.println("Value of num2 from interface B num2: " + B.num2);
        System.out.println("Value of num3 from interface C num3: " + C.num3);
        System.out.println("Value of num4 from interface A num4: " + A.num4);
        System.out.println("Value of num5 from interface B num5: " + B.num5);
    }
}
