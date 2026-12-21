// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dbm {
    private ekm MessageDelegator = null;
    private dbn tgn = null;
    private dcf tgo = new dcf();
    private dcg tgp = new dcg();
    private dch tgq = new dch();
    private dci tgr = new dci();
    private dck tgs = new dck();
    private boolean Enabled = false;

    public dbm(dbn dbn2, ekm ekm2) {
        this.tgn = dbn2;
        this.MessageDelegator = ekm2;
    }

    private void ibq() {
        this.aat(this.tgo);
        this.aat(this.tgp);
        this.aat(this.tgq);
        this.aat(this.tgr);
        this.aat(this.tgs);
    }

    private void ibr() {
        this.aau(this.tgo);
        this.aau(this.tgp);
        this.aau(this.tgq);
        this.aau(this.tgr);
        this.aau(this.tgs);
    }

    public void aaa(mta mta2) {
        if (!this.Enabled) {
            return;
        }
        assert (mta2.tlp != null);
        this.tgo.aab(mta2);
        this.tgp.aab(mta2);
        this.tgq.aab(mta2);
        this.tgr.aab(mta2);
        this.tgs.aab(mta2);
        this.aaa(this.tgo);
        this.aaa(this.tgp);
        this.aaa(this.tgq);
        this.aaa(this.tgr);
        this.aaa(this.tgs);
    }

    private void aaa(dcj dcj2) {
        Cloneable cloneable;
        Object object;
        block5: {
            object = null;
            try {
                object = dcj2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                cloneNotSupportedException.printStackTrace();
                if (tgt) break block5;
                throw new AssertionError();
            }
        }
        if (dcj2 instanceof dcf) {
            cloneable = (dcf)dcj2;
            assert (((dcf)cloneable).tlp != null);
            assert (((dcf)cloneable).tlq != null);
        }
        cloneable = new ftj();
        ((ftj)cloneable).Name = dcj2.getClass().getSimpleName();
        ((ftj)cloneable).auh = object;
        ((SFMessageBase)cloneable).bfa(net.bpct);
        this.MessageDelegator.abd((SFMessageBase)cloneable);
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

    private void eyz() {
        mmr mmr2 = this.ibt();
        mmr2.dsx(2);
        this.MessageDelegator.aaa(mmr2);
    }

    private void ibs() {
        mmr mmr2 = this.ibt();
        mmr2.dsx(1);
        this.MessageDelegator.aaa(mmr2);
    }

    mmr ibt() {
        mmr mmr2 = (mmr)this.MessageDelegator.aae(537);
        mmr2.bll(this.tgn.getGUID());
        mmr2.blu(this.tgn.getGUID());
        mmr2.ayg(false);
        mmr2.bjk(false);
        mmr2.avf(false);
        return mmr2;
    }
}

