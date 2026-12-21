// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;

public class dqm
extends cgf
implements cgj {
    private static final double yvc = 1800.0;
    private double yvd = 0.0;
    dee yve;
    private boolean rmt;
    private dqd yvf;

    public dqm(dqd dqd2) {
        this.yvf = dqd2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7956: {
                this.aaa((fwx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.Initialized && !this.rmt && this.yve != null) {
            this.acc(sFGameTime);
        }
    }

    public void cdf(int n) {
        this.yve = (dee)SFGamelogicInfo.sdn().get(n);
        if (this.yve == null) {
            this.cqy();
        } else {
            this.jkt();
        }
    }

    private void aaa(fwx fwx2) {
        if (!fwx2.aikq) {
            nhv.acz("SFCityStructureRewardGenerator", "handleInventoryResourceCreateResponseMessage: Failed to create resources");
            return;
        }
        for (int i = 0; i < fwx2.ResourceTypes.length; ++i) {
            nlg nlg2 = SFResourceConstants.bru(fwx2.ResourceTypes[i]);
            nmc nmc2 = new nmc(Integer.toString(fwx2.ahtg[i]));
            nlg[] nlgArray = new nlg[]{this.jkq(), this.jkr(), nmc2, nlg2};
            this.aaz(SFChatConstants$ChatNotificationType.NOTIFICATION_OBELISK_ALTAR_CLAN_REWARD, nlgArray);
        }
    }

    private void aaz(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        SFGUID sFGUID = this.jji();
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private nlg jkq() {
        return SFResourceConstants.bru(this.yvf.coi());
    }

    private nly jkr() {
        if (this.yvf == null) {
            return new nly("");
        }
        if (this.yvf.dxv() == null) {
            return new nly("");
        }
        if (this.yvf.dxv().dxa() == null) {
            return new nly("");
        }
        return new nly(this.yvf.dxv().dxa());
    }

    private SFGUID jji() {
        if (this.yvf == null) {
            return null;
        }
        if (this.yvf.dxv() == null) {
            return null;
        }
        return this.yvf.dxv().dxf();
    }

    private void jks() {
        this.yvd = this.MessageDelegator.fcs().TotalTime;
        if (this.yve == null) {
            return;
        }
        SFGUID sFGUID = this.jji();
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = this.yvf.adf();
        if (sFGamelogicInfo$TileRating == null) {
            return;
        }
        List list = this.yve.aaf(sFGamelogicInfo$TileRating);
        ddr[] ddrArray = dds.acy(list);
        if (sFGUID == null) {
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, sFGUID);
        fww2.ResourceTypes = new int[ddrArray.length];
        fww2.ahtg = new int[ddrArray.length];
        fww2.aiko = new afn[ddrArray.length];
        for (int i = 0; i < ddrArray.length; ++i) {
            fww2.ResourceTypes[i] = ddrArray[i].ResourceType;
            fww2.ahtg[i] = ddrArray[i].gjm;
            fww2.aiko[i] = ddrArray[i].caq != null ? new afn(ddrArray[i].caq) : new afn(new afm[0]);
        }
        fww2.aikp = false;
        this.MessageDelegator.abd(fww2);
    }

    private void acc(SFGameTime sFGameTime) {
        if (this.yvf.isEnabled() && this.acd(sFGameTime)) {
            this.jks();
        }
    }

    private boolean acd(SFGameTime sFGameTime) {
        return sFGameTime.TotalTime - this.yvd >= 1800.0;
    }

    public void cqy() {
        this.rmt = true;
    }

    public void jkt() {
        this.yvd = this.MessageDelegator.fcs().TotalTime;
        this.rmt = false;
    }
}

