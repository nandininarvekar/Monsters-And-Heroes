// CommonTile.java - Regular tile where battles can occur
public class CommonTile extends Tile {
    public CommonTile() {
        super(true,"_");
    }
    
    @Override
    public String getSymbol() {
        return symbol;
    }
    
    @Override
    public String getDescription() {
        return "Common space - Monsters may appear here";
    }
}