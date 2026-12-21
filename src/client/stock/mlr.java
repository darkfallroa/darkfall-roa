// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mlr
extends mfr {
    protected float bmcp = 0.0f;
    protected boolean njs = false;
    public boolean Visible = true;
    public SFGUID eer = null;
    public int uae = 0;

    mlr() {
        this.clt(256);
    }

    public void setZPos(float f) {
        this.bmcp = f;
    }

    public float rif() {
        return this.bmcp;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public boolean reg() {
        return this.njs;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }

    public boolean rig() {
        return this.Visible;
    }

    public void ddt(int n) {
        this.uae = n;
    }

    public int pyj() {
        return this.uae;
    }

    public void aac(mlr mlr2) {
        this.bmcp = mlr2.bmcp;
        this.njs = mlr2.njs;
        this.Visible = mlr2.Visible;
        this.eer = mlr2.eer;
        super.aae(mlr2);
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    @Override
    public String dny(int n) {
        switch (n) {
            case 257: {
                return "SF2DTEXTREQUEST";
            }
            case 258: {
                return "SF2DSCROLLREQUEST";
            }
            case 259: {
                return "SF2DSPRITEREQUEST";
            }
            case 260: {
                return "SF2DLIFEREQUEST";
            }
            case 261: {
                return "SF2DFONTREQUEST";
            }
            case 262: {
                return "SF2DSPRITEDCREQUEST";
            }
            case 263: {
                return "SF2DCURSORREQUEST";
            }
        }
        assert (false) : n;
        return super.dny(n);
    }
}

