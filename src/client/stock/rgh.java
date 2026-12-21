// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rgh {
    private static final rgl cmom = new rgi();
    public static final float cmon = 6.0f;
    public static final float cmoo = 2.0f;
    public static final double cmop = 1.0;
    private static int nhc = 1511915520;
    private final ekm cmoq;
    private final SFGUID saj;
    final rgk cmor;
    final rgm cmos;
    private final rgl cmot;
    private SFGUID afua = null;
    private int cmou = 0;
    boolean cmov = false;
    private double cmow = 0.0;
    private int cmox = Integer.MIN_VALUE;
    float cmoy = 0.0f;
    nip cmoz = null;
    boolean cmpa = false;
    private final rgo cmpb = new rgj(this);

    public rgh(ekm ekm2, SFGUID sFGUID, rgk rgk2) {
        this.cmoq = ekm2;
        this.saj = sFGUID;
        this.cmor = rgk2;
        this.cmos = new rgm(ekm2, sFGUID, this.cmpb);
        this.cmot = cmom;
    }

    public rgh(ekm ekm2, SFGUID sFGUID, rgk rgk2, rgp rgp2, rgl rgl2) {
        this.cmoq = ekm2;
        this.saj = sFGUID;
        this.cmor = rgk2;
        this.cmos = new rgm(ekm2, sFGUID, this.cmpb, rgp2);
        this.cmot = rgl2;
    }

    public void bmb() {
        this.stop();
        SFVector3 sFVector3 = this.cmor.wqd();
        if (sFVector3 == null) {
            return;
        }
        this.cmpa = false;
        this.cmos.abh(sFVector3, this.cmor.wqe());
    }

    public void stop() {
        this.cmos.stop();
        if (this.cmov) {
            this.wpz();
        }
        this.wqa();
    }

    public void wps() {
        this.cmos.stop();
        this.wqa();
    }

    public boolean wpt() {
        return this.cmov;
    }

    public boolean wpu() {
        return this.cmos.isActive();
    }

    public boolean wpv() {
        return this.cmos.wqf();
    }

    public SFGUID wpw() {
        return this.afua;
    }

    public boolean aaa(SFResponseBase sFResponseBase) {
        return this.cmos.aaa(sFResponseBase);
    }

    public boolean aai(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null || sFMessageBase.kor() != 5636) {
            return false;
        }
        gdw gdw2 = (gdw)sFMessageBase;
        if (this.cmou == 0 || gdw2.hqo() != this.cmou) {
            return false;
        }
        this.cmou = 0;
        if (!this.cmos.wqf() || gdw2.nla == null) {
            return true;
        }
        this.afua = gdw2.nla;
        this.wpy();
        return true;
    }

    public void aek(double d) {
        if (this.cmov && d - this.cmow >= 1.0) {
            this.wpy();
        }
    }

    void wpx() {
        SFGUID sFGUID = this.cmos.wqh();
        if (sFGUID == null || this.afua != null || this.cmou != 0) {
            return;
        }
        SFGUID sFGUID2 = this.cmot.buv(sFGUID);
        gdv gdv2 = (gdv)this.cmoq.aap(5635, this.saj, sFGUID2);
        gdv2.cqr(1);
        gdv2.aiwr = true;
        this.cmou = nhc++;
        gdv2.blt(this.cmou);
        this.cmoq.abd(gdv2);
    }

    private void wpy() {
        nip nip2 = this.cmos.wqk();
        if (this.afua == null || nip2 == null) {
            return;
        }
        int n = this.wqb();
        nip nip3 = new nip(n, this.cmor.wqd(), this.cmor.wqe(), true);
        nip nip4 = new nip(nip2, n, true);
        this.aaa(nip3, this.afua, nip4);
        this.cmov = true;
        this.cmow = this.cmoq.fcs().TotalTime;
    }

    void wpz() {
        nip nip2 = new nip(this.wqb(), this.cmor.wqd(), this.cmor.wqe(), true);
        this.aaa(nip2, null, null);
        this.cmov = false;
    }

    void wqa() {
        this.cmov = false;
        this.afua = null;
        this.cmou = 0;
    }

    private int wqb() {
        int n = nsl.ajp(this.cmoq.fcs().TotalTime);
        if (n <= this.cmox) {
            n = this.cmox + 1;
        }
        this.cmox = n;
        return n;
    }

    private void aaa(nip nip2, SFGUID sFGUID, nip nip3) {
        SFGUID sFGUID2 = this.cmor.wqc();
        if (sFGUID2 == null || nip2 == null) {
            return;
        }
        SFGUID sFGUID3 = net.boyy;
        if (sFGUID2.getNodeID() != this.saj.getNodeID()) {
            sFGUID3 = net.acu(net.boyy, sFGUID2.getNodeID());
        }
        heb heb2 = (heb)this.cmoq.aap(12041, sFGUID2, sFGUID3);
        heb2.afnn = 12;
        heb2.pql = nip2;
        heb2.chzf = sFGUID;
        heb2.chzg = nip3;
        this.cmoq.abd(heb2);
    }
}

