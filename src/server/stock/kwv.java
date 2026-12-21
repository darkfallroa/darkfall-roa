// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class kwv
extends liu {
    private int M;
    private boolean hYE;
    private gui kOy;
    private kqx elj;
    private Map kOz;
    private String kOA;
    private int kOB;
    private SFGUID kT;
    private jis gT;
    private gf ewk;
    private iyj ewl;
    private kro ewm;
    private jgq ewn;

    public kwv() {
        super(SFPersistenceWorkerType.CHARACTER_TO_SQL);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.kOy = (gui)this.c(new gui());
        this.elj = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.kOy);
        this.b(this.elj);
        super.cleanUp();
    }

    public final void Q(int n2, boolean bl2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerCharacterToSQL", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.M = n2;
        this.hYE = bl2;
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (jqk2 == this.elj) {
            if (bl2) {
                this.pI("Child error");
                return;
            }
            if (this.elj.ceJ().bxb() == null || this.elj.ceJ().bxb().length != 1) {
                this.pI("Invalid result looking up LastUpdate and Enabled for character " + this.M);
                return;
            }
            this.kOA = this.elj.ceJ().bxb()[0].bqM()[0].amF() ? null : ((bak)this.elj.ceJ().bxb()[0].bqM()[0]).getValue();
            if (this.elj.ceJ().bxb()[0].bqM()[1].amF()) {
                this.pI("Invalid result looking up LastUpdate and Enabled for character " + this.M + " - Enabled is null");
                return;
            }
            this.kOB = ((cwa)this.elj.ceJ().bxb()[0].bqM()[1]).getValue();
            this.d(this.kOy);
        } else if (jqk2 == this.kOy) {
            if (bl2) {
                this.pI("Child error");
                return;
            }
            this.ewk = this.kOy.bjE();
            this.ewl = this.kOy.bjF();
            this.ewm = new kro();
            this.ewm.e(this.gT);
            this.ewn = new jgq();
            this.ewn.e(this.gT);
            if (!this.chW()) {
                this.pI("Could not convert character " + this.M + " to SQL format");
                return;
            }
            this.pI(null);
        }
    }

    @Override
    protected void x() {
        this.kOz = kvs.cgJ();
        this.kT = null;
        this.ewk = null;
        this.ewl = null;
        this.ewm = null;
        this.ewn = null;
        this.gT = null;
    }

    @Override
    protected void y() {
        this.kT = bvd.jH(this.M);
        if (this.kT == null) {
            this.pI("Invalid CharacterID " + this.M);
            return;
        }
        kof kof2 = this.MessageDelegator.aKm().bkz().br(this.kT);
        if (kof2 == null) {
            this.pI("PSO for character " + this.M + " does not exist");
            return;
        }
        if (!(kof2 instanceof jis)) {
            this.pI("Object with guid " + this.kT + " is not a PSO: " + kof2);
            return;
        }
        this.gT = (jis)kof2;
        if (!this.gT.bQL()) {
            this.pI("Character " + this.M + " is not logged out");
            return;
        }
        this.kOy.gW(this.M);
        this.elj.a(false, false, "SELECT LastUpdate, Enabled from login_characters where GameID = " + hip.bba + " AND WorldID = " + hip.bbb + " AND CharacterID = " + this.M);
        this.d(this.elj);
    }

    private final boolean chW() {
        this.kOz.clear();
        this.kOz.put("GameID", "" + hip.bba);
        this.kOz.put("WorldID", "" + hip.bbb);
        this.kOz.put("AccountID", "" + this.gT.cB());
        this.kOz.put("PreviousState", "" + this.kOB);
        this.kOz.put("PreviousUpdateTS", this.kOA == null ? "null" : "\"" + this.kOA + "\"");
        if (this.hYE) {
            if (this.ewk.kA != null) {
                this.ewk.kA.lAa = new lwx[0];
            }
            if (this.ewk.kB != null) {
                this.ewk.kB.lAa = new lwx[0];
            }
        }
        if (!kda.a(this.ewk, this.kOz)) {
            dkh.c(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.M + " StorableCharacterData to SQL format");
            return false;
        }
        if (!kda.a(this.ewm, this.kOz)) {
            dkh.c(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.M + " StorablePSO to SQL format");
            return false;
        }
        if (!kda.a(this.ewl, this.kOz)) {
            dkh.c(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.M + " StorableSkillExtensions to SQL format");
            return false;
        }
        if (!kda.a(this.ewn, this.kOz)) {
            dkh.c(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.M + " StorableTitles to SQL format");
            return false;
        }
        eyz eyz2 = this.gT.cwy();
        if (eyz2 != null) {
            String string = eyz2.pW(true);
            float f2 = eyz2.cvJ();
            boolean bl2 = eyz2.cqf();
            boolean bl3 = eyz2.cvT();
            this.kOz.put("MeditationProgressList", "'" + kda.qa(string) + "'");
            this.kOz.put("MeditationPointsX100", "" + (int)((double)f2 * 100.0));
            this.kOz.put("MeditationContinue", "" + (bl2 ? 1 : 0));
            this.kOz.put("MeditationEnabled", "" + (bl3 ? 1 : 0));
        } else {
            this.kOz.put("MeditationProgressList", "null");
            this.kOz.put("MeditationPointsX100", "null");
            this.kOz.put("MeditationContinue", "null");
            this.kOz.put("MeditationEnabled", "null");
        }
        return true;
    }

    public Map chX() {
        return this.kOz;
    }
}

