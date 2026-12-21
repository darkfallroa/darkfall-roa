// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;

public class bfo {
    public SFAIMonster iyg;
    private int iyh;
    private double iyi;

    public bfo(int n) {
        this.iyh = n;
    }

    public String toString() {
        return null;
    }

    public SFAIMonster dkb() {
        return this.iyg;
    }

    public double dkc() {
        return this.iyi;
    }

    public boolean dkd() {
        return this.iyg != null && this.iyg.ctc() != null;
    }

    public boolean acd(double d) {
        return this.iyi < d;
    }

    public void aaa(SFAIMonster sFAIMonster) {
        this.iyg = sFAIMonster;
    }

    public void asf(int n) {
        this.iyh = n;
    }

    public void ace(double d) {
        this.iyi = d;
    }

    public void acf(double d) {
        this.iyi = d + (double)this.iyh;
    }
}

