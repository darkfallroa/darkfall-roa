// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class cqj {
    public int gpk = 0;
    public SFGUID eiy = null;
    public int ResourceType = 0;
    public String FirstName = null;
    public String LastName = null;
    public String fjk = null;
    public String han = null;
    public nkh ozw = null;
    public SFColorRGBA Color = null;
    public int dak = 0;
    public float jhb = 0.0f;
    public float MaxHealth = 0.0f;
    public float jia = 0.0f;
    public float bjdg = 0.0f;
    public float jhk = 0.0f;
    public float cezg = 0.0f;
    public int cnre = 0;
    public final int[] cnrf = new int[8];
    public cqe qss = null;
    public boolean plc = false;

    public final boolean guw() {
        if (this.FirstName == null) {
            return false;
        }
        if (this.LastName == null) {
            return false;
        }
        if (this.ozw == null) {
            return false;
        }
        if (this.Color == null) {
            return false;
        }
        if (this.jhb <= 0.0f) {
            return false;
        }
        if (this.MaxHealth < this.jhb) {
            return false;
        }
        return this.qss.qsb != null;
    }

    public cqk gux() {
        assert (this.plc);
        cqk cqk2 = new cqk();
        cqk2.eiy = this.eiy;
        cqk2.qsb = this.qss.qsb;
        if (this.fjk != null && this.han != null) {
            cqk2.qsu = new nly(this.fjk);
            cqk2.qsv = new nly(this.han);
        }
        cqk2.qsw = this.ozw;
        cqk2.Color = this.Color;
        cqk2.dak = this.dak;
        cqk2.jhb = this.jhb;
        cqk2.MaxHealth = this.MaxHealth;
        cqk2.jia = this.jia;
        cqk2.bjdg = this.bjdg;
        cqk2.jhk = this.jhk;
        cqk2.cezg = this.cezg;
        cqk2.cnre = this.cnre;
        cqk2.cnrg = this.cnre > 0 && this.cnre < this.cnrf.length ? this.cnrf[this.cnre] : 0;
        return cqk2;
    }
}

