// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.rewardgenerator.SFRewardSourceType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class dfi
extends cgf
implements dua {
    public static final String vol = "SFPlayerGroupIntervalLootGenerator";
    private List vom = ner.rzj();
    private int von = -1;
    private List voo;
    private Map vop = ner.rzk();
    private Map voq = ner.rzk();
    private int vor = 0;
    private final SFRewardSourceType vos;
    private final String vot;
    private final SFChatConstants$ChatNotificationType vou;
    private final SFChatConstants$ChatNotificationType vov;

    public dfi(List list, SFRewardSourceType sFRewardSourceType, String string, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2) {
        this.voo = list;
        this.vos = sFRewardSourceType;
        this.vot = string;
        this.vov = sFChatConstants$ChatNotificationType;
        this.vou = sFChatConstants$ChatNotificationType2;
    }

    @Override
    public void initialize() {
        super.initialize();
        for (dak dak2 : this.voo) {
            int n;
            ++this.vor;
            this.vop.put(n, dak2);
            double d = 1.0 * dak2.hzi();
            if (d <= 0.0) {
                nhv.aav(5, vol, "initialize() interval loot entry has interval " + dak2.hzi() + " s - no timer created for it");
                this.vop.remove(n);
                continue;
            }
            duc duc2 = new duc(d, this, n);
            duc2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(duc2);
            this.voq.put(n, duc2);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        for (duc duc2 : this.voq.values()) {
            if (!duc2.isActive()) continue;
            duc2.stop();
        }
    }

    @Override
    public void aha(int n) {
        if (this.vop.containsKey(n)) {
            this.bvs(n);
        }
    }

    private void bvs(int n) {
        if (this.vom.isEmpty()) {
            return;
        }
        dak dak2 = (dak)this.vop.get(n);
        if (!dak2.hzj()) {
            nhv.acv(vol, "generateCommonLoot() Primary roll failed, won't roll individual items");
            return;
        }
        ddr[] ddrArray = dds.acz(dak2.hzg());
        if (ddrArray.length == 0) {
            nhv.acv(vol, "generateCommonLoot() Roll generated no items!");
            return;
        }
        dfj dfj2 = this.iif();
        if (dfj2 == null) {
            nhv.acz(vol, "generateCommonLoot() Failed to select a player!");
            return;
        }
        for (int i = 0; i < ddrArray.length; ++i) {
            ddr ddr2 = ddrArray[i];
            String string = SFGamelogicInfo.dxd(ddr2.ResourceType);
            if (this.vov != null) {
                for (dfj dfj3 : this.vom) {
                    if (dfj3.equals(dfj2)) continue;
                    this.aae(dfj3.eut(), this.vov, new nly(dfj2.getName()), new nls(ddr2.gjm), new nmc(string), new nmc(this.vot));
                }
            }
            if (this.vou == null) continue;
            this.aae(dfj2.eut(), this.vou, new nls(ddr2.gjm), new nmc(string), new nmc(this.vot));
        }
        gow gow2 = (gow)this.MessageDelegator.aap(34049, this.getGUID(), dfj2.eut());
        gow2.ResourceTypes = new int[ddrArray.length];
        gow2.ahtg = new int[ddrArray.length];
        for (int i = 0; i < ddrArray.length; ++i) {
            gow2.ResourceTypes[i] = ddrArray[i].ResourceType;
            gow2.ahtg[i] = ddrArray[i].gjm;
        }
        gow2.ajmy = this.vos.ordinal();
        gow2.ajmz = this.vot;
        this.MessageDelegator.abd(gow2);
        if (this.vos == SFRewardSourceType.Village) {
            this.aaa(dfj2, ddrArray);
        }
    }

    private void aaa(dfj dfj2, ddr[] ddrArray) {
        StringBuilder stringBuilder = new StringBuilder("[");
        for (int i = 0; i < this.vom.size(); ++i) {
            dfj dfj3 = (dfj)this.vom.get(i);
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("{characterName=").append(dfj3.getName()).append(", characterID=").append(dfj3.eut().getObjectSpaceGUID()).append("}");
        }
        stringBuilder.append("]");
        StringBuilder stringBuilder2 = new StringBuilder();
        for (int i = 0; i < ddrArray.length; ++i) {
            if (i > 0) {
                stringBuilder2.append(",");
            }
            stringBuilder2.append(ddrArray[i].ResourceType).append(":").append(ddrArray[i].gjm);
        }
        String string = "INSERT INTO village_capture_log (`GameID`,`WorldID`,`PartyMembers`,`Village`,`RewardsTo`,`Rewards`) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + ebq.aoj(stringBuilder.toString()) + "," + ebq.aoj(this.vot != null ? this.vot : "") + "," + dfj2.eut().getObjectSpaceGUID() + "," + ebq.aoj(stringBuilder2.toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private dfj iif() {
        if (this.vom.size() == 0) {
            nhv.acv(vol, "generateCommonLoot() No players in pool, no one to hand rewards to!");
            return null;
        }
        ++this.von;
        if (this.von == this.vom.size()) {
            this.von = 0;
        }
        return (dfj)this.vom.get(this.von);
    }

    public void iig() {
        this.vom.clear();
        this.von = -1;
    }

    public void aaa(dfj dfj2) {
        this.vom.add(dfj2);
        nhv.acv(vol, String.format("Added player %s with guid %s, total %d players", dfj2.getName(), dfj2.eut(), this.vom.size()));
    }

    private void aae(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    public List iih() {
        return this.vom;
    }
}

