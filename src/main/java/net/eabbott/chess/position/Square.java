package net.eabbott.chess.position;

import net.eabbott.chess.position.itfs.ISquare;

public class Square implements ISquare {
    int rank, file;

    public Square(int rank, int file) {
        if (rank < 0 || rank > 7) {
            throw new IllegalArgumentException("Illegal rank for square: " + rank);
        }

        if (file < 0 || file > 7) {
            throw new IllegalArgumentException("Illegal file for square: " + file);
        }

        this.rank = rank;
        this.file = file;
    }

    @Override
    public int rank() {
        return rank;
    }

    @Override
    public int file() {
        return file;
    }
}
