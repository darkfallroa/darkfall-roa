// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public abstract class diz {
    private final Map xco = ner.rzk();
    private final Map xcp = ner.rzk();
    private final Map xcq = ner.rzk();
    private final List xcr = ner.dwb(2);
    protected final List xcs = ner.dwb(2);
    private List wxq = ner.rzj();
    protected final css xct;
    private nhe xcu = null;
    private nhe xcv = null;
    private div xcw = null;
    private djl xcx = null;
    private int ohn = 1;
    private float xcy = 0.0f;
    private float xcz = 0.0f;
    private float xda = 0.0f;
    private float xdb = 0.0f;
    private float clqk = 0.0f;
    private nfo xdc = new nfo();
    private djb xdd;
    private boolean xde = false;
    private SFGameTime shc;
    private Map xdf = ner.rzk();
    private boolean xdg = false;
    protected static SFListItemTree kps = SFGamelogicInfo.sbz();
    private static final float xdh = 0.5f;
    public SFActiveSkill xdi = null;
    djc xdj = null;
    private SFListItemTree xdk = SFGamelogicInfo.sbz();

    private double isx() {
        return 25.0;
    }

    public diz(css css2) {
        this.xct = css2;
    }

    public final css isy() {
        return this.xct;
    }

    public final cuu isz() {
        assert (this.xct instanceof cuu);
        return (cuu)this.xct;
    }

    public final djl ita() {
        return this.xcx;
    }

    public final float itb() {
        return this.xcz;
    }

    public final float itc() {
        return this.xdb;
    }

    public final float whf() {
        return this.clqk;
    }

    public final boolean itd() {
        int n = this.xcr.size();
        for (int i = 0; i < n; ++i) {
            dii dii2 = (dii)this.xcr.get(i);
            if (SFSkillConstants.bwz(dii2.xap) || dii2.xap == SFSkillConstants.vya || dii2.xap == SFSkillConstants.vyd) continue;
            return false;
        }
        return true;
    }

    public abstract boolean ano();

    public void ite() {
        assert (this.xct.getGUID() != null);
        this.xcx = new djl(this);
        int n = this.xct.getResourceType();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        boolean bl = sFListItemTree.adz(n, SFResourceConstants.ucn);
        boolean bl2 = sFListItemTree.adz(n, SFResourceConstants.ucs);
        if (!bl && !bl2) {
            return;
        }
        njb njb2 = (njb)sFListItemTree.dxj(n);
        String string = SFResourceConstants.bsc(n);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            return;
        }
        this.xda = this.aae(map2, "AttachPoint Character Chest Center");
        this.xdb = this.aae(map2, "AttachPoint Character Eye Center");
        this.clqk = this.aaa(map2, "AttachPoint Character Camera Center", this.xdb);
        if (sFListItemTree.adz(n, SFResourceConstants.ucs)) {
            this.xcy = this.aae(map2, "AttachPoint Character Crouch Chest Center");
            this.xcz = this.aae(map2, "AttachPoint Character Crouch Eye Center");
        }
    }

    private float aae(Map map2, String string) {
        assert (map2 != null);
        assert (string != null);
        afk afk2 = (afk)map2.get(string);
        if (afk2 == null) {
            return 1.5f;
        }
        float f = afk2.amy().y;
        if (f <= 0.0f || f >= 10.0f) {
            return 1.5f;
        }
        return f;
    }

    private float aaa(Map map2, String string, float f) {
        assert (map2 != null);
        assert (string != null);
        afk afk2 = (afk)map2.get(string);
        if (afk2 == null) {
            return f;
        }
        float f2 = afk2.amy().y;
        if (f2 <= 0.0f || f2 >= 10.0f) {
            return f;
        }
        return f2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void aaa(dhf dhf2, boolean bl) {
        if (dhf2 == null) {
            nhv.aav(5, "SFSkillManager", "addSkill() Skill is null.");
            return;
        }
        if (dhf2.aod() <= 0) {
            nhv.aav(5, "SFSkillManager", "addSkill() Skill has invalid skilltype.");
            return;
        }
        Integer n = new Integer(dhf2.aod());
        if (this.xcp.containsKey(n)) {
            Integer n2 = (Integer)this.xcp.get(n);
            this.xcp.put(n, new Integer(n2 + 1));
            if (this.xct != null && !this.xct.gvu()) {
                // empty if block
            }
        } else {
            Object object;
            dhf2.aaa(this, bl);
            if (dhf2 instanceof SFActiveSkill && (object = this.bzs(dhf2.aod())) != null) {
                ((SFActiveSkill)dhf2).aaa((axn[])object);
            }
            if (this.ano() && dhf2 instanceof djy) {
                object = (djy)dhf2;
                djq[] djqArray = ((djy)object).ivj();
                int n3 = djqArray.length;
                for (int i = 0; i < n3; ++i) {
                    djqArray[i].aaa(this, bl);
                }
            }
            this.xco.put(n, dhf2);
            this.xcp.put(n, 1);
            if (!this.ano() && this.xct.isInitialized()) {
                this.aey(dhf2);
            }
            if (this.xct instanceof cux && bzt.azr(dhf2.aod()) > 1.0f) {
                object = (cux)this.xct;
                ((cux)object).hgq().aac(dhf2);
            }
        }
        this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    public final boolean bzh(int n) {
        if (n <= 0) {
            return false;
        }
        return this.xco.containsKey(n);
    }

    public final boolean bax(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.bbb(sFGUID) != null;
    }

    public final SFActiveSkill bzi(int n) {
        dhf dhf2 = this.bzj(n);
        if (dhf2 == null) {
            return null;
        }
        if (dhf2 instanceof SFActiveSkill) {
            return (SFActiveSkill)dhf2;
        }
        return null;
    }

    public final SFActiveSkill bay(SFGUID sFGUID) {
        dhf dhf2 = this.bbb(sFGUID);
        if (dhf2 == null) {
            return null;
        }
        if (dhf2 instanceof SFActiveSkill) {
            return (SFActiveSkill)dhf2;
        }
        return null;
    }

    public final djy baz(SFGUID sFGUID) {
        for (dhf dhf2 : this.xco.values()) {
            if (!dhf2.bav(sFGUID)) continue;
            return (djy)dhf2;
        }
        return null;
    }

    public final SFGUID bba(SFGUID sFGUID) {
        for (dhf dhf2 : this.xco.values()) {
            if (!dhf2.bav(sFGUID)) continue;
            return dhf2.getGUID();
        }
        return null;
    }

    public final dhf bzj(int n) {
        return (dhf)this.xco.get(n);
    }

    public final dhf bbb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (dhf dhf2 : this.xco.values()) {
            if (!dhf2.getGUID().equals(sFGUID)) continue;
            return dhf2;
        }
        return null;
    }

    public final Map itf() {
        return this.xco;
    }

    public final dhf bzk(int n) {
        if (n <= 0) {
            return null;
        }
        if (!this.xco.containsKey(n)) {
            return null;
        }
        Integer n2 = new Integer(n);
        Integer n3 = (Integer)this.xcp.get(n2);
        assert (n3 != null) : "No RefCount mapped to Skill '" + kps.dww(n) + "'";
        if (n3 > 1) {
            this.xcp.put(n2, new Integer(n3 - 1));
            return null;
        }
        dhf dhf2 = (dhf)this.xco.remove(n2);
        assert (dhf2 != null) : "No skill mapped to skilltype " + n;
        this.xcp.remove(n2);
        this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        if (this.xct != null) {
            // empty if block
        }
        return dhf2;
    }

    protected void aey(dhf dhf2) {
    }

    public final int itg() {
        int n = this.ohn++;
        if (this.ohn > 1000000) {
            this.ohn = 1;
        }
        return n;
    }

    public final void aaa(grb grb2) {
        Object object;
        if (grb2.SkillType <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() SkillType is invalid.");
            return;
        }
        if (this.ano() && grb2.hjo <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() SessionID is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.bzi(grb2.SkillType);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() Skill '" + kps.dww(grb2.SkillType) + "' was not found.");
            return;
        }
        if (this.ano() && sFActiveSkill.ciu() != grb2.hjo) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() Mismatching sessionIDs found for " + String.valueOf(sFActiveSkill));
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() Skill.SessionID=" + sFActiveSkill.ciu());
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() Message.SessionID=" + grb2.hjo);
            return;
        }
        if (grb2.SkillType == SFSkillConstants.vyp) {
            object = null;
            object = this.ano() ? ((SFDurationSkillServer)sFActiveSkill).iur() : ((SFDurationSkillClient)sFActiveSkill).irh();
            int n = ((dmo[])object).length;
            for (int i = 0; i < n; ++i) {
                if (!(object[i] instanceof dmt)) continue;
                dmt dmt2 = (dmt)object[i];
                if (dmt2.izo()) {
                    return;
                }
                dmt2.izp();
            }
        } else {
            nhv.aav(5, "SFSkillManager", "handleSkillNotificationMessage() Notification for invalid skill provided: '" + sFActiveSkill.ioq() + "'");
        }
        if (!this.ano()) {
            object = (djd)this;
            grb2.aal(this.xct.getGUID());
            grb2.bfa(((djd)object).itt());
            grb2.hjo = sFActiveSkill.ciu();
            this.xct.getMessageDelegator().abd(grb2);
        }
    }

    public final void aaa(gra gra2) {
        if (gra2.SkillType <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() SkillType is invalid.");
            return;
        }
        if (gra2.hjo <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() SessionID is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.bzi(gra2.SkillType);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() Skill '" + kps.dww(gra2.SkillType) + "' was not found.");
            return;
        }
        if (!sFActiveSkill.iml()) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() " + sFActiveSkill.fdv() + " is not running.");
            return;
        }
        if (sFActiveSkill.ciu() != gra2.hjo) {
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() Mismatching sessionIDs found for " + String.valueOf(sFActiveSkill));
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() Skill.SessionID=" + sFActiveSkill.ciu());
            nhv.aav(5, "SFSkillManager", "handleSkillNotStartedMessage() Message.SessionID=" + gra2.hjo);
            return;
        }
        if (this.xct.dpd() || kps.adz(gra2.SkillType, SFSkillConstants.wap)) {
            sFActiveSkill.inc();
        } else {
            sFActiveSkill.xfx();
        }
    }

    public final void aaa(dyh dyh2, grh grh2, boolean bl) {
        if (bl && this.xdf.containsKey(dyh2.aod())) {
            return;
        }
        int n = dyh2.aod();
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "activateSkillProc() skillType is invalid");
            return;
        }
        dhj dhj2 = new dhj(true);
        dhf dhf2 = dhj2.bxw(n);
        if (dhf2 == null) {
            nhv.aav(5, "SFSkillManager", "activateSkillProc() skill creation for skill " + n + " failed.");
            return;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav(5, "SFSkillManager", "activateSkillProc() Weapon procs can only be active skills!!");
            return;
        }
        SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
        sFActiveSkill.setGUID(this.isy().getMessageDelegator().kbu());
        sFActiveSkill.aku(SFSkillConstants.bxu(dyh2.aoe()));
        sFActiveSkill.aaa(this, false);
        sFActiveSkill.aqp(true);
        axn[] axnArray = this.bzs(sFActiveSkill.aod());
        if (axnArray != null) {
            sFActiveSkill.aaa(axnArray);
        }
        if (this.ano() && sFActiveSkill instanceof djy) {
            djq[] djqArray;
            djy djy2 = (djy)sFActiveSkill;
            for (djq djq2 : djqArray = djy2.ivj()) {
                djq2.aaa(this, false);
            }
        }
        this.isy().getMessageDelegator().aaa(sFActiveSkill);
        boolean bl2 = this.aaa(sFActiveSkill, grh2);
        if (bl && bl2) {
            this.xdf.put(dyh2.aod(), this.shc.TotalTime + this.isx());
        }
    }

    public final void aaf(grh grh2) {
        aiq aiq2;
        if (grh2.SkillType <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillStartMessage() SkillType is invalid.");
            return;
        }
        if (this.ano() && grh2.hjo <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillStartMessage() SessionID is invalid.");
            return;
        }
        if (this.ano() && !this.xct.dpd()) {
            aiq2 = this.xct.bes();
            if (aiq2 != null) {
                aiq2.agx(grh2.ajru);
            }
            if (aiq2 != null && aiq2.bas() && !akt.aic(grh2.SkillType)) {
                SFGUID sFGUID = ((djf)this).ity();
                SFGUID sFGUID2 = net.aal(net.bpdb, sFGUID.getNodeID(), this.xct.getGUID().getObjectSpaceGUID());
                euj euj2 = (euj)this.xct.getMessageDelegator().aap(2305, this.xct.getGUID(), sFGUID2);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_USE_SKILL);
                euj2.agbe = new nlg[]{new nmc(kps.dww(grh2.SkillType))};
                this.xct.getMessageDelegator().abd(euj2);
                gra gra2 = (gra)this.xct.getMessageDelegator().aap(4628, this.xct.getGUID(), sFGUID);
                gra2.SkillType = grh2.SkillType;
                gra2.hjo = grh2.hjo;
                this.xct.getMessageDelegator().abd(gra2);
                return;
            }
            if (aiq2 != null && aiq2.bas() && grh2.SkillType == SFSkillConstants.wea && SFResourceConstants.but(grh2.TargetResourceType)) {
                SFGUID sFGUID = ((djf)this).ity();
                SFGUID sFGUID3 = net.aal(net.bpdb, sFGUID.getNodeID(), this.xct.getGUID().getObjectSpaceGUID());
                euj euj3 = (euj)this.xct.getMessageDelegator().aap(2305, this.xct.getGUID(), sFGUID3);
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_REPAIR_CLAN_STRUCTURES);
                euj3.agbe = null;
                this.xct.getMessageDelegator().abd(euj3);
                gra gra3 = (gra)this.xct.getMessageDelegator().aap(4628, this.xct.getGUID(), sFGUID);
                gra3.SkillType = grh2.SkillType;
                gra3.hjo = grh2.hjo;
                this.xct.getMessageDelegator().abd(gra3);
                return;
            }
        }
        if (this.ano() && !this.xct.dpd() && qta.fcm(grh2.SkillType) && (aiq2 = this.xct.bes()) != null && aiq2.vin() != null && !aiq2.vin().eub(grh2.SkillType)) {
            aiq2.vin().etu(grh2.SkillType);
            gra gra4 = (gra)this.xct.getMessageDelegator().aap(4628, this.xct.getGUID(), ((djf)this).ity());
            gra4.SkillType = grh2.SkillType;
            gra4.hjo = grh2.hjo;
            this.xct.getMessageDelegator().abd(gra4);
            return;
        }
        boolean bl = this.aaa(grh2.SkillType, grh2);
        if (bl && grh2.SkillType == SFSkillConstants.vyd) {
            ActionObservers$EVENT.UNSHEATHE.triggerEvent();
        }
        if (this.ano() && !bl) {
            SFGUID sFGUID = ((djf)this).ity();
            gra gra5 = (gra)this.xct.getMessageDelegator().aap(4628, this.xct.getGUID(), sFGUID);
            gra5.SkillType = grh2.SkillType;
            gra5.hjo = grh2.hjo;
            this.xct.getMessageDelegator().abd(gra5);
        }
    }

    private float aaa(cuv cuv2, int n) {
        float f = SFResourceConstants.adw(n, 9856);
        if (f == 0.0f) {
            nhv.aav(5, "SFSkillManger", "computeNourishmentDuration() NourishmentDuration is invalid for '" + SFGamelogicInfo.sby().dww(n) + "'");
            f = 1.0f;
        }
        float f2 = f;
        float f3 = cuv2.had().bzx(SFSkillConstants.wga);
        float f4 = 100.0f;
        if (!SFResourceConstants.btb(n) && f3 > 0.0f) {
            f2 += f * (0.1f + 0.4f * (f3 / 100.0f));
        }
        return f2;
    }

    public final void aab(gri gri2) {
        if (gri2.SkillType <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() SkillType is invalid.");
            return;
        }
        if (gri2.hjo <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() SessionID is invalid.");
            return;
        }
        if (gri2.ajrx < 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() SkillState is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.bzi(gri2.SkillType);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() Skill '" + kps.dww(gri2.SkillType) + "' was not found.");
            return;
        }
        if (!sFActiveSkill.inb()) {
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() " + sFActiveSkill.fdv() + " can't handle message.");
            return;
        }
        if (sFActiveSkill.ciu() != gri2.hjo) {
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() Mismatching sessionIDs found for " + String.valueOf(sFActiveSkill));
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() Skill.SessionID=" + sFActiveSkill.ciu());
            nhv.aav(5, "SFSkillManager", "handleSkillStateChangeMessage() Message.SessionID=" + gri2.hjo);
            return;
        }
        sFActiveSkill.aaa(gri2);
    }

    public final void aab(grj grj2) {
        if (grj2.SkillType <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillStopMessage() SkillType is invalid.");
            return;
        }
        this.aaa(grj2.SkillType, grj2);
    }

    public final void aac(grl grl2) {
        int n = grl2.SkillType;
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillUpdateMessage() SkillType is invalid.");
            return;
        }
        if (this.ano() && grl2.hjo <= 0) {
            nhv.aav(5, "SFSkillManager", "handleSkillUpdateMessage() SessionID is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.bzi(n);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManager", "handleSkillUpdateMessage() Skill '" + kps.dww(n) + "' was not found.");
            return;
        }
        if (!sFActiveSkill.isEnabled()) {
            return;
        }
        if (!sFActiveSkill.ina()) {
            return;
        }
        if (this.ano() && sFActiveSkill.ciu() != grl2.hjo) {
            nhv.aav(5, "SFSkillManager", "handleSkillUpdateMessage() Mismatching sessionIDs found for " + String.valueOf(sFActiveSkill));
            nhv.aav(5, "SFSkillManager", "handleSkillUpdateMessage() Skill.SessionID=" + sFActiveSkill.ciu());
            nhv.aav(5, "SFSkillManager", "handleSkillUpdateMessage() Message.SessionID=" + grl2.hjo);
            return;
        }
        sFActiveSkill.aaa(grl2);
    }

    public final boolean bzl(int n) {
        SFActiveSkill sFActiveSkill = this.bzi(n);
        if (sFActiveSkill == null) {
            return false;
        }
        return sFActiveSkill.iml();
    }

    public final void aaa(String string, boolean bl, axn axn2) {
        assert (string != null);
        assert (axn2 != null);
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = axn2.cen();
        if (sFChatConstants$ChatNotificationType == null) {
            return;
        }
        if (this.xct.dpd()) {
            return;
        }
        if (axn2.cem().aod() == SFSkillConstants.vxz && bl) {
            this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_READ_NOT_STARTED, new nly(string));
            return;
        }
        if (axn2.cem().aod() == SFSkillConstants.wig) {
            if (axn2 instanceof axc) {
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_NO_NEED_TO_PRAY, new nlg[0]);
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_NO_NEED_TO_PRAY, new nlg[0]);
                return;
            }
            if (axn2 instanceof ayp) {
                nls nls2 = new nls(((ayp)axn2).byd());
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_NOT_ENOUGH_GOLD, new nlg[0]);
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_NOT_ENOUGH_GOLD, nls2);
                return;
            }
            if (axn2 instanceof azf) {
                nmc nmc2 = new nmc(axn2.ceo()[0].fjh());
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_WAIT, new nlg[0]);
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_WAIT, nmc2);
                return;
            }
            if (axn2 instanceof azc) {
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_UNSUCCESSFULL, new nlg[0]);
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_UNSUCCESSFULL, new nlg[0]);
                return;
            }
            if (axn2 instanceof axk) {
                axk axk2 = (axk)axn2;
                nly nly2 = axk2.cdu() != null ? new nly(axk2.cdu()) : new nly("");
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_ATTRIBUTE_LOW, new nlg[0]);
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_ATTRIBUTE_LOW, nly2);
                return;
            }
            if (axn2 instanceof ayg) {
                switch (((ayg)axn2).cfp()) {
                    case 4: 
                    case 5: {
                        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_STAND_STILL, new nlg[0]);
                        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_STAND_STILL, new nlg[0]);
                        break;
                    }
                    case 7: {
                        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_UNARMED, new nlg[0]);
                        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_UNARMED, new nlg[0]);
                    }
                }
                return;
            }
            return;
        }
        if (bl) {
            this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_NOT_STARTED, new nly(string));
        } else {
            this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_STOPPED, new nly(string));
        }
        this.aaw(sFChatConstants$ChatNotificationType, axn2.ceo());
    }

    public final void aal(SFActiveSkill sFActiveSkill) {
        if (this.xct.dpd()) {
            return;
        }
        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new nly(sFActiveSkill.ios()));
    }

    public final void ith() {
        nly nly2 = new nly("You cannot use this skill while in a hostile stance, Capital Recall");
        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, nly2);
    }

    public final void aam(SFActiveSkill sFActiveSkill) {
        if (this.xct.dpd()) {
            return;
        }
    }

    public boolean iti() {
        Collection collection = this.xco.values();
        for (dhf dhf2 : collection) {
            SFActiveSkill sFActiveSkill;
            if (!(dhf2 instanceof SFActiveSkill) || !(sFActiveSkill = (SFActiveSkill)dhf2).iml() || sFActiveSkill.iob()) continue;
            return false;
        }
        return true;
    }

    public final boolean aaa(SFActiveSkill sFActiveSkill, grh grh2) {
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManager", "startWeaponSkill() skill is null");
            return false;
        }
        this.xdi = sFActiveSkill;
        sFActiveSkill.aaa(grh2);
        return true;
    }

    public final boolean aaa(int n, grh grh2) {
        cgf cgf2;
        if (this.ano() && this.xct instanceof cux && (cgf2 = ((cux)this.xct).bes()) != null && ((aiq)cgf2).vyk().wka()) {
            return false;
        }
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "startSkill() SkillType is invalid.");
            return false;
        }
        if (rno.feb(n)) {
            return false;
        }
        if (this.ano() && grh2.hjo <= 0) {
            nhv.aav(5, "SFSkillManager", "startSkill() SessionID is invalid.");
            return false;
        }
        if (this.xct.gdz() == null) {
            nhv.aav(5, "SFSkillManager", "startSkill() MeshObject is null for skillowner.");
            return false;
        }
        if (!this.ano() && cfq.wwh()) {
            return false;
        }
        if (SFSkillConstants.bwv(n)) {
            this.isy().haw();
        }
        if ((cgf2 = this.bzi(n)) == null) {
            nhv.aav(5, "SFSkillManager", "startSkill() Skill '" + kps.dww(n) + "' was not found.");
            return false;
        }
        if (!((SFActiveSkill)cgf2).isEnabled()) {
            nhv.aav(5, "SFSkillManager", "startSkill() " + ((SFActiveSkill)cgf2).fdv() + " is disabled.");
            return false;
        }
        if (((dhf)cgf2).aod() == SFSkillConstants.vym && this.xct.hac()) {
            this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SPRAIN_EFFECT_PREVENTS_JUMPING, new nlg[0]);
            return false;
        }
        boolean bl = this.bzn(n);
        boolean bl2 = this.bzp(n);
        if (grh2 != null && SFGamelogicInfo.sby().adz(grh2.ajrv, SFResourceConstants.ukf)) {
            bl = false;
            bl2 = false;
        }
        if (((dhf)cgf2).aod() == SFSkillConstants.vxx && bl2 && !bl && !this.ito()) {
            bl2 = false;
        }
        if (bl || bl2) {
            cuv cuv2;
            if (((SFActiveSkill)cgf2).ilr().equals((Object)SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT)) {
                ((SFActiveSkill)cgf2).ine();
            }
            if (!this.xde && diz.bzm(n) && n == SFSkillConstants.wdz) {
                if (!bl2) {
                    int n2 = 0;
                    for (dii dii2 : this.xcr) {
                        if (dii2.xaq == SFSkillConstants$BlockingTypes.BLOCK_ONLY_ITSELF) continue;
                        n2 = dii2.xap;
                    }
                    SFActiveSkill sFActiveSkill = this.bzi(n2);
                    if (sFActiveSkill != null && sFActiveSkill.ilr().equals((Object)SFActiveSkill$SkillStates.POST_ATTACK) && !this.aer(n2, n)) {
                        if (this.xdd == null) {
                            this.xdd = new djb(this);
                        }
                        double d = this.shc.TotalTime;
                        this.xdd.SkillType = n;
                        this.xdd.xdp = grh2;
                        this.xdd.StartTime = d;
                        return false;
                    }
                }
                this.xdd = null;
            }
            if (((dhf)cgf2).aod() == SFSkillConstants.vxx) {
                float f = ((SFActiveSkill)cgf2).inv();
                int n3 = (int)f / 60;
                int n4 = (int)f % 60 + 1;
                nly nly2 = new nly(n3 + "m" + n4 + "s");
                if (n4 > 0) {
                    this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_CANNOT_EAT, nly2);
                }
            } else if (((dhf)cgf2).aod() == SFSkillConstants.vxw) {
                if (bl2) {
                    double d = this.bzq(((dhf)cgf2).aod());
                    double d2 = d - this.xct.getMessageDelegator().fcs().TotalTime;
                    nly nly3 = new nly(SFGameTime.getFormattedTimeRemainingFromSecondsPretty(d2));
                    this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_CANNOT_DRINK_WITH_TIME_LEFT, nly3);
                } else {
                    nly nly4 = new nly("");
                    this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_CANNOT_DRINK, nly4);
                }
            }
            if (!this.ano() && this.xct instanceof cuv && SFSkillConstants.bxr(((dhf)cgf2).aod()) && (cuv2 = (cuv)this.xct).hfx().hhe() != null && cuv2.hfx().hhe().aod() == ((dhf)cgf2).aod()) {
                cuv2.hfx().hhf();
            }
            return false;
        }
        if (!((SFActiveSkill)cgf2).imy()) {
            return false;
        }
        if (this.xct instanceof cuv) {
            cuv cuv3 = (cuv)this.xct;
            if (cuv3.hft() != null && cuv3.hft().aai((SFActiveSkill)cgf2)) {
                return false;
            }
            if (((dhf)cgf2).aod() == SFSkillConstants.vxx) {
                float f = this.aaa(cuv3, grh2.ajrv);
                ((SFActiveSkill)cgf2).akq(f * 0.5f);
            }
        }
        if (this.xdj != null) {
            this.xdj.aaf((SFActiveSkill)cgf2);
        }
        ((SFActiveSkill)cgf2).aab(grh2);
        return true;
    }

    public static boolean bzm(int n) {
        if (n == SFSkillConstants.wdz) {
            return true;
        }
        if (kps.adz(n, SFSkillConstants.wdl)) {
            return true;
        }
        return SFSkillConstants.bxr(n);
    }

    private boolean aer(int n, int n2) {
        if (n == n2) {
            return true;
        }
        SFActiveSkill sFActiveSkill = this.bzi(n);
        SFActiveSkill sFActiveSkill2 = this.bzi(n2);
        if (sFActiveSkill == null) {
            return false;
        }
        if (sFActiveSkill2 == null) {
            return false;
        }
        dno dno2 = (dno)sFActiveSkill.aae(SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART);
        dno dno3 = (dno)sFActiveSkill2.aae(SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART);
        if (dno2 == null) {
            return false;
        }
        if (dno3 == null) {
            return false;
        }
        if (dno2.xaw == null) {
            return false;
        }
        if (dno3.xaw == null) {
            return false;
        }
        if (dno3.xaw == SFSkillConstants$BlockingGroupTypes.BLOCK_ONLY_SELF) {
            return false;
        }
        return dno2.xaw == dno3.xaw;
    }

    public final void aaa(int n, grj grj2) {
        SFActiveSkill sFActiveSkill;
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "stopSkill(2) SkillType is invalid.");
            return;
        }
        if (grj2 != null) {
            if (this.ano() && grj2.hjo <= 0) {
                nhv.aav(5, "SFSkillManager", "stopSkill(2) SessionID is invalid.");
                return;
            }
            if (grj2.ajry && grj2.hjo <= 0) {
                nhv.aav(5, "SFSkillManager", "stopSkill(2) SessionID from server is invalid.");
                return;
            }
        }
        if (this.xdd != null && this.xdd.SkillType == n) {
            this.xdd.xdo = this.shc.TotalTime;
        }
        if ((sFActiveSkill = this.bzi(n)) == null) {
            nhv.aav(5, "SFSkillManager", "stopSkill(2) Skill '" + kps.dww(n) + "' was not found.");
            return;
        }
        if (!sFActiveSkill.iml()) {
            return;
        }
        if (grj2 == null || !grj2.ajry) {
            if (!sFActiveSkill.imz()) {
                return;
            }
            if (grj2 != null && (this.ano() || grj2.ajry) && sFActiveSkill.ciu() != grj2.hjo) {
                nhv.aav(5, "SFSkillManager", "stopSkill(2) Mismatching sessionIDs found for " + String.valueOf(sFActiveSkill));
                nhv.aav(5, "SFSkillManager", "stopSkill(2) Skill.SessionID=" + sFActiveSkill.ciu());
                nhv.aav(5, "SFSkillManager", "stopSkill(2) Message.SessionID=" + grj2.hjo);
                return;
            }
        }
        if (this.xdj != null) {
            this.xdj.aag(sFActiveSkill);
        }
        sFActiveSkill.aaa(grj2);
    }

    public final void bbc(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFSkillManager", "stopSkill(1) SkillGUID is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.bay(sFGUID);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManager", "stopSkill(1) Skill " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        if (sFActiveSkill.aod() == SFSkillConstants.wec || kps.adz(sFActiveSkill.aod(), SFSkillConstants.wdc)) {
            if (!sFActiveSkill.iml()) {
                nhv.aav(5, "SFSkillManager", "stopSkill(1) " + sFActiveSkill.fdv() + " is not running.");
                return;
            }
            ekm ekm2 = this.xct.getMessageDelegator();
            grk grk2 = (grk)ekm2.aap(4625, sFActiveSkill.getGUID(), sFActiveSkill.img().itt());
            grk2.SkillType = sFActiveSkill.aod();
            grk2.hjo = sFActiveSkill.ciu();
            grk2.ajsa = false;
            ekm2.abc(grk2);
            return;
        }
        if (!sFActiveSkill.imz()) {
            return;
        }
        if (this.xdj != null) {
            this.xdj.aag(sFActiveSkill);
        }
        sFActiveSkill.aaa((grj)null);
    }

    public final void itj() {
        for (dhf dhf2 : new ArrayList(this.xco.values())) {
            if (!(dhf2 instanceof SFActiveSkill) || SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdd)) continue;
            ((SFActiveSkill)dhf2).inc();
        }
    }

    public final void itk() {
        for (dhf dhf2 : new ArrayList(this.xco.values())) {
            if (!(dhf2 instanceof SFActiveSkill) || !SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdl)) continue;
            ((SFActiveSkill)dhf2).ind();
        }
    }

    public final void itl() {
        for (dhf dhf2 : new ArrayList(this.xco.values())) {
            if (!(dhf2 instanceof SFActiveSkill)) continue;
            ((SFActiveSkill)dhf2).inc();
        }
    }

    public final void xgl() {
        if (this.ano()) {
            return;
        }
        this.xdd = null;
        int n = 0;
        for (Object object : new ArrayList(this.xco.values())) {
            Object object2;
            if (!(object instanceof SFActiveSkill) || ((SFActiveSkill)(object2 = (SFActiveSkill)object)).ilr() == SFActiveSkill$SkillStates.IDLE) continue;
            SFActiveSkill$SkillStates sFActiveSkill$SkillStates = ((SFActiveSkill)object2).ilr();
            for (int i = 0; i < 3 && ((SFActiveSkill)object2).ilr() != SFActiveSkill$SkillStates.IDLE; ++i) {
                ((SFActiveSkill)object2).inc();
            }
            ++n;
        }
        int n2 = 0;
        for (Object object2 : new ArrayList(this.xcr)) {
            nhv.aav(4, "SFSkillManager", "resetSkillsAfterReconnect() [#478] removing orphaned session blocking " + String.valueOf(object2));
            this.aab(((dii)object2).xap, ((dii)object2).xaq);
            ++n2;
        }
        this.xdd = null;
        nhv.aav(2, "SFSkillManager", "resetSkillsAfterReconnect() [#478] " + n + " skill(s) stopped, " + n2 + " orphaned session blocking item(s) removed for " + String.valueOf(this.xct.getGUID()));
    }

    protected abstract SFGUID itm();

    public final void aaa(int n, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() SkillType is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingTypes == null) {
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() BlockingType is null.");
            return;
        }
        dii dii2 = new dii(n, sFSkillConstants$BlockingTypes);
        int n2 = this.aac(n, sFSkillConstants$BlockingTypes);
        if (n2 >= 0) {
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() Session blockingitem is already registered.");
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() Old: " + String.valueOf(this.xcr.get(n2)));
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() New: " + String.valueOf(dii2));
            return;
        }
        if (SFSkillConstants$BlockingTypes.canExistOnlyOne(sFSkillConstants$BlockingTypes) && (n2 = this.aab(sFSkillConstants$BlockingTypes)) >= 0) {
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() Session blockingitem is already registered.");
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() Old: " + String.valueOf(this.xcr.get(n2)));
            nhv.aav(5, "SFSkillManager", "registerSessionBlocking() New: " + String.valueOf(dii2));
            return;
        }
        if (!this.ano() && this.xct instanceof cuv && SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wap)) {
            cuv cuv2 = (cuv)this.xct;
            cuv2.aox(true);
        }
        this.xcr.add(dii2);
    }

    public final void aab(int n, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "unregisterSessionBlocking() SkillType is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingTypes == null) {
            nhv.aav(5, "SFSkillManager", "unregisterSessionBlocking() BlockingType is null.");
            return;
        }
        int n2 = this.aac(n, sFSkillConstants$BlockingTypes);
        if (n2 < 0) {
            nhv.aav(5, "SFSkillManager", "unregisterSessionBlocking() Could not find session blockingitem.");
            nhv.aav(5, "SFSkillManager", "unregisterSessionBlocking() '" + kps.dww(n) + "' " + String.valueOf((Object)sFSkillConstants$BlockingTypes));
            return;
        }
        dii dii2 = (dii)this.xcr.remove(n2);
        if (!this.ano() && this.xct instanceof cuv && SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wap)) {
            cuv cuv2 = (cuv)this.xct;
            cuv2.aox(false);
        }
        if (this.xdd != null && !this.xde) {
            double d = this.shc.TotalTime;
            double d2 = this.xdd.StartTime;
            float f = 0.6f;
            if (kps.adz(this.xdd.SkillType, SFSkillConstants.wap)) {
                f = 0.5f;
            }
            if (d - d2 <= (double)f) {
                this.xde = true;
                boolean bl = this.aaa(this.xdd.SkillType, this.xdd.xdp);
                if (bl && this.xdd.xdo > 0.0) {
                    this.aaa(this.xdd.SkillType, (grj)null);
                }
            }
            this.xde = false;
            this.xdd = null;
        }
        if (this.aaa(dii2)) {
            this.xdc.say();
        }
    }

    private boolean aaa(dii dii2) {
        if (SFSkillConstants.bwz(dii2.xap)) {
            return false;
        }
        if (dii2.xap == SFSkillConstants.vya) {
            return false;
        }
        return dii2.xap != SFSkillConstants.vyd;
    }

    public nfo itn() {
        return this.xdc;
    }

    protected final boolean bzn(int n) {
        if (this.xcr.isEmpty()) {
            return false;
        }
        if (n == SFSkillConstants.vyq || n == SFSkillConstants.wei || kps.adz(n, SFSkillConstants.wdc)) {
            return false;
        }
        int n2 = this.xcr.size();
        for (int i = 0; i < n2; ++i) {
            dii dii2 = (dii)this.xcr.get(i);
            if (!dii2.aaa(n, this)) continue;
            return true;
        }
        return false;
    }

    private int aab(SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        assert (sFSkillConstants$BlockingTypes != null);
        return this.aac(0, sFSkillConstants$BlockingTypes);
    }

    private int aac(int n, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        assert (sFSkillConstants$BlockingTypes != null);
        int n2 = this.xcr.size();
        for (int i = 0; i < n2; ++i) {
            dii dii2 = (dii)this.xcr.get(i);
            if (dii2.xaq != sFSkillConstants$BlockingTypes || n <= 0 || dii2.xap != n) continue;
            return i;
        }
        return -1;
    }

    public final void aaa(int n, double d, double d2, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() TimeStart is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() Timeout is invalid.");
            return;
        }
        if (d >= d2) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() TimeStart >= Timeout.");
            return;
        }
        if (n2 < 0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() BlockingGroupTypeOrdinal is invalid.");
            return;
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(n2);
        dil dil2 = new dil(n, d, d2, sFSkillConstants$BlockingGroupTypes);
        int n3 = this.aab(n, sFSkillConstants$BlockingGroupTypes);
        if (n3 >= 0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() Timed blockingitem is already registered.");
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() Old: " + String.valueOf(this.xcs.get(n3)));
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedGroup() New: " + String.valueOf(dil2));
            return;
        }
        this.xcs.add(dil2);
        this.aaa(dil2);
    }

    public final void aab(int n, double d, double d2, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() TimeStart is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() Timeout is invalid.");
            return;
        }
        if (d >= d2) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() TimeStart >= Timeout.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() BlockingSkillType is invalid.");
            return;
        }
        dim dim2 = new dim(n, d, d2, n2);
        int n3 = this.aev(n, n2);
        if (n3 >= 0) {
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() Timed blockingitem is already registered.");
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() Old: " + String.valueOf(this.xcs.get(n3)));
            nhv.aav(5, "SFSkillManager", "createBlockingItemTimedSingle() New: " + String.valueOf(dim2));
            return;
        }
        this.xcs.add(dim2);
        this.aaa(dim2);
    }

    public final void aaa(int n, double d, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, boolean bl) {
        Object object;
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "registerTimedGroupBlocking() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            nhv.aav(5, "SFSkillManager", "registerTimedGroupBlocking() TimerLength is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingGroupTypes == null) {
            nhv.aav(5, "SFSkillManager", "registerTimedGroupBlocking() BlockingGroupType is null.");
            return;
        }
        double d2 = this.xct.getMessageDelegator().fcs().TotalTime;
        double d3 = d2 + d;
        if (this.ano() && !this.xct.dpd() && (object = this.xct.bes()) != null) {
            double d4 = (double)((aiq)object).bax() / 1500.0;
            if (d4 < 0.0) {
                d4 = 0.0;
            }
            if (d4 > 0.12) {
                d4 = 0.12;
            }
            d3 -= d4;
        }
        object = new dil(n, d2, d3, sFSkillConstants$BlockingGroupTypes, bl);
        int n2 = this.aab(n, sFSkillConstants$BlockingGroupTypes);
        if (n2 >= 0) {
            dil dil2 = (dil)this.xcs.remove(n2);
            this.aab(dil2);
        }
        this.xcs.add(object);
        this.aaa((dik)object);
    }

    public final void aac(int n, double d, int n2) {
        Object object;
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "registerTimedSingleBlocking() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            nhv.aav(5, "SFSkillManager", "registerTimedSingleBlocking() TimerLength is invalid.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillManager", "registerTimedSingleBlocking() BlockingSkillType is invalid.");
            return;
        }
        double d2 = this.xct.getMessageDelegator().fcs().TotalTime;
        double d3 = d2 + d;
        if (this.ano() && !this.xct.dpd() && (object = this.xct.bes()) != null) {
            double d4 = (double)((aiq)object).bax() / 2000.0;
            if (d4 < 0.0) {
                d4 = 0.0;
            }
            if (d4 > 0.12) {
                d4 = 0.12;
            }
            d3 -= d4;
        }
        object = new dim(n, d2, d3, n2);
        int n3 = this.aev(n, n2);
        if (n3 >= 0) {
            nhv.aav(5, "SFSkillManager", "registerTimedSingleBlocking() Timed blockingitem is already registered.");
            nhv.aav(5, "SFSkillManager", "registerTimedSingleBlocking() Old: " + String.valueOf(this.xcs.get(n3)));
            nhv.aav(5, "SFSkillManager", "registerTimedSingleBlocking() New: " + String.valueOf(object));
            return;
        }
        this.xcs.add(object);
        this.aaa((dik)object);
    }

    public final boolean aes(int n, int n2) {
        int n3 = this.aev(n, n2);
        return n3 >= 0;
    }

    public final double aow(int n, int n2) {
        int n3 = this.aev(n, n2);
        if (n3 < 0) {
            return -1.0;
        }
        return ((dik)this.xcs.get((int)n3)).xav;
    }

    public final void aet(int n, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "removeBlockingItemTimedGroup() SkillType is invalid.");
            return;
        }
        if (n2 < 0) {
            nhv.aav(5, "SFSkillManager", "removeBlockingItemTimedGroup() BlockingGroupTypeOrdinal is invalid.");
            return;
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(n2);
        Iterator iterator = this.xcs.iterator();
        while (iterator.hasNext()) {
            dik dik2 = (dik)iterator.next();
            if (dik2.xap != n || !(dik2 instanceof dil)) continue;
            dil dil2 = (dil)dik2;
            if (dil2.xaw != sFSkillConstants$BlockingGroupTypes) continue;
            iterator.remove();
            this.aab(dik2);
        }
    }

    public final void aaa(int n, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "unregisterTimedGroupBlocking() SkillType is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingGroupTypes == null) {
            nhv.aav(5, "SFSkillManager", "unregisterTimedGroupBlocking() BlockingGroupType is null.");
            return;
        }
        Iterator iterator = this.xcs.iterator();
        while (iterator.hasNext()) {
            dik dik2 = (dik)iterator.next();
            if (dik2.xap != n || !(dik2 instanceof dil)) continue;
            dil dil2 = (dil)dik2;
            if (dil2.xaw != sFSkillConstants$BlockingGroupTypes) continue;
            iterator.remove();
            this.aab(dik2);
        }
    }

    public final void aeu(int n, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManager", "unregisterTimedSingleBlocking() SkillType is invalid.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillManager", "unregisterTimedSingleBlocking() BlockingSkillType is invalid.");
            return;
        }
        Iterator iterator = this.xcs.iterator();
        while (iterator.hasNext()) {
            dik dik2 = (dik)iterator.next();
            if (dik2.xap != n || !(dik2 instanceof dim)) continue;
            dim dim2 = (dim)dik2;
            if (dim2.xay != n2) continue;
            iterator.remove();
            this.aab(dik2);
        }
    }

    protected final dik aaa(dik dik2, int n) {
        assert (dik2 != null);
        assert (n > 0);
        if (this.xcs.isEmpty()) {
            return null;
        }
        dik dik3 = null;
        int n2 = this.xcs.size();
        for (int i = 0; i < n2; ++i) {
            dik dik4 = (dik)this.xcs.get(i);
            if (dik4 == dik2 || !dik4.bzg(n)) continue;
            if (dik3 == null) {
                dik3 = dik4;
                continue;
            }
            if (!(dik3.xav < dik4.xav)) continue;
            dik3 = dik4;
        }
        return dik3;
    }

    protected void aaa(dik dik2) {
    }

    protected void aab(dik dik2) {
    }

    public final boolean bzo(int n) {
        if (this.bzn(n)) {
            return true;
        }
        return this.bzp(n);
    }

    private boolean ito() {
        if (this.xct == null || this.xct.gvx() == null) {
            return false;
        }
        return this.xct.gvx().acq(bsb.mqj);
    }

    public final boolean bzp(int n) {
        if (this.xcs.isEmpty()) {
            return false;
        }
        int n2 = this.xcs.size();
        for (int i = 0; i < n2; ++i) {
            dik dik2 = (dik)this.xcs.get(i);
            if (!dik2.bzg(n)) continue;
            if (dik2 instanceof dil) {
                // empty if block
            }
            return true;
        }
        return false;
    }

    protected double bzq(int n) {
        if (this.xcs.isEmpty()) {
            return 0.0;
        }
        double d = 0.0;
        for (dik dik2 : this.xcs) {
            if (!dik2.bzg(n) || !(dik2.xav > d)) continue;
            d = dik2.xav;
        }
        return d;
    }

    private void aff(double d) {
        Iterator iterator = this.xdf.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (!(d > (Double)entry.getValue())) continue;
            iterator.remove();
        }
    }

    private void afg(double d) {
        Iterator iterator = this.xcs.iterator();
        while (iterator.hasNext()) {
            dik dik2 = (dik)iterator.next();
            if (dik2.xav > d) continue;
            iterator.remove();
            this.aab(dik2);
        }
    }

    private int aab(int n, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        assert (n > 0);
        assert (sFSkillConstants$BlockingGroupTypes != null);
        int n2 = this.xcs.size();
        for (int i = 0; i < n2; ++i) {
            dik dik2 = (dik)this.xcs.get(i);
            if (!(dik2 instanceof dil)) continue;
            dil dil2 = (dil)dik2;
            if (dil2.xap != n || dil2.xaw != sFSkillConstants$BlockingGroupTypes) continue;
            return i;
        }
        return -1;
    }

    private int aev(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        int n3 = this.xcs.size();
        for (int i = 0; i < n3; ++i) {
            dik dik2 = (dik)this.xcs.get(i);
            if (!(dik2 instanceof dim)) continue;
            dim dim2 = (dim)dik2;
            if (dim2.xap != n || dim2.xay != n2) continue;
            return i;
        }
        return -1;
    }

    private void bzr(int n) {
        for (int i = 0; i < this.xcs.size(); ++i) {
            dik dik2 = (dik)this.xcs.get(i);
            if (dik2.xap != n) continue;
            if (dik2 instanceof dil) {
                dil dil2 = (dil)dik2;
                this.aaa(dil2.xap, dil2.xaw);
                break;
            }
            dim dim2 = (dim)dik2;
            this.aeu(dim2.xap, dim2.xay);
            break;
        }
    }

    private void itp() {
        while (!this.xcs.isEmpty()) {
            dik dik2;
            dik dik3 = (dik)this.xcs.get(0);
            if (dik3 instanceof dil) {
                dik2 = (dil)dik3;
                this.aaa(dik2.xap, dik2.xaw);
                continue;
            }
            dik2 = (dim)dik3;
            this.aeu(((dim)dik2).xap, ((dim)dik2).xay);
        }
    }

    public void cleanUp() {
    }

    public void doTick(SFGameTime sFGameTime) {
        this.shc = sFGameTime;
        if (this.xcw != null) {
            this.xcw.doTick(this.shc);
        }
        if (!this.xcs.isEmpty()) {
            this.afg(this.shc.TotalTime);
        }
        if (!this.xdf.isEmpty()) {
            this.aff(this.shc.TotalTime);
        }
    }

    public final div itq() {
        if (this.xcw == null) {
            this.xcw = new div(this, this.xct.getMessageDelegator().fcs());
        }
        return this.xcw;
    }

    public final axn[] bzs(int n) {
        int n2 = this.wxq.size();
        for (int i = 0; i < n2; ++i) {
            dmk dmk2 = (dmk)this.wxq.get(i);
            if (!kps.adz(n, dmk2.xof)) continue;
            return dmk2.xog;
        }
        dmk dmk3 = dho.byc(n);
        if (dmk3 == null) {
            return null;
        }
        dmk3 = dmk3.izd();
        if (!this.ano()) {
            dmk3.ize();
        }
        this.wxq.add(dmk3);
        return dmk3.xog;
    }

    public final void aad(SFSkillExtension sFSkillExtension) {
        assert (sFSkillExtension != null);
        if (sFSkillExtension.izz()) {
            nhv.aav(5, "SFSkillManager", "addSkillExtension() Extension contains duplicate extensiontypes.");
            nhv.aav(5, "SFSkillManager", "addSkillExtension() " + String.valueOf(sFSkillExtension));
            return;
        }
        SFSkillExtension sFSkillExtension2 = (SFSkillExtension)this.xcq.get(sFSkillExtension.xqv);
        if (sFSkillExtension2 == null) {
            this.xcq.put(sFSkillExtension.xqv, sFSkillExtension);
            if (this.ano()) {
                this.aaa(3, sFSkillExtension);
                ((cux)this.xct).hai().aaa(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaa(sFSkillExtension2, sFSkillExtension)) {
                    this.its();
                }
            }
            return;
        }
        if (sFSkillExtension2.xqw.length > sFSkillExtension.xqw.length) {
            assert (sFSkillExtension2.xqw.length == 2);
            assert (sFSkillExtension.xqw.length == 1);
            int n = sFSkillExtension.cbl(0);
            int n2 = sFSkillExtension2.cbk(n);
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = sFSkillExtension2.xqw[n2];
            sFSkillExtension2.xqw[n2] = sFSkillExtension.xqw[0];
            if (this.ano()) {
                SFSkillExtension sFSkillExtension3 = new SFSkillExtension(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                this.aaa(4, sFSkillExtension2);
                ((cux)this.xct).hai().aab(sFSkillExtension3);
                ((cux)this.xct).hai().aaa(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaa(null, sFSkillExtension)) {
                    this.its();
                }
            }
        } else if (sFSkillExtension2.xqw.length < sFSkillExtension.xqw.length) {
            assert (sFSkillExtension2.xqw.length == 1);
            assert (sFSkillExtension.xqw.length == 2);
            this.xcq.put(sFSkillExtension.xqv, sFSkillExtension);
            if (this.ano()) {
                this.aaa(4, sFSkillExtension);
                ((cux)this.xct).hai().aab(sFSkillExtension2);
                ((cux)this.xct).hai().aaa(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaa(sFSkillExtension2, sFSkillExtension)) {
                    this.its();
                }
            }
        } else if (sFSkillExtension2.cbl(0) == sFSkillExtension.cbl(0)) {
            this.xcq.put(sFSkillExtension.xqv, sFSkillExtension);
            if (this.ano()) {
                this.aaa(4, sFSkillExtension);
                ((cux)this.xct).hai().aab(sFSkillExtension2);
                ((cux)this.xct).hai().aaa(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaa(sFSkillExtension2, sFSkillExtension)) {
                    this.its();
                }
            }
        } else {
            SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[]{sFSkillExtension2.xqw[0], sFSkillExtension.xqw[0]};
            SFSkillExtension sFSkillExtension4 = new SFSkillExtension(sFSkillExtension.xqv, sFSkillExtension$ExtensionTypeArray);
            this.xcq.put(sFSkillExtension.xqv, sFSkillExtension4);
            if (this.ano()) {
                this.aaa(4, sFSkillExtension4);
                ((cux)this.xct).hai().aaa(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaa(sFSkillExtension2, sFSkillExtension4)) {
                    this.its();
                }
            }
        }
    }

    public final void aae(SFSkillExtension sFSkillExtension) {
        SFSkillExtension sFSkillExtension2;
        if (sFSkillExtension == null) {
            return;
        }
        SFSkillExtension sFSkillExtension3 = (SFSkillExtension)this.xcq.get(sFSkillExtension.xqv);
        int n = 0;
        int n2 = 0;
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<Integer>();
        ArrayDeque<Integer> arrayDeque2 = new ArrayDeque<Integer>();
        for (int i = 0; i < sFSkillExtension3.xqw.length; ++i) {
            int n3 = SFSkillExtension.aag(sFSkillExtension3.xqv, sFSkillExtension3.xqw[i]);
            if (n3 == 1) {
                ++n;
                arrayDeque.add(i);
                continue;
            }
            if (n3 != 2) continue;
            ++n2;
            arrayDeque2.add(i);
        }
        ArrayList<SFSkillExtension$ExtensionType> arrayList = new ArrayList<SFSkillExtension$ExtensionType>(0);
        int n4 = sFSkillExtension.cbl(0);
        if (n4 == 1 && n < 2 || n4 == 2 && n2 < 2) {
            for (int i = 0; i < sFSkillExtension3.xqw.length; ++i) {
                arrayList.add(sFSkillExtension3.xqw[i]);
            }
            arrayList.add(sFSkillExtension.xqw[0]);
            SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[arrayList.size()];
            sFSkillExtension$ExtensionTypeArray = arrayList.toArray(sFSkillExtension$ExtensionTypeArray);
            sFSkillExtension2 = new SFSkillExtension(sFSkillExtension.xqv, sFSkillExtension$ExtensionTypeArray);
            this.xcq.put(sFSkillExtension.xqv, sFSkillExtension2);
        } else {
            int n5 = n4 == 1 ? ((Integer)arrayDeque.getFirst()).intValue() : ((Integer)arrayDeque2.getFirst()).intValue();
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = sFSkillExtension3.xqw[n5];
            for (int i = 0; i < sFSkillExtension3.xqw.length; ++i) {
                if (i == n5) continue;
                arrayList.add(sFSkillExtension3.xqw[i]);
            }
            arrayList.add(sFSkillExtension.xqw[0]);
            SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[arrayList.size()];
            sFSkillExtension$ExtensionTypeArray = arrayList.toArray(sFSkillExtension$ExtensionTypeArray);
            sFSkillExtension2 = new SFSkillExtension(sFSkillExtension.xqv, sFSkillExtension$ExtensionTypeArray);
            this.xcq.put(sFSkillExtension.xqv, sFSkillExtension2);
            SFSkillExtension sFSkillExtension4 = null;
            sFSkillExtension4 = new SFSkillExtension(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
            this.aaa(4, sFSkillExtension3);
            ((cux)this.xct).hai().aab(sFSkillExtension4);
        }
        if (this.ano()) {
            this.aaa(4, sFSkillExtension2);
            ((cux)this.xct).hai().aaa(sFSkillExtension);
        } else {
            this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
            if (this.aaa(sFSkillExtension3, sFSkillExtension2)) {
                this.its();
            }
        }
    }

    public final boolean aae(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        SFSkillExtension sFSkillExtension = (SFSkillExtension)this.xcq.get(n);
        if (sFSkillExtension == null) {
            return false;
        }
        return sFSkillExtension.aad(sFSkillExtension$ExtensionType);
    }

    public final boolean aan(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (sFSkillExtension$ExtensionType == null) {
            return false;
        }
        Iterator iterator = this.xcq.values().iterator();
        while (iterator.hasNext()) {
            if (!((SFSkillExtension)iterator.next()).aad(sFSkillExtension$ExtensionType)) continue;
            return true;
        }
        return false;
    }

    public final void aad(int n, int[] nArray) {
        assert (n > 0);
        assert (nArray != null);
        assert (nArray.length > 0);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            sFSkillExtension$ExtensionTypeArray[i] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i]);
            if (sFSkillExtension$ExtensionTypeArray[i] != null) continue;
            nhv.aav(5, "SFSkillManager", "createSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i]);
            return;
        }
        this.aad(new SFSkillExtension(n, sFSkillExtension$ExtensionTypeArray));
    }

    public final dnf[] bzt(int n) {
        if (n < 0) {
            nhv.aav(5, "SFSkillManager", "getSkillExtensionData() SkillType is invalid.");
            return null;
        }
        ArrayList arrayList = ner.dwb(2);
        int n2 = n;
        while (n2 != 0) {
            SFSkillExtension sFSkillExtension = (SFSkillExtension)this.xcq.get(n2);
            if (sFSkillExtension != null) {
                int n3 = sFSkillExtension.xqw.length;
                for (int i = 0; i < n3; ++i) {
                    arrayList.add(new dnf(sFSkillExtension.xqv, sFSkillExtension.xqw[i]));
                }
            }
            n2 = kps.dxi(n2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toArray(new dnf[arrayList.size()]);
    }

    public final Map itr() {
        return this.xcq;
    }

    public final int[] bzu(int n) {
        doj doj2 = this.xct.bit(n);
        if (doj2 == null || doj2.xus == null) {
            return null;
        }
        int[] nArray = new int[doj2.xus.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            nArray[i] = doj2.xus[i].xrc.ordinal();
        }
        return nArray;
    }

    public final void aaa(int n, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionTypeArray != null);
        assert (sFSkillExtension$ExtensionTypeArray.length == 1 || sFSkillExtension$ExtensionTypeArray.length == 2) : sFSkillExtension$ExtensionTypeArray.length;
        SFSkillExtension sFSkillExtension = (SFSkillExtension)this.xcq.get(n);
        if (sFSkillExtension == null) {
            nhv.aav(5, "SFSkillManager", "removeSkillExtension() Could not find skillextension for skill '" + kps.dww(n) + "'");
            return;
        }
        if (sFSkillExtension$ExtensionTypeArray.length == 2) {
            this.xcq.remove(n);
            if (this.ano()) {
                this.aaa(5, sFSkillExtension);
                ((cux)this.xct).hai().aab(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaf(sFSkillExtension)) {
                    this.its();
                }
            }
            return;
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray2 = sFSkillExtension.aae(sFSkillExtension$ExtensionTypeArray[0]);
        if (sFSkillExtension$ExtensionTypeArray2.length == 0) {
            this.xcq.remove(n);
            if (this.ano()) {
                this.aaa(5, sFSkillExtension);
                ((cux)this.xct).hai().aab(sFSkillExtension);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaf(sFSkillExtension)) {
                    this.its();
                }
            }
        } else {
            SFSkillExtension sFSkillExtension2 = new SFSkillExtension(n, sFSkillExtension$ExtensionTypeArray2);
            this.xcq.put(sFSkillExtension2.xqv, sFSkillExtension2);
            SFSkillExtension sFSkillExtension3 = new SFSkillExtension(n, sFSkillExtension$ExtensionTypeArray[0]);
            if (this.ano()) {
                this.aaa(4, sFSkillExtension2);
                ((cux)this.xct).hai().aab(sFSkillExtension3);
            } else {
                this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.aaa(sFSkillExtension, sFSkillExtension2)) {
                    this.its();
                }
            }
        }
    }

    public final void aae(int n, int[] nArray) {
        assert (!this.ano());
        assert (n > 0);
        assert (nArray != null);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            sFSkillExtension$ExtensionTypeArray[i] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i]);
            if (sFSkillExtension$ExtensionTypeArray[i] != null) continue;
            nhv.aav(5, "SFSkillManager", "removeSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i]);
            return;
        }
        this.aaa(n, sFSkillExtension$ExtensionTypeArray);
    }

    public final SFSkillExtension aaf(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (n < 0) {
            nhv.aav(5, "SFSkillManager", "searchForSkillExtension() SkillType is invalid.");
            return null;
        }
        int n2 = n;
        while (n2 > 0) {
            SFSkillExtension sFSkillExtension = (SFSkillExtension)this.xcq.get(n2);
            if (sFSkillExtension != null) {
                int n3 = sFSkillExtension.xqw.length;
                for (int i = 0; i < n3; ++i) {
                    if (sFSkillExtension.xqw[i] != sFSkillExtension$ExtensionType) continue;
                    return sFSkillExtension;
                }
            }
            n2 = kps.dxi(n2);
        }
        return null;
    }

    public final void aab(int n, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        assert (!this.ano());
        assert (n > 0);
        assert (sFSkillExtension$ExtensionTypeArray != null);
        assert (sFSkillExtension$ExtensionTypeArray.length == 1 || sFSkillExtension$ExtensionTypeArray.length == 2) : sFSkillExtension$ExtensionTypeArray.length;
        SFSkillExtension sFSkillExtension = (SFSkillExtension)this.xcq.get(n);
        if (sFSkillExtension == null) {
            nhv.aav(5, "SFSkillManager", "updateSkillExtension() Could not find skillextension for skill '" + kps.dww(n) + "'");
            return;
        }
        SFSkillExtension sFSkillExtension2 = new SFSkillExtension(n, sFSkillExtension$ExtensionTypeArray);
        this.xcq.put(n, sFSkillExtension2);
        this.aab(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
        if (this.aaa(sFSkillExtension, sFSkillExtension2)) {
            this.its();
        }
    }

    public final void aaf(int n, int[] nArray) {
        assert (!this.ano());
        assert (n > 0);
        assert (nArray != null);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            sFSkillExtension$ExtensionTypeArray[i] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i]);
            if (sFSkillExtension$ExtensionTypeArray[i] != null) continue;
            nhv.aav(5, "SFSkillManager", "updateSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i]);
            return;
        }
        this.aab(n, sFSkillExtension$ExtensionTypeArray);
    }

    private boolean aaf(SFSkillExtension sFSkillExtension) {
        assert (sFSkillExtension != null);
        return sFSkillExtension.xqv == SFSkillConstants.vze;
    }

    private boolean aaa(SFSkillExtension sFSkillExtension, SFSkillExtension sFSkillExtension2) {
        boolean bl;
        assert (sFSkillExtension2 != null);
        if (sFSkillExtension2.xqv != SFSkillConstants.vze) {
            return false;
        }
        boolean bl2 = false;
        if (sFSkillExtension != null) {
            bl2 = sFSkillExtension.aad(SFSkillExtension$ExtensionType.MASTER_SCOUT);
        }
        return bl2 != (bl = sFSkillExtension2.aad(SFSkillExtension$ExtensionType.MASTER_SCOUT));
    }

    private void its() {
        if (this.xct == null || !this.xct.isInitialized()) {
            return;
        }
        ekm ekm2 = this.xct.getMessageDelegator();
        gqq gqq2 = (gqq)ekm2.aap(4632, this.xct.getGUID(), net.bpbf);
        gqq2.ailq = 1;
        ekm2.abd(gqq2);
    }

    public void bzv(int n) {
        ekm ekm2 = this.xct.getMessageDelegator();
        gqm gqm2 = (gqm)ekm2.aap(4624, this.xct.getGUID(), net.bpbf);
        gqm2.ConfigType = 11;
        ekm2.abd(gqm2);
        this.bzr(n);
    }

    public void aab(gog gog2) {
        ekm ekm2 = this.xct.getMessageDelegator();
        gog gog3 = (gog)ekm2.aap(6169, this.xct.getGUID(), net.bpbf);
        gog3.ajmq = gog2.ajmq;
        gog3.ajmr = gog2.ajmr;
        ekm2.abd(gog3);
    }

    private void aaa(int n, SFSkillExtension sFSkillExtension) {
        if (this.xct == null || !this.xct.isInitialized()) {
            return;
        }
        ekm ekm2 = this.xct.getMessageDelegator();
        hds hds2 = (hds)ekm2.aap(12038, this.xct.getGUID(), net.boyy);
        hds2.afnn = 8;
        hds2.goz = n;
        hds2.akjc = sFSkillExtension;
        ekm2.abd(hds2);
    }

    public final float bzw(int n) {
        dhf dhf2 = this.bzj(n);
        if (dhf2 != null) {
            return dhf2.ioo();
        }
        return 0.0f;
    }

    public final float bzx(int n) {
        dhf dhf2 = this.bzj(n);
        if (dhf2 != null) {
            return dhf2.cce();
        }
        return 0.0f;
    }

    public final float aew(int n, int n2) {
        dhf dhf2 = this.bzj(n);
        if (dhf2 != null) {
            return dhf2.bwk(n2);
        }
        return 0.0f;
    }

    public final SFGUID aaa(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        if (sFSkillConstants$TargetObjectTypes == null) {
            return null;
        }
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_MESH_EYE_POSITION: 
            case TARGETOBJECT_MESH_POSITION: {
                if (this.xct.gdz() == null) {
                    return null;
                }
                return this.xct.gdz().getGUID();
            }
        }
        return null;
    }

    public final double aaa(int n, SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (this.xct.isInitialized());
        if (n <= 0) {
            return 0.0;
        }
        if (sFSkillConstants$SkillPartTypes == null) {
            return 0.0;
        }
        SFActiveSkill sFActiveSkill = this.bzi(n);
        if (sFActiveSkill == null) {
            return 0.0;
        }
        return sFActiveSkill.aaa(sFSkillConstants$SkillPartTypes);
    }

    public final SFVector3 bzy(int n) {
        assert (this.xct.gdz() != null);
        assert (this.xdb > 0.0f);
        assert (n > 0);
        SFVector3 sFVector3 = this.xct.gdz().gav();
        cnw cnw2 = this.xct.hah().goy();
        if (cnw2 == null) {
            nhv.aav(5, "SFSkillManager", "getTargetingPosition() ObjectState is null.");
            return null;
        }
        block0 : switch (cnw2.gnm()) {
            case 3: {
                assert (this.xcy > 0.0f);
                assert (this.xcz > 0.0f);
                if (kps.adz(n, SFSkillConstants.wap)) {
                    sFVector3.y += this.xcy;
                    break;
                }
                sFVector3.y += this.xcz;
                break;
            }
            case 1: 
            case 4: {
                sFVector3 = chn.getCameraPosition();
                break;
            }
            case 6: {
                switch (cnw2.gnj()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        if (kps.adz(n, SFSkillConstants.wap)) {
                            sFVector3.y += this.xda;
                            break block0;
                        }
                        if (kps.adz(n, SFSkillConstants.war)) {
                            sFVector3.y += this.xda;
                            break block0;
                        }
                        sFVector3.y += this.xdb;
                        break block0;
                    }
                }
                nhv.aav(5, "SFSkillManager", "getTargetingPosition() Invalid leaningmode found: '" + cnw2.gnr() + "'");
                return sFVector3;
            }
            case 7: {
                if (kps.adz(n, SFSkillConstants.wap)) {
                    sFVector3.y += this.xda;
                    break;
                }
                sFVector3.y += this.xdb;
                break;
            }
            default: {
                nhv.aav(5, "SFSkillManager", "getTargetingPosition() Invalid posturemode found: '" + cnw2.gnu() + "'");
                return sFVector3;
            }
        }
        return sFVector3;
    }

    public SFGUID aab(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        if (sFSkillConstants$TargetObjectTypes == null) {
            return null;
        }
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_MESH_EYE_POSITION: 
            case TARGETOBJECT_MESH_POSITION: {
                if (this.xct.gdz() == null) {
                    return null;
                }
                return this.xct.gdz().getGUID();
            }
            case TARGETOBJECT_MOUNT: {
                return this.isz().hfm().hdn();
            }
        }
        return null;
    }

    public nir bzz(int n) {
        SFActiveSkill sFActiveSkill = (SFActiveSkill)this.bzj(n);
        if (sFActiveSkill == null) {
            if (this.xdi != null && this.xdi.aod() == n) {
                sFActiveSkill = this.xdi;
            } else {
                return null;
            }
        }
        return sFActiveSkill.imd().nex;
    }

    public final void aaa(grc grc2) {
        if (grc2.SkillType <= 0) {
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, grc2.aej().getNodeID());
        nly nly2 = null;
        dhf dhf2 = this.bzj(grc2.SkillType);
        nly2 = dhf2 == null ? new nly("You don't have skill '" + SFSkillConstants.bwo(grc2.SkillType) + "'") : new nly("Level of skill '" + dhf2.ios() + "' for " + String.valueOf(this.xct.getGUID()) + " is " + dhf2.ioo());
        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nly2);
    }

    public void aaa(gqm gqm2) {
        assert (gqm2.ConfigType > 0);
        switch (gqm2.ConfigType) {
            case 4: {
                this.itp();
                break;
            }
            case 11: {
                this.bzr(SFSkillConstants.vxx);
                break;
            }
            case 12: {
                this.bzr(gqm2.SkillType);
                break;
            }
            default: {
                nhv.aav(5, "SFSkillManager", "handleSkillConfigMessage() Invalid ConfigType provided: " + gqm2.ConfigType);
                return;
            }
        }
    }

    public final void aab(gqu gqu2) {
        assert (this.xct != null);
        gqv gqv2 = (gqv)this.xct.getMessageDelegator().aap(4614, this.xct.getGUID(), gqu2.aej());
        gqv2.ajre = gqu2.ajre;
        boolean bl = false;
        if (gqu2.ajre == 1) {
            SFSkillExtension[] sFSkillExtensionArray = new SFSkillExtension[this.xcq.values().size()];
            int n = 0;
            Iterator iterator = this.xcq.values().iterator();
            while (iterator.hasNext()) {
                sFSkillExtensionArray[n++] = (SFSkillExtension)iterator.next();
            }
            gqv2.ajrf = sFSkillExtensionArray;
        } else if (gqu2.ajre == 2) {
            dhf[] dhfArray = new dhf[this.xco.values().size()];
            int n = 0;
            Iterator iterator = this.xco.values().iterator();
            while (iterator.hasNext()) {
                dhfArray[n++] = (dhf)iterator.next();
            }
            gqv2.ajqd = dhfArray;
            bl = true;
        } else if (gqu2.ajre == 3) {
            doi doi2 = this.xct.haf();
            gqv2.wyn = doi2.wyn > 0 ? doi2.wyn : -1;
        }
        this.xct.getMessageDelegator().abd(gqv2);
        if (!this.ano() && !this.xct.dpd() && bl) {
            if (this.xct.har().fwu() == null) {
                nhv.aav(5, "SFSkillManager", "handleSkillInfoRequest() ProgressListenerGUID is not set for " + String.valueOf(this.xct));
                return;
            }
            if (!this.xdg) {
                this.xdg = true;
                this.xct.har().fwz();
            }
            this.xct.har().fwv();
        }
    }

    public final void aaa(gqw gqw2) {
        assert (this.xct != null);
        dnh[] dnhArray = null;
        switch (gqw2.aft) {
            case 1: {
                dnhArray = new dnh[this.xco.size()];
                if (dnhArray.length == 0) break;
                int n = 0;
                for (dhf dhf2 : this.xco.values()) {
                    dnhArray[n] = dhf2.iov();
                    ++n;
                }
                break;
            }
            case 2: {
                int[] nArray = gqw2.xqc;
                if (nArray == null || nArray.length == 0) break;
                dnhArray = new dnh[nArray.length];
                int n = nArray.length;
                for (int i = 0; i < n; ++i) {
                    dhf dhf3 = this.bzj(nArray[i]);
                    dnhArray[i] = dhf3 == null ? new dnh(nArray[i], 0.0f) : dhf3.iov();
                }
                break;
            }
        }
        gqx gqx2 = (gqx)this.xct.getMessageDelegator().aap(4616, this.xct.getGUID(), gqw2.aej());
        gqx2.ajri = dnhArray;
        this.xct.getMessageDelegator().abd(gqx2);
    }

    public final void aad(geo geo2) {
        if (geo2.pnz <= 0) {
            nhv.aav(5, "SFSkillManager", "handleAddObserverMessage() Unable to add observer. EventID is invalid.");
            return;
        }
        if (geo2.aiph <= 0) {
            nhv.aav(5, "SFSkillManager", "handleAddObserverMessage() Unable to add observer. AspectID is invalid.");
            return;
        }
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(geo2.aiph);
        if (sFPhysicalObject$Aspects == null) {
            nhv.aav(5, "SFSkillManager", "handleAddObserverMessage() AspectID is invalid.");
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SKILL_EXTENSIONS: {
                if (this.xcu != null) {
                    nhv.aav(5, "SFSkillManager", "handleAddObserverMessage() An observer has already been added for the SkillExtensions aspect.");
                    return;
                }
                this.xcu = new nhe();
                this.xcu.ahsc = geo2.aej();
                this.xcu.pnz = geo2.pnz;
                break;
            }
            case ASPECT_SKILLS: {
                if (this.xcv != null) {
                    nhv.aav(5, "SFSkillManager", "handleAddObserverMessage() An observer has already been added for the Skills aspect.");
                    return;
                }
                this.xcv = new nhe();
                this.xcv.ahsc = geo2.aej();
                this.xcv.pnz = geo2.pnz;
                break;
            }
            default: {
                nhv.aav(5, "SFSkillManager", "handleAddObserverMessage() AspectID=" + geo2.aiph + " is invalid.");
                return;
            }
        }
    }

    public final void aac(geu geu2) {
        if (geu2.aiph <= 0) {
            nhv.aav(5, "SFSkillManager", "handleRemoveObserverMessage() Unable to remove observer. AspectID is invalid.");
            return;
        }
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(geu2.aiph);
        if (sFPhysicalObject$Aspects == null) {
            nhv.aav(5, "SFSkillManager", "handleRemoveObserverMessage() AspectID is invalid.");
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SKILL_EXTENSIONS: {
                if (this.xcu == null) {
                    nhv.aav(5, "SFSkillManager", "handleRemoveObserverMessage() Unable to remove the SkillExtensionMap observer. Eventsink is null.");
                    return;
                }
                this.xcu = null;
                break;
            }
            case ASPECT_SKILLS: {
                if (this.xcv == null) {
                    nhv.aav(5, "SFSkillManager", "handleRemoveObserverMessage() Unable to remove the Skills observer. Eventsink is null.");
                    return;
                }
                this.xcv = null;
                break;
            }
            default: {
                nhv.aav(5, "SFSkillManager", "handleRemoveObserverMessage() AspectID=" + geu2.aiph + " is invalid.");
                return;
            }
        }
    }

    public final void aab(SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        if (this.xct == null || this.xct.gvu() || !this.xct.isInitialized()) {
            return;
        }
        SFGameTime sFGameTime = this.xct.getMessageDelegator().fcs();
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SKILL_EXTENSIONS: {
                if (this.xcu == null || this.xcu.bthu >= sFGameTime.TickCount) break;
                this.aaa(this.xcu.ahsc, this.xcu.pnz, sFPhysicalObject$Aspects);
                this.xcu.bthu = sFGameTime.TickCount;
                break;
            }
            case ASPECT_SKILLS: {
                if (this.xcv == null || this.xcv.bthu >= sFGameTime.TickCount) break;
                this.aaa(this.xcv.ahsc, this.xcv.pnz, sFPhysicalObject$Aspects);
                this.xcv.bthu = sFGameTime.TickCount;
                break;
            }
            default: {
                nhv.aav(5, "SFSkillManager", "notifyObservers() AspectChanged is invalid: " + String.valueOf((Object)sFPhysicalObject$Aspects));
                return;
            }
        }
    }

    protected final void aaw(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFChatConstants$ChatNotificationType != null);
        euj euj2 = (euj)this.xct.getMessageDelegator().aap(2305, this.xct.getGUID(), this.itm());
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.xct.getMessageDelegator().abd(euj2);
    }

    private void aaa(SFGUID sFGUID, int n, SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        ges ges2 = (ges)this.xct.getMessageDelegator().aap(12291, this.xct.getGUID(), sFGUID);
        ges2.pnz = n;
        this.xct.getMessageDelegator().abd(ges2);
    }

    public void aaa(djc djc2) {
        this.xdj = djc2;
    }
}

