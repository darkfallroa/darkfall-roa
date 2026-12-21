// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class jqm {
    public static final nhw avnh = hhq.akxy;
    private final njj avni;
    private final jon avnj;
    private final nfo avnk = new nfo();
    final nfo avnl = new nfo();
    private final ndf avnm = new jqn(this);
    private final ndf avnn = new jqo(this);
    private htr avno;
    private hua avnp;
    private htr avnq;
    private hua avnr;
    SFGUID vtd;
    boolean avns;
    boolean avnt;
    boolean avnu;
    float avnv;
    float aomk;
    private nlg avnw;

    void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2, SFGUID sFGUID3, SFGUID sFGUID4, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType4, SFGUID sFGUID5) {
        if (this.vtd != null) {
            this.opa();
        }
        this.vtd = sFGUID;
        this.avnw = new nly(string);
        this.ooz();
        hsc hsc2 = this.avnj.avfe.aaa(sFGUID2, SFStore$Expected.Failure);
        hsc hsc3 = this.avnj.avfe.aaa(net.bpcy, SFStore$Expected.Neither);
        this.avnp = new hua(null, this.avni, this.avnj, hsc2, hsc3, sFInventoryConstants$InventoryType, null, "Trading_Own");
        this.avno = new htr(null, this.avni, this.avnj, this.avnp, hsc2, hsc2, sFInventoryConstants$InventoryType2, null, true);
        hsc hsc4 = this.avnj.avfe.aaa(sFGUID3, SFStore$Expected.Failure);
        this.avno.aad(hsc4);
        hsc2 = this.avnj.avfe.aaa(sFGUID4, SFStore$Expected.Failure);
        hsc3 = this.avnj.avfe.aaa(net.bpcz, SFStore$Expected.Neither);
        this.avnr = new hua(null, this.avni, this.avnj, hsc2, hsc3, sFInventoryConstants$InventoryType3, null, "Trading_Other");
        this.avnq = new htr(null, this.avni, this.avnj, this.avnr, hsc2, hsc2, sFInventoryConstants$InventoryType4, null, true);
        hsc4 = this.avnj.avfe.aaa(sFGUID5, SFStore$Expected.Failure);
        this.avnq.aad(hsc4);
        nle.aaa(true, this.avni, this.vtd, 1, SFGuiManagerDarkfall$OBSERVER_SOURCE.TRADING_SESSION_STATE_UPDATE.ordinal());
        this.avnk.say();
    }

    public jqm(njj njj2, jon jon2) {
        this.avni = njj2;
        this.avnj = jon2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.avnk.saz());
        assert (this.avnl.saz());
    }

    public final ndi oon() {
        return this.avnk;
    }

    public final ndi ooo() {
        return this.avnl;
    }

    public final boolean oop() {
        return this.vtd != null;
    }

    public final boolean aag(htr htr2) {
        return htr2 == this.avno || htr2 == this.avnq;
    }

    public final htr ooq() {
        if (this.vtd == null) {
            return null;
        }
        return this.avno;
    }

    public final boolean oor() {
        return this.avnt;
    }

    public final void bep(boolean bl) {
        this.avni.btqb.aah(hde.aad(this.avni.btqa, this.vtd, bl));
    }

    public final htr oos() {
        if (this.vtd == null) {
            return null;
        }
        return this.avnq;
    }

    public final boolean oot() {
        return this.avnu;
    }

    public final boolean oou() {
        return this.avns;
    }

    public final float oov() {
        return this.avnv;
    }

    public final float oow() {
        return this.aomk;
    }

    public final nlg oox() {
        return this.avnw;
    }

    public final void ooy() {
        assert (this.vtd != null);
        this.avni.btqb.aah(gkp.aaq(this.avni.btqa, this.vtd));
    }

    public final boolean aag(gko gko2) {
        if (this.vtd == null) {
            return false;
        }
        if (!gko2.aej().equals(this.vtd)) {
            return false;
        }
        this.opa();
        return true;
    }

    public final void ooz() {
        this.avni.btqb.aah(hdc.aaw(this.avni.btqa, this.vtd));
    }

    private void opa() {
        this.avni.btqb.aah(geu.aag(this.avni.btqa, this.vtd, 1));
        this.vtd = null;
        this.avnk.say();
        this.avno.mmk();
        this.avno.mlq();
        this.avno = null;
        this.avnp.mlq();
        this.avnp = null;
        this.avnq.mmn();
        this.avnq.mlq();
        this.avnq = null;
        this.avnr.mlq();
        this.avnr = null;
    }

    private void bal(boolean bl) {
        this.avni.btpz.aab(bl, hdb.class, this.avnm);
        this.avni.btpz.aab(bl, hdd.class, this.avnn);
    }
}

