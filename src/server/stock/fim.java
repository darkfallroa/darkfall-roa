// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fim
extends iun {
    private static final float gds = 10.0f;
    private static final float gdt = 2.0f;

    public fim(drx drx2) {
        super(3, drx2);
    }

    @Override
    public void jL() {
        assert (this.Initialized);
        kf kf2 = (kf)this.MessageDelegator.ef(3335);
        kf2.awP = true;
        kf2.ada = this.GUID;
        kf2.bT = this.GUID;
        kf2.pV = 261633;
        kf2.V = true;
        kf2.qc = 1.0995574f;
        kf2.qd = 10.0f;
        kf2.qe = 10.0f;
        kf2.qf = 2.0f;
        kf2.qg = 4.0f;
        kf2.qh = 5.0f;
        kf2.qk = new SFVector3(0.0f, 0.0f, 1.0f);
        kf2.qi = 3.0f;
        kf2.qj = 8.0f;
        this.MessageDelegator.a(kf2);
        this.kn(kf2.getGUID());
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (!this.WV) {
            return;
        }
        assert (this.bKp() != null);
        kf kf2 = (kf)this.MessageDelegator.ef(3335);
        kf2.ada = this.GUID;
        kf2.bT = this.bKp();
        kf2.pV = 504;
        boolean bl2 = false;
        boolean bl3 = false;
        if (sFVector3.x > 0.0f) {
            bl2 = true;
        }
        if (sFVector3.x < 0.0f) {
            bl3 = true;
        }
        boolean bl4 = false;
        boolean bl5 = false;
        if (sFVector3.y > 0.0f) {
            bl4 = true;
        }
        if (sFVector3.y < 0.0f) {
            bl5 = true;
        }
        boolean bl6 = false;
        boolean bl7 = false;
        if (sFVector3.z > 0.0f) {
            bl6 = true;
        }
        if (sFVector3.z < 0.0f) {
            bl7 = true;
        }
        kf2.pZ = bl2;
        kf2.pY = bl3;
        kf2.qb = bl4;
        kf2.qa = bl5;
        kf2.pW = bl6;
        kf2.pX = bl7;
        this.MessageDelegator.a(kf2);
    }

    @Override
    public void o(SFVector3 sFVector3) {
        if (!this.WV) {
            return;
        }
        SFGUID sFGUID = this.bKt();
        assert (sFGUID != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.awP = false;
        igp2.ada = this.GUID;
        igp2.bT = sFGUID;
        igp2.iQR = 4;
        igp2.duQ = sFVector3;
        igp2.duT = true;
        igp2.duU = true;
        igp2.CapForceToXZPlane = false;
        igp2.duV = false;
        igp2.iQT = false;
        this.MessageDelegator.a(igp2);
    }

    @Override
    public void jM() {
        kf kf2 = (kf)this.MessageDelegator.ef(3335);
        kf2.awP = false;
        kf2.ada = this.GUID;
        kf2.bT = this.bKp();
        kf2.pV = 2;
        this.MessageDelegator.a(kf2);
    }

    public void aPf() {
        this.gg(10.0f);
    }

    public void gg(float f2) {
        assert (this.Initialized);
        assert (f2 > 0.0f);
        if (!this.WV) {
            return;
        }
        assert (this.bKp() != null);
        kf kf2 = (kf)this.MessageDelegator.ef(3335);
        kf2.awP = false;
        kf2.ada = this.GUID;
        kf2.bT = this.bKp();
        kf2.pV = 2048;
        kf2.qe = f2;
        this.MessageDelegator.a(kf2);
    }
}

