// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class axa
extends liu {
    private SFGUID bnu;
    private dfp bnv;
    private man bkO;
    private fgr bnw;
    private bqs bnx;
    private ajd bny;

    public axa() {
        super(SFPersistenceWorkerType.LOAD_ONE_LOCAL_STORAGE);
    }

    public void ci(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneLocalStorage", "setLocalStorageGUID: Can't set local storage GUID while working");
            assert (false);
            return;
        }
        this.bnu = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bkO = (man)this.c(new man());
        this.bnw = (fgr)this.c(new fgr());
    }

    @Override
    public void cleanUp() {
        this.b(this.bkO);
        this.b(this.bnw);
        this.b(this.bnx);
        this.b(this.bny);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            return;
        }
        if (jqk2 == this.bkO) {
            this.bnv = (dfp)this.bkO.cuP();
            this.bnw.E(SFPersistenceStorableCategory.REMOTE_LOCAL_STORAGE.getPersistenceGUIDRangeBegin(this.bnu.getObjectSpaceGUID()), SFPersistenceStorableCategory.REMOTE_LOCAL_STORAGE.getPersistenceGUIDRangeEnd(this.bnu.getObjectSpaceGUID()));
            this.d(this.bnw);
        } else if (jqk2 == this.bnw) {
            if (this.bnw.aOJ()) {
                this.bnw.b(this.bnv.ah);
                if (this.bnx == null) {
                    this.bnx = (bqs)this.c(new bqs());
                }
                this.bnx.a(this.bnv, this.bnu);
                this.d(this.bnx);
            } else {
                this.pI(null);
            }
        } else if (jqk2 == this.bnx) {
            if (this.bny == null) {
                this.bny = (ajd)this.c(new ajd());
            }
            this.bny.c(this.bnw.aOI());
            this.d(this.bny);
        } else if (jqk2 == this.bny) {
            this.pI(null);
        } else assert (false);
    }

    @Override
    protected void x() {
        this.bnv = null;
    }

    @Override
    protected void y() {
        if (this.bnu == null) {
            this.pI("LocalStorageGUID isn't set");
            return;
        }
        this.bkO.a(dfp.class, this.bnu);
        this.d(this.bkO);
    }

    public SFGUID FY() {
        return this.bnu;
    }

    public dfp FZ() {
        return this.bnv;
    }
}

