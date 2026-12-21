// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class jwk
extends crn {
    private int dXV = -1;
    private int dXW = 0;
    private boolean jTg = false;
    private crs jTh;
    private lbj jTi;
    private Map jTk = kvs.cgz();
    private Map jTl = kvs.cgz();
    private Map jTm = kvs.cgz();
    private Map jTn = kvs.cgz();
    private Map jTo = kvs.cgz();
    private Map jTp = kvs.cgz();
    private Map jTq = kvs.cgz();
    private Map lFy = kvs.cgz();
    private LinkedList lFz = kvs.cgD();
    private Set lFA = kvs.cgA();
    private LinkedList lFB = kvs.cgD();
    private Set jTs = kvs.cgK();
    private Set jTt = kvs.cgK();
    private Set jTu = kvs.cgK();
    private Map jTv = new IdentityHashMap();
    private LinkedList jTw = kvs.cgD();
    private LinkedList jTx = kvs.cgD();

    private final boolean bVu() {
        return this.dXV >= 0 && this.dXW > 0;
    }

    private boolean bVv() {
        return this.jTh != null;
    }

    private boolean bVw() {
        return this.jTg;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void cleanUp() {
        this.b(this.jTh);
        this.b(this.jTi);
        for (liu liu2 : this.jTw) {
            this.b(liu2);
        }
        this.jTw.clear();
        for (liu liu2 : this.jTx) {
            this.b(liu2);
        }
        this.jTx.clear();
        for (liu liu2 : this.lFB) {
            this.b(liu2);
        }
        this.lFB.clear();
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.bVw()) {
            return;
        }
        this.cvH();
    }

    @Override
    protected void e(jqk jqk2) {
        SFMessageBase sFMessageBase = (SFMessageBase)this.jTv.remove(jqk2);
        if (sFMessageBase != null) {
            this.a(sFMessageBase, jqk2);
            return;
        }
        switch (jqk2.jOd) {
            case GAMELOGIC_SERVER_STARTUP: {
                this.bNT();
                break;
            }
            case LOAD_ONE_CHARACTER: {
                this.a((gui)jqk2);
                break;
            }
            case CREATE_NEW_CHARACTER: {
                this.a((kfm)jqk2);
                break;
            }
            case SAVE_ONE_CHARACTER: {
                this.a((jsf)jqk2);
                break;
            }
            case EXPIRE_ONE_CHARACTER: {
                this.a((dms)jqk2);
                break;
            }
            case RESTORE_ONE_CHARACTER: {
                if (((daw)jqk2).anw() != null) {
                    this.b((daw)jqk2);
                    break;
                }
                this.a((daw)jqk2);
                break;
            }
            case EXPORT_ONE_CHARACTER: {
                this.a((hil)jqk2);
                break;
            }
            case GAMELOGIC_SERVER_SAVE_ALL: {
                break;
            }
            case READ_CHARACTER_OFFLINE_DATA: {
                this.a((cek)jqk2);
                break;
            }
            default: {
                dkh.c(5, "SFGLPersistenceManager", "childWorkerCompleted(): Unhandled child worker " + jqk2);
                assert (false);
                break;
            }
        }
    }

    private final boolean FX(int n2) {
        return !this.jTm.containsKey(n2) && !this.jTk.containsKey(n2) && !this.jTn.containsKey(n2) && !this.lFy.containsKey(n2);
    }

    private final void bNT() {
        this.jTh.a(this.jTs, this.jTt);
        this.b(this.jTh);
        this.jTh = null;
        this.jTg = true;
        this.aiX();
    }

    private final void bVx() {
    }

    private final void a(gui gui2) {
        hrw hrw2 = (hrw)this.jTk.remove(gui2.IB());
        if (hrw2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleLoadOneCharacterWorkerCompleted(): Could not find request for worker " + gui2);
            assert (false);
            return;
        }
        this.a(hrw2, gui2);
        this.b(gui2);
    }

    private final void a(kfm kfm2) {
        cov cov2 = (cov)this.jTl.remove(kfm2.cB());
        if (cov2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleNewCharacterWorkerCompleted(): Could not find request for worker " + kfm2);
            assert (false);
            return;
        }
        this.a(cov2, kfm2);
        this.b(kfm2);
    }

    private final void a(jsf jsf2) {
        hib hib2 = (hib)this.jTm.remove(jsf2.IB());
        if (hib2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleSaveOneCharacterWorkerCompleted(): Could not find request for worker " + jsf2);
            assert (false);
            return;
        }
        this.a(hib2, jsf2);
        this.b(jsf2);
    }

    @Override
    protected void aiX() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setup completed:");
        stringBuilder.append(this.bVu());
        stringBuilder.append(" Starting up:");
        stringBuilder.append(this.bVv());
        stringBuilder.append(" Startup completed:");
        stringBuilder.append(this.bVw());
        stringBuilder.append(" Saving:");
        stringBuilder.append(this.jTi != null && this.jTi.bTA());
        if (this.jTh != null) {
            stringBuilder.append(" StartupWorker:");
            stringBuilder.append(this.jTh);
        }
        if (this.jTi != null) {
            stringBuilder.append(" SaveAllWorker:");
            stringBuilder.append(this.jTi);
        }
        dkh.c(3, "SFGLPersistenceManager", "printStatus: " + stringBuilder.toString());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7170: {
                this.a((epx)sFMessageBase);
                break;
            }
            case 7177: {
                this.a((erc)sFMessageBase);
                break;
            }
            case 7187: {
                this.a((ktj)sFMessageBase);
                break;
            }
            case 7181: {
                this.a((hrw)sFMessageBase);
                break;
            }
            case 7220: {
                this.a((cht)sFMessageBase);
                break;
            }
            case 7183: {
                this.a((cov)sFMessageBase);
                break;
            }
            case 7185: {
                this.a((hib)sFMessageBase);
                break;
            }
            case 7173: {
                this.a((ey)sFMessageBase);
                break;
            }
            case 7171: {
                this.a((fou)sFMessageBase);
                break;
            }
            case 7189: {
                this.a((lrr)sFMessageBase);
                break;
            }
            case 7191: {
                this.a((ab)sFMessageBase);
                break;
            }
            case 7195: {
                this.a((hqt)sFMessageBase);
                break;
            }
            case 7197: {
                this.a((cgg)sFMessageBase);
                break;
            }
            case 7198: {
                this.a((jiz)sFMessageBase);
                break;
            }
            case 7199: {
                this.a((gnu)sFMessageBase);
                break;
            }
            case 7203: {
                this.a((ein)sFMessageBase);
                break;
            }
            case 7205: {
                this.a((eak)sFMessageBase);
                break;
            }
            case 7209: {
                this.a((ama)sFMessageBase);
                break;
            }
            case 7211: {
                this.a((efp)sFMessageBase);
                break;
            }
            case 11113: {
                this.a((hmq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void a(epx epx2) {
        if (this.dXV >= 0 || this.dXW > 0) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerInitialize: Already initialized");
            assert (false);
            return;
        }
        this.dXV = epx2.dXV;
        this.dXW = epx2.dXW;
    }

    private final void a(erc erc2) {
        if (!this.bVu()) {
            this.fatalError("Phase request before init");
            return;
        }
        if (this.jTh == null) {
            assert (erc2.aHv() == SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE);
            this.jTh = (crs)this.c(new crs(this.dXV, this.dXW));
            this.d(this.jTh);
        }
        erc2.hD(this.jTh.getGUID());
        this.MessageDelegator.y(erc2);
    }

    private final void a(ktj ktj2) {
        if (this.jTi == null) {
            this.jTi = (lbj)this.c(new lbj(this.dXV, this.dXW));
        }
        if (!this.jTi.bTA()) {
            assert (ktj2.aNi() == SFPersistenceSaveAllPhase.SAVEALL_PHASE_INITIALIZE);
            this.d(this.jTi);
        }
        ktj2.hD(this.jTi.getGUID());
        this.MessageDelegator.y(ktj2);
    }

    private final void a(hrw hrw2) {
        if (!this.bVw()) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadCharacterRequest: Character load request before startup completed");
            de de2 = (de)this.MessageDelegator.a(7182, this.getGUID(), hrw2.cC());
            de2.bu = hrw2.bu;
            de2.fm = false;
            this.MessageDelegator.d(de2);
            return;
        }
        if (this.jTk.containsKey(hrw2.M)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadCharacterRequest: Already loading character " + hrw2.M);
            de de3 = (de)this.MessageDelegator.a(7182, this.getGUID(), hrw2.cC());
            de3.bu = hrw2.bu;
            de3.fm = false;
            this.MessageDelegator.d(de3);
            return;
        }
        if (!this.FX(hrw2.M)) {
            this.MessageDelegator.y(hrw2);
            return;
        }
        gui gui2 = (gui)this.c(new gui());
        gui2.gW(hrw2.M);
        this.jTk.put(hrw2.M, hrw2);
        this.d(gui2);
    }

    private final void a(cht cht2) {
        this.lFz.add(cht2);
    }

    private final void cvH() {
        if (this.lFz.isEmpty()) {
            return;
        }
        if (!this.bVw()) {
            return;
        }
        if (this.lFA.size() >= 20) {
            return;
        }
        cht cht2 = (cht)this.lFz.pollFirst();
        if (!this.FX(cht2.M)) {
            this.lFz.add(cht2);
            return;
        }
        cek cek2 = (cek)this.lFB.pollFirst();
        if (cek2 == null) {
            cek2 = (cek)this.c(new cek());
        }
        cek2.bV(cht2.M, cht2.Lx);
        assert (!this.lFB.contains(cek2));
        assert (!this.lFA.contains(cek2));
        this.lFA.add(cek2);
        this.lFy.put(cht2.M, cht2);
        this.d(cek2);
    }

    private final void a(cek cek2) {
        cht cht2 = (cht)this.lFy.remove(cek2.IB());
        assert (!this.lFB.contains(cek2));
        assert (this.lFA.contains(cek2));
        this.lFB.add(cek2);
        this.lFA.remove(cek2);
        if (cht2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleReadCharacterOfflineDataWorkerCompleted: No pending request found for " + cek2.IB());
            return;
        }
        bju bju2 = (bju)this.MessageDelegator.a(7221, this.getGUID(), cht2.cC());
        bju2.M = cht2.M;
        bju2.Lx = cht2.Lx;
        bju2.bu = cht2.bu;
        if (cek2.bTC()) {
            bju2.fm = false;
        } else {
            bju2.fm = true;
            if (bju2.Lx == 3) {
                bju2.kz = cek2.ez();
                bju2.jZ = cek2.ey();
            } else if (bju2.Lx == 1) {
                bju2.kz = cek2.ez();
            } else if (bju2.Lx == 2) {
                bju2.jZ = cek2.ey();
            }
        }
        this.MessageDelegator.d(bju2);
    }

    private final void a(hrw hrw2, gui gui2) {
        de de2 = (de)this.MessageDelegator.a(7182, this.getGUID(), hrw2.cC());
        de2.bu = hrw2.bu;
        boolean bl2 = de2.fm = !gui2.bTC();
        if (!gui2.bTC()) {
            de2.fk = gui2.bjE();
            de2.fl = gui2.bjF();
        }
        this.MessageDelegator.d(de2);
    }

    private final void a(cov cov2, kfm kfm2) {
        jdy jdy2 = (jdy)this.MessageDelegator.a(7184, this.getGUID(), cov2.cC());
        jdy2.bu = cov2.bu;
        if (kfm2.bTC()) {
            this.jTu.add(kfm2.IB());
            jdy2.ml = "Character creation failed";
        } else if (kfm2.bZm() != null) {
            this.jTu.add(kfm2.IB());
            jdy2.ml = kfm2.bZm();
        } else {
            jkq jkq2 = (jkq)this.MessageDelegator.a(7685, this.GUID, kfm2.cE().getGUID());
            jkq2.jHP = false;
            jkq2.aYU = true;
            this.MessageDelegator.w(jkq2);
            this.jTs.add(kfm2.IB());
            jdy2.M = kfm2.IB();
            jdy2.gQ = kfm2.bZn().cD();
            jdy2.exw = kfm2.bZn().cE().us();
            jdy2.exx = kfm2.bZn().cE().ut();
            jdy2.exv = kfm2.bZn().cE().uy();
            jdy2.kX = kfm2.bZn().cE().uw();
            jdy2.ml = null;
            kej kej2 = (kej)this.MessageDelegator.a(7207, this.getGUID(), bvd.i(this.getGUID(), 101));
            kej2.M = kfm2.IB();
            this.MessageDelegator.d(kej2);
        }
        this.MessageDelegator.d(jdy2);
    }

    public int bVy() {
        if (this.jTt.isEmpty() && !this.jTu.isEmpty()) {
            dkh.c(5, "SFGLPersistenceManager", "allocateCharacterID(): Reusing quarantined character IDs");
            this.jTt.addAll(this.jTu);
            this.jTu.clear();
        }
        if (this.jTt.isEmpty()) {
            dkh.c(5, "SFGLPersistenceManager", "allocateCharacterID(): Out of character IDs");
            return 0;
        }
        int n2 = (Integer)this.jTt.iterator().next();
        this.jTt.remove(n2);
        return n2;
    }

    private final void a(cov cov2) {
        if (!this.bVw()) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerNewCharacterRequest: New character request before startup completed");
            jdy jdy2 = (jdy)this.MessageDelegator.a(7184, this.getGUID(), cov2.cC());
            jdy2.bu = cov2.bu;
            jdy2.ml = "Startup not completed";
            this.MessageDelegator.d(jdy2);
            return;
        }
        if (this.jTl.containsKey(cov2.gP)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerNewCharacterRequest(): Already creating character for account " + cov2.gP);
            jdy jdy3 = (jdy)this.MessageDelegator.a(7184, this.getGUID(), cov2.cC());
            jdy3.bu = cov2.bu;
            jdy3.ml = "Already creating character";
            this.MessageDelegator.d(jdy3);
            return;
        }
        int n2 = this.bVy();
        if (n2 == 0) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerNewCharacterRequest(): Out of character IDs");
            jdy jdy4 = (jdy)this.MessageDelegator.a(7184, this.getGUID(), cov2.cC());
            jdy4.bu = cov2.bu;
            jdy4.ml = "No character slots on this server";
            this.MessageDelegator.d(jdy4);
            return;
        }
        kfm kfm2 = (kfm)this.c(new kfm());
        kfm2.a(this.dXV, cov2.gP, cov2.O, n2, cov2.dSl);
        this.jTl.put(cov2.gP, cov2);
        this.d(kfm2);
    }

    private void a(hib hib2) {
        if (!this.bVw()) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest: Save character request before startup completed");
            jkm jkm2 = (jkm)this.MessageDelegator.a(7186, this.getGUID(), hib2.cC());
            jkm2.bu = hib2.bu;
            jkm2.ml = "Startup not completed";
            this.MessageDelegator.d(jkm2);
            return;
        }
        if (!this.FX(hib2.M)) {
            this.MessageDelegator.y(hib2);
            return;
        }
        SFGUID sFGUID = new SFGUID(this.getGUID().getNodeID(), hib2.M, 50);
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): Could not find PSO for character " + hib2.M);
            jkm jkm3 = (jkm)this.MessageDelegator.a(7186, this.getGUID(), hib2.cC());
            jkm3.bu = hib2.bu;
            jkm3.ml = "Could not find PSO";
            this.MessageDelegator.d(jkm3);
            return;
        }
        if (!(kof2 instanceof jis)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): Object with guid " + sFGUID + " is not a PSO: " + kof2);
            jkm jkm4 = (jkm)this.MessageDelegator.a(7186, this.getGUID(), hib2.cC());
            jkm4.bu = hib2.bu;
            jkm4.ml = "Could not find PSO";
            this.MessageDelegator.d(jkm4);
            return;
        }
        if (this.jTm.containsKey(hib2.M)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): Already saving character " + hib2.M + " - postponing one tick");
            this.MessageDelegator.w(hib2);
            return;
        }
        jis jis2 = (jis)kof2;
        jsf jsf2 = (jsf)this.c(new jsf());
        jsf2.a(jis2, hib2.ibS, hib2.ibR);
        this.jTm.put(hib2.M, hib2);
        this.d(jsf2);
    }

    private final void a(hib hib2, jsf jsf2) {
        if (jsf2.bTC()) {
            dkh.c(5, "SFGLPersistenceManager", "finalizeSaveCharacter(): Error saving character " + hib2.M + ": " + jsf2.bTD());
        }
        jkm jkm2 = (jkm)this.MessageDelegator.a(7186, this.getGUID(), hib2.cC());
        jkm2.bu = hib2.bu;
        jkm2.ml = jsf2.bTD();
        this.MessageDelegator.d(jkm2);
    }

    private void a(ey ey2) {
        for (SFGUID sFGUID : ey2.ie) {
            this.MessageDelegator.aKm().bkz().bv(sFGUID);
        }
        doz doz2 = (doz)this.MessageDelegator.a(7174, this.getGUID(), ey2.cC());
        doz2.ie = ey2.ie;
        doz2.bu = ey2.bu;
        this.MessageDelegator.d(doz2);
    }

    private void a(fou fou2) {
        ArrayList arrayList = kvs.Il(fou2.ie.length);
        for (SFGUID sFGUID : fou2.ie) {
            kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
            if (kof2 == null) {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerItemAttributeRequest(): Object with GUID " + sFGUID + " doesn't exist");
                continue;
            }
            if (!(kof2 instanceof gcu)) {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerItemAttributeRequest(): Object with GUID " + sFGUID + " is not a PhysicalObject");
                continue;
            }
            gcu gcu2 = (gcu)kof2;
            if (gcu2.getGUID() == null) {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerItemAttributeRequest(): Object " + gcu2 + " doesn't have a GUID");
                continue;
            }
            dsy[] dsyArray = gjv.w(gcu2);
            kvd kvd2 = new kvd();
            kvd2.jZ = dsyArray;
            kvd2.GUID = gcu2.getGUID();
            arrayList.add(kvd2);
        }
        bco bco2 = (bco)this.MessageDelegator.a(7172, this.getGUID(), fou2.cC());
        bco2.bxY = arrayList.toArray(new kvd[arrayList.size()]);
        bco2.bu = fou2.bu;
        this.MessageDelegator.d(bco2);
    }

    private void a(lrr lrr2) {
        lrr2.hD(bvd.i(this.getGUID(), 101));
        this.MessageDelegator.d(lrr2);
    }

    private void a(ab ab2) {
        if (ab2.p() == null) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerStoreObjectRequestMessage: Category is null in message from " + ab2.cC());
            assert (false);
            return;
        }
        switch (ab2.p()) {
            case CLAN_COMPONENT: {
                this.b(ab2);
                break;
            }
            case CLAN: {
                this.a(ab2, w.class);
                break;
            }
            case CLAN_CONQUEST: {
                this.a(ab2, lwd.class);
                break;
            }
            case CITY: {
                this.a(ab2, fdt.class);
                break;
            }
            case PLAYER_VILLAGE: {
                this.a(ab2, lfa.class);
                break;
            }
            case FORTRESS: {
                this.a(ab2, gbz.class);
                break;
            }
            case SPAWNABLE: {
                this.a(ab2, ejs.class);
                break;
            }
            case LOCAL_STORAGE: {
                this.c(ab2);
                break;
            }
            default: {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerStoreObjectRequestMessage: Unhandled category " + (Object)((Object)ab2.p()) + " from " + ab2.cC());
                assert (false);
                break;
            }
        }
    }

    private void a(ab ab2, jqk jqk2) {
        switch (ab2.p()) {
            case CLAN_COMPONENT: 
            case CLAN: 
            case CLAN_CONQUEST: 
            case CITY: 
            case PLAYER_VILLAGE: 
            case FORTRESS: 
            case SPAWNABLE: 
            case LOCAL_STORAGE: {
                inv inv2 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
                inv2.a(ab2.p());
                inv2.aG = ab2.aG;
                inv2.Sequence = ab2.Sequence;
                inv2.fm = !jqk2.bTC();
                inv2.bu = ab2.bu;
                this.MessageDelegator.d(inv2);
                break;
            }
            default: {
                dkh.c(5, "SFGLPersistenceManager", "handleRequestedStoreObjectWorkerCompleted: Not handling store request for " + (Object)((Object)ab2.p()));
                inv inv3 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
                inv3.a(ab2.p());
                inv3.aG = ab2.aG;
                inv3.Sequence = ab2.Sequence;
                inv3.bu = ab2.bu;
                inv3.fm = false;
                this.MessageDelegator.d(inv3);
                assert (false);
                break;
            }
        }
    }

    private void a(hqt hqt2) {
        if (hqt2.p() == null) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadObjectRequestMessage: Category is null in message from " + hqt2.cC());
            assert (false);
            return;
        }
        switch (hqt2.p()) {
            case LOCAL_STORAGE: {
                this.b(hqt2);
                break;
            }
            default: {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadObjectRequestMessage: Unhandled category " + (Object)((Object)hqt2.p()) + " from " + hqt2.cC());
                assert (false);
                break;
            }
        }
    }

    private void a(hqt hqt2, jqk jqk2) {
        switch (hqt2.p()) {
            case LOCAL_STORAGE: {
                this.b(hqt2, jqk2);
                break;
            }
            default: {
                dkh.c(5, "SFGLPersistenceManager", "handleRequestedLoadObjectWorkerCompleted: Unhandled category " + (Object)((Object)hqt2.p()) + " from " + hqt2.cC());
                assert (false);
                break;
            }
        }
    }

    private void b(hqt hqt2) {
        axa axa2 = (axa)this.c(new axa());
        axa2.ci(hqt2.p().getPersistenceGUID(hqt2.aG));
        this.jTv.put(axa2, hqt2);
        this.d(axa2);
    }

    private void b(hqt hqt2, jqk jqk2) {
        bkr bkr2 = (bkr)this.MessageDelegator.a(7196, this.getGUID(), hqt2.cC());
        bkr2.bu = hqt2.bu;
        bkr2.a(hqt2.p());
        bkr2.aG = hqt2.aG;
        bkr2.Sequence = hqt2.Sequence;
        if (!(jqk2 instanceof axa)) {
            dkh.c(5, "SFGLPersistenceManager", "handleLoadLocalStorageRequestCompleted: Worker is of wrong type: " + jqk2);
            assert (false);
            this.MessageDelegator.d(bkr2);
            this.b(jqk2);
            return;
        }
        bkr2.aH = ((axa)jqk2).FZ();
        this.MessageDelegator.d(bkr2);
        this.b(jqk2);
    }

    private void a(SFMessageBase sFMessageBase, jqk jqk2) {
        switch (sFMessageBase.caC()) {
            case 7191: {
                this.a((ab)sFMessageBase, jqk2);
                break;
            }
            case 7195: {
                this.a((hqt)sFMessageBase, jqk2);
                break;
            }
            case 7197: {
                this.a((cgg)sFMessageBase, jqk2);
                break;
            }
            case 7199: {
                this.a((gnu)sFMessageBase, jqk2);
                break;
            }
            default: {
                dkh.c(5, "SFGLPersistenceManager", "handleMessageRequestedWorkerCompleted: Unhandled message requested worker completed. Request " + sFMessageBase + " Worker " + jqk2);
                assert (false);
                break;
            }
        }
        this.b(jqk2);
    }

    private void b(ab ab2) {
        if (ab2.aH == null) {
            inv inv2 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
            inv2.a(ab2.p());
            inv2.aG = ab2.aG;
            inv2.Sequence = ab2.Sequence;
            inv2.fm = false;
            inv2.bu = ab2.bu;
            this.MessageDelegator.d(inv2);
            dkh.c(5, "SFGLPersistenceManager", "handleStoreClanComponentRequest: Storable is null in message from " + ab2.cC());
            assert (false);
            return;
        }
        if (!(ab2.aH instanceof itj || ab2.aH instanceof mb || ab2.aH instanceof fqc)) {
            inv inv3 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
            inv3.a(ab2.p());
            inv3.aG = ab2.aG;
            inv3.Sequence = ab2.Sequence;
            inv3.fm = false;
            inv3.bu = ab2.bu;
            this.MessageDelegator.d(inv3);
            dkh.c(5, "SFGLPersistenceManager", "handleStoreClanComponentRequest: Storable is of wrong type:" + ab2.aH);
            assert (false);
            return;
        }
        bqs bqs2 = (bqs)this.c(new bqs());
        bqs2.a(ab2.aH, ab2.p().getPersistenceGUID(ab2.aG, ab2.Sequence));
        this.jTv.put(bqs2, ab2);
        this.d(bqs2);
    }

    private void c(ab ab2) {
        if (ab2.aH == null) {
            inv inv2 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
            inv2.a(ab2.p());
            inv2.aG = ab2.aG;
            inv2.Sequence = ab2.Sequence;
            inv2.fm = false;
            inv2.bu = ab2.bu;
            this.MessageDelegator.d(inv2);
            dkh.c(5, "SFGLPersistenceManager", "handleStoreLocalStorageRequest: Storable is null in message from " + ab2.cC());
            assert (false);
            return;
        }
        if (!(ab2.aH instanceof dfp)) {
            inv inv3 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
            inv3.a(ab2.p());
            inv3.aG = ab2.aG;
            inv3.Sequence = ab2.Sequence;
            inv3.fm = false;
            inv3.bu = ab2.bu;
            this.MessageDelegator.d(inv3);
            dkh.c(5, "SFGLPersistenceManager", "handleStoreLocalStorageRequest: Storable is of wrong type:" + ab2.aH);
            assert (false);
            return;
        }
        ihv ihv2 = (ihv)this.c(new ihv());
        ihv2.a((dfp)ab2.aH, ab2.aG);
        this.jTv.put(ihv2, ab2);
        this.d(ihv2);
    }

    private void a(ab ab2, Class clazz) {
        if (ab2.aH == null) {
            inv inv2 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
            inv2.a(ab2.p());
            inv2.aG = ab2.aG;
            inv2.Sequence = ab2.Sequence;
            inv2.fm = false;
            inv2.bu = ab2.bu;
            this.MessageDelegator.d(inv2);
            dkh.c(5, "SFGLPersistenceManager", "handleGenericStoreObjectRequest: Storable is null in message from " + ab2.cC());
            assert (false);
            return;
        }
        if (!clazz.isInstance(ab2.aH)) {
            inv inv3 = (inv)this.MessageDelegator.a(7192, this.getGUID(), ab2.cC());
            inv3.a(ab2.p());
            inv3.aG = ab2.aG;
            inv3.Sequence = ab2.Sequence;
            inv3.fm = false;
            inv3.bu = ab2.bu;
            this.MessageDelegator.d(inv3);
            dkh.c(5, "SFGLPersistenceManager", "handleGenericStoreObjectRequest: Storable is of wrong type:" + ab2.aH);
            assert (false);
            return;
        }
        bqs bqs2 = (bqs)this.c(new bqs());
        bqs2.a(ab2.aH, ab2.p().getPersistenceGUID(ab2.aG, ab2.Sequence));
        this.jTv.put(bqs2, ab2);
        this.d(bqs2);
    }

    private void a(cgg cgg2) {
        if (cgg2.cKp.length != cgg2.dCM.length) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Inconsistent message from " + cgg2.cC() + ": ObjectGUIDs.length " + cgg2.cKp.length + " PersistenceGUIDs.length " + cgg2.dCM.length);
            jiz jiz2 = (jiz)this.MessageDelegator.a(7198, this.getGUID(), cgg2.cC());
            jiz2.bu = cgg2.bu;
            jiz2.jCJ = cgg2.cKp.length;
            jiz2.jCK = 0;
            jiz2.jCL = 0;
            this.MessageDelegator.d(jiz2);
            return;
        }
        ArrayList arrayList = kvs.Il(cgg2.cKp.length);
        ArrayList arrayList2 = kvs.Il(cgg2.dCM.length);
        for (int i2 = 0; i2 < cgg2.cKp.length; ++i2) {
            kof kof2 = ((guv)this.MessageDelegator).bkz().br(cgg2.cKp[i2]);
            if (kof2 == null) {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Could not find object with GUID " + cgg2.cKp[i2] + " (From " + cgg2.cC() + ")");
                continue;
            }
            if (!(kof2 instanceof gcu)) {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Object with GUID " + cgg2.cKp[i2] + " is not a physicalobject, " + kof2 + " (From " + cgg2.cC() + ")");
                assert (false);
                continue;
            }
            gcu gcu2 = (gcu)kof2;
            if (gcu2.getGUID() == null) {
                dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Resource.getGUID() is null. Resource = " + gcu2 + " ObjectGUID " + cgg2.cKp[i2] + " (From " + cgg2.cC() + ")");
                continue;
            }
            dsy[] dsyArray = gjv.w(kof2);
            lwx lwx2 = new lwx();
            lwx2.Mb = gcu2.getGUID();
            lwx2.cRt = 0;
            lwx2.ka = 0;
            lwx2.jW = 0;
            lwx2.lzY = gcu2.getResourceName();
            lwx2.cRu = true;
            lwx2.jZ = dsyArray;
            arrayList.add(lwx2);
            arrayList2.add(cgg2.dCM[i2]);
        }
        if (arrayList.isEmpty()) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: No objects found for message from " + cgg2.cC() + " ObjectGUIDs.length " + cgg2.cKp.length);
            jiz jiz3 = (jiz)this.MessageDelegator.a(7198, this.getGUID(), cgg2.cC());
            jiz3.bu = cgg2.bu;
            jiz3.jCJ = cgg2.cKp.length;
            jiz3.jCK = 0;
            jiz3.jCL = 0;
            this.MessageDelegator.d(jiz3);
            return;
        }
        kbw kbw2 = (kbw)this.c(new kbw());
        kbw2.a(arrayList.toArray(new dox[arrayList.size()]), arrayList2.toArray(new SFGUID[arrayList2.size()]));
        this.jTv.put(kbw2, cgg2);
        this.d(kbw2);
    }

    private void a(cgg cgg2, jqk jqk2) {
        jiz jiz2 = (jiz)this.MessageDelegator.a(7198, this.getGUID(), cgg2.cC());
        jiz2.bu = cgg2.bu;
        jiz2.jCJ = cgg2.cKp.length;
        jiz2.jCK = 0;
        jiz2.jCL = 0;
        kbw kbw2 = (kbw)jqk2;
        if (!jqk2.bTC()) {
            jiz2.jCK = kbw2.aKX().length;
        }
        if (cgg2.dCN) {
            for (SFGUID sFGUID : cgg2.cKp) {
                this.MessageDelegator.aKm().bkz().bv(sFGUID);
            }
            jiz2.jCL = cgg2.cKp.length;
        }
        this.MessageDelegator.d(jiz2);
    }

    private void a(jiz jiz2) {
    }

    private void a(gnu gnu2) {
        fzy fzy2 = (fzy)this.c(new fzy());
        fzy2.a(gnu2.hbJ, gnu2.M);
        this.jTv.put(fzy2, gnu2);
        this.d(fzy2);
    }

    private void a(gnu gnu2, jqk jqk2) {
        gyp gyp2 = (gyp)this.MessageDelegator.a(7200, this.getGUID(), gnu2.cC());
        gyp2.bu = gnu2.bu;
        gyp2.M = gnu2.M;
        gyp2.hbJ = gnu2.hbJ;
        gyp2.fm = !jqk2.bTC();
        this.MessageDelegator.d(gyp2);
        if (jqk2.bTC()) {
            dkh.c(5, "SFGLPersistenceManager", "handleRequestedReimburseItemWorkerCompleted: Worker returned error " + jqk2.bTD() + " for Item " + gnu2.hbJ + " CharacterID " + gnu2.M);
        }
    }

    private void a(ein ein2) {
        if (!this.FX(ein2.M)) {
            this.MessageDelegator.y(ein2);
            return;
        }
        dms dms2 = (dms)this.c(new dms());
        dms2.gW(ein2.M);
        this.jTn.put(ein2.M, ein2);
        this.d(dms2);
    }

    private void a(dms dms2) {
        frc frc2;
        ein ein2 = (ein)this.jTn.remove(dms2.IB());
        if (ein2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleExpireOneCharacterWorkerCompleted: Could not find request for worker " + dms2);
            assert (false);
            return;
        }
        if (!dms2.bTC()) {
            frc2 = (cgo)this.MessageDelegator.a(7208, this.getGUID(), bvd.i(this.getGUID(), 101));
            ((cgo)frc2).M = dms2.IB();
            this.MessageDelegator.d(frc2);
        }
        frc2 = (kgw)this.MessageDelegator.a(7204, this.getGUID(), ein2.cC());
        frc2.bu = ein2.bu;
        frc2.M = ein2.M;
        frc2.KM = dms2.anv();
        frc2.ml = dms2.bTC() ? dms2.bTD() : null;
        this.MessageDelegator.d(frc2);
        this.b(dms2);
    }

    private void a(eak eak2) {
        if (this.jTo.containsKey(eak2.KM)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerRestoreCharacterRequestMessage: Already restoring historic ID " + eak2.KM);
            ps ps2 = (ps)this.MessageDelegator.a(7206, this.getGUID(), eak2.cC());
            ps2.bu = eak2.bu;
            ps2.KM = eak2.KM;
            ps2.M = 0;
            ps2.ml = "Already restoring " + eak2.KM;
            this.MessageDelegator.d(ps2);
            return;
        }
        this.jTo.put(eak2.KM, eak2);
        daw daw2 = (daw)this.c(new daw());
        daw2.e(eak2.KM, eak2.FirstName, eak2.LastName);
        this.d(daw2);
    }

    private void a(daw daw2) {
        frc frc2;
        eak eak2 = (eak)this.jTo.remove(daw2.anv());
        if (eak2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleRestoreOneCharacterWorkerCompleted: Could not find request for worker " + daw2);
            assert (false);
            return;
        }
        if (!daw2.bTC()) {
            frc2 = (kej)this.MessageDelegator.a(7207, this.getGUID(), bvd.i(this.getGUID(), 101));
            ((kej)frc2).M = daw2.IB();
            this.MessageDelegator.d(frc2);
        }
        frc2 = (ps)this.MessageDelegator.a(7206, this.getGUID(), eak2.cC());
        frc2.bu = eak2.bu;
        frc2.M = daw2.IB();
        frc2.KM = daw2.anv();
        frc2.ml = daw2.bTC() ? daw2.bTD() : null;
        this.MessageDelegator.d(frc2);
        this.b((jqk)daw2);
    }

    private void a(ama ama2) {
        if (this.jTp.containsKey(ama2.mj)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerExportCharacterRequestMessage: Already exporting character ID " + ama2.mj);
            hd hd2 = (hd)this.MessageDelegator.a(7210, this.getGUID(), ama2.cC());
            hd2.bu = ama2.bu;
            hd2.mj = ama2.mj;
            hd2.mk = 0;
            hd2.ml = "Already restoring " + ama2.mj;
            this.MessageDelegator.d(hd2);
            return;
        }
        this.jTp.put(ama2.mj, ama2);
        hil hil2 = (hil)this.c(new hil());
        hil2.zk(ama2.mj);
        this.d(hil2);
    }

    private void a(hil hil2) {
        ama ama2 = (ama)this.jTp.remove(hil2.IB());
        if (ama2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleExportOneCharacterWorkerCompleted: Could not find request for worker " + hil2);
            assert (false);
            return;
        }
        hd hd2 = (hd)this.MessageDelegator.a(7210, this.getGUID(), ama2.cC());
        hd2.bu = ama2.bu;
        hd2.mj = hil2.IB();
        hd2.mk = hil2.anv();
        hd2.ml = hil2.bTC() ? hil2.bTD() : null;
        this.MessageDelegator.d(hd2);
        this.b(hil2);
    }

    private void a(efp efp2) {
        gms gms2 = new gms(efp2.aHn, efp2.aHo);
        if (this.jTq.containsKey(gms2)) {
            dkh.c(5, "SFGLPersistenceManager", "handlePersistenceManagerImportCharacterRequestMessage: Already importing " + efp2.aHn + "/" + efp2.aHo);
            alt alt2 = (alt)this.MessageDelegator.a(7212, this.getGUID(), efp2.cC());
            alt2.bu = efp2.bu;
            alt2.aHn = efp2.aHn;
            alt2.aHo = efp2.aHo;
            alt2.M = 0;
            alt2.ml = "Already importing " + efp2.aHn + "/" + efp2.aHo;
            this.MessageDelegator.d(alt2);
            return;
        }
        this.jTq.put(gms2, efp2);
        daw daw2 = (daw)this.c(new daw());
        daw2.n(efp2.aHn, efp2.aHo);
        this.d(daw2);
    }

    private void b(daw daw2) {
        frc frc2;
        gms gms2 = new gms(daw2.anw(), daw2.anv());
        efp efp2 = (efp)this.jTq.remove(gms2);
        if (efp2 == null) {
            dkh.c(5, "SFGLPersistenceManager", "handleImportOneCharacterWorkerCompleted: Could not find request for worker " + daw2);
            assert (false);
            return;
        }
        if (!daw2.bTC()) {
            frc2 = (kej)this.MessageDelegator.a(7207, this.getGUID(), bvd.i(this.getGUID(), 101));
            ((kej)frc2).M = daw2.IB();
            this.MessageDelegator.d(frc2);
        }
        frc2 = (alt)this.MessageDelegator.a(7212, this.getGUID(), efp2.cC());
        frc2.bu = efp2.bu;
        frc2.M = daw2.IB();
        frc2.aHn = daw2.anw();
        frc2.aHo = daw2.anv();
        frc2.ml = daw2.bTC() ? daw2.bTD() : null;
        this.MessageDelegator.d(frc2);
        this.b((jqk)daw2);
    }

    private void a(hmq hmq2) {
        for (Integer n2 : this.jTs) {
            hmq hmq3 = (hmq)this.MessageDelegator.a(11113, this.getGUID(), bvd.jH(n2));
            hmq3.kT = hmq2.kT;
            this.MessageDelegator.w(hmq3);
        }
        hmq2.hD(bvd.cZd);
        this.MessageDelegator.w(hmq2);
        this.jTs.remove(hmq2.kT.getObjectSpaceGUID());
        this.jTu.add(hmq2.kT.getObjectSpaceGUID());
    }
}

