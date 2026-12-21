// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class anx
extends amn {
    private aqg fof;
    private aqg fog;
    private aqg foh;
    private boolean fkj;

    public anx() {
        super(SFPersistenceWorkerType.SAVE_ALL_SPAWNABLES);
    }

    @Override
    public void initialize() {
        this.fof = (aqg)this.aaj(new aqg());
        this.fog = (aqg)this.aaj(new aqg());
        this.foh = (aqg)this.aaj(new aqg());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fof);
        this.aai(this.fog);
        this.aai(this.foh);
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (this.fof.bmc() || this.fog.bmc() || this.foh.bmc()) {
            return;
        }
        this.adx(this.fkj ? "Child Error" : null);
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.fof.ahm(net.bozz);
        this.fog.ahm(net.bozu);
        this.foh.ahm(net.bozy);
        this.aaa(this.fof);
        this.aaa(this.fog);
        this.aaa(this.foh);
    }
}

