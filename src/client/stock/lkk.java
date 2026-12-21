// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.hid.gui.event.SFGUIEventType;

public class lkk {
    private final Object bclr;
    private Map ndj;

    public lkk(Object object) {
        this.bclr = object;
    }

    public final boolean aab(SFGUIEventType sFGUIEventType) {
        if (this.ndj == null) {
            return false;
        }
        lkl lkl2 = (lkl)this.ndj.get((Object)sFGUIEventType);
        if (lkl2 == null) {
            return false;
        }
        if (lkl2.bclu == null) {
            return false;
        }
        return !lkl2.bclu.isEmpty();
    }

    public final void aac(SFGUIEventType sFGUIEventType, lkj lkj2) {
        lkl lkl2;
        if (this.ndj == null) {
            this.ndj = ner.rzk();
        }
        if ((lkl2 = (lkl)this.ndj.get((Object)sFGUIEventType)) == null) {
            lkl2 = new lkl(this);
            this.ndj.put(sFGUIEventType, lkl2);
        }
        if (lkl2.bclt > 0) {
            if (lkl2.bclv == null) {
                lkl2.bclv = ner.rzo();
            }
            lkl2.bclv.add(new nhz(lkj2, true));
        } else {
            lkl2.bclu.add(lkj2);
        }
    }

    public final void aad(SFGUIEventType sFGUIEventType, lkj lkj2) {
        if (this.ndj == null) {
            nhv.aav(5, "SFGUIEventManager", "removeHandler(): Handler " + String.valueOf(lkj2) + " for " + String.valueOf((Object)sFGUIEventType) + " on " + String.valueOf(this.bclr) + " doesn't exist");
            assert (false);
            return;
        }
        lkl lkl2 = (lkl)this.ndj.get((Object)sFGUIEventType);
        if (lkl2 == null) {
            nhv.aav(5, "SFGUIEventManager", "removeHandler(): Handler " + String.valueOf(lkj2) + " for " + String.valueOf((Object)sFGUIEventType) + " on " + String.valueOf(this.bclr) + " doesn't exist");
            assert (false);
            return;
        }
        if (lkl2.bclt > 0) {
            if (lkl2.bclv == null) {
                lkl2.bclv = ner.rzo();
            }
            lkl2.bclv.add(new nhz(lkj2, false));
        } else {
            if (!lkl2.bclu.remove(lkj2)) {
                nhv.aav(5, "SFGUIEventManager", "removeHandler(): Handler " + String.valueOf(lkj2) + " for " + String.valueOf((Object)sFGUIEventType) + " on " + String.valueOf(this.bclr) + " doesn't exist");
                assert (false);
            }
            if (lkl2.bclu.isEmpty() && lkl2.bclv.isEmpty()) {
                this.ndj.remove((Object)sFGUIEventType);
                if (this.ndj.isEmpty()) {
                    this.ndj = null;
                }
            }
        }
    }

    public final void aac(ljy ljy2) {
        lkl lkl2;
        if (this.ndj != null && (lkl2 = (lkl)this.ndj.get((Object)ljy2.bckj)) != null) {
            ++lkl2.bclt;
            for (Object object : lkl2.bclu) {
                object.aab(ljy2);
            }
            --lkl2.bclt;
            if (lkl2.bclt == 0 && lkl2.bclv != null) {
                for (Object object : lkl2.bclv) {
                    if (((Boolean)((nhz)object).bszw).booleanValue()) {
                        this.aac(ljy2.bckj, (lkj)((nhz)object).bszv);
                        continue;
                    }
                    this.aad(ljy2.bckj, (lkj)((nhz)object).bszv);
                }
                lkl2.bclv = null;
            }
        }
    }
}

