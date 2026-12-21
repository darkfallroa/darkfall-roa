// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPersistence;

public class kdn
implements ndu {
    protected static hhq akvo = hhq.akxy;
    final List axsj = new LinkedList();
    final let axsk;
    private final ndk axsl = new kdo(this);
    private final ndk axsm = new kdp(this);
    private final ndn axsn = new kdq(this);
    private final ndn axso = new kdr(this);
    private final ndn axsp = new kds(this);
    private final ndn axsq = new kdt(this);
    boolean Initialized;
    int axsr;
    String axrl = "";
    boolean axrn;

    public kdn(let let2) {
        assert (let2 != null);
        this.axsk = let2;
        this.Initialized = true;
        this.bal(true);
    }

    public final void pco() {
        assert (this.Initialized);
        this.axsj.clear();
        this.axsr = 0;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.axsj.clear();
        }
        int n = this.axsj.size();
        n = sFPersistence.persist("Length", n);
        for (int i = 0; i < n; ++i) {
            String string = sFPersistence.isReading() ? "" : (String)this.axsj.get(i);
            string = sFPersistence.persist("Item" + i, string);
            if (!sFPersistence.isReading()) continue;
            this.axsj.add(string);
        }
        if (sFPersistence.isReading()) {
            this.axsr = this.axsj.size();
        }
        return sFPersistence.isReading();
    }

    void den(int n) {
        assert (n == -1 || n == 1);
        this.axsr += n;
        if (this.axsr < 0) {
            this.axsr = this.axsj.size();
        } else if (this.axsr > this.axsj.size()) {
            this.axsr = 0;
        }
        this.pcq();
    }

    private String pcp() {
        if (this.axsr == this.axsj.size()) {
            return this.axrl;
        }
        return (String)this.axsj.get(this.axsr);
    }

    private void pcq() {
        String string = this.pcp();
        this.axrn = true;
        this.axsk.pvj().bao(string);
        this.axsk.pvj().cyj(string.length());
        this.axrn = false;
    }

    private boolean bcv(String string) {
        if (this.axsj.size() == 0) {
            return false;
        }
        return string.equals(this.axsj.get(this.axsj.size() - 1));
    }

    void pcn() {
        String string = this.axsk.pvj().mvl();
        if ((string = string.trim()).length() == 0) {
            return;
        }
        if (!this.bcv(string)) {
            this.axsj.add(string);
        }
        while (this.axsj.size() > 100) {
            this.axsj.remove(0);
        }
        this.axsr = this.axsj.size();
        this.axrl = "";
    }

    void bal(boolean bl) {
        this.axsk.oux().aaa(bl, this.axsl);
        this.axsk.pvj().mvk().aaa(bl, this.axsm);
        this.axsk.aaa(bl, this.axsn, 38, SFKeyModifier.SetOfNone);
        this.axsk.aaa(bl, this.axso, 40, SFKeyModifier.SetOfNone);
        this.axsk.aaa(bl, this.axsp, 27, SFKeyModifier.SetOfNone);
        this.axsk.aaa(bl, this.axsq, 13, SFKeyModifier.SetOfNone);
    }
}

