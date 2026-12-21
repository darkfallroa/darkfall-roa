// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class gym
extends liu {
    private SFGUID jR;
    private int hNI = 0;
    private Set Xo;
    private SFGUID bm;
    private gbz hNJ;
    private man hNK;
    private aor hNL;

    public gym() {
        super(SFPersistenceWorkerType.LOAD_ONE_FORTRESS);
    }

    public void yh(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneFortress", "setTargetServerNodeID: Can't set NodeID while working");
            assert (false);
            return;
        }
        this.hNI = n2;
    }

    public void aK(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneFortress", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.jR = sFGUID;
    }

    public void p(Set set) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneFortress", "setFortressesFromFile: Can't set fortress filenames while working");
            assert (false);
            return;
        }
        this.Xo = set;
    }

    public SFGUID Z() {
        return this.bm;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hNK = (man)this.c(new man());
        this.hNL = (aor)this.c(new aor());
    }

    @Override
    public void cleanUp() {
        this.b(this.hNK);
        this.b(this.hNL);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            return;
        }
        if (jqk2 == this.hNK) {
            this.hNJ = (gbz)this.hNK.cuP();
            if (!this.Xo.remove(this.hNJ.hcY.FileName.toLowerCase())) {
                dkh.c(5, "SFPersistenceWorkerLoadOneFortress", "childWorkerCompleted: Couldn't find " + this.hNJ.hcY.FileName + " in FortressFileNames set");
                this.pI("Unknown fortress " + this.hNJ.hcY.FileName);
                return;
            }
            this.hNL.a(this.hNJ, this.jR);
            this.hNL.bA(bvd.i(bvd.cWN, this.hNI));
            this.d(this.hNL);
        } else if (jqk2 == this.hNL) {
            this.bm = this.hNL.aj();
            this.pI(null);
        } else {
            dkh.c(5, "SFPersistenceWorkerLoadOneFortress", "resetWorker: Unhandled worker " + jqk2);
            assert (false);
            return;
        }
    }

    @Override
    protected void x() {
        this.hNJ = null;
        this.bm = null;
    }

    @Override
    protected void y() {
        if (this.jR == null) {
            this.pI("No persistence GUID set");
            assert (false);
            return;
        }
        if (this.Xo == null) {
            this.pI("FortressFileNames not set");
            return;
        }
        this.hNK.a(gbz.class, this.jR);
        this.d(this.hNK);
    }
}

