// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.util.SFGUID;

public class hda {
    private int bwt = 0;
    private SFSkillConstants$SkillPartTypes ehJ = null;
    private boolean fyc = true;
    private int hUb = 0;
    private int bwu = 0;
    private boolean hUc = false;
    private SFGUID dt = null;
    private double mN = 0.0;

    public int bos() {
        return this.bwt;
    }

    public void yP(int n2) {
        this.bwt = n2;
    }

    public SFSkillConstants$SkillPartTypes alW() {
        return this.ehJ;
    }

    public void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.ehJ = sFSkillConstants$SkillPartTypes;
    }

    public boolean aHw() {
        return this.fyc;
    }

    public void hD(boolean bl2) {
        this.fyc = bl2;
    }

    public int bot() {
        return this.hUb;
    }

    public void yQ(int n2) {
        this.hUb = n2;
    }

    public int bou() {
        return this.bwu;
    }

    public void yR(int n2) {
        this.bwu = n2;
    }

    public boolean bov() {
        return this.hUc;
    }

    public SFGUID Ic() {
        return this.dt;
    }

    public void cy(SFGUID sFGUID) {
        this.dt = sFGUID;
    }

    public double bow() {
        return this.mN;
    }

    public final hda box() {
        hda hda2;
        block2: {
            hda2 = null;
            try {
                Class<?> clazz = this.getClass();
                hda2 = (hda)clazz.newInstance();
                this.a(hda2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFSkillTimer", "createCopy() Unable to create copy of skilltimer.");
                dkh.c(5, "SFSkillTimer", "createCopy() Exception: " + exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return hda2;
    }

    public boolean boy() {
        switch (this.bwt) {
            case 2: 
            case 3: {
                return true;
            }
        }
        return false;
    }

    public final void aL(double d2) {
        assert (!this.hUc);
        assert (this.dt == null);
        assert (this.mN == 0.0);
        assert (d2 > 0.0);
        this.hUc = true;
        this.mN = d2;
    }

    public final void reset() {
        this.hUc = false;
        this.dt = null;
        this.mN = 0.0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillTimer: Timer='");
        stringBuilder.append(lyu.Md(this.bwt));
        stringBuilder.append("' SkillPart='");
        stringBuilder.append(this.ehJ.name());
        stringBuilder.append("' TimerLengthSkillFunction='");
        stringBuilder.append(dzg.nv(this.hUb));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    protected void a(hda hda2) {
        hda2.yP(this.bwt);
        hda2.a(this.ehJ);
        hda2.hD(this.fyc);
        hda2.yQ(this.hUb);
        hda2.yR(this.bwu);
    }
}

