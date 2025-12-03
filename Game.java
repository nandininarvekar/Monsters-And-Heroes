// Game.java - Abstract base class for all games 
public abstract class Game {
    protected GameState state;

    public abstract void initialize();
    public abstract void play();
    public abstract boolean isGameOver();
    public abstract void reset();
    public abstract void display();
    public abstract String getGameName();
    
    protected abstract void processTurn(); 
    protected abstract void announceResult();
}