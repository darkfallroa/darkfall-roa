// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class lxa
extends liu {
    private SFGUID cRU;
    private w lAc;
    private boolean ba;
    private man lAd;
    private jlj lAe;
    private mbd lHc;
    private fgr bnw;
    private bqs lAf;
    private ajd bny;
    private aor lAg;

    public lxa() {
        super(SFPersistenceWorkerType.LOAD_ONE_CLAN);
    }

    public SFGUID crE() {
        return this.cRU;
    }

    public w crF() {
        return this.lAc;
    }

    public void nc(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneClan", "setClanPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.cRU = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.lAe = (jlj)this.c(new jlj());
        this.bnw = (fgr)this.c(new fgr());
        this.lHc = (mbd)this.c(new mbd());
        this.lAf = (bqs)this.c(new bqs());
        this.bny = (ajd)this.c(new ajd());
        this.lAd = (man)this.c(new man());
        this.lAg = (aor)this.c(new aor());
    }

    @Override
    public void cleanUp() {
        this.b(this.lAe);
        this.b(this.lAd);
        this.b(this.bnw);
        this.b(this.lHc);
        this.b(this.lAf);
        this.b(this.bny);
        this.b(this.lAg);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        if (!this.ba) {
            if (jqk2 == this.lAd) {
                this.lAc = (w)this.lAd.cuP();
                this.bnw.E(SFPersistenceStorableCategory.REMOTE_CLANVAULT.getPersistenceGUIDRangeBegin(this.cRU.getObjectSpaceGUID()), SFPersistenceStorableCategory.REMOTE_CLANVAULT.getPersistenceGUIDRangeEnd(this.cRU.getObjectSpaceGUID()));
                this.d(this.bnw);
            } else if (jqk2 == this.bnw) {
                if (this.bnw.aOJ()) {
                    this.bnw.b(this.lAc.ah);
                    this.lAf.a(this.lAc, this.cRU);
                    this.d(this.lAf);
                } else {
                    this.lAg.bA(bvd.i(bvd.cZd, this.lAc.L.getNodeID()));
                    this.lAg.a(this.lAc, this.cRU);
                    this.d(this.lAg);
                }
            } else if (jqk2 == this.lAf) {
                this.bny.c(this.bnw.aOI());
                this.d(this.bny);
            } else if (jqk2 == this.bny) {
                this.lAg.bA(bvd.i(bvd.cZd, this.lAc.L.getNodeID()));
                this.lAg.a(this.lAc, this.cRU);
                this.d(this.lAg);
            } else if (jqk2 == this.lAg) {
                this.lAe.a(this.lAc, this.lAc.L);
                this.d(this.lAe);
            } else if (jqk2 == this.lAe) {
                this.lHc.a(this.lAc, this.lAc.L);
                this.d(this.lHc);
            } else if (jqk2 != this.lHc) {
                dkh.c(5, "SFPersistenceWorkerLoadOneClan", "childWorkerCompleted: Clan " + this.cRU + ": Unhandled child " + jqk2);
                assert (false);
            }
        }
        if (!this.cms()) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }

    @Override
    protected void x() {
        this.ba = false;
        this.lAc = null;
    }

    @Override
    protected void y() {
        if (this.cRU == null) {
            this.pI("PersistenceGUID is null");
            return;
        }
        this.lAd.a(w.class, this.cRU);
        this.d(this.lAd);
    }
}

