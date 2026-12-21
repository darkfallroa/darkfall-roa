// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class apj
extends amn {
    private aqg fug;

    @Override
    public void initialize() {
        super.initialize();
        this.fug = (aqg)this.aaj(new aqg());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fug);
        super.cleanUp();
    }

    public apj() {
        super(SFPersistenceWorkerType.SAVE_ALL_OBELISKS);
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        this.adx(bl ? "Child Error" : null);
    }

    @Override
    protected void bmj() {
        this.fug.ahm(net.bpau);
        this.aaa(this.fug);
    }

    @Override
    protected void bmk() {
    }
}

