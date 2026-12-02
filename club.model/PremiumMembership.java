package club.model;
//Premium membership implements Freezable
public class PremiumMembership extends Membership implements Freezable{
    private int frozenDays = 0;
    //Constructor with name and months
    public PremiumMembership(String name, int months){
        super(name, months);
    }
    //Constructor with name only
    public PremiumMembership(String name){
        super(name);
    }
    //Return membership type
    @Override
    public String type(){
        return "PREMIUM";
    }
    //Return monthly fee
    @Override
    protected double monthlyFee(){
        return 2500;
    }
    //Calculate fee with discount
    @Override
    public double totalFee(){
        double fee = super.totalFee();
        //Give 10% discount for 6 months or more
        if(getMonths() >= 6){
            fee = fee - (fee * 10 / 100);
        }
        return fee;
    }
    //Freeze membership
    @Override
    public void freeze(int days) throws FreezeLimitException{
        //Check whether freeze limit is crossed
        if(frozenDays + days > MAX_FREEZE_DAYS){
            int left = MAX_FREEZE_DAYS - frozenDays;
            throw new FreezeLimitException("Freeze limit exceeded: only " + left + " day(s) left");
        }
        frozenDays = frozenDays + days;
    }
    //Return total frozen days
    @Override
    public int getFrozenDays(){
        return frozenDays;
    }
}