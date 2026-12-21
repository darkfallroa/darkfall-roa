// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;

public class akt {
    public static final boolean ena = false;
    public static final boolean enb = false;
    public static final boolean enc = true;
    public static final boolean end = false;
    public static final boolean ene = false;
    public static final boolean enf = true;
    public static final boolean eng = true;
    public static final boolean enh = true;
    public static final boolean eni = true;
    public static final boolean enj = true;
    public static final boolean enk = true;
    public static final boolean enl = false;
    public static final boolean enm = false;
    public static final boolean enn = false;
    public static final int eno = 350;
    public static final int enp = 750;
    public static final int enq = 20;
    public static final float enr = 1.0f;
    public static final int ens = 400;
    public static final int ent = 50;
    public static final float enu = 1.0f;
    public static final int env = 100000;
    public static final boolean enw = true;
    private static final int[] enx = new int[0];

    public static boolean aic(int n) {
        int n2 = enx.length;
        for (int i = 0; i < n2; ++i) {
            if (enx[i] != n) continue;
            return false;
        }
        return true;
    }

    public static boolean aid(int n) {
        if (SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wdk) && !SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wdg)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbn)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wdg)) {
            if (SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbg)) {
                return true;
            }
            return n == SFSkillConstants.wbf;
        }
        return false;
    }
}

