// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jsl
extends epa {
    private final int[] baa = new int[]{416, 448, 464};
    private static final float jPH = 2.0f;
    private ayz gaO = null;
    private SFGUID[] apW = null;

    public jsl() {
        this.fuB = SFFunctionConstants.FunctionObjectTypes.PERFORM_RESTING_EFFECT;
    }

    public final void a(int n, ayz ayz2) {
        assert (ayz2 != null);
        assert (ayz2.Cp());
        this.gaO = ayz2;
        this.apW = new SFGUID[this.baa.length];
        drx drx2 = (drx)this.br(ayz2.TargetObjectGUID);
        if (drx2 == null) {
            dkh.c((int)5, (String)"SFPerformRestingEffectFO", (String)("doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found."));
            this.aAC();
            return;
        }
        int n2 = drx2.aty().Go(arc.aQT).BO();
        int n3 = this.baa.length;
        for (int i = 0; i < n3; ++i) {
            this.a(drx2, i, n2);
        }
        if (ayz2.Cq()) {
            this.a(ayz2, true, drx2.getGUID());
        }
    }

    protected void aec() {
        assert (this.apW != null);
        this.lp(this.gaO.TargetObjectGUID);
        this.aAC();
    }

    private void a(gcu gcu2, int n, int n2) {
        assert (gcu2 != null);
        assert (n >= 0);
        assert (n2 > 0);
        efr efr2 = gcu2.aup().jt(this.baa[n]);
        float f = DfRoa64Food.restingGain(efr2, gcu2) * 2.0f;
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(-2.0);
        dsr2.Cb(4);
        dsr2.kF(0);
        dsr2.fU(efr2.getType());
        dsr2.Cc(0);
        dsr2.fe(0.0f);
        dsr2.fd(f);
        dsr2.ff(f);
        dsr2.jU(this.gaO.IW);
        dsr2.Cd(this.gaO.NG);
        dsr2.Ce(this.gaO.IY);
        dsr2.ab(mk.uz);
        dsr2.lR(n2);
        dsr2.g(this.GUID);
        this.apW[n] = dsr2.getGUID();
        gcu2.a(dsr2, gcu2.bu().getPosition());
    }

    private void lp(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.apW != null);
        assert (this.apW.length > 0);
        hgs hgs2 = (hgs)this.MessageDelegator.a(5379, this.GUID, sFGUID);
        hgs2.jse = false;
        hgs2.hXf = true;
        hgs2.apW = this.apW;
        this.MessageDelegator.w((SFMessageBase)hgs2);
    }
}

