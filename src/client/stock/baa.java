// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class baa {
    public static final float hjb = -3.0f;
    public static final float hjc = -2.0f;
    public static final int hjd = 1;
    public static final int hje = 2;
    public static final int hjf = 4;
    private SFGUID GUID = null;
    private double hjg = 0.0;
    private int hjh = 0;
    private int hji = 0;
    private int hjj = 0;
    private SFGUID hjk = null;
    private int hjl = 0;
    private int hjm = 0;
    private int EffectType = 0;
    private boolean egp = false;
    private boolean hjn = false;
    private boolean drr = false;
    private int hjo = 0;
    private SFGUID dny = null;
    private int SpecialEffectType = 0;
    private SFGUID hjp = null;

    public final SFGUID cik() {
        assert (this.GUID != null);
        return this.GUID;
    }

    public final void aiu(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.GUID == null);
        this.GUID = sFGUID;
    }

    public final double cil() {
        return this.hjg;
    }

    public final void abc(double d) {
        this.hjg = d;
    }

    public final int cim() {
        return this.hjh;
    }

    public final void aou(int n) {
        this.hjh = n;
    }

    public final int cin() {
        return this.hji;
    }

    public final void aov(int n) {
        this.hji = n;
    }

    public final int cio() {
        return this.hjj;
    }

    public final void aow(int n) {
        this.hjj = n;
    }

    public final SFGUID cip() {
        return this.hjk;
    }

    public final void aiv(SFGUID sFGUID) {
        this.hjk = sFGUID;
    }

    public final int ciq() {
        return this.hjl;
    }

    public final void aox(int n) {
        assert (n > 0);
        this.hjl = n;
    }

    public final int cir() {
        return this.hjm;
    }

    public final void aoy(int n) {
        this.hjm = n;
    }

    public boolean cis() {
        return this.egp;
    }

    public void adv(boolean bl) {
        this.egp = bl;
    }

    public boolean isAdmin() {
        return this.hjn;
    }

    public void afm(boolean bl) {
        this.hjn = bl;
    }

    public boolean bas() {
        return this.drr;
    }

    public void adc(boolean bl) {
        this.drr = bl;
    }

    public final int cit() {
        return this.EffectType;
    }

    public final void aoz(int n) {
        this.EffectType = n;
    }

    public final int ciu() {
        return this.hjo;
    }

    public final void apa(int n) {
        this.hjo = n;
    }

    public final SFGUID civ() {
        return this.dny;
    }

    public final void aiw(SFGUID sFGUID) {
        this.dny = sFGUID;
    }

    public final int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public final void setSpecialEffectType(int n) {
        this.SpecialEffectType = n;
    }

    public final SFGUID ciw() {
        return this.hjp;
    }

    public final void aix(SFGUID sFGUID) {
        this.hjp = sFGUID;
    }

    public final baa cix() {
        baa baa2;
        block2: {
            baa2 = null;
            try {
                Class<?> clazz = this.getClass();
                baa2 = (baa)clazz.newInstance();
                this.aag(baa2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFModifier", "createCopy() Unable to create copy of modifier.");
                nhv.aav(5, "SFModifier", "createCopy() Exception: " + String.valueOf(exception));
                if (hjq) break block2;
                throw new AssertionError();
            }
        }
        return baa2;
    }

    public final boolean equals(Object object) {
        assert (this.GUID != null);
        if (object instanceof baa) {
            baa baa2 = (baa)object;
            assert (baa2.cik() != null);
            return this.GUID.equals(baa2.cik());
        }
        assert (false);
        return false;
    }

    public final String ciy() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    public final String ciz() {
        return bac.apg(this.hjh);
    }

    public final String cja() {
        return SFSpecialEffectConstants.cch(this.SpecialEffectType);
    }

    public final boolean cjb() {
        return (this.hji & 1) > 0;
    }

    public final boolean cjc() {
        return this.hjg == -3.0;
    }

    public final boolean cjd() {
        return (this.hji & 2) > 0;
    }

    public final boolean cje() {
        if (this.hjg <= 0.0) {
            return false;
        }
        return !this.cjb();
    }

    public final boolean cjf() {
        return (this.hji & 4) > 0;
    }

    public final boolean cjg() {
        return this.hjg == -2.0;
    }

    protected void aag(baa baa2) {
        baa2.abc(this.hjg);
        baa2.aou(this.hjh);
        baa2.aov(this.hji);
        baa2.aow(this.hjj);
        baa2.aoz(this.EffectType);
        baa2.setSpecialEffectType(this.SpecialEffectType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFModifier: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ExpirationTime=");
        stringBuilder.append(this.hjg);
        stringBuilder.append(" Layer='");
        stringBuilder.append(this.ciz());
        stringBuilder.append("' ModifierConfigType=");
        stringBuilder.append(this.hji);
        stringBuilder.append(" NumberOfTicks=");
        stringBuilder.append(this.hjj);
        stringBuilder.append(" CauseSkillType='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.hjm));
        stringBuilder.append("' EffectType='");
        stringBuilder.append(SFGamelogicInfo.sbv().dww(this.EffectType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

