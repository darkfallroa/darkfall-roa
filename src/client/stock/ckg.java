// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ckg {
    private static final boolean ppy = true;
    private SFVector3 ppz = null;
    private nir pqa = null;
    private SFVector3 pqb = null;
    private nir pqc = null;
    private SFVector3 pqd = null;
    private nir pqe = null;
    private double StartTime = 0.0;
    private double pqf = 0.0;
    private cjc dhq = null;
    private boolean pqg = false;
    private SFVector3 pqh = new SFVector3();
    private nir pqi = new nir();
    private int hal = -1;
    private ekm MessageDelegator = null;
    private boolean ServerObject = true;
    private boolean pqj = false;
    private ckd pqk = null;
    private nip pql = null;
    private boolean aih = true;
    private ckh pqm = null;

    public void cleanUp() {
        if (this.pqm != null) {
            this.pqm.cleanUp();
            this.pqm = null;
        }
        if (this.pqk != null) {
            this.MessageDelegator.aoi(this.pqk.getGUID());
            this.pqk = null;
        }
    }

    public void aaa(String string, int n, String string2, int n2) {
        assert (this.pqm != null);
        this.pqm.aal(string, n);
        this.pqm.aak(string2, n2);
    }

    public void aac(int n, int n2, int n3, int n4) {
        assert (this.dhq != null);
        assert (this.MessageDelegator != null);
        if (this.pqm == null) {
            this.pqm = new ckh();
        }
        this.pqm.bei(n);
        this.pqm.bel(n2);
        this.pqm.bej(n3);
        this.pqm.bek(n4);
        this.pqm.aad(this.dhq);
        this.pqm.setMessageDelegator(this.MessageDelegator);
    }

    public void initialize() {
        this.pqg = false;
        this.hal = 0;
        if (this.ServerObject) {
            return;
        }
        assert (this.dhq != null);
        if (this.pqk != null) {
            this.MessageDelegator.aoi(this.pqk.getGUID());
            this.pqk = null;
        }
        this.pqk = new ckd(this.dhq);
        this.pqk.setGUID(this.MessageDelegator.kbu());
        this.pqk.amo(true);
        this.pqk.adt(this.ppz);
        this.pqk.aak(this.pqa);
        this.pqk.setStartTime(this.StartTime);
        this.pqk.adv(this.pqd);
        this.pqk.aal(this.pqe);
        this.pqk.adz(this.StartTime + this.pqf);
        this.pqk.setInterpolationType(0);
        if (this.pqb == null) {
            this.MessageDelegator.aaa(this.pqk);
            this.pqk.gds();
        }
        this.pql = new nip();
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.dhq != null);
        assert (this.ppz != null);
        assert (this.pqa != null);
        assert (this.pqd != null);
        assert (this.pqe != null);
        assert (this.MessageDelegator != null);
        if (this.pqg) {
            return;
        }
        if (!this.dhq.isReadyToRun()) {
            return;
        }
        if (sFGameTime.TotalTime < this.StartTime) {
            return;
        }
        if (this.ServerObject) {
            this.abh(sFGameTime);
        } else {
            this.abi(sFGameTime);
        }
    }

    public void gdv() {
        if (this.pqg) {
            return;
        }
        if (this.hal < 0) {
            return;
        }
        assert (this.dhq != null);
        assert (this.ppz != null);
        assert (this.pqa != null);
        assert (this.pqd != null);
        assert (this.pqe != null);
        assert (this.MessageDelegator != null);
        nip nip2 = new nip(this.hal + 2, this.pqh, this.pqi, true);
        heb heb2 = (heb)this.MessageDelegator.aap(12041, this.dhq.getGUID(), net.boyy);
        heb2.afnn = 4;
        heb2.pql = nip2;
        this.MessageDelegator.abd(heb2);
        if (this.pqk != null) {
            this.MessageDelegator.aoi(this.pqk.getGUID());
            this.pqk = null;
        }
    }

    private void abh(SFGameTime sFGameTime) {
        int n = nsl.ajp(sFGameTime.TotalTime);
        if (n == this.hal) {
            return;
        }
        this.hal = n;
        float f = (float)((sFGameTime.TotalTime - this.StartTime) / this.pqf);
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            this.pqg = true;
            f = 1.0f;
        }
        if (this.pqb != null) {
            this.pqh = nsh.aab(this.ppz, this.pqb, this.pqd, f);
        } else {
            SFVector3.lerpOut(this.ppz, this.pqd, f, this.pqh);
        }
        this.pqi.aac(this.pqa, this.pqe, f);
        this.dhq.aak(this.pqh, this.pqi);
        if (this.pqj || this.pqg) {
            heb heb2 = (heb)this.MessageDelegator.aap(12041, this.dhq.getGUID(), net.boyy);
            heb2.afnn = 1;
            heb2.Position = this.pqh;
            heb2.Rotation = this.pqi;
            this.MessageDelegator.abd(heb2);
        }
    }

    private void abi(SFGameTime sFGameTime) {
        if (this.aih && this.pqm != null) {
            this.pqm.aam(new SFVector3(this.pqd), new nir(this.pqe));
        }
        this.aih = false;
        float f = (float)((sFGameTime.TotalTime - this.StartTime) / this.pqf);
        f = nhd.aax(f, 0.0f, 1.0f);
        if (this.pqb != null) {
            this.pqh = nsh.aab(this.ppz, this.pqb, this.pqd, f);
        } else {
            SFVector3.lerpOut(this.ppz, this.pqd, f, this.pqh);
        }
        this.pqi.aac(this.pqa, this.pqe, f);
        if (this.dhq != null) {
            if (this.pqb != null) {
                this.dhq.ado(this.pqh);
                this.dhq.aag(this.pqi);
            } else {
                this.dhq.adp(this.pqh);
                this.dhq.aah(this.pqi);
            }
        }
        if (sFGameTime.TotalTime > this.pqf + this.StartTime) {
            nhv.aav(0, "SFMeshObjectAnimator", "doClientAnimation() Done Animating");
            this.pqg = true;
            if (this.pqm != null) {
                this.pqm.adz(this.pqd);
            }
            this.MessageDelegator.aoi(this.pqk.getGUID());
            this.pqk = null;
        }
    }

    private void gdw() {
        assert (!this.ServerObject);
        mjz mjz2 = (mjz)this.MessageDelegator.aae(3341);
        mjz2.bjk(false);
        mjz2.avf(false);
        mjz2.ayg(false);
    }

    public boolean gdx() {
        return this.pqg;
    }

    public void amr(boolean bl) {
        this.pqg = bl;
    }

    public int gdy() {
        return this.hal;
    }

    public void beh(int n) {
        this.hal = n;
    }

    public cjc gdz() {
        return this.dhq;
    }

    public void aad(cjc cjc2) {
        this.dhq = cjc2;
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public double gea() {
        return this.pqf;
    }

    public void aeh(double d) {
        this.pqf = d;
    }

    public SFVector3 geb() {
        return this.ppz;
    }

    public void adw(SFVector3 sFVector3) {
        this.ppz = sFVector3;
    }

    public nir gec() {
        return this.pqa;
    }

    public SFVector3 ged() {
        return this.pqb;
    }

    public void adx(SFVector3 sFVector3) {
        this.pqb = sFVector3;
    }

    public nir gee() {
        return this.pqc;
    }

    public void aam(nir nir2) {
        this.pqc = nir2;
    }

    public void aan(nir nir2) {
        this.pqa = nir2;
    }

    public SFVector3 gef() {
        return this.pqd;
    }

    public void ady(SFVector3 sFVector3) {
        this.pqd = sFVector3;
    }

    public nir geg() {
        return this.pqe;
    }

    public void aao(nir nir2) {
        this.pqe = nir2;
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d) {
        this.StartTime = d;
    }

    public boolean ano() {
        return this.ServerObject;
    }

    public void ams(boolean bl) {
        this.ServerObject = bl;
    }

    public boolean geh() {
        return this.pqj;
    }

    public void amt(boolean bl) {
        this.pqj = bl;
    }
}

