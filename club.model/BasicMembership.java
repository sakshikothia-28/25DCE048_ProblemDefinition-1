package club.model;
//Basic membership class
public class BasicMembership extends Membership{
    //Constructor with name and months
    public BasicMembership(String name, int months){
        super(name, months);
    }
    //Constructor with name only
    public BasicMembership(String name){
        super(name);
    }
    //Return membership type
    @Override
    public String type(){
        return "BASIC";
    }
    //Return monthly fee
    @Override
    protected double monthlyFee(){
        return 1000;
    }
}