// Tile.java - Base class for all tiles
public abstract class Tile {
    protected boolean accessible;
    protected String symbol;
    
    public Tile(boolean accessible, String symbol) {
        this.accessible = accessible;
        this.symbol=symbol;
    }
    
    public boolean isAccessible() {
        return accessible;
    }
    
    public abstract String getSymbol();
    public abstract String getDescription();
}