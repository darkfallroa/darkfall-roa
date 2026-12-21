// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class knq
extends lfl {
    private final beo aCY;
    private final Map kCP = kvs.cgz();
    private int jV = 1;
    private final Map kCQ = kvs.cgz();
    private final Set kCR = kvs.cgA();
    private final Map kCS = kvs.cgz();
    private final List kCT = kvs.Il((int)5);
    private SFGUID kCU = null;
    private final Map kCV = kvs.cgz();
    private static DecimalFormat kCW;
    private static dux ResourceTree;

    public knq(beo beo2, String string) {
        super((drx)((Object)beo2));
        assert (string != null);
        this.aCY = beo2;
        this.kCQ.put(this.aCY.getGUID(), string);
        kCW = new DecimalFormat();
        kCW.setMaximumFractionDigits(1);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            case 12548: {
                this.a((kpu)sFMessageBase);
                break;
            }
            case 13887: {
                this.a((iwd)sFMessageBase);
                break;
            }
            case 10760: {
                this.a((nv)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(nv nv2) {
        if (nv2.dF == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)"handleAttributeValueResponseMessage() Attribute is null.");
            assert (false);
            return;
        }
        if (nv2.dF.getValue() == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)"handleAttributeValueResponseMessage() Value is null.");
            assert (false);
            return;
        }
        SFGUID sFGUID = (SFGUID)this.kCS.remove(nv2.bu);
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleAttributeValueResponseMessage() No GUID mapped to " + nv2.bu));
            assert (false);
            return;
        }
        if (!this.kCR.remove(sFGUID)) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleAttributeValueResponseMessage() ObjectGUID " + sFGUID + " was not found in AwaitingResponseFromPlayerSet."));
            assert (false);
            return;
        }
        String string = (String)nv2.dF.getValue();
        double d = this.MessageDelegator.yx().TotalTime + 5.0;
        this.kCV.put(sFGUID, new ceh(this, string, d));
        this.cdf();
    }

    protected final void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        switch (lpv2.lqO) {
            case 13886: {
                kpu kpu2 = (kpu)this.kCP.remove(lpv2.lqP);
                if (kpu2 == null) {
                    dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage() No message mapped to messagetag " + lpv2.lqP));
                    return;
                }
                this.b(kpu2);
                break;
            }
            case 5639: {
                boolean bl = this.kCR.remove(lpv2.lqR);
                if (!bl) break;
                dkh.c((int)4, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage: Removed " + lpv2.lqR + " from AwaitingResponseFromPlayerSet"));
                break;
            }
            case 10759: {
                SFGUID sFGUID = (SFGUID)this.kCS.remove(lpv2.cpb());
                if (sFGUID != null) {
                    this.kCR.remove(sFGUID);
                }
                kcj kcj2 = null;
                for (kcj kcj3 : this.kCT) {
                    if (!kcj3.IW.equals((Object)sFGUID) && !kcj3.TargetObjectGUID.equals((Object)sFGUID)) continue;
                    kcj2 = kcj3;
                    break;
                }
                if (kcj2 != null) {
                    this.kCT.remove(kcj2);
                }
                dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage() : Attribute Value Request Message Sending Failed! ToGUID: " + sFGUID));
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleSystemMessageSendingErrorMessage() Unhandled failed message provided: " + lpv2));
                return;
            }
        }
    }

    private void a(iwd iwd2) {
        kpu kpu2 = (kpu)this.kCP.remove(iwd2.bu);
        if (kpu2 == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleClanRelationToClanResponse() No message mapped to messagetag " + iwd2.bu));
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal((int)iwd2.jjR);
        if (sFClanPoliticsTypes == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleClanRelationToClanResponse() Invalid ClanPoliticsTypeOrdinal provided: " + iwd2.jjR));
            assert (false);
            return;
        }
        if (sFClanPoliticsTypes == SFClanPoliticsTypes.ALLIED) {
            return;
        }
        if (sFClanPoliticsTypes == SFClanPoliticsTypes.ENEMY) {
            return;
        }
        switch (kpu2.kGu.Type) {
            case 2: 
            case 3: {
                this.b(kpu2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleClanRelationToClanResponse() Invalid eventtype provided: " + kpu2.kGu));
                assert (false);
                return;
            }
        }
    }

    protected void a(kcj kcj2) {
        assert (kcj2 != null);
        super.a(kcj2);
        if (!kcj2.IW.equals((Object)bvd.cVR) && !kcj2.IW.equals((Object)this.aCY.getGUID())) {
            this.a(kcj2.IW, kcj2);
        }
        if (ResourceTree.isDescendant(kcj2.NG, lft.kYg)) {
            this.a(kcj2, kcj2.IW);
        } else {
            this.e(kcj2);
        }
    }

    protected void a(SFGUID sFGUID, kcj kcj2) {
        assert (sFGUID != null);
        assert (kcj2 != null);
        jis jis2 = this.aCY.Kw();
        kpu kpu2 = (kpu)this.MessageDelegator.a(12548, this.aCY.getGUID(), sFGUID);
        kpu2.kGu = kcj2;
        if (jis2 == null) {
            kpu2.iAe = false;
            kpu2.kS = 0;
            kpu2.L = null;
            kpu2.UY = null;
            kpu2.my = null;
        } else {
            kpu2.kS = jis2.getAlignment();
            kpu2.iAe = jis2.bRk();
            kpu2.L = jis2.nu();
            if (jis2.bRx().bfI()) {
                kpu2.UY = jis2.bRx().bfH().GUID;
            }
            kpu2.my = jis2.getGUID();
        }
        kpu2.Position = this.aCY.bu() != null ? this.aCY.bu().getPosition() : new SFVector3(igs.iRz);
        this.MessageDelegator.w((SFMessageBase)kpu2);
    }

    private void b(kpu kpu2) {
        if (kpu2.kS < 0) {
            return;
        }
        if (kpu2.iAe) {
            return;
        }
        if (this.HF(kpu2.kGu.TargetResourceType)) {
            return;
        }
        fsm fsm2 = (fsm)kpu2.kGu;
        float f = fsm2.Magnitude;
        if (fsm2.IY == arc.cJG) {
            f = -f;
        }
        if (f >= 0.0f) {
            return;
        }
        jis jis2 = this.aCY.Kw();
        if (jis2 == null) {
            return;
        }
        if (kpu2.my.equals((Object)jis2.getGUID())) {
            if (knm.kBN) {
                jis2.a(f, fsm2.hQ, fsm2.TargetObjectGUID);
            }
        } else {
            jis2.a(f, fsm2.hQ, fsm2.TargetObjectGUID);
        }
    }

    private void a(kpu kpu2) {
        block20: {
            jis jis2;
            block19: {
                DfRoa64CombatFeedback.event(this.aCY, kpu2, this.MessageDelegator, this.GUID);
                if (kpu2.kGu == null) {
                    dkh.c((int)5, (String)"SFEventManagerPlayer", (String)"handleEventOccuredMessage() Event is null.");
                    return;
                }
                if (kpu2.Position == null) {
                    dkh.c((int)5, (String)"SFEventManagerPlayer", (String)"handleEventOccuredMessage() Position is null.");
                    return;
                }
                if (ResourceTree.isDescendant(kpu2.kGu.TargetResourceType, lft.kYg)) {
                    this.a(kpu2.kGu, kpu2.kGu.TargetObjectGUID);
                } else {
                    this.e(kpu2.kGu);
                }
                jis2 = this.aCY.Kw();
                if (!(kpu2.kGu instanceof fsm)) break block19;
                fsm fsm2 = (fsm)kpu2.kGu;
                switch (fsm2.Type) {
                    case 2: 
                    case 3: {
                        if (kpu2.my == null) {
                            return;
                        }
                        if (!this.aCY.KB() && kpu2.UY != null && jis2.bRx().hV(kpu2.UY)) {
                            return;
                        }
                        if (!this.aCY.KB() && kpu2.L != null && jis2.nu() != null) {
                            if (jis2.nu().equals((Object)kpu2.L)) {
                                return;
                            }
                            int n = this.jV++;
                            this.kCP.put(n, kpu2);
                            this.p(n, kpu2.L, jis2.nu());
                            return;
                        }
                        this.b(kpu2);
                        break;
                    }
                    case 5: 
                    case 6: {
                        if (jis2 != null) {
                            if (kpu2.my != null) {
                                jis2.a(fsm2.IY, kpu2.my, kpu2.L, kpu2.UY, kpu2.Position, kpu2.kS, fsm2.TargetResourceType);
                                break;
                            }
                            if (hsj.bvJ().isDescendant(fsm2.TargetResourceType, lft.kYd)) {
                                jis2.c(fsm2.IY, fsm2.TargetObjectGUID, kpu2.Position, fsm2.TargetResourceType);
                                break;
                            }
                            jis2.b(fsm2.IY, fsm2.TargetObjectGUID, kpu2.Position, fsm2.TargetResourceType);
                            break;
                        }
                        break block20;
                    }
                    default: {
                        return;
                    }
                }
                break block20;
            }
            kcj kcj2 = kpu2.kGu;
            switch (kcj2.Type) {
                case 7: {
                    if (this.aCY.KB()) break;
                    jis2.a(kpu2.my, kpu2.L, kpu2.UY, kpu2.Position, kpu2.kS, kcj2.TargetResourceType);
                    break;
                }
                case 9: {
                    if (this.aCY.KB()) break;
                    jis2.b(kpu2.my, kpu2.L, kpu2.UY, kpu2.Position, kpu2.kS, kcj2.TargetResourceType);
                    break;
                }
                default: {
                    dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleEventOccuredMessage() Unhandled event has occured: " + kcj2));
                    return;
                }
            }
        }
    }

    private boolean HF(int n) {
        if (this.aCY.Kw() == null) {
            return true;
        }
        int n2 = igs.Cv(this.aCY.br());
        int n3 = igs.Cv(n);
        switch (n2) {
            case 1: {
                return n3 != 1;
            }
            case 2: 
            case 3: 
            case 5: {
                switch (n3) {
                    case 2: 
                    case 3: 
                    case 5: {
                        return false;
                    }
                }
                return true;
            }
            case 4: 
            case 6: {
                switch (n3) {
                    case 4: 
                    case 6: {
                        return false;
                    }
                }
                return true;
            }
        }
        dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("isDamageAllowed() Invalid creaturerace provided: " + n2));
        assert (false);
        return false;
    }

    private void p(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        ako ako2 = (ako)this.MessageDelegator.a(13886, this.GUID, sFGUID);
        ako2.jse = true;
        ako2.bu = n;
        ako2.L = sFGUID2;
        this.MessageDelegator.w((SFMessageBase)ako2);
    }

    protected void a(kcj kcj2, boolean bl) {
        assert (kcj2 != null);
        super.a(kcj2, bl);
        this.f(kcj2);
        if (kcj2 instanceof fsm) {
            this.aCY.Ku().d((fsm)kcj2);
        } else {
            this.aCY.Ku().c(kcj2);
        }
        eu[] euArray = (eu[])hsj.bwb().get(kcj2.Type);
        if (euArray != null) {
            this.a(euArray);
        }
    }

    private void a(eu[] euArray) {
        assert (euArray != null);
        int n = euArray.length;
        for (int i = 0; i < n; ++i) {
            if (!hsj.bvJ().isDescendant(this.aCY.br(), euArray[i].ResourceType)) continue;
            assert (euArray[i].hW != null);
            int[] nArray = euArray[i].hW;
            int n2 = nArray.length;
            for (int j = 0; j < n2; ++j) {
                this.cT(nArray[j]);
            }
        }
    }

    private void cT(int n) {
        assert (n > 0);
        if (this.aCY.bu() == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)"sendSpecialEffectStartMessage() MeshObject is null.");
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("sendSpecialEffectStartMessage() Unable to start specialeffect '" + lut.N((int)n) + "'"));
            return;
        }
        SFGUID sFGUID = bvd.cZc;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n;
        gmp2.TargetObjectGUID = this.aCY.bu().getGUID();
        gmp2.TargetPosition = this.aCY.bu().getPosition();
        this.MessageDelegator.w((SFMessageBase)gmp2);
    }

    private void a(kcj kcj2, String string) {
        if (kcj2.IW == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForEvent() CauseObjectGUID is null in " + kcj2));
            assert (false);
            return;
        }
        if (kcj2.TargetObjectGUID == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForEvent() TargetObjectGUID is null in " + kcj2));
            assert (false);
            return;
        }
        boolean bl = kcj2.IW.equals((Object)this.aCY.getGUID());
        boolean bl2 = kcj2.IW.equals((Object)kcj2.TargetObjectGUID);
        switch (kcj2.Type) {
            case 1: {
                fsm fsm2 = (fsm)kcj2;
                assert (fsm2.Magnitude != 0.0f);
                if (fsm2.AttributeType == 10640) break;
                if (bl2) {
                    hbe[] hbeArray = new hbe[]{new lns(kCW.format(DfRoa64Food.notificationMagnitude(fsm2))), new lns(fsm2.getAttributeName()), new lns(fsm2.getEffectName())};
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_SELF_INFLICTED, hbeArray);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string), new lns(kCW.format(fsm2.Magnitude)), new lns(fsm2.getAttributeName()), new lns(fsm2.getEffectName())};
                if (bl) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_PRODUCED, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_BOOST_RECEIVED, hbeArray);
                break;
            }
            case 2: {
                fsm fsm3 = (fsm)kcj2;
                assert (fsm3.Magnitude != 0.0f);
                if (bl2) {
                    hbe[] hbeArray = new hbe[]{new lns(kCW.format(fsm3.Magnitude)), new lns(fsm3.getAttributeName()), new lns(fsm3.getEffectName())};
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_SELF_INFLICTED, hbeArray);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string), new lns(kCW.format(Math.abs(fsm3.Magnitude))), new lns(fsm3.getAttributeName()), new lns(fsm3.getEffectName())};
                if (bl) {
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.kYd)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_MONSTER, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.kYg)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_PLAYER, hbeArray);
                        break;
                    }
                    if (kcj2.TargetResourceType == lft.lcE) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CLANSTONE_CITY, hbeArray);
                        break;
                    }
                    if (kcj2.TargetResourceType == lft.lcF) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CLANSTONE_HAMLET, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.ldi)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_SHIP, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.lcY)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_WARHULK, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.lcW)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CANNON, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.kYe)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_MOUNT, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.leB)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_CLAN_STRUCTURE, hbeArray);
                        break;
                    }
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_PRODUCED_TO_OTHER, hbeArray);
                    break;
                }
                if (hsj.bvJ().isDescendant(kcj2.NG, lft.kYg)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_RECEIVED_FROM_PLAYER, hbeArray);
                    break;
                }
                if (hsj.bvJ().isDescendant(kcj2.NG, lft.kYd)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_RECEIVED_FROM_MONSTER, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DAMAGE_RECEIVED_FROM_OTHER, hbeArray);
                break;
            }
            case 3: {
                fsm fsm4 = (fsm)kcj2;
                assert (fsm4.Magnitude != 0.0f);
                if (fsm4.AttributeType == 10640) break;
                if (bl2) {
                    hbe[] hbeArray = new hbe[]{new lns(kCW.format(fsm4.Magnitude)), new lns(fsm4.getAttributeName()), new lns(fsm4.getEffectName())};
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DRAIN_SELF_INFLICTED, hbeArray);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string), new lns(kCW.format(fsm4.Magnitude)), new lns(fsm4.getAttributeName()), new lns(fsm4.getEffectName())};
                if (bl) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DRAIN_PRODUCED, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DRAIN_RECEIVED, hbeArray);
                break;
            }
            case 4: {
                fsm fsm5 = (fsm)kcj2;
                assert (fsm5.Magnitude != 0.0f);
                if (bl2) {
                    hbe[] hbeArray = new hbe[]{new lns(kCW.format(fsm5.Magnitude)), new lns(fsm5.getAttributeName()), new lns(fsm5.getEffectName())};
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_HEAL_SELF_INFLICTED, hbeArray);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string), new lns(kCW.format(fsm5.Magnitude)), new lns(fsm5.getAttributeName()), new lns(fsm5.getEffectName())};
                if (bl) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_HEAL_PRODUCED, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_HEAL_RECEIVED, hbeArray);
                break;
            }
            case 5: 
            case 6: {
                if (bl2) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_SELF_INFLICTED, null);
                    this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_SELF_INFLICTED, null);
                    this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_SELF_INFLICTED, null);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string)};
                if (bl) {
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.kYd)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_MONSTER, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.kYg)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_PLAYER, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_PLAYER, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_PLAYER, hbeArray);
                        break;
                    }
                    if (kcj2.TargetResourceType == lft.lcE) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CLANSTONE_CITY, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CLANSTONE_CITY, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CLANSTONE_CITY, hbeArray);
                        break;
                    }
                    if (kcj2.TargetResourceType == lft.lcF) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CLANSTONE_HAMLET, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CLANSTONE_HAMLET, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CLANSTONE_HAMLET, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.ldi)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_SHIP, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_SHIP, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_SHIP, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.lcY)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_WARHULK, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_WARHULK, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_WARHULK, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.lcW)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CANNON, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CANNON, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CANNON, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.kYe)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_MOUNT, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_MOUNT, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_MOUNT, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.leB)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_CLAN_STRUCTURE, hbeArray);
                        this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_PRODUCED_TO_CLAN_STRUCTURE, hbeArray);
                        this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_PRODUCED_TO_CLAN_STRUCTURE, hbeArray);
                        break;
                    }
                    if (hsj.bvJ().isDescendant(kcj2.TargetResourceType, lft.lfY)) {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_PLAYER_HOUSE, hbeArray);
                        break;
                    }
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_PRODUCED_TO_OTHER, hbeArray);
                    break;
                }
                if (hsj.bvJ().isDescendant(kcj2.NG, lft.kYg)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_RECEIVED_FROM_PLAYER, hbeArray);
                    this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_RECEIVED_FROM_PLAYER, hbeArray);
                    this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_RECEIVED_FROM_PLAYER, hbeArray);
                    break;
                }
                if (hsj.bvJ().isDescendant(kcj2.NG, lft.kYd)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_RECEIVED_FROM_MONSTER, hbeArray);
                    this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_DEATH_RECEIVED_FROM_MONSTER, hbeArray);
                    this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_DEATH_RECEIVED_FROM_MONSTER, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_DEATH_RECEIVED_FROM_OTHER, hbeArray);
                break;
            }
            case 7: {
                if (bl2) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_GANK_SELF_INFLICTED, null);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string)};
                if (bl) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_GANK_PRODUCED, hbeArray);
                    this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_GANK_PRODUCED, hbeArray);
                    this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_GANK_PRODUCED, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_GANK_RECEIVED, hbeArray);
                this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_GANK_RECEIVED, hbeArray);
                this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_GANK_RECEIVED, hbeArray);
                break;
            }
            case 8: {
                if (bl2) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_MARKED_SELF_INFLICTED, null);
                    break;
                }
                if (!bl) {
                    hbe[] hbeArray = new hbe[]{new lns(string)};
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_MARKED_RECEIVED, hbeArray);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string)};
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_MARKED_SENT, hbeArray);
                break;
            }
            case 9: {
                if (bl2) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_REVIVE_SELF_INFLICTED, null);
                    break;
                }
                hbe[] hbeArray = new hbe[]{new lns(string)};
                if (bl) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_REVIVE_PRODUCED, hbeArray);
                    this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_REVIVE_PRODUCED, hbeArray);
                    this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_REVIVE_PRODUCED, hbeArray);
                    break;
                }
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_REVIVE_RECEIVED, hbeArray);
                this.h(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_CLAN_REVIVE_RECEIVED, hbeArray);
                this.i(SFChatConstants.ChatNotificationType.NOTIFICATION_EVENT_PARTY_REVIVE_RECEIVED, hbeArray);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForEvent() Invalid eventtype provided: '" + kcj2.getName() + "'"));
                return;
            }
        }
    }

    private void a(kcj kcj2, SFGUID sFGUID) {
        Object object;
        assert (kcj2 != null);
        assert (sFGUID != null);
        if (kcj2 instanceof fsm) {
            object = (fsm)kcj2;
            if (object.Magnitude == 0.0f) {
                return;
            }
        }
        if ((object = (String)this.kCQ.get(sFGUID)) != null) {
            if (this.kCT.isEmpty()) {
                this.a(kcj2, (String)object);
                return;
            }
        } else if (!this.kCR.contains(sFGUID)) {
            int n = this.jV++;
            SFGUID sFGUID2 = bvd.dO((SFGUID)sFGUID);
            this.u(n, sFGUID2);
            this.kCS.put(n, sFGUID);
            this.kCR.add(sFGUID);
        }
        this.kCT.add(kcj2);
    }

    private void e(kcj kcj2) {
        assert (kcj2 != null);
        if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            if (fsm2.Magnitude == 0.0f) {
                return;
            }
        }
        int n = 0;
        SFGUID sFGUID = null;
        if (kcj2.IW.equals((Object)this.aCY.getGUID())) {
            n = kcj2.TargetResourceType;
            sFGUID = kcj2.TargetObjectGUID;
        } else {
            n = kcj2.NG;
            sFGUID = kcj2.IW;
        }
        ceh ceh2 = (ceh)this.kCV.get(sFGUID);
        if (ceh2 == null || ceh2.brE < this.MessageDelegator.yx().TotalTime) {
            if (!ResourceTree.isDescendant(n, lft.kYd)) {
                if (this.kCT.isEmpty()) {
                    String string = lft.Jn(n);
                    if (string == null) {
                        dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("createChatMessageForResourceEvent() Could not find display name of '" + ResourceTree.getName(n) + "'"));
                        string = "a resource";
                    }
                    this.a(kcj2, string);
                    return;
                }
            } else {
                Iterator iterator = this.kCV.entrySet().iterator();
                while (iterator.hasNext()) {
                    ceh ceh3 = (ceh)iterator.next().getValue();
                    if (!(ceh3.brE < this.MessageDelegator.yx().TotalTime)) continue;
                    iterator.remove();
                }
                if (!this.kCR.contains(sFGUID)) {
                    this.b(kcj2, sFGUID);
                    return;
                }
            }
        } else if (this.kCT.isEmpty()) {
            this.a(kcj2, ceh2.Name);
            return;
        }
        this.kCT.add(kcj2);
    }

    private void b(kcj kcj2, SFGUID sFGUID) {
        int n;
        SFGUID sFGUID2 = null;
        sFGUID2 = sFGUID.getObjectSpaceGUID() >= 50000 && sFGUID.getObjectSpaceGUID() < 0x100000 ? new SFGUID(bvd.jC((int)sFGUID.getObjectSpaceGUID()), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()) : new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        bqi bqi2 = (bqi)this.MessageDelegator.a(10759, this.GUID, sFGUID2);
        bqi2.jse = true;
        bqi2.AttributeType = 1328;
        bqi2.bu = n = this.jV++;
        this.kCR.add(sFGUID);
        this.kCS.put(n, sFGUID);
        this.kCT.add(kcj2);
        this.MessageDelegator.w((SFMessageBase)bqi2);
    }

    private void a(lh lh2) {
        if (lh2.rH == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)"handleObjectInfoNameLookupMessage() CharacterName is null.");
            assert (false);
            return;
        }
        SFGUID sFGUID = (SFGUID)this.kCS.remove(lh2.bu);
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleObjectInfoNameLookupMessage() No GUID mapped to " + lh2.bu));
            assert (false);
            return;
        }
        if (!this.kCR.remove(sFGUID)) {
            dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("handleObjectInfoNameLookupMessage() ObjectGUID " + sFGUID + " was not found in AwaitingResponseFromPlayerSet."));
            assert (false);
            return;
        }
        this.kCQ.put(sFGUID, lh2.rH);
        this.cdf();
    }

    private void cdf() {
        if (this.kCT.isEmpty()) {
            return;
        }
        Iterator iterator = this.kCT.iterator();
        while (iterator.hasNext()) {
            String string;
            kcj kcj2 = (kcj)iterator.next();
            if (kcj2.IW.equals((Object)this.aCY.getGUID())) {
                if (ResourceTree.isDescendant(kcj2.TargetResourceType, lft.kYg)) {
                    string = (String)this.kCQ.get(kcj2.TargetObjectGUID);
                    if (string == null) {
                        dkh.c((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing playername of targetobject " + kcj2.TargetObjectGUID));
                        iterator.remove();
                        continue;
                    }
                    this.a(kcj2, string);
                } else if (ResourceTree.isDescendant(kcj2.TargetResourceType, lft.kYd)) {
                    string = (ceh)this.kCV.get(kcj2.TargetObjectGUID);
                    if (string == null) {
                        if (this.kCR.contains(kcj2.TargetObjectGUID)) continue;
                        dkh.c((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing monstername of targetobject " + kcj2.TargetObjectGUID));
                        iterator.remove();
                        continue;
                    }
                    this.a(kcj2, ((ceh)string).Name);
                } else {
                    string = lft.Jn(kcj2.TargetResourceType);
                    if (string == null) {
                        dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("processEventQueue() Could not find display name of '" + kcj2.bWX() + "'"));
                        string = "a resource";
                    }
                    this.a(kcj2, string);
                }
            } else if (ResourceTree.isDescendant(kcj2.NG, lft.kYg)) {
                string = (String)this.kCQ.get(kcj2.IW);
                if (string == null) {
                    dkh.c((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing playername of causeobject " + kcj2.IW));
                    iterator.remove();
                    continue;
                }
                this.a(kcj2, string);
            } else if (ResourceTree.isDescendant(kcj2.NG, lft.kYd)) {
                string = (ceh)this.kCV.get(kcj2.IW);
                if (string == null) {
                    if (this.kCR.contains(kcj2.IW)) continue;
                    dkh.c((int)4, (String)"SFEventManagerPlayer", (String)("processEventQueue() Missing monstername of causeobject " + kcj2.IW));
                    iterator.remove();
                    continue;
                }
                this.a(kcj2, ((ceh)string).Name);
            } else {
                string = lft.Jn(kcj2.NG);
                if (string == null) {
                    dkh.c((int)5, (String)"SFEventManagerPlayer", (String)("processEventQueue() Could not find display name of '" + kcj2.bWW() + "'"));
                    string = "a resource";
                }
                this.a(kcj2, string);
            }
            iterator.remove();
        }
    }

    private void d(SFChatConstants.ChatNotificationType chatNotificationType, hbe[] hbeArray) {
        if (this.kCU == null) {
            this.kCU = bvd.i((SFGUID)bvd.cXO, (int)this.aCY.atU().uD());
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.kCU);
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void h(SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        jis jis2 = this.aCY.Kw();
        if (jis2 == null) {
            return;
        }
        if (jis2.nu() == null) {
            return;
        }
        if (jis2.nu().equals((Object)SFGUID.RESERVED_GUID)) {
            return;
        }
        int n = 3;
        if (hbeArray != null && hbeArray.length > 0) {
            n += hbeArray.length;
        }
        hbe[] hbeArray2 = new hbe[n];
        hbeArray2[0] = jis2.aIp().getAccessLevelNameUtterance();
        hbeArray2[1] = jis2.bQH();
        hbeArray2[2] = jis2.bQI();
        if (hbeArray != null && n > 3) {
            for (int i = 0; i < hbeArray.length; ++i) {
                hbeArray2[3 + i] = hbeArray[i];
            }
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, jis2.nu());
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray2;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void i(SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        jis jis2 = this.aCY.Kw();
        if (jis2 == null) {
            return;
        }
        if (jis2.uz() == null) {
            return;
        }
        int n = 2;
        if (hbeArray != null && hbeArray.length > 0) {
            n += hbeArray.length;
        }
        hbe[] hbeArray2 = new hbe[n];
        hbeArray2[0] = jis2.bQH();
        hbeArray2[1] = jis2.bQI();
        if (hbeArray != null && n > 2) {
            for (int i = 0; i < hbeArray.length; ++i) {
                hbeArray2[2 + i] = hbeArray[i];
            }
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, jis2.uz());
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray2;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void u(int n, SFGUID sFGUID) {
        assert (n > 0);
        assert (sFGUID != null);
        lh lh2 = (lh)this.MessageDelegator.a(5639, this.GUID, bvd.cWf);
        lh2.jse = true;
        lh2.bu = n;
        lh2.kT = sFGUID;
        this.MessageDelegator.w((SFMessageBase)lh2);
    }

    static {
        ResourceTree = hsj.bvJ();
    }
}

