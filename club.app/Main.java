package club.app;
import club.model.*;
public class Main{
    //Method to handle freeze requests
    public static void handleFreeze(Membership m, int days){
        //Check whether membership supports freezing
        if(m instanceof Freezable){
            Freezable f = (Freezable) m;
            try{
                f.freeze(days);
                System.out.println(m.getName() + ": frozen " + days + " day(s)");

            }catch(FreezeLimitException e){
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        }else{
            System.out.println(m.getName() + ": freezing not available for " + m.type());
        }
    }
    public static void main(String[] args){
        //Create an array of Membership
        Membership[] m = new Membership[4];
        //Create four memberships
        m[0] = new BasicMembership("Asha", 3);
        m[1] = new BasicMembership("Ravi");
        m[2] = new PremiumMembership("Meera", 6);
        m[3] = new PremiumMembership("Karan", 12);
        //Print membership receipts
        for(int i = 0; i < m.length; i++){
            System.out.println("Created: " + m[i].receipt());
        }
        //Try creating an invalid membership
        try{
            BasicMembership b = new BasicMembership("Tina", 0);

        }catch (InvalidDurationException e){
            System.out.println("Rejected: " + e.getMessage());
        }
        //Handle freeze requests
        handleFreeze(m[2], 20);
        handleFreeze(m[2], 15);
        handleFreeze(m[3], 30);
        handleFreeze(m[0], 10);
        //Calculate total membership fees
        double total = 0;
        for(int i = 0; i < m.length; i++){
            total = total + m[i].totalFee();
        }
        //Display summary
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}