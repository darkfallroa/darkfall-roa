
public final class DfRaceRules {
    private DfRaceRules() { }
    public static boolean allied(int first, int second) {

        return first == second || first < 1 || first > 6 || (second >= 1 && second <= 6);
    }
    public static int[] eligibleRaces(int race) {
        return race >= 1 && race <= 6 ? new int[] {1, 2, 3, 4, 5, 6} : null;
    }
}
