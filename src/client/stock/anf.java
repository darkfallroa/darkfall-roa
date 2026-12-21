// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class anf
extends amn {
    private int dfe;
    private boolean fip;
    private anm fjc;
    private aqh fir;
    private Map fjd;
    private String fje;
    private int fjf;
    private SFGUID dbz;
    private aiq aop;
    private mbe fit;
    private mcj fiu;
    private mcw fiv;
    private mcv fiw;

    public anf() {
        super(SFPersistenceWorkerType.CHARACTER_TO_SQL);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fjc = (anm)this.aaj(new anm());
        this.fir = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fjc);
        this.aai(this.fir);
        super.cleanUp();
    }

    public final void aae(int n, boolean bl) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerCharacterToSQL", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.dfe = n;
        this.fip = bl;
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.fir) {
            if (bl) {
                this.adx("Child error");
                return;
            }
            if (this.fir.bta().sql() == null || this.fir.bta().sql().length != 1) {
                this.adx("Invalid result looking up LastUpdate and Enabled for character " + this.dfe);
                return;
            }
            this.fje = this.fir.bta().sql()[0].sqn()[0].sqi() ? null : ((noq)this.fir.bta().sql()[0].sqn()[0]).exk();
            if (this.fir.bta().sql()[0].sqn()[1].sqi()) {
                this.adx("Invalid result looking up LastUpdate and Enabled for character " + this.dfe + " - Enabled is null");
                return;
            }
            this.fjf = ((nom)this.fir.bta().sql()[0].sqn()[1]).getValue();
            this.aaa(this.fjc);
        } else if (amt2 == this.fjc) {
            if (bl) {
                this.adx("Child error");
                return;
            }
            this.fit = this.fjc.bmp();
            this.fiu = this.fjc.bmq();
            this.fiv = new mcw();
            this.fiv.aal(this.aop);
            this.fiw = new mcv();
            this.fiw.aal(this.aop);
            if (!this.bmy()) {
                this.adx("Could not convert character " + this.dfe + " to SQL format");
                return;
            }
            this.adx(null);
        }
    }

    @Override
    protected void bmk() {
        this.fjd = ner.rzt();
        this.dbz = null;
        this.fit = null;
        this.fiu = null;
        this.fiv = null;
        this.fiw = null;
        this.aop = null;
    }

    @Override
    protected void bmj() {
        this.dbz = net.dwn(this.dfe);
        if (this.dbz == null) {
            this.adx("Invalid CharacterID " + this.dfe);
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.dbz);
        if (sFObject == null) {
            this.adx("PSO for character " + this.dfe + " does not exist");
            return;
        }
        if (!(sFObject instanceof aiq)) {
            this.adx("Object with guid " + String.valueOf(this.dbz) + " is not a PSO: " + String.valueOf(sFObject));
            return;
        }
        this.aop = (aiq)sFObject;
        if (!this.aop.aww()) {
            this.adx("Character " + this.dfe + " is not logged out");
            return;
        }
        this.fjc.aiv(this.dfe);
        this.fir.aaa(false, false, "SELECT LastUpdate, Enabled from login_characters where GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx + " AND CharacterID = " + this.dfe);
        this.aaa(this.fir);
    }

    private final boolean bmy() {
        this.fjd.clear();
        this.fjd.put("GameID", "" + SFDarkfallConfig.abkw);
        this.fjd.put("WorldID", "" + SFDarkfallConfig.abkx);
        this.fjd.put("AccountID", "" + this.aop.aei());
        this.fjd.put("PreviousState", "" + this.fjf);
        this.fjd.put("PreviousUpdateTS", this.fje == null ? "null" : "\"" + this.fje + "\"");
        if (this.fip) {
            if (this.fit.bjbe != null) {
                this.fit.bjbe.bjda = new mcc[0];
            }
            if (this.fit.bjbf != null) {
                this.fit.bjbf.bjda = new mcc[0];
            }
            if (this.fit.bjbg != null) {
                this.fit.bjbg.bjda = new mcc[0];
            }
        }
        if (this.fit == null) {
            nhv.aav(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields() StorableCharacterData is null ");
            return false;
        }
        if (!and.aaa(this.fit, this.fjd)) {
            nhv.aav(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.dfe + " StorableCharacterData : " + String.valueOf(this.fit) + " to SQL format");
            return false;
        }
        if (!and.aaa(this.fiv, this.fjd)) {
            nhv.aav(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.dfe + " StorablePSO to SQL format");
            return false;
        }
        if (!and.aaa(this.fiu, this.fjd)) {
            nhv.aav(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.dfe + " StorableSkillExtensions to SQL format");
            return false;
        }
        if (!and.aaa(this.fiw, this.fjd)) {
            nhv.aav(5, "SFPersistenceWorkerCharacterToSQL", "createSQLFields(): Could not convert character " + this.dfe + " StorableTitles to SQL format");
            return false;
        }
        aix aix2 = this.aop.bar();
        if (aix2 != null) {
            String string = aix2.adl(true);
            float f = aix2.bcl();
            boolean bl = aix2.bcm();
            boolean bl2 = aix2.bcn();
            this.fjd.put("MeditationProgressList", "'" + and.aee(string) + "'");
            this.fjd.put("MeditationPointsX100", "" + (int)((double)f * 100.0));
            this.fjd.put("MeditationContinue", "" + (bl ? 1 : 0));
            this.fjd.put("MeditationEnabled", "" + (bl2 ? 1 : 0));
        } else {
            this.fjd.put("MeditationProgressList", "null");
            this.fjd.put("MeditationPointsX100", "null");
            this.fjd.put("MeditationContinue", "null");
            this.fjd.put("MeditationEnabled", "null");
        }
        return true;
    }

    public Map bmz() {
        return this.fjd;
    }
}

