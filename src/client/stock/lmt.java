// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import spenefett.input.framework.action.SFModifierOfAction;

public class lmt {
    protected static final llk bdkx = llk.bdbh;
    private final lmr bdky;
    private final Set bdkz = new HashSet();
    public final ndf bdla = new lmu(this);
    public final ndv bdlb = new lmv(this);
    private final lnd bdlc;
    ndf bdkl;
    final EnumSet bdld = EnumSet.noneOf(SFModifierOfAction.class);

    public lmt(lnd lnd2, lmr lmr2) {
        assert (lmr2 != null);
        this.bdlc = lnd2;
        this.bdky = lmr2;
    }

    public final void qhe() {
        for (lml lml2 : this.bdkz) {
            if (this.bdkl == null) continue;
            lmy lmy2 = new lmy(lml2, false);
            this.bdkl.aah(lmy2);
        }
        this.bdkz.clear();
        this.bdld.clear();
    }

    public final boolean aab(lng lng2) {
        lnd lnd2 = lng2.bdlu.qhh().qhj();
        SFModifierOfAction sFModifierOfAction = lnd2.aab(lng2.bdlu);
        if (lng2.bdlv && sFModifierOfAction != null) {
            this.bdld.add(sFModifierOfAction);
        }
        boolean bl = this.aaa(lng2, (Set)this.bdld);
        if (!lng2.bdlv && sFModifierOfAction != null) {
            this.bdld.remove((Object)sFModifierOfAction);
        }
        return bl;
    }

    private boolean aaa(lng lng2, Set set2) {
        lml lml2 = (lml)this.aaa(lng2.bdlu, set2);
        if (lml2 == null) {
            return false;
        }
        if (!lng2.bdlv) {
            if (!this.bdkz.remove(lml2)) {
                if (set2.isEmpty()) {
                    return false;
                }
                return this.aaa(lng2, EnumSet.noneOf(SFModifierOfAction.class));
            }
        } else if (!this.bdkz.add(lml2) && this.bdkl != null) {
            this.bdkl.aah(new lmy(lml2, false));
        }
        if (this.bdkl == null) {
            return false;
        }
        lmy lmy2 = new lmy(lml2, lng2.bdlv);
        this.bdkl.aah(lmy2);
        return true;
    }

    void aaa(lnf lnf2, Set set2) {
        lmi lmi2 = this.aaa(lnf2.bdlr, set2);
        if (lmi2 == null) {
            return;
        }
        if (!(lmi2 instanceof lmk)) {
            return;
        }
        lmk lmk2 = (lmk)this.aaa(lnf2.bdlr, set2);
        if (lmk2 == null) {
            return;
        }
        if (this.bdkl == null) {
            return;
        }
        lmx lmx2 = new lmx(lmk2, lnf2.bdls);
        this.bdkl.aah(lmx2);
    }

    private lmi aaa(lmz lmz2, Set set2) {
        EnumSet<SFModifierOfAction> enumSet;
        EnumSet<SFModifierOfAction> enumSet2 = enumSet = set2.isEmpty() ? EnumSet.noneOf(SFModifierOfAction.class) : EnumSet.copyOf(set2);
        lmn lmn2;
        lmi lmi2;
        block0: while ((lmi2 = this.bdky.aac(lmn2 = new lmn(this.bdlc, lmz2, enumSet))) == null) {
            SFModifierOfAction sFModifierOfAction;
            if (enumSet.isEmpty()) {
                return null;
            }
            Iterator iterator = SFModifierOfAction.ListOfValue.iterator();
            do {
                if (!iterator.hasNext()) continue block0;
            } while (!enumSet.contains((Object)(sFModifierOfAction = (SFModifierOfAction)((Object)iterator.next()))));
            enumSet.remove((Object)sFModifierOfAction);
        }
        return lmi2;
    }
}

