// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.framework.object.city.faction.SFFactionSiegeConfig;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class bne
extends cgf
implements dua,
dub {
    private static final String lby = bne.class.getSimpleName();
    private final bnh lbz;
    private final Set lca;
    private final SFGUID lcb;
    private dud lcc = null;
    private final int lcd = 0;
    private final int clus = 1;
    private static final double clut = 10.0;
    private static final int cluu = 12;
    private int cluv = 0;
    private final int cmrt = 2;
    private static final double cmru = 60.0;
    private duc cmrv = null;
    private dud cluw = null;
    private dtv lce;
    private dtu lcf;
    final rkb cmrw = new rkb();
    private final ndk lcg = new bnf(this);
    private Map lch = ner.rzk();
    private final List lci = new ArrayList(SFGamelogicInfo.sdx().getTowerDamageNotificationThresholds());
    private final rhl cmrx = new rhl(SFGamelogicInfo.yrp().getLeaveWindowMs(), SFGamelogicInfo.yrp().getPreparationMs(), SFGamelogicInfo.yrp().getSiegeMs());
    private dud cmry = null;
    private static final int cmrz = 3;
    private static final double cmsa = 2.0;
    private boolean cmsb = false;
    private long cmsc = 0L;
    private final ConcurrentLinkedQueue cmsd = new ConcurrentLinkedQueue();
    private duc cmse = null;
    private static final int cmsf = 4;
    private static final double cmsg = 1.0;
    private static final double cmsh = 30.0;
    private boolean cmsi = false;
    private boolean cmsj = false;
    private double cmsk = 0.0;
    private boolean cfsn = false;

    public bne(bnh bnh2, Set set2, SFGUID sFGUID) {
        this.lbz = bnh2;
        this.lca = set2;
        this.lcb = sFGUID;
        for (bmi bmi2 : this.lca) {
            this.lch.put(bmi2.dxq(), new bni());
        }
        Collections.sort(this.lci);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.edv();
        this.whx();
        this.cmrv = new duc(60.0, this, 2);
        this.cmrv.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cmrv);
        this.wra();
        this.cmse = new duc(1.0, this, 4);
        this.cmse.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cmse);
    }

    @Override
    public void aha(int n) {
        if (n == 2) {
            this.wqu();
            this.wrp();
        } else if (n == 4) {
            this.wrb();
        }
    }

    public void aaa(SFCityServer$InvulnerableState sFCityServer$InvulnerableState) {
        if (!rhj.bwf(this.cmrx.isActive())) {
            return;
        }
        if (sFCityServer$InvulnerableState == SFCityServer$InvulnerableState.Invulnerable) {
            this.edm();
        } else {
            this.edw();
        }
    }

    private void edm() {
        this.edn();
    }

    private void edn() {
        if (this.lbz.ebl()) {
            this.edq();
        }
        this.wqw();
        this.edv();
        this.lbz.ecc();
        this.aaa(SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE);
        this.afu(this.lbz.ecv());
    }

    private void aaa(SFStructureStatus sFStructureStatus) {
        dqa dqa2 = this.lbz.ece();
        if (dqa2 == null) {
            return;
        }
        dqa2.aab(sFStructureStatus);
        this.whw();
        this.wqu();
    }

    private void wqu() {
        if (net.cdvn == null) {
            return;
        }
        if (this.lbz == null || this.lbz.dxa() == null) {
            return;
        }
        dqa dqa2 = this.lbz.ece();
        if (dqa2 == null) {
            return;
        }
        int n = 0;
        for (bmi bmi2 : this.lca) {
            if (!bmi2.isEnabled()) continue;
            ++n;
        }
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), net.cdvn);
        ror.aaa(eon2, this.lbz.dxa(), dqa2.xjg().ordinal(), this.wqv(), this.lca.size(), n);
        this.MessageDelegator.abd(eon2);
    }

    private int wqv() {
        boolean bl = this.lcc != null;
        int n = bl ? (int)((this.lcc.fyr() - this.MessageDelegator.fcs().TotalTime) / 1.0) : -1;
        return rhj.aaa(this.cmrx.isActive(), this.cmrx.aed(System.currentTimeMillis()), bl, n, this.lbz.eaf(), this.lbz.why(), this.lbz.ecv());
    }

    boolean eth(int n) {
        ArrayList arrayList = new ArrayList(this.lca);
        Collections.sort(arrayList, new rdv(this));
        for (bmi bmi2 : arrayList) {
            if (bmi2 == null || !bmi2.dxw() || !bmi2.isEnabled() || n >= 0 && bmi2.dxq() != n || !(bmi2.dyi() instanceof dqb) || !((dqb)bmi2.dyi()).wic()) continue;
            nhv.aav(2, lby, "adminBreakOneGuardTower() disabled tower element " + bmi2.dxq() + " on " + this.lbz.dxa());
            return true;
        }
        nhv.aav(2, lby, "adminBreakOneGuardTower() nothing to disable on " + this.lbz.dxa() + (String)(n >= 0 ? " for element " + n : " (no towers left standing)"));
        return false;
    }

    String whv() {
        ArrayList arrayList = new ArrayList(this.lca);
        Collections.sort(arrayList, new rdw(this));
        StringBuilder stringBuilder = new StringBuilder();
        for (bmi bmi2 : arrayList) {
            if (bmi2 == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(bmi2.dxq()).append(bmi2.isEnabled() ? " up" : " down");
        }
        return stringBuilder.toString();
    }

    private void whw() {
        dqa dqa2 = this.lbz.ece();
        if (dqa2 == null) {
            return;
        }
        int n = 0;
        for (bmi bmi2 : this.lca) {
            if (!bmi2.isEnabled()) continue;
            ++n;
        }
        boolean bl = dqa2.etj(bne.ami(this.lca.size(), n));
        if (bl) {
            this.cluv = 0;
            return;
        }
        if (this.cluv >= 12) {
            nhv.aav(4, "SFCityFactionChallengeManager", "publishGuardTowerCounts() gave up after " + this.cluv + " attempts; the bind stone structure has no physical object");
            return;
        }
        ++this.cluv;
        this.whx();
    }

    private void whx() {
        if (this.cluw != null) {
            return;
        }
        this.cluw = new dud(10.0, this, 1);
        this.cluw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cluw);
    }

    private static int ami(int n, int n2) {
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n > 255) {
            n = 255;
        }
        if (n2 > 255) {
            n2 = 255;
        }
        return n << 8 | n2;
    }

    private void afu(float f) {
        dqa dqa2 = this.lbz.ece();
        if (dqa2 == null) {
            return;
        }
        dqa2.aom(f);
    }

    public void wgi() {
        for (bmi bmi2 : this.lca) {
            if (bmi2.isEnabled()) continue;
            this.cfsn = true;
            return;
        }
    }

    public void ewf(int n) {
        this.cmrw.eyc(n);
    }

    public void edo() {
        int n = 0;
        int n2 = this.lca.size();
        for (bmi bmi2 : this.lca) {
            if (!bmi2.isEnabled()) continue;
            ++n;
        }
        this.whw();
        if (n < n2) {
            if (!this.cfsn) {
                this.abz(n2, n);
            }
        } else {
            this.cfsn = false;
            if (rhj.bwg(this.cmrx.isActive()) && this.lbz.ebl()) {
                this.edq();
                this.wqw();
                if (SFGamelogicInfo.sdx().isHealBindStoneOnGuardTowersRestored()) {
                    this.lbz.ecc();
                }
            }
        }
    }

    public void edp() {
        boolean bl = this.lbz.eaf();
        boolean bl2 = this.cmrx.isActive();
        if (rhj.aam(bl, this.cmrx.ele())) {
            this.cmrw.wuk();
        }
        int n = 0;
        int n2 = this.lca.size();
        for (bmi bmi2 : this.lca) {
            if (!bmi2.isEnabled()) continue;
            ++n;
        }
        this.whw();
        if (!rhj.abh(bl, bl2)) {
            if (!this.cfsn) {
                this.aby(n2, n);
            }
            return;
        }
        if (n > 0 && !this.cfsn) {
            this.aby(n2, n);
        } else if (!this.lbz.ebl()) {
            this.edr();
        }
    }

    private void edq() {
        nhv.acv(lby, "Entering invulnerable bindstone phase");
        this.edu();
        if (this.lcf != null) {
            this.lcf.jnv();
            this.lcf = null;
        }
        if (this.lce != null) {
            this.lce.aab(this.lcg);
            this.lce = null;
        }
        this.lbz.ahy(false);
        this.edz();
    }

    private void edr() {
        this.cmrw.wul();
        this.edu();
        double d = (double)SFGamelogicInfo.sdx().getBindStoneVulnerabilityCountdown() * 1.0;
        if (d <= 0.0) {
            nhv.acv(lby, "Skipping bindstone vulnerability countdown because it has a duration of " + d);
            this.eds();
            return;
        }
        nhv.acv(lby, "Entering bindstone vulnerability countdown phase");
        this.lcc = new dud(d, this, 0);
        this.lcc.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lcc);
        this.acw(d);
        this.aaa(SFStructureStatus.FACTION_BIND_STONE_COUNTING_DOWN);
        this.afu((float)(d / 1.0));
    }

    private void eds() {
        nhv.acv(lby, "Entering vulnerable bindstone phase");
        this.lbz.ahy(true);
        this.wrl();
        this.eea();
        this.aaa(SFStructureStatus.FACTION_BIND_STONE_VULNERABLE);
        this.afu(this.lbz.why());
    }

    private void wqw() {
        this.cmrw.aab(this.lbz.getMessageDelegator(), this.lbz.getGUID(), this.lbz.dxa(), this.lbz.dxc(), this.lbz.eae(), this.lbz.eeg());
    }

    void edt() {
        if (this.lce == null || !this.lce.xqt()) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = this.lce.jnx();
        int n = this.cmrx.ele();
        int n2 = rhj.aan(sFRaceAlliance);
        int n3 = rhj.aaa(this.lbz.eaf(), n, this.cmrx.wrz(), n2);
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromOrdinal(n3);
        nhv.acv(lby, "Bindstone killed. Damage leader: " + String.valueOf((Object)sFRaceAlliance) + ", siege phase " + n + ", winning race alliance: " + String.valueOf((Object)sFRaceAlliance2));
        if (sFRaceAlliance2 == null || sFRaceAlliance2 == SFRaceAlliance.UNKNOWN) {
            return;
        }
        if (n == 3) {
            this.cmrx.aec(System.currentTimeMillis());
            this.cmsb = false;
            this.wro();
            this.lce.aab(this.lcg);
            this.lce = null;
            this.lcf = null;
            if (this.lbz.ebl()) {
                this.lbz.ahy(false);
            }
            this.acn(1.0f, 1.0f);
            this.lbz.bwe(false);
            this.wrc();
            nhv.aav(4, lby, "faction siege on " + this.lbz.dxa() + ": bind stone destroyed, captured by " + String.valueOf((Object)sFRaceAlliance2) + " from " + String.valueOf((Object)this.lbz.eae()));
        }
        if (sFRaceAlliance2 != this.lbz.eae()) {
            this.cmrw.aaa(this.lbz.getMessageDelegator(), this.lbz.getGUID(), this.lbz.dxa(), this.lbz.dxc(), sFRaceAlliance2, this.lbz.eeg());
        }
        exa exa2 = (exa)this.MessageDelegator.aap(18755, this.getGUID(), this.lbz.getGUID());
        exa2.ckj(sFRaceAlliance2.ordinal());
        this.lbz.receiveMessage(exa2);
        this.lbz.eaj();
    }

    @Override
    public void agz(int n) {
        if (n == 0) {
            this.lcc = null;
            this.eds();
        } else if (n == 1) {
            this.cluw = null;
            this.whw();
        } else if (n == 3) {
            this.cmry = null;
            this.adw(System.currentTimeMillis());
        } else {
            nhv.acz("SFFactionCityChallengeManager", "onTimerFinished: Unhandled timer tag " + n);
        }
    }

    private void edu() {
        if (this.lcc == null) {
            return;
        }
        this.lcc.jod();
        this.lcc = null;
    }

    public void aab(float f, SFGUID sFGUID, boolean bl) {
        if (this.lcf == null) {
            return;
        }
        if (bl && !this.cmsb && this.cmrx.ele() == 3) {
            this.cmsb = true;
            this.cmsc = System.currentTimeMillis();
        }
        SFGUID sFGUID2 = net.bmt(sFGUID);
        this.lcf.aaa(sFGUID2, f, bl, this.MessageDelegator.fcs().TotalTime);
    }

    private void edv() {
        if (!this.lbz.eaf()) {
            return;
        }
        for (bmi bmi2 : this.lca) {
            if (!bmi2.dxw()) continue;
            bmi2.dyi().jkd();
        }
    }

    private void edw() {
        int n = rhj.abg(this.lbz.eaf(), this.cmrx.isActive());
        if (n == 0) {
            return;
        }
        if (n == 1) {
            this.wqx();
            return;
        }
        this.cmrw.wuj();
        this.eds();
    }

    private void wqx() {
        this.edu();
        if (this.lbz.ebl()) {
            this.edq();
        }
        this.aaa(SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE);
        this.afu(-1.0f);
    }

    public void edy() {
        if (!rhj.bwf(this.cmrx.isActive())) {
            return;
        }
        this.edq();
    }

    public boolean wqy() {
        return this.cmsi;
    }

    public rhm wqz() {
        return rhm.aaa(this.cmrx);
    }

    public void aaa(rhm rhm2) {
        boolean bl;
        SFFactionSiegeConfig sFFactionSiegeConfig;
        if (rhm2 == null) {
            return;
        }
        if (this.cmrx.isActive()) {
            nhv.aav(4, lby, "restoreFactionSiege() on " + this.lbz.dxa() + " ignored: a siege is already running (" + String.valueOf(this.cmrx) + "), record " + String.valueOf(rhm2));
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = rhj.aaa(rhm2.cmvk, rhm2.cmvm, l, (sFFactionSiegeConfig = SFGamelogicInfo.yrp()).getLeaveWindowMs(), sFFactionSiegeConfig.getPreparationMs(), sFFactionSiegeConfig.getSiegeMs());
        boolean bl2 = bl = l2 != rhm2.cmvm;
        if (bl) {
            nhv.aav(4, lby, "faction siege record of " + this.lbz.dxa() + ": phase " + rhl.eww(rhm2.cmvk) + " ends at " + rhm2.cmvm + ", beyond now (" + l + ") + the phase's own duration; capped to " + l2 + " (record " + String.valueOf(rhm2) + ")");
            rhm rhm3 = new rhm();
            rhm3.cmvk = rhm2.cmvk;
            rhm3.cmvl = rhm2.cmvl;
            rhm3.cmvm = l2;
            rhm3.cmvn = rhm2.cmvn;
            rhm3.cmvo = rhm2.cmvo;
            rhm2 = rhm3;
        }
        rhm2.aab(this.cmrx);
        this.wrj();
        if (bl) {
            this.wrc();
        }
    }

    private void wra() {
        this.cmsj = true;
        rho.aaa(this.lbz.dxa(), this.cmsd, new rgx(this));
    }

    private void wrb() {
        Runnable runnable;
        while ((runnable = (Runnable)this.cmsd.poll()) != null) {
            try {
                runnable.run();
            }
            catch (RuntimeException runtimeException) {
                nhv.aav(5, lby, "applying the faction siege record of " + this.lbz.dxa() + " failed: " + String.valueOf(runtimeException));
            }
        }
        if (this.cmsi) {
            if (this.cmse != null) {
                this.cmse.stop();
                this.cmse = null;
            }
            return;
        }
        if (!this.cmsj && this.MessageDelegator.fcs().TotalTime >= this.cmsk) {
            this.wra();
        }
    }

    void aaa(rhm rhm2, boolean bl) {
        this.cmsj = false;
        if (this.cmsi) {
            return;
        }
        if (!bl) {
            this.cmsk = this.MessageDelegator.fcs().TotalTime + 30.0;
            nhv.aav(4, lby, "faction siege record of " + this.lbz.dxa() + " could not be read; the holding cannot be declared on until it is (retry in 30 s)");
            return;
        }
        this.cmsi = true;
        this.aaa(rhm2);
        this.wrp();
    }

    private void wrc() {
        if (!this.cmsi) {
            return;
        }
        rhm rhm2 = this.wqz();
        if (!rho.aaa(this.lbz.dxa(), rhm2)) {
            nhv.aav(5, lby, "faction siege on " + this.lbz.dxa() + ": record not saved: " + String.valueOf(rhm2));
        }
    }

    public boolean ewg(int n) {
        if (!this.cmsi) {
            return false;
        }
        if (!this.lbz.eaf()) {
            return false;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        int n2 = rhj.aan(this.lbz.eae());
        if (rhj.aan(sFRaceAlliance) == -1 || n2 == -1 || n == n2) {
            return false;
        }
        long l = System.currentTimeMillis();
        if (!this.cmrx.aac(n, n2, l)) {
            return false;
        }
        nhv.aav(4, lby, "faction siege DECLARED on " + this.lbz.dxa() + " by " + String.valueOf((Object)sFRaceAlliance) + " against " + String.valueOf((Object)this.lbz.eae()) + "; preparation in " + this.cmrx.aed(l) + " s");
        this.cmrw.wuj();
        this.edu();
        this.wrm();
        if (this.lbz.ebl()) {
            this.lbz.ahy(false);
        }
        this.acl(n, true);
        this.wrn();
        this.wrc();
        this.wrp();
        return true;
    }

    public boolean ewh(int n) {
        boolean bl = this.ewg(n);
        nhv.aav(2, lby, "adminForceDeclare(" + n + ") on " + this.lbz.dxa() + ": " + (bl ? "declared" : "refused (record not loaded, neutral, own or unknown alliance, or a siege already running)"));
        return bl;
    }

    public boolean wrd() {
        if (!this.cmrx.isActive()) {
            nhv.aav(2, lby, "adminAdvanceFactionSiegePhase() on " + this.lbz.dxa() + ": no siege running");
            return false;
        }
        long l = System.currentTimeMillis();
        int n = this.cmrx.ele();
        this.cmrx.aaa(n, this.cmrx.wrz(), l, this.cmrx.wsb(), this.cmrx.wsc());
        this.cmsb = false;
        this.adw(l);
        nhv.aav(2, lby, "adminAdvanceFactionSiegePhase() on " + this.lbz.dxa() + ": " + rhl.eww(n) + " -> " + rhl.eww(this.cmrx.ele()));
        return true;
    }

    public int wre() {
        return this.cmrx.ele();
    }

    public boolean wrf() {
        return this.cmrx.isActive();
    }

    public int wrg() {
        if (this.cmrx.ele() != 3) {
            return -1;
        }
        return this.cmrx.wrz();
    }

    public boolean wrh() {
        return rhj.ewu(this.cmrx.ele());
    }

    public void wri() {
        if (!this.cmrx.isActive()) {
            return;
        }
        nhv.aav(4, lby, "faction siege on " + this.lbz.dxa() + " ABANDONED: the holding changed hands outside the siege (owner now " + String.valueOf((Object)this.lbz.eae()) + ")");
        this.cmrw.wuj();
        this.cmrx.wrx();
        this.wro();
        this.cmsb = false;
        this.wrm();
        this.acn(1.0f, 1.0f);
        this.lbz.bwe(false);
        if (this.lbz.ebl()) {
            this.lbz.ahy(false);
        }
        this.aaa(SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE);
        this.wrc();
    }

    private void wrj() {
        int n;
        if (!this.cmrx.isActive()) {
            return;
        }
        long l = System.currentTimeMillis();
        int n2 = this.cmrx.ele();
        int n3 = this.cmrx.wrz();
        int n4 = rhj.aan(SFRaceAlliance.getRaceAllianceFromOrdinal(n3));
        boolean bl = this.lbz.eaf();
        boolean bl2 = rhj.aaa(n2, bl, n = rhj.aan(this.lbz.eae()), n4, this.cmrx.wsb());
        int[] nArray = bl2 ? rhj.aaa(this.cmrx, l) : new int[]{};
        int n5 = rhj.aaa(bl2, nArray, this.cmrx.ele());
        boolean bl3 = rhj.ewv(n5);
        nhv.aav(4, lby, "faction siege RESUMED on " + this.lbz.dxa() + ": stored phase " + rhl.eww(n2) + ", attacker " + n3 + ", " + nArray.length + " phase(s) ended during the downtime, resume action " + n5);
        if (n5 == 5) {
            this.cmrx.wrx();
        } else if (n5 == 1) {
            this.acl(n4, bl3);
        } else if (n5 == 2) {
            this.acm(n4, bl3);
        } else if (n5 == 3) {
            this.acn(n4, bl3);
        } else if (n5 == 4) {
            this.aco(n4, bl3);
        }
        if (this.cmrx.isActive()) {
            this.wrn();
        }
        if (n5 == 5 || nArray.length > 0) {
            this.wrc();
        }
    }

    private void adw(long l) {
        if (!this.cmrx.isActive()) {
            this.wro();
            return;
        }
        int n = this.cmrx.wrz();
        int n2 = rhj.aaa(this.cmrx, l, this.cmsb, l - this.cmsc, new rgy(this, n));
        if (n2 == -1) {
            this.amd(2.0);
            return;
        }
        if (this.cmrx.isActive()) {
            this.wrn();
        } else {
            this.wro();
        }
        if (n2 > 0) {
            this.wrc();
        }
    }

    void amw(int n, int n2) {
        if (n == 1) {
            this.acm(n2, true);
        } else if (n == 2) {
            this.acn(n2, true);
        } else if (n == 3) {
            this.aco(n2, true);
        }
    }

    private void acl(int n, boolean bl) {
        this.acn(1.0f, 1.0f);
        this.lbz.bwe(false);
        this.wrk();
        if (!bl) {
            return;
        }
        long l = this.cmrx.wsa() - System.currentTimeMillis();
        long l2 = l + SFGamelogicInfo.yrp().getPreparationMs();
        String string = this.lbz.dxa();
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_DECLARED_DEFENDER, this.lbz.eae(), rhc.aaa(n, string, l, l2));
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_DECLARED_ATTACKER, SFRaceAlliance.getRaceAllianceFromOrdinal(n), rhc.aaa(n, string, l, l2));
    }

    private void acm(int n, boolean bl) {
        SFFactionSiegeConfig sFFactionSiegeConfig = SFGamelogicInfo.yrp();
        this.acn(sFFactionSiegeConfig.getPreparationTowerDamageMultiplier(), sFFactionSiegeConfig.getPreparationTowerRadiusMultiplier());
        this.lbz.bwe(false);
        this.wrk();
        nhv.aav(4, lby, "faction siege on " + this.lbz.dxa() + ": PREPARATION, towers x" + sFFactionSiegeConfig.getPreparationTowerDamageMultiplier() + " damage, x" + sFFactionSiegeConfig.getPreparationTowerRadiusMultiplier() + " radius");
        if (!bl) {
            return;
        }
        long l = this.cmrx.wsa() - System.currentTimeMillis();
        String string = this.lbz.dxa();
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_PREPARATION_STARTED, this.lbz.eae(), rhc.aae(string, l));
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_PREPARATION_STARTED, SFRaceAlliance.getRaceAllianceFromOrdinal(n), rhc.aae(string, l));
    }

    private void acn(int n, boolean bl) {
        this.acn(1.0f, 1.0f);
        this.edu();
        this.cmsb = false;
        this.lbz.ecc();
        this.wrl();
        this.lbz.ahy(true);
        this.lbz.bwe(true);
        this.wrk();
        nhv.aav(4, lby, "faction siege on " + this.lbz.dxa() + ": SIEGE hour, attacker " + String.valueOf((Object)SFRaceAlliance.getRaceAllianceFromOrdinal(n)));
        if (!bl) {
            return;
        }
        long l = this.cmrx.wsa() - System.currentTimeMillis();
        String string = this.lbz.dxa();
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_STARTED_DEFENDER, this.lbz.eae(), rhc.aaf(string, l));
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_STARTED_ATTACKER, SFRaceAlliance.getRaceAllianceFromOrdinal(n), rhc.aaf(string, l));
    }

    private void aco(int n, boolean bl) {
        this.cmsb = false;
        this.wrm();
        this.acn(1.0f, 1.0f);
        this.lbz.bwe(false);
        if (this.lbz.ebl()) {
            this.lbz.ahy(false);
        }
        this.wqw();
        this.edv();
        this.lbz.ecc();
        this.aaa(SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE);
        this.afu(this.lbz.ecv());
        nhv.aav(4, lby, "faction siege on " + this.lbz.dxa() + ": DEFENDED by " + String.valueOf((Object)this.lbz.eae()) + " against " + String.valueOf((Object)SFRaceAlliance.getRaceAllianceFromOrdinal(n)));
        if (!bl) {
            return;
        }
        String string = this.lbz.dxa();
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_DEFENDED, this.lbz.eae(), rhc.acr(string, n));
        this.aaa(SFChatConstants$ChatNotificationType.FACTION_SIEGE_FAILED, SFRaceAlliance.getRaceAllianceFromOrdinal(n), rhc.cjo(string));
    }

    private void wrk() {
        this.aaa(rhj.ewt(this.cmrx.ele()));
        this.afu(this.cmrx.aed(System.currentTimeMillis()));
    }

    private void acn(float f, float f2) {
        for (bmi bmi2 : this.lca) {
            if (bmi2 == null || !(bmi2.dyi() instanceof dqb)) continue;
            ((dqb)bmi2.dyi()).ack(f, f2);
        }
    }

    private void wrl() {
        this.wrm();
        this.lce = new dtv();
        this.lcf = new dtu(this.lcb, this.lce, SFGamelogicInfo.sdx().getChallengeDamageEventExpirationThresholdSeconds(), SFGamelogicInfo.sdx().getChallengeDamageLogEndGracePeriodSeconds());
        this.lcf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lcf);
        this.lce.aaa(this.lcg);
        this.cmrw.wum();
        this.lce.aaa(new rgz(this));
    }

    private void wrm() {
        if (this.lce != null) {
            this.lce.aab(this.lcg);
            this.lce = null;
        }
        if (this.lcf != null) {
            this.lcf.jnv();
            this.lcf = null;
        }
    }

    private void wrn() {
        if (!this.cmrx.isActive()) {
            this.wro();
            return;
        }
        long l = this.cmrx.wsa() - System.currentTimeMillis();
        this.amd(rhj.aea(l));
    }

    private void amd(double d) {
        this.wro();
        this.cmry = new dud(d * 1.0, this, 3);
        this.cmry.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cmry);
    }

    private void wro() {
        if (this.cmry == null) {
            return;
        }
        this.cmry.jod();
        this.cmry = null;
    }

    private void wrp() {
        if (!rhj.aab(this.cmsi, this.cmrx.wsc())) {
            return;
        }
        if (net.cdvn == null) {
            return;
        }
        if (this.lbz == null || this.lbz.dxa() == null) {
            return;
        }
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), net.cdvn);
        rov.aab(eon2, this.cmrx.wsb(), this.lbz.dxa(), this.cmrx.wsc());
        this.MessageDelegator.abd(eon2);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFRaceAlliance sFRaceAlliance, nlg[] nlgArray) {
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return;
        }
        if (net.bpav.get((Object)sFRaceAlliance) == null) {
            return;
        }
        this.aaa(this.aah(sFChatConstants$ChatNotificationType, nlgArray), sFRaceAlliance);
    }

    public void aab(int n, float f, SFGUID sFGUID, boolean bl, float f2) {
        bni bni2 = (bni)this.lch.get(n);
        if (bni2 == null) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - bni2.eei();
        int n2 = (int)(f2 * 100.0f);
        for (Integer n3 : this.lci) {
            if (n2 > n3) continue;
            if (d < (double)SFGamelogicInfo.sdx().getTowerDamageNotificationCooldownSeconds() && bni2.eeh() <= n3) {
                return;
            }
            this.aup(n3);
            bni2.acy(this.MessageDelegator.fcs().TotalTime);
            bni2.aur(n3);
            return;
        }
    }

    private void aup(int n) {
        euj euj2 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_OWN_GUARD_TOWER_DAMAGED_BELOW_THRESHOLD, new nmc(this.lbz.dxa()), new nls(n));
        this.aac((euj)euj2.clone());
    }

    private void aby(int n, int n2) {
        euj euj2 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_GUARD_TOWER_DISABLED, new nmc(this.lbz.dxa()), new nls(n2), new nls(n));
        this.aab(euj2);
        this.aac((euj)euj2.clone());
    }

    private void abz(int n, int n2) {
        euj euj2 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_GUARD_TOWER_ENABLED, new nmc(this.lbz.dxa()), new nls(n2), new nls(n));
        this.aab(euj2);
        this.aac((euj)euj2.clone());
    }

    private void edz() {
        euj euj2 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_ENEMY_BIND_STONE_INVULNERABLE, new nmc(this.lbz.dxa()));
        this.aab(euj2);
        euj euj3 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_OWN_BIND_STONE_INVULNERABLE, new nmc(this.lbz.dxa()));
        this.aac(euj3);
    }

    private void acw(double d) {
        euj euj2 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_VULNERABILITY_COUNTDOWN_STARTED, new nmc(this.lbz.dxa()), new nly(SFGameTime.getFormattedTimeRemainingFromSecondsPretty(d)));
        this.aab(euj2);
        this.aac((euj)euj2.clone());
    }

    private void eea() {
        euj euj2 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_ENEMY_BIND_STONE_VULNERABLE, new nmc(this.lbz.dxa()));
        this.aab(euj2);
        euj euj3 = this.aah(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_CITY_OWN_BIND_STONE_VULNERABLE, new nmc(this.lbz.dxa()));
        this.aac(euj3);
    }

    private void aab(euj euj2) {
        Set set2 = this.lbz.eeg();
        SFRaceAlliance sFRaceAlliance = this.lbz.eae();
        for (dty dty2 : set2) {
            if (sFRaceAlliance.isPlayerAnAlly(dty2) || !dty2.isLawful() || dty2.ayv()) continue;
            euj euj3 = (euj)euj2.clone();
            euj3.bfa(dty2.boo());
            this.MessageDelegator.abd(euj3);
        }
    }

    private void aac(euj euj2) {
        this.aaa(euj2, this.lbz.eae());
    }

    private void aaa(euj euj2, SFRaceAlliance sFRaceAlliance) {
        if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return;
        }
        euj2.bfa((SFGUID)net.bpav.get((Object)sFRaceAlliance));
        this.MessageDelegator.abd(euj2);
    }

    private euj aah(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, null);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        return euj2;
    }
}

