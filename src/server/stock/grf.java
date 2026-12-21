// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class grf
extends epa {
    public grf() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.PERFORM_REFLECT_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2.caC() != 9227) {
            dkh.c(5, "SFPerformReflectEffectFO", "doFunction() FunctionMessage is not SFFunctionEffectMessage.");
            dkh.c(5, "SFPerformReflectEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.a((gsx)ayz2);
        this.aAC();
    }

    private void a(gsx gsx2) {
        cfs cfs2 = new cfs();
        cfs2.setGUID(this.MessageDelegator.DT());
        cfs2.bm(gsx2.EffectDuration);
        cfs2.Cb(1);
        cfs2.fU(1376);
        cfs2.Cc(0);
        cfs2.jU(gsx2.IW);
        cfs2.Cd(gsx2.NG);
        cfs2.Ce(gsx2.IY);
        cfs2.ab(10032);
        cfs2.lR(gsx2.hQ);
        cfs2.g(this.GUID);
        cfs2.es(true);
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, gsx2.TargetObjectGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{cfs2};
        this.MessageDelegator.w(knr2);
    }
}

