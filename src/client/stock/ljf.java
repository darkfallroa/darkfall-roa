// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFGameTime;

public class ljf {
    public final ljd bcgi;
    private ljh bcgj = null;
    private List bcgk = ner.rzo();
    private boolean bcgl = false;
    private double bcgm = 0.0;
    private boolean bcgn = false;
    private int bcgo;
    private int bcgp;
    private int bcgq;

    public ljf(ljd ljd2) {
        this.bcgi = ljd2;
    }

    public ljh qae() {
        if (this.bcgj == null) {
            return this.bcgi.pzw();
        }
        return this.bcgj;
    }

    public final boolean aab(ljh ljh2) {
        if (ljh2 == this.bcgj) {
            return true;
        }
        return this.bcgk.contains(ljh2);
    }

    public void aaz(int n, int n2, int n3) {
        this.bcgn = false;
        this.bcgm = this.bcgi.getMessageDelegator().fcs().TotalTime;
        this.bcgo = n;
        this.bcgp = n2;
        this.bcgq = n3;
        this.qah();
    }

    private void qah() {
        this.bcgl = false;
        ljh ljh2 = this.bcgi.aiw(this.bcgp, this.bcgq);
        if (ljh2 == this.bcgj) {
            return;
        }
        this.bcgm = this.bcgi.getMessageDelegator().fcs().TotalTime;
        LinkedList linkedList = ner.rzo();
        for (ljh ljh3 = ljh2; ljh3 != null; ljh3 = ljh3.qbt()) {
            linkedList.add(ljh3);
        }
        for (ljh ljh4 : this.bcgk) {
            if (linkedList.contains(ljh4)) continue;
            ljh4.djs(this.bcgo);
        }
        for (ljh ljh4 : linkedList) {
            if (this.bcgk.contains(ljh4)) continue;
            ljh4.djr(this.bcgo);
        }
        this.bcgk = linkedList;
        this.bcgj = ljh2;
        this.bcgi.qad();
    }

    public void qai() {
        this.bcgl = true;
    }

    public void tick(SFGameTime sFGameTime) {
        if (this.bcgl) {
            this.qah();
        }
        if (!this.bcgn && sFGameTime.TotalTime - this.bcgm > ljc.bcfs) {
            this.bcgn = true;
            ljh ljh2 = this.bcgi.aiw(this.bcgp, this.bcgq);
            if (ljh2 != null) {
                ljh2.abd(this.bcgo, this.bcgp, this.bcgq);
            }
        }
    }
}

