// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dva {
    private SFVector3 ppz = null;
    private nir pqa = null;
    private SFVector3 pqd = null;
    private nir pqe = null;
    private double StartTime = 0.0;
    private double pqf = 0.0;
    private duw znh = null;
    private boolean pqg = false;
    private SFVector3 pqh = new SFVector3();
    private nir pqi = new nir();
    private int hal = -1;
    private ekm MessageDelegator = null;
    private boolean ServerObject = true;
    private boolean pqj = false;
    private boolean aih = true;
    private dvb zni = null;

    public void cleanUp() {
        if (this.zni != null) {
            this.zni.cleanUp();
        }
    }

    public void aaa(String string, int n, int n2, int n3) {
        assert (this.znh != null);
        assert (this.MessageDelegator != null);
        this.zni = new dvb();
        this.zni.bei(n2);
        this.zni.bej(n3);
        this.zni.aab(this.znh);
        this.zni.setMessageDelegator(this.MessageDelegator);
        this.zni.aap(string, n);
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.znh != null);
        assert (this.ppz != null);
        assert (this.pqa != null);
        assert (this.pqd != null);
        assert (this.pqe != null);
        assert (this.MessageDelegator != null);
        if (this.pqg) {
            return;
        }
        if (!this.znh.isReadyToRun()) {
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
        assert (this.znh != null);
        assert (this.ppz != null);
        assert (this.pqa != null);
        assert (this.pqd != null);
        assert (this.pqe != null);
        assert (this.MessageDelegator != null);
        nip nip2 = new nip(this.hal + 2, this.pqh, this.pqi, true);
        heb heb2 = (heb)this.MessageDelegator.aap(12041, this.znh.getGUID(), net.boyy);
        heb2.afnn = 4;
        heb2.pql = nip2;
        this.MessageDelegator.abd(heb2);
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
        SFVector3.lerpOut(this.ppz, this.pqd, f, this.pqh);
        this.pqi.aac(this.pqa, this.pqe, f);
        this.znh.aaw(this.pqh, this.pqi);
    }

    private void abi(SFGameTime sFGameTime) {
        if (this.aih && this.zni != null) {
            this.zni.agd(new SFVector3(this.pqd));
        }
        this.aih = false;
        float f = (float)((sFGameTime.TotalTime - this.StartTime) / this.pqf);
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            this.pqg = true;
            f = 1.0f;
            if (this.zni != null) {
                this.zni.adz(this.pqd);
            }
        }
        SFVector3.lerpOut(this.ppz, this.pqd, f, this.pqh);
        this.pqi.aac(this.pqa, this.pqe, f);
        gda gda2 = (gda)this.MessageDelegator.aap(1025, this.znh.getGUID(), this.znh.getGUID());
        gda2.cqj(8);
        gda2.setPosition(this.pqh);
        gda2.setRotation(this.pqi);
        this.znh.receiveMessage(gda2);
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

    public duw jsz() {
        return this.znh;
    }

    public void aaa(duw duw2) {
        this.znh = duw2;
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

