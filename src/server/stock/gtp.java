// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gtp
extends esw {
    private SFGUID fEp;

    @Override
    public void initialize() {
        this.fEp = bvd.jG(this.GUID.getNodeID());
        if (hip.gQ != null) {
            eov eov2 = (eov)this.MessageDelegator.a(11043, this.GUID, this.GUID);
            this.MessageDelegator.w(eov2);
        }
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11043: {
                this.a((eov)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(eov eov2) {
        if (hip.gQ == null) {
            dkh.c(5, this.getClass().getName(), "handleCharacterSelectMessage() : CharacterGUID is null!!!");
            assert (false);
            return;
        }
        dkh.c(0, this.getClass().getName(), "handleCharacterSelectMessage() : CharGUID = " + hip.gQ);
        bna bna2 = (bna)this.MessageDelegator.b(264, this.GUID, this.fEp);
        bna2.m(hip.gQ);
        this.MessageDelegator.b(bna2);
    }
}

