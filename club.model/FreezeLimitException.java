package club.model;
//Custom checked exception
public class FreezeLimitException extends Exception{
    public FreezeLimitException(String message){
        super(message);
    }
}