// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ght
extends hfa {
    private final hcz VY;
    private boolean Initialized;
    private final kii Wd = new ake(this);

    public ght(hnf hnf2, String string, SFPoint sFPoint, dca dca2, int n2, List list, hcz hcz2) {
        super(hnf2, string, sFPoint, SFSize.llm, dca2.end);
        int n3;
        SFSize sFSize;
        int n4;
        this.VY = hcz2;
        int n5 = list.size();
        String[] stringArray = new String[n5];
        for (n4 = 0; n4 < stringArray.length; ++n4) {
            stringArray[n4] = ((fmg)list.get((int)n4)).LG.h();
        }
        n4 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            sFSize = this.fvt.b(dca2.aLH.eqb.axJ, stringArray[i2]);
            if (sFSize.H > n6) {
                n6 = sFSize.H;
            }
            if (sFSize.W <= n4) continue;
            n4 = sFSize.W;
        }
        SFSize sFSize2 = new SFSize((int)((float)n4 * dca2.enf), n6);
        sFSize = dca2.aLH.d(sFSize2);
        int n7 = Math.max(n2, sFSize.W + dca2.cIa.W * 2);
        int n8 = n3 = (n7 - sFSize.W) / 2;
        int n9 = dca2.cIa.H;
        for (int i3 = 0; i3 < n5; ++i3) {
            if (i3 > 0) {
                n9 += dca2.ene;
            }
            bua bua2 = new bua(this.fvt, null, new SFPoint(n8, n9), sFSize, SFControlButton$Mode.Click, dca2.aLH, stringArray[i3]);
            this.c(bua2);
            if (((fmg)list.get((int)i3)).buG != null) {
                bua2.eB().a(true, ((fmg)list.get((int)i3)).buG);
            } else {
                bua2.pv(true);
            }
            n9 += sFSize.H;
        }
        this.aJ(n7, n9 += dca2.cIa.H);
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
        super.B();
        this.Initialized = false;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ hcz a(ght ght2) {
        return ght2.VY;
    }
}

