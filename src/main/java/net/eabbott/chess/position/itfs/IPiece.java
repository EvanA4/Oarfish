package net.eabbott.chess.position.itfs;

import net.eabbott.chess.position.enms.Color;
import net.eabbott.chess.position.enms.PieceType;

public interface IPiece {
    Color color();
    PieceType type();
}
