// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bsk
extends bsi {
    public static final Set mtg = Collections.unmodifiableSet(new HashSet<Integer>(Arrays.asList(352, 400, 384)));
    private final cux mth;
    private final Map mti = ner.rzk();
    private int dah = 1;
    private final Map mtj = ner.rzk();
    private final Set mtk = ner.rzl();
    private final Map mtl = ner.rzk();
    private final List mtm = ner.dwb((int)5);
    private SFGUID mtn = null;
    private final Map mto = ner.rzk();
    private static DecimalFormat mtp;
    private static DecimalFormat mtq;
    private static SFListItemTree ResourceTree;
    private Map iwd;
    private int dap = 0;
    private SFGUID mtr = null;
    private double mts = 0.0;

    public bsk(cux cux2, String string) {
        super((css)cux2);
        assert (string != null);
        this.mth = cux2;
        this.iwd = this.mth.hgw();
        this.mtj.put(this.mth.getGUID(), string);
        mtp = new DecimalFormat();
        mtp.setMaximumFractionDigits(1);
        mtq = new DecimalFormat();
        mtq.setMaximumFractionDigits(3);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 12548: {
                this.aaa((fme)sFMessageBase);
                break;
            }
            case 13887: {
                this.aab((fcm)sFMessageBase);
                break;
            }
            case 10760: {
                this.aaa((eoh)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(eoh eoh2) {
        if (eoh2.gqd == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)"handleAttributeValueResponseMessage() Attribute is null.");
            assert (false);
            return;
        }
        if (eoh2.gqd.anl() == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)"handleAttributeValueResponseMessage() Value is null.");
            assert (false);
            return;
        }
        SFGUID sFGUID = (SFGUID)this.mtl.remove(eoh2.nhn);
        if (sFGUID == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleAttributeValueResponseMessage() No GUID mapped to " + eoh2.nhn));
            assert (false);
            return;
        }
        if (!this.mtk.remove(sFGUID)) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleAttributeValueResponseMessage() ObjectGUID " + String.valueOf(sFGUID) + " was not found in AwaitingResponseFromPlayerSet."));
            assert (false);
            return;
        }
        String string = (String)eoh2.gqd.anl();
        double d = this.MessageDelegator.fcs().TotalTime + 5.0;
        this.mto.put(sFGUID, new bsl(this, string, d));
        this.eya();
    }

    protected final void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 13886: {
                fme fme2 = (fme)this.mti.remove(gxy2.akcj);
                if (fme2 == null) {
                    nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage() No message mapped to messagetag " + gxy2.akcj));
                    return;
                }
                this.aaa(fme2, null);
                this.aab(fme2);
                break;
            }
            case 5639: {
                boolean bl = this.mtk.remove(gxy2.akcl);
                if (!bl) break;
                nhv.aav((int)4, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage: Removed " + String.valueOf(gxy2.akcl) + " from AwaitingResponseFromPlayerSet"));
                break;
            }
            case 10759: {
                SFGUID sFGUID = (SFGUID)this.mtl.remove(gxy2.lpc());
                if (sFGUID != null) {
                    this.mtk.remove(sFGUID);
                }
                bse bse2 = null;
                for (bse bse3 : this.mtm) {
                    if (!bse3.hjk.equals((Object)sFGUID) && !bse3.TargetObjectGUID.equals((Object)sFGUID)) continue;
                    bse2 = bse3;
                    break;
                }
                if (bse2 != null) {
                    this.mtm.remove(bse2);
                }
                nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage() : Attribute Value Request Message Sending Failed! ToGUID: " + String.valueOf(sFGUID)));
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage() Unhandled failed message provided: " + String.valueOf(gxy2)));
                return;
            }
        }
    }

    private void aab(fcm fcm2) {
        fme fme2 = (fme)this.mti.remove(fcm2.nhn);
        if (fme2 == null) {
            nhv.acz((String)"SFEventManagerPlayer", (String)("handleClanRelationToClanResponse() No message mapped to messagetag " + fcm2.nhn));
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal((int)fcm2.agrp);
        if (sFClanPoliticsTypes == null) {
            nhv.acz((String)"SFEventManagerPlayer", (String)("handleClanRelationToClanResponse() Invalid ClanPoliticsTypeOrdinal provided: " + fcm2.agrp));
            return;
        }
        switch (fme2.ahsd.Type) {
            case 2: 
            case 3: {
                this.aaa(fme2, sFClanPoliticsTypes);
                break;
            }
            case 1: 
            case 4: {
                this.aab(fme2);
                break;
            }
            default: {
                nhv.acz((String)"SFEventManagerPlayer", (String)("handleClanRelationToClanResponse() Invalid eventtype provided: " + String.valueOf(fme2.ahsd)));
            }
        }
    }

    protected void aad(bse bse2) {
        assert (bse2 != null);
        super.aad(bse2);
        if (bse2.hjk.equals((Object)net.boys) || bse2.hjk.equals((Object)this.mth.getGUID())) {
            // empty if block
        }
        if (ResourceTree.adz(bse2.hjl, SFResourceConstants.ucs)) {
            this.aaa(bse2, bse2.hjk);
        } else {
            this.aag(bse2);
            this.aaa(bse2.hjk, bse2);
        }
        this.aaf(bse2);
    }

    protected void aaa(SFGUID sFGUID, bse bse2) {
        assert (sFGUID != null);
        assert (bse2 != null);
        aiq aiq2 = this.mth.bes();
        fme fme2 = (fme)this.MessageDelegator.aap(12548, this.mth.getGUID(), sFGUID);
        fme2.ahsd = bse2;
        if (aiq2 == null) {
            nhv.acz((String)"SFEventManagerPlayer", (String)"sendEventOccuredMessage() PSO was null. This is likely a source of bugs.");
            fme2.izm = false;
            fme2.fxx = false;
            fme2.dak = 0;
            fme2.esz = null;
            fme2.jik = null;
            fme2.dgh = null;
        } else {
            agl agl2 = aiq2.ayw().aqm();
            fme2.dak = aiq2.aqf();
            fme2.afsj = aiq2.axi().gvx().adj(11104);
            fme2.izm = aiq2.ayv();
            fme2.fxx = aiq2.isLawful();
            fme2.esz = aiq2.auz();
            fme2.ahse = agl2.dbi == SFAlignmentHandler.Area.LawfulPlayerCity || agl2.dbi == SFAlignmentHandler.Area.LawlessPlayerCity;
            fme2.ahsf = agl2.dbi == SFAlignmentHandler.Area.LawfulPlayerCity;
            fme2.evx = agl2.dbi == SFAlignmentHandler.Area.LawlessVillage || agl2.dbi == SFAlignmentHandler.Area.LawfulVillage;
            boolean bl = fme2.evy = agl2.dbi == SFAlignmentHandler.Area.LawlessVillage;
            if (aiq2.azz().bdd()) {
                fme2.jik = aiq2.azz().bdc().GUID;
            }
            fme2.dgh = aiq2.getGUID();
        }
        fme2.Position = this.mth.gdz() != null ? this.mth.gdz().gav() : new SFVector3(SFDarkfallConstants.alk);
        this.MessageDelegator.abd((SFMessageBase)fme2);
    }

    private void aaa(fme fme2, SFClanPoliticsTypes sFClanPoliticsTypes) {
        bsc bsc2 = (bsc)fme2.ahsd;
        float f = bsc2.Magnitude;
        if (bsc2.hjm == SFSkillConstants.whe) {
            f = -f;
        }
        if (f >= 0.0f) {
            return;
        }
        aiq aiq2 = this.mth.bes();
        if (aiq2 == null) {
            return;
        }
        boolean bl = fme2.dgh.equals((Object)aiq2.getGUID());
        if (bl) {
            return;
        }
        aiq2.aaa(f, bsc2.hjo, bsc2.TargetObjectGUID);
    }

    private void aau(SFVector3 sFVector3, float f) {
        if (sFVector3 == null || f == 0.0f) {
            return;
        }
        aiq aiq2 = this.mth.bes();
        if (aiq2 == null) {
            return;
        }
        int n = SFSpecialEffectConstants.ago((String)"se_damage_number");
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)"sendDamageNumberToClient() Special effect 'se_damage_number' was not found.");
            return;
        }
        SFGUID sFGUID = net.aal((SFGUID)net.bpfw, (int)aiq2.axt(), (int)aiq2.getGUID().getObjectSpaceGUID());
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.setSpecialEffectType(n);
        gsk2.adm(new SFVector3(sFVector3));
        gsk2.adl(new SFVector3(f, 0.0f, 0.0f));
        gsk2.setDuration(1.0);
        gsk2.ctm(10);
        this.MessageDelegator.abd((SFMessageBase)gsk2);
    }

    private void aab(fme fme2) {
        bsc bsc2 = (bsc)fme2.ahsd;
        float f = bsc2.Magnitude;
        if (f <= 0.0f) {
            return;
        }
        aiq aiq2 = this.mth.bes();
        if (aiq2 == null) {
            return;
        }
        if (fme2.dgh.equals((Object)aiq2.getGUID())) {
            return;
        }
        aiq2.aab(f, bsc2.hjo, bsc2.TargetObjectGUID);
    }

    private void aaf(bse bse2) {
        if (bse2 == null) {
            return;
        }
        aiq aiq2 = this.mth.bes();
        boolean bl = bse2.hjk.equals((Object)this.mth.getGUID());
        if (aiq2 == null || aiq2.aww()) {
            return;
        }
        if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            nhv.acv((String)"SFEventManagerPlayer", (String)("handleEventOccurredToMe: " + bsc2.Type));
            switch (bsc2.Type) {
                case 1: 
                case 2: 
                case 3: 
                case 4: {
                    if (bl) break;
                    if (bse2.hjo != this.dap) {
                        aiq2.acy(false);
                    }
                    if ((bsc2.Type == 2 || bsc2.Type == 3) && mtg.contains(bsc2.AttributeType)) {
                        this.mth.adt(bse2.hjk, bse2.hjl);
                    }
                    if (this.mth.hgt() || !ResourceTree.adz(bse2.hjl, SFResourceConstants.ucs)) break;
                    if (!(bsc2.Type != 2 && bsc2.Type != 3 || aiq2.azz().bdd() || qsz.aaa((boolean)false, (boolean)true, (boolean)false, (boolean)aiq2.isLawful(), (boolean)aiq2.ayv(), (int)bse2.hjl, (int)this.mth.getResourceType()))) {
                        aiq2.vin().vkf();
                    } else if ((bsc2.Type == 2 || bsc2.Type == 3) && aiq2.aaa(bse2)) {
                        aiq2.vin().vkf();
                    }
                    if (!aiq2.aaa(bse2)) {
                        this.aaa(bsc2, aiq2);
                    }
                    this.aaa(bse2.hjk, bse2);
                    break;
                }
                case 6: {
                    this.mts = this.MessageDelegator.fcs().TotalTime;
                }
                case 5: 
                case 17: {
                    if (!bl && bse2.hjo != this.dap) {
                        aiq2.acy(false);
                    }
                    this.aaa(bse2, bl, this.MessageDelegator.fcs().TotalTime);
                }
            }
        } else if (bse2.Type == 7) {
            nhv.acv((String)"SFEventManagerPlayer", (String)"handleEventOccurredToMe: EVENT_CREATURE_GANKED");
            if (!bl && bse2.hjo != this.dap) {
                aiq2.acy(false);
            }
            this.aaa(bse2, bl, this.mts);
        }
        this.dap = bse2.hjo;
        this.mtr = bse2.hjk;
    }

    private void aaa(bsc bsc2, aiq aiq2) {
        bsa bsa2 = this.abe(bsc2.hjk, bsc2.hjl);
        float f = bsc2.Magnitude;
        if (bsc2.hjm == SFSkillConstants.whe) {
            f = -f;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        switch (bsc2.Type) {
            case 1: 
            case 4: {
                float f2;
                float f3;
                if (!mtg.contains(bsc2.AttributeType) || !((f3 = aiq2.axp().adf(352)) < (f2 = aiq2.axp().adc(352)))) break;
                bsa2.aab(f, d);
                break;
            }
            case 2: 
            case 3: {
                if (!mtg.contains(bsc2.AttributeType)) break;
                bsa2.aab(f, d);
                break;
            }
            default: {
                return;
            }
        }
        this.iwd.put(bsc2.hjk, bsa2);
    }

    private bsa abe(SFGUID sFGUID, int n) {
        bsa bsa2 = (bsa)this.iwd.get(sFGUID);
        if (bsa2 == null) {
            bsa2 = new bsa(sFGUID, n);
            this.iwd.put(sFGUID, bsa2);
        }
        return bsa2;
    }

    private void aaa(bse bse2, boolean bl, double d) {
        Iterator iterator = this.iwd.entrySet().iterator();
        while (iterator.hasNext()) {
            bsa bsa2 = (bsa)iterator.next().getValue();
            if (bsa2.ado(d)) {
                iterator.remove();
                continue;
            }
            if (!(bsa2.exn() < 0.0f)) continue;
            bsc bsc2 = bse2 instanceof bsc ? new bsc() : new bse();
            bse2.aac((bse)bsc2);
            SFGUID sFGUID = bsa2.exo();
            if (!bse2.hjk.equals((Object)sFGUID)) {
                bsc2.msa = true;
                bsc2.hjk = sFGUID;
            }
            if (bl) continue;
            this.aaa(sFGUID, (bse)bsc2);
        }
    }

    public void aao(SFGUID sFGUID, int n, int n2) {
        if (sFGUID == null) {
            return;
        }
        bsc bsc2 = new bsc();
        bsc2.Type = 18;
        bsc2.mrz = this.MessageDelegator.fcs().TotalTime;
        bsc2.hjk = sFGUID;
        bsc2.TargetObjectGUID = this.mth.getGUID();
        bsc2.TargetResourceType = this.mth.getResourceType();
        bsc2.hjm = n;
        bsc2.hjo = n2;
        this.aaa(sFGUID, (bse)bsc2);
    }

    private void aaa(fme fme2) {
        if (fme2.ahsd == null) {
            nhv.acz((String)"SFEventManagerPlayer", (String)"handleEventOccuredMessage() Event is null.");
            return;
        }
        if (fme2.Position == null) {
            nhv.acz((String)"SFEventManagerPlayer", (String)"handleEventOccuredMessage() Position is null.");
            return;
        }
        if (fme2.ahsd.Type == 18) {
            aiq aiq2 = this.mth.bes();
            if (aiq2 != null && aiq2.vin() != null) {
                aiq2.vin().wjk();
            }
            return;
        }
        if (fme2.ahsd.Type == 19) {
            aiq aiq3 = this.mth.bes();
            if (aiq3 != null && aiq3.vin() != null) {
                aiq3.vin().aao(fme2.ahsd.TargetObjectGUID, fme2.Position);
            }
            return;
        }
        if (ResourceTree.adz(fme2.ahsd.TargetResourceType, SFResourceConstants.ucs)) {
            this.aaa(fme2.ahsd, fme2.ahsd.TargetObjectGUID);
        } else {
            this.aag(fme2.ahsd);
        }
        aiq aiq4 = this.mth.bes();
        if (fme2.ahsd instanceof bsc) {
            bsc bsc2 = (bsc)fme2.ahsd;
            switch (bsc2.Type) {
                case 2: 
                case 3: {
                    if (bsc2.Type == 2) {
                        this.aau(fme2.Position, Math.abs(bsc2.Magnitude));
                    }
                    boolean bl = this.mth.hgt();
                    if (bsc2.hjo != this.dap && !bl) {
                        aiq4.acy(true);
                    }
                    boolean bl2 = this.mth.getGUID().equals((Object)bsc2.TargetObjectGUID);
                    if (!bl && !bl2 && aiq4.vin() != null && ResourceTree.adz(bsc2.TargetResourceType, SFResourceConstants.ucs)) {
                        boolean bl3;
                        SFGUID sFGUID = aiq4.azj();
                        boolean bl4 = sFGUID != null && sFGUID.equals((Object)fme2.jik);
                        boolean bl5 = bl3 = !aiq4.wac() && qsz.aaa((boolean)bl4, (boolean)aiq4.isLawful(), (boolean)aiq4.ayv(), (boolean)fme2.fxx, (boolean)fme2.izm, (int)this.mth.getResourceType(), (int)bsc2.TargetResourceType);
                        if (!bl3) {
                            aiq4.vin().vkf();
                            if (fme2.dgh != null) {
                                feg feg2 = (feg)this.MessageDelegator.aap(16645, this.mth.getGUID(), fme2.dgh);
                                feg2.rjq = 102;
                                this.MessageDelegator.abd((SFMessageBase)feg2);
                            }
                        }
                    }
                    if (!bl && !bl2 && aiq4 != null) {
                        try {
                            aiq4.vyj().aaa(bsc2.TargetResourceType, bsc2.TargetObjectGUID, bsc2.EffectType, bsc2.AttributeType, bsc2.Magnitude);
                        }
                        catch (Throwable throwable) {
                            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("Bestiary notifyHit failed: " + String.valueOf(throwable)));
                        }
                    }
                    if (fme2.dgh == null) break;
                    if (!bl && fme2.esz != null && aiq4.auz() != null) {
                        int n = this.dah++;
                        this.mti.put(n, fme2);
                        this.aaj(n, fme2.esz, aiq4.auz());
                        break;
                    }
                    this.aaa(fme2, null);
                    break;
                }
                case 1: 
                case 4: {
                    this.aau(fme2.Position, -Math.abs(bsc2.Magnitude));
                    if (bsc2.hjo != this.dap && !this.mth.hgt()) {
                        aiq4.acy(true);
                    }
                    if (fme2.dgh == null) break;
                    this.aab(fme2);
                    break;
                }
                case 17: {
                    if (aiq4 != null) {
                        if (bsc2.hjo != this.dap) {
                            aiq4.acy(true);
                        }
                        if (fme2.dgh != null) {
                            aiq4.uvy().aaa(fme2.dgh, bsc2.msa, fme2.Position);
                            if (bsc2.msa) {
                                aiq4.aaa(bsc2.hjm, fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bsc2.TargetResourceType, fme2.afsj);
                            } else {
                                aiq4.aab(bsc2.hjm, fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bsc2.TargetResourceType, fme2.afsj);
                            }
                            String string = SFDarkfallConfig.ajj((SFVector3)fme2.Position);
                            String string2 = "INSERT INTO player_water_pvp_history (`CharacterID`,`TargetCharacterID`, `Position`, `TileID`) Values(" + aiq4.axi().getGUID().getObjectSpaceGUID() + "," + fme2.dgh.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj((String)fme2.Position.toString()) + "," + SFStatsDatabaseObject.aoj((String)string) + ")";
                            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                            mam2.blg("Darkfall");
                            mam2.blh(string2);
                            this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
                        }
                    }
                }
                case 5: {
                    if (aiq4 != null) {
                        if (bsc2.hjo != this.dap) {
                            aiq4.acy(true);
                        }
                        if (fme2.dgh != null) {
                            aiq4.aaa(fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bsc2.TargetResourceType, fme2.afsj);
                            break;
                        }
                    }
                }
                case 6: {
                    if (aiq4 == null) break;
                    if (bsc2.hjo != this.dap) {
                        aiq4.acy(true);
                    }
                    if (fme2.dgh != null) {
                        if (bsc2.msa) {
                            aiq4.aaa(bsc2.hjm, fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bsc2.TargetResourceType, fme2.afsj);
                            break;
                        }
                        aiq4.aab(bsc2.hjm, fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bsc2.TargetResourceType, fme2.afsj);
                        break;
                    }
                    if (SFResourceConstants.emt((int)bsc2.TargetResourceType)) {
                        aiq4.aaa(bsc2.hjm, bsc2.TargetObjectGUID, fme2.Position, bsc2.TargetResourceType, bsc2.msa);
                        break;
                    }
                    aiq4.aaa(bsc2.hjm, bsc2.TargetObjectGUID, fme2.Position, bsc2.TargetResourceType);
                    break;
                }
            }
            this.dap = bsc2.hjo;
        } else {
            bse bse2 = fme2.ahsd;
            switch (bse2.Type) {
                case 7: {
                    if (this.mth.hgt()) break;
                    if (bse2.hjo != this.dap) {
                        aiq4.acy(true);
                    }
                    aiq4.aaa(fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bse2.TargetResourceType, bse2.msa, fme2.afsj);
                    break;
                }
                case 9: {
                    if (this.mth.hgt()) break;
                    aiq4.aaa(fme2.dgh, fme2.esz, fme2.jik, fme2.Position, fme2.dak, bse2.TargetResourceType);
                    break;
                }
                default: {
                    nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleEventOccuredMessage() Unhandled event has occured: " + String.valueOf(bse2)));
                }
            }
            this.dap = bse2.hjo;
        }
    }

    private void aaj(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        fcl fcl2 = (fcl)this.MessageDelegator.aap(13886, this.GUID, sFGUID);
        fcl2.acom = true;
        fcl2.nhn = n;
        fcl2.esz = sFGUID2;
        this.MessageDelegator.abd((SFMessageBase)fcl2);
    }

    public void ayd(int n) {
        switch (n) {
            case 5: {
                nhv.acv((String)"SFEventManagerPlayer", (String)"notifyEventOccurred: EVENT_OBJECT_DIED");
                for (bsa bsa2 : this.iwd.values()) {
                    SFGUID sFGUID = bsa2.exo();
                    if (!(bsa2.exn() < 0.0f)) continue;
                    bsc bsc2 = new bsc();
                    bsc2.Type = 5;
                    bsc2.mrz = this.MessageDelegator.fcs().TotalTime;
                    bsc2.hjk = sFGUID;
                    bsc2.hjl = bsa2.exp();
                    bsc2.TargetObjectGUID = this.msw.getGUID();
                    bsc2.TargetResourceType = this.msw.getResourceType();
                    bsc2.Magnitude = 0.0f;
                    bsc2.hjo = -1;
                    bsc2.msa = true;
                    this.aaa(sFGUID, (bse)bsc2);
                }
                break;
            }
        }
    }

    protected void aaa(bse bse2, boolean bl) {
        assert (bse2 != null);
        super.aaa(bse2, bl);
        this.aae(bse2);
        if (bse2 instanceof bsc) {
            this.mth.hgq().aac((bsc)bse2);
        } else {
            this.mth.hgq().aah(bse2);
        }
        nji[] njiArray = (nji[])SFGamelogicInfo.scp().get(bse2.Type);
        if (njiArray != null) {
            this.aaa(njiArray);
        }
    }

    private void aaa(nji[] njiArray) {
        assert (njiArray != null);
        int n = njiArray.length;
        for (int i = 0; i < n; ++i) {
            if (!SFGamelogicInfo.sby().adz(this.mth.getResourceType(), njiArray[i].ResourceType)) continue;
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
        if (this.mth.gdz() == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)"sendSpecialEffectStartMessage() MeshObject is null.");
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("sendSpecialEffectStartMessage() Unable to start specialeffect '" + SFSpecialEffectConstants.cch((int)n) + "'"));
            return;
        }
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.mth.gdz().getGUID();
        gsk2.TargetPosition = this.mth.gdz().gav();
        this.MessageDelegator.abd((SFMessageBase)gsk2);
    }

    private static boolean aak(bse bse2) {
        switch (bse2.Type) {
            case 5: 
            case 6: 
            case 7: 
            case 9: 
            case 16: 
            case 17: {
                return true;
            }
        }
        return false;
    }

    private void aaa(bse bse2, String string) {
        if (bse2.hjk == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForEvent() CauseObjectGUID is null in " + String.valueOf(bse2)));
            assert (false);
            return;
        }
        if (bse2.TargetObjectGUID == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForEvent() TargetObjectGUID is null in " + String.valueOf(bse2)));
            assert (false);
            return;
        }
        boolean bl = bse2.hjk.equals((Object)this.mth.getGUID());
        boolean bl2 = bse2.hjk.equals((Object)bse2.TargetObjectGUID);
        switch (bse2.Type) {
            case 1: {
                bsc bsc2 = (bsc)bse2;
                assert (bsc2.Magnitude != 0.0f);
                if (bsc2.AttributeType == 10640) break;
                if (bl2) {
                    nlg[] nlgArray = new nlg[3];
                    float f = 0.0f;
                    String string2 = null;
                    if ("Nourishment".equalsIgnoreCase(bsc2.getEffectName())) {
                        if (bsc2.AttributeType == 416) {
                            f = bsc2.Magnitude * 30.0f;
                            string2 = "Health Gain";
                        } else if (bsc2.AttributeType == 464) {
                            f = bsc2.Magnitude * 30.0f;
                            string2 = "Stamina Gain";
                        } else if (bsc2.AttributeType == 448) {
                            f = bsc2.Magnitude * 200.0f;
                            string2 = "Mana Gain";
                        }
                    }
                    if (string2 != null) {
                        nlgArray[0] = new nly(String.format("%.2f", Float.valueOf(f)));
                        nlgArray[1] = new nly(string2);
                        nlgArray[2] = bsk.cki(bsc2.getEffectName());
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_SELF_INFLICTED, nlgArray);
                        break;
                    }
                    nlgArray[0] = bsc2.getAttributeName() == "Health Gain" || bsc2.getAttributeName() == "Stamina Gain" || bsc2.getAttributeName() == "Mana Gain" ? new nly(mtq.format(bsc2.Magnitude)) : new nly(mtp.format(bsc2.Magnitude));
                    nlgArray[1] = bsk.cki(bsc2.getAttributeName());
                    nlgArray[2] = bsk.cki(bsc2.getEffectName());
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_SELF_INFLICTED, nlgArray);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string), new nly(mtp.format(bsc2.Magnitude)), bsk.cki(bsc2.getAttributeName()), bsk.cki(bsc2.getEffectName())};
                if (bl) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_PRODUCED, nlgArray);
                    break;
                }
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_RECEIVED, nlgArray);
                break;
            }
            case 2: {
                bsc bsc3 = (bsc)bse2;
                assert (bsc3.Magnitude != 0.0f);
                if (bl2) {
                    nlg[] nlgArray = new nlg[]{new nly(mtp.format(bsc3.Magnitude)), bsk.cki(bsc3.getAttributeName()), bsk.cki(bsc3.getEffectName())};
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_SELF_INFLICTED, nlgArray);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string), new nly(mtp.format(Math.abs(bsc3.Magnitude))), bsk.cki(bsc3.getAttributeName()), bsk.cki(bsc3.getEffectName())};
                if (bl) {
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.ucn)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_MONSTER, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.ucs)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_PLAYER, nlgArray);
                        break;
                    }
                    if (bse2.TargetResourceType == SFResourceConstants.usb) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CLANSTONE_CITY, nlgArray);
                        break;
                    }
                    if (bse2.TargetResourceType == SFResourceConstants.usc) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CLANSTONE_HAMLET, nlgArray);
                        break;
                    }
                    if (bse2.TargetResourceType == SFResourceConstants.use) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_FACTIONSTONE_CITY, nlgArray);
                        break;
                    }
                    if (bse2.TargetResourceType == SFResourceConstants.usf) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_FACTIONSTONE_HAMLET, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uub)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_SHIP, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.utq)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_WARHULK, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uto)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CANNON, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uco)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_MOUNT, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uxx)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CLAN_STRUCTURE, nlgArray);
                        break;
                    }
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_OTHER, nlgArray);
                    break;
                }
                if (SFGamelogicInfo.sby().adz(bse2.hjl, SFResourceConstants.ucs)) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_RECEIVED_FROM_PLAYER, nlgArray);
                    break;
                }
                if (SFGamelogicInfo.sby().adz(bse2.hjl, SFResourceConstants.ucn)) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_RECEIVED_FROM_MONSTER, nlgArray);
                    break;
                }
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_RECEIVED_FROM_OTHER, nlgArray);
                break;
            }
            case 3: {
                bsc bsc4 = (bsc)bse2;
                assert (bsc4.Magnitude != 0.0f);
                if (bsc4.AttributeType == 10640) break;
                if (bl2) {
                    nlg[] nlgArray = new nlg[]{new nly(mtp.format(bsc4.Magnitude)), bsk.cki(bsc4.getAttributeName()), bsk.cki(bsc4.getEffectName())};
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DRAIN_SELF_INFLICTED, nlgArray);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string), new nly(mtp.format(bsc4.Magnitude)), bsk.cki(bsc4.getAttributeName()), bsk.cki(bsc4.getEffectName())};
                if (bl) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DRAIN_PRODUCED, nlgArray);
                    break;
                }
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DRAIN_RECEIVED, nlgArray);
                break;
            }
            case 4: {
                bsc bsc5 = (bsc)bse2;
                assert (bsc5.Magnitude != 0.0f);
                if (bl2) {
                    nlg[] nlgArray = new nlg[]{new nly(mtp.format(bsc5.Magnitude)), bsk.cki(bsc5.getAttributeName()), bsk.cki(bsc5.getEffectName())};
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_HEAL_SELF_INFLICTED, nlgArray);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string), new nly(mtp.format(bsc5.Magnitude)), bsk.cki(bsc5.getAttributeName()), bsk.cki(bsc5.getEffectName())};
                if (bl) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_HEAL_PRODUCED, nlgArray);
                    break;
                }
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_HEAL_RECEIVED, nlgArray);
                break;
            }
            case 5: 
            case 6: 
            case 16: 
            case 17: {
                if (bl2) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_SELF_INFLICTED, null);
                    this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_SELF_INFLICTED, null);
                    this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_SELF_INFLICTED, null);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string)};
                if (bl) {
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.ucn)) {
                        if (bse2.msa) {
                            this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_ASSISTED_TO_MONSTER, nlgArray);
                            break;
                        }
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_MONSTER, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.ucs)) {
                        if (bse2.msa) {
                            this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_ASSIST_PRODUCED_TO_PLAYER, nlgArray);
                            this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_ASSIST_PRODUCED_TO_PLAYER, nlgArray);
                            this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_ASSIST_PRODUCED_TO_PLAYER, nlgArray);
                            break;
                        }
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_PLAYER, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_PLAYER, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_PLAYER, nlgArray);
                        break;
                    }
                    if (bse2.TargetResourceType == SFResourceConstants.usb) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CLANSTONE_CITY, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CLANSTONE_CITY, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CLANSTONE_CITY, nlgArray);
                        break;
                    }
                    if (bse2.TargetResourceType == SFResourceConstants.usc) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CLANSTONE_HAMLET, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CLANSTONE_HAMLET, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CLANSTONE_HAMLET, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uub)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_SHIP, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_SHIP, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_SHIP, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.utq)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_WARHULK, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_WARHULK, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_WARHULK, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uto)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CANNON, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CANNON, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CANNON, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uco)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_MOUNT, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_MOUNT, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_MOUNT, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.uxx)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CLAN_STRUCTURE, nlgArray);
                        this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CLAN_STRUCTURE, nlgArray);
                        this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CLAN_STRUCTURE, nlgArray);
                        break;
                    }
                    if (SFGamelogicInfo.sby().adz(bse2.TargetResourceType, SFResourceConstants.veg)) {
                        this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_PLAYER_HOUSE, nlgArray);
                        break;
                    }
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_OTHER, nlgArray);
                    break;
                }
                if (bse2.msa) break;
                if (SFGamelogicInfo.sby().adz(bse2.hjl, SFResourceConstants.ucs)) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_RECEIVED_FROM_PLAYER, nlgArray);
                    this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_RECEIVED_FROM_PLAYER, nlgArray);
                    this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_RECEIVED_FROM_PLAYER, nlgArray);
                    break;
                }
                if (SFGamelogicInfo.sby().adz(bse2.hjl, SFResourceConstants.ucn)) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_RECEIVED_FROM_MONSTER, nlgArray);
                    this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_RECEIVED_FROM_MONSTER, nlgArray);
                    this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_RECEIVED_FROM_MONSTER, nlgArray);
                    break;
                }
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_RECEIVED_FROM_OTHER, nlgArray);
                break;
            }
            case 7: {
                if (bl2) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_GANK_SELF_INFLICTED, null);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string)};
                if (bl) {
                    if (bse2.msa) break;
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_GANK_PRODUCED, nlgArray);
                    this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_GANK_PRODUCED, nlgArray);
                    this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_GANK_PRODUCED, nlgArray);
                    break;
                }
                if (bse2.msa) break;
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_GANK_RECEIVED, nlgArray);
                this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_GANK_RECEIVED, nlgArray);
                this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_GANK_RECEIVED, nlgArray);
                break;
            }
            case 8: {
                if (bl2) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_MARKED_SELF_INFLICTED, null);
                    break;
                }
                if (!bl) {
                    nlg[] nlgArray = new nlg[]{new nly(string)};
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_MARKED_RECEIVED, nlgArray);
                    break;
                }
                if (SFResourceConstants.emt((int)bse2.TargetResourceType)) break;
                nlg[] nlgArray = new nlg[]{new nly(string)};
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_MARKED_SENT, nlgArray);
                break;
            }
            case 9: {
                if (bl2) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_REVIVE_SELF_INFLICTED, null);
                    break;
                }
                nlg[] nlgArray = new nlg[]{new nly(string)};
                if (bl) {
                    this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_REVIVE_PRODUCED, nlgArray);
                    this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_REVIVE_PRODUCED, nlgArray);
                    this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_REVIVE_PRODUCED, nlgArray);
                    break;
                }
                this.aaa(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_REVIVE_RECEIVED, nlgArray);
                this.aak(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_REVIVE_RECEIVED, nlgArray);
                this.aal(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_REVIVE_RECEIVED, nlgArray);
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForEvent() Invalid eventtype provided: '" + bse2.exw() + "'"));
                return;
            }
        }
    }

    private void aaa(bse bse2, SFGUID sFGUID) {
        Object object;
        assert (bse2 != null);
        assert (sFGUID != null);
        if (bse2 instanceof bsc && !bsk.aak(bse2)) {
            object = (bsc)bse2;
            if (object.Magnitude == 0.0f) {
                return;
            }
        }
        if ((object = (String)this.mtj.get(sFGUID)) != null) {
            if (this.mtm.isEmpty()) {
                this.aaa(bse2, (String)object);
                return;
            }
        } else if (!this.mtk.contains(sFGUID)) {
            int n = this.dah++;
            SFGUID sFGUID2 = net.bmt((SFGUID)sFGUID);
            this.aaj(n, sFGUID2);
            this.mtl.put(n, sFGUID);
            this.mtk.add(sFGUID);
        }
        this.mtm.add(bse2);
    }

    private void aag(bse bse2) {
        assert (bse2 != null);
        if (bse2 instanceof bsc && !bsk.aak(bse2)) {
            bsc bsc2 = (bsc)bse2;
            if (bsc2.Magnitude == 0.0f) {
                return;
            }
        }
        int n = 0;
        SFGUID sFGUID = null;
        if (bse2.hjk.equals((Object)this.mth.getGUID())) {
            n = bse2.TargetResourceType;
            sFGUID = bse2.TargetObjectGUID;
        } else {
            n = bse2.hjl;
            sFGUID = bse2.hjk;
        }
        bsl bsl2 = (bsl)this.mto.get(sFGUID);
        if (bsl2 == null || bsl2.azy < this.MessageDelegator.fcs().TotalTime) {
            if (!ResourceTree.adz(n, SFResourceConstants.ucn)) {
                if (this.mtm.isEmpty()) {
                    String string = SFResourceConstants.brt((int)n);
                    if (string == null) {
                        nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForResourceEvent() Could not find display name of '" + ResourceTree.dww(n) + "'"));
                        string = "a resource";
                    }
                    this.aaa(bse2, string);
                    return;
                }
            } else {
                Iterator iterator = this.mto.entrySet().iterator();
                while (iterator.hasNext()) {
                    bsl bsl3 = (bsl)iterator.next().getValue();
                    if (!(bsl3.azy < this.MessageDelegator.fcs().TotalTime)) continue;
                    iterator.remove();
                }
                if (!this.mtk.contains(sFGUID)) {
                    this.aab(bse2, sFGUID);
                    return;
                }
            }
        } else if (this.mtm.isEmpty()) {
            this.aaa(bse2, bsl2.Name);
            return;
        }
        this.mtm.add(bse2);
    }

    private void aab(bse bse2, SFGUID sFGUID) {
        int n;
        SFGUID sFGUID2 = null;
        sFGUID2 = sFGUID.getObjectSpaceGUID() >= 50000 && sFGUID.getObjectSpaceGUID() < 0x100000 ? new SFGUID(net.dwi((int)sFGUID.getObjectSpaceGUID()), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()) : new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        eog eog2 = (eog)this.MessageDelegator.aap(10759, this.GUID, sFGUID2);
        eog2.acom = true;
        eog2.AttributeType = 1328;
        eog2.nhn = n = this.dah++;
        this.mtk.add(sFGUID);
        this.mtl.put(n, sFGUID);
        this.mtm.add(bse2);
        this.MessageDelegator.abd((SFMessageBase)eog2);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.aai == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)"handleObjectInfoNameLookupMessage() CharacterName is null.");
            assert (false);
            return;
        }
        SFGUID sFGUID = (SFGUID)this.mtl.remove(gdz2.nhn);
        if (sFGUID == null) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleObjectInfoNameLookupMessage() No GUID mapped to " + gdz2.nhn));
            assert (false);
            return;
        }
        if (!this.mtk.remove(sFGUID)) {
            nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("handleObjectInfoNameLookupMessage() ObjectGUID " + String.valueOf(sFGUID) + " was not found in AwaitingResponseFromPlayerSet."));
            assert (false);
            return;
        }
        this.mtj.put(sFGUID, gdz2.aai);
        this.eya();
    }

    private void eya() {
        if (this.mtm.isEmpty()) {
            return;
        }
        Iterator iterator = this.mtm.iterator();
        while (iterator.hasNext()) {
            bse bse2 = (bse)iterator.next();
            if (bse2.hjk.equals((Object)this.mth.getGUID())) {
                if (ResourceTree.adz(bse2.TargetResourceType, SFResourceConstants.ucs)) {
                    var3_3 = (String)this.mtj.get(bse2.TargetObjectGUID);
                    if (var3_3 == null) {
                        nhv.aav((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing playername of targetobject " + String.valueOf(bse2.TargetObjectGUID)));
                        iterator.remove();
                        continue;
                    }
                    this.aaa(bse2, var3_3);
                } else if (ResourceTree.adz(bse2.TargetResourceType, SFResourceConstants.ucn)) {
                    var3_3 = (bsl)this.mto.get(bse2.TargetObjectGUID);
                    if (var3_3 == null) {
                        if (this.mtk.contains(bse2.TargetObjectGUID)) continue;
                        nhv.aav((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing monstername of targetobject " + String.valueOf(bse2.TargetObjectGUID)));
                        iterator.remove();
                        continue;
                    }
                    this.aaa(bse2, ((bsl)var3_3).Name);
                } else {
                    var3_3 = SFResourceConstants.brt((int)bse2.TargetResourceType);
                    if (var3_3 == null) {
                        nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("processEventQueue() Could not find display name of '" + bse2.exx() + "'"));
                        var3_3 = "a resource";
                    }
                    this.aaa(bse2, var3_3);
                }
            } else if (ResourceTree.adz(bse2.hjl, SFResourceConstants.ucs)) {
                var3_3 = (String)this.mtj.get(bse2.hjk);
                if (var3_3 == null) {
                    nhv.aav((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing playername of causeobject " + String.valueOf(bse2.hjk)));
                    iterator.remove();
                    continue;
                }
                this.aaa(bse2, var3_3);
            } else if (ResourceTree.adz(bse2.hjl, SFResourceConstants.ucn)) {
                var3_3 = (bsl)this.mto.get(bse2.hjk);
                if (var3_3 == null) {
                    if (this.mtk.contains(bse2.hjk)) continue;
                    nhv.aav((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing monstername of causeobject " + String.valueOf(bse2.hjk)));
                    iterator.remove();
                    continue;
                }
                this.aaa(bse2, ((bsl)var3_3).Name);
            } else {
                var3_3 = SFResourceConstants.brt((int)bse2.hjl);
                if (var3_3 == null) {
                    nhv.aav((int)5, (String)"SFEventManagerPlayer", (String)("processEventQueue() Could not find display name of '" + bse2.exv() + "'"));
                    var3_3 = "a resource";
                }
                this.aaa(bse2, var3_3);
            }
            iterator.remove();
        }
    }

    private void aaa(SFChatConstants.ChatNotificationType chatNotificationType, nlg[] nlgArray) {
        if (this.mtn == null) {
            this.mtn = net.acu((SFGUID)net.bpdb, (int)this.mth.hbg().axt());
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.mtn);
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    private void aak(SFChatConstants.ChatNotificationType chatNotificationType, nlg ... nlgArray) {
        aiq aiq2 = this.mth.bes();
        if (aiq2 == null) {
            return;
        }
        if (aiq2.auz() == null) {
            return;
        }
        if (aiq2.auz().equals((Object)SFGUID.RESERVED_GUID)) {
            return;
        }
        int n = 3;
        if (nlgArray != null && nlgArray.length > 0) {
            n += nlgArray.length;
        }
        nlg[] nlgArray2 = new nlg[n];
        nlgArray2[0] = aiq2.ayj().getAccessLevelNameUtterance();
        nlgArray2[1] = aiq2.avx();
        nlgArray2[2] = aiq2.avz();
        if (nlgArray != null && n > 3) {
            for (int i = 0; i < nlgArray.length; ++i) {
                nlgArray2[3 + i] = nlgArray[i];
            }
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, aiq2.auz());
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray2;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    private void aal(SFChatConstants.ChatNotificationType chatNotificationType, nlg ... nlgArray) {
        aiq aiq2 = this.mth.bes();
        if (aiq2 == null) {
            return;
        }
        if (aiq2.azj() == null) {
            return;
        }
        int n = 2;
        if (nlgArray != null && nlgArray.length > 0) {
            n += nlgArray.length;
        }
        nlg[] nlgArray2 = new nlg[n];
        nlgArray2[0] = aiq2.avx();
        nlgArray2[1] = aiq2.avz();
        if (nlgArray != null && n > 2) {
            for (int i = 0; i < nlgArray.length; ++i) {
                nlgArray2[2 + i] = nlgArray[i];
            }
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, aiq2.azj());
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray2;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    private static nlg cki(String string) {
        return string != null ? new nmc(string) : nly.bube;
    }

    private void aaj(int n, SFGUID sFGUID) {
        assert (n > 0);
        assert (sFGUID != null);
        gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz2.acom = true;
        gdz2.nhn = n;
        gdz2.dbz = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gdz2);
    }

    static {
        ResourceTree = SFGamelogicInfo.sby();
    }
}

