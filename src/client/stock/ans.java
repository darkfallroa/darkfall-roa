// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ans
extends amn {
    private SFGUID fid;
    private SFGUID ezz;
    private mce fmh;
    private aqe fmi;
    private apr fmj;

    public ans() {
        super(SFPersistenceWorkerType.LOAD_ONE_OBELISK);
    }

    public void ahh(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneObelisk", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.fid = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fmi = (aqe)this.aaj(new aqe());
        this.fmj = (apr)this.aaj(new apr());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fmi);
        this.aai(this.fmj);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (amt2 == this.fmi) {
            this.fmh = (mce)this.fmi.bsz();
            this.fmj.aac(this.fmh, this.fid);
            this.fmj.ahl(net.bpau);
            this.aaa(this.fmj);
        } else if (amt2 == this.fmj) {
            this.ezz = this.fmj.bsf();
            this.adx(null);
        } else {
            nhv.aav(5, "SFPersistenceWorkerLoadOneObelisk", "resetWorker: Unhandled worker " + String.valueOf(amt2));
            assert (false);
            return;
        }
    }

    @Override
    protected void bmk() {
        this.fmh = null;
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("No persistence GUID set");
            assert (false);
            return;
        }
        this.fmi.aaa(mce.class, this.fid);
        this.aaa(this.fmi);
    }

    public SFGUID bok() {
        return this.ezz;
    }

    public SFGUID bol() {
        return this.fid;
    }

    public mce bom() {
        return this.fmh;
    }
}

