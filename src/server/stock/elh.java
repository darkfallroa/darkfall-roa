// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import spenefett.util.SFGameTime;

public class elh {
    private static final boolean Xi = false;
    private final guv bhb;
    private ArrayList fqS = kvs.Il(5);

    public elh(guv guv2) {
        this.bhb = guv2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.fqS.isEmpty()) {
            return;
        }
        this.aEi();
    }

    public void a(kz kz2) {
        if (kz2.ri <= 0) {
            return;
        }
        if (kz2.rj == null) {
            return;
        }
        abj abj2 = new abj();
        abj2.bu = kz2.ac();
        abj2.ada = kz2.cC();
        abj2.ri = kz2.ri;
        abj2.rj = kz2.rj;
        abj2.adb = false;
        if (this.fqS.contains(abj2)) {
            assert (false);
            return;
        }
        this.a(abj2);
        if (abj2.adb) {
            this.b(abj2);
        } else {
            this.fqS.add(abj2);
        }
    }

    public void a(hki hki2) {
        if (hki2.rj == null) {
            return;
        }
        Iterator iterator = this.fqS.iterator();
        while (iterator.hasNext()) {
            abj abj2 = (abj)iterator.next();
            if (!abj2.ada.equals(hki2.cC()) || !abj2.rj.equals(hki2.rj)) continue;
            iterator.remove();
            return;
        }
    }

    private void a(abj abj2) {
        assert (abj2 != null);
        assert (!abj2.adb);
        kof kof2 = this.bhb.bkz().br(abj2.rj);
        switch (abj2.ri) {
            case 1: {
                if (kof2 == null) {
                    return;
                }
                abj2.adb = true;
                break;
            }
            case 2: {
                if (kof2 == null) {
                    return;
                }
                if (!(kof2 instanceof bdf)) {
                    assert (false);
                    return;
                }
                bdf bdf2 = (bdf)kof2;
                if (!bdf2.isReadyToRun()) break;
                abj2.adb = true;
                break;
            }
            case 3: {
                if (kof2 != null) {
                    return;
                }
                abj2.adb = true;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
    }

    private void aEi() {
        Iterator iterator = this.fqS.iterator();
        while (iterator.hasNext()) {
            abj abj2 = (abj)iterator.next();
            this.a(abj2);
            if (!abj2.adb) continue;
            this.b(abj2);
            iterator.remove();
        }
    }

    private void b(abj abj2) {
        assert (abj2 != null);
        assert (abj2.ada != null);
        assert (abj2.ri > 0);
        assert (abj2.rj != null);
        assert (abj2.adb);
        kae kae2 = (kae)this.bhb.a(12294, this.bhb.getGUID(), abj2.ada);
        kae2.bu = abj2.bu;
        kae2.ri = abj2.ri;
        kae2.jXC = abj2.rj;
        this.bhb.w(kae2);
    }
}

