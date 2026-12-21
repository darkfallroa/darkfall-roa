// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.input.SFInputDeviceObject;
import spenefett.input.spenefett.SFDeviceobject$TYPE;
import spenefett.util.SFGUID;

public class bpw
extends fsu {
    private final Map cKL = new HashMap();
    protected final dsu JP;
    public final jea cKM;
    public final jea cKN;
    public final jea cKO;
    public final jea cKP;
    public final jea cKQ;
    public final akk bbl;
    public final akk bbm;
    public final akk cKR;
    private boolean cKS = true;
    private double cKT = 0.05;

    public final void UQ() {
        for (doa doa2 : this.cKL.keySet()) {
            lfd lfd2 = (lfd)this.cKL.get(doa2);
            double d2 = lfd2.ckM();
            if (d2 == 0.0) continue;
            ((akk)doa2).a(d2, -1);
        }
    }

    public bpw(dsu dsu2, asp asp2, SFGUID sFGUID, aps aps2, String string, String string2, String string3, short s2, short s3, int n2, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(asp2, sFGUID, aps2, string, string2, string3, s2, s3, n2, sFInputDeviceObjectArray);
        assert (string != null);
        this.JP = dsu2;
        this.cKM = (jea)this.jD("BUTTON_0");
        this.cKN = (jea)this.jD("BUTTON_1");
        this.cKO = (jea)this.jD("BUTTON_2");
        this.cKP = (jea)this.jD("BUTTON_3");
        this.cKQ = (jea)this.jD("BUTTON_4");
        this.bbl = (akk)this.jD("AXIS_X_0");
        this.bbm = (akk)this.jD("AXIS_Y_0");
        this.cKR = (akk)this.jD("AXIS_Z_0");
        this.aD(true);
    }

    public final void c(boolean bl2, double d2) {
        this.cKS = bl2;
        this.cKT = d2;
    }

    @Override
    protected void a(doa doa2, int n2, int n3, int n4) {
        assert (kax.Gm(n4));
        if (doa2.exs == SFDeviceobject$TYPE.AXIS_X || doa2.exs == SFDeviceobject$TYPE.AXIS_Y || doa2.exs == SFDeviceobject$TYPE.AXIS_Z) {
            if (this.cKL.containsKey(doa2)) {
                lfd lfd2 = (lfd)this.cKL.get(doa2);
                lfd2.cc(n2, n4);
            } else {
                lfd lfd3 = new lfd(this, n2, n4);
                this.cKL.put(doa2, lfd3);
            }
        } else {
            super.a(doa2, n2, n3, n4);
        }
    }

    @Override
    protected void ah() {
        this.aD(false);
        super.ah();
    }

    private void aD(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean a(bpw bpw2) {
        return bpw2.cKS;
    }

    static /* synthetic */ double b(bpw bpw2) {
        return bpw2.cKT;
    }
}

