// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class SFObjectStateConstants {
    public static final int qgu = 0;
    public static final String qgv = "Any Value";
    public static final int qgw = 1;
    public static final int qgx = 2;
    public static final int qgy = 3;
    public static final int qgz = 4;
    public static final int qha = 5;
    public static final int qhb = 6;
    public static final int qhc = 7;
    private static final String[] qhd = new String[]{"Undefined ModeType", "ModeType FlyingMode", "ModeType LeaningMode", "ModeType LifeMode", "ModeType MovementMode", "ModeType PostureMode", "ModeType WaterContactMode", "ModeType WeaponMode"};
    public static final int qhe = 1;
    public static final int qhf = 2;
    public static final int qhg = 3;
    public static final int qhh = 4;
    public static final int qhi = 5;
    private static final String[] qhj = new String[]{"Undefined FlyingMode", "FlyingMode Falling", "FlyingMode Flying", "FlyingMode Grounded", "FlyingMode In Water", "FlyingMode Jumping"};
    public static final int qhk = 1;
    public static final int qhl = 2;
    public static final int qhm = 3;
    private static final String[] qhn = new String[]{"Undefined LeaningMode", "LeaningMode Left", "LeaningMode Right", "LeaningMode Straight"};
    public static final int qho = 1;
    public static final int qhp = 2;
    public static final int qhq = 3;
    public static final int qhr = 4;
    public static final int qhs = 5;
    public static final int qht = 6;
    private static final String[] qhu = new String[]{"Undefined LifeMode", "LifeMode Alive", "LifeMode GankMode", "LifeMode Dying", "LifeMode Dead", "LifeMode Limbo", "LifeMode Intermediate"};
    public static final int qhv = 1;
    public static final int qhw = 2;
    public static final int qhx = 3;
    public static final int qhy = 4;
    private static final String[] qhz = new String[]{"Undefined MovementMode", "MovementMode Idle", "MovementMode Slow", "MovementMode Normal", "MovementMode Fast"};
    public static final int qia = 1;
    public static final int qib = 2;
    public static final int qic = 3;
    public static final int qid = 4;
    public static final int qie = 5;
    public static final int qif = 6;
    public static final int qig = 7;
    private static final String[] qih = new String[]{"Undefined PostureMode", "PostureMode Attached", "PostureMode Climbing", "PostureMode Crouching", "PostureMode Mounted", "PostureMode Resting", "PostureMode Standing", "PostureMode Swimming"};
    public static final int qii = 1;
    public static final int qij = 2;
    public static final int qik = 3;
    public static final int qil = 4;
    private static final String[] qim = new String[]{"Undefined WaterContactMode", "WaterContactMode No Water Contact", "WaterContactMode Touching Water", "WaterContactMode On Water Surface", "WaterContactMode Submerged In Water"};
    public static final int qin = 1;
    public static final int qio = 2;
    public static final int qip = 3;
    public static final int qiq = 4;
    private static final String[] qir = new String[]{"Undefined WeaponMode", "WeaponMode Unarmed", "WeaponMode Combat", "WeaponMode Spell", "WeaponMode Tool"};
    public static final int qis = 1;
    public static final int qit = 2;
    public static final int qiu = 3;
    public static final int qiv = 4;
    private static final String[] qiw = new String[]{"Undefined Requirement", "JumpSkillRequirement", "ObjectStateRequirement", "PhysicsStateRequirement", "MovementSkillRequirement"};
    public static final int qix = 1;
    public static final int qiy = 2;
    public static final int qiz = 3;
    public static final int qja = 4;
    public static final int qjb = 5;
    private static final String[] qjc = new String[]{"Undefined PhysicsStateRequirement", "PhysicsStateRequirement Contact", "PhysicsStateRequirement In The Water", "PhysicsStateRequirement LadderContact", "PhysicsStateRequirement Rest", "PhysicsStateRequirement Stable"};
    private static SFObjectStateConstants qjd = new SFObjectStateConstants();

    public static int ann(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getModeType() ModeName is null.");
            return -1;
        }
        int n = qhd.length;
        for (int i = 1; i < n; ++i) {
            if (!qhd[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getModeType() ModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bfx(int n) {
        if (n <= 0 || n >= qhd.length) {
            nhv.aav(5, "SFStateConstants", "getModeName() ModeType is invalid.");
            return null;
        }
        return qhd[n];
    }

    public static int aaj(int n, String string) {
        if (n < 0) {
            nhv.aav(5, "SFObjectStateConstants", "getModeValue() ModeType is invalid.");
            return -1;
        }
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFObjectStateConstants", "getModeValue() ModeValueName is invalid.");
            return -1;
        }
        switch (n) {
            case 1: {
                return SFObjectStateConstants.ano(string);
            }
            case 2: {
                return SFObjectStateConstants.anp(string);
            }
            case 3: {
                return SFObjectStateConstants.anq(string);
            }
            case 4: {
                return SFObjectStateConstants.anr(string);
            }
            case 5: {
                return SFObjectStateConstants.ans(string);
            }
            case 6: {
                return SFObjectStateConstants.ant(string);
            }
            case 7: {
                return SFObjectStateConstants.anu(string);
            }
        }
        nhv.aav(5, "SFObjectStateConstants", "getModeValue() ModeType is invalid: " + n);
        assert (false);
        return -1;
    }

    public static String add(int n, int n2) {
        switch (n) {
            case 1: {
                return SFObjectStateConstants.bfy(n2);
            }
            case 2: {
                return SFObjectStateConstants.bfz(n2);
            }
            case 3: {
                return SFObjectStateConstants.bga(n2);
            }
            case 4: {
                return SFObjectStateConstants.bgb(n2);
            }
            case 5: {
                return SFObjectStateConstants.bgc(n2);
            }
            case 6: {
                return SFObjectStateConstants.bgd(n2);
            }
            case 7: {
                return SFObjectStateConstants.bgg(n2);
            }
        }
        nhv.aav(5, "SFObjectStateConstants", "getModeValueName() ModeType is invalid: " + n);
        assert (false);
        return null;
    }

    public static int ano(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getFlyingMode() FlyingModeName is null.");
            return -1;
        }
        int n = qhj.length;
        for (int i = 1; i < n; ++i) {
            if (!qhj[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getFlyingMode() FlyingModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bfy(int n) {
        if (n <= 0 || n >= qhj.length) {
            nhv.aav(5, "SFObjectStateConstants", "getFlyingModeName() FlyingMode is invalid.");
            return null;
        }
        return qhj[n];
    }

    public static int anp(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getLeaningMode() LeaningModeName is null.");
            return -1;
        }
        int n = qhn.length;
        for (int i = 1; i < n; ++i) {
            if (!qhn[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getLeaningMode() LeaningModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bfz(int n) {
        if (n <= 0 || n >= qhn.length) {
            nhv.aav(5, "SFObjectStateConstants", "getLeaningModeName() LeaningMode is invalid.");
            return null;
        }
        return qhn[n];
    }

    public static int anq(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getLifeMode() LifeModeName is null.");
            return -1;
        }
        int n = qhu.length;
        for (int i = 1; i < n; ++i) {
            if (!qhu[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getLifeMode() LifeModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bga(int n) {
        if (n <= 0 || n >= qhu.length) {
            nhv.aav(5, "SFObjectStateConstants", "getLifeModeName() LifeMode is invalid.");
            return null;
        }
        return qhu[n];
    }

    public static int anr(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getMovementMode() MovementModeName is null.");
            return -1;
        }
        int n = qhz.length;
        for (int i = 1; i < n; ++i) {
            if (!qhz[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getMovementMode() MovementModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bgb(int n) {
        if (n <= 0 || n >= qhz.length) {
            nhv.aav(5, "SFObjectStateConstants", "getMovementModeName() MovementMode is invalid.");
            return null;
        }
        return qhz[n];
    }

    public static int ans(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getPostureMode() PostureModeName is null.");
            return -1;
        }
        int n = qih.length;
        for (int i = 1; i < n; ++i) {
            if (!qih[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getPostureMode() PostureModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bgc(int n) {
        if (n <= 0 || n >= qih.length) {
            nhv.aav(5, "SFObjectStateConstants", "getPostureModeName() PostureMode is invalid.");
            return null;
        }
        return qih[n];
    }

    public static int ant(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getWaterContactMode() WaterContactModeName is null.");
            return -1;
        }
        int n = qim.length;
        for (int i = 1; i < n; ++i) {
            if (!qim[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getWaterContactMode() WaterContactModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bgd(int n) {
        if (n <= 0 || n >= qim.length) {
            nhv.aav(5, "SFObjectStateConstants", "getWaterContactModeName() WaterContactMode is invalid.");
            return null;
        }
        return qim[n];
    }

    public static boolean bge(int n) {
        switch (n) {
            case 1: {
                return true;
            }
            case 2: 
            case 3: 
            case 4: {
                return false;
            }
        }
        nhv.aav(5, "SFObjectStateConstants", "hasNoWaterContact() Invalid watercontactmode provided: " + n);
        assert (false);
        return false;
    }

    public static boolean bgf(int n) {
        switch (n) {
            case 1: 
            case 2: {
                return false;
            }
            case 3: 
            case 4: {
                return true;
            }
        }
        nhv.aav(5, "SFObjectStateConstants", "isInTheWater() Invalid watercontactmode provided: " + n);
        assert (false);
        return false;
    }

    public static int anu(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getWeaponMode() WeaponModeName is null.");
            return -1;
        }
        int n = qir.length;
        for (int i = 1; i < n; ++i) {
            if (!qir[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getWeaponMode() WeaponModeName '" + string + "' is invalid.");
        return -1;
    }

    public static String bgg(int n) {
        if (n <= 0 || n >= qir.length) {
            nhv.aav(5, "SFObjectStateConstants", "getWeaponModeName() WeaponMode is invalid.");
            return null;
        }
        return qir[n];
    }

    public static int anv(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectStateConstants", "getRequirementType() RequirementName is null.");
            return -1;
        }
        int n = qiw.length;
        for (int i = 1; i < n; ++i) {
            if (!qiw[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFObjectStateConstants", "getRequirementType() RequirementName '" + string + "' is invalid.");
        return -1;
    }

    public static String bgh(int n) {
        if (n <= 0 || n >= qiw.length) {
            nhv.aav(5, "SFObjectStateConstants", "getRequirementName() RequirementType is invalid.");
            return null;
        }
        return qiw[n];
    }

    public static String bgi(int n) {
        if (n <= 0 || n >= qjc.length) {
            nhv.aav(5, "SFObjectStateConstants", "getPhysicsStateRequirementName() PhysicsStateRequirementType is invalid.");
            return null;
        }
        return qjc[n];
    }

    private SFObjectStateConstants() {
        this.gom();
        this.gon();
    }

    private void aaa(cmt cmt2) {
        assert (cmt2 != null);
        assert (cmt2.gmp() != null);
        assert (!clz.gla().containsKey((Object)cmt2.gmp()));
        clz.gla().put(cmt2.gmp(), cmt2);
    }

    private void gom() {
        Map map2 = clz.gkz();
        cmi cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.ATTACHED);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1507713));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.CLIMBING);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1310808));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 721172));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 721173));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 721174));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 721175));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.CROUCH_MOVEMENT);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 131091));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 524309));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 524316));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 524315));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 524314));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 524313));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 524312));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 524311));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 524310));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.DEAD);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1442189));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.GANKMODE);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 393293));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MAGIC_SPRINT);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x100191));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MAGIC_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048616));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048620));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048619));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048618));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048617));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MAGIC_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983072));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983079));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983078));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983077));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983076));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983075));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983074));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983073));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_SPRINT);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65597));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048979));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65597));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048647));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048651));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048650));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048649));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048648));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65597));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983103));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983110));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983109));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983108));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983107));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983106));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983105));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983104));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x100191));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048616));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048620));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048619));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048618));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048617));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65566));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983072));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983079));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983078));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983077));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983076));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983075));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983074));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983073));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_SPRINT);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65582));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048978));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65582));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 1048632));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 1048636));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 1048635));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 1048634));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 1048633));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65582));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983088));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983095));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983094));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983093));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983092));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983091));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983090));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983089));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNT_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327937));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 917763));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNT_SWIMMING);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 328075));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262410));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262410));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNT_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327937));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262404));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262405));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327927));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262393));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_SWIMMING);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327927));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 327927));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262395));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327927));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262394));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262395));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNTED_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327918));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 917746));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262397));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNTED_SWIMMING);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327918));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 327918));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262397));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.MOUNTED_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 327918));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 262396));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 262397));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.SWIMMING_NORMAL);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1376551));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 786726));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 786726));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 786728));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 786725));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 786725));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 786725));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 786729));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 786726));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.SWIMMING_FAST);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 1376551));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 786730));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.UNARMED_SPRINT);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x100190));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.UNARMED_RUN);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65539));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 0x10000E));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 0x100012));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 0x100011));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 0x100010));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 0x10000F));
        map2.put(cmi2.qeg, cmi2);
        cmi2 = new cmi(SFObjectStateConstants$ControllerTypes.UNARMED_WALK);
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE, 65539));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD, 983046));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT, 983053));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT, 983052));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT, 983051));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD, 983050));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT, 983049));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT, 983048));
        cmi2.aaa(new cmj(SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT, 983047));
        map2.put(cmi2.qeg, cmi2);
    }

    private void gon() {
        this.aaa(new cmu(SFObjectStateConstants$ControllerTypes.ATTACHED));
        this.aaa(new cmv(SFObjectStateConstants$ControllerTypes.CLIMBING));
        this.aaa(new cmw(SFObjectStateConstants$ControllerTypes.CROUCH_MOVEMENT));
        this.aaa(new cna(SFObjectStateConstants$ControllerTypes.DEAD));
        this.aaa(new cna(SFObjectStateConstants$ControllerTypes.GANKMODE));
        this.aaa(new cmx(SFObjectStateConstants$ControllerTypes.MAGIC_SPRINT));
        this.aaa(new cmy(SFObjectStateConstants$ControllerTypes.MAGIC_RUN));
        this.aaa(new cmz(SFObjectStateConstants$ControllerTypes.MAGIC_WALK));
        this.aaa(new cmx(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_SPRINT));
        this.aaa(new cmy(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN));
        this.aaa(new cmz(SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK));
        this.aaa(new cmx(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT));
        this.aaa(new cmy(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN));
        this.aaa(new cmz(SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK));
        this.aaa(new cmx(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_SPRINT));
        this.aaa(new cmy(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN));
        this.aaa(new cmz(SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK));
        this.aaa(new cnb(SFObjectStateConstants$ControllerTypes.MOUNT_RUN));
        this.aaa(new cnc(SFObjectStateConstants$ControllerTypes.MOUNT_SWIMMING));
        this.aaa(new cnc(SFObjectStateConstants$ControllerTypes.MOUNT_WALK));
        this.aaa(new cnb(SFObjectStateConstants$ControllerTypes.MOUNTED_LEANING));
        this.aaa(new cnb(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_RUN));
        this.aaa(new cnc(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_SWIMMING));
        this.aaa(new cnc(SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_WALK));
        this.aaa(new cnb(SFObjectStateConstants$ControllerTypes.MOUNTED_RUN));
        this.aaa(new cnc(SFObjectStateConstants$ControllerTypes.MOUNTED_SWIMMING));
        this.aaa(new cnc(SFObjectStateConstants$ControllerTypes.MOUNTED_WALK));
        this.aaa(new cnd(SFObjectStateConstants$ControllerTypes.SWIMMING_FAST));
        this.aaa(new cne(SFObjectStateConstants$ControllerTypes.SWIMMING_NORMAL));
        this.aaa(new cmx(SFObjectStateConstants$ControllerTypes.UNARMED_SPRINT));
        this.aaa(new cmy(SFObjectStateConstants$ControllerTypes.UNARMED_RUN));
        this.aaa(new cmz(SFObjectStateConstants$ControllerTypes.UNARMED_WALK));
    }
}

