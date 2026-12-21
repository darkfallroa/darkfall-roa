// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rgm {
    public static final float cmpd = 1.5f;
    public static final float cmpe = 6.0f;
    public static final float cmpf = 0.2f;
    public static final int cmpg = 10;
    private static final int cmph = 0;
    private static final int cmpi = 1;
    private static final int cmpj = 2;
    private static final int cmpk = 3;
    private final ekm cmpl;
    private final SFGUID cmpm;
    private final rgo cmpn;
    private final rgp cmpo;
    private int State = 0;
    private nip cmpp = null;
    private nip cmpq = null;
    private SFGUID cmpr = null;
    private SFGUID cmps = null;
    private SFGUID psc = null;
    private SFGUID cmpt = null;
    private SFGUID cmpu = null;
    private SFGUID cmpv = null;
    private int cmpw = -1;
    private String cmpx = null;

    public rgm(ekm ekm2, SFGUID sFGUID, rgo rgo2) {
        this(ekm2, sFGUID, rgo2, new rgn());
    }

    public rgm(ekm ekm2, SFGUID sFGUID, rgo rgo2, rgp rgp2) {
        this.cmpl = ekm2;
        this.cmpm = sFGUID;
        this.cmpn = rgo2;
        this.cmpo = rgp2;
    }

    public void abh(SFVector3 sFVector3, nir nir2) {
        this.stop();
        this.cmpx = null;
        this.cmpp = new nip(-1, sFVector3, nir2 != null ? nir2 : new nir(), true);
        mhp mhp2 = (mhp)this.cmpl.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(true);
        mhp2.afs = this.cmpm;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(new SFVector3(sFVector3.x, sFVector3.y + 1.5f, sFVector3.z));
        mhp2.agl(new SFVector3(0.0f, -1.0f, 0.0f));
        mhp2.setLength(6.0f);
        this.cmpr = mhp2.GUID;
        this.State = 1;
        this.cmpl.aaa(mhp2);
    }

    public void stop() {
        if (this.psc != null) {
            this.abn(2, this.psc);
        }
        this.State = 0;
        this.cmpq = null;
        this.cmpr = null;
        this.psc = null;
        this.cmpt = null;
        this.cmpv = null;
        this.cmpw = -1;
    }

    public boolean wqf() {
        return this.State == 3;
    }

    public boolean isActive() {
        return this.State != 0;
    }

    public SFGUID wqg() {
        return this.cmpt;
    }

    public SFGUID wqh() {
        return this.cmpv;
    }

    public String wqi() {
        return this.cmpx;
    }

    public int wqj() {
        return this.cmpw;
    }

    public nip wqk() {
        return this.cmpq;
    }

    public boolean aaa(SFResponseBase sFResponseBase) {
        if (sFResponseBase == null || sFResponseBase.qvs() == null) {
            return false;
        }
        SFGUID sFGUID = sFResponseBase.qvs();
        boolean bl = this.cmps != null && sFGUID.equals(this.cmps) || this.psc != null && (sFGUID.equals(this.psc) || this.psc.equals(sFResponseBase.gau()));
        switch (sFResponseBase.roa()) {
            case 4866: {
                if (this.cmpr == null || !sFGUID.equals(this.cmpr)) {
                    return false;
                }
                this.cmpr = null;
                this.aah((mrn)sFResponseBase);
                return true;
            }
            case 512: {
                if (this.cmps == null || !sFGUID.equals(this.cmps)) {
                    return false;
                }
                this.aag(sFResponseBase);
                return true;
            }
            case 516: {
                if (!bl) {
                    return false;
                }
                this.aac((mtk)sFResponseBase);
                return true;
            }
            case 522: {
                if (!bl) {
                    return false;
                }
                boolean bl2 = this.State != 0;
                this.cmps = null;
                this.stop();
                if (bl2) {
                    this.cmpn.aaa(this, true);
                }
                return true;
            }
        }
        return false;
    }

    private void aah(mrn mrn2) {
        if (this.State != 1) {
            return;
        }
        int n = -1;
        if (mrn2.kph() == 0 && mrn2.ResourceTypes != null && mrn2.ajev != null && mrn2.bldl != null) {
            for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
                if (i >= mrn2.ajev.length || mrn2.ajev[i] == null || i >= mrn2.bldl.length || !this.cmpo.ewc(mrn2.ResourceTypes[i]) || n >= 0 && !(mrn2.bldl[i] < mrn2.bldl[n])) continue;
                n = i;
            }
        }
        if (n < 0) {
            this.State = 0;
            this.cmpn.aaa(this, false);
            return;
        }
        this.cmpt = mrn2.ajev[n];
        this.cmpv = mrn2.bncs != null && n < mrn2.bncs.length ? mrn2.bncs[n] : null;
        this.cmpw = mrn2.ResourceTypes[n];
        this.cmpu = this.cmpt;
        mnc mnc2 = (mnc)this.cmpl.aae(517);
        mnc2.blu(this.cmpm);
        mnc2.dth(1);
        mnc2.dti(3);
        mnc2.dtj(1);
        mnc2.dtk(1);
        mnc2.ayg(true);
        mnc2.bll(this.cmpt);
        mnc2.bjk(true);
        mnc2.bni(true);
        mnc2.apw(this.cmpt);
        mnc2.apf(0.0f);
        mnc2.apg(0.0f);
        mnc2.axj(0.2f);
        mnc2.cby(10);
        this.cmps = mnc2.GUID;
        this.State = 2;
        this.cmpl.aaa(mnc2);
    }

    private void aag(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0 || sFResponseBase.gau() == null) {
            this.cmps = null;
            if (this.State != 0) {
                this.stop();
                this.cmpn.aaa(this, false);
            }
            return;
        }
        if (this.State == 0) {
            this.abn(2, sFResponseBase.gau());
            this.cmps = null;
            return;
        }
        this.psc = sFResponseBase.gau();
    }

    private void aac(mtk mtk2) {
        if (this.State == 0 || mtk2.getPosition() == null || mtk2.getRotation() == null) {
            return;
        }
        if (this.psc != null) {
            this.abn(4, this.psc);
        }
        nip nip2 = new nip(-1, mtk2.getPosition(), mtk2.getRotation(), false);
        if (this.cmpq == null) {
            this.cmpq = qxp.aaa(this.cmpp, nip2);
            this.State = 3;
            this.cmpn.aaa(this, qxp.aab(this.cmpq, nip2));
            return;
        }
        this.cmpn.aab(this, qxp.aab(this.cmpq, nip2));
    }

    private static String aai(mrn mrn2) {
        StringBuilder stringBuilder = new StringBuilder("probe result=").append(mrn2.kph()).append(" hits=[");
        int n = mrn2.ResourceTypes != null ? mrn2.ResourceTypes.length : 0;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append(i > 0 ? ", " : "").append("type ").append(mrn2.ResourceTypes[i]);
            if (mrn2.bldl == null || i >= mrn2.bldl.length) continue;
            stringBuilder.append(" at ").append(mrn2.bldl[i]);
        }
        return stringBuilder.append(']').toString();
    }

    private void abn(int n, SFGUID sFGUID) {
        mnc mnc2 = (mnc)this.cmpl.aae(517);
        mnc2.dth(n);
        mnc2.dtj(1);
        mnc2.blu(this.cmpm);
        mnc2.bll(sFGUID);
        mnc2.apw(this.cmpu != null ? this.cmpu : sFGUID);
        this.cmpl.aaa(mnc2);
    }
}

