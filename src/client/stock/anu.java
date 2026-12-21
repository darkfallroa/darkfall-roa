// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anu
extends amn {
    private SFGUID fid;
    private int fls = 0;
    private Set fms;
    private SFGUID fmt;
    private mct fmu;
    private aqe fmv;
    private apr fmw;

    public anu() {
        super(SFPersistenceWorkerType.LOAD_ONE_PLAYER_VILLAGE);
    }

    public void aix(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOnePlayerVillage", "setTargetServerNodeID: Can't set NodeID while working");
            assert (false);
            return;
        }
        this.fls = n;
    }

    public void ahh(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOnePlayerVillage", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.fid = sFGUID;
    }

    public void aad(Set set2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOnePlayerVillage", "setVillagesFromFile: Can't set village map while working");
            assert (false);
            return;
        }
        this.fms = set2;
    }

    public SFGUID bop() {
        return this.fmt;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fmv = (aqe)this.aaj(new aqe());
        this.fmw = (apr)this.aaj(new apr());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fmv);
        this.aai(this.fmw);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.fmv) {
            if (bl) {
                this.adx("Child Error");
                return;
            }
            this.fmu = (mct)this.fmv.bsz();
            if (!this.fms.remove(this.fmu.bjds.FileName.toLowerCase())) {
                nhv.aav(5, "SFPersistenceWorkerLoadOnePlayerVillage", "childWorkerCompleted: Couldn't find " + this.fmu.bjds.FileName + " in VillageFileNames set");
                this.adx("Unknown village " + this.fmu.bjds.FileName);
                return;
            }
            this.fmw.aac(this.fmu, this.fid);
            this.fmw.ahl(net.acu(net.bpar, this.fls));
            this.aaa(this.fmw);
        } else if (amt2 == this.fmw) {
            if (bl) {
                this.adx("Child Error");
                return;
            }
            this.fmt = this.fmw.bsf();
            this.adx(null);
        } else {
            nhv.aav(5, "SFPersistenceWorkerLoadOnePlayerVillage", "resetWorker: Unhandled worker " + String.valueOf(amt2));
            assert (false);
        }
    }

    @Override
    protected void bmk() {
        this.fmu = null;
        this.fmt = null;
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("No persistence GUID set");
            assert (false);
            return;
        }
        if (this.fms == null) {
            this.adx("VillageFileNames not set");
            return;
        }
        this.fmv.aaa(mct.class, this.fid);
        this.aaa(this.fmv);
    }
}

