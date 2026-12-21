// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fma {
    public static final int ggY = 0;
    public static final int ggZ = 1;
    public static final int gha = 2;
    public static final int ghb = 3;
    public static final int ghc = 4;
    public static final int ghd = 5;
    public static final int ghe = 6;
    public static final int ghf = 7;
    public static final int ghg = 8;
    public static final int ghh = 9;
    public static final int ghi = 10;
    public static final int ghj = 11;
    public static final int ghk = 12;
    public static final int ghl = 13;
    public static final int ghm = 14;
    public static final int ghn = 15;
    public static final int gho = 16;
    public static final int ghp = 17;
    public static final int ghq = 18;
    public static final int ghr = 19;
    public static final int ghs = 20;
    public static final int ght = 21;
    public static final int lGG = 22;
    public static final int lGH = 23;
    public static final int lGI = 24;
    public static final int lGJ = 25;
    public static final int lGK = 26;
    public static final int ghu = 10;
    public static final int ghv = 0;
    public static final int ghw = Integer.MAX_VALUE;
    public static final int ghx = 10;
    public static final int ghy = -100;
    public static final int ghz = Integer.MAX_VALUE;

    private fma() {
    }

    public static String tK(int n2) {
        switch (n2) {
            case 0: {
                return "UNKNOWN ERROR";
            }
            case 1: {
                return "OK";
            }
            case 2: {
                return "there are no more bind slots left";
            }
            case 3: {
                return "you are banned from the clan owner";
            }
            case 4: {
                return "your Clan is banned";
            }
            case 5: {
                return "you are already bound to this stone";
            }
            case 6: {
                return "your alignment is too low";
            }
            case 7: {
                return "your alignment is too high";
            }
            case 8: {
                return "player not already bound.";
            }
            case 9: {
                return "you are not in a clan";
            }
            case 10: {
                return "the city has new owners";
            }
            case 11: {
                return "you are not allowed to bind here";
            }
            case 12: {
                return "the bind stone is not active";
            }
            case 13: {
                return "you have been kicked";
            }
            case 14: {
                return "the Clan doesn't allow players to spawn here anymore.";
            }
            case 22: {
                return "Your clan is not an ally with this city's clan owner";
            }
            case 23: {
                return "all target clan's players have been remove from all cities bindstones which belong to the clan";
            }
            case 24: {
                return "you have been added in kos list of the clan owner";
            }
            case 25: {
                return "There are no bound players from this clan";
            }
            case 26: {
                return "Clan city owner doesn't have your clan as an ally";
            }
        }
        return "Unknown";
    }
}

