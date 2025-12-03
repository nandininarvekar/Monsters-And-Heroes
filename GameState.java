// GameState.java - Manages the current state of a game 
public class GameState {
    private int currentPlayerIndex;
    private int moveCount;
    private boolean gameInProgress;
    private GameStatus status;

    public enum GameStatus {
        NOT_STARTED,
        IN_PROGRESS,
        WON,
        TIE,
        QUIT
    }

    public GameState() {
        this.currentPlayerIndex = 0;
        this.moveCount = 0;
        this.gameInProgress = false;
        this.status = GameStatus.NOT_STARTED;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public void nextPlayer(int totalPlayers) {
        currentPlayerIndex = (currentPlayerIndex + 1) % totalPlayers;
    }

    public void setCurrentPlayerIndex(int index) {
        this.currentPlayerIndex = index;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public void incrementMoveCount() {
        this.moveCount++;
    }

    public void resetMoveCount() {
        this.moveCount = 0;
    }

    public boolean isGameInProgress() {
        return gameInProgress;
    }

    public void setGameInProgress(boolean inProgress) {
        this.gameInProgress = inProgress;
        if (inProgress) {
            this.status = GameStatus.IN_PROGRESS;
        }
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
        this.gameInProgress = (status == GameStatus.IN_PROGRESS);
    }

    public void reset() {
        this.currentPlayerIndex = 0;
        this.moveCount = 0;
        this.gameInProgress = false;
        this.status = GameStatus.NOT_STARTED;
    }
}