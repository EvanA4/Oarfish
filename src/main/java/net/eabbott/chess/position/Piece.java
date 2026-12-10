package net.eabbott.chess.position;

import net.eabbott.chess.position.enms.Color;
import net.eabbott.chess.position.enms.PieceType;
import net.eabbott.chess.position.itfs.IPiece;

import java.util.Objects;

public class Piece implements IPiece {
    Color color;
    PieceType type;

    public Piece(Color color, PieceType type) {
        Objects.requireNonNull(color, "Color cannot be null.");
        Objects.requireNonNull(type, "Type cannot be null.");

        this.color = color;
        this.type = type;
    }

    @Override
    public Color color() {
        return color;
    }

    @Override
    public PieceType type() {
        return type;
    }
}
