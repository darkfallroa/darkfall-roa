// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;

public class lvd {
    private static lvd lzh = new lvd();
    private Vector lzi = new Vector();
    private int lzj = -1;
    private bkm aNa = null;
    private boolean bhw = false;
    private frh fx = null;

    public void a(bkm bkm2) {
        this.aNa = bkm2;
    }

    public void b(frh frh2) {
        this.fx = frh2;
    }

    public static lvd crd() {
        return lzh;
    }

    public void mX(SFGUID sFGUID) {
        for (int i2 = 0; i2 < this.lzi.size(); ++i2) {
            ((qq)this.lzi.get(i2)).Y(sFGUID);
        }
    }

    public void ab(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        if (this.bhw) {
            return;
        }
        this.crf();
        this.a(new fqm(this, sFGUID, sFGUID2));
        dkh.c(0, "SFUndoManager", "adding action " + this.lzi.lastElement() + " at " + (this.lzi.size() - 1));
        ++this.lzj;
    }

    public void mY(SFGUID sFGUID) {
        if (this.bhw) {
            return;
        }
        this.crf();
        this.a(new anz(this, sFGUID));
        dkh.c(0, "SFUndoManager", "adding action " + this.lzi.lastElement() + " at " + (this.lzi.size() - 1));
        ++this.lzj;
    }

    public void cre() {
        if (this.bhw) {
            return;
        }
        this.crf();
        this.a(new fhm(this));
        dkh.c(0, "SFUndoManager", "adding action " + this.lzi.lastElement() + " at " + (this.lzi.size() - 1));
        ++this.lzj;
    }

    public void mZ(SFGUID sFGUID) {
        if (this.bhw) {
            return;
        }
        this.crf();
        this.a(new isx(this, sFGUID));
        dkh.c(0, "SFUndoManager", "adding action " + this.lzi.lastElement() + " at " + (this.lzi.size() - 1));
        ++this.lzj;
    }

    private void crf() {
        int n2 = this.lzi.size() - this.lzj - 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.lzi.remove(this.lzj + 1);
        }
        if (this.lzj > -1) {
            ((qq)this.lzi.get(this.lzj)).mn();
        }
    }

    public void undo() {
        if (this.lzj == -1) {
            return;
        }
        dkh.c(0, "SFUndoManager", "undoing operation " + this.lzj + "/" + this.lzi.size() + " " + this.lzi.get(this.lzj));
        this.crg();
        ((qq)this.lzi.get(this.lzj)).mn();
        ((qq)this.lzi.get(this.lzj)).mm();
        this.crh();
        --this.lzj;
    }

    private void a(qq qq2) {
        this.lzi.add(qq2);
        if (this.lzi.size() > 1000) {
            this.lzi.remove(0);
            --this.lzj;
        }
    }

    public void redo() {
        ++this.lzj;
        if (this.lzj >= this.lzi.size()) {
            --this.lzj;
            return;
        }
        dkh.c(0, "SFUndoManager", "REdoing operation " + this.lzj + "/" + this.lzi.size() + " " + this.lzi.get(this.lzj));
        this.crg();
        ((qq)this.lzi.get(this.lzj)).perform();
        this.crh();
    }

    private void crg() {
        this.bhw = true;
    }

    private void crh() {
        this.bhw = false;
    }

    private SFObjectSpaceManager bkz() {
        return ((guv)this.aNa.getMessageDelegator()).bkz();
    }

    static /* synthetic */ SFObjectSpaceManager a(lvd lvd2) {
        return lvd2.bkz();
    }

    static /* synthetic */ frh b(lvd lvd2) {
        return lvd2.fx;
    }

    static /* synthetic */ bkm c(lvd lvd2) {
        return lvd2.aNa;
    }
}

