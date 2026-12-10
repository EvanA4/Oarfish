package net.eabbott.chess.position.itfs;

import net.eabbott.chess.position.enms.Color;
import net.eabbott.chess.position.enms.MoveType;
import net.eabbott.chess.position.enms.PieceType;

public interface IPosition {
    void push(IMove move);
    IMove pop();
    IMove[] history();

    boolean isFinished();
    Color winningTeam();
    Color currentTeam();

    boolean canCastle(Color color, PieceType side);
    ISquare enPassant();
    int halfMoves();
    int fullMoves();

    long hash();
    String fen();
    IPiece piece(int rank, int file);
    IPiece piece(ISquare square);

    MoveType getMoveType(ISquare from, ISquare to, PieceType promo);
}
