import java.util.*;
public class Method_Overloading {
    public static void main(String[] args) {
        Method_Overloading o = new Method_Overloading();
    System.out.println(o.add(2,2));
    System.out.println(o.add(5.55,6.66));
    System.out.println(o.add(3,3));
    }
    int add(int a, int b){
        return a+b;
    }
    double add(double a, double b){
        return a+b;
    }
    int add (int a, int b, int c){
        return a+b+c;
    }
}
