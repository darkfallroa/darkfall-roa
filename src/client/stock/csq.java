// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class csq
extends cso
implements cgj {
    private boolean rci = true;

    public csq(css css2) {
        super(css2);
    }

    public void aoh(boolean bl) {
        this.rci = bl;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20483: {
                this.aaa((gck)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected abstract void aaa(gck var1);

    protected final void aaa(SFGUID sFGUID, nip nip2) {
        this.aaa(sFGUID, nip2, null, null, false);
    }

    protected final void aaa(SFGUID sFGUID, nip nip2, SFGUID sFGUID2, nip nip3) {
        this.aaa(sFGUID, nip2, sFGUID2, nip3, true);
    }

    protected final void aae(SFGUID sFGUID, nip nip2) {
        this.aaa(sFGUID, nip2, null, null, true);
    }

    private void aaa(SFGUID sFGUID, nip nip2, SFGUID sFGUID2, nip nip3, boolean bl) {
        if (sFGUID == null || nip2 == null) {
            nhv.aav(5, "SFControllerManagerServer", "sendUpdateMeshObjectMessage() null argument.");
            return;
        }
        SFGUID sFGUID3 = net.boyy;
        if (sFGUID.getNodeID() != this.GUID.getNodeID()) {
            sFGUID3 = net.acu(net.boyy, sFGUID.getNodeID());
        }
        heb heb2 = (heb)this.MessageDelegator.aap(12041, sFGUID, sFGUID3);
        heb2.afnn = 4;
        heb2.pql = nip2;
        if (bl) {
            heb2.afnn |= 8;
            heb2.chzf = sFGUID2;
            heb2.chzg = nip3;
        }
        this.MessageDelegator.abd(heb2);
    }

    private void aoi(boolean bl) {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.rcd.gdz().gau());
        mkj2.drg(1);
        mkj2.afd(bl);
        this.MessageDelegator.aaa(mkj2);
    }
}

