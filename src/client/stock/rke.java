// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;

public final class rke {
    public static final int cnib = 0;
    public static final int cnic = 1;
    public static final int cnid = 2;
    private int cnie = 0;
    private long cnif = -1L;
    private long cnig = 0L;
    private int cnih = 0;

    public int wup() {
        return this.cnie;
    }

    public int anh(int n, int n2) {
        if (n <= 0) {
            return 2;
        }
        long l = (long)this.cnie + (long)n;
        if (l > Integer.MAX_VALUE || n2 > 0 && l > (long)n2) {
            return 1;
        }
        this.cnie = (int)l;
        return 0;
    }

    public void eye(int n) {
        this.cnih = this.cnie = Math.max(0, n);
        this.cnif = -1L;
        this.cnig = 0L;
    }

    public void wdb() {
        this.cnif = -1L;
        this.cnig = 0L;
    }

    public boolean aer(long l) {
        if (this.cnie <= 0) {
            this.cnif = l;
            return false;
        }
        if (this.cnif < 0L || l < this.cnif) {
            this.cnif = l;
            return false;
        }
        long l2 = l - this.cnif + this.cnig;
        this.cnif = l;
        long l3 = l2 / 1000L;
        this.cnig = l2 % 1000L;
        if (l3 <= 0L) {
            return false;
        }
        this.cnie = (int)Math.max(0L, (long)this.cnie - l3);
        return this.cnie == 0;
    }

    public boolean eyf(int n) {
        return this.cnie > this.cnih || this.cnie == 0 && this.cnih != 0 || this.cnih - this.cnie >= Math.max(1, n);
    }

    public void wuq() {
        this.cnih = this.cnie;
    }

    public static float aaa(boolean bl, int n, float f) {
        return bl && n > 0 && f > 0.0f ? 1.0f + f : 1.0f;
    }

    public static boolean aaa(SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes) {
        return sFSkillConstants$XPGainParamTypes == SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_ATTACK || sFSkillConstants$XPGainParamTypes == SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_MONSTER_ATTACK || sFSkillConstants$XPGainParamTypes == SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_RESISTED;
    }

    public static float aaa(float f, float f2, SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes) {
        if (f2 <= 1.0f || !rke.aaa(sFSkillConstants$XPGainParamTypes)) {
            return f;
        }
        return (f + f2 - 1.0f) / f2;
    }

    public static boolean aan(boolean bl, int n) {
        return bl && n > 0;
    }
}

