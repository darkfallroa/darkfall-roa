// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class dva
extends epa {
    private gsx eHw = null;
    private static dux si = hsj.bvG();

    public dva() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.PERFORM_LEECH_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2.caC() != 9227) {
            this.aAC();
            return;
        }
        this.eHw = (gsx)ayz2;
        if (this.eHw.Ja) {
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        ayz2.l(this.GUID);
        ayz2.aYS |= 0xA;
        ayz2.bt = lmr.lnF;
        this.MessageDelegator.w(ayz2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(afs afs2) {
        if (afs2.apV == null) {
            this.aAC();
            return;
        }
        if (afs2.IU == null) {
            this.aAC();
            return;
        }
        if (afs2.apX <= 0.0f) {
            this.aAC();
            return;
        }
        this.fk(afs2.apX);
    }

    private int[] pj(int n2) {
        if (n2 == 3168) {
            return new int[]{352, 3136};
        }
        if (n2 == 3648) {
            return new int[]{384, 3584};
        }
        if (n2 == 5184) {
            return new int[]{400, 5120};
        }
        if (si.isDescendant(n2, 4448)) {
            return new int[]{400, 5120};
        }
        if (si.isDescendant(n2, 4000)) {
            return new int[]{384, 3584};
        }
        return new int[]{352, 3136};
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            this.aAC();
            return;
        }
        if (!aw2.bs) {
            // empty if block
        }
        this.aAC();
    }

    private void fk(float f2) {
        assert (f2 >= 0.0f);
        assert (this.eHw != null);
        int[] nArray = this.pj(this.eHw.EffectType);
        int n2 = nArray[0];
        int n3 = nArray[1];
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(5.0);
        dsr2.Cb(1);
        dsr2.kF(5);
        dsr2.fU(n2);
        int n4 = (int)dsr2.bDA() * 1;
        float f3 = f2 / (float)n4;
        dsr2.Cc(n4);
        dsr2.fe(f3);
        dsr2.fd(0.0f);
        dsr2.ff(f2);
        dsr2.jU(this.eHw.IW);
        dsr2.Cd(this.eHw.NG);
        dsr2.Ce(this.eHw.IY);
        dsr2.ab(n3);
        dsr2.lR(this.eHw.hQ);
        dsr2.g(this.GUID);
        this.a(this.eHw.SourceObjectGUID, dsr2, this.eHw.SourcePosition);
    }
}

