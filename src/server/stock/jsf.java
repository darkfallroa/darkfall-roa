// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class jsf
extends liu {
    private static final Set jPc = kvs.cgA();
    private jis gT;
    private boolean jPd;
    private boolean jPe;
    private gf ewk;
    private kro ewm;
    private jgq ewn;
    private iyj ewl;
    private kbw jPf;
    private kbw jPg;
    private jfh iSw;
    private iil jPh;
    private zy jPi;
    private dau jPj;
    private rd jPk;
    private boolean ba;

    public jsf() {
        super(SFPersistenceWorkerType.SAVE_ONE_CHARACTER);
    }

    public void a(jis jis2, boolean bl2, boolean bl3) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerSaveCharacter", "setPSOAndFlags: Can't set PSO and flags while working");
            assert (false);
            return;
        }
        this.gT = jis2;
        this.jPd = bl2;
        this.jPe = bl3;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jPf = (kbw)this.c(new kbw());
        this.jPh = (iil)this.c(new iil());
        this.jPi = (zy)this.c(new zy());
        this.jPj = (dau)this.c(new dau());
        this.jPg = (kbw)this.c(new kbw());
    }

    @Override
    public void cleanUp() {
        this.b(this.jPf);
        this.b(this.jPg);
        this.b(this.jPh);
        this.b(this.jPi);
        this.b(this.jPj);
        this.b(this.iSw);
        this.b(this.jPk);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        if (!this.ba) {
            if (jqk2 == this.iSw) {
                this.bUb();
            } else if (jqk2 == this.jPg) {
                // empty if block
            }
        }
        if (!this.cms()) {
            this.pI(this.ba ? "Child error" : null);
        }
    }

    @Override
    protected void bTG() {
        if (!jPc.remove(this.IB())) {
            dkh.c(5, "SFPersistenceWorkerSaveOneCharacter", "notifyWorkCompleted(): Couldn't remove " + this.IB() + " from CurrentlySavingCharacters");
            assert (false);
        }
        this.gT.aKS();
        super.bTG();
    }

    @Override
    protected void x() {
        this.ba = false;
        this.ewk = null;
        this.ewl = null;
        this.ewm = null;
        this.ewn = null;
    }

    @Override
    protected void y() {
        if (jPc.contains(this.gT.getGUID().getObjectSpaceGUID())) {
            dkh.c(3, "SFPersistenceWorkerSaveOneCharacter", "startWork(): Another worker active for " + this.gT.getGUID() + " - postponing");
            this.bTE();
            return;
        }
        jPc.add(this.gT.getGUID().getObjectSpaceGUID());
        this.ewm = new kro();
        this.ewm.e(this.gT);
        this.ewn = new jgq();
        this.ewn.e(this.gT);
        SFGUID[] sFGUIDArray = new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.gT.getGUID().getObjectSpaceGUID()), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.gT.getGUID().getObjectSpaceGUID())};
        dox[] doxArray = new dox[]{this.ewm, this.ewn};
        this.jPf.a(doxArray, sFGUIDArray);
        this.d(this.jPf);
        this.jPh.gW(this.IB());
        this.d(this.jPh);
        this.jPi.a(this.ewm, this.IB(), this.gT.cwz());
        this.d(this.jPi);
        if ((this.gT.bQM() == SFCharacterConnectionManager$States.LOGGED_IN || this.gT.bQM() == SFCharacterConnectionManager$States.LOGGING_OUT) && this.jPe) {
            this.ewk = this.gT.nc(this.jPd);
            this.ewl = this.gT.bQY();
            this.bUb();
            this.jPj.a(this.gT);
            this.d(this.jPj);
        }
    }

    private void bUb() {
        SFGUID[] sFGUIDArray = new SFGUID[]{SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.gT.getGUID().getObjectSpaceGUID()), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.gT.getGUID().getObjectSpaceGUID())};
        dox[] doxArray = new dox[]{this.ewk, this.ewl};
        this.jPg.a(doxArray, sFGUIDArray);
        this.d(this.jPg);
    }

    public final int IB() {
        return this.gT.getGUID().getObjectSpaceGUID();
    }
}

