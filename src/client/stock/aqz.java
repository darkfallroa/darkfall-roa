// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.SortedMap;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aqz
extends aqs {
    private static final boolean gad = false;
    private static final boolean gae = false;
    private SFGUID gaf = null;
    private SFVector3 gag = null;
    private SFVector3 gah = null;
    private SFVector3 gai = null;
    private SFVector3 gaj = null;
    private SFVector3[] gak = null;
    private SFGUID[] gal = null;
    private boolean gam = false;
    private int gan = -1;
    private String gao = null;
    private boolean gap = false;
    private boolean gaq = false;
    private boolean gar = false;
    private boolean gas = false;
    public static final int gat = 1;
    private static final int gau = 2;
    private static final int gav = 3;
    private static final int gaw = 4;
    private static final int gax = 5;
    private static final int gay = 6;
    private static final int cchi = 7;
    private static final int gaz = 1;
    private int gba = -1;
    private SFGUID[] gbb = null;
    private int gbc = -1;
    private boolean gbd = true;
    private static final int gbe = 0;
    private static final int gbf = 1;
    private static final int gbg = 2;
    private static final int gbh = 3;
    private static final int gbi = 4;
    private static final int gbj = 5;
    private static final int gbk = 6;
    private int gbl = 0;
    private int gbm = 0;
    private boolean gbn = false;
    private boolean gbo = false;
    private bgw evf = null;
    private static final int gbp = 1;
    private static final int gbq = 2;
    private boolean gbr = false;
    private boolean cchj = false;
    private String cchk = null;
    private SFGUID cchl = null;
    private SFVector3 cchm = null;
    private long cchn = 0L;
    private SFGUID cjmy = null;
    private long ccho = 0L;
    private boolean cchp = false;
    private String cchq = null;

    public aqz(aiq aiq2) {
        super(aiq2);
    }

    private boolean bvc() {
        return this.gan == 3;
    }

    private boolean bvd() {
        return this.gan == 7;
    }

    private boolean bve() {
        return this.bvf() || this.bvg() || this.bvh();
    }

    private boolean bvf() {
        return this.gan == 5;
    }

    private boolean bvg() {
        return this.gan == 6;
    }

    private boolean bvh() {
        return this.gan == 1;
    }

    private boolean bvi() {
        return this.gan == 2;
    }

    private boolean bvj() {
        return this.gan == 8;
    }

    private boolean bvk() {
        return this.gan == 4;
    }

    private void biv() {
        this.gaq = false;
        this.gar = false;
        this.gbr = false;
        if (this.fxz.awu()) {
            this.aeq(false);
        }
        this.gbl = 0;
        this.gbc = 0;
    }

    public void bvl() {
        if (this.gaq) {
            return;
        }
        if ((this.bve() || this.bvd()) && !this.fxz.isLawful()) {
            this.bvm();
        } else if (this.bvd() && this.fxz.aqf() < SFGamelogicInfo.sdx().getBindToBindStoneAlignmentRequirement()) {
            this.bvm();
        } else if (this.bve() && this.fxz.aqf() < 0) {
            this.bvm();
        } else if (this.bvf() && this.fxz.aqf() < 0) {
            this.bvm();
        } else if (this.bvi() && this.fxz.aqf() < -1000) {
            this.bvm();
        }
    }

    public void aap(SFGUID sFGUID, SFGUID sFGUID2) {
        if (SFGUID.equal(sFGUID, sFGUID2)) {
            return;
        }
        if (this.bvc()) {
            this.bvm();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17410: {
                eok eok2 = (eok)sFMessageBase;
                if (eok2.hqo() == 1) {
                    this.aaa((eok)sFMessageBase);
                    break;
                }
                if (eok2.hqo() == 2) {
                    this.aab((eok)sFMessageBase);
                    break;
                }
                assert (false) : "Unknown tag!";
                break;
            }
            case 17419: {
                eov eov2 = (eov)sFMessageBase;
                if (eov2.hqo() == 7) {
                    this.aab(eov2);
                    break;
                }
                this.aaa(eov2);
                break;
            }
            case 13857: {
                this.aaa((eza)sFMessageBase);
                break;
            }
            case 17421: {
                this.aaa((eox)sFMessageBase);
                break;
            }
            case 17422: {
                this.aaa((epd)sFMessageBase);
                break;
            }
            case 17423: {
                this.aaa((epi)sFMessageBase);
                break;
            }
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            case 17425: {
                this.aaa((eop)sFMessageBase);
                break;
            }
            case 17429: {
                this.aaa((eph)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 17434: {
                this.aaa((eot)sFMessageBase);
                break;
            }
            case 17427: {
                if (this.cchj) {
                    this.aab((eoz)sFMessageBase);
                    break;
                }
                if (!this.cchp) break;
                this.aac((eoz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(gxy gxy2) {
        switch (gxy2.lpc()) {
            case 1: {
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                break;
            }
            case 6: {
                break;
            }
        }
        assert (false);
        this.gaq = false;
        this.gbl = 0;
        this.bvm();
    }

    private void aaa(eop eop2) {
        if (eop2.afsc == 1) {
            this.gaf = eop2.aej();
            this.gam = eop2.qvt;
            this.gag = eop2.jmx;
            this.gao = eop2.gao;
            this.gan = eop2.gan;
            assert (this.gbn);
        } else {
            this.gbl = 0;
            this.bvm();
        }
    }

    private void aaa(eot eot2) {
        if (eot2.afsc == 1) {
            this.gaf = eot2.aej();
            this.gam = eot2.qvt;
            this.gag = eot2.jmx;
            this.gao = eot2.gao;
            this.gan = eot2.gan;
        } else {
            this.gbl = 0;
            this.bvm();
        }
    }

    public void lyb() {
        String string;
        SFVector3 sFVector3 = this.fxz.axi() != null && this.fxz.axi().gdz() != null ? this.fxz.axi().gdz().gaw() : null;
        String string2 = string = sFVector3 != null ? SFDarkfallConfig.ajj(sFVector3) : null;
        if (!SFDarkfallConstants.byx(string)) {
            nhv.aav(5, "SFSpawnPersistenceInfo", "startTutorialIslandExit() Refused for PSO " + String.valueOf(this.fxz.getGUID()) + " - not standing on an exit-portal tile (tile=" + string + "). No state was changed.");
            return;
        }
        if (this.cchj) {
            if (System.currentTimeMillis() <= this.cchn) {
                return;
            }
            this.byy("capital lookup still pending after 10000 ms (lookup response lost?)");
            return;
        }
        String string3 = SFDarkfallConstants.afx(this.fxz.axu());
        if (string3 == null) {
            nhv.aav(5, "SFSpawnPersistenceInfo", "startTutorialIslandExit() No racial-capital bindstone mapped for race " + this.fxz.axu() + ". Aborting exit.");
            return;
        }
        if (this.cjmy != null) {
            return;
        }
        bko bko2 = new bko();
        SFChatEntryConfig sFChatEntryConfig = bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TUTORIAL_EXIT_CONFIRM, SFChatConstants$ChatNotificationType.NOTIFICATION_TUTORIAL_EXIT_CONFIRM.ordinal());
        String string4 = (sFChatEntryConfig == null ? bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TUTORIAL_EXIT_CONFIRM, -1, new nlg[0]) : bko2.aaa(sFChatEntryConfig, new nlg[0])).fjh();
        double d = this.MessageDelegator.fcs().TotalTime + 30.0;
        bpy bpy2 = new bpy(this.MessageDelegator.kbu(), d, string4, SFConfirmationDialogConstants.cjof);
        SFGUID sFGUID = net.aal(net.nlu, this.fxz.axt(), this.fxz.getGUID().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.fxz.getGUID(), sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.cjmy = bpy2.mew;
    }

    private void cfh(String string) {
        if (nju.cjmg && nju.cjmn != null && !nju.cjmn.trim().equals("")) {
            this.cfi(string);
            return;
        }
        this.cchj = true;
        this.cchn = System.currentTimeMillis() + 10000L;
        this.cchk = string;
        this.cchl = null;
        this.cchm = null;
        eou eou2 = (eou)this.MessageDelegator.aap(17418, this.getGUID(), net.bpgq);
        eou2.gao = string;
        eou2.blt(7);
        this.MessageDelegator.abd(eou2);
        eoy eoy2 = (eoy)this.MessageDelegator.aap(17426, this.getGUID(), net.bpgq);
        eoy2.gao = string;
        this.MessageDelegator.abd(eoy2);
    }

    private void aab(eov eov2) {
        if (!this.cchj) {
            return;
        }
        if (eov2.jmw == null) {
            this.byy("capital bindstone GUID for '" + this.cchk + "' could not be resolved (stone not registered - is its tile hosted?)");
            return;
        }
        this.cchl = eov2.jmw;
        this.lyc();
    }

    private void aab(eoz eoz2) {
        if (!this.cchj) {
            return;
        }
        if (this.cchk == null || !this.cchk.equals(eoz2.gao)) {
            return;
        }
        if (eoz2.Position == null) {
            this.byy("capital bindstone position for '" + this.cchk + "' could not be resolved (stone not registered - is its tile hosted?)");
            return;
        }
        this.cchm = eoz2.Position;
        this.lyc();
    }

    private void byy(String string) {
        this.cchj = false;
        this.cchn = 0L;
        this.cchk = null;
        this.cchl = null;
        this.cchm = null;
        nhv.aav(5, "SFSpawnPersistenceInfo", "abortTutorialIslandExit() " + string + ". Aborting exit for PSO " + String.valueOf(this.fxz.getGUID()) + " - character left unchanged.");
        this.bzf("The portal flares briefly, but its destination cannot be reached right now.");
    }

    private void bzf(String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.fxz.getGUID());
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private void lyc() {
        Cloneable cloneable;
        if (!this.cchj || this.cchl == null || this.cchm == null) {
            return;
        }
        this.cchj = false;
        this.cchn = 0L;
        SFGUID sFGUID = this.cchl;
        SFVector3 sFVector3 = this.cchm;
        String string = this.cchk;
        this.cchk = null;
        this.cchl = null;
        this.cchm = null;
        SFGUID sFGUID2 = this.gaf;
        SFGUID sFGUID3 = this.fxz.getGUID();
        String string2 = this.gao;
        if (sFGUID2 != null && !sFGUID2.equals(sFGUID)) {
            cloneable = (eoi)this.MessageDelegator.aap(17417, this.getGUID(), sFGUID2);
            cloneable.esz = this.fxz.auz();
            cloneable.dbz = sFGUID3;
            this.MessageDelegator.abd((SFMessageBase)cloneable);
        }
        this.ahu(sFGUID);
        this.aeo(string);
        this.ajy(6);
        this.aep(false);
        this.aeq(false);
        this.abi(sFVector3);
        this.abh(sFVector3);
        this.fxz.ayo().ajl(21039);
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.act(this.fxz.ayo().btz());
        }
        nhv.aav(3, "SFSpawnPersistenceInfo", "tryCompleteTutorialIslandExit() PSO " + String.valueOf(sFGUID3) + " (race=" + this.fxz.axu() + ") departed '" + string2 + "' via the tutorial island exit portal, now bound to '" + string + "' at " + String.valueOf(sFVector3) + ".");
        cloneable = net.bmr(sFGUID3);
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.getGUID(), (SFGUID)cloneable);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = rdm.aml(sFVector3);
        this.MessageDelegator.abd(gxm2);
    }

    private void cfi(String string) {
        Object object;
        SFGUID sFGUID = this.gaf;
        SFGUID sFGUID2 = this.fxz.getGUID();
        String string2 = this.gao;
        if (sFGUID != null) {
            object = (eoi)this.MessageDelegator.aap(17417, this.getGUID(), sFGUID);
            ((eoi)object).esz = this.fxz.auz();
            ((eoi)object).dbz = sFGUID2;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        this.cfj(string);
        object = new qwj();
        ((qwj)object).dfe = this.fxz.getGUID().getObjectSpaceGUID();
        ((qwj)object).cjak = nju.cjmo;
        ((qwj)object).cjlq = "TUTORIAL_GRADUATION:" + string;
        ((qwj)object).cjby = -1;
        this.fxz.aab((qwj)object);
        nhv.aav(3, "SFSpawnPersistenceInfo", "completeTutorialIslandExitOnInstance() PSO " + String.valueOf(sFGUID2) + " (race=" + this.fxz.axu() + ") graduated from '" + string2 + "' on this tutorial instance, now bound by NAME to '" + string + "' - returning to live at " + nju.cjmn + ".");
        if (!this.fxz.cey(nju.cjmn)) {
            nhv.aav(5, "SFSpawnPersistenceInfo", "completeTutorialIslandExitOnInstance() beginReturnToLive REFUSED for PSO " + String.valueOf(sFGUID2) + " - the character remains on the instance (graduated state is already persisted; a relog will route them to live).");
        }
    }

    public void cfj(String string) {
        this.ahu(null);
        this.aeo(string);
        this.ajy(6);
        this.aep(false);
        this.aeq(false);
        this.abi(new SFVector3());
        this.abh(new SFVector3());
        this.fxz.ayo().ajl(21039);
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.act(this.fxz.ayo().btz());
        }
    }

    public void evf(int n) {
        if (!this.bvg()) {
            return;
        }
        String string = SFDarkfallConstants.afx(n);
        if (string == null || string.equalsIgnoreCase(this.bvv())) {
            return;
        }
        String string2 = this.bvv();
        SFGUID sFGUID = this.bvx();
        if (sFGUID != null) {
            eoi eoi2 = (eoi)this.MessageDelegator.aap(17417, this.getGUID(), sFGUID);
            eoi2.esz = this.fxz.auz();
            eoi2.dbz = this.fxz.getGUID();
            this.MessageDelegator.abd(eoi2);
        }
        this.ahu(null);
        this.aeo(string);
        this.ajy(6);
        this.aep(false);
        this.abh(new SFVector3());
        nhv.aav(3, "SFSpawnPersistenceInfo", "rebindCapitalAfterRaceChange() PSO " + String.valueOf(this.fxz.getGUID()) + " changed race to " + n + ": capital bind moved from '" + string2 + "' to '" + string + "'.");
    }

    public boolean brw(SFGUID sFGUID) {
        return this.cjmy != null && this.cjmy.equals(sFGUID);
    }

    public void aaf(ffd ffd2) {
        String string;
        this.cjmy = null;
        if (ffd2.ahcs instanceof bqb) {
            return;
        }
        if (!(ffd2.ahcs instanceof bqa)) {
            return;
        }
        if (((bqa)ffd2.ahcs).mfe != 0) {
            return;
        }
        SFVector3 sFVector3 = this.fxz.axi() != null && this.fxz.axi().gdz() != null ? this.fxz.axi().gdz().gaw() : null;
        String string2 = string = sFVector3 != null ? SFDarkfallConfig.ajj(sFVector3) : null;
        if (!SFDarkfallConstants.byx(string)) {
            nhv.aav(3, "SFSpawnPersistenceInfo", "handleTutorialExitConfirmationResponse() PSO " + String.valueOf(this.fxz.getGUID()) + " accepted the exit but is no longer on an exit-portal tile (" + string + ") - not departing.");
            return;
        }
        String string3 = SFDarkfallConstants.afx(this.fxz.axu());
        if (string3 == null) {
            return;
        }
        this.cfh(string3);
    }

    public void vtn() {
        this.gbo = false;
        this.bvs();
    }

    public void ukm() {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.fxz.getGUID());
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly("The isle is closed to you.")};
        this.MessageDelegator.abd(euj2);
        SFVector3 sFVector3 = this.bvy();
        if (sFVector3 != null) {
            this.alg(sFVector3);
            return;
        }
        String string = SFDarkfallConstants.afx(this.fxz.axu());
        if (string == null) {
            nhv.aav(5, "SFSpawnPersistenceInfo", "ejectFromTutorialIsland() No cached bind position and no racial-capital mapped for race " + this.fxz.axu() + ". PSO " + String.valueOf(this.fxz.getGUID()) + " NOT teleported this tick.");
            return;
        }
        this.cchp = true;
        this.cchq = string;
        eoy eoy2 = (eoy)this.MessageDelegator.aap(17426, this.getGUID(), net.bpgq);
        eoy2.gao = string;
        this.MessageDelegator.abd(eoy2);
    }

    private void aac(eoz eoz2) {
        if (!this.cchp) {
            return;
        }
        if (this.cchq == null || !this.cchq.equals(eoz2.gao)) {
            return;
        }
        this.cchp = false;
        this.cchq = null;
        if (eoz2.Position == null) {
            nhv.aav(5, "SFSpawnPersistenceInfo", "handleTutorialIslandEjectionFallbackPositionResponse() Could not resolve fallback capital bindstone '" + eoz2.gao + "'. PSO " + String.valueOf(this.fxz.getGUID()) + " NOT teleported.");
            return;
        }
        this.alg(eoz2.Position);
    }

    private void alg(SFVector3 sFVector3) {
        SFGUID sFGUID = net.bmr(this.fxz.getGUID());
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.getGUID(), sFGUID);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = rdm.aml(sFVector3);
        this.MessageDelegator.abd(gxm2);
        nhv.aav(3, "SFSpawnPersistenceInfo", "teleportToPositionForTutorialIslandEjection() PSO " + String.valueOf(this.fxz.getGUID()) + " ejected from the tutorial island to " + String.valueOf(sFVector3) + ".");
    }

    private void aaa(eph eph2) {
        if (eph2.afsc == 1) {
            this.gaf = eph2.aej();
            this.gam = eph2.qvt;
            this.gag = eph2.jmx;
            this.gao = eph2.gao;
            this.gan = eph2.gan;
            assert (this.gbn);
            if (this.gbn) {
                this.gbo = true;
            }
        } else {
            this.gbo = true;
            this.gbn = false;
            this.gaq = false;
            this.bvm();
        }
    }

    private void aaa(eok eok2) {
        if (eok2.afsc == 1) {
            if ("Dawnshore".equals(eok2.gao) && (this.fxz.ayo().bug().contains(21039) || !"Dawnshore".equals(this.bvv()))) {
                nhv.aav(5, "SFSpawnPersistenceInfo", "handleBindStoneAquireNewResponse() Refusing bind-acquire response for '" + eok2.gao + "' - PSO " + String.valueOf(this.fxz.getGUID()) + " either already departed via the tutorial island exit portal or is not an island resident (current bind '" + this.bvv() + "').");
                this.gaq = false;
                return;
            }
            if (!this.bvk()) {
                if (this.gaf != null && !this.gaf.equals(eok2.aej())) {
                    eoi eoi2 = (eoi)this.MessageDelegator.aap(17417, this.getGUID(), this.gaf);
                    eoi2.esz = this.fxz.auz();
                    eoi2.dbz = this.fxz.getGUID();
                    this.MessageDelegator.abd(eoi2);
                }
            } else if (this.gaf != null) {
                epf epf2 = (epf)this.MessageDelegator.aap(17430, this.getGUID(), this.gaf);
                epf2.esz = this.fxz.auz();
                epf2.dbz = this.fxz.getGUID();
                epf2.afss = this.bvv();
                this.MessageDelegator.abd(epf2);
            }
            this.aac(eok2);
            this.biv();
            return;
        }
        if (this.gar) {
            this.bvm();
        } else {
            this.gaq = false;
        }
        if (eok2.afsc == 5 && "Dawnshore".equals(eok2.gao)) {
            this.aac(eok2);
            return;
        }
        this.aad(eok2);
    }

    private void aab(eok eok2) {
        assert (this.gbl != 0);
        if (eok2.afsc == 1) {
            if (this.gaf != null && !this.gaf.equals(eok2.aej())) {
                eoi eoi2 = (eoi)this.MessageDelegator.aap(17417, this.getGUID(), this.gaf);
                eoi2.esz = this.fxz.auz();
                eoi2.dbz = this.fxz.getGUID();
                this.MessageDelegator.abd(eoi2);
            }
            this.aac(eok2);
            this.biv();
            return;
        }
        ++this.gbc;
        if (this.gbc < this.gbb.length) {
            eoj eoj2 = (eoj)this.MessageDelegator.aap(17409, this.getGUID(), this.gbb[this.gbc]);
            eoj2.blt(2);
            eoj2.ciq(this.fxz.aqf());
            eoj2.bgd(this.fxz.getGUID());
            eoj2.bge(this.fxz.auz());
            eoj2.cir(this.fxz.axu());
            eoj2.avl(this.fxz.ayv());
            eoj2.avk(this.fxz.isLawful());
            eoj2.avf(true);
            this.MessageDelegator.abd(eoj2);
        } else {
            this.bvn();
        }
    }

    private void aaa(epd epd2) {
        boolean bl = false;
        if (this.gaf == null) {
            return;
        }
        if (!this.gaf.equals(epd2.jmw)) {
            return;
        }
        String string = SFGamelogicInfo.ajs(this.gag);
        if (string == null) {
            string = "Unknown";
        }
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(epd2.gao);
        if (epd2.gan == 7 && this.fxz.aww() && this.gah != null && this.gag != null && this.gah.distanceLength(this.gag) < SFGamelogicInfo.sdx().getFactionStoneBindLostRelocateCampPositionRange()) {
            this.gbr = true;
        }
        if (epd2.afsp == 13 && epd2.gan != 7) {
            nmc nmc4 = null;
            nmc4 = epd2.afsq != null ? new nmc(epd2.afsq) : new nmc("Unknown");
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CLAN_KICKED, nmc3, nmc2, nmc4);
            bl = true;
        } else {
            nmc nmc5 = new nmc(cqz.bhw(epd2.afsp));
            this.aad(switch (epd2.gan) {
                case 2, 8 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CHAOS_LOST;
                case 3 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CLAN_LOST;
                case 4 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_SIEGE_LOST;
                case 6 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CAPITAL_LOST;
                case 1 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_GREATER_LOST;
                case 5 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_LESSER_LOST;
                case 7 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_FACTION_LOST;
                default -> {
                    if (!gbs) {
                        throw new AssertionError();
                    }
                    yield SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CHAOS_LOST;
                }
            }, nmc3, nmc2, nmc5);
        }
        if (!bl) {
            this.bvm();
        } else if (this.gbl == 0) {
            this.gbl = 1;
            this.bvm();
            this.bvn();
        } else {
            this.bvm();
        }
    }

    private void bvm() {
        this.gar = true;
        if (this.gaq) {
            return;
        }
        this.gaq = true;
        if (this.gbl == 0) {
            if (!this.fxz.isLawful()) {
                this.gbl = 6;
                eow eow2 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
                eow2.gan = 8;
                eow2.aauz = this.fxz.axu();
                this.MessageDelegator.abd(eow2);
                return;
            }
            if (this.fxz.aqf() >= 0) {
                this.gbl = 4;
                eow eow3 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
                eow3.gan = 6;
                eow3.aauz = this.fxz.axu();
                this.MessageDelegator.abd(eow3);
            } else if (this.fxz.aqf() >= 0) {
                this.gbl = 2;
                eow eow4 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
                eow4.gan = 1;
                eow4.aauz = this.fxz.axu();
                this.MessageDelegator.abd(eow4);
            } else if (this.fxz.aqf() >= 0) {
                this.gbl = 5;
                eow eow5 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
                eow5.gan = 5;
                eow5.aauz = this.fxz.axu();
                this.MessageDelegator.abd(eow5);
            } else {
                this.gbl = 6;
                eow eow6 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
                eow6.gan = 8;
                eow6.aauz = this.fxz.axu();
                this.MessageDelegator.abd(eow6);
            }
        }
    }

    private void bvn() {
        assert (this.gbl != 0);
        if (this.gbl == 0) {
            this.gbl = 1;
        }
        if (this.gbl == 1) {
            this.gbl = this.fxz.aqf() >= 0 ? 4 : (this.fxz.aqf() >= 0 ? 2 : (this.fxz.aqf() >= 0 ? 5 : 6));
        } else if (this.gbl == 4) {
            this.gbl = this.fxz.aqf() >= 0 ? 2 : (this.fxz.aqf() >= 0 ? 5 : 6);
        } else if (this.gbl == 2) {
            this.gbl = this.fxz.aqf() >= 0 ? 5 : 6;
        } else if (this.gbl == 5) {
            this.gbl = 6;
        } else if (this.gbl == 6) {
            this.gbl = 3;
        } else assert (false) : "Can't change stage from chaosstones!";
        eow eow2 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
        eow2.aauz = this.fxz.axu();
        switch (this.gbl) {
            case 4: {
                eow2.gan = 6;
                break;
            }
            case 2: {
                eow2.gan = 1;
                break;
            }
            case 5: {
                eow2.gan = 5;
                break;
            }
            case 6: {
                eow2.gan = 8;
                break;
            }
            case 3: {
                eow2.gan = 2;
                break;
            }
            default: {
                assert (false) : "Can't change";
                break;
            }
        }
        this.MessageDelegator.abd(eow2);
    }

    public void bvo() {
        this.gas = true;
        if (this.gbm == 0) {
            this.gbm = 1;
            if (this.fxz.auz() != null) {
                eyz eyz2 = (eyz)this.MessageDelegator.aap(13856, this.GUID, this.fxz.auz());
                eyz2.nhn = 5;
                this.MessageDelegator.abd(eyz2);
                return;
            }
        } else {
            eow eow2 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
            eow2.gan = 8;
            eow2.aauz = this.fxz.axu();
            eow2.afsj = this.fxz.ayu();
            eow2.afsk = this.fxz.aqf();
            eow2.afsi = this.fxz.axi().gdz().gaw();
            if (this.gbm == 1) {
                this.gbm = 6;
                eow2.gan = 6;
            } else {
                this.gbm = 3;
                eow2.gan = 3;
            }
            this.MessageDelegator.abd(eow2);
        }
    }

    public SFVector3 bvp() {
        return this.gaj;
    }

    public void bvq() {
        this.gaj = null;
        this.gbm = 0;
    }

    public boolean bvr() {
        return !this.gaq && !this.gar;
    }

    public void abg(SFVector3 sFVector3) {
        this.gah = sFVector3;
        this.aeq(true);
    }

    public void aht(SFGUID sFGUID) {
        if (this.gaq) {
            return;
        }
        this.gaq = true;
        eoj eoj2 = (eoj)this.MessageDelegator.aap(17409, this.getGUID(), sFGUID);
        eoj2.blt(1);
        eoj2.ciq(this.fxz.aqf());
        eoj2.bgd(this.fxz.getGUID());
        eoj2.bge(this.fxz.auz());
        eoj2.cir(this.fxz.axu());
        eoj2.avl(this.fxz.ayv());
        eoj2.avk(this.fxz.isLawful());
        eoj2.avf(true);
        this.MessageDelegator.abd(eoj2);
    }

    private void aaa(epi epi2) {
        assert (epi2.jmw != null);
        this.aht(epi2.jmw);
    }

    private void aac(eok eok2) {
        this.gaf = eok2.aej();
        this.gam = eok2.qvt;
        this.gag = eok2.jmx;
        this.gao = eok2.gao;
        this.gan = eok2.gan;
        if (this.gbn) {
            this.gbo = true;
        }
        this.gbn = false;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aaa(new mcl(this));
        }
        nmc nmc2 = new nmc(this.gao);
        String string = SFGamelogicInfo.ajs(this.gag);
        if (string == null) {
            string = "Unknown";
        }
        nmc nmc3 = new nmc(string);
        this.aad(switch (this.gan) {
            case 3 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CLAN_BOUND;
            case 4 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_SIEGE_BOUND;
            case 6 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CAPITAL_BOUND;
            case 1 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_GREATER_BOUND;
            case 5 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_LESSER_BOUND;
            case 7 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_FACTION_BOUND;
            case 2, 8 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CHAOS_BOUND;
            default -> {
                if (!gbs) {
                    throw new AssertionError();
                }
                yield SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CHAOS_BOUND;
            }
        }, nmc2, nmc3);
        this.bjp();
        if (this.gbr) {
            this.abi(this.gag);
            this.gbr = false;
        }
    }

    private void aad(eok eok2) {
        nmc nmc2 = new nmc(eok2.gao);
        nmc nmc3 = new nmc(cqz.bhw(eok2.afsc));
        this.aad(switch (eok2.gan) {
            case 3 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CLAN_UNAVAILABLE;
            case 6 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CAPITAL_UNAVAILABLE;
            case 1 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_GREATER_UNAVAILABLE;
            case 5 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_LESSER_UNAVAILABLE;
            case 2, 8 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CHAOS_UNAVAILABLE;
            case 4 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_SIEGESTONE_UNAVAILABLE;
            case 7 -> SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_FACTIONSTONE_UNAVAILABLE;
            default -> {
                if (!gbs) {
                    throw new AssertionError();
                }
                yield SFChatConstants$ChatNotificationType.NOTIFICATION_BINDSTONE_CHAOS_BOUND;
            }
        }, nmc2, nmc3);
    }

    private void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (this.fxz != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.GUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.fxz.receiveMessage(euj2);
    }

    private void bjq() {
        if (this.evf == null) {
            return;
        }
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), this.fxz.getGUID());
        enq2.afrk = this.evf.ID;
        enq2.nhn = 2;
        this.fxz.receiveMessage(enq2);
        this.evf = null;
    }

    private void bjp() {
        if (!this.fxz.awu()) {
            return;
        }
        if (this.gag == null) {
            return;
        }
        if (this.gao == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        this.bjq();
        if ("Dawnshore".equals(this.gao) && !rep.wmo()) {
            return;
        }
        assert (this.MessageDelegator != null) : "MessageDelegator is null!. GUID = " + String.valueOf(this.GUID);
        assert (this.fxz != null);
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.fxz.getGUID());
        enm2.Position = this.gag;
        enm2.gnq = this.gao;
        enm2.ResourceType = SFResourceConstants.vba;
        enm2.gnr = false;
        enm2.nhn = 1;
        this.fxz.receiveMessage(enm2);
    }

    private void aaa(enr enr2) {
        if (enr2.hqo() == 2) {
            if (enr2.ago != 3) {
                return;
            }
            return;
        }
        if (enr2.hqo() == 1) {
            this.bjq();
            if (enr2.ago != 2) {
                assert (false);
                return;
            }
            assert (enr2.dsi != null);
            assert (enr2.dsi.length == 1);
            this.evf = enr2.dsi[0];
            return;
        }
        assert (false);
    }

    public void bvs() {
        this.gbn = true;
        if (this.bvi() || this.bvh() || this.bvf() || this.bvg() || this.bvj()) {
            this.gaf = null;
            this.bvt();
        } else if (this.bvc()) {
            assert (this.bvc());
            eoo eoo2 = (eoo)this.MessageDelegator.aap(17424, this.getGUID(), this.gaf);
            eoo2.blt(3);
            eoo2.ciq(this.fxz.aqf());
            eoo2.bgd(this.fxz.getGUID());
            eoo2.bge(this.fxz.auz());
            eoo2.avf(true);
            this.MessageDelegator.abd(eoo2);
        } else if (this.bvd()) {
            eos eos2 = (eos)this.MessageDelegator.aap(17433, this.getGUID(), this.gaf);
            eos2.esz = this.fxz.auz();
            eos2.dbz = this.fxz.getGUID();
            eos2.aauz = this.fxz.axu();
            eos2.fxx = this.fxz.isLawful();
            eos2.afsb = this.fxz.ayv();
            eos2.dak = this.fxz.aqf();
            eos2.avf(true);
            this.MessageDelegator.abd(eos2);
        } else if (this.bvk()) {
            epg epg2 = (epg)this.MessageDelegator.aap(17428, this.getGUID(), this.gaf);
            epg2.blt(4);
            epg2.ciy(this.fxz.aqf());
            epg2.bgg(this.fxz.getGUID());
            epg2.bgh(this.fxz.auz());
            epg2.aum(this.bvv());
            epg2.avf(true);
            this.MessageDelegator.abd(epg2);
        } else {
            this.gbn = false;
            this.gbo = true;
            nhv.aav(5, "SFSpawnPersistenceInfo", "initializePlayer(): Can't figure out bindstone. GUID=" + String.valueOf(this.gaf) + " PSOGUID=" + String.valueOf(this.bte().getGUID()));
        }
    }

    private void bvt() {
        assert (this.gao != null);
        this.gaq = true;
        eou eou2 = (eou)this.MessageDelegator.aap(17418, this.getGUID(), net.bpgq);
        eou2.gao = this.gao;
        this.MessageDelegator.abd(eou2);
    }

    private void aaa(eov eov2) {
        if (eov2.jmw != null) {
            this.gaq = true;
            eoj eoj2 = (eoj)this.MessageDelegator.aap(17409, this.getGUID(), eov2.jmw);
            eoj2.blt(1);
            eoj2.ciq(this.fxz.aqf());
            eoj2.bgd(this.fxz.getGUID());
            eoj2.cir(this.fxz.axu());
            eoj2.avl(this.fxz.ayv());
            eoj2.avk(this.fxz.isLawful());
            if (this.fxz.auz() == null) {
                eoj2.bge(net.bovv);
            } else {
                eoj2.bge(this.fxz.auz());
            }
            eoj2.avf(true);
            this.MessageDelegator.abd(eoj2);
        } else if (this.wmg()) {
            this.gaq = false;
            this.gbn = false;
            this.gbo = true;
        } else {
            this.gaq = false;
            this.bvm();
        }
    }

    private boolean wmg() {
        return "Dawnshore".equals(this.gao) && !rep.wmo() && ahz.pes() && this.fxz.ayo() != null && !this.fxz.ayo().eva(21039);
    }

    private void aaa(eza eza2) {
        Cloneable cloneable;
        if (eza2.agmd == null || eza2.agmd.length < 1) {
            if (this.gas) {
                this.bvo();
            } else {
                this.bvn();
            }
            return;
        }
        if (this.gas) {
            this.gak = eza2.agme;
            this.gal = eza2.agmd;
            this.bvo();
            return;
        }
        if (this.gaf != null) {
            cloneable = ner.rzj();
            ArrayList arrayList = ner.rzj();
            for (int i = 0; i < eza2.agmd.length; ++i) {
                if (this.gaf.equals(eza2.agmd[i])) continue;
                ((ArrayList)cloneable).add(eza2.agmd[i]);
                arrayList.add(eza2.agme[i]);
            }
            if (((ArrayList)cloneable).size() != eza2.agmd.length) {
                SFGUID[] sFGUIDArray = new SFGUID[((ArrayList)cloneable).size()];
                ((ArrayList)cloneable).toArray(sFGUIDArray);
                eza2.agmd = sFGUIDArray;
                SFVector3[] sFVector3Array = new SFVector3[arrayList.size()];
                arrayList.toArray(sFVector3Array);
                eza2.agme = sFVector3Array;
            }
        }
        if (eza2.agmd == null || eza2.agmd.length < 1) {
            this.bvn();
            return;
        }
        assert (eza2.agme != null);
        assert (eza2.agmd.length == eza2.agme.length);
        this.aaa(eza2.agmd, eza2.agme);
        this.gbc = 0;
        cloneable = (eoj)this.MessageDelegator.aap(17409, this.getGUID(), this.gbb[0]);
        ((eoj)cloneable).blt(2);
        ((eoj)cloneable).ciq(this.fxz.aqf());
        ((eoj)cloneable).bgd(this.fxz.getGUID());
        ((eoj)cloneable).bge(this.fxz.auz());
        ((eoj)cloneable).cir(this.fxz.axu());
        ((eoj)cloneable).avl(this.fxz.ayv());
        ((eoj)cloneable).avk(this.fxz.isLawful());
        ((SFMessageBase)cloneable).avf(true);
        this.MessageDelegator.abd((SFMessageBase)cloneable);
    }

    private SFVector3 aaa(SFVector3[] sFVector3Array) {
        SFVector3 sFVector3 = this.fxz.axi().gdz().gaw();
        SortedMap sortedMap = ner.rzr();
        for (SFVector3 sFVector32 : sFVector3Array) {
            SFVector3 sFVector33 = new SFVector3(sFVector32);
            sFVector33.subtract(sFVector3);
            float f = sFVector33.length();
            sortedMap.put(Float.valueOf(f), sFVector32);
        }
        return (SFVector3)sortedMap.get(sortedMap.firstKey());
    }

    private void aaa(SFGUID[] sFGUIDArray, SFVector3[] sFVector3Array) {
        int n;
        assert (sFGUIDArray != null);
        assert (sFVector3Array != null);
        assert (sFGUIDArray.length == sFVector3Array.length);
        if (this.gag == null) {
            this.gbb = sFGUIDArray;
            return;
        }
        if (sFGUIDArray.length == 1) {
            this.gbb = sFGUIDArray;
            return;
        }
        SortedMap sortedMap = ner.rzr();
        for (n = 0; n < sFVector3Array.length; ++n) {
            SFGUID sFGUID = sFGUIDArray[n];
            SFVector3 object = sFVector3Array[n];
            SFVector3 sFVector3 = new SFVector3(object);
            sFVector3.subtract(this.gag);
            float f = sFVector3.length();
            sortedMap.put(Float.valueOf(f), sFGUID);
        }
        this.gbb = new SFGUID[sFGUIDArray.length];
        n = 0;
        for (Map.Entry entry : sortedMap.entrySet()) {
            this.gbb[n] = (SFGUID)entry.getValue();
            ++n;
        }
    }

    private void aaa(eox eox2) {
        if (eox2.afsl == null || eox2.afsl.length < 1) {
            if (this.gar) {
                this.bvn();
            } else if (this.gas) {
                this.bvo();
            }
            return;
        }
        if (this.gar) {
            this.aaa(eox2.afsl, eox2.afsm);
            this.gbc = 0;
            eoj eoj2 = (eoj)this.MessageDelegator.aap(17409, this.getGUID(), this.gbb[0]);
            eoj2.blt(2);
            eoj2.ciq(this.fxz.aqf());
            eoj2.bgd(this.fxz.getGUID());
            eoj2.bge(this.fxz.auz());
            eoj2.cir(this.fxz.axu());
            eoj2.avl(this.fxz.ayv());
            eoj2.avk(this.fxz.isLawful());
            eoj2.avf(true);
            this.MessageDelegator.abd(eoj2);
        } else if (this.gas) {
            SFVector3 sFVector3;
            int n;
            ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>();
            for (n = 0; n < eox2.afsl.length; ++n) {
                sFVector3 = eox2.afsm[n];
                if (this.gaf.equals(eox2.afsl[n])) continue;
                arrayList.add(new SFVector3(sFVector3));
            }
            if (this.gak != null) {
                for (n = 0; n < this.gal.length; ++n) {
                    sFVector3 = this.gak[n];
                    if (this.gaf.equals(this.gal[n])) continue;
                    arrayList.add(new SFVector3(sFVector3));
                }
            }
            this.gaj = arrayList.isEmpty() ? this.gag : this.aaa(arrayList.toArray(new SFVector3[0]));
            this.gas = false;
        }
    }

    public int bvu() {
        return this.gan;
    }

    public void ajy(int n) {
        this.gan = n;
    }

    public String bvv() {
        return this.gao;
    }

    public void aeo(String string) {
        this.gao = string;
    }

    public boolean bvw() {
        return this.gbo;
    }

    public SFGUID bvx() {
        return this.gaf;
    }

    public void ahu(SFGUID sFGUID) {
        this.gaf = sFGUID;
    }

    public SFVector3 bvy() {
        return this.gag;
    }

    public void abh(SFVector3 sFVector3) {
        this.gag = sFVector3;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aaa(new mcl(this));
        }
    }

    public SFVector3 bvz() {
        return this.gah;
    }

    public void abi(SFVector3 sFVector3) {
        this.gah = sFVector3;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aaa(new mcl(this));
        }
    }

    public SFVector3 bwa() {
        return this.gai;
    }

    public void abj(SFVector3 sFVector3) {
        this.gai = sFVector3;
    }

    public boolean bwb() {
        return this.gam;
    }

    public void aep(boolean bl) {
        this.gam = bl;
    }

    public boolean bwc() {
        return this.gap;
    }

    public void aeq(boolean bl) {
        this.gap = bl;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aaa(new mcl(this));
        }
    }

    public SFVector3 bwd() {
        if (this.gap) {
            assert (this.gah != null);
            return this.gah;
        }
        if (this.gag == null) {
            assert (false);
            return this.gah;
        }
        return this.gag;
    }

    public void ayd() {
        if (this.gap && !SFDarkfallConfig.sah()) {
            this.aeq(false);
        }
    }

    public void bjr() {
        this.evf = null;
    }

    public void bjs() {
        if (!this.fxz.isLawful() && (crb.bid(this.gan) || crb.bic(this.gan))) {
            this.bvm();
        }
        this.bjp();
    }

    public void bbd() {
        this.bwe();
    }

    public void bbe() {
        this.bwe();
    }

    private void bwe() {
        eol eol2 = (eol)this.MessageDelegator.aap(17432, this.getGUID(), this.gaf);
        eol2.esz = this.fxz.auz();
        eol2.dbz = this.fxz.getGUID();
        eol2.afmq = this.fxz.bbc().ordinal();
        eol2.fxx = this.fxz.isLawful();
        eol2.afsb = this.fxz.ayv();
        eol2.dak = this.fxz.aqf();
        this.MessageDelegator.abd(eol2);
    }
}

