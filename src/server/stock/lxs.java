// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGameTime;

public class lxs {
    private final List lBa = kvs.cgy();
    private final Map lBb = kvs.cgz();
    private final Map lBc = kvs.cgz();
    private final jhk aaM;
    private final dux dXA = hsj.bvF();

    public lxs(jhk jhk2) {
        this.aaM = jhk2;
    }

    public void af(SFGameTime sFGameTime) {
        if (this.lBb.isEmpty()) {
            return;
        }
        Iterator iterator = this.lBb.values().iterator();
        while (iterator.hasNext()) {
            hu hu2 = (hu)iterator.next();
            if (hu2.mM > sFGameTime.TotalTime) continue;
            if (hu2.mO) {
                hu2.mM += hu2.mN;
                fdk fdk2 = (fdk)this.dXA.pi(hu2.mL);
                if (fdk2 == null) {
                    dkh.c(5, "SFActionTimerManager", "checkActionTimers() Could not find listitem for action " + hu2.mL);
                    iterator.remove();
                    hu2.reset();
                    this.lBa.add(hu2);
                    continue;
                }
                this.aaM.h(fdk2, true);
                continue;
            }
            iterator.remove();
            hu2.reset();
            this.lBa.add(hu2);
        }
    }

    public boolean LZ(int n2) {
        assert (n2 > 0);
        Integer n3 = new Integer(n2);
        if (this.lBb.containsKey(n3)) {
            return true;
        }
        return this.lBc.containsKey(n3);
    }

    public void a(int n2, double d2, boolean bl2) {
        assert (n2 > 0);
        hu hu2 = null;
        if (this.lBa.size() > 0) {
            hu2 = (hu)this.lBa.get(0);
        } else {
            hu2 = new hu(this);
            this.lBa.add(new hu(this));
        }
        hu2.mL = n2;
        hu2.mN = d2;
        hu2.mO = bl2;
        if (d2 == -2.0 || d2 == -3.0) {
            hu2.mM = d2;
            this.lBc.put(new Integer(n2), hu2);
        } else {
            hu2.mM = this.aaM.getMessageDelegator().yx().TotalTime + d2;
            this.lBb.put(new Integer(n2), hu2);
        }
    }

    public void Ma(int n2) {
        this.lBc.remove(n2);
    }

    public void Mb(int n2) {
        assert (n2 > 0);
        hu hu2 = (hu)this.lBb.get(n2);
        if (hu2 == null) {
            dkh.c(5, "SFActionTimerManager", "stopRestartingTimer() ActionTimer for action '" + this.dXA.getName(n2) + "' was not found.");
            return;
        }
        hu2.mO = false;
    }

    static /* synthetic */ dux a(lxs lxs2) {
        return lxs2.dXA;
    }
}

