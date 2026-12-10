package net.eabbott.chess.position;

import net.eabbott.chess.position.enms.Color;
import net.eabbott.chess.position.enms.MoveType;
import net.eabbott.chess.position.enms.PieceType;
import net.eabbott.chess.position.itfs.IMove;
import net.eabbott.chess.position.itfs.IPiece;
import net.eabbott.chess.position.itfs.IPosition;
import net.eabbott.chess.position.itfs.ISquare;

import java.util.Objects;

public class Position implements IPosition {
    long pawns, rooks, knights, bishops, queens, kings, whites, blacks;
    boolean[] castlePerms;
    Square enPassant;
    int halfMoves, fullMoves;

    public Position(String fen) {

    }

    @Override
    public void push(IMove move) {

    }

    @Override
    public IMove pop() {
        return null;
    }

    @Override
    public IMove[] history() {
        return new IMove[0];
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public Color winningTeam() {
        return null;
    }

    @Override
    public Color currentTeam() {
        return null;
    }

    @Override
    public boolean canCastle(Color color, PieceType side) {
        Objects.requireNonNull(color, "Null color for castle permissions.");
        Objects.requireNonNull(side, "Null side for castle permissions.");
        if (side != PieceType.KING && side != PieceType.QUEEN) {
            throw new IllegalArgumentException("Illegal side for castle permissions: " + side.name());
        }

        int i = color == Color.WHITE ? 0 : 2;
        i += side == PieceType.KING ? 0 : 1;
        return castlePerms[i];
    }

    @Override
    public ISquare enPassant() {
        return enPassant;
    }

    @Override
    public int halfMoves() {
        return halfMoves;
    }

    @Override
    public int fullMoves() {
        return fullMoves;
    }

    @Override
    public long hash() {
        return 0;
    }

    @Override
    public String fen() {
        return "";
    }

    @Override
    public IPiece piece(int rank, int file) {
        return null;
    }

    @Override
    public IPiece piece(ISquare square) {
        return null;
    }

    @Override
    public MoveType getMoveType(ISquare from, ISquare to, PieceType promo) {
        return null;
    }
}
