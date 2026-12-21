// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.renderresponse.SFRenderResponseBase;

public class dbp {
    private boolean Enabled = false;
    private ekm MessageDelegator = null;
    private dbn tgn = null;
    private dbq thm = new dbq();
    private dbs thn = new dbs();
    private dbu tho = new dbu();
    private dby thp = new dby();
    private dcb thq = new dcb();
    private dcd thr = new dcd();
    private dbw ths = new dbw();
    private dcl tht = new dcl();
    private dcm thu = new dcm();
    private dco thv = new dco();

    private void ibq() {
        this.aat(this.thm);
        this.aat(this.thn);
        this.aat(this.tho);
        this.aat(this.thp);
        this.aat(this.thq);
        this.aat(this.thr);
        this.aat(this.ths);
        this.aat(this.tht);
        this.aat(this.thu);
        this.aat(this.thv);
    }

    private void ibr() {
        this.aau(this.thm);
        this.aau(this.thn);
        this.aau(this.tho);
        this.aau(this.thp);
        this.aau(this.thq);
        this.aau(this.thr);
        this.aau(this.ths);
        this.aau(this.tht);
        this.aau(this.thu);
        this.aau(this.thv);
    }

    private void aat(Object object) {
        fti fti2 = new fti();
        fti2.Name = object.getClass().getSimpleName();
        fti2.afsn = true;
        fti2.aiep = object.getClass();
        fti2.bfa(net.bpct);
        fti2.aal(this.tgn.getGUID());
        this.MessageDelegator.abd(fti2);
    }

    private void aau(Object object) {
        fti fti2 = new fti();
        fti2.Name = object.getClass().getSimpleName();
        fti2.afsn = false;
        fti2.aiep = Class.class;
        fti2.bfa(net.bpct);
        fti2.aal(this.tgn.getGUID());
        this.MessageDelegator.abd(fti2);
    }

    public dbp(dbn dbn2, ekm ekm2) {
        this.tgn = dbn2;
        this.MessageDelegator = ekm2;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl) {
        if (this.Enabled == bl) {
            return;
        }
        if (this.Enabled) {
            this.eyz();
            this.ibr();
        } else {
            this.ibq();
            this.ibs();
        }
        this.Enabled = bl;
    }

    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        if (!this.Enabled) {
            return;
        }
        switch (sFRenderResponseBase.abi()) {
            case 3: {
                this.aaa((mfn)sFRenderResponseBase);
                break;
            }
            case 4: {
                this.aaa((mfo)sFRenderResponseBase);
                break;
            }
            default: {
                nhv.aav(5, "SFRenderSensorManager", "receiveRenderResponse() Unknown type!");
                assert (false);
                break;
            }
        }
    }

    private void aaa(mfn mfn2) {
        this.thm.aab(mfn2);
        this.thn.aab(mfn2);
        this.tho.aab(mfn2);
        this.thp.aab(mfn2);
        this.thq.aab(mfn2);
        this.thr.aab(mfn2);
        this.ths.aab(mfn2);
        this.aaa(this.thm);
        this.aaa(this.thn);
        this.aaa(this.tho);
        this.aaa(this.thp);
        this.aaa(this.thq);
        this.aaa(this.thr);
        this.aaa(this.ths);
    }

    private void aaa(dca dca2) {
        Object object;
        block2: {
            object = null;
            try {
                object = dca2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                cloneNotSupportedException.printStackTrace();
                if (thw) break block2;
                throw new AssertionError();
            }
        }
        ftj ftj2 = new ftj();
        ftj2.Name = dca2.getClass().getSimpleName();
        ftj2.auh = object;
        ftj2.bfa(net.bpct);
        this.MessageDelegator.abd(ftj2);
    }

    private void aaa(mfo mfo2) {
        this.tht.aab(mfo2);
        this.thu.aab(mfo2);
        this.thv.aab(mfo2);
        this.aaa(this.tht);
        this.aaa(this.thu);
        this.aaa(this.thv);
    }

    private void eyz() {
        mey mey2 = this.ick();
        mey2.dnc(2);
        this.MessageDelegator.aab(mey2);
    }

    private void ibs() {
        mey mey2 = this.ick();
        mey2.dnc(1);
        this.MessageDelegator.aab(mey2);
    }

    private mey ick() {
        mey mey2 = (mey)this.MessageDelegator.cfr(10);
        mey2.bll(this.tgn.getGUID());
        mey2.blt(this.tgn.getGUID());
        mey2.blu(this.tgn.getGUID());
        return mey2;
    }
}

