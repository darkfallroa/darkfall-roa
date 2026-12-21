// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$BlockingTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_AND_ROTATION = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_AND_ROTATION", 0);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON", 1);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE", 2);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS", 3);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_AND_JUMPING_EXCEPT_MOVEMENT_SKILLS = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_AND_JUMPING_EXCEPT_MOVEMENT_SKILLS", 4);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS", 5);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ALL_SKILLS_EXCEPT_ROTATION = new SFSkillConstants$BlockingTypes("BLOCK_ALL_SKILLS_EXCEPT_ROTATION", 6);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_NOTHING = new SFSkillConstants$BlockingTypes("BLOCK_NOTHING", 7);
    public static final /* enum */ SFSkillConstants$BlockingTypes BLOCK_ONLY_ITSELF = new SFSkillConstants$BlockingTypes("BLOCK_ONLY_ITSELF", 8);
    private static final /* synthetic */ SFSkillConstants$BlockingTypes[] wqr;

    public static SFSkillConstants$BlockingTypes[] values() {
        return (SFSkillConstants$BlockingTypes[])wqr.clone();
    }

    public static SFSkillConstants$BlockingTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$BlockingTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$BlockingTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static boolean canExistOnlyOne(SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        if (sFSkillConstants$BlockingTypes == null) {
            nhv.aav(5, "BlockingTypes", "canExistOnlyOne() BlockingType is null.");
            return false;
        }
        switch (sFSkillConstants$BlockingTypes.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return true;
            }
            case 7: 
            case 8: {
                return false;
            }
        }
        nhv.aav(5, "BlockingTypes", "canExistOnlyOne() Unhandled BlockingType provided: " + String.valueOf((Object)sFSkillConstants$BlockingTypes));
        return false;
    }

    public static SFSkillConstants$BlockingTypes getBlockingType(String string) {
        if (string == null) {
            nhv.aav(5, "BlockingTypes", "getBlockingType() BlockingName is null.");
            return null;
        }
        SFSkillConstants$BlockingTypes[] sFSkillConstants$BlockingTypesArray = SFSkillConstants$BlockingTypes.values();
        int n = sFSkillConstants$BlockingTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$BlockingTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$BlockingTypesArray[i];
        }
        nhv.aav(5, "BlockingTypes", "getBlockingType() BlockingName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$BlockingTypes[] ipi() {
        return new SFSkillConstants$BlockingTypes[]{BLOCK_ALL_SKILLS_AND_ROTATION, BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON, BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE, BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS, BLOCK_ALL_SKILLS_AND_JUMPING_EXCEPT_MOVEMENT_SKILLS, BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS, BLOCK_ALL_SKILLS_EXCEPT_ROTATION, BLOCK_NOTHING, BLOCK_ONLY_ITSELF};
    }

    static {
        wqr = SFSkillConstants$BlockingTypes.ipi();
    }
}

