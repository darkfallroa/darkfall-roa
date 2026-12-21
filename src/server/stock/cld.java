// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class cld
extends jad {
    protected float dIP = 0.0f;
    protected boolean V = false;
    public boolean Visible = true;
    public SFGUID bT = null;
    public int LB = 0;

    cld() {
        this.cd(256);
    }

    public void setZPos(float f2) {
        this.dIP = f2;
    }

    public float afV() {
        return this.dIP;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public boolean afW() {
        return this.V;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }

    public boolean afX() {
        return this.Visible;
    }

    public void dF(int n2) {
        this.LB = n2;
    }

    public int afY() {
        return this.LB;
    }

    public void b(cld cld2) {
        this.dIP = cld2.dIP;
        this.V = cld2.V;
        this.Visible = cld2.Visible;
        this.bT = cld2.bT;
        super.e(cld2);
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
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
    public String lD(int n2) {
        switch (n2) {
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
        assert (false) : n2;
        return super.lD(n2);
    }
}

