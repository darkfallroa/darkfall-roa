// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class igd {
    public static final float iOZ = -3.0f;
    public static final float iPa = -2.0f;
    public static final int iPb = 1;
    public static final int iPc = 2;
    public static final int iPd = 4;
    private SFGUID GUID = null;
    private double iPe = 0.0;
    private int iPf = 0;
    private int dva = 0;
    private int iPg = 0;
    private SFGUID IW = null;
    private int NG = 0;
    private int IY = 0;
    private int EffectType = 0;
    private int hQ = 0;
    private SFGUID dD = null;
    private int SpecialEffectType = 0;
    private SFGUID kl = null;

    public final SFGUID getGUID() {
        assert (this.GUID != null);
        return this.GUID;
    }

    public final void setGUID(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.GUID == null);
        this.GUID = sFGUID;
    }

    public final double bDA() {
        return this.iPe;
    }

    public final void bm(double d2) {
        this.iPe = d2;
    }

    public final int We() {
        return this.iPf;
    }

    public final void Cb(int n2) {
        this.iPf = n2;
    }

    public final int aaB() {
        return this.dva;
    }

    public final void kF(int n2) {
        this.dva = n2;
    }

    public final int bDB() {
        return this.iPg;
    }

    public final void Cc(int n2) {
        this.iPg = n2;
    }

    public final SFGUID bDC() {
        return this.IW;
    }

    public final void jU(SFGUID sFGUID) {
        this.IW = sFGUID;
    }

    public final int bDD() {
        return this.NG;
    }

    public final void Cd(int n2) {
        assert (n2 > 0);
        this.NG = n2;
    }

    public final int bDE() {
        return this.IY;
    }

    public final void Ce(int n2) {
        this.IY = n2;
    }

    public final int es() {
        return this.EffectType;
    }

    public final void ab(int n2) {
        this.EffectType = n2;
    }

    public final int BO() {
        return this.hQ;
    }

    public final void lR(int n2) {
        this.hQ = n2;
    }

    public final SFGUID bb() {
        return this.dD;
    }

    public final void g(SFGUID sFGUID) {
        this.dD = sFGUID;
    }

    public final int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public final void setSpecialEffectType(int n2) {
        this.SpecialEffectType = n2;
    }

    public final SFGUID ayd() {
        return this.kl;
    }

    public final void fL(SFGUID sFGUID) {
        this.kl = sFGUID;
    }

    public final igd bDF() {
        igd igd2;
        block2: {
            igd2 = null;
            try {
                Class<?> clazz = this.getClass();
                igd2 = (igd)clazz.newInstance();
                this.a(igd2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFModifier", "createCopy() Unable to create copy of modifier.");
                dkh.c(5, "SFModifier", "createCopy() Exception: " + exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return igd2;
    }

    public final boolean equals(Object object) {
        assert (this.GUID != null);
        if (object instanceof igd) {
            igd igd2 = (igd)object;
            assert (igd2.getGUID() != null);
            return this.GUID.equals(igd2.getGUID());
        }
        assert (false);
        return false;
    }

    public final String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    public final String WZ() {
        return iwi.Ee(this.iPf);
    }

    public final String getSpecialEffectName() {
        return lut.N(this.SpecialEffectType);
    }

    public final boolean bDG() {
        return (this.dva & 1) > 0;
    }

    public final boolean bBE() {
        return this.iPe == -3.0;
    }

    public final boolean bDH() {
        return (this.dva & 2) > 0;
    }

    public final boolean bDI() {
        if (this.iPe <= 0.0) {
            return false;
        }
        return !this.bDG();
    }

    public final boolean bDJ() {
        return (this.dva & 4) > 0;
    }

    public final boolean btN() {
        return this.iPe == -2.0;
    }

    protected void a(igd igd2) {
        igd2.bm(this.iPe);
        igd2.Cb(this.iPf);
        igd2.kF(this.dva);
        igd2.Cc(this.iPg);
        igd2.ab(this.EffectType);
        igd2.setSpecialEffectType(this.SpecialEffectType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFModifier: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ExpirationTime=");
        stringBuilder.append(this.iPe);
        stringBuilder.append(" Layer='");
        stringBuilder.append(this.WZ());
        stringBuilder.append("' ModifierConfigType=");
        stringBuilder.append(this.dva);
        stringBuilder.append(" NumberOfTicks=");
        stringBuilder.append(this.iPg);
        stringBuilder.append(" CauseSkillType='");
        stringBuilder.append(hsj.bvK().getName(this.IY));
        stringBuilder.append("' EffectType='");
        stringBuilder.append(hsj.bvG().getName(this.EffectType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

