// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerExpireOneCharacter;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerNewCharacter;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerRestoreOneCharacter;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class amp
extends ams {
    private final Set cjqt = ner.rzl();
    private final Set cllt = ner.rzl();
    private final Set clme = ner.rzl();
    private final Set clqf = ner.rzl();
    private int fbd = -1;
    private int fbe = 0;
    private boolean fbf = false;
    private aon fbg;
    private aol fbh;
    private Map fbi = ner.rzk();
    private Map fbj = ner.rzk();
    private Map fbk = ner.rzk();
    private Map fbl = ner.rzk();
    private Map fbm = ner.rzk();
    private Map faz = new HashMap();
    private Map fba = new HashMap();
    private Map cjad = new HashMap();
    private Map cjae = new HashMap();
    private Map cjaf = new HashMap();
    private Map cjag = new HashMap();
    private Map cjah = new HashMap();
    private Map fbn = new HashMap();
    private Map fbo = ner.rzk();
    private Map fbp = ner.rzk();
    private Map fbq = ner.rzk();
    private LinkedList fbr = ner.rzo();
    private Set fbs = ner.rzl();
    private LinkedList fbt = ner.rzo();
    private Set fbu = ner.rzu();
    private Set fbv = ner.rzu();
    private Set fbw = ner.rzu();
    private Map fbx = new IdentityHashMap();
    private LinkedList fby = ner.rzo();
    private LinkedList fbz = ner.rzo();

    public final void eus(int n) {
        this.cllt.add(new Integer(n));
    }

    public final void eut(int n) {
        this.clqf.remove(n);
    }

    public final Set vue() {
        return this.cjqt;
    }

    public final boolean euu(int n) {
        return rej.amq(this.fbd, n);
    }

    public final boolean euv(int n) {
        return this.cjqt.contains(new Integer(n));
    }

    public final boolean euw(int n) {
        return this.clme.contains(n);
    }

    public final void eux(int n) {
        this.clme.remove(n);
    }

    public final int wls() {
        return this.fbd;
    }

    public final boolean wlt() {
        return this.blr();
    }

    private final boolean blp() {
        return this.fbd >= 0 && this.fbe > 0;
    }

    private boolean blq() {
        return this.fbg != null;
    }

    private boolean blr() {
        return this.fbf;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void cleanUp() {
        this.aae(this.fbg);
        this.aae(this.fbh);
        for (amn amn2 : this.fby) {
            this.aae(amn2);
        }
        this.fby.clear();
        for (amn amn2 : this.fbz) {
            this.aae(amn2);
        }
        this.fbz.clear();
        for (amn amn2 : this.fbt) {
            this.aae(amn2);
        }
        this.fbt.clear();
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.blq()) {
            this.fbg.wmb();
        }
        if (!this.blr()) {
            return;
        }
        this.blv();
        this.wlu();
    }

    private final void wlu() {
        if (this.cllt.isEmpty()) {
            return;
        }
        Iterator iterator = this.cllt.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Integer n = (Integer)iterator.next();
            SFGUID sFGUID = net.ajp(this.getGUID().getNodeID(), n);
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (!(sFObject instanceof aiq)) {
                iterator.remove();
                this.cjqt.remove(n);
                this.clqf.remove(n);
                continue;
            }
            if (ahz.enu(n) || this.fbl.containsKey(n)) continue;
            aiq aiq2 = (aiq)sFObject;
            boolean bl2 = bl = !this.euu(n);
            if (!aiq2.vud() && !bl) {
                iterator.remove();
                this.clqf.remove(n);
                continue;
            }
            if (this.clqf.contains(n) || !rej.aab(aiq2.vud(), bl, aiq2.aww(), any.euy(n))) continue;
            if (!nju.cjmg && !bl && ahz.aap(aiq2)) {
                this.clme.add(n);
            }
            this.MessageDelegator.kbw().kbs().aoi(sFGUID);
            this.cjqt.remove(n);
            iterator.remove();
            nhv.aav(3, "SFGLPersistenceManager", "releasePendingPSOs() released PSO for character " + n + (bl ? " (visitor from another cluster)" : " (handed to another cluster)") + " - it will be reloaded from storage if it comes back.");
        }
    }

    @Override
    protected void aac(amt amt2) {
        SFMessageBase sFMessageBase = (SFMessageBase)this.fbx.remove(amt2);
        if (sFMessageBase != null) {
            this.aaa(sFMessageBase, amt2);
            return;
        }
        switch (amt2.ffx) {
            case GAMELOGIC_SERVER_STARTUP: {
                this.bls();
                break;
            }
            case LOAD_ONE_CHARACTER: {
                this.aaa((anm)amt2);
                break;
            }
            case CREATE_NEW_CHARACTER: {
                this.aaa((SFPersistenceWorkerNewCharacter)amt2);
                break;
            }
            case SAVE_ONE_CHARACTER: {
                this.aaa((any)amt2);
                break;
            }
            case LOAD_ONE_GLYPH: {
                this.aab((anq)amt2);
                break;
            }
            case LOAD_ONE_LEASE: {
                this.aaa((qus)amt2);
                break;
            }
            case SAVE_ONE_LEASE: {
                this.aaa((quu)amt2);
                break;
            }
            case SAVE_INSTANCE_HOST: {
                this.aaa((qut)amt2);
                break;
            }
            case DELETE_INSTANCE_HOST: {
                this.aaa((qup)amt2);
                break;
            }
            case LOAD_INSTANCE_HOSTS: {
                this.aaa((qur)amt2);
                break;
            }
            case LOAD_ONE_PSO: {
                this.aab((ant)amt2);
                break;
            }
            case DELETE_ONE_LEASE: {
                this.aaa((quq)amt2);
                break;
            }
            case SAVE_ONE_GLYPH: {
                this.aaa((anz)amt2);
                break;
            }
            case EXPIRE_ONE_CHARACTER: {
                this.aaa((SFPersistenceWorkerExpireOneCharacter)amt2);
                break;
            }
            case RESTORE_ONE_CHARACTER: {
                if (((SFPersistenceWorkerRestoreOneCharacter)amt2).bpz() != null) {
                    this.aab((SFPersistenceWorkerRestoreOneCharacter)amt2);
                    break;
                }
                this.aaa((SFPersistenceWorkerRestoreOneCharacter)amt2);
                break;
            }
            case EXPORT_ONE_CHARACTER: {
                this.aaa((anh)amt2);
                break;
            }
            case GAMELOGIC_SERVER_SAVE_ALL: {
                break;
            }
            case READ_CHARACTER_OFFLINE_DATA: {
                this.aaa((anw)amt2);
                break;
            }
            default: {
                nhv.aav(5, "SFGLPersistenceManager", "childWorkerCompleted(): Unhandled child worker " + String.valueOf(amt2));
                assert (false);
                break;
            }
        }
    }

    private final boolean ady(String string) {
        return !this.fbn.containsKey(string) && !this.fba.containsKey(string);
    }

    private final boolean ait(int n) {
        return !this.fbk.containsKey(n) && !this.fbi.containsKey(n) && !this.fbl.containsKey(n) && !this.fbq.containsKey(n);
    }

    private final void bls() {
        this.fbg.aaa(this.fbu, this.fbv);
        this.aae(this.fbg);
        this.fbg = null;
        this.fbf = true;
        this.blt();
        this.blh();
    }

    private void blt() {
        for (ghy ghy2 : this.faz.values()) {
            this.MessageDelegator.abf(ghy2);
        }
    }

    private final void blu() {
    }

    private final void aaa(anm anm2) {
        ghw ghw2 = (ghw)this.fbi.remove(anm2.bnx());
        if (ghw2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleLoadOneCharacterWorkerCompleted(): Could not find request for worker " + String.valueOf(anm2));
            assert (false);
            return;
        }
        this.aaa(ghw2, anm2);
        this.aae(anm2);
    }

    private final void aaa(SFPersistenceWorkerNewCharacter sFPersistenceWorkerNewCharacter) {
        gid gid2 = (gid)this.fbj.remove(sFPersistenceWorkerNewCharacter.aei());
        if (gid2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleNewCharacterWorkerCompleted(): Could not find request for worker " + String.valueOf(sFPersistenceWorkerNewCharacter));
            assert (false);
            return;
        }
        this.aaa(gid2, sFPersistenceWorkerNewCharacter);
        this.aae(sFPersistenceWorkerNewCharacter);
    }

    private final void aaa(qvt qvt2) {
        qus qus2 = (qus)this.aaf(new qus());
        qus2.aiv(qvt2.dfe);
        this.cjad.put(new Integer(qvt2.dfe), qvt2);
        this.aag(qus2);
    }

    private final void aaa(qvv qvv2) {
        Integer n = new Integer(qvv2.dfe);
        SFGUID sFGUID = net.dwn(qvv2.dfe);
        if (this.MessageDelegator.kbw().kbs().aad(sFGUID) != null) {
            this.aaa(qvv2, true);
            return;
        }
        ant ant2 = (ant)this.aaf(new ant());
        ant2.aiv(qvv2.dfe);
        this.cjah.put(n, qvv2);
        this.aag(ant2);
    }

    private final void aab(ant ant2) {
        qvv qvv2 = (qvv)this.cjah.remove(new Integer(ant2.bnx()));
        if (qvv2 == null) {
            return;
        }
        boolean bl = false;
        if (!ant2.bme()) {
            aiq aiq2 = ant2.bon();
            boolean bl2 = bl = aiq2 != null;
            if (bl) {
                this.clme.remove(ant2.bnx());
            }
            if (bl && !this.euu(ant2.bnx())) {
                this.cjqt.add(new Integer(ant2.bnx()));
            }
            if (!bl) {
                nhv.aav(5, "SFGLPersistenceManager", "handleLoadOnePSOWorkerCompleted() createAndAddPSO returned null for character " + ant2.bnx());
            }
            if (bl) {
                gpw gpw2 = (gpw)this.MessageDelegator.aap(7685, this.GUID, aiq2.getGUID());
                gpw2.ajof = false;
                gpw2.afsd = true;
                this.MessageDelegator.abd(gpw2);
                nhv.aav(3, "SFGLPersistenceManager", "handleLoadOnePSOWorkerCompleted() materialised character " + ant2.bnx() + " on demand and finalised it (PSO_ALL_RESTORED).");
            }
        }
        this.aaa(qvv2, bl);
        this.aae(ant2);
    }

    private final void aaa(qvv qvv2, boolean bl) {
        if (!bl) {
            nhv.aav(5, "SFGLPersistenceManager", "sendLoadOnePSOResponse() could not materialise character " + qvv2.dfe + " on this node - the login must be refused rather than run with a null PSO.");
        }
        qvw qvw2 = (qvw)this.MessageDelegator.aap(7233, this.getGUID(), qvv2.aej());
        qvw2.dfe = qvv2.dfe;
        qvw2.nhn = qvv2.nhn;
        qvw2.agf = bl;
        this.MessageDelegator.abd(qvw2);
    }

    private final void aaa(qvz qvz2) {
        Integer n = new Integer(qvz2.dfe);
        if (qvz2.cjji) {
            quq quq2 = (quq)this.aaf(new quq());
            quq2.aiv(qvz2.dfe);
            this.cjae.put(n, qvz2);
            this.aag(quq2);
            return;
        }
        if (qvz2.cjjh == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveLeaseRequest() no lease data for character " + qvz2.dfe);
            this.aaa(qvz2, false, false);
            return;
        }
        quu quu2 = (quu)this.aaf(new quu());
        quu2.aac(qvz2.cjjh);
        this.cjae.put(n, qvz2);
        this.aag(quu2);
    }

    private final void aaa(quu quu2) {
        int n = quu2.bnx();
        qvz qvz2 = (qvz)this.cjae.remove(new Integer(n));
        if (qvz2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleSaveOneLeaseWorkerCompleted() no pending request for character " + n + " - a lease write completed with nobody waiting on it.");
            this.aae(quu2);
            return;
        }
        this.aaa(qvz2, !quu2.bme(), false);
        this.aae(quu2);
    }

    private final void aaa(quq quq2) {
        qvz qvz2 = (qvz)this.cjae.remove(new Integer(quq2.bnx()));
        if (qvz2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleDeleteOneLeaseWorkerCompleted() no pending request for character " + quq2.bnx());
            this.aae(quq2);
            return;
        }
        this.aaa(qvz2, !quq2.bme(), true);
        this.aae(quq2);
    }

    private final void aaa(qvz qvz2, boolean bl, boolean bl2) {
        if (!bl) {
            nhv.aav(5, "SFGLPersistenceManager", "sendSaveLeaseResponse() lease " + (bl2 ? "clear" : "write") + " FAILED for character " + qvz2.dfe + " - the transfer must be aborted, NOT failed open.");
        }
        qwa qwa2 = (qwa)this.MessageDelegator.aap(7231, this.getGUID(), qvz2.aej());
        qwa2.dfe = qvz2.dfe;
        qwa2.nhn = qvz2.nhn;
        qwa2.agf = bl;
        qwa2.cjjk = bl2;
        this.MessageDelegator.abd(qwa2);
    }

    private final void aaa(qvx qvx2) {
        String string;
        String string2 = string = qvx2.cjak != null ? qvx2.cjak : "";
        if (string.trim().equals("")) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveInstanceHostRequest() request has no SatelliteID - it could never be matched to a completion, so it is refused here rather than left pending.");
            this.aaa(qvx2, false, qvx2.cjji);
            return;
        }
        if (qvx2.cjji) {
            qup qup2 = (qup)this.aaf(new qup());
            qup2.cez(string);
            this.cjaf.put(string, qvx2);
            this.aag(qup2);
            return;
        }
        if (qvx2.cjjj == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveInstanceHostRequest() no host data for satellite " + string);
            this.aaa(qvx2, false, false);
            return;
        }
        if (!string.equals(qvx2.cjjj.cjak)) {
            nhv.aav(4, "SFGLPersistenceManager", "handlePersistenceManagerSaveInstanceHostRequest() message satellite '" + string + "' disagrees with host data '" + qvx2.cjjj.cjak + "'; using the host data's.");
            string = qvx2.cjjj.cjak != null ? qvx2.cjjj.cjak : string;
        }
        qut qut2 = (qut)this.aaf(new qut());
        qut2.aaa(qvx2.cjjj);
        this.cjaf.put(string, qvx2);
        this.aag(qut2);
    }

    private final void aaa(qup qup2) {
        qvx qvx2 = (qvx)this.cjaf.remove(qup2.vng());
        if (qvx2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleDeleteInstanceHostWorkerCompleted() no pending request for satellite " + qup2.vng());
            this.aae(qup2);
            return;
        }
        this.aaa(qvx2, !qup2.bme(), true);
        this.aae(qup2);
    }

    private final void aaa(qut qut2) {
        qvx qvx2 = (qvx)this.cjaf.remove(qut2.vng());
        if (qvx2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleSaveInstanceHostWorkerCompleted() no pending request for satellite " + qut2.vng());
            this.aae(qut2);
            return;
        }
        this.aaa(qvx2, !qut2.bme(), qvx2.cjji);
        this.aae(qut2);
    }

    private final void aaa(qvx qvx2, boolean bl, boolean bl2) {
        if (!bl) {
            nhv.aav(4, "SFGLPersistenceManager", "sendSaveInstanceHostResponse() host " + (bl2 ? "clear" : "stamp") + " failed for satellite " + qvx2.cjak + "; the next heartbeat should cover it.");
        }
        qvy qvy2 = (qvy)this.MessageDelegator.aap(7235, this.getGUID(), qvx2.aej());
        qvy2.cjak = qvx2.cjak;
        qvy2.nhn = qvx2.nhn;
        qvy2.agf = bl;
        qvy2.cjjk = bl2;
        this.MessageDelegator.abd(qvy2);
    }

    private final void aaa(qvr qvr2) {
        qur qur2 = (qur)this.aaf(new qur());
        qur2.blt(qvr2.nhn);
        this.cjag.put(new Integer(qvr2.nhn), qvr2);
        this.aag(qur2);
    }

    private final void aaa(qur qur2) {
        boolean bl;
        qvr qvr2 = (qvr)this.cjag.remove(new Integer(qur2.hqo()));
        if (qvr2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleLoadInstanceHostsWorkerCompleted() no pending request for tag " + qur2.hqo());
            this.aae(qur2);
            return;
        }
        boolean bl2 = bl = !qur2.bme();
        if (!bl) {
            nhv.aav(4, "SFGLPersistenceManager", "handleLoadInstanceHostsWorkerCompleted() registry read FAILED - the caller must fail CLOSED and offer no instance, rather than assume a satellite is available.");
        }
        qvs qvs2 = (qvs)this.MessageDelegator.aap(7237, this.getGUID(), qvr2.aej());
        qvs2.nhn = qvr2.nhn;
        qvs2.agf = bl;
        qvs2.cjal = qur2.vnh();
        this.MessageDelegator.abd(qvs2);
        this.aae(qur2);
    }

    private final void aaa(qus qus2) {
        Integer n = new Integer(qus2.vnj());
        qvt qvt2 = (qvt)this.cjad.remove(n);
        if (qvt2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleLoadOneLeaseWorkerCompleted() no pending request for character " + qus2.vnj());
            this.aae(qus2);
            return;
        }
        qvu qvu2 = (qvu)this.MessageDelegator.aap(7229, this.getGUID(), qvt2.aej());
        qvu2.dfe = qus2.vnj();
        qvu2.nhn = qvt2.nhn;
        qvu2.agf = !qus2.bme();
        boolean bl = qvu2.cjjg = !qus2.bme() && qus2.vnk();
        if (qvu2.cjjg) {
            qvu2.cjjh = qus2.vnl();
        }
        if (!qvu2.agf) {
            nhv.aav(5, "SFGLPersistenceManager", "handleLoadOneLeaseWorkerCompleted() lease lookup FAILED for character " + qus2.vnj() + " - the requester must fail open and allow the login.");
        }
        this.MessageDelegator.abd(qvu2);
        this.aae(qus2);
    }

    private final void aab(anq anq2) {
        String string = anq2.getTileID();
        ghy ghy2 = (ghy)this.fba.remove(string);
        if (ghy2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleLoadOneGlyphWorkerCompleted() request is null?!");
            return;
        }
        mcb mcb2 = anq2.boh();
        ghz ghz2 = (ghz)this.MessageDelegator.aap(7225, this.GUID, ghy2.aej());
        boolean bl = ghz2.hnx = !anq2.bme();
        if (!anq2.bme()) {
            ghz2.ajcw = mcb2;
        }
        this.MessageDelegator.abc(ghz2);
        this.aae(anq2);
        ghy ghy3 = (ghy)this.faz.remove(string);
        if (ghy3 != null) {
            this.MessageDelegator.abf(ghy3);
        }
    }

    private final void aaa(anz anz2) {
        giw giw2 = (giw)this.fbn.remove(anz2.bqg());
        this.aae(anz2);
    }

    private final void aaa(any any2) {
        giu giu2 = (giu)this.fbk.remove(any2.bqf());
        if (giu2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleSaveOneCharacterWorkerCompleted(): Could not find request for worker " + String.valueOf(any2));
            assert (false);
            return;
        }
        this.aaa(giu2, any2);
        this.aae(any2);
    }

    @Override
    protected void blh() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setup completed:");
        stringBuilder.append(this.blp());
        stringBuilder.append(" Starting up:");
        stringBuilder.append(this.blq());
        stringBuilder.append(" Startup completed:");
        stringBuilder.append(this.blr());
        stringBuilder.append(" Saving:");
        stringBuilder.append(this.fbh != null && this.fbh.bmc());
        if (this.fbg != null) {
            stringBuilder.append(" StartupWorker:");
            stringBuilder.append(this.fbg);
        }
        if (this.fbh != null) {
            stringBuilder.append(" SaveAllWorker:");
            stringBuilder.append(this.fbh);
        }
        nhv.aav(3, "SFGLPersistenceManager", "printStatus: " + stringBuilder.toString());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7170: {
                this.aaa((ghr)sFMessageBase);
                break;
            }
            case 7177: {
                this.aaa((gje)sFMessageBase);
                break;
            }
            case 7187: {
                this.aaa((giq)sFMessageBase);
                break;
            }
            case 7181: {
                this.aaa((ghw)sFMessageBase);
                break;
            }
            case 7224: {
                sFMessageBase.bfa(net.acu(this.getGUID(), 101));
                this.MessageDelegator.abc(sFMessageBase);
                break;
            }
            case 7228: {
                this.aaa((qvt)sFMessageBase);
                break;
            }
            case 7230: {
                this.aaa((qvz)sFMessageBase);
                break;
            }
            case 7234: {
                this.aaa((qvx)sFMessageBase);
                break;
            }
            case 7236: {
                this.aaa((qvr)sFMessageBase);
                break;
            }
            case 7232: {
                this.aaa((qvv)sFMessageBase);
                break;
            }
            case 7220: {
                this.aaa((gif)sFMessageBase);
                break;
            }
            case 7183: {
                this.aaa((gid)sFMessageBase);
                break;
            }
            case 7185: {
                this.aaa((giu)sFMessageBase);
                break;
            }
            case 7226: {
                this.aaa((giw)sFMessageBase);
                break;
            }
            case 7173: {
                this.aaa((ghu)sFMessageBase);
                break;
            }
            case 7171: {
                this.aaa((ghs)sFMessageBase);
                break;
            }
            case 7189: {
                this.aaa((ghl)sFMessageBase);
                break;
            }
            case 7191: {
                this.aaa((gjg)sFMessageBase);
                break;
            }
            case 7195: {
                this.aaa((gia)sFMessageBase);
                break;
            }
            case 7197: {
                this.aaa((giy)sFMessageBase);
                break;
            }
            case 7222: {
                this.aaa((gik)sFMessageBase);
                break;
            }
            case 7198: {
                this.aaa((giz)sFMessageBase);
                break;
            }
            case 7199: {
                this.aaa((gii)sFMessageBase);
                break;
            }
            case 7203: {
                this.aaa((ghh)sFMessageBase);
                break;
            }
            case 7205: {
                this.aaa((gio)sFMessageBase);
                break;
            }
            case 7209: {
                this.aaa((ghj)sFMessageBase);
                break;
            }
            case 7211: {
                this.aaa((ghp)sFMessageBase);
                break;
            }
            case 11113: {
                this.aaa((gvu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void aaa(ghr ghr2) {
        if (this.fbd >= 0 || this.fbe > 0) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerInitialize: Already initialized");
            assert (false);
            return;
        }
        this.fbd = ghr2.fbd;
        this.fbe = ghr2.fbe;
    }

    private final void aaa(gje gje2) {
        if (!this.blp()) {
            this.adz("Phase request before init");
            return;
        }
        if (this.fbg == null) {
            assert (gje2.lit() == SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE);
            this.fbg = (aon)this.aaf(new aon(this.fbd, this.fbe));
            this.aag(this.fbg);
        }
        gje2.bfa(this.fbg.getGUID());
        this.MessageDelegator.abg(gje2);
    }

    private final void aaa(giq giq2) {
        if (this.fbh == null) {
            this.fbh = (aol)this.aaf(new aol(this.fbd, this.fbe));
        }
        if (!this.fbh.bmc()) {
            assert (giq2.lis() == SFPersistenceSaveAllPhase.SAVEALL_PHASE_INITIALIZE);
            this.aag(this.fbh);
        }
        giq2.bfa(this.fbh.getGUID());
        this.MessageDelegator.abg(giq2);
    }

    private void aaa(ghy ghy2) {
        if (!this.blr()) {
            nhv.acy("SFGLPersistenceManager", "handlePersitenceManagerLoadGlyphRequest() requested before startup.");
            this.faz.put(ghy2.flz, ghy2);
            return;
        }
        if (this.fba.containsKey(ghy2.flz)) {
            nhv.acy("SFGLPersistenceManager", "handlePersitenceManagerLoadGlyphRequest() already loading glyph.");
            this.faz.put(ghy2.flz, ghy2);
            return;
        }
        anq anq2 = (anq)this.aaf(new anq());
        anq2.aej(ghy2.flz);
        this.fba.put(ghy2.flz, ghy2);
        this.aag(anq2);
    }

    private final void aaa(ghw ghw2) {
        if (!this.blr()) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadCharacterRequest: Character load request before startup completed");
            ghx ghx2 = (ghx)this.MessageDelegator.aap(7182, this.getGUID(), ghw2.aej());
            ghx2.nhn = ghw2.nhn;
            ghx2.agf = false;
            this.MessageDelegator.abc(ghx2);
            return;
        }
        if (this.fbi.containsKey(ghw2.dfe)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadCharacterRequest: Already loading character " + ghw2.dfe);
            ghx ghx3 = (ghx)this.MessageDelegator.aap(7182, this.getGUID(), ghw2.aej());
            ghx3.nhn = ghw2.nhn;
            ghx3.agf = false;
            this.MessageDelegator.abc(ghx3);
            return;
        }
        if (!this.ait(ghw2.dfe)) {
            this.MessageDelegator.abg(ghw2);
            return;
        }
        anm anm2 = (anm)this.aaf(new anm());
        anm2.aiv(ghw2.dfe);
        this.fbi.put(ghw2.dfe, ghw2);
        this.aag(anm2);
    }

    private final void aaa(gif gif2) {
        this.fbr.add(gif2);
    }

    private final void blv() {
        if (this.fbr.isEmpty()) {
            return;
        }
        if (!this.blr()) {
            return;
        }
        if (this.fbs.size() >= 20) {
            return;
        }
        gif gif2 = (gif)this.fbr.pollFirst();
        if (!this.ait(gif2.dfe)) {
            this.fbr.add(gif2);
            return;
        }
        anw anw2 = (anw)this.fbt.pollFirst();
        if (anw2 == null) {
            anw2 = (anw)this.aaf(new anw());
        }
        anw2.aaw(gif2.dfe, gif2.fnr);
        assert (!this.fbt.contains(anw2));
        assert (!this.fbs.contains(anw2));
        this.fbs.add(anw2);
        this.fbq.put(gif2.dfe, gif2);
        this.aag(anw2);
    }

    private final void aaa(anw anw2) {
        gif gif2 = (gif)this.fbq.remove(anw2.bnx());
        assert (!this.fbt.contains(anw2));
        assert (this.fbs.contains(anw2));
        this.fbt.add(anw2);
        this.fbs.remove(anw2);
        if (gif2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleReadCharacterOfflineDataWorkerCompleted: No pending request found for " + anw2.bnx());
            return;
        }
        gig gig2 = (gig)this.MessageDelegator.aap(7221, this.getGUID(), gif2.aej());
        gig2.dfe = gif2.dfe;
        gig2.fnr = gif2.fnr;
        gig2.nhn = gif2.nhn;
        if (anw2.bme()) {
            gig2.agf = false;
        } else {
            gig2.agf = true;
            if (gig2.fnr == 3) {
                gig2.ajdd = anw2.bpg();
                gig2.caq = anw2.bpj();
            } else if (gig2.fnr == 1) {
                gig2.ajdd = anw2.bpg();
            } else if (gig2.fnr == 2) {
                gig2.caq = anw2.bpj();
            }
        }
        this.MessageDelegator.abc(gig2);
    }

    private final void aaa(ghw ghw2, anm anm2) {
        ghx ghx2 = (ghx)this.MessageDelegator.aap(7182, this.getGUID(), ghw2.aej());
        ghx2.nhn = ghw2.nhn;
        boolean bl = ghx2.agf = !anm2.bme();
        if (!anm2.bme()) {
            ghx2.dse = anm2.bmp();
            ghx2.ajcu = anm2.bmq();
            ghx2.ajcv = anm2.boc();
        }
        this.MessageDelegator.abc(ghx2);
    }

    private final void aaa(gid gid2, SFPersistenceWorkerNewCharacter sFPersistenceWorkerNewCharacter) {
        gie gie2 = (gie)this.MessageDelegator.aap(7184, this.getGUID(), gid2.aej());
        gie2.nhn = gid2.nhn;
        if (sFPersistenceWorkerNewCharacter.bme()) {
            this.fbw.add(sFPersistenceWorkerNewCharacter.bnx());
            gie2.fte = "Character creation failed";
        } else if (sFPersistenceWorkerNewCharacter.bpc() != null) {
            this.fbw.add(sFPersistenceWorkerNewCharacter.bnx());
            gie2.fte = sFPersistenceWorkerNewCharacter.bpc();
        } else if (sFPersistenceWorkerNewCharacter.ael() == null) {
            nhv.aav(5, "SFGLPersistenceManager", "finalizeNewCharacter(): worker reported SUCCESS but its PSO is null for character " + sFPersistenceWorkerNewCharacter.bnx() + " -- failing the creation instead of dereferencing it. A worker completed with neither an error result nor a create-failure reason; check the preceding SFPersistenceWorkerGetAccountInfo / SFPersistenceWorkerLoadOnePSO lines for the underlying cause (typically a dangling login_characters.AccountID).");
            this.fbw.add(sFPersistenceWorkerNewCharacter.bnx());
            gie2.fte = "Character creation failed";
        } else {
            this.clqf.add(sFPersistenceWorkerNewCharacter.bnx());
            gpw gpw2 = (gpw)this.MessageDelegator.aap(7685, this.GUID, sFPersistenceWorkerNewCharacter.ael().getGUID());
            gpw2.ajof = false;
            gpw2.afsd = true;
            this.MessageDelegator.abd(gpw2);
            this.fbu.add(sFPersistenceWorkerNewCharacter.bnx());
            gie2.dfe = sFPersistenceWorkerNewCharacter.bnx();
            gie2.aom = sFPersistenceWorkerNewCharacter.bpd().aek();
            gie2.ajcz = sFPersistenceWorkerNewCharacter.bpd().ael().avw();
            gie2.ajda = sFPersistenceWorkerNewCharacter.bpd().ael().avy();
            gie2.ajcy = sFPersistenceWorkerNewCharacter.bpd().ael().axw();
            gie2.drn = sFPersistenceWorkerNewCharacter.bpd().ael().axu();
            gie2.fte = null;
            ghd ghd2 = (ghd)this.MessageDelegator.aap(7207, this.getGUID(), net.acu(this.getGUID(), 101));
            ghd2.dfe = sFPersistenceWorkerNewCharacter.bnx();
            this.MessageDelegator.abc(ghd2);
        }
        this.MessageDelegator.abc(gie2);
    }

    public int blw() {
        if (this.fbv.isEmpty() && !this.fbw.isEmpty()) {
            nhv.aav(5, "SFGLPersistenceManager", "allocateCharacterID(): Reusing quarantined character IDs");
            this.fbv.addAll(this.fbw);
            this.fbw.clear();
        }
        if (this.fbv.isEmpty()) {
            nhv.aav(5, "SFGLPersistenceManager", "allocateCharacterID(): Out of character IDs");
            return 0;
        }
        int n = (Integer)this.fbv.iterator().next();
        this.fbv.remove(n);
        return n;
    }

    private final void aaa(gid gid2) {
        if (!this.blr()) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerNewCharacterRequest: New character request before startup completed");
            gie gie2 = (gie)this.MessageDelegator.aap(7184, this.getGUID(), gid2.aej());
            gie2.nhn = gid2.nhn;
            gie2.fte = "Startup not completed";
            this.MessageDelegator.abc(gie2);
            return;
        }
        if (this.fbj.containsKey(gid2.aol)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerNewCharacterRequest(): Already creating character for account " + gid2.aol);
            gie gie3 = (gie)this.MessageDelegator.aap(7184, this.getGUID(), gid2.aej());
            gie3.nhn = gid2.nhn;
            gie3.fte = "Already creating character";
            this.MessageDelegator.abc(gie3);
            return;
        }
        int n = this.blw();
        if (n == 0) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerNewCharacterRequest(): Out of character IDs");
            gie gie4 = (gie)this.MessageDelegator.aap(7184, this.getGUID(), gid2.aej());
            gie4.nhn = gid2.nhn;
            gie4.fte = "No character slots on this server";
            this.MessageDelegator.abc(gie4);
            return;
        }
        SFPersistenceWorkerNewCharacter sFPersistenceWorkerNewCharacter = (SFPersistenceWorkerNewCharacter)this.aaf(new SFPersistenceWorkerNewCharacter());
        sFPersistenceWorkerNewCharacter.aaa(this.fbd, gid2.aol, gid2.fne, n, gid2.ajcx);
        this.fbj.put(gid2.aol, gid2);
        this.aag(sFPersistenceWorkerNewCharacter);
    }

    private void aaa(giu giu2) {
        if (!this.blr()) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest: Save character request before startup completed");
            giv giv2 = (giv)this.MessageDelegator.aap(7186, this.getGUID(), giu2.aej());
            giv2.nhn = giu2.nhn;
            giv2.fte = "Startup not completed";
            this.MessageDelegator.abc(giv2);
            return;
        }
        if (!this.ait(giu2.dfe)) {
            this.MessageDelegator.abg(giu2);
            return;
        }
        SFGUID sFGUID = new SFGUID(this.getGUID().getNodeID(), giu2.dfe, 50);
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): Could not find PSO for character " + giu2.dfe);
            giv giv3 = (giv)this.MessageDelegator.aap(7186, this.getGUID(), giu2.aej());
            giv3.nhn = giu2.nhn;
            giv3.fte = "Could not find PSO";
            this.MessageDelegator.abc(giv3);
            return;
        }
        if (!(sFObject instanceof aiq)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): Object with guid " + String.valueOf(sFGUID) + " is not a PSO: " + String.valueOf(sFObject));
            giv giv4 = (giv)this.MessageDelegator.aap(7186, this.getGUID(), giu2.aej());
            giv4.nhn = giu2.nhn;
            giv4.fte = "Could not find PSO";
            this.MessageDelegator.abc(giv4);
            return;
        }
        if (this.fbk.containsKey(giu2.dfe)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): Already saving character " + giu2.dfe + " - postponing one tick");
            this.MessageDelegator.abd(giu2);
            return;
        }
        aiq aiq2 = (aiq)sFObject;
        if (nju.cjmg && !nju.cjvd) {
            nhv.aav(3, "SFGLPersistenceManager", "handlePersistenceManagerSaveCharacterRequest(): skipping the save of character " + giu2.dfe + " entirely - this instance does not keep what happens in it (InstancePersistCharacter=false).");
            giv giv5 = (giv)this.MessageDelegator.aap(7186, this.getGUID(), giu2.aej());
            giv5.nhn = giu2.nhn;
            giv5.fte = null;
            this.MessageDelegator.abc(giv5);
            return;
        }
        any any2 = (any)this.aaf(new any());
        any2.aaa(aiq2, giu2.ajet, giu2.ajes);
        this.fbk.put(giu2.dfe, giu2);
        this.aag(any2);
    }

    private final void aaa(giu giu2, any any2) {
        if (any2.bme()) {
            nhv.aav(5, "SFGLPersistenceManager", "finalizeSaveCharacter(): Error saving character " + giu2.dfe + ": " + any2.bmf());
        }
        giv giv2 = (giv)this.MessageDelegator.aap(7186, this.getGUID(), giu2.aej());
        giv2.nhn = giu2.nhn;
        giv2.fte = any2.bmf();
        this.MessageDelegator.abc(giv2);
    }

    private void aaa(giw giw2) {
        if (!this.blr()) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveGlyphRequest: Save glyph request before startup completed");
            giv giv2 = (giv)this.MessageDelegator.aap(7227, this.getGUID(), giw2.aej());
            giv2.nhn = giw2.nhn;
            giv2.fte = "Startup not completed";
            this.MessageDelegator.abc(giv2);
            return;
        }
        if (nju.cjmg) {
            nhv.aav(3, "SFGLPersistenceManager", "handlePersistenceManagerSaveGlyphRequest(): dropping the save of glyph " + giw2.flz + " - instance nodes never write glyph data.");
            return;
        }
        if (!this.ady(giw2.flz)) {
            this.MessageDelegator.abg(giw2);
            return;
        }
        if (this.fbn.containsKey(giw2.flz)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveGlyphRequest(): Already saving glyph " + giw2.flz + " - postponing one tick");
            this.MessageDelegator.abd(giw2);
            return;
        }
        anz anz2 = (anz)this.aaf(new anz());
        anz2.aaa(giw2.flz, giw2.ajeu);
        this.fbn.put(giw2.flz, giw2);
        this.aag(anz2);
    }

    private void aaa(ghu ghu2) {
        for (SFGUID sFGUID : ghu2.aihv) {
            this.MessageDelegator.kbw().kbs().aoi(sFGUID);
        }
        ghv ghv2 = (ghv)this.MessageDelegator.aap(7174, this.getGUID(), ghu2.aej());
        ghv2.aihv = ghu2.aihv;
        ghv2.nhn = ghu2.nhn;
        this.MessageDelegator.abc(ghv2);
    }

    private void aaa(ghs ghs2) {
        ArrayList arrayList = ner.dwb(ghs2.aihv.length);
        for (SFGUID sFGUID : ghs2.aihv) {
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (sFObject == null) {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerItemAttributeRequest(): Object with GUID " + String.valueOf(sFGUID) + " doesn't exist");
                continue;
            }
            if (!(sFObject instanceof SFPhysicalObject)) {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerItemAttributeRequest(): Object with GUID " + String.valueOf(sFGUID) + " is not a PhysicalObject");
                continue;
            }
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
            if (sFPhysicalObject.getGUID() == null) {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerItemAttributeRequest(): Object " + String.valueOf(sFPhysicalObject) + " doesn't have a GUID");
                continue;
            }
            afm[] afmArray = ntd.aat(sFPhysicalObject);
            afv afv2 = new afv();
            afv2.caq = afmArray;
            afv2.GUID = sFPhysicalObject.getGUID();
            arrayList.add(afv2);
        }
        ght ght2 = (ght)this.MessageDelegator.aap(7172, this.getGUID(), ghs2.aej());
        ght2.ajct = arrayList.toArray(new afv[arrayList.size()]);
        ght2.nhn = ghs2.nhn;
        this.MessageDelegator.abc(ght2);
    }

    private void aaa(ghl ghl2) {
        ghl2.bfa(net.acu(this.getGUID(), 101));
        this.MessageDelegator.abc(ghl2);
    }

    private void aaa(gjg gjg2) {
        if (gjg2.bsi() == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerStoreObjectRequestMessage: Category is null in message from " + String.valueOf(gjg2.aej()));
            assert (false);
            return;
        }
        switch (gjg2.bsi()) {
            case CLAN_COMPONENT: {
                this.aab(gjg2);
                break;
            }
            case ALLIANCE: {
                this.aaa(gjg2, mbd.class);
                break;
            }
            case CLAN: {
                this.aaa(gjg2, mbq.class);
                break;
            }
            case CLAN_CONQUEST: {
                this.aaa(gjg2, mbu.class);
                break;
            }
            case CITY: {
                this.aaa(gjg2, mbl.class);
                break;
            }
            case PLAYER_VILLAGE: {
                this.aaa(gjg2, mct.class);
                break;
            }
            case FORTRESS: {
                this.aaa(gjg2, mbz.class);
                break;
            }
            case SPAWNABLE: {
                this.aaa(gjg2, mco.class);
                break;
            }
            case LOCAL_STORAGE: {
                this.aac(gjg2);
                break;
            }
            case OBELISK: {
                this.aaa(gjg2, mce.class);
                break;
            }
            default: {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerStoreObjectRequestMessage: Unhandled category " + String.valueOf((Object)gjg2.bsi()) + " from " + String.valueOf(gjg2.aej()));
                assert (false);
                break;
            }
        }
    }

    private void aaa(gjg gjg2, amt amt2) {
        switch (gjg2.bsi()) {
            case CLAN_COMPONENT: 
            case ALLIANCE: 
            case CLAN: 
            case CLAN_CONQUEST: 
            case CITY: 
            case PLAYER_VILLAGE: 
            case FORTRESS: 
            case SPAWNABLE: 
            case LOCAL_STORAGE: 
            case OBELISK: {
                gjh gjh2 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
                gjh2.aae(gjg2.bsi());
                gjh2.fox = gjg2.fox;
                gjh2.Sequence = gjg2.Sequence;
                gjh2.agf = !amt2.bme();
                gjh2.nhn = gjg2.nhn;
                this.MessageDelegator.abc(gjh2);
                break;
            }
            default: {
                nhv.aav(5, "SFGLPersistenceManager", "handleRequestedStoreObjectWorkerCompleted: Not handling store request for " + String.valueOf((Object)gjg2.bsi()));
                gjh gjh3 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
                gjh3.aae(gjg2.bsi());
                gjh3.fox = gjg2.fox;
                gjh3.Sequence = gjg2.Sequence;
                gjh3.nhn = gjg2.nhn;
                gjh3.agf = false;
                this.MessageDelegator.abc(gjh3);
                assert (false);
                break;
            }
        }
    }

    private void aaa(gia gia2) {
        if (gia2.bsi() == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadObjectRequestMessage: Category is null in message from " + String.valueOf(gia2.aej()));
            assert (false);
            return;
        }
        switch (gia2.bsi()) {
            case LOCAL_STORAGE: {
                this.aab(gia2);
                break;
            }
            default: {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerLoadObjectRequestMessage: Unhandled category " + String.valueOf((Object)gia2.bsi()) + " from " + String.valueOf(gia2.aej()));
                assert (false);
                break;
            }
        }
    }

    private void aaa(gia gia2, amt amt2) {
        switch (gia2.bsi()) {
            case LOCAL_STORAGE: {
                this.aab(gia2, amt2);
                break;
            }
            default: {
                nhv.aav(5, "SFGLPersistenceManager", "handleRequestedLoadObjectWorkerCompleted: Unhandled category " + String.valueOf((Object)gia2.bsi()) + " from " + String.valueOf(gia2.aej()));
                assert (false);
                break;
            }
        }
    }

    private void aab(gia gia2) {
        anr anr2 = (anr)this.aaf(new anr());
        anr2.ahk(gia2.bsi().getPersistenceGUID(gia2.fox));
        this.fbx.put(anr2, gia2);
        this.aag(anr2);
    }

    private void aab(gia gia2, amt amt2) {
        gib gib2 = (gib)this.MessageDelegator.aap(7196, this.getGUID(), gia2.aej());
        gib2.nhn = gia2.nhn;
        gib2.aae(gia2.bsi());
        gib2.fox = gia2.fox;
        gib2.Sequence = gia2.Sequence;
        if (!(amt2 instanceof anr)) {
            nhv.aav(5, "SFGLPersistenceManager", "handleLoadLocalStorageRequestCompleted: Worker is of wrong type: " + String.valueOf(amt2));
            assert (false);
            this.MessageDelegator.abc(gib2);
            this.aae(amt2);
            return;
        }
        gib2.fus = ((anr)amt2).boj();
        this.MessageDelegator.abc(gib2);
        this.aae(amt2);
    }

    private void aaa(SFMessageBase sFMessageBase, amt amt2) {
        switch (sFMessageBase.kor()) {
            case 7191: {
                this.aaa((gjg)sFMessageBase, amt2);
                break;
            }
            case 7195: {
                this.aaa((gia)sFMessageBase, amt2);
                break;
            }
            case 7197: {
                this.aaa((giy)sFMessageBase, amt2);
                break;
            }
            case 7199: {
                this.aaa((gii)sFMessageBase, amt2);
                break;
            }
            default: {
                nhv.aav(5, "SFGLPersistenceManager", "handleMessageRequestedWorkerCompleted: Unhandled message requested worker completed. Request " + String.valueOf(sFMessageBase) + " Worker " + String.valueOf(amt2));
                assert (false);
                break;
            }
        }
        this.aae(amt2);
    }

    private void aab(gjg gjg2) {
        if (gjg2.fus == null) {
            gjh gjh2 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
            gjh2.aae(gjg2.bsi());
            gjh2.fox = gjg2.fox;
            gjh2.Sequence = gjg2.Sequence;
            gjh2.agf = false;
            gjh2.nhn = gjg2.nhn;
            this.MessageDelegator.abc(gjh2);
            nhv.aav(5, "SFGLPersistenceManager", "handleStoreClanComponentRequest: Storable is null in message from " + String.valueOf(gjg2.aej()));
            assert (false);
            return;
        }
        if (!(gjg2.fus instanceof mbx || gjg2.fus instanceof mby || gjg2.fus instanceof mbw)) {
            gjh gjh3 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
            gjh3.aae(gjg2.bsi());
            gjh3.fox = gjg2.fox;
            gjh3.Sequence = gjg2.Sequence;
            gjh3.agf = false;
            gjh3.nhn = gjg2.nhn;
            this.MessageDelegator.abc(gjh3);
            nhv.aav(5, "SFGLPersistenceManager", "handleStoreClanComponentRequest: Storable is of wrong type:" + String.valueOf(gjg2.fus));
            assert (false);
            return;
        }
        aqq aqq2 = (aqq)this.aaf(new aqq());
        aqq2.aac(gjg2.fus, gjg2.bsi().getPersistenceGUID(gjg2.fox, gjg2.Sequence));
        this.fbx.put(aqq2, gjg2);
        this.aag(aqq2);
    }

    private void aac(gjg gjg2) {
        if (gjg2.fus == null) {
            gjh gjh2 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
            gjh2.aae(gjg2.bsi());
            gjh2.fox = gjg2.fox;
            gjh2.Sequence = gjg2.Sequence;
            gjh2.agf = false;
            gjh2.nhn = gjg2.nhn;
            this.MessageDelegator.abc(gjh2);
            nhv.aav(5, "SFGLPersistenceManager", "handleStoreLocalStorageRequest: Storable is null in message from " + String.valueOf(gjg2.aej()));
            assert (false);
            return;
        }
        if (!(gjg2.fus instanceof mcd)) {
            gjh gjh3 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
            gjh3.aae(gjg2.bsi());
            gjh3.fox = gjg2.fox;
            gjh3.Sequence = gjg2.Sequence;
            gjh3.agf = false;
            gjh3.nhn = gjg2.nhn;
            this.MessageDelegator.abc(gjh3);
            nhv.aav(5, "SFGLPersistenceManager", "handleStoreLocalStorageRequest: Storable is of wrong type:" + String.valueOf(gjg2.fus));
            assert (false);
            return;
        }
        aoa aoa2 = (aoa)this.aaf(new aoa());
        aoa2.aaa((mcd)gjg2.fus, gjg2.fox);
        this.fbx.put(aoa2, gjg2);
        this.aag(aoa2);
    }

    private void aaa(gjg gjg2, Class clazz) {
        if (gjg2.fus == null) {
            gjh gjh2 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
            gjh2.aae(gjg2.bsi());
            gjh2.fox = gjg2.fox;
            gjh2.Sequence = gjg2.Sequence;
            gjh2.agf = false;
            gjh2.nhn = gjg2.nhn;
            this.MessageDelegator.abc(gjh2);
            nhv.aav(5, "SFGLPersistenceManager", "handleGenericStoreObjectRequest: Storable is null in message from " + String.valueOf(gjg2.aej()));
            assert (false);
            return;
        }
        if (!clazz.isInstance(gjg2.fus)) {
            gjh gjh3 = (gjh)this.MessageDelegator.aap(7192, this.getGUID(), gjg2.aej());
            gjh3.aae(gjg2.bsi());
            gjh3.fox = gjg2.fox;
            gjh3.Sequence = gjg2.Sequence;
            gjh3.agf = false;
            gjh3.nhn = gjg2.nhn;
            this.MessageDelegator.abc(gjh3);
            nhv.aav(5, "SFGLPersistenceManager", "handleGenericStoreObjectRequest: Storable is of wrong type:" + String.valueOf(gjg2.fus));
            assert (false);
            return;
        }
        aqq aqq2 = (aqq)this.aaf(new aqq());
        aqq2.aac(gjg2.fus, gjg2.bsi().getPersistenceGUID(gjg2.fox, gjg2.Sequence));
        this.fbx.put(aqq2, gjg2);
        this.aag(aqq2);
    }

    private void aaa(gik gik2) {
        if (gik2.ili == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleRemoteItemAttributesRequestMessage() item guid is null, not sure how this is possible?!");
            return;
        }
        gil gil2 = (gil)this.MessageDelegator.aap(7223, this.GUID, gik2.aej());
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(gik2.ili);
        afm[] afmArray = null;
        if (sFObject == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleRemoteItemAttributesRequestMessage() Object is null? Perhaps we requested the wrong node?");
        }
        if (sFObject instanceof SFPhysicalObject) {
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
            if (sFPhysicalObject.getGUID() != null) {
                afmArray = ntd.aat(sFObject);
            }
        } else {
            nhv.aav(5, "SFGLPersistenceManager", "handleRemoteItemAttributesRequestMessage() Requesting attributes from non physical item.");
        }
        gil2.caq = afmArray;
        gil2.ili = gik2.ili;
        this.MessageDelegator.abd(gil2);
    }

    private void aaa(giy giy2) {
        if (giy2.ajev.length != giy2.ajew.length) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Inconsistent message from " + String.valueOf(giy2.aej()) + ": ObjectGUIDs.length " + giy2.ajev.length + " PersistenceGUIDs.length " + giy2.ajew.length);
            giz giz2 = (giz)this.MessageDelegator.aap(7198, this.getGUID(), giy2.aej());
            giz2.nhn = giy2.nhn;
            giz2.ajey = giy2.ajev.length;
            giz2.ajez = 0;
            giz2.ajfa = 0;
            this.MessageDelegator.abc(giz2);
            return;
        }
        ArrayList arrayList = ner.dwb(giy2.ajev.length);
        ArrayList arrayList2 = ner.dwb(giy2.ajew.length);
        for (int i = 0; i < giy2.ajev.length; ++i) {
            SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(giy2.ajev[i]);
            if (sFObject == null) {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Could not find object with GUID " + String.valueOf(giy2.ajev[i]) + " (From " + String.valueOf(giy2.aej()) + ")");
                continue;
            }
            if (!(sFObject instanceof SFPhysicalObject)) {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Object with GUID " + String.valueOf(giy2.ajev[i]) + " is not a physicalobject, " + String.valueOf(sFObject) + " (From " + String.valueOf(giy2.aej()) + ")");
                assert (false);
                continue;
            }
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
            if (sFPhysicalObject.getGUID() == null) {
                nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: Resource.getGUID() is null. Resource = " + String.valueOf(sFPhysicalObject) + " ObjectGUID " + String.valueOf(giy2.ajev[i]) + " (From " + String.valueOf(giy2.aej()) + ")");
                continue;
            }
            afm[] afmArray = ntd.aat(sFObject);
            mcc mcc2 = new mcc();
            mcc2.ili = sFPhysicalObject.getGUID();
            mcc2.gpe = 0;
            mcc2.gpd = 0;
            mcc2.gjm = 0;
            mcc2.bjcx = sFPhysicalObject.gwa();
            mcc2.hij = sFPhysicalObject.fnm();
            mcc2.gph = true;
            for (afm afm2 : mcc2.caq = afmArray) {
                agi agi2;
                if (afm2.getType() == 1360 && (agi2 = (agi)afm2).aqc() != null && !agi2.aqc().equals("")) {
                    mcc2.ont = agi2.aqc();
                }
                if (afm2.getType() == 10368 && afm2 instanceof agi) {
                    mcc2.onu = ((agi)afm2).aqc();
                }
                if (afm2.getType() != 1232 || !(afm2 instanceof afu)) continue;
                mcc2.hik = ((afu)afm2).aom();
            }
            arrayList.add(mcc2);
            arrayList2.add(giy2.ajew[i]);
        }
        if (arrayList.isEmpty()) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerSaveRemoteItemsRequest: No objects found for message from " + String.valueOf(giy2.aej()) + " ObjectGUIDs.length " + giy2.ajev.length);
            giz giz3 = (giz)this.MessageDelegator.aap(7198, this.getGUID(), giy2.aej());
            giz3.nhn = giy2.nhn;
            giz3.ajey = giy2.ajev.length;
            giz3.ajez = 0;
            giz3.ajfa = 0;
            this.MessageDelegator.abc(giz3);
            return;
        }
        aqp aqp2 = (aqp)this.aaf(new aqp());
        aqp2.aaa(arrayList.toArray(new mbb[arrayList.size()]), arrayList2.toArray(new SFGUID[arrayList2.size()]));
        this.fbx.put(aqp2, giy2);
        this.aag(aqp2);
    }

    private void aaa(giy giy2, amt amt2) {
        giz giz2 = (giz)this.MessageDelegator.aap(7198, this.getGUID(), giy2.aej());
        giz2.nhn = giy2.nhn;
        giz2.ajey = giy2.ajev.length;
        giz2.ajez = 0;
        giz2.ajfa = 0;
        aqp aqp2 = (aqp)amt2;
        if (!amt2.bme()) {
            giz2.ajez = aqp2.bsm().length;
        }
        if (giy2.ajex) {
            for (SFGUID sFGUID : giy2.ajev) {
                this.MessageDelegator.kbw().kbs().aoi(sFGUID);
            }
            giz2.ajfa = giy2.ajev.length;
        }
        this.MessageDelegator.abc(giz2);
    }

    private void aaa(giz giz2) {
    }

    private void aaa(gii gii2) {
        aob aob2 = (aob)this.aaf(new aob());
        aob2.aaa(gii2.fpb, gii2.dfe);
        this.fbx.put(aob2, gii2);
        this.aag(aob2);
    }

    private void aaa(gii gii2, amt amt2) {
        gij gij2 = (gij)this.MessageDelegator.aap(7200, this.getGUID(), gii2.aej());
        gij2.nhn = gii2.nhn;
        gij2.dfe = gii2.dfe;
        gij2.fpb = gii2.fpb;
        gij2.agf = !amt2.bme();
        this.MessageDelegator.abc(gij2);
        if (amt2.bme()) {
            nhv.aav(5, "SFGLPersistenceManager", "handleRequestedReimburseItemWorkerCompleted: Worker returned error " + amt2.bmf() + " for Item " + String.valueOf(gii2.fpb) + " CharacterID " + gii2.dfe);
        }
    }

    private void aaa(ghh ghh2) {
        if (!this.ait(ghh2.dfe)) {
            this.MessageDelegator.abg(ghh2);
            return;
        }
        SFPersistenceWorkerExpireOneCharacter sFPersistenceWorkerExpireOneCharacter = (SFPersistenceWorkerExpireOneCharacter)this.aaf(new SFPersistenceWorkerExpireOneCharacter());
        sFPersistenceWorkerExpireOneCharacter.aiv(ghh2.dfe);
        this.fbl.put(ghh2.dfe, ghh2);
        this.aag(sFPersistenceWorkerExpireOneCharacter);
    }

    private void aaa(SFPersistenceWorkerExpireOneCharacter sFPersistenceWorkerExpireOneCharacter) {
        gic gic2;
        ghh ghh2 = (ghh)this.fbl.remove(sFPersistenceWorkerExpireOneCharacter.bnx());
        if (ghh2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleExpireOneCharacterWorkerCompleted: Could not find request for worker " + String.valueOf(sFPersistenceWorkerExpireOneCharacter));
            assert (false);
            return;
        }
        if (!sFPersistenceWorkerExpireOneCharacter.bme()) {
            gic2 = (ghe)this.MessageDelegator.aap(7208, this.getGUID(), net.acu(this.getGUID(), 101));
            ((ghe)gic2).dfe = sFPersistenceWorkerExpireOneCharacter.bnx();
            this.MessageDelegator.abc(gic2);
        }
        gic2 = (ghi)this.MessageDelegator.aap(7204, this.getGUID(), ghh2.aej());
        gic2.nhn = ghh2.nhn;
        gic2.dfe = ghh2.dfe;
        gic2.fjt = sFPersistenceWorkerExpireOneCharacter.bny();
        gic2.fte = sFPersistenceWorkerExpireOneCharacter.bme() ? sFPersistenceWorkerExpireOneCharacter.bmf() : null;
        this.MessageDelegator.abc(gic2);
        this.aae(sFPersistenceWorkerExpireOneCharacter);
    }

    private void aaa(gio gio2) {
        if (this.fbm.containsKey(gio2.fjt)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerRestoreCharacterRequestMessage: Already restoring historic ID " + gio2.fjt);
            gip gip2 = (gip)this.MessageDelegator.aap(7206, this.getGUID(), gio2.aej());
            gip2.nhn = gio2.nhn;
            gip2.fjt = gio2.fjt;
            gip2.dfe = 0;
            gip2.fte = "Already restoring " + gio2.fjt;
            this.MessageDelegator.abc(gip2);
            return;
        }
        this.fbm.put(gio2.fjt, gio2);
        SFPersistenceWorkerRestoreOneCharacter sFPersistenceWorkerRestoreOneCharacter = (SFPersistenceWorkerRestoreOneCharacter)this.aaf(new SFPersistenceWorkerRestoreOneCharacter());
        sFPersistenceWorkerRestoreOneCharacter.aaf(gio2.fjt, gio2.FirstName, gio2.LastName);
        this.aag(sFPersistenceWorkerRestoreOneCharacter);
    }

    private void aaa(SFPersistenceWorkerRestoreOneCharacter sFPersistenceWorkerRestoreOneCharacter) {
        gic gic2;
        gio gio2 = (gio)this.fbm.remove(sFPersistenceWorkerRestoreOneCharacter.bny());
        if (gio2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleRestoreOneCharacterWorkerCompleted: Could not find request for worker " + String.valueOf(sFPersistenceWorkerRestoreOneCharacter));
            assert (false);
            return;
        }
        if (!sFPersistenceWorkerRestoreOneCharacter.bme()) {
            gic2 = (ghd)this.MessageDelegator.aap(7207, this.getGUID(), net.acu(this.getGUID(), 101));
            ((ghd)gic2).dfe = sFPersistenceWorkerRestoreOneCharacter.bnx();
            this.MessageDelegator.abc(gic2);
        }
        gic2 = (gip)this.MessageDelegator.aap(7206, this.getGUID(), gio2.aej());
        gic2.nhn = gio2.nhn;
        gic2.dfe = sFPersistenceWorkerRestoreOneCharacter.bnx();
        gic2.fjt = sFPersistenceWorkerRestoreOneCharacter.bny();
        gic2.fte = sFPersistenceWorkerRestoreOneCharacter.bme() ? sFPersistenceWorkerRestoreOneCharacter.bmf() : null;
        this.MessageDelegator.abc(gic2);
        this.aae(sFPersistenceWorkerRestoreOneCharacter);
    }

    private void aaa(ghj ghj2) {
        if (this.fbo.containsKey(ghj2.fpw)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerExportCharacterRequestMessage: Already exporting character ID " + ghj2.fpw);
            ghk ghk2 = (ghk)this.MessageDelegator.aap(7210, this.getGUID(), ghj2.aej());
            ghk2.nhn = ghj2.nhn;
            ghk2.fpw = ghj2.fpw;
            ghk2.ajcr = 0;
            ghk2.fte = "Already restoring " + ghj2.fpw;
            this.MessageDelegator.abc(ghk2);
            return;
        }
        this.fbo.put(ghj2.fpw, ghj2);
        anh anh2 = (anh)this.aaf(new anh());
        anh2.aiw(ghj2.fpw);
        this.aag(anh2);
    }

    private void aaa(anh anh2) {
        ghj ghj2 = (ghj)this.fbo.remove(anh2.bnx());
        if (ghj2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleExportOneCharacterWorkerCompleted: Could not find request for worker " + String.valueOf(anh2));
            assert (false);
            return;
        }
        ghk ghk2 = (ghk)this.MessageDelegator.aap(7210, this.getGUID(), ghj2.aej());
        ghk2.nhn = ghj2.nhn;
        ghk2.fpw = anh2.bnx();
        ghk2.ajcr = anh2.bny();
        ghk2.fte = anh2.bme() ? anh2.bmf() : null;
        this.MessageDelegator.abc(ghk2);
        this.aae(anh2);
    }

    private void aaa(ghp ghp2) {
        nhz nhz2 = new nhz(ghp2.fnu, ghp2.fsl);
        if (this.fbp.containsKey(nhz2)) {
            nhv.aav(5, "SFGLPersistenceManager", "handlePersistenceManagerImportCharacterRequestMessage: Already importing " + ghp2.fnu + "/" + ghp2.fsl);
            ghq ghq2 = (ghq)this.MessageDelegator.aap(7212, this.getGUID(), ghp2.aej());
            ghq2.nhn = ghp2.nhn;
            ghq2.fnu = ghp2.fnu;
            ghq2.fsl = ghp2.fsl;
            ghq2.dfe = 0;
            ghq2.fte = "Already importing " + ghp2.fnu + "/" + ghp2.fsl;
            this.MessageDelegator.abc(ghq2);
            return;
        }
        this.fbp.put(nhz2, ghp2);
        SFPersistenceWorkerRestoreOneCharacter sFPersistenceWorkerRestoreOneCharacter = (SFPersistenceWorkerRestoreOneCharacter)this.aaf(new SFPersistenceWorkerRestoreOneCharacter());
        sFPersistenceWorkerRestoreOneCharacter.aad(ghp2.fnu, ghp2.fsl);
        this.aag(sFPersistenceWorkerRestoreOneCharacter);
    }

    private void aab(SFPersistenceWorkerRestoreOneCharacter sFPersistenceWorkerRestoreOneCharacter) {
        gic gic2;
        nhz nhz2 = new nhz(sFPersistenceWorkerRestoreOneCharacter.bpz(), sFPersistenceWorkerRestoreOneCharacter.bny());
        ghp ghp2 = (ghp)this.fbp.remove(nhz2);
        if (ghp2 == null) {
            nhv.aav(5, "SFGLPersistenceManager", "handleImportOneCharacterWorkerCompleted: Could not find request for worker " + String.valueOf(sFPersistenceWorkerRestoreOneCharacter));
            assert (false);
            return;
        }
        if (!sFPersistenceWorkerRestoreOneCharacter.bme()) {
            gic2 = (ghd)this.MessageDelegator.aap(7207, this.getGUID(), net.acu(this.getGUID(), 101));
            ((ghd)gic2).dfe = sFPersistenceWorkerRestoreOneCharacter.bnx();
            this.MessageDelegator.abc(gic2);
        }
        gic2 = (ghq)this.MessageDelegator.aap(7212, this.getGUID(), ghp2.aej());
        gic2.nhn = ghp2.nhn;
        gic2.dfe = sFPersistenceWorkerRestoreOneCharacter.bnx();
        gic2.fnu = sFPersistenceWorkerRestoreOneCharacter.bpz();
        gic2.fsl = sFPersistenceWorkerRestoreOneCharacter.bny();
        gic2.fte = sFPersistenceWorkerRestoreOneCharacter.bme() ? sFPersistenceWorkerRestoreOneCharacter.bmf() : null;
        this.MessageDelegator.abc(gic2);
        this.aae(sFPersistenceWorkerRestoreOneCharacter);
    }

    private void aaa(gvu gvu2) {
        for (Integer n : this.fbu) {
            gvu gvu3 = (gvu)this.MessageDelegator.aap(11113, this.getGUID(), net.dwn(n));
            gvu3.dbz = gvu2.dbz;
            this.MessageDelegator.abd(gvu3);
        }
        gvu2.bfa(net.bpfz);
        this.MessageDelegator.abd(gvu2);
        this.fbu.remove(gvu2.dbz.getObjectSpaceGUID());
        this.fbw.add(gvu2.dbz.getObjectSpaceGUID());
    }
}

