import java.util.Scanner;

public class MainScreen {
    public MainScreen()
    {
        Management mainManagement = new Management();
        char choice;
        Scanner input = new Scanner(System.in);
        do{
            System.out.println("Enter new City");
            int x=input.nextInt();
            int y=input.nextInt();
            City c1=new City(x,y);
            mainManagement.AddCities(c1);
            System.out.println("do you want more?");
            choice=input.next().charAt(0);
        }while (choice=='y');
        do{
            System.out.println("Enter new Relief Center");
            System.out.println("Enter medkit");
            int x=input.nextInt();
            System.out.println("Enter fuel");
            int y=input.nextInt();
            System.out.println("Enter medicine");
            int a=input.nextInt();
            System.out.println("Enter food");
            int b=input.nextInt();
            ReliefCenter r=new ReliefCenter(x,y,a,b);
            mainManagement.AddReliefCenter(r);
            System.out.println("do you want more?");
            choice=input.next().charAt(0);
        }while (choice=='y');
        System.out.println("Choose method: 1 = Brute Force, 2 = Divide and Conquer");
        mainManagement.distribute(input.nextInt());
    }
}
