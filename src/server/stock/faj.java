// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class faj
extends jle {
    public faj(cgv cgv2) {
        super(cgv2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 20481: {
                this.a((cdw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(exx exx2) {
        if (exx2.aQa == null) {
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.aZn.bu() == null) {
            return;
        }
        SFGUID sFGUID = this.aZn.bu().getGUID();
        this.a(sFGUID, exx2.aQa);
        SFVector3 sFVector3 = exx2.aQa.jH();
        jei jei2 = exx2.aQa.jJ();
        this.aZn.bu().k(sFVector3, jei2);
    }

    private void a(cdw cdw2) {
        if (cdw2.UL <= 0) {
            return;
        }
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.aZn.cp());
        jgp2.jzv = cdw2.UL;
        this.MessageDelegator.x(jgp2);
    }
}

