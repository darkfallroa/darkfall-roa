// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dkt
extends SFDurationSkillServer {
    private static int xjl = 1;
    private cdi xjm = null;
    private cdi xjn = null;
    private ngg ord = null;
    private SFVector3 Position = null;
    private int xjo = 0;
    private int xjp = 0;
    private boolean xjq = false;
    private int xjr = 0;
    private SFGUID xjs;
    private String xjt;
    private int xju = 0;
    private boolean xjv = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 28674: {
                this.aaa((gbm)sFMessageBase);
                break;
            }
            case 13887: {
                this.aab((fcm)sFMessageBase);
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4867: {
                this.aab((mrr)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aab(mrr mrr2) {
        int[] nArray = mrr2.ResourceTypes;
        if (nArray != null) {
            for (int n : nArray) {
                if (!ResourceTree.adz(n, SFResourceConstants.ury)) continue;
                this.xjq = true;
                return;
            }
        }
        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You must be near a Rune Glyph to use your Runebook."));
        this.ius();
    }

    private void aab(fah fah2) {
        if (this.xjv) {
            this.xjr = this.xju;
        } else {
            this.xjr = fah2.erf();
            if (this.xjr <= 0) {
                return;
            }
            if (this.xjr >= 10000) {
                return;
            }
        }
        this.xjs = fah2.auz();
        cff cff2 = this.rcs.isy().bes().azy();
        if (cff2 == null) {
            this.ius();
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(this.xjr);
        if (cff2.ftr().compareTo(bigDecimal) < 0) {
            this.ius();
            this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("This glyph has a usage cost that exceeds your wallet"));
            return;
        }
        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_ALERT_CANCELABLE, new nly("This Rune Glyph is being controlled by " + fah2.awc() + "!\nThere is a toll fee of " + this.xjr + " gold to be paid from your global wallet when teleport completes."));
    }

    private void aaa(gbm gbm2) {
        mba mba2;
        mba[] mbaArray = gbm2.airr;
        if (mbaArray.length > 0 && (mba2 = mbaArray[0]).kph() == 0) {
            mcb mcb2 = (mcb)mba2.qrv();
            afx afx2 = null;
            afw afw2 = null;
            afx afx3 = null;
            afs afs2 = null;
            for (afm afm2 : mcb2.ahwf) {
                if (afm2.getType() == 9874) {
                    afx2 = (afx)afm2;
                    continue;
                }
                if (afm2.getType() == 9840) {
                    afw2 = (afw)afm2;
                    continue;
                }
                if (afm2.getType() == 9876) {
                    afs2 = (afs)afm2;
                    continue;
                }
                if (afm2.getType() != 9875) continue;
                afx3 = (afx)afm2;
            }
            if (afx2 != null && afw2 != null && afw2.aoo() != null) {
                SFGUID sFGUID = this.rcs.isy().bes().auz();
                if (afx2.aop() == SFGlyphRule.CLAN_ONLY.ordinal()) {
                    if (!afw2.aoo().equals(sFGUID)) {
                        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You cannot port to this Rune Glyph, the owning clan forbids it."));
                        this.ius();
                        return;
                    }
                } else {
                    if (afx2.aop() == SFGlyphRule.ALLIES.ordinal()) {
                        if (afw2.aoo().equals(sFGUID)) {
                            return;
                        }
                        if (sFGUID == null) {
                            this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You cannot port to this Rune Glyph, the owning clan forbids it."));
                            this.ius();
                            return;
                        }
                        fcl fag2 = (fcl)this.MessageDelegator.aap(13886, this.GUID, afw2.aoo());
                        fag2.esz = sFGUID;
                        fag2.blt(xjl);
                        this.MessageDelegator.abd(fag2);
                        return;
                    }
                    if (afw2.aoo().equals(sFGUID)) {
                        this.xju = 0;
                        this.xjv = true;
                    } else if (afx3 != null && afs2 != null && afs2.aoa()) {
                        this.xju = afx3.aop();
                        this.xjv = true;
                    }
                    fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, afw2.aoo());
                    this.MessageDelegator.abd(fag2);
                }
            }
        }
    }

    private void aab(fcm fcm2) {
        if (fcm2.hqo() != xjl) {
            assert (false);
            nhv.acz("SFTeleportSkill", "handleClanRelationToClanResponse: Not an ally check. WTF?");
        }
        if (fcm2.agrp != SFClanPoliticsTypes.ALLIED.ordinal()) {
            this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You cannot port to this Rune Glyph, the owning clan forbids it."));
            this.ius();
        }
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (!this.vwm);
            assert (this.vul.TargetObjectGUID != null);
            assert (this.vum == null);
            if (this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).hgr().ijy()) {
                this.ius();
                return;
            }
            SFGUID sFGUID = this.vul.TargetObjectGUID;
            cdx cdx2 = (cdx)this.rcs.isy().hag().fgb();
            this.xjm = cdx2.ase(sFGUID);
            if (this.xjm == null) {
                nhv.aav(5, "SFTeleportSkill", "doPerform() Could not find item " + String.valueOf(sFGUID));
                this.ius();
                return;
            }
            this.ord = cdx2.fmj().aax(sFGUID, true);
            if (this.ord == null) {
                nhv.aav(5, "SFTeleportSkill", "doPerform() Could not lock item " + String.valueOf(sFGUID));
                this.ius();
                return;
            }
            afx afx2 = this.xjm.adi(1248);
            if (afx2 == null) {
                nhv.aav(5, "SFTeleportSkill", "doPerform() Usage Count attribute was not found.");
                this.ius();
                return;
            }
            this.xjo = afx2.aop();
            if (ResourceTree.adz(this.xjm.getResourceType(), SFResourceConstants.urt)) {
                double d;
                double d2 = this.rcs.isy().bes().azb();
                double d3 = d2 - (d = this.MessageDelegator.fcs().TotalTime);
                if (d3 > 0.0) {
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Runebook Sickness! You cannot use your Runebook for " + SFGameTime.getFormattedTimeRemainingFromSecondsPretty(d3)));
                    this.ius();
                    return;
                }
                this.xjn = this.xjm;
                afx afx3 = this.xjn.adi(1248);
                if (afx3 == null) {
                    nhv.aav(5, "SFTeleportSkill", "doPerform() Rune Book usage count not found");
                    this.ius();
                    return;
                }
                if (afx3.aop() < 1) {
                    nhv.aav(5, "SFTeleportSkill", "doPerfrom() Rune Book usage count too low to use");
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_CANNOT_USE_RUNE_BOOK_WITHOUT_CHARGES);
                    this.ius();
                    return;
                }
                this.xjp = afx3.aop();
                --this.xjp;
                mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
                mhu2.afs = this.GUID;
                mhu2.ajnu = false;
                mhu2.bkqx = 0;
                mhu2.agbk = this.rcs.isy().gdz().gav();
                mhu2.SphereRadius = 5.0f;
                mhu2.nkn = false;
                mhu2.bkta = 0;
                mhu2.bktb = false;
                this.MessageDelegator.aaa(mhu2);
            } else {
                --this.xjo;
            }
            agj agj2 = (agj)this.xjm.acx(9648);
            if (agj2 == null) {
                nhv.aav(5, "SFTeleportSkill", "doPerform() Could not find attribute 'Teleport Rune Position'");
                this.ius();
                return;
            }
            this.Position = agj2.aqe();
            if (this.Position.equals(SFVector3.ZERO)) {
                nhv.aav(5, "SFTeleportSkill", "doPerform() attribute 'Teleport Rune Position' has invalid SFVector3 position.");
                this.ius();
                return;
            }
            if (this.xjn != null) {
                agj agj3 = new agj();
                agj3.setType(9648);
                agj3.aat(SFVector3.ZERO);
                eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, this.xjn.getGUID());
                eof2.gqd = agj2;
                this.MessageDelegator.abd(eof2);
                String string = SFDarkfallConfig.ajj(this.Position);
                this.xjt = SFDarkfallConfig.ajk(this.Position);
                maz[] mazArray = new maz[]{new maz()};
                mazArray[0].chy(5);
                mazArray[0].ahm(SFGUID.DUMMY_GUID);
                mazArray[0].bll(string);
                mazArray[0].blk("glyph_data");
                gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
                gbl2.airq = mazArray;
                this.MessageDelegator.abd(gbl2);
            }
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            int n;
            Object object;
            assert (this.xjm != null);
            assert (this.ord != null);
            if (this.xjn != null && !this.xjq) {
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You must be near a Rune Glyph to use your Runebook."));
                this.ius();
                return;
            }
            if (!this.ioc()) {
                cdx cdx3 = (cdx)this.rcs.isy().hag().fgb();
                cdx3.fmj().aaa(this.xjm.getGUID(), this.ord);
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new nly(this.ios()));
                this.ius();
                return;
            }
            cdx cdx4 = (cdx)this.rcs.isy().hag().fgb();
            if (this.Position.equals(SFVector3.ZERO)) {
                nhv.aav(5, "SFTeleportSkill", "doPerform() Position is [0,0,0]");
                this.ius();
                return;
            }
            String string = SFDarkfallConfig.ajj(this.Position);
            if (SFDarkfallConstants.ayl(string) && !nju.clmy) {
                object = this.rcs.isy().bes();
                boolean bl = object != null && "Dawnshore".equals(((aiq)object).ayl().bvv()) && !((aiq)object).ayo().bug().contains(21039);
                int n2 = n = object != null && ((aiq)object).azx() != null && ((aiq)object).azx().isGM() ? 1 : 0;
                if (!bl && n == 0) {
                    cdx4.fmj().aaa(this.xjm.getGUID(), this.ord);
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_TELEPORTING);
                    this.ius();
                    return;
                }
            }
            if (this.xjo == 0) {
                if (this.xjm.getResourceType() == SFResourceConstants.vaj) {
                    cdx4.abh(this.xjm);
                }
            } else {
                object = new afx();
                ((afm)object).setType(1248);
                ((afx)object).aet(this.xjo);
                eof eof3 = (eof)this.MessageDelegator.aap(10757, this.GUID, this.xjm.getGUID());
                eof3.gqd = object;
                this.MessageDelegator.abd(eof3);
            }
            if (this.xjn != null) {
                afx afx4;
                object = this.rcs.isy().bes().azy();
                if (object == null) {
                    this.ius();
                    return;
                }
                if (!((cff)object).bda(this.xjr)) {
                    this.ius();
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You did not have enough gold to use this Rune Glyph!"));
                    return;
                }
                if (this.xjs != null) {
                    fip fip2 = (fip)this.MessageDelegator.aap(24069, this.getGUID(), this.xjs);
                    fip2.afnn = 6;
                    fip2.ahml = 1;
                    fip2.ahmk = this.xjr;
                    fip2.ahmm = this.xjt;
                    this.MessageDelegator.abd(fip2);
                }
                n = (afx4 = this.xjn.adi(1248)) != null ? afx4.aop() - 1 : this.xjp;
                afx afx5 = new afx();
                afx5.setType(1248);
                afx5.aet(n);
                eof eof4 = (eof)this.MessageDelegator.aap(10757, this.GUID, this.xjn.getGUID());
                eof4.gqd = afx5;
                this.MessageDelegator.abd(eof4);
            }
            object = this.rcs.isy().has().getGUID();
            this.bbn((SFGUID)object);
            if (this.xjn != null) {
                this.rcs.isy().bes().awo();
            }
            this.iui();
            this.iuk();
            SFGUID sFGUID = this.rcs.isy().gdz().getGUID();
            SFVector3 sFVector3 = this.rcs.isy().gdz().gav();
            this.aab(sFGUID, sFVector3);
        }
    }

    @Override
    public void imm() {
        super.imm();
        if (this.xjm != null) {
            assert (this.ord != null);
            this.rcs.isy().hag().fgb().fmj().aaa(this.xjm.getGUID(), this.ord);
        }
        this.xjm = null;
        this.xjn = null;
        this.ord = null;
        this.Position = null;
        this.xjq = false;
    }

    private void aab(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfb;
        gsk2.TargetObjectGUID = sFGUID;
        gsk2.TargetPosition = sFVector3;
        this.MessageDelegator.abd(gsk2);
    }

    private void bbn(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.Position != null);
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, sFGUID);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = this.Position;
        this.MessageDelegator.abd(gxm2);
    }
}

