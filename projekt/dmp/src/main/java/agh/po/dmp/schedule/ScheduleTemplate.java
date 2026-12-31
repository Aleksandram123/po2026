package agh.po.dmp.schedule;

/**
 * Stała tabela rotacji torów z regulaminu (Załącznik 4).
 * Mówi, które numery drużyn grają ze sobą w każdej grze i na której parze torów.
 */
public final class ScheduleTemplate {

    public static final int GAMES = 7;
    public static final int LANE_PAIRS = 4;
    public static final int BREAK_AFTER_GAME = 4;

    // PAIRS[gra - 1][para torów - 1] =
    //     {numer na torze nieparzystym, numer na torze parzystym}
    private static final int[][][] PAIRS = {
            {{1, 2}, {3, 4}, {5, 6}, {7, 8}},   // gra 1
            {{6, 8}, {5, 7}, {2, 4}, {1, 3}},   // gra 2
            {{5, 4}, {1, 8}, {7, 3}, {2, 6}},   // gra 3
            {{3, 6}, {7, 2}, {1, 5}, {8, 4}},   // gra 4
            // --- przerwa techniczna ---
            {{7, 1}, {4, 6}, {3, 8}, {5, 2}},   // gra 5
            {{2, 3}, {8, 5}, {4, 1}, {6, 7}},   // gra 6
            {{4, 7}, {6, 1}, {8, 2}, {3, 5}}    // gra 7
    };

    private ScheduleTemplate() {
        // klasa narzędziowa – nie tworzymy jej obiektów
    }

    public static int numberOnOddLane(int game, int lanePair) {
        check(game, lanePair);
        return PAIRS[game - 1][lanePair - 1][0];
    }

    public static int numberOnEvenLane(int game, int lanePair) {
        check(game, lanePair);
        return PAIRS[game - 1][lanePair - 1][1];
    }

    private static void check(int game, int lanePair) {
        if (game < 1 || game > GAMES) {
            throw new IllegalArgumentException(
                    "Numer gry musi być w zakresie 1–" + GAMES + ", podano: " + game);
        }
        if (lanePair < 1 || lanePair > LANE_PAIRS) {
            throw new IllegalArgumentException(
                    "Numer pary torów musi być w zakresie 1–" + LANE_PAIRS + ", podano: " + lanePair);
        }
    }
}
