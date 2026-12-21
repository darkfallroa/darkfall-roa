// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anl
extends amn {
    private SFGUID fkh;
    private mbd fki;
    private boolean fkj;
    private aqe fkk;
    private aqq fkl;
    private apr fkm;

    public anl() {
        super(SFPersistenceWorkerType.LOAD_ONE_ALLIANCE);
    }

    public SFGUID boa() {
        return this.fkh;
    }

    public void ahi(SFGUID sFGUID) {
        if (this.bmc()) {
            return;
        }
        this.fkh = sFGUID;
    }

    public mbd bob() {
        return this.fki;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fkl = (aqq)this.aaj(new aqq());
        this.fkk = (aqe)this.aaj(new aqe());
        this.fkm = (apr)this.aaj(new apr());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fkl);
        this.aai(this.fkk);
        this.aai(this.fkm);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
    }

    @Override
    protected void bmj() {
    }

    @Override
    protected void bmk() {
    }
}

