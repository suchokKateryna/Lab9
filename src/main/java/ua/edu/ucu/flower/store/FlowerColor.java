package ua.edu.ucu.flower.store;

public enum FlowerColor {

    RED("#FF0000"), 
    BLUE("#0000FF"), 
    WHITE("#FFFFFF"), 
    YELLOW("#FFFF00"), 
    PINK("#FFC0CB"), 
    PURPLE("#800080"), 
    ORANGE("#FFA500"), 
    GREEN("#008000");
    
    private final String stringRepresentation;

    FlowerColor(String stringRepresentation) {
        this.stringRepresentation = stringRepresentation;
    }

    @Override
    public String toString() {
        return stringRepresentation;
    }
}
