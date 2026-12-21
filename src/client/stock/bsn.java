// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bsn
extends bsh {
    private final czf mtv;

    public bsn(czf czf2) {
        super(czf2);
        this.mtv = czf2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12548: {
                this.aaa((fme)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aad(bse bse2) {
        assert (bse2 != null);
        super.aad(bse2);
        if (!bse2.hjk.equals(net.boys) && !bse2.hjk.equals(this.mtv.getGUID())) {
            this.aaa(bse2.hjk, bse2);
        }
    }

    private void aaa(fme fme2) {
        if (fme2.ahsd == null) {
            nhv.aav(5, "SFEventManagerWildlife", "handleEventOccuredMessage() Event is null.");
            return;
        }
        if (fme2.Position == null) {
            nhv.aav(5, "SFEventManagerWildlife", "handleEventOccuredMessage() Position is null.");
            return;
        }
    }

    @Override
    protected void aaa(SFGUID sFGUID, bse bse2) {
        assert (sFGUID != null);
        assert (bse2 != null);
        fme fme2 = (fme)this.MessageDelegator.aap(12548, this.mtv.getGUID(), sFGUID);
        fme2.ahsd = bse2;
        fme2.Position = this.mtv.gdz() != null ? this.mtv.gdz().gav() : new SFVector3(SFDarkfallConstants.alk);
        this.MessageDelegator.abd(fme2);
    }

    public void aab(int n, SFGUID sFGUID, int n2) {
        this.aaa(n, sFGUID, n2, true);
    }

    public void aaa(int n, SFGUID sFGUID, int n2, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFEventManagerWildlife", "notifyEventOccured() EventType is invalid.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFEventManagerWildlife", "notifyEventOccured() CauseObjectGUID is null.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFEventManagerWildlife", "notifyEventOccured() CauseResourceType is invalid.");
            return;
        }
        bse bse2 = new bse();
        bse2.Type = n;
        bse2.mrz = this.MessageDelegator.fcs().TotalTime;
        bse2.hjk = sFGUID;
        bse2.TargetObjectGUID = this.mtv.getGUID();
        bse2.hjl = n2;
        bse2.TargetResourceType = this.mtv.getResourceType();
        this.aaa(bse2, bl);
    }

    @Override
    protected void aaa(bse bse2, boolean bl) {
        assert (bse2 != null);
        super.aaa(bse2, bl);
        nji[] njiArray = (nji[])SFGamelogicInfo.scp().get(bse2.Type);
        if (njiArray != null) {
            this.aaa(njiArray);
        }
    }

    private void aaa(nji[] njiArray) {
        assert (njiArray != null);
        int n = njiArray.length;
        for (int i = 0; i < n; ++i) {
            if (!SFGamelogicInfo.sby().adz(this.mtv.getResourceType(), njiArray[i].ResourceType)) continue;
            assert (njiArray[i].btpx != null);
            int[] nArray = njiArray[i].btpx;
            int n2 = nArray.length;
            for (int j = 0; j < n2; ++j) {
                this.atg(nArray[j]);
            }
        }
    }

    private void atg(int n) {
        assert (n > 0);
        if (this.mtv.gdz() == null) {
            nhv.aav(5, "SFEventManagerWildlife", "sendSpecialEffectStartMessage() MeshObject is null.");
            nhv.aav(5, "SFEventManagerWildlife", "sendSpecialEffectStartMessage() Unable to start specialeffect '" + SFSpecialEffectConstants.cch(n) + "'");
            return;
        }
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.mtv.gdz().getGUID();
        gsk2.TargetPosition = this.mtv.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }
}

