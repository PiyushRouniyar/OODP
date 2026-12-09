package week1;

public class q4 {
public static void main(String[] args) {
double a = 6;
double b = 7;
double c = 9;
double s = (a + b + c) / 2;
double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
System.out.println("Semi-perimeter = " + s);
System.out.println("Area of Triangle = " + area);
    }

}
