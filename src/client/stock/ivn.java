// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.Set;
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivn
extends ivg {
    private final ivo[] ashf;
    private boolean Initialized;
    private final EnumSet ashg = EnumSet.noneOf(SFModifierOfAction.class);

    public ivn(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ivj ivj2, nlg nlg2, Object object) {
        super(kbr2, string, sFPoint, sFSize, ivj2, nlg2, object);
        lnd lnd2 = this.lyu().bcap;
        lnc lnc2 = lnd2.qhk();
        lmz lmz2 = lnc2.bep("TAB");
        this.ashf = new ivo[]{new ivo(lmz2, EnumSet.of(SFModifierOfAction.LeftAlt)), new ivo(lmz2, EnumSet.of(SFModifierOfAction.RightAlt)), new ivo(lmz2, EnumSet.of(SFModifierOfAction.LeftShift, SFModifierOfAction.LeftAlt)), new ivo(lmz2, EnumSet.of(SFModifierOfAction.LeftShift, SFModifierOfAction.RightAlt)), new ivo(lmz2, EnumSet.of(SFModifierOfAction.RightShift, SFModifierOfAction.LeftAlt)), new ivo(lmz2, EnumSet.of(SFModifierOfAction.RightShift, SFModifierOfAction.RightAlt))};
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        super.cne();
    }

    @Override
    protected lmn aaa(lng lng2) {
        lnd lnd2 = this.lyu().bcap;
        SFModifierOfAction sFModifierOfAction = lnd2.aab(lng2.bdlu);
        if (sFModifierOfAction != null) {
            if (lng2.bdlv) {
                this.ashg.add(sFModifierOfAction);
                return null;
            }
            if (this.ashg.size() > 1) {
                this.ashg.remove((Object)sFModifierOfAction);
                return null;
            }
        }
        for (int i = 0; i < this.ashf.length; ++i) {
            if (lng2.bdlu != this.ashf[i].ashi || !this.aat(this.ashf[i].ashj)) continue;
            return null;
        }
        return new lmn(lnd2, lng2.bdlu, this.ashg);
    }

    private boolean aat(Set set2) {
        boolean bl = this.aau(set2);
        assert (bl == this.ashg.containsAll(set2));
        return bl;
    }

    private boolean aau(Set set2) {
        for (SFModifierOfAction sFModifierOfAction : set2) {
            if (this.ashg.contains((Object)sFModifierOfAction)) continue;
            return false;
        }
        return true;
    }
}

