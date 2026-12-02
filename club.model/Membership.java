package club.model;
//Abstract parent class
public abstract class Membership{
    private final String id;
    private final String name;
    private int months;
    //Shared counter for all memberships
    private static int count = 0;
    //Constructor with name and months
    public Membership(String name, int months){
        //Check whether months are valid
        if(months < 1 || months > 24){
            throw new InvalidDurationException(
                "Invalid duration: " + months + " (allowed 1 to 24)"
            );
        }
        this.name = name;
        this.months = months;
        //Generate membership ID
        count++;
        this.id = String.format("FC%03d", count);
    }
    //Constructor for one month
    public Membership(String name){
        this(name, 1);
    }
    //Getter methods
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getMonths(){
        return months;
    }
    //Abstract methods
    public abstract String type();
    protected abstract double monthlyFee();
    //Calculate total fee
    public double totalFee(){
        return monthlyFee() * months;
    }
    //Generate receipt
    public String receipt(){
        return id + " " + name + " " + type() + " "
                + months + " month(s) Rs. "
                + String.format("%.2f", totalFee());
    }
    //Return number of memberships created
    public static int getCreated(){
        return count;
    }
}