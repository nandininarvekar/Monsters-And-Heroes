// InaccessibleTile.java - Blocked tile
public class InaccessibleTile extends Tile {
    public InaccessibleTile() {
        super(false, "X");
    }
    
    @Override
    public String getSymbol() {
        return symbol;
    }
    
    @Override
    public String getDescription() {
        return "Inaccessible space - Cannot enter";
    }
}