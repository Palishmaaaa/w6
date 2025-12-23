package week7;

 public class Main
{
   public static void main(String []args){
        // classname s1= new classname();
        Student s1= new Student();
        s1.name= "Sandesh";
        s1.collegeId= 10111;
        s1.age= 22;
        
        s1.study();
        System.out.println(s1.name);
        System.out.println(s1.collegeId);
        System.out.println(s1.age);
        
        Student s2= new Student();
        s2.name="Palishma";
        s2.collegeId= 10101;
        s2.age= 17;
        s2.study();
        
        Car c1= new Car();
        c1.brand="Porsche";
        c1.color="pink";
        c1.price=1200000;
        
        c1.drive();
    }
}
