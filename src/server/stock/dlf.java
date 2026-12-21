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

public class dlf
extends fav {
    private static final int euy = 3;
    private static final int euz = 50;
    private static final Comparator euA = new dsk();
    private final Map euB = new HashMap();
    private boolean Initialized;
    private int euC;

    public dlf(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, wg wg2, hbe hbe2, Object object) {
        super(hnf2, string, sFPoint, sFSize, wg2, hbe2, object);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected lmh a(hbx hbx2) {
        jir jir2 = (jir)this.euB.get(hbx2.hRP);
        if (jir2 == null) {
            jir2 = new jir(hbx2.hRP);
            this.euB.put(hbx2.hRP, jir2);
        }
        int n2 = hbx2.hRP.getGranularity();
        float f2 = Math.abs(hbx2.foF);
        if (n2 != 0) {
            f2 /= (float)n2;
        }
        jir2.jBt += f2;
        jir[] jirArray = new jir[this.euB.size()];
        this.euB.values().toArray(jirArray);
        if (jirArray.length > 1) {
            Arrays.sort(jirArray, euA);
            for (int i2 = 1; i2 < jirArray.length; ++i2) {
                assert (jirArray[0].jBt >= jirArray[1].jBt);
            }
            if (jirArray[0].jBt < jirArray[1].jBt * 3.0f) {
                return null;
            }
        }
        ++this.euC;
        if (this.euC < 50) {
            return null;
        }
        jir2 = jirArray[0];
        return new lmh(this.cN().baK, jir2.jBs, SFModifierOfAction.SetOfNone);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

