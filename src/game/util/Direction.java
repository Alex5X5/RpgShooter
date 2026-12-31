package game.util;

public enum Direction {
    Up,
    Down,
    Left,
    Right;

    /*
     * Gibt die entgegengesetzte Richtung zurück.
     *
     * @return Entgegengesetzte Richtungskonstante
     */
    public Direction oppositeOf() {
        return switch (this) {
            case Direction.Up -> Direction.Down;
            case Direction.Down -> Direction.Up;
            case Direction.Left -> Direction.Right;
            case Direction.Right -> Direction.Left;
        };
    }

    /*
     * Gibt einen Vektor zurück der in die Richtung des objekts zeigt.
     *
     * @return Entgegengesetzte Richtungskonstante
     */
    public Vector3d getDirVector() {
        return switch (this) {
            case Direction.Up -> new Vector3d(-1.0, 0.0, 0.0);
            case Direction.Down -> new Vector3d(1.0, 0.0, 0.0);
            case Direction.Left -> new Vector3d(0.0, -1.0, 0.0);
            case Direction.Right -> new Vector3d(0.0, 1.0, 0.0);
        };
    }
}
