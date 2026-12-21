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

public class bsj
extends bsi {
    private final ctn mte;

    public bsj(ctn ctn2) {
        super(ctn2);
        this.mte = ctn2;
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
        if (!bse2.hjk.equals(net.boys) && !bse2.hjk.equals(this.mte.getGUID())) {
            this.aaa(bse2.hjk, bse2);
        }
    }

    private void aaa(fme fme2) {
        if (fme2.ahsd == null) {
            nhv.aav(5, "SFEventManagerMonster", "handleEventOccuredMessage() Event is null.");
            return;
        }
        if (fme2.Position == null) {
            nhv.aav(5, "SFEventManagerMonster", "handleEventOccuredMessage() Position is null.");
            return;
        }
    }

    @Override
    protected void aaa(SFGUID sFGUID, bse bse2) {
        assert (sFGUID != null);
        assert (bse2 != null);
        fme fme2 = (fme)this.MessageDelegator.aap(12548, this.mte.getGUID(), sFGUID);
        fme2.ahsd = bse2;
        fme2.Position = this.mte.gdz() != null ? this.mte.gdz().gav() : new SFVector3(SFDarkfallConstants.alk);
        this.MessageDelegator.abd(fme2);
    }

    @Override
    protected void aaa(bse bse2, boolean bl) {
        assert (bse2 != null);
        super.aaa(bse2, bl);
        this.aae(bse2);
        nji[] njiArray = (nji[])SFGamelogicInfo.scp().get(bse2.Type);
        if (njiArray != null) {
            this.aaa(njiArray);
        }
    }

    private void aaa(nji[] njiArray) {
        assert (njiArray != null);
        int n = njiArray.length;
        for (int i = 0; i < n; ++i) {
            if (!SFGamelogicInfo.sby().adz(this.mte.getResourceType(), njiArray[i].ResourceType)) continue;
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
        if (this.mte.gdz() == null) {
            nhv.aav(5, "SFEventManagerMonster", "sendSpecialEffectStartMessage() MeshObject is null.");
            nhv.aav(5, "SFEventManagerMonster", "sendSpecialEffectStartMessage() Unable to start specialeffect '" + SFSpecialEffectConstants.cch(n) + "'");
            return;
        }
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.mte.gdz().getGUID();
        gsk2.TargetPosition = this.mte.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }
}

