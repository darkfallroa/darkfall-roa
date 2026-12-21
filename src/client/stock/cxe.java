// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFContainerViewManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cxe
extends cxc
implements cdt {
    private cdm rer = null;
    private int adp = 0;
    private boolean nwh = false;
    private boolean sgc = false;
    private SFGUID sgd = null;
    private SFGUID sge = null;

    public cxe() {
        super(false);
    }

    @Override
    public final cdl hag() {
        return this.rer;
    }

    @Override
    public final void aab(cdl cdl2) {
        this.rer = (cdm)cdl2;
    }

    public boolean ffv() {
        return this.nwh;
    }

    public boolean hni() {
        return this.sgc;
    }

    public void axw(SFGUID sFGUID) {
        this.sge = sFGUID;
        assert (this.sge != null);
        if (this.rer == null) {
            return;
        }
        this.rer.ale(true);
    }

    public SFContainerViewManager axx(SFGUID sFGUID) {
        this.sge = sFGUID;
        assert (this.sge != null);
        SFGUID sFGUID2 = this.rer.ale(false);
        return ((cdc)this.rer.fgb()).asj(sFGUID2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.nwh) {
            return;
        }
        if (this.rer != null && this.rer.fgb() != null) {
            this.nwh = true;
            this.rer.fgb().aku(true);
        }
    }

    @Override
    public final SFGUID fpd() {
        return this.sgd;
    }

    @Override
    public void initialize() {
        assert (this.rer == null);
        super.initialize();
        this.nwh = false;
        if (this.ObjectType == 116) {
            far far2 = (far)this.MessageDelegator.aap(13852, this.GUID, this.sgd);
            this.MessageDelegator.abd(far2);
        }
    }

    @Override
    public final void fpe() {
        this.fgu();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 7936: {
                if (this.rer == null) {
                    return;
                }
                this.rer.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 9986: {
                        this.aaa((gue)sFMessageBase);
                        break block0;
                    }
                    case 4878: {
                        this.aaa((gko)sFMessageBase);
                        break block0;
                    }
                    case 13853: {
                        this.aaa((fas)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void hnj() {
        assert (this.sgc);
        this.nwh = false;
        this.sgc = false;
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                this.adp = ((asn)asq2).Value;
                this.sgd = net.acv(this.GUID, this.adp);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    private void aaa(fas fas2) {
        if (this.rer == null) {
            return;
        }
        this.rer.alb(fas2.ooh);
        this.rer.alc(fas2.ooi);
    }

    private void aaa(gko gko2) {
        if (!gko2.aej().equals(this.sge)) {
            return;
        }
        if (this.rer == null) {
            return;
        }
        if (this.rer != null) {
            this.rer.fpb();
        }
        this.sgc = true;
    }

    private void aaa(gue gue2) {
        if (!gue2.aej().equals(this.sgd)) {
            return;
        }
        if (this.rer != null) {
            this.rer.fpb();
        }
        this.sgc = true;
    }

    private void fgu() {
        assert (this.rer.fgb() != null);
        assert (this.sge != null);
        gkp gkp2 = (gkp)this.MessageDelegator.aap(4879, this.GUID, this.sge);
        this.MessageDelegator.abd(gkp2);
    }
}

