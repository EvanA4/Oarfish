package net.eabbott.chess.util;

import net.eabbott.chess.position.Piece;
import net.eabbott.chess.position.enms.Color;
import net.eabbott.chess.position.enms.PieceType;

public class CharUtil {
    public static char[] PIECE_TYPES = new char[]{
            'p', 'r', 'n', 'b', 'q', 'k',
            'P', 'R', 'N', 'B', 'Q', 'K'};
    public static char[] WHITE_PIECE_TYPES = new char[]{
            'P', 'R', 'N', 'B', 'Q', 'K'};
    public static char[] BLACK_PIECE_TYPES = new char[]{
            'p', 'r', 'n', 'b', 'q', 'k'};

    public static boolean isPiece(char src) {
        boolean included = false;
        for (char type : PIECE_TYPES) {
            if (type == src) {
                included = true;
                break;
            }
        }
        return included;
    }

    public static boolean isRank(char src) {
        if (!Character.isDigit(src)) return false;
        int num = Character.getNumericValue(src);
        return num >= 0 && num <= 7;
    }

    public static boolean isFile(char src) {
        if (!Character.isAlphabetic(src)) return false;
        if (!Character.isLowerCase(src)) return false;
        int num = ((int) src) - ((int) 'a') ;
        return num >= 0 && num <= 7;
    }

    public static Piece toPiece(char src) {
        for (int i = 0; i < PIECE_TYPES.length; ++i) {
            if (PIECE_TYPES[i] == src) {
                return new Piece(
                        i < 5 ? Color.WHITE : Color.BLACK,
                        PieceType.values()[i % 6]
                );
            }
        }
        throw new IllegalArgumentException("Invalid piece character.");
    }

    public static int toRank(char src) {
        if (!isRank(src)) {
            throw new IllegalArgumentException("Invalid character for rank: " + src);
        }
        return Character.getNumericValue(src);
    }

    public static int toFile(char src) {
        if (!isFile(src)) {
            throw new IllegalArgumentException("Invalid character for file: " + src);
        }
        return ((int) src) - ((int) 'a') ;
    }
}
