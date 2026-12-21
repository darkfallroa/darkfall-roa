// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class bwm {
    public static final int dbK = 0;
    public static final String dbL = "Any Value";
    public static final int dbM = 1;
    public static final int dbN = 2;
    public static final int dbO = 3;
    public static final int dbP = 4;
    public static final int dbQ = 5;
    public static final int dbR = 6;
    public static final int dbS = 7;
    private static final String[] dbT = new String[]{"Undefined ModeType", "ModeType FlyingMode", "ModeType LeaningMode", "ModeType LifeMode", "ModeType MovementMode", "ModeType PostureMode", "ModeType WaterContactMode", "ModeType WeaponMode"};
    public static final int dbU = 1;
    public static final int dbV = 2;
    public static final int dbW = 3;
    public static final int dbX = 4;
    public static final int dbY = 5;
    private static final String[] dbZ = new String[]{"Undefined FlyingMode", "FlyingMode Falling", "FlyingMode Flying", "FlyingMode Grounded", "FlyingMode In Water", "FlyingMode Jumping"};
    public static final int dca = 1;
    public static final int dcb = 2;
    public static final int dcc = 3;
    private static final String[] dcd = new String[]{"Undefined LeaningMode", "LeaningMode Left", "LeaningMode Right", "LeaningMode Straight"};
    public static final int dce = 1;
    public static final int dcf = 2;
    public static final int dcg = 3;
    public static final int dch = 4;
    public static final int dci = 5;
    public static final int dcj = 6;
    private static final String[] dck = new String[]{"Undefined LifeMode", "LifeMode Alive", "LifeMode GankMode", "LifeMode Dying", "LifeMode Dead", "LifeMode Limbo", "LifeMode Intermediate"};
    public static final int dcl = 1;
    public static final int dcm = 2;
    public static final int dcn = 3;
    public static final int dco = 4;
    private static final String[] dcp = new String[]{"Undefined MovementMode", "MovementMode Idle", "MovementMode Slow", "MovementMode Normal", "MovementMode Fast"};
    public static final int dcq = 1;
    public static final int dcr = 2;
    public static final int dcs = 3;
    public static final int dct = 4;
    public static final int dcu = 5;
    public static final int dcv = 6;
    public static final int dcw = 7;
    private static final String[] dcx = new String[]{"Undefined PostureMode", "PostureMode Attached", "PostureMode Climbing", "PostureMode Crouching", "PostureMode Mounted", "PostureMode Resting", "PostureMode Standing", "PostureMode Swimming"};
    public static final int dcy = 1;
    public static final int dcz = 2;
    public static final int dcA = 3;
    public static final int dcB = 4;
    private static final String[] dcC = new String[]{"Undefined WaterContactMode", "WaterContactMode No Water Contact", "WaterContactMode Touching Water", "WaterContactMode On Water Surface", "WaterContactMode Submerged In Water"};
    public static final int dcD = 1;
    public static final int dcE = 2;
    public static final int dcF = 3;
    public static final int dcG = 4;
    private static final String[] dcH = new String[]{"Undefined WeaponMode", "WeaponMode Unarmed", "WeaponMode Combat", "WeaponMode Spell", "WeaponMode Tool"};
    public static final int dcI = 1;
    public static final int dcJ = 2;
    public static final int dcK = 3;
    public static final int dcL = 4;
    private static final String[] dcM = new String[]{"Undefined Requirement", "JumpSkillRequirement", "ObjectStateRequirement", "PhysicsStateRequirement", "MovementSkillRequirement"};
    public static final int dcN = 1;
    public static final int dcO = 2;
    public static final int dcP = 3;
    public static final int dcQ = 4;
    public static final int dcR = 5;
    private static final String[] dcS = new String[]{"Undefined PhysicsStateRequirement", "PhysicsStateRequirement Contact", "PhysicsStateRequirement In The Water", "PhysicsStateRequirement LadderContact", "PhysicsStateRequirement Rest", "PhysicsStateRequirement Stable"};
    private static bwm dcT = new bwm();

    public static int ez(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getModeType() ModeName is null.");
            return -1;
        }
        int n2 = dbT.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dbT[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getModeType() ModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jL(int n2) {
        if (n2 <= 0 || n2 >= dbT.length) {
            dkh.c(5, "SFStateConstants", "getModeName() ModeType is invalid.");
            return null;
        }
        return dbT[n2];
    }

    public static int o(int n2, String string) {
        if (n2 < 0) {
            dkh.c(5, "SFObjectStateConstants", "getModeValue() ModeType is invalid.");
            return -1;
        }
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFObjectStateConstants", "getModeValue() ModeValueName is invalid.");
            return -1;
        }
        switch (n2) {
            case 1: {
                return bwm.eA(string);
            }
            case 2: {
                return bwm.eB(string);
            }
            case 3: {
                return bwm.eC(string);
            }
            case 4: {
                return bwm.eD(string);
            }
            case 5: {
                return bwm.eE(string);
            }
            case 6: {
                return bwm.eF(string);
            }
            case 7: {
                return bwm.eG(string);
            }
        }
        dkh.c(5, "SFObjectStateConstants", "getModeValue() ModeType is invalid: " + n2);
        assert (false);
        return -1;
    }

    public static String N(int n2, int n3) {
        switch (n2) {
            case 1: {
                return bwm.jM(n3);
            }
            case 2: {
                return bwm.jN(n3);
            }
            case 3: {
                return bwm.jO(n3);
            }
            case 4: {
                return bwm.jP(n3);
            }
            case 5: {
                return bwm.jQ(n3);
            }
            case 6: {
                return bwm.jR(n3);
            }
            case 7: {
                return bwm.jU(n3);
            }
        }
        dkh.c(5, "SFObjectStateConstants", "getModeValueName() ModeType is invalid: " + n2);
        assert (false);
        return null;
    }

    public static int eA(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getFlyingMode() FlyingModeName is null.");
            return -1;
        }
        int n2 = dbZ.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dbZ[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getFlyingMode() FlyingModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jM(int n2) {
        if (n2 <= 0 || n2 >= dbZ.length) {
            dkh.c(5, "SFObjectStateConstants", "getFlyingModeName() FlyingMode is invalid.");
            return null;
        }
        return dbZ[n2];
    }

    public static int eB(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getLeaningMode() LeaningModeName is null.");
            return -1;
        }
        int n2 = dcd.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dcd[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getLeaningMode() LeaningModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jN(int n2) {
        if (n2 <= 0 || n2 >= dcd.length) {
            dkh.c(5, "SFObjectStateConstants", "getLeaningModeName() LeaningMode is invalid.");
            return null;
        }
        return dcd[n2];
    }

    public static int eC(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getLifeMode() LifeModeName is null.");
            return -1;
        }
        int n2 = dck.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dck[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getLifeMode() LifeModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jO(int n2) {
        if (n2 <= 0 || n2 >= dck.length) {
            dkh.c(5, "SFObjectStateConstants", "getLifeModeName() LifeMode is invalid.");
            return null;
        }
        return dck[n2];
    }

    public static int eD(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getMovementMode() MovementModeName is null.");
            return -1;
        }
        int n2 = dcp.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dcp[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getMovementMode() MovementModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jP(int n2) {
        if (n2 <= 0 || n2 >= dcp.length) {
            dkh.c(5, "SFObjectStateConstants", "getMovementModeName() MovementMode is invalid.");
            return null;
        }
        return dcp[n2];
    }

    public static int eE(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getPostureMode() PostureModeName is null.");
            return -1;
        }
        int n2 = dcx.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dcx[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getPostureMode() PostureModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jQ(int n2) {
        if (n2 <= 0 || n2 >= dcx.length) {
            dkh.c(5, "SFObjectStateConstants", "getPostureModeName() PostureMode is invalid.");
            return null;
        }
        return dcx[n2];
    }

    public static int eF(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getWaterContactMode() WaterContactModeName is null.");
            return -1;
        }
        int n2 = dcC.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dcC[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getWaterContactMode() WaterContactModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jR(int n2) {
        if (n2 <= 0 || n2 >= dcC.length) {
            dkh.c(5, "SFObjectStateConstants", "getWaterContactModeName() WaterContactMode is invalid.");
            return null;
        }
        return dcC[n2];
    }

    public static boolean jS(int n2) {
        switch (n2) {
            case 1: {
                return true;
            }
            case 2: 
            case 3: 
            case 4: {
                return false;
            }
        }
        dkh.c(5, "SFObjectStateConstants", "hasNoWaterContact() Invalid watercontactmode provided: " + n2);
        assert (false);
        return false;
    }

    public static boolean jT(int n2) {
        switch (n2) {
            case 1: 
            case 2: {
                return false;
            }
            case 3: 
            case 4: {
                return true;
            }
        }
        dkh.c(5, "SFObjectStateConstants", "isInTheWater() Invalid watercontactmode provided: " + n2);
        assert (false);
        return false;
    }

    public static int eG(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getWeaponMode() WeaponModeName is null.");
            return -1;
        }
        int n2 = dcH.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dcH[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getWeaponMode() WeaponModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String jU(int n2) {
        if (n2 <= 0 || n2 >= dcH.length) {
            dkh.c(5, "SFObjectStateConstants", "getWeaponModeName() WeaponMode is invalid.");
            return null;
        }
        return dcH[n2];
    }

    public static int eH(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectStateConstants", "getRequirementType() RequirementName is null.");
            return -1;
        }
        int n2 = dcM.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!dcM[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFObjectStateConstants", "getRequirementType() RequirementName '" + string + "' is invalid.");
        return -1;
    }

    public static String jV(int n2) {
        if (n2 <= 0 || n2 >= dcM.length) {
            dkh.c(5, "SFObjectStateConstants", "getRequirementName() RequirementType is invalid.");
            return null;
        }
        return dcM[n2];
    }

    public static String jW(int n2) {
        if (n2 <= 0 || n2 >= dcS.length) {
            dkh.c(5, "SFObjectStateConstants", "getPhysicsStateRequirementName() PhysicsStateRequirementType is invalid.");
            return null;
        }
        return dcS[n2];
    }

    private bwm() {
        this.Yb();
        this.Yc();
    }

    private void a(faz faz2) {
        assert (faz2 != null);
        assert (faz2.aLO() != null);
        assert (!jcn.bOx().containsKey((Object)faz2.aLO()));
        jcn.bOx().put(faz2.aLO(), faz2);
    }

    private void Yb() {
        Map map2 = jcn.bOw();
        ktu ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.ATTACHED);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1507713));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.CLIMBING);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1310808));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 721172));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 721173));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 721174));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 721175));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.CROUCH_MOVEMENT);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 131091));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 524309));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 524316));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 524315));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 524314));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 524313));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 524312));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 524311));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 524310));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.DEAD);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1442189));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.GANKMODE);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 393293));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MAGIC_SPRINT);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x100191));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MAGIC_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048616));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048620));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048619));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048618));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048617));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MAGIC_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983072));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983079));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983078));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983077));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983076));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983075));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983074));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983073));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_SPRINT);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65597));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048979));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65597));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048647));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048651));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048650));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048649));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048648));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65597));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983103));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983110));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983109));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983108));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983107));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983106));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983105));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983104));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x100191));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048616));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048620));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048619));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048618));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048617));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983072));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983079));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983078));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983077));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983076));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983075));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983074));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983073));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_SPRINT);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65582));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048978));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65582));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048632));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048636));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048635));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048634));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048633));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65582));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983088));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983095));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983094));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983093));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983092));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983091));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983090));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983089));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNT_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327937));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 917763));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNT_SWIMMING);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 328075));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262410));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262410));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNT_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327937));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262404));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262405));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327927));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262393));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_SWIMMING);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327927));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 327927));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262395));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327927));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262394));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262395));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNTED_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327918));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 917746));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262397));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNTED_SWIMMING);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327918));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 327918));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262397));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.MOUNTED_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327918));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262396));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262397));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.SWIMMING_NORMAL);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1376551));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 786726));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 786726));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 786728));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 786725));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 786725));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 786725));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 786729));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 786726));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.SWIMMING_FAST);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1376551));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 786730));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.UNARMED_SPRINT);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x100190));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.UNARMED_RUN);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65539));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x10000E));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 0x100012));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 0x100011));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 0x100010));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 0x10000F));
        map2.put(ktu2.fUc, ktu2);
        ktu2 = new ktu(SFObjectStateConstants$ControllerTypes.UNARMED_WALK);
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65539));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983046));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983053));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983052));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983051));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983050));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983049));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983048));
        ktu2.a(new vz(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983047));
        map2.put(ktu2.fUc, ktu2);
    }

    private void Yc() {
        this.a(new jur(SFObjectStateConstants$ControllerTypes.ATTACHED));
        this.a(new juo(SFObjectStateConstants$ControllerTypes.CLIMBING));
        this.a(new iqh(SFObjectStateConstants$ControllerTypes.CROUCH_MOVEMENT));
        this.a(new bpr(SFObjectStateConstants$ControllerTypes.DEAD));
        this.a(new bpr(SFObjectStateConstants$ControllerTypes.GANKMODE));
        this.a(new mat(SFObjectStateConstants$ControllerTypes.MAGIC_SPRINT));
        this.a(new csk(SFObjectStateConstants$ControllerTypes.MAGIC_RUN));
        this.a(new duv(SFObjectStateConstants$ControllerTypes.MAGIC_WALK));
        this.a(new mat(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_SPRINT));
        this.a(new csk(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN));
        this.a(new duv(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK));
        this.a(new mat(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT));
        this.a(new csk(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN));
        this.a(new duv(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK));
        this.a(new mat(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_SPRINT));
        this.a(new csk(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN));
        this.a(new duv(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK));
        this.a(new ipd(SFObjectStateConstants$ControllerTypes.MOUNT_RUN));
        this.a(new apv(SFObjectStateConstants$ControllerTypes.MOUNT_SWIMMING));
        this.a(new apv(SFObjectStateConstants$ControllerTypes.MOUNT_WALK));
        this.a(new ipd(SFObjectStateConstants$ControllerTypes.MOUNTED_LEANING));
        this.a(new ipd(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_RUN));
        this.a(new apv(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_SWIMMING));
        this.a(new apv(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_WALK));
        this.a(new ipd(SFObjectStateConstants$ControllerTypes.MOUNTED_RUN));
        this.a(new apv(SFObjectStateConstants$ControllerTypes.MOUNTED_SWIMMING));
        this.a(new apv(SFObjectStateConstants$ControllerTypes.MOUNTED_WALK));
        this.a(new lda(SFObjectStateConstants$ControllerTypes.SWIMMING_FAST));
        this.a(new kvv(SFObjectStateConstants$ControllerTypes.SWIMMING_NORMAL));
        this.a(new mat(SFObjectStateConstants$ControllerTypes.UNARMED_SPRINT));
        this.a(new csk(SFObjectStateConstants$ControllerTypes.UNARMED_RUN));
        this.a(new duv(SFObjectStateConstants$ControllerTypes.UNARMED_WALK));
    }
}

