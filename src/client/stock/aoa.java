// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class aoa
extends amn {
    private app foo;
    private aqq fow;
    private mcd fmd;
    private int fox = -1;

    public aoa() {
        super(SFPersistenceWorkerType.SAVE_ONE_LOCAL_STORAGE);
    }

    public void aaa(mcd mcd2, int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSaveOneLocalStorage", "setStorableAndIdentifier: Can't set storable and identifier while working");
            assert (false);
            return;
        }
        this.fmd = mcd2;
        this.fox = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fow = (aqq)this.aaj(new aqq());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fow);
        this.aai(this.foo);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (amt2 == this.foo) {
            this.fow.aac(this.fmd, SFPersistenceStorableCategory.LOCAL_STORAGE.getPersistenceGUID(this.fox));
            this.aaa(this.fow);
        } else if (amt2 == this.fow) {
            this.adx(null);
        }
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.fmd == null) {
            this.adx("Storable is not set");
            return;
        }
        if (this.fox < 0) {
            this.adx("Identifier is not set");
            return;
        }
        this.fow.aac(this.fmd, SFPersistenceStorableCategory.LOCAL_STORAGE.getPersistenceGUID(this.fox));
        this.aaa(this.fow);
    }
}

