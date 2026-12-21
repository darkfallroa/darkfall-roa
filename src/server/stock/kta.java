// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;

public class kta
extends liu {
    private int M = -1;
    private boolean ba;
    private ezh kJT;
    private kys kJU;
    private ler kJV;
    private iil jPh;
    private fnt lKq;

    public kta() {
        super(SFPersistenceWorkerType.LOAD_ONE_PSO);
    }

    public jis cga() {
        if (!this.bTB()) {
            dkh.c(5, "SFPersistenceWorkerLoadPSO", "createPSO: Not completed load of character " + this.M);
            assert (false);
            return null;
        }
        if (this.bTC()) {
            dkh.c(5, "SFPersistenceWorkerLoadPSO", "createPSO: Errors during load, can't create PSO for character " + this.M);
            assert (false);
            return null;
        }
        if (this.kJU.bTC()) {
            return null;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.MessageDelegator.aKm().bkz();
        SFGUID sFGUID = this.Ic(this.M);
        sFObjectSpaceManager.bs(sFGUID.getOSGUID());
        jis jis2 = new jis();
        jis2.setGUID(sFGUID);
        jis2.D(this.kJU.getUserName(), this.kJU.cB());
        ((kro)this.kJT.aKX()[0]).f(jis2);
        ((jgq)this.kJT.aKX()[1]).f(jis2);
        jis2.du(0);
        sFObjectSpaceManager.a(jis2);
        jwd jwd2 = (jwd)this.MessageDelegator.a(26881, this.getGUID(), bvd.cWd);
        jwd2.gS = jis2.getUserName();
        jwd2.rH = jis2.kQ();
        jwd2.kT = jis2.getGUID();
        jwd2.gP = jis2.cB();
        this.MessageDelegator.d(jwd2);
        jwd2 = (jwd)this.MessageDelegator.a(26881, this.getGUID(), bvd.cWf);
        jwd2.gS = jis2.getUserName();
        jwd2.rH = jis2.kQ();
        jwd2.kT = jis2.getGUID();
        jwd2.gP = jis2.cB();
        this.MessageDelegator.d(jwd2);
        jis2.a(this.lKq);
        return jis2;
    }

    public SFGUID yc() {
        return this.Ic(this.M);
    }

    private final SFGUID Ic(int n2) {
        return new SFGUID(this.getGUID().getNodeID(), n2, 50);
    }

    @Override
    public String toString() {
        return super.toString() + " CharacterID " + this.M;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.kJV = (ler)this.c(new ler());
        this.kJT = (ezh)this.c(new ezh());
        this.jPh = (iil)this.c(new iil());
        this.kJU = (kys)this.c(new kys());
        this.lKq = (fnt)this.c(new fnt());
    }

    @Override
    public void cleanUp() {
        this.b(this.kJT);
        this.b(this.kJU);
        this.b(this.kJV);
        this.b(this.jPh);
        this.b(this.lKq);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            if (jqk2 == this.kJU) {
                dkh.c(5, "SFPersistenceWorkerLoadOnePSO", "childWorkerCompleted: Inconsistent character " + this.M + " - ignoring it");
                this.pI(null);
                return;
            }
            this.ba = true;
        }
        if (!this.ba) {
            if (jqk2 == this.kJU) {
                this.kJT.a(new Class[]{kro.class, jgq.class}, new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.M), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.M)});
                this.d(this.kJT);
                this.jPh.gW(this.M);
                this.d(this.jPh);
            }
            if (jqk2 == this.kJT) {
                kro kro2 = (kro)this.kJT.aKX()[0];
                this.kJV.a(kro2, this.M);
                this.d(this.kJV);
                this.lKq.J(kro2.us() + " " + kro2.ut(), this.M);
                this.d(this.lKq);
                return;
            }
        }
        if (!this.cms()) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }

    @Override
    protected void x() {
        this.ba = false;
    }

    @Override
    protected void y() {
        this.kJU.gW(this.M);
        this.d(this.kJU);
    }

    public int IB() {
        return this.M;
    }

    public void gW(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadPSO", "setCharacterID: Can't set character id while working");
            assert (false);
            return;
        }
        this.M = n2;
    }
}

