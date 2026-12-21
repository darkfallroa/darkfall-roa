// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.IObserverForItems$Type;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.util.SFGUID;

public class eis {
    protected static xr bK = xr.Xf;
    protected final kki fq;
    protected final gwx nk;
    private final eys fnI = new eys();
    private final eys fnJ = new eys();
    private final eys fnK = new eys();
    private final eys fnL = new eys();
    private final huk fnM = new huk();
    private final eys fnN = new eys();
    private final eys fnO = new eys();
    protected final Set fnP = new HashSet();
    public final String bup;
    public final dbe fnQ;
    public final clk KN;
    public final clk fnR;
    public final SFInventoryConstants$InventoryType fnS;
    public final boolean fnT;
    private final hbe fnU;
    public final boolean fnV;
    public final hcz aEF = new gpr(this);
    public final hcz fnW = new gpt(this);
    public final hcz fnX = new gps(this);
    public final hcz fnY = new gpw(this);
    private boolean bO;
    private float fnZ;
    private float ny;
    private lqj foa;
    private boolean fob;
    public eoi foc;
    private eum fod;
    private hbe bkL;

    public eis(String string, kki kki2, gwx gwx2, dbe dbe2, clk clk2, clk clk3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, hbe hbe2, boolean bl2) {
        this.bup = string;
        this.fq = kki2;
        this.nk = gwx2;
        this.fnQ = dbe2 == null ? (dbe)this : dbe2;
        this.KN = clk2;
        this.fnR = clk3;
        this.fnS = sFInventoryConstants$InventoryType;
        this.fnU = hbe2;
        this.fnT = bl2;
        this.fnV = this.fnS != SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT;
        this.bO = true;
        this.k(true);
        this.aDF();
    }

    public final boolean isConstructed() {
        return this.bO;
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final glt aDk() {
        assert (this.bO);
        switch (this.fnS) {
            case INVENTORY_CLAN_VAULT: {
                return fho.gcF;
            }
            case INVENTORY_LOOT_MONSTER: {
                return fho.gcG;
            }
            case INVENTORY_LOOT_PLAYER: {
                return fho.gcH;
            }
        }
        return this.KN.aDk();
    }

    public final hbe aDl() {
        return this.bkL;
    }

    public final void aDm() {
        this.foc = new eoi(this);
    }

    public final boolean aDn() {
        switch (this.fnQ.fnS) {
            case INVENTORY_BANK: {
                return true;
            }
            case INVENTORY_CLAN_VAULT: {
                return true;
            }
            case INVENTORY_PLAYER_HOUSE_BANK: {
                return true;
            }
            case INVENTORY_TRADING_OWN: {
                return true;
            }
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: {
                return false;
            }
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: {
                return false;
            }
            case INVENTORY_BACKPACK: {
                switch (this.fnS) {
                    case INVENTORY_BACKPACK: {
                        return true;
                    }
                    case INVENTORY_CONTAINER_GENERIC: {
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    public final gve aDo() {
        assert (this.bO);
        return this.fnI;
    }

    public final gve aDp() {
        assert (this.bO);
        return this.fnJ;
    }

    public final gve aDq() {
        assert (this.bO);
        return this.fnK;
    }

    public final gve aDr() {
        assert (this.bO);
        return this.fnL;
    }

    public final gve aDs() {
        assert (this.bO);
        return this.fnM;
    }

    public final gve aDt() {
        assert (this.bO);
        return this.fnN;
    }

    public final gve aDu() {
        assert (this.bO);
        return this.fnO;
    }

    public final boolean isActive() {
        assert (this.bO);
        return this.foa != null;
    }

    public final void aDv() {
        assert (this.bO);
        assert (this.foa == null);
        this.fq.kyU.l(fdz.b(this.fq.kyT, this.fnQ.KN.abu, this.KN.abu));
    }

    public final void aDw() {
        if (!this.bO) {
            return;
        }
        if (this.foa == null) {
            return;
        }
        this.fq.kyU.l(egp.i(this.fq.kyT, this.foa.abu));
        if (this.fod == null) {
            this.fod = new eum(this, null);
            double d2 = 2.0;
            this.fod.hT = this.nk.JP.auk() + d2;
            this.fod.fBv = this.nk.JP.aum() + (int)(d2 * 10.0);
            this.nk.JP.aun().a(true, this.fnY);
        }
    }

    public final void aDx() {
        assert (this.bO);
        if (this.foa == null) {
            return;
        }
        this.fq.kyU.l(cnm.g(this.fq.kyT, this.foa.abu));
    }

    public final void k(clk clk2) {
        assert (this.bO);
        assert (clk2 != null);
        boolean bl2 = this.foa != null;
        this.foa = clk2;
        if (bl2) {
            if (this.fod != null) {
                this.aDC();
            }
            this.fnJ.aKM();
        } else {
            eoq.a(true, this.fq, this.foa.abu, 1, SFGuiManagerDarkfall$OBSERVER_SOURCE.INVENTORY_UPDATE.ordinal());
            this.fq.kyU.l(cnm.g(this.fq.kyT, this.foa.abu));
            this.fob = false;
        }
    }

    public final void aDy() {
        if (!this.bO) {
            return;
        }
        assert (this.foa != null);
        this.fq.kyU.l(csd.b(this.fq.kyT, this.foa.abu, 1));
        this.foa = null;
        this.fob = false;
        if (this.fod != null) {
            this.aDC();
        }
        this.fnK.aKM();
    }

    public final void h(Collection collection) {
        this.a(collection, this.fnZ, this.ny);
    }

    public final void a(Collection collection, float f2, float f3) {
        if (this.fob) {
            // empty if block
        }
        assert (this.bO);
        if (f2 != this.fnZ) {
            this.fnZ = f2;
        }
        if (f3 != this.ny) {
            this.ny = f3;
        }
        Iterator iterator = this.fnP.iterator();
        while (iterator.hasNext()) {
            lqj lqj2 = (lqj)iterator.next();
            if (!collection.contains(lqj2)) {
                iterator.remove();
                assert (!this.fnP.contains(lqj2));
                this.g(lqj2);
                continue;
            }
            boolean bl2 = collection.remove(lqj2);
            assert (bl2);
        }
        for (lqj lqj2 : collection) {
            assert (!this.fnP.contains(lqj2));
            this.fnP.add(lqj2);
            this.f(lqj2);
        }
        this.aDA();
        if (!this.fob && this.foa != null) {
            this.fob = true;
            this.fnI.aKM();
        }
    }

    public final boolean d(lqj lqj2) {
        assert (this.bO);
        return this.fnP.contains(lqj2);
    }

    public final Collection arS() {
        assert (this.bO);
        return this.NO();
    }

    public final float aDz() {
        assert (this.bO);
        return this.fnZ;
    }

    public final float fQ() {
        assert (this.bO);
        return this.ny;
    }

    public final boolean c(eis eis2) {
        return this.KN.n(eis2.KN);
    }

    public final void a(clk clk2, String string) {
        SFGUID sFGUID = clk2.age();
        this.fq.kyU.l(cfg.a(this.fq.kyT, sFGUID, clk2.abu, string));
    }

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof eis) {
            return this.c((eis)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.KN.hashCode();
    }

    protected void ah() {
        assert (this.bO);
        if (this.fod != null) {
            this.aDC();
        }
        this.fnN.aKM();
        this.k(false);
        assert (this.fnM.isEmpty());
        assert (this.fnL.isEmpty());
        assert (this.fnI.isEmpty());
        assert (this.fnJ.isEmpty());
        assert (this.fnK.isEmpty());
        assert (this.fnN.isEmpty());
        this.bO = false;
    }

    protected void e(lqj lqj2) {
        assert (this.bO);
    }

    protected void c(lqj lqj2) {
        assert (this.bO);
    }

    protected void aDA() {
        this.fnL.aKM();
    }

    protected Collection NO() {
        return Collections.unmodifiableCollection(this.fnP);
    }

    private void f(lqj lqj2) {
        if (lqj2.lrd++ == 0) {
            this.e(lqj2);
        }
        this.fnM.b(IObserverForItems$Type.Created, lqj2);
    }

    private void g(lqj lqj2) {
        if (--lqj2.lrd == 0) {
            this.c(lqj2);
        }
        this.fnM.b(IObserverForItems$Type.Deleted, lqj2);
    }

    private void aDB() {
        assert (this.fod != null);
        if (this.nk.JP.aum() > this.fod.fBv && this.nk.JP.auk() > this.fod.hT) {
            this.aDC();
            if (this.isActive()) {
                this.aDy();
            }
        }
    }

    private void aDC() {
        assert (this.fod != null);
        this.nk.JP.aun().a(false, this.fnY);
        this.fod = null;
    }

    private void aDD() {
        assert (this.bO);
        if (this.foa != null) {
            this.aDw();
            this.aDy();
        }
        this.dispose();
    }

    private void aDE() {
        assert (this.bO);
        if (this.aDF()) {
            this.fnO.aKM();
        }
    }

    private boolean aDF() {
        hbe hbe2;
        hbe hbe3 = this.fnU;
        if (this.KN.agc().zv() && (hbe2 = this.KN.agg()) != null && !hbe2.h().isEmpty()) {
            hbe3 = hbe2;
        }
        if (!eoq.f(hbe3, this.bkL)) {
            this.bkL = hbe3;
            return true;
        }
        return false;
    }

    private final void k(boolean bl2) {
        this.nk.a(bl2, this);
        this.KN.aDt().a(bl2, this.fnW);
        this.KN.gO().a(bl2, this.fnX);
    }

    static /* synthetic */ boolean d(eis eis2) {
        return eis2.bO;
    }

    static /* synthetic */ lqj e(eis eis2) {
        return eis2.foa;
    }

    static /* synthetic */ void f(eis eis2) {
        eis2.aDD();
    }

    static /* synthetic */ void g(eis eis2) {
        eis2.aDE();
    }

    static /* synthetic */ void h(eis eis2) {
        eis2.aDB();
    }
}

