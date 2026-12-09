package state;

import game.Game;
import models.*;
public interface GameState {
    void handleMove(Game game, Player player, int row, int col);
}
