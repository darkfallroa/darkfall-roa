// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anp
extends amn {
    private SFGUID fid;
    private int fls = 0;
    private Set flt;
    private SFGUID flu;
    private mbz flv;
    private aqe flw;
    private apr flx;

    public anp() {
        super(SFPersistenceWorkerType.LOAD_ONE_FORTRESS);
    }

    public void aix(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneFortress", "setTargetServerNodeID: Can't set NodeID while working");
            assert (false);
            return;
        }
        this.fls = n;
    }

    public void ahh(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneFortress", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.fid = sFGUID;
    }

    public void aac(Set set2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneFortress", "setFortressesFromFile: Can't set fortress filenames while working");
            assert (false);
            return;
        }
        this.flt = set2;
    }

    public SFGUID bog() {
        return this.flu;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.flw = (aqe)this.aaj(new aqe());
        this.flx = (apr)this.aaj(new apr());
    }

    @Override
    public void cleanUp() {
        this.aai(this.flw);
        this.aai(this.flx);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (amt2 == this.flw) {
            this.flv = (mbz)this.flw.bsz();
            if (!this.flt.remove(this.flv.bjcv.FileName.toLowerCase())) {
                this.adx(null);
                return;
            }
            this.flx.aac(this.flv, this.fid);
            this.flx.ahl(net.acu(net.bpat, this.fls));
            this.aaa(this.flx);
        } else if (amt2 == this.flx) {
            this.flu = this.flx.bsf();
            this.adx(null);
        } else {
            nhv.aav(5, "SFPersistenceWorkerLoadOneFortress", "resetWorker: Unhandled worker " + String.valueOf(amt2));
            assert (false);
            return;
        }
    }

    @Override
    protected void bmk() {
        this.flv = null;
        this.flu = null;
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("No persistence GUID set");
            assert (false);
            return;
        }
        if (this.flt == null) {
            this.adx("FortressFileNames not set");
            return;
        }
        this.flw.aaa(mbz.class, this.fid);
        this.aaa(this.flw);
    }
}

