// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class ig {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final gwx nk;
    private final eys nl = new eys();
    private final eys nm = new eys();
    private final aps nn = new hza(this);
    private final aps no = new hym(this);
    private eis np;
    private dbe nq;
    private eis nr;
    private dbe ns;
    private SFGUID nt;
    private boolean nu;
    private boolean nv;
    private boolean nw;
    private float nx;
    private float ny;
    private hbe nz;

    private void a(SFGUID sFGUID, String string, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2, SFGUID sFGUID3, SFGUID sFGUID4, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType4, SFGUID sFGUID5) {
        if (this.nt != null) {
            this.fU();
        }
        this.nt = sFGUID;
        this.nz = new lns(string);
        this.fT();
        clk clk2 = this.nk.hLI.a(sFGUID2, SFStore$Expected.Failure);
        clk clk3 = this.nk.hLI.a(bvd.cXL, SFStore$Expected.Neither);
        this.nq = new dbe(null, this.fq, this.nk, clk2, clk3, sFInventoryConstants$InventoryType, null, "Trading_Own");
        this.np = new eis(null, this.fq, this.nk, this.nq, clk2, clk2, sFInventoryConstants$InventoryType2, null, true);
        clk clk4 = this.nk.hLI.a(sFGUID3, SFStore$Expected.Failure);
        this.np.k(clk4);
        clk2 = this.nk.hLI.a(sFGUID4, SFStore$Expected.Failure);
        clk3 = this.nk.hLI.a(bvd.cXM, SFStore$Expected.Neither);
        this.ns = new dbe(null, this.fq, this.nk, clk2, clk3, sFInventoryConstants$InventoryType3, null, "Trading_Other");
        this.nr = new eis(null, this.fq, this.nk, this.ns, clk2, clk2, sFInventoryConstants$InventoryType4, null, true);
        clk4 = this.nk.hLI.a(sFGUID5, SFStore$Expected.Failure);
        this.nr.k(clk4);
        eoq.a(true, this.fq, this.nt, 1, SFGuiManagerDarkfall$OBSERVER_SOURCE.TRADING_SESSION_STATE_UPDATE.ordinal());
        this.nl.aKM();
    }

    public ig(kki kki2, gwx gwx2) {
        this.fq = kki2;
        this.nk = gwx2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.nl.isEmpty());
        assert (this.nm.isEmpty());
    }

    public final gve fH() {
        return this.nl;
    }

    public final gve fI() {
        return this.nm;
    }

    public final boolean fJ() {
        return this.nt != null;
    }

    public final boolean a(eis eis2) {
        return eis2 == this.np || eis2 == this.nr;
    }

    public final eis fK() {
        if (this.nt == null) {
            return null;
        }
        return this.np;
    }

    public final boolean fL() {
        return this.nv;
    }

    public final void y(boolean bl2) {
        this.fq.kyU.l(ew.a(this.fq.kyT, this.nt, bl2));
    }

    public final eis fM() {
        if (this.nt == null) {
            return null;
        }
        return this.nr;
    }

    public final boolean fN() {
        return this.nw;
    }

    public final boolean fO() {
        return this.nu;
    }

    public final float fP() {
        return this.nx;
    }

    public final float fQ() {
        return this.ny;
    }

    public final hbe fR() {
        return this.nz;
    }

    public final void fS() {
        assert (this.nt != null);
        this.fq.kyU.l(ady.d(this.fq.kyT, this.nt));
    }

    public final boolean a(ixw ixw2) {
        if (this.nt == null) {
            return false;
        }
        if (!ixw2.cC().equals(this.nt)) {
            return false;
        }
        this.fU();
        return true;
    }

    public final void fT() {
        this.fq.kyU.l(aav.b(this.fq.kyT, this.nt));
    }

    private void fU() {
        this.fq.kyU.l(csd.b(this.fq.kyT, this.nt, 1));
        this.nt = null;
        this.nl.aKM();
        this.np.aDw();
        this.np.dispose();
        this.np = null;
        this.nq.dispose();
        this.nq = null;
        this.nr.aDy();
        this.nr.dispose();
        this.nr = null;
        this.ns.dispose();
        this.ns = null;
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, dhk.class, this.nn);
        this.fq.dIH.a(bl2, ipa.class, this.no);
    }

    static /* synthetic */ void a(ig ig2, SFGUID sFGUID, String string, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2, SFGUID sFGUID3, SFGUID sFGUID4, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType4, SFGUID sFGUID5) {
        ig2.a(sFGUID, string, sFGUID2, sFInventoryConstants$InventoryType, sFInventoryConstants$InventoryType2, sFGUID3, sFGUID4, sFInventoryConstants$InventoryType3, sFInventoryConstants$InventoryType4, sFGUID5);
    }

    static /* synthetic */ SFGUID a(ig ig2) {
        return ig2.nt;
    }

    static /* synthetic */ boolean a(ig ig2, boolean bl2) {
        ig2.nu = bl2;
        return ig2.nu;
    }

    static /* synthetic */ boolean b(ig ig2, boolean bl2) {
        ig2.nv = bl2;
        return ig2.nv;
    }

    static /* synthetic */ boolean c(ig ig2, boolean bl2) {
        ig2.nw = bl2;
        return ig2.nw;
    }

    static /* synthetic */ float a(ig ig2, float f2) {
        ig2.nx = f2;
        return ig2.nx;
    }

    static /* synthetic */ float b(ig ig2, float f2) {
        ig2.ny = f2;
        return ig2.ny;
    }

    static /* synthetic */ eys b(ig ig2) {
        return ig2.nm;
    }
}

