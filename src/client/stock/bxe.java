// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class bxe
extends bvy {
    public bxe() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_FEATHER_FALL_EFFECT;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2.kor() != 9227) {
            nhv.aav(5, "SFPerformFeatherFallEffectFO", "doFunction() FunctionMessage is not a SFFunectionEffectMessage.");
            this.fdb();
            return;
        }
        this.aab((fnp)foo2);
        this.fdb();
    }

    private void aab(fnp fnp2) {
        azy azy2 = new azy();
        azy2.aiu(this.MessageDelegator.kbu());
        azy2.abc(fnp2.EffectDuration);
        azy2.aou(1);
        azy2.aot(1377);
        azy2.aow(0);
        azy2.aiv(fnp2.hjk);
        azy2.aox(fnp2.hjl);
        azy2.aoy(fnp2.hjm);
        azy2.aoz(10033);
        azy2.apa(fnp2.hjo);
        azy2.aiw(this.GUID);
        azy2.afl(true);
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, fnp2.TargetObjectGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azy2};
        this.MessageDelegator.abd(gbd2);
    }
}

