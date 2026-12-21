// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class pyo {
    private static pyo cbyc = new pyo();
    private Vector cbyd = new Vector();
    private int cbye = -1;
    aev bxkw = null;
    private boolean yug = false;
    nvt bwdk = null;

    public void aaa(aev aev2) {
        this.bxkw = aev2;
    }

    public void aad(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public static pyo uhv() {
        return cbyc;
    }

    public void bnv(SFGUID sFGUID) {
        for (int i = 0; i < this.cbyd.size(); ++i) {
            ((pyp)this.cbyd.get(i)).bny(sFGUID);
        }
    }

    public void acy(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        if (this.yug) {
            return;
        }
        this.uhx();
        this.aaa(new pyu(this, sFGUID, sFGUID2));
        nhv.aav(0, "SFUndoManager", "adding action " + String.valueOf(this.cbyd.lastElement()) + " at " + (this.cbyd.size() - 1));
        ++this.cbye;
    }

    public void bnw(SFGUID sFGUID) {
        if (this.yug) {
            return;
        }
        this.uhx();
        this.aaa(new pys(this, sFGUID));
        nhv.aav(0, "SFUndoManager", "adding action " + String.valueOf(this.cbyd.lastElement()) + " at " + (this.cbyd.size() - 1));
        ++this.cbye;
    }

    public void uhw() {
        if (this.yug) {
            return;
        }
        this.uhx();
        this.aaa(new pyq(this));
        nhv.aav(0, "SFUndoManager", "adding action " + String.valueOf(this.cbyd.lastElement()) + " at " + (this.cbyd.size() - 1));
        ++this.cbye;
    }

    public void bnx(SFGUID sFGUID) {
        if (this.yug) {
            return;
        }
        this.uhx();
        this.aaa(new pyt(this, sFGUID));
        nhv.aav(0, "SFUndoManager", "adding action " + String.valueOf(this.cbyd.lastElement()) + " at " + (this.cbyd.size() - 1));
        ++this.cbye;
    }

    private void uhx() {
        int n = this.cbyd.size() - this.cbye - 1;
        for (int i = 0; i < n; ++i) {
            this.cbyd.remove(this.cbye + 1);
        }
        if (this.cbye > -1) {
            ((pyp)this.cbyd.get(this.cbye)).uic();
        }
    }

    public void tee() {
        if (this.cbye == -1) {
            return;
        }
        nhv.aav(0, "SFUndoManager", "undoing operation " + this.cbye + "/" + this.cbyd.size() + " " + String.valueOf(this.cbyd.get(this.cbye)));
        this.uhy();
        ((pyp)this.cbyd.get(this.cbye)).uic();
        ((pyp)this.cbyd.get(this.cbye)).uib();
        this.uhz();
        --this.cbye;
    }

    private void aaa(pyp pyp2) {
        this.cbyd.add(pyp2);
        if (this.cbyd.size() > 1000) {
            this.cbyd.remove(0);
            --this.cbye;
        }
    }

    public void tef() {
        ++this.cbye;
        if (this.cbye >= this.cbyd.size()) {
            --this.cbye;
            return;
        }
        nhv.aav(0, "SFUndoManager", "REdoing operation " + this.cbye + "/" + this.cbyd.size() + " " + String.valueOf(this.cbyd.get(this.cbye)));
        this.uhy();
        ((pyp)this.cbyd.get(this.cbye)).uia();
        this.uhz();
    }

    private void uhy() {
        this.yug = true;
    }

    private void uhz() {
        this.yug = false;
    }

    SFObjectSpaceManager kbs() {
        return ((dxg)this.bxkw.getMessageDelegator()).kbs();
    }

    public void aat(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFGUID == null || sFVector3 == null) {
            return;
        }
        this.aau(sFGUID, sFVector3);
        if (this.bxkw != null && this.bxkw.alc() != null) {
            this.aau(this.bxkw.alc().jvu(), sFVector3);
        }
    }

    private void aau(SFGUID sFGUID, SFVector3 sFVector3) {
        duw duw2;
        SFVector3 sFVector32;
        if (sFGUID == null || this.bxkw == null) {
            return;
        }
        SFObject sFObject = this.kbs().aad(sFGUID);
        if (sFObject instanceof duw && (sFVector32 = (duw2 = (duw)sFObject).getPosition()) != null) {
            duw2.setPosition(new SFVector3(sFVector32.x + sFVector3.x, sFVector32.y + sFVector3.y, sFVector32.z + sFVector3.z));
        }
    }
}

