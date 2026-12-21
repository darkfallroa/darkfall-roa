// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fei
extends iun {
    public fei(drx drx2) {
        super(1, drx2);
    }

    @Override
    public void jL() {
        assert (this.Initialized);
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = true;
        kzf2.ada = this.GUID;
        kzf2.bT = this.GUID;
        kzf2.kQO = 1;
        kzf2.V = true;
        this.MessageDelegator.a(kzf2);
        this.kn(kzf2.getGUID());
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (!this.WV) {
            return;
        }
        assert (this.bKp() != null);
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.jse = true;
        kzf2.ada = this.GUID;
        kzf2.bT = this.bKp();
        kzf2.kQO = 8;
        kzf2.kQP = sFVector3;
        this.MessageDelegator.a(kzf2);
    }

    @Override
    public final void atJ() {
        if (!this.WV) {
            return;
        }
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = false;
        kzf2.ada = this.GUID;
        kzf2.bT = this.bKp();
        kzf2.kQO = 8192;
        kzf2.kQR = true;
        this.MessageDelegator.a(kzf2);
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
    public void jg() {
        if (!this.WV) {
            return;
        }
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.jse = true;
        kzf2.ada = this.GUID;
        kzf2.bT = this.bKp();
        kzf2.kQO = 16;
        kzf2.amE = true;
        this.MessageDelegator.a(kzf2);
    }

    @Override
    public final void oC(int n2) {
        assert (n2 >= 0);
        if (!this.WV) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3();
        switch (n2) {
            case 0: {
                sFVector3.z = -1.0f;
                break;
            }
            case 1: {
                sFVector3.z = 1.0f;
                break;
            }
            case 2: {
                sFVector3.x = 1.0f;
                break;
            }
            case 3: {
                sFVector3.x = -1.0f;
                break;
            }
            default: {
                dkh.c(5, "SFWalkController", "notifySideStepTriggered() Invalid directiontype provided: " + n2);
                return;
            }
        }
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = false;
        kzf2.ada = this.GUID;
        kzf2.bT = this.bKp();
        kzf2.kQO = 16384;
        kzf2.kQQ = true;
        kzf2.kQP = sFVector3;
        this.MessageDelegator.a(kzf2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5387: {
                this.a((emp)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void jM() {
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = false;
        kzf2.ada = this.GUID;
        kzf2.kQO = 2;
        kzf2.bT = this.bKp();
        this.MessageDelegator.a(kzf2);
    }

    private void a(emp emp2) {
        if (!this.WV) {
            return;
        }
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = false;
        kzf2.ada = this.GUID;
        kzf2.bT = this.bKp();
        kzf2.kQO = 8192;
        kzf2.kQR = false;
        this.MessageDelegator.a(kzf2);
    }
}

