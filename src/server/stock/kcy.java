// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kcy {
    public static final int NORMAL = 0;
    public static final int kjz = 1;
    public static final int SYSTEM = 2;
    public static final int kjA = 3;
    public static final int kjB = 4;
    public static final int kjC = 5;
    public static final int hXh = 6;
    public static final int kjD = 7;
    public static final int kjE = 8;
    public static final int kjF = 9;
    public static final int kjG = 10;
    public static final int kjH = 11;
    public static final int kjI = 12;
    public static final int kjJ = 13;
    public static final int kjK = 14;
    public static final int kjL = 15;
    public static final int kjM = 16;
    public static final int hXi = 17;
    public static final int kjN = 18;
    public static final int kjO = 19;
    public static final int kjP = 20;
    public static final int kjQ = 21;
    public static final int kjR = 22;
    public static final int kjS = 23;
    public static final int kjT = 24;
    public static final int kjU = 25;
    public static final int kjV = 26;
    public static final int kjW = 27;
    public static final int kjX = 28;
    public static final int kjY = 28;
    public static final int kjZ = 29;
    public static final int kka = 30;
    public static final int kkb = 31;
    public static final int kkc = 32;
    public static final int kkd = 33;
    public static final int kke = 34;
    public static final int kkf = 35;
    public static final int kkg = 36;
    public static final int kkh = 37;
    public static final int kki = 38;
    private static final String[] Types = new String[]{"Normal", "Tile", "System", "WB Camera", "Temp (no saving)", "WB Specific", "Clan", "Specialeffects", "A.I.", "Client Environment", "Boats", "Guns", "Mounts", "SpawnPoints", "Interactions", "Character Test", "Tanks", "Party", "BindStone", "Building", "GuardTower", "City", "Vendor", "Corpse", "Quest", "Portal", "Missile", "Engine Testing", "Gamelogic Node Message Forwarder", "Houses", "Control Points", "Player Village", "Teleporter", "Fortress System", "Stations", "Generic Physical Objects", "TradeRoute System", "Local Storage Object", "Slot Machine", "Track Flag"};

    public static String GG(int n2) {
        if (n2 >= 0 && n2 < Types.length) {
            return Types[n2];
        }
        return "Invalid OS Type";
    }

    private kcy() {
    }
}

