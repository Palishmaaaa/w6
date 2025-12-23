public class Main
{
    public static void main(String []args){
        // classname s1= new classname();
        Student s1= new Student();
        s1.name= "Sandesh";
        s1.collegeId= 10111;
        s1.age= 22;
        
        
        System.out.println(s1.name);
        System.out.println(s1.collegeId);
        System.out.println(s1.age);
        
        Student s2= new Student();
        s2.name="Palishma";
        s2.collegeId= 10101;
        s2.age= 17;
    }
}
