// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anr
extends amn {
    private SFGUID fmc;
    private mcd fmd;
    private aqe fme;
    private aqd fkr;
    private aqq fmf;
    private apt flk;

    public anr() {
        super(SFPersistenceWorkerType.LOAD_ONE_LOCAL_STORAGE);
    }

    public void ahk(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneLocalStorage", "setLocalStorageGUID: Can't set local storage GUID while working");
            assert (false);
            return;
        }
        this.fmc = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fme = (aqe)this.aaj(new aqe());
        this.fkr = (aqd)this.aaj(new aqd());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fme);
        this.aai(this.fkr);
        this.aai(this.fmf);
        this.aai(this.flk);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (amt2 == this.fme) {
            this.fmd = (mcd)this.fme.bsz();
            this.fkr.aan(SFPersistenceStorableCategory.REMOTE_LOCAL_STORAGE.getPersistenceGUIDRangeBegin(this.fmc.getObjectSpaceGUID()), SFPersistenceStorableCategory.REMOTE_LOCAL_STORAGE.getPersistenceGUIDRangeEnd(this.fmc.getObjectSpaceGUID()));
            this.aaa(this.fkr);
        } else if (amt2 == this.fkr) {
            if (this.fkr.bsy()) {
                this.fkr.aad(this.fmd.bjbu);
                if (this.fmf == null) {
                    this.fmf = (aqq)this.aaj(new aqq());
                }
                this.fmf.aac(this.fmd, this.fmc);
                this.aaa(this.fmf);
            } else {
                this.adx(null);
            }
        } else if (amt2 == this.fmf) {
            if (this.flk == null) {
                this.flk = (apt)this.aaj(new apt());
            }
            this.flk.aac(this.fkr.bsx());
            this.aaa(this.flk);
        } else if (amt2 == this.flk) {
            this.adx(null);
        } else assert (false);
    }

    @Override
    protected void bmk() {
        this.fmd = null;
    }

    @Override
    protected void bmj() {
        if (this.fmc == null) {
            this.adx("LocalStorageGUID isn't set");
            return;
        }
        this.fme.aaa(mcd.class, this.fmc);
        this.aaa(this.fme);
    }

    public SFGUID boi() {
        return this.fmc;
    }

    public mcd boj() {
        return this.fmd;
    }
}

