// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bfv
extends hty {
    private asd jM = null;

    public bfv() {
        this.setObjectType(116);
    }

    public asd Lz() {
        return this.jM;
    }

    public void a(asd asd2) {
        this.jM = asd2;
    }

    public final boolean cM(SFGUID sFGUID) {
        dar dar2 = this.AS(sFGUID.getNodeID());
        if (dar2 == null) {
            return false;
        }
        return dar2.bro;
    }

    public final SFGUID hv(int n2) {
        dar dar2 = this.AS(n2);
        if (dar2 == null) {
            return null;
        }
        return dar2.cQe;
    }

    public final void h(bxt bxt2) {
        if (bxt2 == null) {
            return;
        }
        SFGUID sFGUID = this.AT(bxt2.YO().getObjectSpaceGUID());
        if (sFGUID == null) {
            return;
        }
        ady ady2 = (ady)this.MessageDelegator.a(4879, this.GUID, sFGUID);
        this.MessageDelegator.w(ady2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13852: {
                this.a((jst)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jst jst2) {
        dar dar2 = this.AS(jst2.cC().getNodeID());
        if (dar2 == null) {
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = this.jM.fF(dar2.cQe.getObjectSpaceGUID());
        dar2.bro = sFClanAccessLevelType.canPerformInventoryOperations();
        ayy ayy2 = (ayy)this.MessageDelegator.a(13853, this.GUID, jst2.cC());
        ayy2.bro = dar2.bro;
        this.MessageDelegator.w(ayy2);
    }
}

