// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dki
extends SFDurationSkillServer {
    private cdi xiu = null;
    private ngg ord = null;
    private boolean xiv = false;
    private boolean xia = false;
    private SFPhysicalObject xiw = null;
    private boolean xix = false;
    private cdx ohm;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 28674: {
                this.aaa((gbm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gbm gbm2) {
        mba[] mbaArray = gbm2.airr;
        if (mbaArray.length > 0) {
            mba mba2 = mbaArray[0];
            if (mba2.kph() == 0) {
                mcb mcb2 = (mcb)mba2.qrv();
                afx afx2 = null;
                afw afw2 = null;
                for (afm afm2 : mcb2.ahwf) {
                    if (afm2.getType() == 9874) {
                        afx2 = (afx)afm2;
                        continue;
                    }
                    if (afm2.getType() != 9840) continue;
                    afw2 = (afw)afm2;
                }
                if (afx2 != null && afw2 != null && afw2.aoo() != null) {
                    SFGUID sFGUID = this.rcs.isy().bes().auz();
                    if (afx2.aop() == SFGlyphRule.CLAN_ONLY.ordinal() && !afw2.aoo().equals(sFGUID)) {
                        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You cannot mark this Rune Glyph, the owning clan forbids it."));
                        this.ius();
                        return;
                    }
                }
                this.iwq();
            } else {
                this.iwq();
            }
        }
    }

    private void iwq() {
        if (!this.ohm.aaa(this.xiu.getGUID(), this.ord, 1)) {
            this.ius();
            return;
        }
        if (this.ohm.adh(this.vul.TargetPosition)) {
            this.iui();
            this.iuk();
            this.inh();
        } else {
            this.ius();
        }
    }

    @Override
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.xiv) {
            this.xia = true;
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            Object[] objectArray;
            Object object;
            if (this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).hgr().ijy()) {
                this.ius();
                return;
            }
            css css2 = this.rcs.isy();
            if (css2 == null) {
                this.ius();
                return;
            }
            this.ohm = (cdx)this.rcs.isy().hag().fgb();
            if (this.vul.TargetResourceType == SFResourceConstants.ury && this.ohm.fph() == null) {
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You must have a runebook attached to create entry."));
                this.ius();
                return;
            }
            if (this.vul.TargetObjectGUID == null) {
                for (int i = 0; i < this.vui.length; ++i) {
                    if (!(this.vui[i] instanceof aym) || ((aym)(object = (aym)this.vui[i])).cgi() == null || (objectArray = ((aym)object).cgi().fqw()) == null) continue;
                    for (int j = 0; j < objectArray.length; ++j) {
                        if (objectArray[j].ResourceType != ((aym)object).cgd()) continue;
                        this.vul.TargetObjectGUID = objectArray[j].GUID;
                        break;
                    }
                    if (this.vul.TargetObjectGUID != null) break;
                }
            }
            assert (!this.vwm);
            assert (this.vul.TargetObjectGUID != null);
            assert (this.vum == null);
            SFGUID sFGUID = this.vul.TargetObjectGUID;
            if (this.rcs.isy() != null && this.rcs.isy().gdz() != null) {
                object = this.rcs.isy().gdz().gaw();
                float f = ((SFVector3)object).y;
                if (f < -1000.0f) {
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_CANT_BIND_IN_DUNGEONS);
                    this.ius();
                    return;
                }
            }
            this.xiu = this.ohm.ase(sFGUID);
            if (this.xiu == null) {
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ON_SCREEN_LARGE, new nly("Could not find an empty rune to mark this location!"));
                this.ius();
                return;
            }
            this.ord = this.ohm.fmj().aax(sFGUID, true);
            if (this.ord == null) {
                this.ius();
                return;
            }
            if (this.vul.TargetPosition != null) {
                if (this.ohm.fph() == null) {
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You must have a runebook attached to create entry."));
                    this.ius();
                    return;
                }
                object = SFDarkfallConfig.ajj(this.vul.TargetPosition);
                objectArray = new maz[]{new maz()};
                ((maz)objectArray[0]).chy(5);
                ((maz)objectArray[0]).ahm(SFGUID.DUMMY_GUID);
                ((maz)objectArray[0]).bll((String)object);
                ((maz)objectArray[0]).blk("glyph_data");
                gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
                gbl2.airq = objectArray;
                this.MessageDelegator.abd(gbl2);
            }
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            assert (this.xiu != null);
            assert (this.ord != null);
            assert (this.xiw == null);
            if (!this.ioc()) {
                cdx cdx2 = (cdx)this.rcs.isy().hag().fgb();
                cdx2.fmj().aaa(this.xiu.getGUID(), this.ord);
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new nly(this.ios()));
                this.ius();
                return;
            }
            cdx cdx3 = (cdx)this.rcs.isy().hag().fgb();
            boolean bl = this.xiu.getResourceType() == SFResourceConstants.vaj ? cdx3.abh(this.xiu) : cdx3.aaa(this.xiu.getGUID(), this.ord, 1);
            if (!bl) {
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new nly(this.ios()));
                this.ius();
                return;
            }
            if (this.vul.TargetPosition == null) {
                this.iwr();
                this.xiv = true;
            } else {
                if (cdx3.fph() == null) {
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You must have a runebook attached to create entry."));
                    this.ius();
                    return;
                }
                if (cdx3.adh(this.vul.TargetPosition)) {
                    this.iui();
                    this.iuk();
                } else {
                    this.ius();
                }
            }
        }
    }

    @Override
    public void imm() {
        super.imm();
        if (this.xiu != null) {
            assert (this.ord != null);
            this.rcs.isy().hag().fgb().fmj().aaa(this.xiu.getGUID(), this.ord);
        }
        this.xiu = null;
        this.ord = null;
        this.xiv = false;
        this.xia = false;
        this.xiw = null;
    }

    private cdi aac(SFPhysicalObject sFPhysicalObject) {
        njb njb2 = (njb)ResourceTree.dxj(sFPhysicalObject.getResourceType());
        assert (njb2 != null);
        afm afm2 = sFPhysicalObject.gvx().acx(1104);
        if (afm2 == null) {
            return null;
        }
        cdi cdi2 = new cdi();
        cdi2.ath(sFPhysicalObject.getGUID());
        cdi2.aai(sFPhysicalObject.getResourceType());
        cdi2.akx(sFPhysicalObject.gvv());
        cdi2.aac(njb2.fnn());
        cdi2.aag(afm2.ank());
        return cdi2;
    }

    private void aaa(gny gny2) {
        agi agi2;
        if (gny2.nhn != this.hjo) {
            return;
        }
        assert (this.xiv);
        this.xiv = false;
        if (gny2.ajmn == null) {
            this.ius();
            return;
        }
        this.xiw = gny2.ajmn;
        this.MessageDelegator.aaa(this.xiw);
        agj agj2 = (agj)this.xiw.gvz().acx(9648);
        if (agj2 == null) {
            this.ius();
            return;
        }
        SFVector3 sFVector3 = this.rcs.isy().gdz().gav();
        assert (sFVector3 != null);
        sFVector3.add(new SFVector3(0.0f, 0.5f, 0.0f));
        agj2.aat(sFVector3);
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        if (ngk2 == null) {
            this.ius();
            return;
        }
        String string = SFDarkfallConfig.aag(ngk2);
        if (string == null) {
            this.ius();
            return;
        }
        String string2 = (String)SFGamelogicInfo.sdw().get(string.toLowerCase());
        if (string2 == null) {
            string2 = "Unknown Tile";
        }
        if ((agi2 = (agi)this.xiw.gvz().acx(9632)) == null) {
            this.ius();
            return;
        }
        agi2.ach(string2);
        afx afx2 = this.xiw.gvz().adi(1248);
        if (afx2 == null) {
            this.ius();
            return;
        }
        afx2.aet(1);
        cdi cdi2 = this.aac(this.xiw);
        ((cec)this.rcs.isy().hag().fgb()).abg(cdi2);
        this.iui();
        this.iuk();
        if (this.xia) {
            this.inh();
        }
    }

    private void iwr() {
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.nhn = this.hjo;
        gnx2.ResourceType = SFResourceConstants.vaj;
        gnx2.aino = 1;
        gnx2.dpj = this.GUID.getOSGUID();
        gnx2.gjm = 1;
        this.MessageDelegator.abd(gnx2);
    }
}

