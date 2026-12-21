// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class alp
extends iun {
    private jlz aGO = (jlz)this.bKm().iH();
    private ldt[] aGP;

    public alp(drx drx2) {
        super(7, drx2);
    }

    @Override
    public void jL() {
        assert (this.Initialized);
        byv byv2 = (byv)this.MessageDelegator.ef(3350);
        byv2.awP = true;
        byv2.ada = this.GUID;
        byv2.bT = this.GUID;
        byv2.dqp = 17;
        byv2.V = true;
        byv2.dqr = 5.0f;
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
        this.aGO.b(this.aGP[0]);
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
                this.aGO.b(this.en(ldt2.kq + 1));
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

