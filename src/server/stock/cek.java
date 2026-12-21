// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class cek
extends liu {
    public static final int gHi = 1;
    public static final int lIP = 2;
    private int M;
    private int Lx;
    private boolean fm;
    private gf fk;
    private man jTj;

    public cek() {
        super(SFPersistenceWorkerType.READ_CHARACTER_OFFLINE_DATA);
    }

    public void bV(int n2, int n3) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerReadCharacterOfflineData", "setupWorker: Can't setup worker while working");
            assert (false);
            return;
        }
        this.M = n2;
        this.Lx = n3;
    }

    public int IB() {
        return this.M;
    }

    public int cvG() {
        return this.Lx;
    }

    public ajb ez() {
        if (this.fk == null) {
            return null;
        }
        return this.fk.kz;
    }

    public dsy[] ey() {
        if (this.fk == null) {
            return null;
        }
        return this.fk.jZ;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jTj = (man)this.c(new man());
        this.Active = true;
    }

    @Override
    public void cleanUp() {
        this.b(this.jTj);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        this.fk = bl2 ? null : (gf)this.jTj.cuP();
        this.pI(bl2 ? "Child Error" : null);
    }

    @Override
    protected void x() {
        this.fk = null;
        this.fm = false;
    }

    @Override
    protected void y() {
        this.jTj.a(gf.class, SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.M));
        this.jTj.pS(false);
        this.d(this.jTj);
    }
}

