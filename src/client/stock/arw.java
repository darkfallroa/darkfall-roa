// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.rewardgenerator.SFRewardSourceType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class arw
extends aqs
implements cgj {
    public static final String ghb = "SFPersonalRewardManager";
    private final List ghc = ner.rzj();
    private boolean ghd = false;
    private final Map cmcv = ner.rzk();
    private int cmcw = 1;

    public arw(aiq aiq2) {
        super(aiq2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 34049: {
                this.aaa((gow)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                nhv.acz(ghb, "receiveMessage() Unhandled message type received: " + sFMessageBase.kor());
            }
        }
    }

    private void aaa(fnl fnl2) {
        String string = (String)this.cmcv.remove(fnl2.nhn);
        if (!fnl2.ahuc) {
            nhv.acz(ghb, "handleFunctionCompletionResultMessage() Function failed! Character " + this.bte().awb() + " (" + this.bte().getGUID().getObjectSpaceGUID() + ") did not receive " + (String)(string != null ? string : "unknown rewards (tag " + fnl2.nhn + ")"));
        }
    }

    private void aaa(gow gow2) {
        if (gow2.bye() == SFRewardSourceType.Village) {
            this.aab(gow2);
        } else {
            nhv.acz(ghb, "handleRewardsCreatedMessage() Unhandled source type ordinal received: " + gow2.ajmy);
        }
    }

    private void aab(gow gow2) {
        if (!gow2.llr()) {
            nhv.acv(ghb, "handleVillageRewardsCreatedMessage() Message had no item rewards");
            return;
        }
        for (int i = 0; i < gow2.ResourceTypes.length; ++i) {
            this.aaa(gow2.bye(), gow2.ajmz, gow2.ResourceTypes[i], gow2.ahtg[i]);
        }
    }

    public List bbi() {
        return this.ghc;
    }

    public void aaa(mbj[] mbjArray) {
        nhv.acv(ghb, "restoreFromPersistence() Loading " + mbjArray.length + " items.");
        if (this.ghd) {
            nhv.acz(ghb, "restoreFromPersistence() Already restored.");
            return;
        }
        for (mbj mbj2 : mbjArray) {
            this.aaa(SFRewardSourceType.getValueByOrdinal(mbj2.ajmy), mbj2.ajmz, mbj2.ResourceType, mbj2.gjm);
        }
        this.ghd = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.ghc.isEmpty()) {
            SFGUID sFGUID = this.byg();
            if (sFGUID == null) {
                return;
            }
            this.aia(sFGUID);
        }
    }

    private SFGUID byg() {
        if (!this.bte().awu()) {
            return null;
        }
        cux cux2 = this.bte().axi();
        if (cux2 == null) {
            return null;
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = cux2.hgs();
        if (sFSessionObjectPlayer == null) {
            return null;
        }
        cxj cxj2 = sFSessionObjectPlayer.bet();
        if (cxj2 == null) {
            return null;
        }
        return cxj2.getGUID();
    }

    private void aia(SFGUID sFGUID) {
        Object object;
        Object object2;
        Object object3;
        String string;
        nhv.acv(ghb, this.bte().awb() + " about to receive unclaimed items");
        Map map2 = ner.rzk();
        Map map3 = ner.rzk();
        Iterator<Object> iterator = this.ghc.iterator();
        while (iterator.hasNext()) {
            arv object4 = (arv)iterator.next();
            if (object4.bye() != SFRewardSourceType.Village) continue;
            string = object4.byf();
            object3 = SFGamelogicInfo.sby().dxj(object4.getResourceType());
            if (!(object3 instanceof njb)) continue;
            boolean bl = ((njb)object3).fnz();
            if (!map2.containsKey(string)) {
                map2.put(string, ner.rzj());
            }
            if (bl) {
                if (!map3.containsKey(string)) {
                    map3.put(string, ner.rzk());
                }
                if (!(object2 = (Map)map3.get(string)).containsKey(object4.getResourceType())) {
                    object = new ddr();
                    ((ddr)object).ResourceType = object4.getResourceType();
                    ((ddr)object).gjm = object4.byd();
                    object2.put(((ddr)object).ResourceType, object);
                    ((List)map2.get(object4.byf())).add(object);
                } else {
                    object = (ddr)object2.get(object4.getResourceType());
                    ((ddr)object).gjm += object4.byd();
                }
            } else {
                for (int i = 0; i < object4.byd(); ++i) {
                    object = new ddr();
                    ((ddr)object).ResourceType = object4.getResourceType();
                    ((ddr)object).gjm = 1;
                    ((List)map2.get(object4.byf())).add(object);
                }
            }
            iterator.remove();
        }
        for (Map.Entry entry : map2.entrySet()) {
            int n;
            string = (String)entry.getKey();
            object3 = (List)entry.getValue();
            ddr[] ddrArray = object3.toArray(new ddr[0]);
            object2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
            ((fnr)object2).ahvp = 8;
            ((fnr)object2).hig = SFFunctionConstants.nin;
            ((fnr)object2).SourceObjectGUID = this.GUID;
            ((fnr)object2).TargetObjectGUID = sFGUID;
            ((fnr)object2).nra = ddrArray;
            ((fnr)object2).ahuw = true;
            object = arw.aii((List)object3);
            String string2 = arw.abz((Map)object);
            ++this.cmcw;
            ((fnr)object2).nhn = n;
            this.cmcv.put(n, "village " + string + " rewards " + string2);
            this.MessageDelegator.abd((SFMessageBase)object2);
            this.aah(string, (Map)object);
            this.aey(string, string2);
        }
    }

    private static String abz(Map map2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : map2.entrySet()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(entry.getKey()).append(":").append(entry.getValue());
        }
        return stringBuilder.toString();
    }

    private static Map aii(List list) {
        Map map2 = ner.rzk();
        for (ddr ddr2 : list) {
            if (!map2.containsKey(ddr2.ResourceType)) {
                map2.put(ddr2.ResourceType, ddr2.gjm);
                continue;
            }
            map2.put(ddr2.ResourceType, (Integer)map2.get(ddr2.ResourceType) + ddr2.gjm);
        }
        return map2;
    }

    private void aey(String string, String string2) {
        String string3 = this.bte().awb();
        String string4 = "INSERT INTO village_reward_claim_log (`GameID`,`WorldID`,`CharacterID`,`CharacterName`,`Village`,`Rewards`) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.bte().getGUID().getObjectSpaceGUID() + "," + ebq.aoj(string3 != null ? string3 : "") + "," + ebq.aoj(string != null ? string : "") + "," + ebq.aoj(string2) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string4);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private void aah(String string, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            int n = (Integer)entry.getKey();
            int n2 = (Integer)entry.getValue();
            this.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_REWARDS_CREATED, new nls(n2), new nmc(SFGamelogicInfo.dxd(n)), new nmc(string));
        }
    }

    private void aaa(SFRewardSourceType sFRewardSourceType, String string, int n, int n2) {
        arv arv2 = this.aaa(sFRewardSourceType, string, n);
        if (arv2 != null) {
            arv2.akr(n2);
            return;
        }
        this.ghc.add(new arv(n, n2, sFRewardSourceType, string));
    }

    private arv aaa(SFRewardSourceType sFRewardSourceType, String string, int n) {
        for (arv arv2 : this.ghc) {
            if (arv2.bye() != sFRewardSourceType || arv2.getResourceType() != n || !arv2.byf().equalsIgnoreCase(string)) continue;
            return arv2;
        }
        return null;
    }
}

