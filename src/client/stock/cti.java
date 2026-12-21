// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class cti
extends cth {
    private final ctd rfr = new ctd(this);
    private cdm rer = null;
    private boolean res = false;
    private int adp = 0;

    public cti() {
        super(false);
    }

    @Override
    public final cso hap() {
        return this.rfr;
    }

    @Override
    public final cdl hag() {
        return this.rer;
    }

    @Override
    public final void aab(cdl cdl2) {
        this.rer = (cdm)cdl2;
    }

    @Override
    public final boolean hal() {
        return this.res;
    }

    public final void aon(boolean bl) {
        this.res = bl;
    }

    public final void bjc(int n) {
        this.adp = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.res) {
            this.rfr.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rfr);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 13312: {
                switch (sFMessageBase.kor()) {
                    case 13332: {
                        this.aaa((ekz)sFMessageBase);
                        break;
                    }
                    default: {
                        this.aab((eli)sFMessageBase);
                    }
                }
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.res) {
            this.MessageDelegator.aoi(this.rfr.getGUID());
        }
    }

    private void aaa(ekz ekz2) {
        assert (this.res);
        if (!this.rfq.goy().fnf()) {
            return;
        }
        if (ekz2.afms) {
            this.rfq.gme().bff(ekz2.glg);
        } else {
            this.rfq.gme().gle();
        }
        ekz2.aal(this.GUID);
        ekz2.bfa(this.fpd());
        this.MessageDelegator.abd(ekz2);
    }

    private void aab(eli eli2) {
        if (this.res && eli2.kor() == 13335) {
            boolean bl = false;
            if (this.rfr != null) {
                bl = this.rfr.aam(((elk)eli2).afmz, ((elk)eli2).afna);
            }
        } else if (this.res && eli2.kor() != 13334) {
            eli2.aal(this.GUID);
            eli2.bfa(this.rgc);
            this.MessageDelegator.abd(eli2);
        } else {
            eli2.aal(this.GUID);
            eli2.bfa(net.acv(this.GUID, this.adp));
            this.MessageDelegator.abd(eli2);
        }
    }

    @Override
    public final void gwm() {
        super.gwm();
        if (this.res) {
            this.rfr.gsz();
        }
    }

    @Override
    public final void gwn() {
        super.gwn();
        if (this.res && !this.isScheduledForRemoval()) {
            this.rfr.gpw();
        }
    }

    @Override
    public final void hbp() {
        super.hbp();
    }

    @Override
    public final void aol(boolean bl) {
        super.aol(bl);
    }

    @Override
    public void ads(SFVector3 sFVector3) {
        this.rfr.aek(sFVector3);
        ((cni)this.rfq).aei(sFVector3);
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            agg agg2 = (agg)afm2;
            agg2.apx().cyx = new SFVector3(sFVector3);
        }
    }

    @Override
    public final void aaa(cod cod2) {
        ((cni)this.rfq).aab(cod2);
    }

    @Override
    public void aae(nip nip2) {
        if (!this.res) {
            nhv.aav(5, "SFFlyingMonsterClient", "notifyPositionalDataUpdated() Object is not locally controlled.");
            return;
        }
        this.rfr.aag(nip2);
    }

    @Override
    public void aap(SFVector3 sFVector3, nir nir2) {
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }
}

