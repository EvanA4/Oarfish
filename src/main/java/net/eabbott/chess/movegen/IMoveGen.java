package net.eabbott.chess.movegen;

import net.eabbott.chess.position.IMove;
import net.eabbott.chess.position.IPosition;

public interface IMoveGen {
    IMove[] moves(IPosition position);
}
