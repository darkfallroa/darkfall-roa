// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivk
extends ivg {
    private static final int asgx = 3;
    private static final int asgy = 50;
    private static final Comparator asgz = new ivl();
    private final Map asha = new HashMap();
    private boolean Initialized;
    private int ashb;

    public ivk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ivj ivj2, nlg nlg2, Object object) {
        super(kbr2, string, sFPoint, sFSize, ivj2, nlg2, object);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    protected lmn aaa(lnf lnf2) {
        ivm ivm2 = (ivm)this.asha.get(lnf2.bdlr);
        if (ivm2 == null) {
            ivm2 = new ivm(lnf2.bdlr);
            this.asha.put(lnf2.bdlr, ivm2);
        }
        int n = lnf2.bdlr.getGranularity();
        float f = Math.abs(lnf2.bdls);
        if (n != 0) {
            f /= (float)n;
        }
        ivm2.ashe += f;
        ivm[] ivmArray = new ivm[this.asha.size()];
        this.asha.values().toArray(ivmArray);
        if (ivmArray.length > 1) {
            Arrays.sort(ivmArray, asgz);
            for (int i = 1; i < ivmArray.length; ++i) {
                assert (ivmArray[0].ashe >= ivmArray[1].ashe);
            }
            if (ivmArray[0].ashe < ivmArray[1].ashe * 3.0f) {
                return null;
            }
        }
        ++this.ashb;
        if (this.ashb < 50) {
            return null;
        }
        ivm2 = ivmArray[0];
        return new lmn(this.lyu().bcap, ivm2.ashd, SFModifierOfAction.SetOfNone);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

