// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lnk {
    private final List bdwc = ner.rzj();
    private final Map bdwd = ner.rzk();
    private final Map bdwe = ner.rzk();
    private final SFGamelogicActionHandler bdwf;
    final SFListItemTree bdwg = SFGamelogicInfo.sbu();

    public lnk(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.bdwf = sFGamelogicActionHandler;
    }

    public void acr(SFGameTime sFGameTime) {
        if (this.bdwd.isEmpty()) {
            return;
        }
        Iterator iterator = this.bdwd.values().iterator();
        while (iterator.hasNext()) {
            lnl lnl2 = (lnl)iterator.next();
            if (lnl2.dhw > sFGameTime.TotalTime) continue;
            if (lnl2.bdwi) {
                lnl2.dhw += lnl2.shd;
                ned ned2 = (ned)this.bdwg.dxj(lnl2.agur);
                if (ned2 == null) {
                    nhv.aav(5, "SFActionTimerManager", "checkActionTimers() Could not find listitem for action " + lnl2.agur);
                    iterator.remove();
                    lnl2.reset();
                    this.bdwc.add(lnl2);
                    continue;
                }
                this.bdwf.aaa(ned2, true);
                continue;
            }
            iterator.remove();
            lnl2.reset();
            this.bdwc.add(lnl2);
        }
    }

    public boolean dkj(int n) {
        assert (n > 0);
        Integer n2 = new Integer(n);
        if (this.bdwd.containsKey(n2)) {
            return true;
        }
        return this.bdwe.containsKey(n2);
    }

    public void aaa(int n, double d, boolean bl) {
        assert (n > 0);
        lnl lnl2 = null;
        if (this.bdwc.size() > 0) {
            lnl2 = (lnl)this.bdwc.get(0);
        } else {
            lnl2 = new lnl(this);
            this.bdwc.add(new lnl(this));
        }
        lnl2.agur = n;
        lnl2.shd = d;
        lnl2.bdwi = bl;
        if (d == -2.0 || d == -3.0) {
            lnl2.dhw = d;
            this.bdwe.put(new Integer(n), lnl2);
        } else {
            lnl2.dhw = this.bdwf.getMessageDelegator().fcs().TotalTime + d;
            this.bdwd.put(new Integer(n), lnl2);
        }
    }

    public void dkk(int n) {
        this.bdwe.remove(n);
    }

    public void dkl(int n) {
        assert (n > 0);
        lnl lnl2 = (lnl)this.bdwd.get(n);
        if (lnl2 == null) {
            nhv.aav(5, "SFActionTimerManager", "stopRestartingTimer() ActionTimer for action '" + this.bdwg.dww(n) + "' was not found.");
            return;
        }
        lnl2.bdwi = false;
    }
}

