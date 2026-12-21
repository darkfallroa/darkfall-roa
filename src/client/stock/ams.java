// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class ams
extends cgf
implements cgj {
    public static final boolean ffg = true;
    private double ffh = 0.0;
    private LinkedList ffi = ner.rzo();
    private LinkedList ffj = ner.rzo();
    private HashSet ffk = new HashSet();
    private Set ffl = ner.rzl();

    protected ams() {
        this.GUID = net.tzr;
    }

    protected abstract void blh();

    protected void aad(amt amt2) {
        this.ffj.add(amt2);
    }

    protected void aaa(amt amt2, String string) {
        this.ffi.add(new nhz(amt2, string));
    }

    public void agu(SFGUID sFGUID) {
        this.ffl.add(sFGUID);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        ArrayList<amt> arrayList;
        if (!this.ffl.isEmpty()) {
            this.ffl.removeIf(sFGUID -> {
                this.MessageDelegator.bel((SFGUID)sFGUID);
                return true;
            });
        }
        while (!this.ffi.isEmpty()) {
            arrayList = (nhz)this.ffi.pollFirst();
            ((amt)((nhz)((Object)arrayList)).bszv).adx((String)((nhz)((Object)arrayList)).bszw);
        }
        if (!this.ffj.isEmpty()) {
            arrayList = (amt)this.ffj.pollFirst();
            ((amt)((Object)arrayList)).ffu = true;
            ((amt)((Object)arrayList)).bmj();
            ((amt)((Object)arrayList)).ffu = false;
        }
        if (!this.ffk.isEmpty()) {
            arrayList = new ArrayList<amt>();
            this.ffk.removeIf(amt2 -> {
                if (amt2.bmd()) {
                    arrayList.add((amt)amt2);
                    return true;
                }
                return false;
            });
            arrayList.forEach(amt2 -> this.aac((amt)amt2));
        }
        if (sFGameTime.TotalTime - this.ffh > 30.0) {
            this.ffh = sFGameTime.TotalTime;
            this.blh();
        }
    }

    protected final void adz(String string) {
        nhv.aav(5, "SFPersistenceManagerNew(" + this.getClass().getSimpleName() + ")", "fatalError: FATAL ERROR " + string);
        assert (false);
        nsf.sum().errorExit(string);
    }

    protected final void aae(amt amt2) {
        if (amt2 != null && amt2.isInitialized()) {
            this.MessageDelegator.aoi(amt2.getGUID());
        }
    }

    protected final amt aaf(amt amt2) {
        if (!amt2.isInitialized()) {
            amt2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(amt2);
        }
        return amt2;
    }

    protected void blx() {
        for (amt amt2 : this.ffk) {
            if (!(amt2 instanceof amn)) continue;
            ((amn)amt2).aiq(0);
        }
    }

    protected final void aag(amt amt2) {
        if (amt2.bmc()) {
            nhv.aav(5, "SFPersistenceManagerNew", "startChildWorker(): Child already working");
            assert (false);
            return;
        }
        this.ffk.add(amt2);
        amt2.bmb();
    }

    protected void aac(amt amt2) {
    }
}

