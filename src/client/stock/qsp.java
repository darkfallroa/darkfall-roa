// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qsp {
    final SFGuiManagerDarkfall chmu;
    private final njj chmv;
    final nfr chmw = new nfr();
    final nfr chmx = new nfr();
    qso chmy = null;
    SFGUID chmz = null;
    private static final long chna = 10000L;
    SFGUID chnb = null;
    long chnc = 0L;
    SFGUID chnd = null;
    long chne = 0L;
    private final ndf chnf = new qsq(this);
    private final ndf chng = new qsr(this);

    public qsp(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.chmu = sFGuiManagerDarkfall;
        this.chmv = njj2;
        this.chmv.btpz.aab(true, qso.class, this.chnf);
        this.chmv.btpz.aab(true, qsm.class, this.chng);
    }

    public void dispose() {
        this.chmv.btpz.aab(false, qso.class, this.chnf);
        this.chmv.btpz.aab(false, qsm.class, this.chng);
    }

    public qso vic() {
        return this.chmy;
    }

    public nfr umj() {
        return this.chmw;
    }

    public nfr vid() {
        return this.chmx;
    }

    public void bqv(SFGUID sFGUID) {
        this.aca(sFGUID, true);
    }

    public void btg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.chmz != null && this.chmz.equals(sFGUID)) {
            this.chmu.mkz().chms.mfn();
            return;
        }
        this.aca(sFGUID, false);
    }

    private void aca(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return;
        }
        qsn qsn2 = (qsn)this.chmv.btqa.atl(18765);
        qsn2.aal(this.chmu.bcan);
        qsn2.bfa(net.dgh);
        qsn2.chlz = sFGUID;
        if (bl) {
            this.chnb = sFGUID;
            this.chnc = System.currentTimeMillis();
        }
        this.chmv.btqb.aah(qsn2);
    }

    public void vie() {
        this.chmz = null;
    }

    boolean aaa(SFGUID sFGUID, long l, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return false;
        }
        if (!sFGUID.equals(sFGUID2)) {
            return false;
        }
        return System.currentTimeMillis() - l <= 10000L;
    }

    public void bqw(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        qsl qsl2 = (qsl)this.chmv.btqa.atl(18766);
        qsl2.aal(this.chmu.bcan);
        qsl2.bfa(net.dgh);
        qsl2.chlz = sFGUID;
        this.chnd = sFGUID;
        this.chne = System.currentTimeMillis();
        this.chmv.btqb.aah(qsl2);
    }
}

