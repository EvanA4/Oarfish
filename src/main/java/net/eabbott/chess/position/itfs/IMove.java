package net.eabbott.chess.position.itfs;

import net.eabbott.chess.position.enms.MoveType;

public interface IMove {
    IPiece fromPiece();
    IPiece toPiece();
    ISquare from();
    ISquare to();
    MoveType type();
    boolean isPromotion();
    boolean isCapture();
    boolean special1();
    boolean special2();
}
