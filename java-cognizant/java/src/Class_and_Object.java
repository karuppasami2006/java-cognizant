public class Class_and_Object {
    public static void main(String[] args) {
        Car c = new Car();
        c.make = "honda";
        c.model = "i10";
        c.year =2006;
        c.display_details();
        }
         static class Car{
        String make ;
        String model;
        int year;
        void display_details() {
            System.out.println("Make :"+make);
            System.out.println("model :"+model);
            System.out.println("year :"+year);
        }
    }

}
