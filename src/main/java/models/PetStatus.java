package models;

public enum PetStatus {
    AVAILABLE,
    PENDING,
    SOLD;

    public String toString(){
        return  name().toLowerCase();
    }
}
