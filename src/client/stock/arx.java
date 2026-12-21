// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class arx
extends cgf
implements cgi,
cgj,
cqp {
    private cxr ghe = null;
    private cxr ghf = null;
    private static final double ghg = 7200.0;
    private static final double ghh = 7200.0;
    private static final double ghi = 60.0;
    private static final double ghj = 1.0;
    private static final float ghk = 10.0f;
    private int ghl = 0;
    private double ghm = 0.0;
    private double ghn = 0.0;
    private double gho = 0.0;
    private double ghp = 0.0;
    private boolean ghq = false;
    private boolean ghr = false;
    private boolean ghs = false;
    private boolean ght = false;
    private static final int ghu = 1;
    private static final int ghv = 2;
    private static final int ghw = 3;
    private final aiq ghx;
    private static final SFVector3 ghy = new SFVector3(0.0, -1.0, 0.0);
    private static final float ghz = 0.5f;
    private static final float gia = 1.0f;
    private static final float gib = 0.75f;
    private boolean gic = false;
    private SFVector3 gid = null;
    private int gie = -1;
    private static final int gif = 1;
    private static final int gig = 2;
    private static final int gih = 3;

    public arx(aiq aiq2) {
        this.ghx = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.aau(sFGameTime);
        this.byh();
    }

    private void aau(SFGameTime sFGameTime) {
        if (this.ghq || this.ghr || this.ghs) {
            return;
        }
        if (this.ghe != null && this.ghf == null) {
            if (this.ghm + 7200.0 > sFGameTime.TotalTime) {
                return;
            }
            this.aab(this.ghe);
            this.ghe = null;
            this.ghl = 0;
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_ENTRANCE_TIMEOUT, new nlg[]{null});
            return;
        }
        if (this.ghe != null && this.ghf != null) {
            if (this.ghn + 7200.0 > sFGameTime.TotalTime) {
                return;
            }
            this.aab(this.ghe);
            this.ghe = null;
            this.aab(this.ghf);
            this.ghf = null;
            this.ghl = 0;
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_GENERAL_TIMEOUT, new nlg[]{null});
            return;
        }
    }

    private void byh() {
        if (this.ghe == null || this.ghf == null) {
            return;
        }
        if (this.ghp + 1.0 > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        double d = this.gho + 60.0 - this.MessageDelegator.fcs().TotalTime;
        if (d < 0.0) {
            d = 0.0;
        } else {
            this.gic = false;
        }
        if (this.gic) {
            return;
        }
        String string = null;
        if (d > 0.0) {
            string = "Nexus Entrance[" + (int)Math.ceil(d) + "] (" + this.ghx.avw() + " " + this.ghx.avy() + ")";
        } else {
            string = "Nexus Entrance[ACTIVE] (" + this.ghx.avw() + " " + this.ghx.avy() + ")";
            this.gic = true;
        }
        this.ghe.aoh(string);
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            case 24580: {
                return this.aaa((hbd)sFMessageBase, cgf2);
            }
        }
        return false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24578: {
                this.aaa((hbi)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 11107: {
                this.aaa((gwc)sFMessageBase);
                break;
            }
            case 11122: {
                this.aaa((gzq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean byi() {
        if (this.ghq) {
            return false;
        }
        if (this.ghe != null) {
            return false;
        }
        if (this.ghs) {
            return false;
        }
        if (this.ght) {
            return false;
        }
        assert (this.ghf == null);
        return this.ghf == null;
    }

    public boolean byj() {
        if (this.ghe == null) {
            return false;
        }
        if (this.ghr) {
            return false;
        }
        if (this.ghf != null) {
            return false;
        }
        return !this.ght;
    }

    public void aks(int n) {
        SFVector3 sFVector3;
        if (!this.ghx.awu()) {
            return;
        }
        if (this.ghx.axi() == null) {
            return;
        }
        if (this.ghx.axi().gdz() == null) {
            return;
        }
        if (this.ghx.axi().gdz().gaw() == null) {
            return;
        }
        if (this.ghx.axi().hfk() == null) {
            return;
        }
        if (this.ghx.axi().hfk().goy() == null) {
            return;
        }
        if (this.ghx.axi().hfk().goy().gnm() != 6) {
            return;
        }
        if (this.ghx.axi().hfk().goy().gnl() != 1) {
            return;
        }
        if (this.ghx.axi().hfk().goy().gnn() != 1) {
            return;
        }
        if (this.ghx.axi().hfk().goy().gni() != 3) {
            return;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfh)) {
            if (!this.byi()) {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_ALREADY_HAVE_AN_ENTRANCE, new nlg[]{null});
                return;
            }
        } else if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfi)) {
            if (!this.byj()) {
                if (this.ghe == null) {
                    this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_NEED_ENTRANCE_BEFORE_EXIT, new nlg[]{null});
                } else {
                    this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_ALREADY_HAVE_AN_EXIT, new nlg[]{null});
                }
                return;
            }
            assert (this.ghe != null);
            sFVector3 = this.ghe.gdz().gav();
            sFVector3.subtract(this.ghx.axi().gdz().gav());
            float f = sFVector3.length();
            if (f < 10.0f) {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_EXIT_TOO_CLOSE, new nlg[]{null});
                return;
            }
        } else {
            assert (false);
            return;
        }
        this.gie = n;
        sFVector3 = this.ghx.axi().gdz().gav();
        sFVector3.y += 0.5f;
        this.abm(sFVector3);
    }

    private void aaa(hbi hbi2) {
        if (hbi2.hqo() == 1) {
            assert (this.ghq);
            this.ghq = false;
            assert (hbi2.akfx != null);
            assert (hbi2.akfw != null);
            this.ghe = hbi2.akfx;
            assert (this.ghf == null);
            this.aaa(this.ghe);
            this.ghe.bhq(SFSpecialEffectConstants.ygb);
            this.aac(this.ghe);
            this.ghm = this.MessageDelegator.fcs().TotalTime;
        } else if (hbi2.hqo() == 3) {
            assert (this.ghs);
            this.ghs = false;
            assert (hbi2.akfx != null);
            assert (this.ghe == null);
            if (this.ghf == null) {
                this.aab(hbi2.akfx);
                return;
            }
            this.ghe = hbi2.akfx;
            this.ghe.bhq(SFSpecialEffectConstants.ygb);
            this.gho = this.MessageDelegator.fcs().TotalTime;
            this.byh();
            this.aaa(this.ghe);
        } else if (hbi2.hqo() == 2) {
            assert (this.ghr);
            this.ghr = false;
            assert (hbi2.akfx != null);
            assert (hbi2.akfw != null);
            assert (this.ghf == null);
            if (this.ghe == null) {
                this.aab(hbi2.akfx);
                return;
            }
            this.ghf = hbi2.akfx;
            this.aaa(this.ghf);
            this.aad(this.ghf);
            this.ghf.bhq(SFSpecialEffectConstants.ygb);
            this.aab(this.ghe);
            this.ghs = true;
            this.aac(SFResourceConstants.vfe, 3, this.ghe.gdz().gav());
            this.ghe = null;
            this.ghn = this.MessageDelegator.fcs().TotalTime;
        } else assert (false);
    }

    private void aaa(cxr cxr2) {
        cxr2.aad(this);
        cxr2.aae(this);
    }

    public void abk(SFVector3 sFVector3) {
        assert (this.byj());
        if (!this.byj()) {
            return;
        }
        this.ghr = true;
        this.aac(SFResourceConstants.vfg, 2, sFVector3);
    }

    public void abl(SFVector3 sFVector3) {
        assert (this.byi());
        if (!this.byi()) {
            return;
        }
        this.ghq = true;
        this.aac(SFResourceConstants.vff, 1, sFVector3);
    }

    private void aac(int n, int n2, SFVector3 sFVector3) {
        hbh hbh2 = (hbh)this.MessageDelegator.aap(24577, this.getGUID(), net.bpas);
        hbh2.blt(n2);
        hbh2.cur(n);
        hbh2.ahn(sFVector3);
        float f = (float)(Math.PI * Math.random());
        hbh2.ace(new nir(new SFVector3(0.0f, f, 0.0f)));
        hbh2.azg(true);
        hbh2.bjf(null);
        this.MessageDelegator.abd(hbh2);
    }

    private void aab(cxr cxr2) {
        assert (cxr2 != null);
        cxr2.bhq(SFSpecialEffectConstants.ygc);
        hbl hbl2 = (hbl)this.MessageDelegator.aap(24579, this.getGUID(), net.bpas);
        hbl2.akfz = false;
        hbl2.akfw = cxr2.getGUID();
        this.MessageDelegator.abd(hbl2);
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        if (!(sFPhysicalObject instanceof cxr)) {
            // empty if block
        }
        cxr cxr2 = (cxr)sFPhysicalObject;
        bsc bsc2 = (bsc)cxr2.gwl().exz();
        SFGUID sFGUID = null;
        if (bsc2 == null) {
            nhv.acz("SFPersonalTeleporterManager", "handleDeadObject() No event, probably killed by godmode");
        } else if (bsc2.hjk != null && !SFGamelogicInfo.sby().adz(bsc2.hjl, SFResourceConstants.ucn)) {
            sFGUID = net.bmt(bsc2.hjk);
        }
        if (cxr2 == this.ghf) {
            if (sFGUID != null) {
                ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
                ery2.blt(2);
                this.MessageDelegator.abd(ery2);
            } else {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_DESTROYED_EXIT, new nlg[]{null});
            }
            this.aab(this.ghf);
            this.ghf = null;
            if (this.ghe != null) {
                this.aab(this.ghe);
                this.ghe = null;
            }
        } else if (cxr2 == this.ghe) {
            if (sFGUID != null) {
                ery ery3 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
                ery3.blt(3);
                this.MessageDelegator.abd(ery3);
            } else {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_DESTROYED_ENTRANCE, new nlg[]{null});
            }
            this.aab(this.ghe);
            this.ghe = null;
            if (this.ghf != null) {
                this.aab(this.ghf);
                this.ghf = null;
            }
        }
        this.ghl = 0;
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        if (!(sFPhysicalObject instanceof cxr)) {
            return;
        }
        if (afu2.getType() != 352) {
            return;
        }
        cxr cxr2 = (cxr)sFPhysicalObject;
        if (cxr2 == this.ghe) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_ENTRANCE_ATTACKED, new nlg[]{null});
        } else if (cxr2 == this.ghf) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_EXIT_ATTACKED, new nlg[]{null});
        } else assert (false);
    }

    private boolean aaa(SFVector3 sFVector3, int n) {
        if (n == SFGamelogicInfo$TileRating.CAPITAL_NPC.ordinal()) {
            return !SFGamelogicInfo.ajq(sFVector3).isLawless();
        }
        return true;
    }

    private void aaa(gwc gwc2) {
        gwc2.bfa(gwc2.lms);
        gwc2.aal(this.getGUID());
        this.MessageDelegator.abd(gwc2);
    }

    private void aaa(gzq gzq2) {
        double d;
        SFVector3 sFVector3 = gzq2.Position;
        if (sFVector3 == null) {
            nhv.aav(5, "SFPersonalTeleportManager", "handleVillageTeleportResponseMessage() Position is null");
            return;
        }
        if (!gzq2.akej) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_NO_LONGER_OPEN_FOR_TELEPORT);
            return;
        }
        cux cux2 = this.ghx.axi();
        if (cux2 == null) {
            return;
        }
        cdl cdl2 = cux2.hag();
        if (cdl2 == null) {
            return;
        }
        cdb cdb2 = cdl2.fgb();
        if (cdb2 == null) {
            return;
        }
        double d2 = this.ghx.aza();
        double d3 = d2 - (d = this.MessageDelegator.fcs().TotalTime);
        if (d3 > 0.0) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_BILLBOARD_SICKNESS_CANNOT_TELEPORT_NOW, new nmc(SFGameTime.getFormattedTimeRemainingFromSecondsPretty(d3)));
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(gzq2.Position);
        if (this.ghx.axk() < 3) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You can not teleport to a village, minimum equipment tier required is 3"));
            return;
        }
        if (sFGamelogicInfo$TileRating.isLawless() && !this.ghx.axl()) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You can not teleport to a lawless village, without 10 pieces of armor equipped"));
            return;
        }
        if (sFGamelogicInfo$TileRating.isLawful() && this.ghx.axk() > 4) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You can not teleport to a lawful village, maximum equipment tier required is 4 for lawful villages"));
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating2 = this.ghx.ayx().adf();
        if (!this.aaa(gzq2.Position, sFGamelogicInfo$TileRating2.ordinal())) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot teleport to this village tier from this billboard."));
            return;
        }
        int n = SFDarkfallConstants.aaa(sFGamelogicInfo$TileRating2);
        if (n > 0 && !this.ghx.azy().bda(n)) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NOT_ENOUGH_GOLD_TO_TELEPORT_TO_VILLAGE, new nls(this.ghx.aqf()), new nls(n));
            return;
        }
        this.ghx.awn();
        String string = SFGamelogicInfo.ajs(gzq2.Position);
        if (!SFDarkfallConstants.aav(string)) {
            float f = (float)(Math.PI * 2 * SFAIConstants.dkv());
            float f2 = 100.0f + SFAIConstants.dkw();
            sFVector3.x = (float)((double)sFVector3.x + (double)f2 * Math.cos(f));
            sFVector3.y += 5.0f;
            sFVector3.z = (float)((double)sFVector3.z + (double)f2 * Math.sin(f));
        }
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.ghx.ask());
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = sFVector3;
        this.MessageDelegator.abd(gxm2);
    }

    private boolean aaa(hbd hbd2, cgf cgf2) {
        if (!(cgf2 instanceof cxr)) {
            assert (false);
            return false;
        }
        cxr cxr2 = (cxr)cgf2;
        hbe hbe2 = (hbe)this.MessageDelegator.aap(24581, cxr2.getGUID(), hbd2.aej());
        this.MessageDelegator.aab(hbd2, hbe2);
        if (cxr2 != this.ghe) {
            hbe2.agn = 5;
            this.MessageDelegator.abd(hbe2);
            return true;
        }
        if (this.ghe == null || this.ghf == null) {
            hbe2.agn = 5;
            this.MessageDelegator.abd(hbe2);
            return true;
        }
        assert (cxr2 == this.ghe);
        if (!this.ghe.gwi()) {
            hbe2.agn = 3;
            this.MessageDelegator.abd(hbe2);
            return true;
        }
        if (this.ghl >= cxr2.hox()) {
            hbe2.agn = 3;
            this.MessageDelegator.abd(hbe2);
            return true;
        }
        if (this.gho + 60.0 > this.MessageDelegator.fcs().TotalTime) {
            hbe2.agn = 1;
            this.MessageDelegator.abd(hbe2);
            return true;
        }
        hbe2.akfv = this.ghf.gdz().gav();
        hbe2.akfv.y += 1.0f;
        hbe2.agn = 4;
        this.MessageDelegator.abd(hbe2);
        this.aaa(hbd2);
        return true;
    }

    private void aaa(hbd hbd2) {
        ++this.ghl;
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), hbd2.mvx);
        ery2.blt(1);
        this.MessageDelegator.abd(ery2);
        this.gho = this.MessageDelegator.fcs().TotalTime;
        if (this.ghl >= this.ghe.hox()) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_REMOVED_MAXIMUM_TELEPORTS_REACHED, new nlg[]{null});
            if (this.ghe != null) {
                this.aab(this.ghe);
                this.ghe = null;
            }
            if (this.ghf != null) {
                this.aab(this.ghf);
                this.ghf = null;
            }
            this.ghl = 0;
        }
    }

    private void aac(cxr cxr2) {
        String string = "Nexus Entrance (" + this.ghx.avw() + " " + this.ghx.avy() + ")";
        cxr2.aoh(string);
    }

    private void aad(cxr cxr2) {
        String string = "Nexus Exit (" + this.ghx.avw() + " " + this.ghx.avy() + ")";
        cxr2.aoh(string);
    }

    private void abm(SFVector3 sFVector3) {
        this.ght = true;
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(ghy);
        mhp2.setLength(0.75f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.ResourceTypes == null) {
            this.ght = false;
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            this.ght = false;
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        int n = -1;
        float f = Float.MAX_VALUE;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulj && mrn2.ResourceTypes[i] != SFResourceConstants.uni && mrn2.ResourceTypes[i] != SFResourceConstants.ulk || !(mrn2.bldl[i] < f)) continue;
            f = mrn2.bldl[i];
            n = i;
        }
        if (n < 0) {
            this.ght = false;
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        this.gid = mrn2.aghs[n];
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.ghx.getGUID());
        fwz2.acom = true;
        fwz2.nhn = this.gie;
        fwz2.ResourceType = this.gie;
        fwz2.gjm = 1;
        this.ghx.receiveMessage(fwz2);
    }

    private void aaa(fxa fxa2) {
        this.ght = false;
        if (!fxa2.aikt) {
            this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_COULD_NOT_REMOVE_TELEPORTER_ITEM_FROM_BACKPACK, new nlg[]{null});
            return;
        }
        assert (this.gie > 0);
        assert (this.gid != null);
        if (this.gie == SFResourceConstants.vfb) {
            this.abl(this.gid);
        } else if (this.gie == SFResourceConstants.vfc) {
            this.abk(this.gid);
        } else assert (false);
    }

    private void aaa(erz erz2) {
        if (erz2.hqo() == 1) {
            if (erz2.awc() != null && SFClanAccessLevelType.isValidOrdinal(erz2.ava())) {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_CLAN_ACCESS, SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).getAccessLevelNameUtterance(), new nmc(erz2.awc()), new nmc(erz2.avw()), new nmc(erz2.avy()));
            } else {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_NONCLAN_ACCESS, new nmc(erz2.avw()), new nmc(erz2.avy()));
            }
        } else if (erz2.hqo() == 3) {
            if (erz2.awc() != null && SFClanAccessLevelType.isValidOrdinal(erz2.ava())) {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_CLAN_DESTROYED_ENTRANCE, SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).getAccessLevelNameUtterance(), new nmc(erz2.awc()), new nmc(erz2.avw()), new nmc(erz2.avy()));
            } else {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_NONCLAN_DESTROYED_ENTRANCE, new nmc(erz2.avw()), new nmc(erz2.avy()));
            }
        } else if (erz2.hqo() == 2) {
            if (erz2.awc() != null && SFClanAccessLevelType.isValidOrdinal(erz2.ava())) {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_CLAN_DESTROYED_EXIT, SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).getAccessLevelNameUtterance(), new nmc(erz2.awc()), new nmc(erz2.avw()), new nmc(erz2.avy()));
            } else {
                this.ghx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_PLAYER_NONCLAN_DESTROYED_EXIT, new nmc(erz2.avw()), new nmc(erz2.avy()));
            }
        } else assert (false);
    }
}

