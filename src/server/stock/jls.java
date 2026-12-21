// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import spenefett.input.framework.action.SFModifierOfAction;

public class jls {
    protected static final hlf gJ = hlf.ioy;
    private final lzf hOU;
    private final Set jKe = new HashSet();
    public final aps baI = new rc(this);
    public final lrc jKf = new ra(this);
    private final jav baK;
    private aps gM;
    private final EnumSet ddK = EnumSet.noneOf(SFModifierOfAction.class);

    public jls(jav jav2, lzf lzf2) {
        assert (lzf2 != null);
        this.baK = jav2;
        this.hOU = lzf2;
    }

    public final void reset() {
        for (cef cef2 : this.jKe) {
            if (this.gM == null) continue;
            ibw ibw2 = new ibw(cef2, false);
            this.gM.l(ibw2);
        }
        this.jKe.clear();
        this.ddK.clear();
    }

    public final boolean b(fef fef2) {
        jav jav2 = fef2.fYn.asr().aWh();
        SFModifierOfAction sFModifierOfAction = jav2.a(fef2.fYn);
        if (fef2.fYo && sFModifierOfAction != null) {
            this.ddK.add(sFModifierOfAction);
        }
        boolean bl2 = this.a(fef2, (Set)this.ddK);
        if (!fef2.fYo && sFModifierOfAction != null) {
            this.ddK.remove((Object)sFModifierOfAction);
        }
        return bl2;
    }

    private boolean a(fef fef2, Set set) {
        cef cef2 = (cef)this.a(fef2.fYn, set);
        if (cef2 == null) {
            return false;
        }
        if (!fef2.fYo) {
            if (!this.jKe.remove(cef2)) {
                if (set.isEmpty()) {
                    return false;
                }
                return this.a(fef2, EnumSet.noneOf(SFModifierOfAction.class));
            }
        } else if (!this.jKe.add(cef2) && this.gM != null) {
            this.gM.l(new ibw(cef2, false));
        }
        if (this.gM == null) {
            return false;
        }
        ibw ibw2 = new ibw(cef2, fef2.fYo);
        this.gM.l(ibw2);
        return true;
    }

    private void a(hbx hbx2, Set set) {
        bet bet2 = this.a(hbx2.hRP, set);
        if (bet2 == null) {
            return;
        }
        if (!(bet2 instanceof kdn)) {
            return;
        }
        kdn kdn2 = (kdn)this.a(hbx2.hRP, set);
        if (kdn2 == null) {
            return;
        }
        if (this.gM == null) {
            return;
        }
        ejl ejl2 = new ejl(kdn2, hbx2.foF);
        this.gM.l(ejl2);
    }

    private bet a(lgq lgq2, Set set) {
        EnumSet<SFModifierOfAction> enumSet;
        EnumSet<SFModifierOfAction> enumSet2 = enumSet = set.isEmpty() ? EnumSet.noneOf(SFModifierOfAction.class) : EnumSet.copyOf(set);
        lmh lmh2;
        bet bet2;
        block0: while ((bet2 = this.hOU.b(lmh2 = new lmh(this.baK, lgq2, enumSet))) == null) {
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
        return bet2;
    }

    static /* synthetic */ EnumSet a(jls jls2) {
        return jls2.ddK;
    }

    static /* synthetic */ void a(jls jls2, hbx hbx2, Set set) {
        jls2.a(hbx2, set);
    }

    static /* synthetic */ aps b(jls jls2) {
        return jls2.gM;
    }

    static /* synthetic */ aps a(jls jls2, aps aps2) {
        jls2.gM = aps2;
        return jls2.gM;
    }
}

