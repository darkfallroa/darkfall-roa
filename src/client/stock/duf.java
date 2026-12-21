// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class duf {
    private String ResourceName;
    private int ResourceType;
    private afm[] caq;
    private duf[] zhf;
    private int gjm;
    private dug zhg;
    private int zhh;

    private duf() {
    }

    public duf(int n, afm[] afmArray, int n2, dug dug2, int n3) {
        this.ResourceType = n;
        this.caq = afmArray;
        this.gjm = n2;
        this.zhg = dug2;
        this.zhh = n3;
    }

    public duf(duf duf2) {
        int n;
        this.ResourceName = duf2.ResourceName;
        this.ResourceType = duf2.ResourceType;
        this.gjm = duf2.gjm;
        this.zhg = duf2.zhg;
        this.zhh = duf2.zhh;
        if (duf2.caq != null) {
            this.caq = new afm[duf2.caq.length];
            for (n = 0; n < this.caq.length; ++n) {
                if (duf2.caq[n] == null) continue;
                this.caq[n] = duf2.caq[n].anj();
            }
        }
        if (duf2.zhf != null) {
            this.zhf = new duf[duf2.zhf.length];
            for (n = 0; n < this.zhf.length; ++n) {
                if (duf2.zhf[n] == null) continue;
                this.zhf[n] = duf2.zhf[n].joj();
            }
        }
    }

    public duf joj() {
        return new duf(this);
    }

    public duf(cdi cdi2, dug dug2, int n) {
        this.ResourceType = cdi2.getResourceType();
        this.gjm = cdi2.byd();
        this.caq = new afm[cdi2.fof().size()];
        int n2 = 0;
        for (afm afm2 : cdi2.fof()) {
            this.caq[n2++] = afm2.anj();
        }
        this.zhg = dug2;
        this.zhh = n;
        this.zhf = null;
    }

    public String getResourceName() {
        if (this.ResourceName == null) {
            this.ResourceName = SFGamelogicInfo.sby().dww(this.ResourceType);
            if (this.ResourceName == null) {
                this.ResourceName = "" + this.ResourceType;
            }
        }
        return this.ResourceName;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public dug jok() {
        return this.zhg;
    }

    public void aad(dug dug2) {
        this.zhg = dug2;
    }

    public int jol() {
        return this.zhh;
    }

    public void cdy(int n) {
        this.zhh = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public afm[] bpj() {
        return this.caq;
    }

    public boolean fnz() {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        if (njb2 == null) {
            return false;
        }
        return njb2.fnz();
    }
}

