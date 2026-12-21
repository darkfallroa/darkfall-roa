// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFNewbieTilesConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class alx
extends cgf {
    public static boolean evr = true;
    private static double evs = 1.0;
    private final SFLawLessTilesConfig evt = SFGamelogicInfo.seu();
    private final aiq evu;
    private double evv = 0.0;
    private SFGamelogicInfo$TileRating evw;
    private SFGamelogicInfo$TileRating anx;
    private String cdeo;
    private int cdep = -1;
    private boolean evx = false;
    private boolean evy = false;
    private boolean evz = false;
    private boolean ewa = false;
    private boolean ewb = false;
    private final qko ckwc;
    private SFGUID cled = null;
    private double clej = 0.0;

    public alx(aiq aiq2) {
        this.evu = aiq2;
        this.ckwc = this.wln();
        if (this.evt.getLawLessTiles() == null || this.evt.getLawLessTiles().isEmpty()) {
            evr = false;
            return;
        }
        this.evv = 0.0;
        evr = this.evt.isSystemEnabled();
        evs = this.evt.getSecondsCheckDelay();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!evr) {
            return;
        }
        if (!this.evu.awu()) {
            return;
        }
        if (this.evu.axi() == null) {
            return;
        }
        if (this.evu.ayw() == null) {
            return;
        }
        this.clej = sFGameTime.TotalTime;
        this.evv -= sFGameTime.FrameTime;
        if (this.evv > 0.0) {
            return;
        }
        this.evv = evs;
        if (this.evu.axi().gdz() == null) {
            return;
        }
        if (this.evu.axi().gdz().gaw() == null) {
            return;
        }
        this.bka();
    }

    public boolean abd(SFVector3 sFVector3) {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        return sFGamelogicInfo$TileRating.ordinal() < SFGamelogicInfo$TileRating.MIDDLE.ordinal();
    }

    public boolean bjw() {
        if (this.evu.axi() == null) {
            return true;
        }
        if (this.evu.axi().gdz() == null) {
            return true;
        }
        return this.abd(this.evu.axi().gdz().gaw());
    }

    public void aef(boolean bl) {
        this.evx = true;
        this.evy = bl;
    }

    public void aaa(gpe gpe2) {
        switch (gpe2.agbd) {
            case 1: {
                this.ewb = true;
                break;
            }
            case 0: {
                this.ewb = false;
            }
        }
    }

    public void bjx() {
        this.evx = false;
    }

    public void aeg(boolean bl) {
        this.evz = true;
        this.ewa = bl;
        this.bka();
    }

    public void bjy() {
        this.evz = false;
    }

    public SFGamelogicInfo$TileRating adf() {
        return this.anx;
    }

    public SFGamelogicInfo$TileRating bjz() {
        return this.evw;
    }

    public String gxp() {
        return this.cdeo;
    }

    public int umr() {
        return this.cdep;
    }

    private qko wln() {
        SFNewbieTilesConfig sFNewbieTilesConfig = SFGamelogicInfo.sev();
        if (sFNewbieTilesConfig == null || !sFNewbieTilesConfig.isInvaderMarkersEnabled()) {
            return null;
        }
        return new qko(new qon(this), sFNewbieTilesConfig.getInvaderRevealDelaySeconds(), sFNewbieTilesConfig.getInvaderPositionUpdateSeconds());
    }

    private void aah(String string, SFVector3 sFVector3) {
        if (this.ckwc == null) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.UNKNOWN;
        if (this.evw != null && this.evw.isCapital()) {
            sFRaceAlliance = SFGamelogicInfo.sev().getCapitalAreaAlliance(string);
        }
        boolean bl = false;
        if (sFRaceAlliance != SFRaceAlliance.UNKNOWN && !qko.abb(this.wlo(), false)) {
            bl = qko.aac(sFRaceAlliance, this.evu.bbc(), this.evu.isLawful(), this.evu.ayv());
        }
        this.ckwc.aaa(this.clej, sFRaceAlliance, bl, sFVector3);
    }

    private boolean wlo() {
        return this.evu.azx() != null && this.evu.azx().isGM();
    }

    public void wlp() {
        if (this.ckwc != null) {
            this.ckwc.reset();
        }
    }

    void aaa(SFRaceAlliance sFRaceAlliance, SFVector3 sFVector3, int n) {
        if (this.evu.getMessageDelegator() == null) {
            nhv.aav(5, "SFLawLessTileManager", "sendInvaderMarker() no message delegator");
            return;
        }
        if (this.cled == null) {
            this.cled = this.evu.getMessageDelegator().kbu();
        }
        gwz gwz2 = (gwz)this.evu.getMessageDelegator().aap(11119, this.evu.getGUID(), net.bpgu);
        gwz2.pjv = this.cled;
        gwz2.Position = sFVector3 != null ? new SFVector3(sFVector3) : new SFVector3();
        gwz2.ResourceType = SFResourceConstants.coof;
        gwz2.DisplayName = "";
        gwz2.ajwp = n;
        if (sFRaceAlliance != null && sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
            gwz2.aad(sFRaceAlliance);
        }
        this.evu.getMessageDelegator().abd(gwz2);
    }

    private void bka() {
        boolean bl;
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating;
        if (this.evu == null || !this.evu.awu() || this.evu.axi() == null || this.evu.axi().gdz() == null) {
            return;
        }
        this.evv = evs;
        SFVector3 sFVector3 = this.evu.axi().gdz().gaw();
        if (sFVector3 == null) {
            nhv.aav(5, "SFLawLessTileManager", "checkPosition() TileID POSITION IS NULL!");
            assert (false);
            return;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            nhv.aav(5, "SFLawLessTileManager", "checkPosition() TileID == null for this position: " + String.valueOf(sFVector3));
            this.evu.abh(-1, false);
            return;
        }
        this.cdeo = string;
        this.cdep = qci.akr(qcg.cbc(string), qcg.cbd(string));
        this.evw = sFGamelogicInfo$TileRating = SFGamelogicInfo.brb(string.toLowerCase());
        this.aah(string, sFVector3);
        if (this.ewb) {
            sFGamelogicInfo$TileRating = sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.CAPITAL) ? SFGamelogicInfo$TileRating.CAPITAL_NPC : SFGamelogicInfo$TileRating.LAWFUL_NPC;
        } else if (this.evz) {
            sFGamelogicInfo$TileRating = sFGamelogicInfo$TileRating.isLawful() ? (this.ewa ? SFGamelogicInfo$TileRating.LAWFUL_PLAYER_CITY : SFGamelogicInfo$TileRating.LAWFUL_PLAYER_CITY_UNWELCOME) : (this.ewa ? SFGamelogicInfo$TileRating.LAWLESS_PLAYER_CITY : SFGamelogicInfo$TileRating.LAWLESS_PLAYER_CITY_UNWELCOME);
        }
        if (this.evx) {
            sFGamelogicInfo$TileRating = this.evw.isLawful() ? SFGamelogicInfo$TileRating.LAWFUL_VILLAGE : SFGamelogicInfo$TileRating.LAWLESS_VILLAGE;
        }
        this.evu.abh(this.cdep, sFGamelogicInfo$TileRating.isBlueZone());
        SFAlignmentHandler sFAlignmentHandler = this.evu.ayw();
        if (sFAlignmentHandler == null) {
            return;
        }
        boolean bl2 = bl = sFAlignmentHandler.aqm().dbk || sFAlignmentHandler.aqm().dbj;
        if (!bl && sFGamelogicInfo$TileRating == this.anx && this.evu.axp().adj(9843) == sFGamelogicInfo$TileRating.ordinal()) {
            return;
        }
        this.anx = sFGamelogicInfo$TileRating;
        this.evu.axp().aam(9843, this.anx.ordinal());
        sFAlignmentHandler.aad(this.evw);
        boolean bl3 = sFAlignmentHandler.aqf() >= 0 && !SFDarkfallConstants$PvpFlag.isHostile(this.evu.ayu());
        switch (sFGamelogicInfo$TileRating) {
            case CAPITAL: {
                sFAlignmentHandler.acg(bl3);
                break;
            }
            case CAPITAL_NPC: {
                sFAlignmentHandler.ach(bl3);
                break;
            }
            case LAWFUL: {
                sFAlignmentHandler.acm(bl3);
                break;
            }
            case LAWFUL_NPC: {
                sFAlignmentHandler.aci(bl3);
                break;
            }
            case LAWFUL_DUNGEON: {
                sFAlignmentHandler.acj(bl3);
                break;
            }
            case MIDDLE: {
                sFAlignmentHandler.ack(bl3);
                break;
            }
            case LAWLESS: {
                sFAlignmentHandler.acf(false);
                break;
            }
            case LAWLESS_DUNGEON: {
                sFAlignmentHandler.acl(false);
                break;
            }
            case LAWFUL_PLAYER_CITY: {
                sFAlignmentHandler.acn(this.ewa);
                break;
            }
            case LAWLESS_PLAYER_CITY: {
                sFAlignmentHandler.aco(this.ewa);
                break;
            }
            case LAWFUL_VILLAGE: {
                sFAlignmentHandler.acp(this.evy);
                break;
            }
            case LAWLESS_VILLAGE: {
                sFAlignmentHandler.acq(this.evy);
                break;
            }
        }
    }
}

