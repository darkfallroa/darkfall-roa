// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class aih
extends esw
implements lct {
    public static final float aAy = 3.0f;
    private final boolean bX = false;
    public static final int aAz = 1;
    public static final int aAA = 2;
    public static final int aAB = 3;
    private int ge;
    private String aAC;
    private static final float aAD = 1.0f;
    private float aAE = 3.0f;
    private final float aAF = 2.0f;
    private boolean aAG;
    private SFGUID aAH;
    private int aAI = fvx.gVR;
    private String aAJ;
    private irf aAK;
    private boolean aAL;

    public aih() {
        this.ObjectType = 126;
        this.aAC = "ambience/adagio fairissisimo.ogg";
    }

    @Override
    public void initialize() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aAK != null && this.aAK.bs(sFGameTime.TotalTime)) {
            this.aAK = null;
            this.ce(this.aAJ);
            this.aAJ = null;
            this.setStarted(true);
            this.wO();
            return;
        }
        if (this.aAK == null && this.aAI != fvx.gVR) {
            this.ge |= 8;
            this.aAI = fvx.gVR;
        }
        if (this.ge != 0) {
            this.wO();
        }
    }

    private void wO() {
        ifu ifu2 = (ifu)this.MessageDelegator.ef(1282);
        ifu2.i(this.GUID);
        if (this.aAH == null) {
            if (!this.aAG) {
                return;
            }
            this.wP();
            return;
        }
        if ((this.ge & 2) != 0) {
            this.wQ();
            this.wP();
            this.ge = 0;
            return;
        }
        float f2 = 1.0f * ((float)fvx.gVR / 100.0f);
        if (this.aAL) {
            f2 = 0.0f;
        }
        f2 = izc.r(f2, 0.0f, 1.0f);
        int n2 = 0;
        if ((this.ge & 4) != 0) {
            if (this.aAG) {
                n2 |= 2;
            } else {
                n2 |= 4;
                f2 = 0.0f;
            }
        }
        if ((this.ge & 8) != 0) {
            n2 |= 8;
        }
        ifu2.gH(this.aAH);
        ifu2.iOs = n2;
        ifu2.ResourceName = this.aAC;
        ifu2.iOt = f2;
        ifu2.aAE = this.aAE;
        this.MessageDelegator.a(ifu2);
        this.ge = 0;
    }

    private void wP() {
        if (this.aAH != null) {
            return;
        }
        this.aAH = this.MessageDelegator.DT();
        ifu ifu2 = (ifu)this.MessageDelegator.ef(1282);
        ifu2.i(this.GUID);
        ifu2.gH(this.aAH);
        ifu2.iOs = 3;
        ifu2.ResourceName = this.aAC;
        ifu2.iOt = this.aAL ? 0.0f : 1.0f * ((float)fvx.gVR / 100.0f);
        ifu2.aAE = this.aAE;
        this.MessageDelegator.a(ifu2);
    }

    private void wQ() {
        if (this.aAH == null) {
            return;
        }
        awh awh2 = (awh)this.MessageDelegator.ef(1287);
        awh2.i(this.GUID);
        awh2.gH(this.aAH);
        awh2.gj(1);
        this.MessageDelegator.a(awh2);
        this.aAH = null;
    }

    public String wR() {
        return this.aAC;
    }

    public void ce(String string) {
        this.aAC = string;
        this.ge |= 2;
    }

    public void cf(String string) {
        if (string == null) {
            return;
        }
        if (!string.startsWith("ambience/")) {
            string = "ambience/" + string;
        }
        if (this.aAK != null) {
            this.aAJ = string;
            return;
        }
        this.aAJ = string;
        this.setStarted(false);
        double d2 = this.aAE + 2.0f;
        this.aAK = new irf(this.MessageDelegator.yx().TotalTime, d2);
    }

    public void setStarted(boolean bl2) {
        this.aAG = bl2;
        this.ge |= 4;
    }

    public boolean isStarted() {
        return this.aAG;
    }

    public void aS(float f2) {
        this.aAE = f2;
    }

    public boolean wS() {
        return this.aAL;
    }

    public void bd(boolean bl2) {
        if (bl2 == this.aAL) {
            return;
        }
        this.aAL = bl2;
        this.ge |= 8;
    }
}

