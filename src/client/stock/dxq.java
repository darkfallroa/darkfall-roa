// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGameTime;

public class dxq {
    private static final boolean aakl = false;
    private final dxg aakm;
    private ArrayList aakn = ner.dwb(5);

    public dxq(dxg dxg2) {
        this.aakm = dxg2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.aakn.isEmpty()) {
            return;
        }
        this.kde();
    }

    public void aaa(gep gep2) {
        if (gep2.aake <= 0) {
            return;
        }
        if (gep2.aakf == null) {
            return;
        }
        dxo dxo2 = new dxo();
        dxo2.nhn = gep2.hqo();
        dxo2.afs = gep2.aej();
        dxo2.aake = gep2.aake;
        dxo2.aakf = gep2.aakf;
        dxo2.aakg = false;
        if (this.aakn.contains(dxo2)) {
            assert (false);
            return;
        }
        this.aaa(dxo2);
        if (dxo2.aakg) {
            this.aab(dxo2);
        } else {
            this.aakn.add(dxo2);
        }
    }

    public void aaa(gev gev2) {
        if (gev2.aakf == null) {
            return;
        }
        Iterator iterator = this.aakn.iterator();
        while (iterator.hasNext()) {
            dxo dxo2 = (dxo)iterator.next();
            if (!dxo2.afs.equals(gev2.aej()) || !dxo2.aakf.equals(gev2.aakf)) continue;
            iterator.remove();
            return;
        }
    }

    private void aaa(dxo dxo2) {
        assert (dxo2 != null);
        assert (!dxo2.aakg);
        SFObject sFObject = this.aakm.kbs().aad(dxo2.aakf);
        switch (dxo2.aake) {
            case 1: {
                if (sFObject == null) {
                    return;
                }
                dxo2.aakg = true;
                break;
            }
            case 2: {
                if (sFObject == null) {
                    return;
                }
                if (!(sFObject instanceof cjc)) {
                    assert (false);
                    return;
                }
                cjc cjc2 = (cjc)sFObject;
                if (!cjc2.isReadyToRun()) break;
                dxo2.aakg = true;
                break;
            }
            case 3: {
                if (sFObject != null) {
                    return;
                }
                dxo2.aakg = true;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
    }

    private void kde() {
        Iterator iterator = this.aakn.iterator();
        while (iterator.hasNext()) {
            dxo dxo2 = (dxo)iterator.next();
            this.aaa(dxo2);
            if (!dxo2.aakg) continue;
            this.aab(dxo2);
            iterator.remove();
        }
    }

    private void aab(dxo dxo2) {
        assert (dxo2 != null);
        assert (dxo2.afs != null);
        assert (dxo2.aake > 0);
        assert (dxo2.aakf != null);
        assert (dxo2.aakg);
        get get2 = (get)this.aakm.aap(12294, this.aakm.getGUID(), dxo2.afs);
        get2.nhn = dxo2.nhn;
        get2.aake = dxo2.aake;
        get2.aixj = dxo2.aakf;
        this.aakm.abd(get2);
    }
}

