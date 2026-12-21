// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fwu
extends epa {
    private avg aFf = null;
    private SFGUID acH = null;

    public fwu() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.RECALL_OF_PLAYER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        this.aFf = (avg)ayz2;
        if (hip.bqA()) {
            if (!knm.kBK) {
                this.aAC();
                return;
            }
            beo beo2 = (beo)this.br(ayz2.TargetObjectGUID);
            if (beo2 == null) {
                this.aAC();
                return;
            }
            lh lh2 = (lh)this.MessageDelegator.a(5639, this.GUID, this.GUID);
            lh2.kT = beo2.Kw().getGUID();
            this.MessageDelegator.w(lh2);
            return;
        }
        lh lh3 = (lh)this.MessageDelegator.a(5639, this.GUID, bvd.cWf);
        lh3.rH = this.aFf.cV;
        this.MessageDelegator.w(lh3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(apm apm2) {
        if (apm2.aau == null) {
            this.aAC();
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, apm2.aau);
        gnw2.FO = 2;
        gnw2.cV = null;
        gnw2.hwl = this.aFf.bku;
        this.MessageDelegator.w(gnw2);
        this.aAC();
    }

    private void a(lh lh2) {
        if (lh2.kT == null) {
            this.aAC();
            return;
        }
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, lh2.kT);
        ggn2.aNN = 1;
        this.MessageDelegator.w(ggn2);
    }
}

