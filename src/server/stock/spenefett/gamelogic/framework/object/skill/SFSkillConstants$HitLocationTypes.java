// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$HitLocationTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$HitLocationTypes NO_HIT;
    public static final /* enum */ SFSkillConstants$HitLocationTypes HIT_IN_THE_FRONT;
    public static final /* enum */ SFSkillConstants$HitLocationTypes HIT_IN_THE_BACK;
    private static final /* synthetic */ SFSkillConstants$HitLocationTypes[] fcB;
    static final /* synthetic */ boolean s;

    public static SFSkillConstants$HitLocationTypes[] values() {
        return (SFSkillConstants$HitLocationTypes[])fcB.clone();
    }

    public static SFSkillConstants$HitLocationTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$HitLocationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$HitLocationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$HitLocationTypes getHitLocationType(int n2) {
        SFSkillConstants$HitLocationTypes[] sFSkillConstants$HitLocationTypesArray = (SFSkillConstants$HitLocationTypes[])SFSkillConstants$HitLocationTypes.class.getEnumConstants();
        if (n2 < 0 || n2 >= sFSkillConstants$HitLocationTypesArray.length) {
            dkh.c(5, "HitLocationTypes", "getHitLocationType() Ordinal is invalid.");
            return null;
        }
        return sFSkillConstants$HitLocationTypesArray[n2];
    }

    public static SFSkillConstants$HitLocationTypes getHitLocationTypeForHitLocation(int n2) {
        switch (n2) {
            case -1: {
                return NO_HIT;
            }
            case 0: {
                return HIT_IN_THE_FRONT;
            }
            case 1: {
                return HIT_IN_THE_BACK;
            }
        }
        dkh.c(5, "HitLocationTypes", "getHitLocationTypeForHitLocation() Invalid hitlocation provided: " + n2);
        if (!s) {
            throw new AssertionError();
        }
        return NO_HIT;
    }

    static {
        s = !arc.class.desiredAssertionStatus();
        NO_HIT = new SFSkillConstants$HitLocationTypes("NO_HIT", 0);
        HIT_IN_THE_FRONT = new SFSkillConstants$HitLocationTypes("HIT_IN_THE_FRONT", 1);
        HIT_IN_THE_BACK = new SFSkillConstants$HitLocationTypes("HIT_IN_THE_BACK", 2);
        fcB = new SFSkillConstants$HitLocationTypes[]{NO_HIT, HIT_IN_THE_FRONT, HIT_IN_THE_BACK};
    }
}

