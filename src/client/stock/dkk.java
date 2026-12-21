// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class dkk
extends SFDurationSkillServer {
    private static final float xja = 10.0f;
    private static final float xjb = 50.0f;
    private float wzs = 0.0f;
    private float wzt = 0.0f;
    private float wzu = 0.0f;
    private Map xjc;
    int xjd;
    int xje;
    private SFVector3 smo;

    public float irs() {
        return this.wzs;
    }

    public void alp(float f) {
        this.wzs = f;
    }

    public float irt() {
        return this.wzt;
    }

    public void alq(float f) {
        this.wzt = f;
    }

    public float iru() {
        return this.wzu;
    }

    public void alr(float f) {
        this.wzu = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 20: {
                return this.wzs;
            }
            case 19: {
                return this.wzt;
            }
            case 21: {
                return this.wzu;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dkk dkk2 = (dkk)dhf2;
        dkk2.alp(this.wzs);
        dkk2.alq(this.wzt);
        dkk2.alr(this.wzu);
    }

    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (this.ilv() == SFFunctionConstants.nin);
        if (!this.iwu()) {
            this.imi();
            return;
        }
        if (this.xjc != null) {
            this.xjc.clear();
        }
        cdp cdp2 = (cdp)this.rcs.isy().hag();
        cdx cdx2 = (cdx)cdp2.fgb();
        cej[] cejArray = cdx2.fmi().fqw();
        this.xjd = 0;
        this.xje = -1;
        for (int i = 0; i < cejArray.length; ++i) {
            if (!SFResourceConstants.bur(cejArray[i].ResourceType)) continue;
            eog eog2 = (eog)this.MessageDelegator.aap(10759, this.getGUID(), cejArray[i].GUID);
            eog2.AttributeType = 10976;
            this.MessageDelegator.abc(eog2);
            ++this.xjd;
        }
        if (this.xjd == 0) {
            this.iwv();
        }
        this.iwj();
    }

    private void iwv() {
        float f;
        boolean bl;
        Object object;
        Object object2;
        if (!this.iwu()) {
            this.imi();
            return;
        }
        SFVector3 sFVector3 = this.ioi().isy().gdz().gaw();
        cdp cdp2 = (cdp)this.rcs.isy().hag();
        cdx cdx2 = (cdx)cdp2.fgb();
        SFGUID sFGUID = null;
        float f2 = 0.0f;
        this.xje = -1;
        if (this.xjc != null) {
            for (SFGUID sFGUID2 : this.xjc.keySet()) {
                object2 = (SFVector3)this.xjc.get(sFGUID2);
                if (object2 == null) continue;
                float f3 = ((SFVector3)object2).distanceLength(sFVector3);
                if (((SFVector3)object2).equals(SFVector3.ZERO)) {
                    nhv.aav(5, "SFDiggingSkill", "mapPositionsCollected() Map Position is ZERO, adjusting for y coordinate so it can be dug up VAULT_ONE_TAKE NOTE OF BAD MAP!");
                    object = new SFVector2(sFVector3.x, sFVector3.z);
                    SFVector2 sFVector2 = new SFVector2(((SFVector3)object2).x, ((SFVector3)object2).z);
                    f3 = sFVector2.distanceLength((SFVector2)object);
                }
                if (f3 > 10.0f) continue;
                if (cdx2.ase(sFGUID2) == null) {
                    nhv.aav(5, "SFDiggingSkill", "mapPositionsCollected(): Could not find inventory item " + String.valueOf(sFGUID2) + " for " + String.valueOf(this));
                    continue;
                }
                if (sFGUID != null && !(f3 < f2)) continue;
                sFGUID = sFGUID2;
                f2 = f3;
                this.xje = cdx2.ase(sFGUID).getResourceType();
            }
            this.xjc.clear();
        }
        if (bl = this.akx(f = this.bwi(2067))) {
            if (sFGUID != null) {
                object2 = (fvu)this.MessageDelegator.aap(7949, this.getGUID(), cdx2.getGUID());
                ((fvu)object2).aihv = new SFGUID[]{sFGUID};
                this.MessageDelegator.abc((SFMessageBase)object2);
            } else {
                boolean bl2 = false;
                if (this.smo == null) {
                    bl2 = true;
                } else if (this.smo.distanceLength(sFVector3) > 50.0f) {
                    bl2 = true;
                }
                ddr[] ddrArray = null;
                if (bl2 && (object = (dev)SFGamelogicInfo.sdm().get(SFResourceConstants.ulz)) != null) {
                    ddrArray = dds.aaa((dev)object);
                }
                if (ddrArray != null && ddrArray.length > 0) {
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_RANDOM_ITEMS);
                    this.iui();
                } else {
                    this.alz(0.1f);
                    boolean bl3 = nhd.aay(sFVector3.y, 214.0f, 3.0f);
                    int n = (int)((float)niu.six().ajx(2, 7) * f);
                    if (n == 0) {
                        n = niu.six().ajx(1, 3);
                    }
                    ddrArray = this.arf("CAIRN") ? dds.bqc(n) : (bl3 || this.arf("RUBY") ? dds.bqe(n) : dds.bqd(n));
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_NOTHING_HERE);
                }
                if (ddrArray != null && ddrArray.length > 0) {
                    fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
                    fnr2.ahvp = 0;
                    fnr2.hig = this.ilv();
                    fnr2.TargetObjectGUID = fnr2.SourceObjectGUID = this.rcs.isy().getGUID();
                    fnr2.nra = ddrArray;
                    fnr2.agxe = false;
                    fnr2.ahuw = true;
                    this.MessageDelegator.abd(fnr2);
                    hao hao2 = (hao)this.MessageDelegator.aap(28167, this.getGUID(), this.rcs.isy().bes().getGUID());
                    hao2.nra = ddrArray;
                    this.MessageDelegator.abd(hao2);
                    this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
                }
            }
        } else if (sFGUID != null) {
            this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_SOMETHING_HERE);
        } else {
            this.imi();
        }
        this.smo = sFVector3;
    }

    public boolean aaj(float f, float f2, float f3) {
        return f2 > f ? f3 > f && f3 < f2 : f3 > f2 && f3 < f;
    }

    private boolean arf(String string) {
        dfd dfd2 = dff.aqn(string);
        if (dfd2 == null) {
            nhv.aav(5, "SFDiggingSkill", "Invalid constraint area name.");
            return false;
        }
        SFVector3 sFVector3 = this.ioi().isy().gdz().gaw();
        nhv.aav(5, "SFDiggingSkill", "getX1: " + dfd2.ihl() + " getX2: " + dfd2.ihm() + " getZ1: " + dfd2.ihn() + " getZ2: " + dfd2.iho() + " position.x: " + sFVector3.x + " position.z: " + sFVector3.z);
        return this.aaj(dfd2.ihl(), dfd2.ihm(), sFVector3.x) && this.aaj(dfd2.ihn(), dfd2.iho(), sFVector3.z);
    }

    private void aaa(fvv fvv2) {
        if (fvv2.osj == null || fvv2.osj.length == 0) {
            nhv.aav(5, "SFDiggingSkill", "handleInventoryItemLockResponseMessage(): Couldn't lock treasure map for " + String.valueOf(this));
            return;
        }
        if (!this.iwu()) {
            fvt fvt2 = (fvt)this.MessageDelegator.aap(7952, this.getGUID(), fvv2.aej());
            fvt2.aihv = fvv2.aihv;
            fvt2.osj = fvv2.osj;
            this.MessageDelegator.abc(fvt2);
            this.imi();
            return;
        }
        fws fws2 = (fws)this.MessageDelegator.aap(7940, this.getGUID(), fvv2.aej());
        fws2.ili = fvv2.aihv[0];
        fws2.ord = fvv2.osj[0];
        fws2.aikh = true;
        fws2.aikj = true;
        this.MessageDelegator.abc(fws2);
    }

    private void aaa(fwt fwt2) {
        if (fwt2.aikk == null) {
            nhv.aav(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): Couldn't remove treasure map for " + String.valueOf(this));
            this.imi();
            return;
        }
        if (!this.iwu()) {
            nhv.aav(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): Removed item but can't create loot for " + String.valueOf(this));
            this.imi();
            return;
        }
        dev dev2 = (dev)SFGamelogicInfo.sdm().get(this.xje);
        if (dev2 == null) {
            nhv.aav(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): No InventoryInfo for " + this.xje);
            this.imi();
            return;
        }
        ddr[] ddrArray = dds.aaa(dev2);
        if (ddrArray == null) {
            nhv.aav(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): No items created for " + this.xje);
            this.imi();
            return;
        }
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.ahvp = 0;
        fnr2.hig = this.ilv();
        fnr2.TargetObjectGUID = fnr2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_SUCCESS);
        this.iui();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < ddrArray.length; ++i) {
            int n = ddrArray[i].ResourceType;
            int n2 = ddrArray[i].gjm;
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n).append(":").append(n2);
                continue;
            }
            stringBuilder.append(",").append(n).append(":").append(n2);
        }
        String string = dev2.getResourceName();
        SFVector3 sFVector3 = this.rcs.isy().gdz().gaw();
        nkl nkl2 = SFGamelogicInfo.ajt(sFVector3);
        String string2 = "INSERT INTO treasure_map_log (`GameID`,`WorldID`,`CharacterID`,`Position`,`TileID`,`MapName`,`Items`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.rcs.isy().getGUID().getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(sFVector3.toString()) + "," + SFStatsDatabaseObject.aoj(nkl2.skg()) + "," + SFStatsDatabaseObject.aoj(string) + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(eoh eoh2) {
        if (eoh2.gqd == null) {
            nhv.aav(5, "SFDiggingSkill", "handleAttributeValueResponseMessage(): Couldn't get map position for " + String.valueOf(eoh2.aej()));
        } else if (!(eoh2.gqd instanceof agj)) {
            nhv.aav(5, "SFDiggingSkill", "handleAttributeValueResponseMessage(): Map position for " + String.valueOf(eoh2.aej()) + " isn't a vector3");
        } else {
            if (this.xjc == null) {
                this.xjc = ner.rzk();
            }
            this.xjc.put(eoh2.aej(), ((agj)eoh2.gqd).aqe());
        }
        --this.xjd;
        if (this.xjd == 0) {
            this.iwv();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 10760: {
                this.aaa((eoh)sFMessageBase);
                break;
            }
            case 7951: {
                this.aaa((fvv)sFMessageBase);
                break;
            }
            case 7941: {
                this.aaa((fwt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean iwu() {
        cux cux2;
        if (this.ioi() == null) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): SkillManager is null for " + String.valueOf(this));
            return false;
        }
        if (this.ioi().isy() == null) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): SkillOwner is null for " + String.valueOf(this));
            return false;
        }
        if (!(this.ioi().isy() instanceof cux)) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): SkillOwner isn't a SFPlayerObjectServer for " + String.valueOf(this));
        }
        if ((cux2 = (cux)this.ioi().isy()).gdz() == null) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): MeshObject is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.gdz().gaw() == null) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): MeshObject position is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.hag() == null) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): InventoryManager is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.hag().fgb() == null) {
            nhv.aav(5, "SFDiggingSkill", "checkPlayerState(): Inventory is null for " + String.valueOf(cux2));
            return false;
        }
        return true;
    }

    private void iwj() {
        grf grf2 = (grf)this.MessageDelegator.aap(4629, this.GUID, this.imh().ity());
        grf2.SkillType = this.SkillType;
        this.MessageDelegator.abd(grf2);
    }
}

