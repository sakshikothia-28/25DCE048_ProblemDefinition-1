package club.model;
//Interface for membership freezing
public interface Freezable{
    int MAX_FREEZE_DAYS = 30;
    void freeze(int days) throws FreezeLimitException;
    int getFrozenDays();
}