// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mu
extends iun {
    public mu(drx drx2) {
        super(5, drx2);
    }

    @Override
    public void jL() {
        assert (this.Initialized);
        kel kel2 = (kel)this.MessageDelegator.ef(3339);
        kel2.awP = true;
        kel2.ada = this.GUID;
        kel2.bT = this.GUID;
        kel2.knm = 1;
        kel2.V = true;
        kel2.knn = false;
        kel2.kno = false;
        kel2.knp = false;
        kel2.knq = false;
        kel2.knr = false;
        this.MessageDelegator.a(kel2);
        this.kn(kel2.getGUID());
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (!this.WV) {
            return;
        }
        assert (this.bKp() != null);
        kel kel2 = (kel)this.MessageDelegator.ef(3339);
        kel2.ada = this.GUID;
        kel2.bT = this.bKp();
        kel2.knm = 496;
        boolean bl2 = false;
        boolean bl3 = false;
        if (sFVector3.z > 0.0f) {
            bl3 = true;
        }
        if (sFVector3.z < 0.0f) {
            bl2 = true;
        }
        boolean bl4 = false;
        boolean bl5 = false;
        if (sFVector3.x < 0.0f) {
            bl4 = true;
        }
        if (sFVector3.x > 0.0f) {
            bl5 = true;
        }
        boolean bl6 = false;
        if (sFVector3.y > 0.0f) {
            bl6 = true;
        }
        kel2.knn = bl2;
        kel2.kno = bl3;
        kel2.knp = bl5;
        kel2.knq = bl4;
        kel2.knr = bl6;
        this.MessageDelegator.a(kel2);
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
        kel kel2 = (kel)this.MessageDelegator.ef(3339);
        kel2.awP = false;
        kel2.ada = this.GUID;
        kel2.bT = this.bKp();
        kel2.knm = 2;
        this.MessageDelegator.a(kel2);
    }
}

