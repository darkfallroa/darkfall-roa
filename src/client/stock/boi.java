// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class boi
extends cgf {
    private bnl lje = null;
    private bol lno = null;
    private int lnp = -1;
    private int lnq = -1;
    private double lnr = 0.0;
    private double lns = 0.0;
    private SFClanConquestConfig$SFClanConquestChallengePhase lnt = SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE;
    private double lnu = 0.0;
    private double lnv = 0.0;
    private double lnw = 0.0;
    private double lnx = 0.0;
    private boolean lny = false;
    private boolean lnz = false;
    private int loa = 0;
    private int lob = 0;
    private SFGUID loc = null;
    private String lod = null;
    private String loe = null;
    private SFGUID lof = null;
    private String log = null;
    private SFGUID loh = null;
    private SFGUID loi = null;
    private SFGUID lms = null;
    private String gql = null;
    private SFCityType kvk = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private int loj = 0;
    private int lok = 0;
    private int lol = 0;
    private int lom = 0;
    private boolean lon = false;
    private Set loo = null;
    private boolean lop = false;
    private SFGUID loq = null;
    private boz lor = null;
    private boolean los = true;
    private double lot = 0.0;
    private int lou = 0;
    private int lov = 0;
    private int low = 0;
    private String lox = null;
    private boolean loy = false;
    private int loz = 0;
    private int lpa = 0;
    private Set lpb = null;

    public boi(bnl bnl2, bol bol2) {
        this.lje = bnl2;
        this.lno = bol2;
    }

    public boolean eih() {
        return this.lje.efi();
    }

    public int eii() {
        return this.lnp;
    }

    public void avi(int n) {
        this.lnp = n;
    }

    public void avj(int n) {
        this.lnq = n;
    }

    public double eij() {
        return this.lnr;
    }

    public void adb(double d) {
        this.lnr = d;
    }

    public void adc(double d) {
        this.lns = d;
    }

    public SFClanConquestConfig$SFClanConquestChallengePhase eik() {
        return this.lnt;
    }

    public int eil() {
        return this.loa;
    }

    public void avk(int n) {
        this.loa = n;
    }

    public void avl(int n) {
        this.lob = n;
    }

    public SFGUID eim() {
        return this.loc;
    }

    public String ein() {
        return this.lod;
    }

    public String eio() {
        return this.loe;
    }

    public void aac(SFGUID sFGUID, String string, String string2) {
        this.loc = sFGUID;
        this.lod = string;
        this.loe = string2;
    }

    public SFGUID eip() {
        return this.lof;
    }

    public void amk(SFGUID sFGUID) {
        this.lof = sFGUID;
    }

    public String eiq() {
        return this.log;
    }

    public void ajr(String string) {
        this.log = string;
    }

    public void aml(SFGUID sFGUID) {
        this.loh = sFGUID;
    }

    public SFGUID eir() {
        return this.loi;
    }

    public void amm(SFGUID sFGUID) {
        this.loi = sFGUID;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public SFCityType dxi() {
        return this.kvk;
    }

    public void aaa(SFCityType sFCityType) {
        this.kvk = sFCityType;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public int eis() {
        return this.loj;
    }

    public void avm(int n) {
        this.loj = n;
    }

    public int eit() {
        return this.lol;
    }

    public void avn(int n) {
        this.lol = n;
        if (this.lol > this.lom) {
            this.lom = this.lol;
        }
    }

    public int eiu() {
        return this.lok;
    }

    public void avo(int n) {
        this.lok = n;
    }

    public void avp(int n) {
        this.lom = n > this.lol ? n : this.lol;
    }

    public boolean eiv() {
        return this.lnz;
    }

    public boolean eiw() {
        return this.lny && SFClanConquestConfig.enq().attackersCitiesBecomeVulnerable();
    }

    public boolean eix() {
        return false;
    }

    public int eiy() {
        return this.lou;
    }

    public void avq(int n) {
        this.lou = n;
    }

    public boolean eiz() {
        return this.loy;
    }

    public void aih(boolean bl) {
        this.loy = bl;
    }

    public int eja() {
        return this.lpa;
    }

    public void avr(int n) {
        this.lpa = n;
    }

    public bon ejb() {
        return this.ejw();
    }

    @Override
    public void initialize() {
        this.lor = new boz(this.lje, this);
        this.lor.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lor);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19980: {
                this.aaa((ffk)sFMessageBase);
                break;
            }
            case 19983: {
                this.aaa((fhf)sFMessageBase);
                break;
            }
            case 20005: {
                this.aaa((fhm)sFMessageBase);
                break;
            }
            case 20007: {
                this.aaa((fgh)sFMessageBase);
                break;
            }
            case 20008: {
                this.aaa((fhn)sFMessageBase);
                break;
            }
            case 19994: {
                this.eji();
                break;
            }
            case 19999: {
                this.aaa((ffr)sFMessageBase);
                break;
            }
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 20017: {
                this.aaa((fgb)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            case 20002: {
                this.aaa((ffw)sFMessageBase);
                break;
            }
            case 20003: {
                this.aaa((ffs)sFMessageBase);
                break;
            }
            default: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "receiveMessage", "Unhandled message recieved! Message = " + sFMessageBase.toString());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(mbt mbt2) {
        assert (mbt2 != null);
        assert (mbt2.bjcd == 0);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "restoreFromPersistence", "Restoring challenge from persistence... Challenge ID = " + mbt2.lnp + ", Challenged City = " + String.valueOf(mbt2.lms) + ", Defender Clan GUID = " + String.valueOf(mbt2.lof));
        this.lon = true;
        this.lnp = mbt2.lnp;
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(mbt2.bjce);
        this.lns = mbt2.lns;
        this.lnu = mbt2.lnu;
        this.lnv = mbt2.lnv;
        this.lnw = mbt2.lnw;
        this.lnx = mbt2.lnx;
        this.lof = mbt2.lof;
        this.lms = mbt2.lms;
        this.loc = mbt2.loc;
        this.lod = mbt2.lod;
        this.loe = mbt2.loe;
        this.loa = mbt2.loa;
        this.lob = mbt2.lob;
        this.loy = mbt2.loy;
        this.loz = mbt2.loz;
        this.lpa = mbt2.lpa;
        this.lom = mbt2.lom;
        this.lnr = this.MessageDelegator.fcs().TotalTime + this.lnu - (this.lnt.length() + this.lnv);
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
            this.lnr -= SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length();
        }
        this.lor.awp(mbt2.ahfb);
        this.loo = ner.rzl();
        if (mbt2.lso != null) {
            for (int i = 0; i < mbt2.lso.length; ++i) {
                this.loo.add(new nhz(new nlc(mbt2.lso[i], mbt2.lsp[i], mbt2.lsq[i]), new nhz(mbt2.ahkf[i], mbt2.ahkg[i])));
            }
        }
        this.ejy();
    }

    public mbt ejc() {
        mbt mbt2 = new mbt();
        mbt2.bjcd = 0;
        mbt2.lnp = this.lnp;
        mbt2.bjce = this.lnt.ordinal();
        mbt2.lns = this.lns;
        mbt2.lnu = this.lnu;
        mbt2.lnv = this.lnv;
        mbt2.lnw = this.lnw;
        mbt2.lnx = this.lnx;
        mbt2.lof = this.lof;
        mbt2.lms = this.lms;
        mbt2.loc = this.loc;
        mbt2.lod = this.lod;
        mbt2.loe = this.loe;
        mbt2.loa = this.loa;
        mbt2.lob = this.lob;
        mbt2.loy = this.loy;
        mbt2.loz = this.loz;
        mbt2.lpa = this.lpa;
        mbt2.lom = this.lom;
        this.lor.aab(mbt2);
        return mbt2;
    }

    public void bmb() {
        if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE) {
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Starting new attack challenge for " + this.gql + "...");
        double d = this.MessageDelegator.fcs().TotalTime;
        this.lnt = d - this.lnr < SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length() ? SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE : SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Attack challenge starting in " + String.valueOf((Object)this.lnt) + "...");
        this.lnu = this.lnt.length() - (d - this.lnr - (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO ? SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length() : 0.0));
        if (this.lnt.isSiegeStonePlacementAllowed(this.lje.eex(), this.lnu)) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Siege-Stone placement allowed, starting timer...");
            this.lnw = SFClanConquestConfig.emc();
            double d2 = this.lnu;
            if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE) {
                d2 += (SFClanConquestConfig.enw() ? SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.length() : 0.0) - SFClanConquestConfig.emd();
            }
            if (this.lnw > d2) {
                this.lnw = d2;
            }
        } else {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Siege-Stone placement not allowed!...");
            this.lnw = 0.0;
        }
        this.aii(true);
        if (this.los != this.lnt.isAttackerAllowedToBuild()) {
            this.aik(this.lnt.isAttackerAllowedToBuild());
            this.los = this.lnt.isAttackerAllowedToBuild();
        }
        this.ejj();
        if (this.lnw > 0.0) {
            this.ejm();
        } else {
            this.ejl();
        }
        this.avv(0);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Challenge started!");
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.lnt.isActivePhase()) {
            return;
        }
        if (this.lot > 0.0) {
            this.lot -= sFGameTime.FrameTime;
            if (this.lot <= 0.0) {
                this.avs(-8);
                return;
            }
        }
        this.lor.doTick(sFGameTime);
        this.lnu -= sFGameTime.FrameTime;
        if (this.lnw > 0.0) {
            this.lnw -= sFGameTime.FrameTime;
            if (this.lnw == 0.0) {
                this.lnw = -0.1;
            }
        }
        if (this.lnw < 0.0) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "doTick", "Siege-Stone placement phase ended!");
            if (!this.ejd()) {
                this.avs(-1);
                return;
            }
            this.lnw = 0.0;
            this.lnx = 0.0;
            this.ejo();
            this.avv(0);
            this.ejx();
        } else if (this.lnw == 0.0 && SFClanConquestConfig.enq().isSiegeStonePlacementRequired(this.lje.eex()) && this.lor.eqj() == 0) {
            this.avs(-1);
            return;
        }
        if (this.lnu <= 0.0) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "doTick", "Current phase ended, progressing to next phase!");
            if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE) {
                this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO;
                this.lnu += this.lnt.length();
                this.lnv = 0.0;
                this.lot = 0.0;
                if (this.los != this.lnt.isAttackerAllowedToBuild()) {
                    this.aik(this.lnt.isAttackerAllowedToBuild());
                    this.los = this.lnt.isAttackerAllowedToBuild();
                }
                this.ejp();
                this.avv(0);
            } else {
                this.ejg();
                return;
            }
        }
        this.aii(true);
    }

    private boolean ejd() {
        if (SFClanConquestConfig.enq().isSiegeStonePlacementRequired(this.lje.eey().eex())) {
            return this.lor.eqh() >= SFClanConquestConfig.ene();
        }
        return true;
    }

    private void aii(boolean bl) {
        boolean bl2;
        boolean bl3;
        boolean bl4 = bl3 = this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO || this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE && this.lnu < SFClanConquestConfig.emd();
        boolean bl5 = SFClanConquestConfig.enx() ? bl3 && this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE : bl3;
        boolean bl6 = bl3 != this.lny;
        boolean bl7 = bl2 = bl5 != this.lnz;
        if (bl6 || bl2) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "checkVulnerabilityStatus", "Siege-Stone/Cities vulnerability changed!");
            if (bl6) {
                if (SFClanConquestConfig.enq().attackersCitiesBecomeVulnerable()) {
                    this.aij(bl3);
                }
                this.lny = bl3;
            }
            if (bl2) {
                this.lor.aiw(bl5);
                this.lnz = bl5;
            }
            if (bl6) {
                this.ejk();
            }
            if (bl) {
                this.avv(1);
            }
        }
    }

    private void aij(boolean bl) {
        for (SFGUID sFGUID : this.lje.eey().eie()) {
            this.lno.aal(sFGUID, bl);
        }
    }

    private void aik(boolean bl) {
        for (SFGUID sFGUID : this.lje.eey().eie()) {
            this.lno.aam(sFGUID, bl);
        }
    }

    public void aaa(crp crp2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifySiegeStoneCreated", "Siege-Stone creation notification recieved... Siege-Stone = " + crp2.bvv());
        if (this.lnt.isActivePhase()) {
            if (this.lor.eqh() >= SFClanConquestConfig.aac(this.kvk)) {
                this.ejn();
                this.lnw = -1.0;
            }
            this.avv(2);
            this.aad(crp2);
        }
    }

    public void aab(crp crp2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifySiegeStoneRestored", "Siege-Stone restoration notification recieved... Siege-Stone = " + crp2.bvv());
        if (this.lon) {
            Iterator iterator = this.loo.iterator();
            while (iterator.hasNext()) {
                if (!((SFVector3)((nlc)((nhz)iterator.next()).bszv).bszw).equals(crp2.gwv())) continue;
                iterator.remove();
                break;
            }
            if (this.loo.isEmpty()) {
                if (this.lnw <= 0.0) {
                    this.ejx();
                }
                this.lon = false;
                this.lno.aaa(this);
                this.avv(0);
            }
        } else {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "notifySiegeStoneRestored", "Siege-Stone restoration notification received, but the challenge is not in a restoring phase!!!");
            assert (false);
        }
    }

    public void aaa(crp crp2, flz flz2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifySiegeStoneDeath", "Siege-Stone death notification recieved... Siege-Stone = " + crp2.bvv());
        if (!this.lnt.isActivePhase()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifySiegeStoneDeath", "Siege-Stone death notification recieved, but the challenge is not active!?!?!... Perhaps a peace treaty was agreed!");
            return;
        }
        this.aab(crp2, flz2);
        this.aac(crp2);
        this.avv(2);
        if (SFClanConquestConfig.enq().isSiegeStonePlacementRequired(this.lje.eey().eex()) && this.lor.eqh() <= 0) {
            this.avs(-5);
            return;
        }
    }

    public void aaa(bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPlayerOnlineStatusChange", "Player on-line status change notification received for player " + String.valueOf(bnv2));
        if (bnv2.bla()) {
            SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, false, false);
        }
    }

    public void aab(bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPlayerLeftClan", "Clan member left clan notification received for player " + String.valueOf(bnv2));
        this.lor.ann(bnv2.ego());
        if (bnv2.bla()) {
            SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(4, sFGUID, true, false);
        }
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE) {
            int n = this.lje.een();
            if (!SFClanConquestConfig.emt()) {
                for (bnv bnv3 : this.lje.efb().values()) {
                    if (!bnv3.bas()) continue;
                    --n;
                }
            }
            if (n < SFClanConquestConfig.aab(this.kvk)) {
                if (this.lot >= 0.0) {
                    this.lot = SFClanConquestConfig.eml();
                    if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO && this.lot > this.lnu - 60.0) {
                        this.lot = this.lnu - 60.0;
                        if (this.lot <= 0.0) {
                            this.lot = Double.MIN_VALUE;
                        }
                    }
                }
                if (this.lot > 30.0) {
                    this.ejr();
                }
            }
        }
    }

    public void aae(bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPlayerJoinedClan", "Clan member joined clan notification received for player " + String.valueOf(bnv2));
        if (bnv2.bla()) {
            SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, false, false);
        }
        if (this.lot > 0.0) {
            int n = this.lje.een();
            if (!SFClanConquestConfig.emt()) {
                for (bnv bnv3 : this.lje.efb().values()) {
                    if (!bnv3.bas()) continue;
                    --n;
                }
            }
            if (n >= SFClanConquestConfig.aab(this.kvk)) {
                this.lot = 0.0;
                this.ejs();
            }
        }
    }

    public void amn(SFGUID sFGUID) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPeaceTreatyNegotiated", "Peace-treaty notification received, we are now at peace with " + String.valueOf(sFGUID));
        if (!this.lof.equals(sFGUID)) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPeaceTreatyNegotiated", "Clan not the defender of this challenge!");
            return;
        }
        this.aim(true);
    }

    public void ehj() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyClanEmpty", "Clan disbanded notification received!");
        this.avs(-2);
    }

    public void eje() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyNoCitiesRemaining", "All cities lost notification received!");
        if (!SFClanConquestConfig.enq().isSiegeStonePlacementRequired(true)) {
            this.avs(-4);
        }
    }

    public void ejf() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyChallengeAborted", "Abort notification received!");
        this.eji();
    }

    public boolean aah(int n, boolean bl) {
        if (bl) {
            if (this.lpb != null && this.lpb.contains(n)) {
                return false;
            }
            if (this.lpb == null) {
                this.lpb = ner.rzl();
            }
            this.lpb.add(n);
            SFGUID sFGUID = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, false, true);
        } else {
            if (this.lpb == null || !this.lpb.contains(n)) {
                return false;
            }
            this.lpb.remove(n);
            SFGUID sFGUID = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(4, sFGUID, true, true);
        }
        return true;
    }

    private void ail(boolean bl) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "endChallenge", "Performing challenge-end operations!");
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED;
        this.lor.ekl();
        this.aik(true);
        this.los = true;
        this.aii(false);
        this.avv(bl ? 4 : 0);
        if (!this.lno.amq(this.lof)) {
            this.lje.efe().aoc(this.lof);
        }
    }

    private void aac(boolean bl, int n) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeWon", "Challenge won!");
        this.ail(true);
        if (n > 0) {
            this.lje.acc(SFResourceConstants.ukv, n);
        }
        this.aad(bl, n);
        this.aaa(Filters$ChallengeStatusFilters.Won);
    }

    private void aim(boolean bl) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handlePeaceTreatyNegotiated", "Peace-treaty negotiated!");
        this.ail(true);
        if (bl) {
            this.avu(-3);
        }
        this.eju();
        this.aaa(Filters$ChallengeStatusFilters.PeaceTreaty);
    }

    private void avs(int n) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeLost", "Challenge lost!... Reason = " + n);
        this.ail(false);
        this.avu(n);
        this.avt(n);
        this.aaa(Filters$ChallengeStatusFilters.Lost);
    }

    private void ejg() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeTimedOut", "Challenge timed-out!");
        if (SFClanConquestConfig.enm()) {
            this.avs(3);
        } else {
            this.ejh();
        }
    }

    private void ejh() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeDraw", "Challenge drawn!");
        this.ail(false);
        this.ejt();
        this.aaa(Filters$ChallengeStatusFilters.TimeOut);
    }

    private void eji() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeAbort", "Challenge aborted!");
        this.ail(true);
        if (this.loa + this.lob > 0) {
            this.lje.acc(SFResourceConstants.ukv, this.loa + this.lob);
        }
        this.avu(-6);
        this.ejv();
        this.aaa(Filters$ChallengeStatusFilters.TimeOut);
    }

    private void ejj() {
        nmc nmc2 = new nmc(this.log);
        nmc nmc3 = new nmc(this.gql);
        nmc nmc4 = new nmc(SFClanConquestConfig.adg(this.lnu));
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED_ATTACKER_PHASE_ONE : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED_ATTACKER_PHASE_TWO;
        this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc3, nmc4);
    }

    private void ejk() {
        if (this.lny) {
            int n = this.lor.eqh();
            int n2 = this.lje.eey().eic();
            nmc nmc2 = new nmc(Integer.toString(n2));
            nmc nmc3 = new nmc(Integer.toString(n));
            nmc nmc4 = new nmc(this.gql);
            if (SFClanConquestConfig.enq().attackersCitiesBecomeVulnerable() && n2 > 0) {
                if (this.lor.eqh() == 0) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_CITIES_VULNERABLE_ATTACKER_COUNTS, nmc2);
                } else {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_SIEGE_STONES_AND_CITIES_VULNERABLE_ATTACKER_COUNTS, nmc3, nmc4, nmc2);
                }
            } else if (this.lor.eqh() > 0) {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_SIEGE_STONES_VULNERABLE_ATTACKER_COUNTS, nmc3, nmc4);
            }
        }
    }

    private void ejl() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACEMENT_NOT_ALLOWED, nmc2);
    }

    private void ejm() {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(SFClanConquestConfig.adg(this.lnw));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACEMENT_START, nmc2, nmc3);
    }

    private void aaa(bnv bnv2, int n, SFVector3 sFVector3) {
        nlg nlg2 = SFResourceConstants.bru(n);
        nmc nmc2 = bnv2.egq();
        nmc nmc3 = bnv2.egw();
        nmc nmc4 = new nmc(SFDarkfallConfig.ajk(sFVector3));
        nmc nmc5 = new nmc(this.gql);
        this.lje.aad(this.lnz ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACED_VULNERABLE_ATTACKER : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACED_ATTACKER, nmc2, nmc3, nlg2, nmc4, nmc5);
    }

    private void ejn() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_MAXIMUM_PLACED, nmc2);
    }

    private void ejo() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACEMENT_END_ATTACKER, nmc2);
    }

    private void aac(crp crp2) {
        block2: {
            try {
                nmc nmc2 = new nmc(SFDarkfallConfig.ajk(crp2.gdz().gaw()));
                nmc nmc3 = new nmc(this.gql);
                nmc nmc4 = new nmc(Integer.toString(this.lor.eqh()));
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_LOST_ATTACKER_COUNTS, SFResourceConstants.bru(crp2.getResourceType()), nmc2, nmc3, nmc4);
            }
            catch (NullPointerException nullPointerException) {
                if (lpc) break block2;
                throw new AssertionError();
            }
        }
    }

    private void aah(String string, int n) {
        nmc nmc2 = new nmc(Integer.toString(n));
        nmc nmc3 = new nmc(string);
        nmc nmc4 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_WAGER_CUT_RECEIVED_FOR_DESTROYING_SIEGE_STONE_ATTACKER, nmc2, nmc3, nmc4);
    }

    private void ejp() {
        nmc nmc2 = new nmc(this.gql);
        int n = this.lno.ace(this.lok, this.lom) - (this.lom - this.lol);
        if (n > 0) {
            nmc nmc3 = new nmc(Integer.toString(n));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_VULNERABLE_WALLS_STANDING_ATTACKER_COUNTS, nmc2, nmc3);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_VULNERABLE_ATTACKER, nmc2);
        }
    }

    private void ejq() {
        nmc nmc2 = new nmc(this.gql);
        int n = this.lno.ace(this.lok, this.lom) - (this.lom - this.lol);
        if (n > 0) {
            nmc nmc3 = new nmc(Integer.toString(n));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_DESTROYED_NOT_ENOUGH_COUNTS, nmc2, nmc3);
        } else {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lop ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_DESTROYED_MORE_THAN_ENOUGH : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_DESTROYED_ENOUGH;
            this.lop = true;
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2);
        }
    }

    private void ejr() {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(SFClanConquestConfig.adg(this.lot));
        nmc nmc4 = new nmc(Integer.toString(SFClanConquestConfig.aab(this.kvk)));
        this.lje.aad(SFClanConquestConfig.emt() ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_CLAN_SIZE_DROPPED_BELOW_LIMIT : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_CLAN_SIZE_DROPPED_BELOW_LIMIT_PAID_MEMBERS, nmc2, nmc3, nmc4);
    }

    private void ejs() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_CLAN_SIZE_OK, nmc2);
    }

    private void avt(int n) {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(this.log);
        switch (n) {
            case -4: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NO_CITIES_REMAINING_ATTACKER, nmc2);
                break;
            }
            case -5: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NO_SIEGE_STONES_REMAINING_ATTACKER, nmc2);
                break;
            }
            case -1: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NOT_ENOUGH_SIEGE_STONES_PLACED_ATTACKER, nmc2);
                break;
            }
            case 3: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CHALLENGE_TIMED_OUT_DEFENDER_WIN_ATTACKER, nmc2, nmc3);
                break;
            }
            case 6: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_ENOUGH_POWER_POINTS_GATHERED_ATTACKER, nmc3, nmc2);
                break;
            }
            case -8: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_CLAN_SIZE_TOO_LOW_ATTACKER, nmc2);
            }
        }
    }

    private void aad(boolean bl, int n) {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(Integer.toString(n));
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CITY_LOST_WINNER : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CITY_LOST_ATTACKER;
        this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc3);
    }

    private void ejt() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CHALLENGE_TIMED_OUT_DRAW_ATTACKER, nmc2);
    }

    private void eju() {
        nmc nmc2 = new nmc(this.log);
        nmc nmc3 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_PEACE_TREATY_NEGOTIATED_ATTACKER, nmc2, nmc3);
    }

    private void ejv() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_ABORTED_BY_ADMIN_CITY, nmc2);
    }

    private bon ejw() {
        int n;
        Object object2;
        bon bon2 = new bon();
        bon2.avy(this.lnp);
        bon2.setType(0);
        bon2.avz(this.lnt.ordinal());
        bon2.adf(this.lot);
        bon2.awg(SFClanConquestConfig.aab(this.kvk));
        if (this.lnw > 0.0) {
            bon2.ade(this.MessageDelegator.fcs().TotalTime - (SFClanConquestConfig.emc() - this.lnw));
            bon2.add(SFClanConquestConfig.emc() + this.lnx);
            bon2.ais(true);
        } else {
            bon2.ade(this.MessageDelegator.fcs().TotalTime - (this.lnt.length() - this.lnu));
            bon2.add(this.lnt.length() + this.lnv);
        }
        bon2.ajs(this.log);
        bon2.aev(this.gql);
        bon2.abs(this.gqn);
        bon2.aaa(this.kvk);
        bon2.avn(this.lol);
        bon2.awb(this.lom - this.lno.ace(this.lok, this.lom));
        boolean bl = this.lje.eey() == null;
        int n2 = bl ? 0 : this.lje.eey().eic();
        String[] stringArray = new String[n2];
        SFVector3[] sFVector3Array = new SFVector3[n2];
        int[] nArray = new int[n2];
        int n3 = 0;
        if (!bl) {
            for (Object object2 : this.lje.eey().eif()) {
                stringArray[n3] = ((bof)object2).dxa();
                sFVector3Array[n3] = ((bof)object2).dxc();
                nArray[n3] = (int)((bof)object2).ehu();
                ++n3;
            }
        }
        bon2.aah(stringArray);
        bon2.aab(sFVector3Array);
        bon2.aat(nArray);
        int n4 = 0;
        object2 = new float[this.lou > 0 ? this.lou : 1];
        String[] stringArray2 = new String[this.lou > 0 ? this.lou : 1];
        if (this.low > this.lov) {
            object2[0] = (float)this.low;
            stringArray2[0] = this.lox;
            if (this.lou > 1) {
                object2[1] = (float)this.lov;
                stringArray2[1] = bl ? "" : this.lje.awc();
                n4 = 1;
            } else {
                n4 = 0;
            }
            for (n = 2; n < this.lou; ++n) {
                object2[n] = 0.0f;
                stringArray2[n] = "";
            }
        } else {
            object2[0] = (float)this.lov;
            stringArray2[0] = bl ? "" : this.lje.awc();
            for (n = 1; n < this.lou; ++n) {
                object2[n] = 0.0f;
                stringArray2[n] = "";
            }
        }
        bon2.aaa((float[])object2);
        bon2.aag(stringArray2);
        n = 0;
        int n5 = this.lor.eqh();
        int[] nArray2 = new int[n5];
        SFVector3[] sFVector3Array2 = new SFVector3[n5];
        String[] stringArray3 = new String[n5];
        int[] nArray3 = new int[n5];
        for (crp crp2 : this.lor.eqk()) {
            nArray2[n] = crp2.getResourceType();
            sFVector3Array2[n] = crp2.gwv();
            stringArray3[n] = crp2.bvv();
            nArray3[n] = n4;
            ++n;
        }
        bon2.aau(nArray2);
        bon2.aac(sFVector3Array2);
        bon2.aai(stringArray3);
        bon2.aav(nArray3);
        bon2.awd(n4);
        bon2.awf(bl ? 0 : (SFClanConquestConfig.enq().isSiegeStonePlacementRequired(this.lje.eey().eex()) ? SFClanConquestConfig.ene() : 0));
        bon2.awe(SFClanConquestConfig.aac(this.kvk));
        boolean bl2 = this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO || this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE && this.lnu <= SFClanConquestConfig.emd();
        bon2.ait(SFClanConquestConfig.enq().attackersCitiesBecomeVulnerable() && bl2);
        boolean bl3 = SFClanConquestConfig.enx() ? bl2 && this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE : bl2;
        bon2.air(bl3);
        return bon2;
    }

    private void aaa(fhc fhc2, int n) {
        assert (fhc2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSiegeStonePlacmentResponseMessage", "Sending response message to " + String.valueOf(fhc2.aej()) + "... Result = " + n);
        fhd fhd2 = (fhd)this.MessageDelegator.aap(19982, this.GUID, fhc2.aej());
        this.MessageDelegator.aab(fhc2, fhd2);
        fhd2.agn = n;
        fhd2.ahka = SFClanConquestConfig.aac(this.kvk);
        fhd2.acom = true;
        this.MessageDelegator.abd(fhd2);
    }

    private void aad(crp crp2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSiegeStoneNotificationMessage", "Sending siege-stone notification message to defender clan's, '" + this.log + "', defender manager, for siege-stone " + crp2.bvv());
        fhb fhb2 = (fhb)this.MessageDelegator.aap(20006, this.GUID, this.loh);
        fhb2.bhe(crp2.getGUID());
        fhb2.agy(crp2.gwv());
        fhb2.cmy(crp2.getResourceType());
        fhb2.avf(crp2.bvv());
        fhb2.bhf((SFGUID)this.lor.aah((crp)crp2).bszv);
        fhb2.avg((String)this.lor.aah((crp)crp2).bszw);
        this.MessageDelegator.abd(fhb2);
    }

    private void ejx() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSiegeStoneRegisterMessage", "Sending siege-stone register message to defender clan's, '" + this.log + "', defender manager!");
        int n = 0;
        int n2 = this.lor.eqh();
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        SFVector3[] sFVector3Array = new SFVector3[n2];
        String[] stringArray = new String[n2];
        int[] nArray = new int[n2];
        SFGUID[] sFGUIDArray2 = new SFGUID[n2];
        String[] stringArray2 = new String[n2];
        for (crp crp2 : this.lor.eqk()) {
            block3: {
                sFGUIDArray[n] = crp2.getGUID();
                try {
                    sFVector3Array[n] = crp2.gdz().gaw();
                }
                catch (NullPointerException nullPointerException) {
                    sFVector3Array[n] = new SFVector3();
                    if (lpc) break block3;
                    throw new AssertionError();
                }
            }
            stringArray[n] = crp2.bvv();
            sFGUIDArray2[n] = (SFGUID)this.lor.aah((crp)crp2).bszv;
            stringArray2[n] = (String)this.lor.aah((crp)crp2).bszw;
            nArray[n++] = crp2.getResourceType();
        }
        fhg fhg2 = (fhg)this.MessageDelegator.aap(19987, this.GUID, this.loh);
        fhg2.ahkd = sFGUIDArray;
        fhg2.lsp = sFVector3Array;
        fhg2.ahke = nArray;
        fhg2.lsq = stringArray;
        fhg2.ahkf = sFGUIDArray2;
        fhg2.ahkg = stringArray2;
        fhg2.acom = true;
        this.MessageDelegator.abd(fhg2);
    }

    private void aab(crp crp2, flz flz2) {
        assert (crp2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSiegeStoneDeadMessage", "Sending siege-stone dead message to defender clan's, '" + this.log + "', defender manager!... Siege-Stone = " + crp2.bvv());
        fha fha2 = (fha)this.MessageDelegator.aap(19986, this.GUID, this.loh);
        fha2.ahji = crp2.getGUID();
        fha2.ahjj = flz2 == null ? null : flz2.lbp();
        fha2.acom = true;
        this.MessageDelegator.abd(fha2);
    }

    private void avu(int n) {
        if (n > 0) {
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestChallengeEndedMessage", "Sending challenge ended message to defender clan's (" + this.log + ") defence challenge!... Reason = " + n);
        ffr ffr2 = (ffr)this.MessageDelegator.aap(19999, this.GUID, this.loh);
        ffr2.cmh(n);
        ffr2.acom = true;
        this.MessageDelegator.abd(ffr2);
    }

    private void aaa(Filters$ChallengeStatusFilters filters$ChallengeStatusFilters) {
        assert (filters$ChallengeStatusFilters != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendStatsClanChallengeMessage", "Sending challenge message to statistics server!... Status = " + String.valueOf((Object)filters$ChallengeStatusFilters));
        gtb gtb2 = (gtb)this.MessageDelegator.aap(3600, this.GUID, net.bpgk);
        gtb2.ajul = this.loc;
        gtb2.dqz = this.lod;
        gtb2.dra = this.loe;
        gtb2.ahev = this.lje.getGUID();
        gtb2.ahew = this.lje.awc();
        gtb2.lof = this.lof;
        gtb2.log = this.log;
        gtb2.lms = this.lms;
        gtb2.gql = this.gql;
        gtb2.abra = filters$ChallengeStatusFilters.ordinal();
        gtb2.ldq = this.lnp;
        this.MessageDelegator.abd(gtb2);
    }

    private void avv(int n) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClientUpdateMessage", "Sending conquest update message to all clan-member clients!");
        fgd fgd2 = (fgd)this.MessageDelegator.aap(20000, this.GUID, net.bper);
        fgd2.chy(n);
        fgd2.aac(this.ejw());
        fgd2.acom = true;
        this.lje.aam(fgd2);
        if (this.lpb != null && !this.lpb.isEmpty()) {
            for (Integer n2 : this.lpb) {
                SFGUID sFGUID = new SFGUID(n2, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
                fgd fgd3 = (fgd)fgd2.clone();
                fgd3.bfa(sFGUID);
                fgd3.awp(true);
                fgd3.bhb(this.lje.getGUID());
                fgd3.avd(this.lje.awc());
                this.MessageDelegator.abd(fgd3);
            }
        }
    }

    private void aaa(int n, SFGUID sFGUID, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClientUpdateMessage", "Sending conquest update message to individual client!... Client GUID = " + String.valueOf(sFGUID));
        bon bon2 = this.ejw();
        if (bl) {
            bon2.avz(SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED.ordinal());
        }
        fgd fgd2 = (fgd)this.MessageDelegator.aap(20000, this.GUID, sFGUID);
        fgd2.chy(n);
        fgd2.aac(bon2);
        fgd2.acom = true;
        if (bl2) {
            fgd2.awp(true);
            fgd2.bhb(this.lje.getGUID());
            fgd2.avd(this.lje.awc());
        }
        this.MessageDelegator.abd(fgd2);
    }

    private void aab(fhj fhj2) {
        assert (fhj2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSystemExtendCountdownTimerRequestMessage", "Sending extend count-down timer response message to " + String.valueOf(fhj2.aej()) + "... Timer not extended!");
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.GUID, fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        fhk2.ahko = true;
        fhk2.ahkp = false;
        this.MessageDelegator.abd(fhk2);
    }

    private void aaa(fhj fhj2, double d) {
        assert (fhj2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSystemExtendCountdownTimerResponseMessage", "Sending extend count-down timer response message to " + String.valueOf(fhj2.aej()) + "... Timer extended by " + (this.lnu - d));
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.GUID, fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        fhk2.ahko = true;
        fhk2.ahkp = true;
        fhk2.ahkq = d;
        fhk2.ahkr = this.lnu;
        this.MessageDelegator.abd(fhk2);
    }

    private void ejy() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengePersistenceRestoreRequestMessage", "Sending persistence restore request message to defender clan " + String.valueOf(this.lof) + "!");
        int n = 0;
        int n2 = this.lje.eey().eic();
        String[] stringArray = new String[n2];
        SFVector3[] sFVector3Array = new SFVector3[n2];
        int[] nArray = new int[n2];
        for (bof bof2 : this.lje.eey().eif()) {
            stringArray[n] = bof2.dxa();
            sFVector3Array[n] = bof2.dxc();
            nArray[n++] = (int)bof2.ehu();
        }
        ffu ffu2 = (ffu)this.MessageDelegator.aap(20001, this.GUID, this.lof);
        ffu2.als(this.lms);
        ffu2.aay(this.lje.getGUID(), this.lje.awc());
        ffu2.avi(this.lnp);
        ffu2.and(this.GUID);
        ffu2.adb(this.lnr + this.lns);
        ffu2.aac(this.loc, this.lod, this.loe);
        ffu2.avk(this.loa);
        ffu2.cmj(this.lnw > 0.0 ? 0 : this.loo.size());
        ffu2.aaa(stringArray, sFVector3Array, nArray);
        ffu2.awk(this.loz);
        ffu2.cmk(this.lor.eqj());
        ffu2.avr(this.lpa);
        this.MessageDelegator.abd(ffu2);
    }

    public void aai(int n, SFGUID sFGUID) {
        if (this.lje.akm(sFGUID)) {
            SFGUID sFGUID2 = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID2, false, false);
            return;
        }
        if (this.lpb != null && !this.lpb.isEmpty()) {
            for (Integer n2 : this.lpb) {
                if (n2 != n) continue;
                SFGUID sFGUID3 = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
                this.aaa(0, sFGUID3, false, true);
                break;
            }
        }
    }

    private void aaa(fhm fhm2) {
        this.lou = fhm2.eoh();
        this.lov = fhm2.kzv();
        this.low = fhm2.kzw();
        this.lox = fhm2.kzx();
        this.avv(0);
    }

    private boolean acq(SFVector3 sFVector3) {
        if (!this.lno.ekw()) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "isSiegeStonePlacementInsideAnotherHolding", "Holdings cache not yet populated - failing closed");
            return true;
        }
        SFVector3[] sFVector3Array = this.lno.ekx();
        float[] fArray = this.lno.eky();
        SFGUID[] sFGUIDArray = this.lno.ekz();
        float f = SFClanConquestConfig.eni();
        for (int i = 0; i < sFVector3Array.length; ++i) {
            if (sFVector3Array[i] == null || sFGUIDArray[i] != null && sFGUIDArray[i].equals(this.lms)) continue;
            SFVector3 sFVector32 = new SFVector3(sFVector3Array[i]);
            sFVector32.subtract(sFVector3);
            float f2 = sFVector32.length();
            f2 -= fArray[i];
            if (!(f2 < f)) continue;
            return true;
        }
        return false;
    }

    public boolean aaa(fhc fhc2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone placement request received from " + String.valueOf(fhc2.mvx) + "... Processing request...");
        SFVector3 sFVector3 = new SFVector3(this.gqn);
        sFVector3.subtract(fhc2.ahjl);
        float f = sFVector3.length();
        f -= this.gqo;
        if (f > SFClanConquestConfig.eng()) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone placement is too far away from the challenge city (Check #1)!... Cannot handle siege-stone placement request!");
            return false;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #1 Passed... Continuing...");
        if (f < SFClanConquestConfig.enf()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone position is too close to the challenged city (Check #2)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 8);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #2 Passed... Continuing...");
        if (this.acq(fhc2.ahjl)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone position is inside another holding's system-chat / buff zone (Check #2.5)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 12);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #2.5 Passed... Continuing...");
        if (!this.lje.akm(fhc2.mvx)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Requesting player is not a clan member (Check #3)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 1);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #3 Passed... Continuing...");
        bnv bnv2 = this.lje.aks(fhc2.mvx);
        if (bnv2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Player IS a clan member, but 'getClanMember()' returned null!!!");
            assert (false);
            return true;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Requesting player does not have a high enough rank in the clan to place siege-stones (Check #4)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 2);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #4 Passed... Continuing...");
        if (this.lor.eqh() >= SFClanConquestConfig.aac(this.kvk)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "The maximum number of siege-stones have already been placed for this challenge (Check #5)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 5);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #5 Passed... Continuing...");
        if (this.lnw <= 0.0) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone placement is not allowed at this point in the active challenge (Check #6)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 4);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #6 Passed... Continuing...");
        if (this.loq != null) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone placement is locked while another request is being processed (Check #7)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 7);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #7 Passed... Continuing...");
        if (!SFClanConquestConfig.aaa(fhc2.ahjm, this.kvk)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-stone resource-type does not match any of the allowed resource types for this city (Check #8)! Siege-Stone Item Resource-Type = " + fhc2.ahjm + ", City Type = " + String.valueOf((Object)this.kvk) + "... Denying siege-stone placement request!");
            this.aaa(fhc2, 10);
            return true;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Check #8 Passed... Continuing...");
        if (this.lor.eqh() == 0) {
            this.loq = fhc2.mvx;
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "All required checks passed!... Allowing siege-stone placement request!");
            this.aaa(fhc2, 11);
            return true;
        }
        for (crp crp2 : this.lor.eqk()) {
            if (crp2.gdz() == null || crp2.gdz().gav() == null) continue;
            SFVector3 sFVector32 = crp2.gdz().gav();
            sFVector32.subtract(fhc2.ahjl);
            float f2 = sFVector32.length();
            if (!(f2 < SFClanConquestConfig.enh())) continue;
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Placement position is too close to an already placed siege-stone (Check #9b)!... Denying siege-stone placement request!");
            this.aaa(fhc2, 6);
            return true;
        }
        this.loq = fhc2.mvx;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "All checks passed!... Allowing siege-stone placement request!");
        this.aaa(fhc2, 11);
        return true;
    }

    private void aaa(fhf fhf2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Siege-stone placement verification message received from " + String.valueOf(fhf2.mvx));
        if (this.loq == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Challenge is not locked for siege-stone placement!!!");
            assert (false);
            return;
        }
        this.loq = null;
        if (!this.lnt.isActivePhase()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Challenge is no longer in an active phase!");
            return;
        }
        bnv bnv2 = this.lje.aks(fhf2.mvx);
        if (bnv2 == null) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Player is no longer a clan member!");
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Player no longer has a sufficiently high enough rank in the clan to place siege-stones!");
            return;
        }
        if (!SFClanConquestConfig.aaa(fhf2.ahjm, this.kvk)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Resource type is not for a siege-stone item!!!... ResourceType = " + fhf2.ahjm);
            return;
        }
        if (!fhf2.ahkc) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Verification message indicates that it is not ok to place the siege-stone!");
            return;
        }
        String string = SFGamelogicInfo.sby().dww(fhf2.ahjm);
        string = string.toLowerCase();
        String string2 = string.replace(" item", "");
        int n = SFGamelogicInfo.sby().arm(string2);
        if (n < 0) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Could not find resource type for the siege-stone!!!... ItemName = " + string + ", StoneName = " + string2);
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "All final siege-stone verification checks complete, placing siege-stone!");
        this.lor.aaa(n, fhf2.etk, fhf2.mvx, fhf2.dqb);
        this.lob = (int)((float)this.lob + ((njb)SFGamelogicInfo.sby().dxj(fhf2.ahjm)).sjg());
        this.aaa(bnv2, n, fhf2.etk);
    }

    private void aaa(eoi eoi2) {
        if (this.lor.ann(eoi2.dbz)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneBindRemoveMessage", "Player removed from siege-stone!");
        } else {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneBindRemoveMessage", "Player is not bound to any of this challenge's siege-stones!");
        }
    }

    private void aaa(epf epf2) {
        if (this.lor.aam(epf2.dbz, epf2.afss)) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneSiegeStoneBindRemoveMessage", "Player removed from siege-stone!");
        } else {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneSiegeStoneBindRemoveMessage", "Player is not bound to any of this challenge's siege-stones!");
        }
    }

    private void aaa(fgh fgh2) {
        if (fgh2.kzc() > 0) {
            this.lje.acc(SFResourceConstants.ukv, fgh2.kzc());
            this.aah(fgh2.kzd(), fgh2.kzc());
        }
    }

    private void aaa(fhn fhn2) {
        this.loz += fhn2.eoz();
    }

    private void aaa(ffk ffk2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestCityStructureStatusNotificationMessage", "City-structure status-notification message received from " + String.valueOf(ffk2.aej()));
        if (!this.lnt.isActivePhase()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestCityStructureStatusNotificationMessage", "Challenge is not in an active phase!");
            return;
        }
        if (!ffk2.aej().equals(this.loh)) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestCityStructureStatusNotificationMessage", "Defender-challenge GUID does not match received message source!");
            return;
        }
        boolean bl = this.lol > ffk2.ahdh;
        this.lok = ffk2.ahdg;
        this.lol = ffk2.ahdh;
        if (this.lol > this.lom) {
            this.lom = this.lol;
        }
        if (bl) {
            this.ejq();
        }
        this.avv(3);
    }

    private void aaa(ffr ffr2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeEndedMessage", "Challenge ended message received from " + String.valueOf(ffr2.aej()) + ", Reason = " + ffr2.kxj());
        if (!ffr2.kxl()) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeEndedMessage", "Message received from an invalid sender!");
            assert (false);
            return;
        }
        switch (ffr2.kxj()) {
            case 1: 
            case 2: {
                this.aac(ffr2.kxk(), ffr2.kfx());
                break;
            }
            case 3: {
                if (SFClanConquestConfig.enm()) {
                    this.avs(ffr2.kxj());
                    break;
                }
                this.ejh();
                break;
            }
            case 4: {
                this.aim(false);
                break;
            }
            case 6: {
                this.avs(ffr2.kxj());
                break;
            }
            case 7: {
                this.eji();
            }
        }
    }

    private void aaa(fhj fhj2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSystemExtendCountdownTimerRequestMessage", "Extend count-down timer request message received from " + String.valueOf(fhj2.aej()));
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
            this.aab(fhj2);
            return;
        }
        boolean bl = false;
        switch (fhj2.ahkl) {
            case 2: {
                double d = this.lnu;
                this.lnu += fhj2.ahkm;
                this.lnv += fhj2.ahkm;
                if (this.lnw > 0.0) {
                    this.lnw += fhj2.ahkm;
                    this.lnx += fhj2.ahkm;
                }
                this.aaa(fhj2, d);
                bl = true;
                break;
            }
            case 3: {
                double d = this.lnu + SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.length();
                double d2 = fhj2.ahkn - 600.0;
                double d3 = fhj2.ahkn + 600.0 + 1800.0;
                d2 = nhd.aae(d2, 0.0, Double.MAX_VALUE);
                if (fhj2.ahkn > 1800.0) {
                    this.aab(fhj2);
                    break;
                }
                if (this.lnu < 60.0) {
                    if (this.lnw > d2 && this.lnw < d3) {
                        double d4 = d3 + 1800.0;
                        this.lnx += d4;
                        this.lnw += d4;
                        bl = true;
                    }
                    this.aab(fhj2);
                    break;
                }
                if (d < d2) {
                    this.aab(fhj2);
                    break;
                }
                if (this.lnu - SFClanConquestConfig.emd() > d3) {
                    if (this.lnw > d2 && this.lnw < d3) {
                        double d5 = d3 + 1800.0;
                        this.lnx += d5;
                        this.lnw += d5;
                        bl = true;
                    }
                    this.aab(fhj2);
                    break;
                }
                double d6 = d3 + 1800.0;
                double d7 = this.lnu;
                this.lnu += d6;
                this.lnv += d6;
                if (this.lnw > 0.0) {
                    this.lnw += d6;
                    this.lnx += d6;
                }
                this.aaa(fhj2, d7);
                bl = true;
                break;
            }
            case 1: {
                if (!(this.lnu <= fhj2.ahkn)) break;
                double d = this.lnu;
                this.lnu += fhj2.ahkm;
                this.lnv += fhj2.ahkm;
                if (this.lnw > 0.0 && this.lnw <= fhj2.ahkn) {
                    this.lnw += fhj2.ahkm;
                    this.lnx += fhj2.ahkm;
                }
                this.aaa(fhj2, d);
                bl = true;
            }
        }
        if (bl) {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_COUTDOWN_TIME_EXTENDED, new nmc(fhj2.fnw));
            this.avv(0);
        }
    }

    private void aaa(fgb fgb2) {
        double d;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeTimerAdjustedMessage", "Timer adjusted notification received from " + String.valueOf(fgb2.aej()));
        this.lnu = d = fgb2.kyu() - (this.MessageDelegator.fcs().TotalTime - fgb2.kyv());
        if (fgb2.kyw() != null) {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CLAN_EXTENSION_SHARD_ACTIVATED_ATTACKER, new nmc(fgb2.kyw()), new nmc(this.log), new nmc(this.gql), new nmc(SFClanConquestConfig.adg(this.lnu)));
        }
        this.avv(0);
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleSystemMessageSendingErrorMessage", "Message delivery failed! Failed Message Type = " + gxy2.lpb() + ", Intended Recipient = " + String.valueOf(gxy2.kot()));
        switch (gxy2.akci) {
            case 20000: {
                break;
            }
            case 19982: {
                break;
            }
            case 19986: 
            case 19987: 
            case 19999: {
                if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED) break;
                this.ail(true);
                this.ejv();
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    private void aaa(ffw ffw2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengePersistenceRestoreResponseMessage", "Persistence restore response message received from " + String.valueOf(ffw2.aej()));
        this.lnq = ffw2.eii();
        this.log = ffw2.awc();
        this.loh = ffw2.aej();
        this.gql = ffw2.dxa();
        this.gqn = ffw2.dxc();
        this.gqo = ffw2.dxb();
        this.loj = ffw2.eis();
        this.kvk = ffw2.dxi();
    }

    private void aaa(ffs ffs2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengePersistenceRestoreCompletionMessage", "Persistence restore completion message received from " + String.valueOf(ffs2.aej()));
        this.aii(false);
        this.aik(this.lnt.isAttackerAllowedToBuild());
        this.lou = ffs2.eiy();
        if (this.loo.isEmpty()) {
            this.lon = false;
            this.lno.aaa(this);
            this.avv(0);
        } else {
            for (nhz nhz2 : this.loo) {
                this.lor.aaa((Integer)((nlc)nhz2.bszv).bszv, (SFVector3)((nlc)nhz2.bszv).bszw, (String)((nlc)nhz2.bszv).bszx, (SFGUID)((nhz)nhz2.bszw).bszv, (String)((nhz)nhz2.bszw).bszw);
            }
        }
    }

    public boolean aaa(epg epg2) {
        return this.lor.aab(epg2.afry, epg2.abny, epg2.gao) != null;
    }

    @Override
    public String toString() {
        String string = "GUID = " + String.valueOf(this.GUID) + ", ID = " + this.lnp + ", Defender Challenge GUID = " + String.valueOf(this.loh) + ", Defender Challenge ID = " + this.lnq;
        String string2 = "Clan = " + this.lje.awc() + " " + String.valueOf(this.lje.getGUID()) + ", Initiating Player = '" + this.lod + " " + this.loe + "' " + String.valueOf(this.loc);
        String string3 = "CurrentPhase = " + String.valueOf((Object)this.lnt) + ", Active = " + this.lnt.isActivePhase() + ", Start-Time = " + this.lnr + ", Phase-Timer = " + this.lnu;
        String string4 = "Defender Clan = " + this.log + " " + String.valueOf(this.lof) + ", Challenged City = " + this.gql + " " + String.valueOf(this.lms) + ", City Location = " + String.valueOf(this.gqn);
        String string5 = "Siege-Stones Placed = " + this.lor.eqh() + ", Wager = " + this.loa + ", Additional Costs = " + this.lob;
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2 + " : " + string3 + " : " + string4 + " : " + string5;
    }
}

