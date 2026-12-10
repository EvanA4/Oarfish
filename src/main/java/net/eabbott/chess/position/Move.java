package net.eabbott.chess.position;

import net.eabbott.chess.position.enms.MoveType;
import net.eabbott.chess.position.enms.PieceType;
import net.eabbott.chess.position.itfs.IMove;
import net.eabbott.chess.position.itfs.IPiece;
import net.eabbott.chess.position.itfs.IPosition;
import net.eabbott.chess.position.itfs.ISquare;
import net.eabbott.chess.util.CharUtil;
import net.eabbott.chess.util.StringUtil;

import java.util.Objects;

public class Move implements IMove {
    ISquare from, to;
    MoveType type;
    IPiece fromPiece, toPiece;

    public Move(ISquare from, ISquare to, MoveType type, IPosition pos) {
        Objects.requireNonNull(from, "From square cannot be null.");
        Objects.requireNonNull(pos.piece(from), "From square cannot be empty.");
        Objects.requireNonNull(to, "To square cannot be null.");

        this.from = from;
        this.to = to;
        this.type = type;
        fromPiece = pos.piece(from);
        toPiece = pos.piece(to);
    }

    static Move fromSAN(String san, IPosition pos) {
        if (san.isEmpty()) {
            throw new IllegalArgumentException("Tried to parse empty SAN.");
        }

        try {
            String[] words = StringUtil.words(san);
            if (words.length > 2) {
                throw new IllegalArgumentException();
            }

            // Get piece type and square it's moving to
            // - Unless pawn, SAN always starts with piece type
            PieceType fromPiece = CharUtil.toPiece(san.charAt(0)).type;
            Square to = new Square(
                    CharUtil.toFile(words[0].charAt(words[0].length() - 2)),
                    CharUtil.toRank(words[0].charAt(words[0].length() - 1))
            );

            // Confirm legal e.p. usage
            // - Cannot have second word unless pawn
            if (fromPiece != PieceType.PAWN && words.length != 1) {
                throw new IllegalArgumentException();
            }
            // - Second word must always be "e.p."
            if (words.length == 2) {

            }

            return null;

        } catch (Exception e) {
            throw new IllegalArgumentException("Illegal SAN: " + san);
        }
    }

    static Move fromUCI(String uci, IPosition pos) {
        Objects.requireNonNull(uci, "Null UCI string.");
        Objects.requireNonNull(pos, "Null position for UCI parsing.");
        if (uci.length() != 4 && uci.length() != 5) {
            throw new IllegalArgumentException("Invalid UCI move length.");
        }

        Square from = new Square(
                CharUtil.toFile(uci.charAt(0)),
                CharUtil.toRank(uci.charAt(1))
        );
        Objects.requireNonNull(pos.piece(from), "From square cannot be empty.");
        Square to = new Square(
                CharUtil.toFile(uci.charAt(2)),
                CharUtil.toRank(uci.charAt(3))
        );

        PieceType pieceType = null;
        if (uci.length() == 5) pieceType = CharUtil.toPiece(uci.charAt(4)).type;

        MoveType moveType = pos.getMoveType(from, to, pieceType);

        return new Move(from, to, moveType, pos);
    }

    @Override
    public IPiece fromPiece() {
        return fromPiece;
    }

    @Override
    public IPiece toPiece() {
        return toPiece;
    }

    @Override
    public ISquare from() {
        return from;
    }

    @Override
    public ISquare to() {
        return to;
    }

    public MoveType type() {
        return type;
    }

    @Override
    public boolean isPromotion() {
        return switch (type) {
            case KNIGHT_PROMOTION, BISHOP_PROMOTION, ROOK_PROMOTION, QUEEN_PROMOTION, KNIGHT_PROMOTION_CAPTURE,
                 BISHOP_PROMOTION_CAPTURE, ROOK_PROMOTION_CAPTURE, QUEEN_PROMOTION_CAPTURE -> true;
            default -> false;
        };
    }

    @Override
    public boolean isCapture() {
        return switch (type) {
            case CAPTURE, EP_CAPTURE, KNIGHT_PROMOTION_CAPTURE, BISHOP_PROMOTION_CAPTURE, ROOK_PROMOTION_CAPTURE,
                 QUEEN_PROMOTION_CAPTURE -> true;
            default -> false;
        };
    }

    @Override
    public boolean special1() {
        return switch (type) {
            case KING_CASTLE, QUEEN_CASTLE, ROOK_PROMOTION, QUEEN_PROMOTION, ROOK_PROMOTION_CAPTURE,
                 QUEEN_PROMOTION_CAPTURE -> true;
            default -> false;
        };
    }

    @Override
    public boolean special2() {
        return switch (type) {
            case DOUBLE_PAWN_PUSH, QUEEN_CASTLE, EP_CAPTURE, BISHOP_PROMOTION, QUEEN_PROMOTION,
                 BISHOP_PROMOTION_CAPTURE, QUEEN_PROMOTION_CAPTURE -> true;
            default -> false;
        };
    }
}
