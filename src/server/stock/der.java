// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;

public class der
extends fbd {
    private SFObjectSpaceManager epH = null;

    @Override
    public void initialize() {
        super.initialize();
        this.epH = this.MessageDelegator.aKm().bkz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4623: {
                this.a((kzk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kzk kzk2) {
        kof kof2 = this.epH.br(kzk2.gQ);
        if (kof2 == null) {
            return;
        }
        if (!(kof2 instanceof drx)) {
            return;
        }
        drx drx2 = (drx)kof2;
        if (hip.bqy() && kzk2.kQW != null) {
            if (drx2.br() == lft.kYu) {
                return;
            }
            kzk2.kQW.multiply(0.25f);
        }
        drx2.atF().o(kzk2.kQW);
    }
}

