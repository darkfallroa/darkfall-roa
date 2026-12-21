// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.util.SFVector3;

public class cnv {
    private static final boolean qgi = false;
    private final cnx qgj;
    private boolean qfv = false;
    private boolean qgk = false;
    private float qgl = 0.0f;
    private float qgm = 0.0f;
    private float qgn = 0.0f;
    private SFVector3 qgo = null;
    private double qgp = -1.0;
    private static final double qgq = 0.5;

    public cnv(cnx cnx2) {
        this.qgj = cnx2;
    }

    public boolean gnb() {
        return this.qfv;
    }

    public boolean gmz() {
        return this.qgk;
    }

    public float gne() {
        return this.qgn;
    }

    public void gnf() {
        SFVector3 sFVector3 = this.qgj.gmj().gdz().gav();
        if (this.qgl <= sFVector3.getY()) {
            this.qgl = sFVector3.getY();
        }
    }

    public void adc(int n, int n2) {
        switch (n2) {
            case 1: 
            case 5: {
                this.qgk = true;
                this.qgo = this.qgj.gmj().gdz().gav();
                this.qgl = this.qgo.getY();
                this.qgm = 0.0f;
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                switch (n) {
                    case 1: 
                    case 5: {
                        this.gnf();
                        this.gnh();
                        this.gng();
                    }
                }
                break;
            }
            case 4: {
                if (!this.qgk) break;
                this.gng();
                break;
            }
            default: {
                return;
            }
        }
    }

    public void etv() {
        this.qfv = true;
    }

    public void ajb(float f) {
        this.qgn = f;
        if (this.qgk && this.qgm < f) {
            this.qgm = f;
        }
    }

    public void gng() {
        this.qfv = false;
        this.qgk = false;
        this.qgl = 0.0f;
        this.qgm = 0.0f;
        this.qgn = 0.0f;
        this.qgo = null;
    }

    private void gnh() {
        SFVector3 sFVector3 = this.qgj.gmj().gdz().gaw();
        float f = this.qgl - sFVector3.getY();
        if (f <= 0.0f) {
            return;
        }
        if (this.qgm <= 0.0f) {
            return;
        }
        boolean bl = this.qgj.goy().gnx();
        cod cod2 = this.qgj.gmk();
        if (this.qgj.gmj() instanceof css) {
            css css2 = (css)this.qgj.gmj();
            assert (css2.getMessageDelegator() != null);
            if (this.qgp + 0.5 > css2.getMessageDelegator().fcs().TotalTime) {
                return;
            }
            this.qgp = css2.getMessageDelegator().fcs().TotalTime;
            if (bl) {
                css2.aaa(f, this.qgm, cod2.qkn);
            } else {
                css2.aaa(f, this.qgm, cod2.qkm);
            }
        } else if (this.qgj.gmj() instanceof SFGunTank) {
            SFGunTank sFGunTank = (SFGunTank)this.qgj.gmj();
            assert (sFGunTank.getMessageDelegator() != null);
            if (this.qgp + 0.5 > sFGunTank.getMessageDelegator().fcs().TotalTime) {
                return;
            }
            this.qgp = sFGunTank.getMessageDelegator().fcs().TotalTime;
            if (bl) {
                sFGunTank.aac(f, this.qgm, cod2.qkn);
            } else {
                sFGunTank.aac(f, this.qgm, cod2.qkm);
            }
        } else if (this.qgj.gmj() instanceof cyp) {
            cyp cyp2 = (cyp)this.qgj.gmj();
            assert (cyp2.getMessageDelegator() != null);
            if (this.qgp + 0.5 > cyp2.getMessageDelegator().fcs().TotalTime) {
                return;
            }
            this.qgp = cyp2.getMessageDelegator().fcs().TotalTime;
            if (bl) {
                cyp2.aad(f, this.qgm, cod2.qkn);
            } else {
                cyp2.aad(f, this.qgm, cod2.qkm);
            }
        } else {
            return;
        }
    }
}

