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
    private static SFClanPoliticsTypes[] hcQ;
    private static Map hcR;
    private static final /* synthetic */ SFClanPoliticsTypes[] hcS;

    public static SFClanPoliticsTypes[] values() {
        return (SFClanPoliticsTypes[])hcS.clone();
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
        if (hcR.isEmpty()) {
            for (int i2 = 0; i2 < hcQ.length; ++i2) {
                if (hcQ[i2] == PEACE_TREATY_ACCEPT || hcQ[i2] == PEACE_TREATY_REJECT || hcQ[i2] == PEACE_TREATY_OFFER || hcQ[i2] == PEACE_TREATY_CANCEL || hcQ[i2] == WAR_EXPIRED) continue;
                hcR.put(hcQ[i2].getDisplayName(), hcQ[i2].ordinal());
            }
        }
        return hcR;
    }

    public String getDisplayName() {
        switch (this) {
            case ALLIED: {
                return "Allied";
            }
            case ENEMY: {
                return "Enemy";
            }
            case FRIEND: {
                return "Friend";
            }
            case NEUTRAL: {
                return "Neutral";
            }
            case WARY: {
                return "Wary";
            }
        }
        return "Error";
    }

    public static Map getCorrectStates(int n2) {
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(n2);
        Map map2 = kvs.cgz();
        switch (sFClanPoliticsTypes) {
            case ENEMY: {
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                break;
            }
            case WARY: {
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
            case FRIEND: {
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
            case ALLIED: {
                map2.put(ALLIED.name().toLowerCase(), ALLIED.ordinal());
                map2.put(ENEMY.name().toLowerCase(), ENEMY.ordinal());
                map2.put(WARY.name().toLowerCase(), WARY.ordinal());
                map2.put(FRIEND.name().toLowerCase(), FRIEND.ordinal());
                map2.put(NEUTRAL.name().toLowerCase(), NEUTRAL.ordinal());
                break;
            }
            case NEUTRAL: {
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
        return hcQ.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanPoliticsTypes.getValueCount();
    }

    public static SFClanPoliticsTypes getValueByOrdinal(int n2) {
        return hcQ[n2];
    }

    public int getScore() {
        switch (this) {
            case ENEMY: {
                return -4;
            }
            case WARY: {
                return -2;
            }
            case NEUTRAL: {
                return 0;
            }
            case FRIEND: {
                return 1;
            }
            case ALLIED: {
                return 2;
            }
        }
        assert (false) : "Unknown";
        return 0;
    }

    public boolean isAtWar() {
        return this == ENEMY;
    }

    static {
        hcS = new SFClanPoliticsTypes[]{ENEMY, WARY, NEUTRAL, FRIEND, ALLIED, PEACE_TREATY_ACCEPT, PEACE_TREATY_REJECT, PEACE_TREATY_OFFER, PEACE_TREATY_CANCEL, WAR_EXPIRED};
        hcQ = (SFClanPoliticsTypes[])SFClanPoliticsTypes.class.getEnumConstants();
        hcR = kvs.cgz();
    }
}

