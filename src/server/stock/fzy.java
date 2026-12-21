// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class fzy
extends liu {
    private static Set hbH = kvs.cgA();
    private man bkO;
    private bqs hbI;
    private lwx hbJ;
    private int M;

    public fzy() {
        super(SFPersistenceWorkerType.STORE_REIMBURSED_ITEM);
    }

    public void a(lwx lwx2, int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerStoreReimbursedItem", "setItemAndCharacter: Can't set item and character while working");
            assert (false);
            return;
        }
        this.hbJ = lwx2;
        this.M = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bkO = (man)this.c(new man());
        this.hbI = (bqs)this.c(new bqs());
    }

    @Override
    public void cleanUp() {
        this.b(this.bkO);
        this.b(this.hbI);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            hbH.remove(this.M);
            return;
        }
        if (jqk2 == this.bkO) {
            gdy gdy2 = (gdy)this.bkO.cuP();
            if (gdy2 == null) {
                gdy2 = new gdy();
            }
            if (gdy2.hgg == null) {
                gdy2.hgg = new lwx[]{this.hbJ};
            } else {
                gdy2.hgg = Arrays.copyOf(gdy2.hgg, gdy2.hgg.length + 1);
                gdy2.hgg[gdy2.hgg.length - 1] = this.hbJ;
            }
            this.hbI.a(gdy2, this.bkO.AV());
            this.d(this.hbI);
        } else {
            this.pI(null);
            hbH.remove(this.M);
        }
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.M <= 0) {
            this.pI("CharacterID not set");
            return;
        }
        if (this.hbJ == null) {
            this.pI("Item not set");
            return;
        }
        if (hbH.contains(this.M)) {
            this.bTE();
            return;
        }
        hbH.add(this.M);
        this.bkO.a(gdy.class, SFPersistenceStorableCategory.REIMBURSED.getPersistenceGUID(this.M));
        this.bkO.pS(true);
        this.d(this.bkO);
    }
}

