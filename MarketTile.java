// MarketTile.java - Tile with a market accessible
public class MarketTile extends Tile {
    private Market market;
    
    public MarketTile() {
        super(true, "M");
        this.market = new Market();
    }
    
    @Override
    public String getSymbol() {
        return symbol;
    }
    
    @Override
    public String getDescription() {
        return "Market space - Buy and sell items here";
    }
    
    public Market getMarket() {
        return market;
    }
}