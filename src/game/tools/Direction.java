package game.tools;

public enum Direction {
    Up,
    Down,
    Left,
    Right;

    /**
     * Gibt die entgegengesetzte Richtung zurück.
     *
     * @param dir Richtungskonstante
     * @return Entgegengesetzte Richtungskonstante
     */
    public static Direction oppositeOf(Direction dir) {
        if (dir == Direction.Up)
            return Direction.Down;
        if (dir == Direction.Down)
            return Direction.Up;
        if (dir == Direction.Right)
            return Direction.Left;
        return Direction.Right;
    }
}
