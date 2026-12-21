// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.util.SFGUID;

public class SFSkillTimer {
    private int xsa = 0;
    private SFSkillConstants$SkillPartTypes xns = null;
    private boolean hbi = true;
    private int xsb = 0;
    private int xsc = 0;
    private boolean xsd = false;
    private SFGUID evk = null;
    private double shd = 0.0;

    public int jaf() {
        return this.xsa;
    }

    public void cbm(int n) {
        this.xsa = n;
    }

    public SFSkillConstants$SkillPartTypes iyq() {
        return this.xns;
    }

    public void aal(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.xns = sFSkillConstants$SkillPartTypes;
    }

    public boolean cdz() {
        return this.hbi;
    }

    public void afg(boolean bl) {
        this.hbi = bl;
    }

    public int jag() {
        return this.xsb;
    }

    public void cbn(int n) {
        this.xsb = n;
    }

    public int jah() {
        return this.xsc;
    }

    public void cbo(int n) {
        this.xsc = n;
    }

    public boolean jai() {
        return this.xsd;
    }

    public SFGUID jaj() {
        return this.evk;
    }

    public void bbw(SFGUID sFGUID) {
        this.evk = sFGUID;
    }

    public double jak() {
        return this.shd;
    }

    public final SFSkillTimer jal() {
        SFSkillTimer sFSkillTimer;
        block2: {
            sFSkillTimer = null;
            try {
                Class<?> clazz = this.getClass();
                sFSkillTimer = (SFSkillTimer)clazz.newInstance();
                this.aab(sFSkillTimer);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFSkillTimer", "createCopy() Unable to create copy of skilltimer.");
                nhv.aav(5, "SFSkillTimer", "createCopy() Exception: " + String.valueOf(exception));
                if (xse) break block2;
                throw new AssertionError();
            }
        }
        return sFSkillTimer;
    }

    public boolean jam() {
        switch (this.xsa) {
            case 2: 
            case 3: {
                return true;
            }
        }
        return false;
    }

    public final void afh(double d) {
        assert (!this.xsd);
        assert (this.evk == null);
        assert (this.shd == 0.0);
        assert (d > 0.0);
        this.xsd = true;
        this.shd = d;
    }

    public final void jan() {
        this.xsd = false;
        this.evk = null;
        this.shd = 0.0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillTimer: Timer='");
        stringBuilder.append(eax.chg(this.xsa));
        stringBuilder.append("' SkillPart='");
        stringBuilder.append(this.xns.name());
        stringBuilder.append("' TimerLengthSkillFunction='");
        stringBuilder.append(SFSkillFunctionConstants.anp(this.xsb));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public void aab(SFSkillTimer sFSkillTimer) {
        sFSkillTimer.cbm(this.xsa);
        sFSkillTimer.aal(this.xns);
        sFSkillTimer.afg(this.hbi);
        sFSkillTimer.cbn(this.xsb);
        sFSkillTimer.cbo(this.xsc);
    }
}

