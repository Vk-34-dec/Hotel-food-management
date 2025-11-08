import java.util.Scanner;

public class Hotelmenu{
    public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        int fchoice, schoice, plate;
        int price=0, total;

        System.out.println("WELCOME VK HOTEL");
        System.out.println("1. FRIED RICE");
        System.out.println("2. WHITE RICE");
        System.out.println("3. BIRYANI RICE");
        System.out.print("ENTER CHOICE: ");
        fchoice=sc.nextInt();
        if(fchoice==1){
            System.out.println("FRIED RICE Varieties");
            System.out.println("1.EGG RICE-Rs 70");
            System.out.println("2.CHICKEN RICE- Rs 90");
            System.out.println("3.VEG RICE- Rs 40");
            System.out.print("ENTER YOUR CHOICE: ");
            schoice = sc.nextInt();
            if(schoice==1){
                System.out.println("Your choice is Egg Rice");
                price=70;
            }else if(schoice==2) {
                System.out.println("Your choice is Chicken Rice");
                price=90;
            }else if(schoice==3) {
                System.out.println("Your choice is Veg Rice");
                price=40;
            }else{

                System.out.println("Invalid");
                return;
            }
        }else if(fchoice==2){
            System.out.println("WHITE RICE Varieties");
            System.out.println("1. SAMBAR RICE-Rs 45");
            System.out.println("2. CURD RICE-Rs 30");
            System.out.println("3. LEMON RICE-Rs 50");
            System.out.print("ENTER YOUR CHOICE");
            schoice=sc.nextInt();
            if(schoice==1) {
                System.out.println("Your choice is Sambar Rice");
                price=45;
            }else if(schoice==2) {
                System.out.println("Your choice is Curd Rice");
                price=30;
            }else if(schoice==3) {
                System.out.println("Your choice is Lemon Rice");
                price=50;
            } else{
                System.out.println("Invalid");
                return;
            }
        }else if(fchoice==3) {
            System.out.println("BIRYANI Varieties");
            System.out.println("1. VEG BIRYANI-Rs 80");
            System.out.println("2. CHICKEN BIRYANI-Rs 120");
            System.out.println("3. MUTTON BIRYANI-Rs 160");
            System.out.print("ENTER YOUR CHOICE");
            schoice=sc.nextInt();
             if(schoice==1) {
                System.out.println("You selected Veg Biryani");
                price=80;
            }else if(schoice==2) {
                System.out.println("You selected Chicken Biryani");
                price=120;
            }else if(schoice==3) {
                System.out.println("You selected Mutton Biryani");
                price=160;
            } else {
                System.out.println("Invalid");
                return;
            }
        } else{
            System.out.println("Invalid");
            return;
        }
        System.out.print("Enter number of plates: ");
        plate=sc.nextInt();
        total=price*plate;
        System.out.println("Total Bill: Rs "+total);
        sc.close();
    }
}
