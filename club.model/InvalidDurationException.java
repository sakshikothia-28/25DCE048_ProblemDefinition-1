package club.model;
//Custom unchecked exception
public class InvalidDurationException extends RuntimeException{
    public InvalidDurationException(String message){
        super(message);
    }
}