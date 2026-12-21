// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

import java.util.Map;

public final class SFClanPoliticsTypes
extends Enum {
    public static final /* enum */ SFClanPoliticsTypes ENEMY = new SFClanPoliticsTypes("ENEMY", 0);
    public static final /* enum */ SFClanPoliticsTypes WARY = new SFClanPoliticsTypes("WARY", 1);
    public static final /* enum */ SFClanPoliticsTypes NEUTRAL = new SFClanPoliticsTypes("NEUTRAL", 2);
    public static final /* enum */ SFClanPoliticsTypes FRIEND = new SFClanPoliticsTypes("FRIEND", 3);
    public static final /* enum */ SFClanPoliticsTypes ALLIED = new SFClanPoliticsTypes("ALLIED", 4);
    public static final /* enum */ SFClanPoliticsTypes PEACE_TREATY_ACCEPT = new SFClanPoliticsTypes("PEACE_TREATY_ACCEPT", 5);
    public static final /* enum */ SFClanPoliticsTypes PEACE_TREATY_REJECT = new SFClanPoliticsTypes("PEACE_TREATY_REJECT", 6);
    public static final /* enum */ SFClanPoliticsTypes PEACE_TREATY_OFFER = new SFClanPoliticsTypes("PEACE_TREATY_OFFER", 7);
    public static final /* enum */ SFClanPoliticsTypes PEACE_TREATY_CANCEL = new SFClanPoliticsTypes("PEACE_TREATY_CANCEL", 8);
    public static final /* enum */ SFClanPoliticsTypes WAR_EXPIRED = new SFClanPoliticsTypes("WAR_EXPIRED", 9);
    public static final /* enum */ SFClanPoliticsTypes SET_STANDING = new SFClanPoliticsTypes("SET_STANDING", 10);
    private static SFClanPoliticsTypes[] lkc;
    private static Map lkd;
    private static final /* synthetic */ SFClanPoliticsTypes[] lke;

    public static SFClanPoliticsTypes[] values() {
        return (SFClanPoliticsTypes[])lke.clone();
    }

    public static SFClanPoliticsTypes valueOf(String string) {
        return Enum.valueOf(SFClanPoliticsTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanPoliticsTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static Map getAllStates() {
        if (lkd.isEmpty()) {
            for (int i = 0; i < lkc.length; ++i) {
                if (lkc[i] == PEACE_TREATY_ACCEPT || lkc[i] == PEACE_TREATY_REJECT || lkc[i] == PEACE_TREATY_OFFER || lkc[i] == PEACE_TREATY_CANCEL || lkc[i] == WAR_EXPIRED) continue;
                lkd.put(lkc[i].getDisplayName(), lkc[i].ordinal());
            }
        }
        return lkd;
    }

    public String getDisplayName() {
        switch (this.ordinal()) {
            case 4: {
                return "Allied";
            }
            case 0: {
                return "Enemy";
            }
            case 3: {
                return "Friend";
            }
            case 2: {
                return "Neutral";
            }
            case 1: {
                return "Wary";
            }
        }
        return "Error";
    }

    public static Map getCorrectStates(int n) {
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(n);
        Map map2 = ner.rzk();
        switch (sFClanPoliticsTypes.ordinal()) {
            case 0: {
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                break;
            }
            case 1: {
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
            case 3: {
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
            case 4: {
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
            case 2: {
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
        }
        return map2;
    }

    public static final int getValueCount() {
        return lkc.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFClanPoliticsTypes.getValueCount();
    }

    public static SFClanPoliticsTypes getValueByOrdinal(int n) {
        return lkc[n];
    }

    public int getScore() {
        switch (this.ordinal()) {
            case 0: {
                return -4;
            }
            case 1: {
                return -2;
            }
            case 2: {
                return 0;
            }
            case 3: {
                return 1;
            }
            case 4: {
                return 2;
            }
        }
        assert (false) : "Unknown";
        return 0;
    }

    public boolean isAtWar() {
        return this == ENEMY;
    }

    private static /* synthetic */ SFClanPoliticsTypes[] eha() {
        return new SFClanPoliticsTypes[]{ENEMY, WARY, NEUTRAL, FRIEND, ALLIED, PEACE_TREATY_ACCEPT, PEACE_TREATY_REJECT, PEACE_TREATY_OFFER, PEACE_TREATY_CANCEL, WAR_EXPIRED, SET_STANDING};
    }

    static {
        lke = SFClanPoliticsTypes.eha();
        lkc = (SFClanPoliticsTypes[])SFClanPoliticsTypes.class.getEnumConstants();
        lkd = ner.rzk();
    }
}

