// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class dxc {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final gwx nk;
    private final kwk aHN;
    private final eys eIO = new eys();
    private final aps eIP = new pf(this);
    private final aps eIQ = new pg(this);
    private eis eIR;
    private dbe eIS;
    private eis eIT;
    private SFGUID eIU;
    private SFGUID eIV;
    private SFGUID eIW;
    private SFGUID eIX;
    private SFGUID eIY;
    private SFGUID eIZ;
    private SFGUID eJa;
    private SFGUID eJb;
    private SFGUID eJc;
    private boolean eJd;
    private jpn eJe;

    public void a(aps aps2, boolean bl2) {
        this.fq.dIH.a(bl2, gfw.class, aps2);
    }

    public dxc(kki kki2, gwx gwx2, kwk kwk2) {
        this.fq = kki2;
        this.nk = gwx2;
        this.aHN = kwk2;
        this.d(true);
    }

    public void dispose() {
        if (this.eIU != null) {
            this.deactivate();
        }
        this.d(false);
        assert (this.eIO.isEmpty());
        if (this.eIR != null && this.eIR.foc != null) {
            this.eIR.foc.aD(false);
            this.eIR.foc = null;
            this.eIR = null;
        }
    }

    public final gve awX() {
        return this.eIO;
    }

    public final void awY() {
        assert (this.isActive());
        this.fq.kyU.l(cfx.f(this.fq.kyT, this.eIU));
    }

    public final void awZ() {
        if (this.eJe == null) {
            return;
        }
        this.eJe.bTq();
    }

    public final void fH(SFGUID sFGUID) {
        ho ho2 = ho.a(this.fq.kyT);
        ho2.mt = sFGUID;
        ho2.hD(this.eIY);
        this.fq.kyU.l(ho2);
    }

    public final boolean isActive() {
        return this.eIU != null;
    }

    public final SFGUID axa() {
        return this.eIV;
    }

    public final SFGUID axb() {
        return this.eIW;
    }

    public final SFGUID axc() {
        return this.eIZ;
    }

    public SFGUID axd() {
        return this.eJa;
    }

    public SFGUID axe() {
        return this.eJb;
    }

    public final SFGUID axf() {
        return this.eIX;
    }

    public final SFGUID axg() {
        return this.eIY;
    }

    public final eis axh() {
        return this.eIT;
    }

    public final eis axi() {
        return this.eIR;
    }

    public final jpn axj() {
        return this.eJe;
    }

    public final void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5, SFGUID sFGUID6, SFGUID sFGUID7, SFGUID sFGUID8, SFGUID sFGUID9, boolean bl2, SFGUID sFGUID10, SFGUID sFGUID11) {
        clk clk2;
        if (sFGUID == null) {
            return;
        }
        if (this.eIU != null) {
            this.deactivate();
        }
        this.nk.iq(sFGUID11);
        this.eIU = sFGUID;
        this.eIV = sFGUID2;
        this.eIW = sFGUID3;
        this.eIX = sFGUID4;
        this.eIY = sFGUID5;
        this.eIZ = sFGUID6;
        this.eJa = sFGUID7;
        this.eJb = sFGUID8;
        this.eJc = sFGUID9;
        this.eJd = bl2;
        if (sFGUID10 != null) {
            clk2 = this.nk.hLI.a(sFGUID10, SFStore$Expected.Failure);
            this.eIR = new eis(null, this.fq, this.nk, this.aHN.kNU, clk2, clk2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_EXCHANGE, null, true);
            this.eIR.aDv();
        }
        if (sFGUID11 != null) {
            clk2 = this.nk.hLI.a(sFGUID11, SFStore$Expected.Neither);
            clk clk3 = this.nk.hLI.a(bvd.cXJ, SFStore$Expected.Neither);
            this.eIS = new dbe(null, this.fq, this.nk, clk2, clk3, SFInventoryConstants$InventoryType.INVENTORY_VENDOR, null, "Vendor");
            clk2 = this.nk.hLI.a(sFGUID11, SFStore$Expected.Success);
            this.eIT = new eis(null, this.fq, this.nk, this.eIS, clk2, clk2, SFInventoryConstants$InventoryType.INVENTORY_NONE, null, true);
            this.eIT.k(this.eIT.KN);
        }
        if (this.eIY != null) {
            this.eJe = new jpn(this.eIY, this.fq, SFGuiManagerDarkfall$OBSERVER_SOURCE.INTERACTION_QUEST_DEFS_UPDATE.ordinal());
        }
        this.eIO.aKM();
    }

    public final void deactivate() {
        if (this.eIU == null) {
            return;
        }
        this.nk.iq(null);
        this.eIU = null;
        this.eIO.aKM();
        if (this.eIT != null) {
            if (this.eIT.isActive()) {
                this.eIT.aDy();
            }
            this.eIT.dispose();
            this.eIT = null;
        }
        if (this.eIS != null) {
            this.eIS.dispose();
            this.eIS = null;
        }
        if (this.eIR != null) {
            this.eIR.aDw();
        }
        if (this.eJe != null) {
            this.eJe.dispose();
            this.eJe = null;
        }
        this.eIV = null;
        this.eIW = null;
        this.eIY = null;
        this.eIZ = null;
        this.eJa = null;
        this.eJb = null;
        this.eJc = null;
        this.eJd = false;
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, ebh.class, this.eIP);
        this.fq.dIH.a(bl2, kfg.class, this.eIQ);
    }

    public SFGUID axk() {
        return this.eJc;
    }

    public void fI(SFGUID sFGUID) {
        this.eJc = sFGUID;
    }

    public boolean axl() {
        return this.eJd;
    }

    public void gv(boolean bl2) {
        this.eJd = bl2;
    }
}

