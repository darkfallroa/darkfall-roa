// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class llk
extends liu {
    private SFGUID jR;
    private int hNI = 0;
    private Set eIi;
    private SFGUID ezr;
    private lfa lnn;
    private man lno;
    private aor lnp;

    public llk() {
        super(SFPersistenceWorkerType.LOAD_ONE_PLAYER_VILLAGE);
    }

    public void yh(int n) {
        if (this.bTA()) {
            dkh.c((int)5, (String)"SFPersistenceWorkerLoadOnePlayerVillage", (String)"setTargetServerNodeID: Can't set NodeID while working");
            assert (false);
            return;
        }
        this.hNI = n;
    }

    public void aK(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c((int)5, (String)"SFPersistenceWorkerLoadOnePlayerVillage", (String)"setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.jR = sFGUID;
    }

    public void y(Set set) {
        if (this.bTA()) {
            dkh.c((int)5, (String)"SFPersistenceWorkerLoadOnePlayerVillage", (String)"setVillagesFromFile: Can't set village map while working");
            assert (false);
            return;
        }
        this.eIi = set;
    }

    public SFGUID asC() {
        return this.ezr;
    }

    public void initialize() {
        super.initialize();
        this.lno = (man)this.c((jqk)new man());
        this.lnp = (aor)this.c((jqk)new aor());
    }

    public void cleanUp() {
        this.b((jqk)this.lno);
        this.b((jqk)this.lnp);
        super.cleanUp();
    }

    protected void a(jqk jqk2, boolean bl) {
        if (bl) {
            this.pI("Child Error");
            return;
        }
        if (jqk2 == this.lno) {
            this.lnn = (lfa)this.lno.cuP();
            if (DfRoa64Items.disabledHomestead(this.lnn.kWA.FileName)) {
                this.ezr = this.jR;
                this.pI(null);
                return;
            }
            if (!this.eIi.remove(this.lnn.kWA.FileName.toLowerCase())) {
                dkh.c((int)5, (String)"SFPersistenceWorkerLoadOnePlayerVillage", (String)("childWorkerCompleted: Couldn't find " + this.lnn.kWA.FileName + " in VillageFileNames set"));
                this.pI("Unknown village " + this.lnn.kWA.FileName);
                return;
            }
            this.lnp.a((dox)this.lnn, this.jR);
            this.lnp.bA(bvd.i((SFGUID)bvd.cWL, (int)this.hNI));
            this.d((jqk)this.lnp);
        } else if (jqk2 == this.lnp) {
            this.ezr = this.lnp.aj();
            this.pI(null);
        } else {
            dkh.c((int)5, (String)"SFPersistenceWorkerLoadOnePlayerVillage", (String)("resetWorker: Unhandled worker " + jqk2));
            assert (false);
            return;
        }
    }

    protected void x() {
        this.lnn = null;
        this.ezr = null;
    }

    protected void y() {
        if (this.jR == null) {
            this.pI("No persistence GUID set");
            assert (false);
            return;
        }
        if (this.eIi == null) {
            this.pI("VillageFileNames not set");
            return;
        }
        this.lno.a(lfa.class, this.jR);
        this.d((jqk)this.lno);
    }
}

