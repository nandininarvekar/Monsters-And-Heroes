// WorldMap.java - Represents the game world
public class WorldMap {
    private Tile[][] mapGrid;
    private int mapCols;
    private int mapRows;
    
    private static final double INACCESSIBLE_PERCENTAGE = 0.20;
    private static final double MARKET_PERCENTAGE = 0.30;
    private static final double COMMON_PERCENTAGE = 0.50;
    
    public WorldMap(int width, int height) {
        this.mapCols = width;
        this.mapRows = height;
        this.mapGrid = new Tile[height][width];
        generateWorld();
    }
    
    private void generateWorld() {
        int totalTiles = mapCols * mapRows;
        int inaccessibleCount = (int) (totalTiles * INACCESSIBLE_PERCENTAGE);
        int marketCount = (int) (totalTiles * MARKET_PERCENTAGE);
        
        // Initialize all tiles as common tiles
        for (int row = 0; row < mapRows; row++) {
            for (int col = 0; col < mapCols; col++) {
                mapGrid[row][col] = new CommonTile();
            }
        }
        
        // Place inaccessible tiles randomly according to alotted percentage
        int placedInaccessible = 0;
        while (placedInaccessible < inaccessibleCount) {
            int row = (int) (Math.random() * mapRows);
            int col = (int) (Math.random() * mapCols);
            
            // Hero party will be situated at 0,0 position
            if (row == 0 && col == 0) continue;
            
            if (mapGrid[row][col] instanceof CommonTile) {
                mapGrid[row][col] = new InaccessibleTile();
                placedInaccessible++;
            }
        }
        
        // Place market tiles randomly according to alotted percentage
        int placedMarkets = 0;
        while (placedMarkets < marketCount) {
            int row = (int) (Math.random() * mapRows);
            int col = (int) (Math.random() * mapCols);
            
            if (mapGrid[row][col] instanceof CommonTile) {
                mapGrid[row][col] = new MarketTile();
                placedMarkets++;
            }
        }

        mapGrid[0][1] = new MarketTile(); // to ensure that the heroes can buy weapon before any battle, place a market tile at 0,1
    }
    
    public void displayMap(int heroRow, int heroCol) {
        System.out.println("========== WORLD MAP ==========" );

        System.out.print("  ");
        for (int col = 0; col < mapCols; col++) {
            System.out.print("+---");
        }
        System.out.println("+");

        for (int row = 0; row < mapRows; row++) {
            System.out.print(row + " ");
            
            for (int col = 0; col < mapCols; col++) {
                System.out.print("| ");
                
                if (row == heroRow && col == heroCol) {
                    System.out.print(Color.BOLD_PURPLE + "H " + Color.RESET);
                } else {
                    Tile tile = mapGrid[row][col];
                    String symbol = tile.getSymbol();
                    String coloredSymbol;
                    
                    if (tile instanceof MarketTile) {
                        coloredSymbol = Color.BOLD_YELLOW + symbol + Color.RESET;
                    } 
                    
                    else if (tile instanceof InaccessibleTile) {
                        coloredSymbol = Color.BRIGHT_BLACK + symbol + Color.RESET;
                    } 
                    
                    else {
                        coloredSymbol = Color.WHITE + symbol + Color.RESET;
                    }
                    
                    System.out.print(coloredSymbol + " ");
                }
            }
            System.out.println("|");
            
            // Row separator
            System.out.print("  ");
            for (int col = 0; col < mapCols; col++) {
                System.out.print("+---");
            }
            System.out.println("+");
        }
        
        // Column numbers
        System.out.print("    ");
        for (int col = 0; col < mapCols; col++) {
            System.out.print(col + "   ");
        }
        System.out.println();
        
        // Colored legend
        System.out.println("\nLegend: " + 
            Color.BOLD_PURPLE + "H" + Color.RESET + " = Heroes | " + Color.BOLD_YELLOW + "M" + Color.RESET + " = Market | " + Color.BRIGHT_BLACK + "X" + Color.RESET + " = Inaccessible | " + Color.WHITE + "_" + Color.RESET + " = Common");
    }
    
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < mapRows && col >= 0 && col < mapCols;
    }
    
    public Tile getTile(int row, int col) {
        if (isValidPosition(row, col)) {
            return mapGrid[row][col];
        }
        return null;
    }
    
    public int getmapCols() { return mapCols; }
    public int getmapRows() { return mapRows; }
}