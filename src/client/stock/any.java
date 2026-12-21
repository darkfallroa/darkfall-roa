// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class any
extends amn {
    private static final Set foi = ner.rzl();
    private aiq aop;
    private boolean foj;
    private boolean fok;
    private mbe fit;
    private mcw fiv;
    private mcv fiw;
    private mcj fiu;
    private aqq fol;
    private aqp fom;
    private aqp fon;
    private app foo;
    private aqi fmp;
    private aqn fop;
    private aqm foq;
    private aqo fos;
    private rel cmcg;
    private aqf fot;
    private boolean fkj;

    public static boolean euy(int n) {
        return foi.contains(new Integer(n));
    }

    public any() {
        super(SFPersistenceWorkerType.SAVE_ONE_CHARACTER);
    }

    public void aaa(aiq aiq2, boolean bl, boolean bl2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSaveCharacter", "setPSOAndFlags: Can't set PSO and flags while working");
            assert (false);
            return;
        }
        this.aop = aiq2;
        this.foj = bl;
        this.fok = bl2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fom = (aqp)this.aaj(new aqp());
        this.fmp = (aqi)this.aaj(new aqi());
        this.fop = (aqn)this.aaj(new aqn());
        this.foq = (aqm)this.aaj(new aqm());
        this.fos = (aqo)this.aaj(new aqo());
        this.cmcg = (rel)this.aaj(new rel());
        this.fon = (aqp)this.aaj(new aqp());
        this.fol = (aqq)this.aaj(new aqq());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fom);
        this.aai(this.fon);
        this.aai(this.fol);
        this.aai(this.fmp);
        this.aai(this.fop);
        this.aai(this.foq);
        this.aai(this.fos);
        this.aai(this.cmcg);
        this.aai(this.foo);
        this.aai(this.fot);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (!this.fkj) {
            if (amt2 == this.foo) {
                this.bqe();
            } else if (amt2 == this.fon) {
                // empty if block
            }
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child error" : null);
        }
    }

    @Override
    protected void bmi() {
        if (!foi.remove(this.bqf())) {
            nhv.aav(5, "SFPersistenceWorkerSaveOneCharacter", "notifyWorkCompleted(): Couldn't remove " + this.bqf() + " from CurrentlySavingCharacters");
            assert (false);
        }
        this.aop.baq();
        super.bmi();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
        this.fit = null;
        this.fiu = null;
        this.fiv = null;
        this.fiw = null;
    }

    @Override
    protected void bmj() {
        boolean bl;
        if (foi.contains(this.aop.getGUID().getObjectSpaceGUID())) {
            nhv.aav(3, "SFPersistenceWorkerSaveOneCharacter", "startWork(): Another worker active for " + String.valueOf(this.aop.getGUID()) + " - postponing");
            this.bmg();
            return;
        }
        foi.add(this.aop.getGUID().getObjectSpaceGUID());
        this.fiv = this.aop.auv();
        this.fiw = new mcv();
        this.fiw.aal(this.aop);
        SFGUID[] sFGUIDArray = new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.aop.getGUID().getObjectSpaceGUID()), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.aop.getGUID().getObjectSpaceGUID())};
        mbb[] mbbArray = new mbb[]{this.fiv, this.fiw};
        this.fom.aaa(mbbArray, sFGUIDArray);
        this.aaa(this.fom);
        this.fmp.aiv(this.bqf());
        this.aaa(this.fmp);
        this.fop.aaa(this.fiv, this.bqf(), this.aop.bau());
        this.aaa(this.fop);
        boolean bl2 = (this.aop.awx() == SFCharacterConnectionManager$States.LOGGED_IN || this.aop.awx() == SFCharacterConnectionManager$States.LOGGING_OUT) && this.fok;
        this.fit = this.aop.ayb();
        this.fit.cxgu = bl = rej.abd(nju.cjmg, nju.cyjy);
        if (bl2) {
            this.fit.aab((mbi)null);
        }
        this.bqd();
        if (bl2) {
            this.fit = this.aop.acz(this.foj);
            if (this.fit != null) {
                this.fit.cxgu = bl;
            }
            this.fiu = this.aop.ayc();
            this.bqe();
            this.fos.aaa(this.aop);
            this.aaa(this.fos);
            this.cmcg.aaa(this.aop);
            this.aaa(this.cmcg);
            this.foq.aaa(this.aop);
            this.aaa(this.foq);
        }
    }

    private void bqd() {
        SFGUID sFGUID = SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.aop.getGUID().getObjectSpaceGUID());
        this.fol.aac(this.fit, sFGUID);
        this.aaa(this.fol);
    }

    private void bqe() {
        SFGUID[] sFGUIDArray = new SFGUID[]{SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.aop.getGUID().getObjectSpaceGUID()), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.aop.getGUID().getObjectSpaceGUID())};
        mbb[] mbbArray = new mbb[]{this.fit, this.fiu};
        this.fon.aaa(mbbArray, sFGUIDArray);
        this.aaa(this.fon);
    }

    public final int bqf() {
        return this.aop.getGUID().getObjectSpaceGUID();
    }
}

