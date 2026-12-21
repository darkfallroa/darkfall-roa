// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ctl
extends ctk {
    private final ctf rfw = new ctf(this);
    private cdm rer = null;
    private cpt qmp = null;
    private coe rfx = new coe(this.rfv);
    private boolean res = false;
    private int adp = 0;

    public ctl() {
        super(false);
    }

    @Override
    public final cso hap() {
        return this.rfw;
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
    public final cps hcb() {
        return this.qmp;
    }

    @Override
    public final void aaa(cps cps2) {
        this.qmp = (cpt)cps2;
    }

    @Override
    public final boolean hal() {
        return this.res;
    }

    public final void aoo(boolean bl) {
        this.res = bl;
    }

    public final void bjd(int n) {
        this.adp = n;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rfx.abj(sFGameTime);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.rfw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfw);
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
            case 16384: {
                if (this.qmp == null) {
                    nhv.aav(5, "SFGroundedMonsterClient", "receiveMessage() PaperdollManager is null.");
                    return;
                }
                this.qmp.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 5123: {
                this.rfw.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.res) {
            this.MessageDelegator.aoi(this.rfw.getGUID());
        }
    }

    private void aaa(ekz ekz2) {
        assert (this.res);
        if (!this.rfv.goy().fnf()) {
            return;
        }
        if (ekz2.afms) {
            this.rfv.gme().bff(ekz2.glg);
        } else {
            this.rfv.gme().gle();
        }
        ekz2.aal(this.GUID);
        ekz2.bfa(this.fpd());
        this.MessageDelegator.abd(ekz2);
    }

    private void aab(eli eli2) {
        if (this.res && eli2.kor() != 13334) {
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
            this.rfw.gsz();
        }
        if (this.qmp != null) {
            this.qmp.gsz();
        }
    }

    @Override
    public final void gwn() {
        super.gwn();
        if (this.res && !this.isScheduledForRemoval()) {
            this.rfw.gpw();
        }
        if (this.qmp != null) {
            this.qmp.gta();
        }
    }

    @Override
    public final void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 5: {
                if (this.res) {
                    return;
                }
                int n = ((asn)asq2).Value;
                if (this.rfw.hbx() == null || n <= 0) break;
                this.rfw.hbx().biz(n);
                break;
            }
            default: {
                super.aaa(asq2);
            }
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
        this.rfw.aek(sFVector3);
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            agg agg2 = (agg)afm2;
            agg2.apx().cyx = new SFVector3(sFVector3);
        }
    }

    @Override
    public final void aaa(cod cod2) {
        this.rfx.aaa(cod2);
    }

    @Override
    public void aae(nip nip2) {
        if (!this.res) {
            nhv.aav(5, "SFGroundedMonsterClient", "notifyPositionalDataUpdated() Object is not locally controlled.");
            return;
        }
        this.rfw.aag(nip2);
    }

    @Override
    public void aap(SFVector3 sFVector3, nir nir2) {
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }
}

