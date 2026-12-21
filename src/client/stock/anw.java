// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class anw
extends amn {
    public static final int fnp = 1;
    public static final int fnq = 2;
    private int dfe;
    private int fnr;
    private boolean agf;
    private mbe dse;
    private aqe fns;

    public anw() {
        super(SFPersistenceWorkerType.READ_CHARACTER_OFFLINE_DATA);
    }

    public void aaw(int n, int n2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerReadCharacterOfflineData", "setupWorker: Can't setup worker while working");
            assert (false);
            return;
        }
        this.dfe = n;
        this.fnr = n2;
    }

    public int bnx() {
        return this.dfe;
    }

    public int bpf() {
        return this.fnr;
    }

    public mbi bpg() {
        if (this.dse == null) {
            return null;
        }
        return this.dse.ajdd;
    }

    public mbh[] bph() {
        return this.dse.bjbd;
    }

    public String bpi() {
        if (this.dse == null) {
            return null;
        }
        return this.dse.bjbi;
    }

    public afm[] bpj() {
        if (this.dse == null) {
            return null;
        }
        return this.dse.caq;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fns = (aqe)this.aaj(new aqe());
        this.Active = true;
    }

    @Override
    public void cleanUp() {
        this.aai(this.fns);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        this.dse = bl ? null : (mbe)this.fns.bsz();
        this.adx(bl ? "Child Error" : null);
    }

    @Override
    protected void bmk() {
        this.dse = null;
        this.agf = false;
    }

    @Override
    protected void bmj() {
        this.fns.aaa(mbe.class, SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe));
        this.fns.aem(false);
        this.aaa(this.fns);
    }
}

