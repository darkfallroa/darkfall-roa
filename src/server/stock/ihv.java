// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class ihv
extends liu {
    private jfh iSw;
    private bqs iSx;
    private dfp bnv;
    private int aG = -1;

    public ihv() {
        super(SFPersistenceWorkerType.SAVE_ONE_LOCAL_STORAGE);
    }

    public void a(dfp dfp2, int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerSaveOneLocalStorage", "setStorableAndIdentifier: Can't set storable and identifier while working");
            assert (false);
            return;
        }
        this.bnv = dfp2;
        this.aG = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.iSx = (bqs)this.c(new bqs());
    }

    @Override
    public void cleanUp() {
        this.b(this.iSx);
        this.b(this.iSw);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            return;
        }
        if (jqk2 == this.iSw) {
            this.iSx.a(this.bnv, SFPersistenceStorableCategory.LOCAL_STORAGE.getPersistenceGUID(this.aG));
            this.d(this.iSx);
        } else if (jqk2 == this.iSx) {
            this.pI(null);
        }
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.bnv == null) {
            this.pI("Storable is not set");
            return;
        }
        if (this.aG < 0) {
            this.pI("Identifier is not set");
            return;
        }
        this.iSx.a(this.bnv, SFPersistenceStorableCategory.LOCAL_STORAGE.getPersistenceGUID(this.aG));
        this.d(this.iSx);
    }
}

