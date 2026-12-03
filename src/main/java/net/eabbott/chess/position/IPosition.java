package net.eabbott.chess.position;

public interface IPosition {
    void push(IMove move);
    IMove pop();
    IMove[] history();

    boolean isFinished();
    Color winningTeam();
    Color currentTeam();

    long hash();
    String fen();
    IPiece piece(int rank, int file);
}
