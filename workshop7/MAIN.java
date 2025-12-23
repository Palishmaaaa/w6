package workshop7;
import java.awt.Frame;

public class MAIN
{
    public static void main(String [] args){
        //refereing to constructor
        Book b1= new Book("The bible","Angel Halwai", 601);
        Book b2= new Book("War and price","Paulisa", 701);
        System.out.println("Details of the book b1: ");
        System.out.println("Title: \t"+b1.title+"Author: \t"+b1.author+"price: \t"+b1.price);
        System.out.println("Details of the book b2: ");
        System.out.println("Title: \t"+b2.title+"Author: \t"+b2.author+"price: \t"+b2.price);
        
        Rectangle R1= new Rectangle();
        R1.length=10;
        R1.breadth=5;
        System.out.println("Length of rectangle is: "+R1.length);
        System.out.println("Breadth of rectangle is: "+R1.breadth);
        R1.Rectangle();
        
        Rectangle R2= new Rectangle();
        R2.length=20;
        R2.breadth=25;
        System.out.println("Length of rectangle is: "+R2.length);
        System.out.println("Breadth of rectangle is: "+R2.breadth);
        R2.Rectangle();
        
        System.out.println();
        
        Employee E1= new Employee(); 
        E1.id= 100;
        E1.name= "Palishma";
        E1.salary=250000;
        E1.Employee();
        
        Employee E2= new Employee();
        E2.id= 120;
        E2.name= "Angel";
        E2.salary=20000;
        
        Employee E3= new Employee();
        E3.id= 121;
        E3.name= "Pagal";
        E3.salary=2000000000;
        
        int emp[] ={E1.salary, E2.salary, E3.salary};
        int highest =emp[0];
        for(int i=0; i<emp.length;i++)
        {
            if(emp[i]>highest)
            {
                highest= emp[i];
            }
        }
        System.out.println("Highest salary among employees is: Rs."+highest);
        
      System.out.println();
        
        ram l1 = new ram("Dell", 8, 75000);
        ram l2 = new ram("HP", 16, 85000);
        ram l3 = new ram("Apple", 32, 150000);
        if (l1.RAM>8){
            l1.display();
        }
        if (l2.RAM>8){
            l2.display();
    }
        if (l3.RAM>8){
            l3.display();        
    }
    
    Mobile m1= new Mobile("Samsung", 200000);
        Mobile m2= new Mobile("Honor", 10000);
        Mobile m3= new Mobile("Apple", 100000);
        Mobile[] price={m1,m2,m3};
        for(int i =0; i<price.length; i++)
        {
            if(price[i].price<20000)
            {
                price[i].isAffordable();
            }
        }
        System.out.println();
        
        Result r1 = new Result(90, 87, 93);
        Result r2= new Result(95, 91, 97);
        r1.Total();
        r2.Total();
        
        BankAccount acc1 = new BankAccount(101, "Palishma", 5000);
        BankAccount acc2 = new BankAccount(102, "Palu", 3000);

        // Operations for account 1
        acc1.deposit(2000);
        acc1.withdraw(1500);

        // Operations for account 2
        acc2.deposit(1000);
        acc2.withdraw(500);

        // Display final details
        System.out.println("Final Account Details");
        acc1.show();
        acc2.show();
    }
}
