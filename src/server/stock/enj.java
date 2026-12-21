// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class enj
extends iun {
    public static final float ftn = 30.0f;
    public static final float fto = 10.0f;
    public static final float ftp = 0.7853982f;
    public static final float ftq = 1.0471976f;
    private final ggt ftr = (ggt)this.bKm().iH();
    private ldt[] aGP = null;

    public enj(drx drx2) {
        super(7, drx2);
    }

    public boolean m(int n2, float f2) {
        if (!this.bKo()) {
            return false;
        }
        byv byv2 = (byv)this.MessageDelegator.ef(3350);
        byv2.ada = this.GUID;
        byv2.bT = this.bKp();
        byv2.dqp = n2;
        switch (n2) {
            case 16: {
                byv2.dqr = f2;
                break;
            }
            case 32: {
                byv2.dqw = f2;
                break;
            }
            case 64: {
                byv2.dqx = f2;
                break;
            }
            case 128: {
                byv2.dqt = f2;
                break;
            }
            case 256: {
                byv2.dqu = f2;
                break;
            }
            case 512: {
                byv2.dqv = f2;
                break;
            }
            default: {
                return false;
            }
        }
        this.MessageDelegator.a(byv2);
        return true;
    }

    @Override
    public void jL() {
        assert (this.Initialized);
        byv byv2 = (byv)this.MessageDelegator.ef(3350);
        byv2.awP = true;
        byv2.ada = this.GUID;
        byv2.bT = this.GUID;
        byv2.dqp = 145;
        byv2.V = true;
        byv2.dqr = 30.0f;
        byv2.dqt = 0.7853982f;
        this.MessageDelegator.a(byv2);
        this.kn(byv2.getGUID());
    }

    @Override
    public void o(SFVector3 sFVector3) {
    }

    @Override
    public void a(ldt[] ldtArray) {
        assert (this.bKp() != null);
        assert (ldtArray != null);
        assert (ldtArray.length > 0);
        if (!this.WV) {
            return;
        }
        this.aGP = ldtArray;
        byv byv2 = (byv)this.MessageDelegator.ef(3350);
        byv2.awP = false;
        byv2.ada = this.GUID;
        byv2.bT = this.bKp();
        byv2.dqp = 8;
        byv2.dqq = this.aGP;
        this.MessageDelegator.a(byv2);
        this.ftr.a(this.aGP[0]);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5383: {
                this.a((ced)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void jM() {
        byv byv2 = (byv)this.MessageDelegator.ef(3350);
        byv2.awP = false;
        byv2.ada = this.GUID;
        byv2.bT = this.bKp();
        byv2.dqp = 2;
        this.MessageDelegator.a(byv2);
    }

    private ldt en(int n2) {
        assert (this.aGP != null);
        int n3 = this.aGP.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.aGP[i2].kq != n2) continue;
            return this.aGP[i2];
        }
        return null;
    }

    private void a(ced ced2) {
        int n2 = ced2.dAk;
        switch (n2) {
            case 1: {
                ldt ldt2 = this.en(ced2.dAl);
                if (ldt2 == null) {
                    return;
                }
                this.ftr.a(this.en(ldt2.kq + 1));
                break;
            }
            case 2: {
                break;
            }
            case 4: {
                break;
            }
            default: {
                return;
            }
        }
    }
}

