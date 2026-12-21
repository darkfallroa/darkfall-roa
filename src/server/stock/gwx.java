// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class gwx {
    public static final boolean hLF = true;
    public static final float hLG = 2.0f;
    public static final boolean hLH = false;
    public static final aej aP = xr.Xf;
    public final dow hLI = new dow();
    private final eys hLJ = new eys();
    private final kki fq;
    private final Map hLK = new HashMap();
    private final Collection hLL = Collections.unmodifiableCollection(this.hLK.values());
    public final krt hLM;
    public final dbe hLN;
    private final SFGUID hLO;
    private final aup hLP;
    public final dsu JP;
    private final aps hLQ = new hln(this);
    private final aps hLR = new hlm(this);
    private boolean bO;
    private SFGUID hLS;
    private dbe hLT;
    private lqj hLU;
    private dbe hLV;
    private final eys hLW = new eys();

    public final void a(SFGUID sFGUID, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFGUID sFGUID3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2, hbe hbe2, SFGUID sFGUID4) {
        Object object;
        assert (SFInventoryConstants$InventoryType.isValidRootInventoryType(sFInventoryConstants$InventoryType));
        eis eis2 = this.I(sFGUID, sFGUID2);
        if (eis2 != null) {
            if (!eis2.fnQ.KN.abu.equals(sFGUID3)) {
                eis2.dispose();
                eis2 = null;
            } else {
                if (eis2.fnS != sFInventoryConstants$InventoryType2) {
                    return;
                }
                if (eis2.fnQ.fnS != sFInventoryConstants$InventoryType) {
                    return;
                }
            }
        }
        if (eis2 == null) {
            clk clk2;
            object = this.J(sFGUID, sFGUID3);
            if (object == null) {
                if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT) {
                    if (this.hLT != null) {
                        this.a(this.hLT);
                        this.hLT.dispose();
                        this.hLT = null;
                    }
                    clk2 = this.hLI.a(sFGUID3, SFStore$Expected.Failure);
                    clk clk3 = this.hLI.a(this.hLP.EQ(), SFStore$Expected.Failure);
                    this.hLT = object = new dbe(null, this.fq, this, clk2, clk3, sFInventoryConstants$InventoryType, hbe2, "Clan Vault Root");
                } else {
                    clk2 = this.hLI.a(sFGUID3, SFStore$Expected.Failure);
                    clk clk4 = this.hLI.a(this.hLP.EQ(), SFStore$Expected.Failure);
                    object = new dbe(null, this.fq, this, clk2, clk4, sFInventoryConstants$InventoryType, hbe2, "Unknown Root");
                }
            }
            clk2 = this.hLI.a(sFGUID2, SFStore$Expected.Success);
            eis2 = new eis(hbe2 == null ? "" : hbe2.h(), this.fq, this, (dbe)object, clk2, clk2, sFInventoryConstants$InventoryType2, hbe2, false);
        }
        object = this.hLI.a(sFGUID4, SFStore$Expected.Failure);
        eis2.k((clk)object);
    }

    private void a(dbe dbe2) {
        ArrayList<eis> arrayList = new ArrayList<eis>();
        for (eis eis2 : this.hLK.values()) {
            if (eis2.fnQ != dbe2) continue;
            arrayList.add(eis2);
        }
        for (eis eis2 : arrayList) {
            if (!this.hLK.containsKey(eis2.KN.abu)) continue;
            eis2.dispose();
            assert (!this.hLK.containsKey(eis2.KN.abu));
        }
    }

    public gwx(kki kki2, aup aup2, SFGUID sFGUID, SFGUID sFGUID2, dsu dsu2) {
        this.fq = kki2;
        this.hLP = aup2;
        this.hLO = sFGUID;
        this.JP = dsu2;
        this.bO = true;
        clk clk2 = this.hLI.a(sFGUID, SFStore$Expected.Failure);
        clk clk3 = this.hLI.a(bvd.cXI, SFStore$Expected.Failure);
        this.hLM = new krt(null, this.fq, this, clk2, clk3, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK, null, "Character");
        this.hLM.k(this.hLM.KN);
        clk2 = this.hLI.a(sFGUID2, SFStore$Expected.Failure);
        clk3 = this.hLI.a(bvd.cXK, SFStore$Expected.Failure);
        this.hLN = new dbe(null, this.fq, this, clk2, clk3, SFInventoryConstants$InventoryType.INVENTORY_BANK, null, "Bank");
        this.hLN.k(this.hLN.KN);
        this.d(true);
    }

    public void dispose() {
        assert (this.bO);
        this.hLN.dispose();
        this.hLM.dispose();
        ArrayList arrayList = new ArrayList(this.hLK.values());
        for (eis eis2 : arrayList) {
            if (eis2.isActive()) {
                eis2.aDw();
            }
            eis2.dispose();
        }
        assert (this.hLK.isEmpty());
        this.d(false);
        assert (this.hLJ.isEmpty());
        this.bO = false;
    }

    public final gve bli() {
        return this.hLJ;
    }

    public final Collection blj() {
        assert (this.bO);
        return this.hLL;
    }

    public final void a(boolean bl2, eis eis2) {
        assert (this.bO);
        if (bl2) {
            if (eis2.fnS == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT) {
                this.a(eis2.fnS, eis2 instanceof dbe);
            }
            if (eis2.fnS == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
                this.a(eis2.fnS, eis2 instanceof dbe);
            }
            if (eis2.fnS == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER) {
                this.a(eis2.fnS, eis2 instanceof dbe);
            }
            eis eis3 = this.hLK.put(eis2.fnR.abu, eis2);
            assert (eis3 == null);
        } else {
            eis eis4 = (eis)this.hLK.remove(eis2.fnR.abu);
            assert (eis4 == eis2);
        }
        this.hLJ.aKM();
    }

    public final eis I(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.K(sFGUID, sFGUID2);
        if (sFGUID3 == null) {
            return null;
        }
        eis eis2 = (eis)this.hLK.get(sFGUID3);
        if (eis2 == null) {
            return null;
        }
        assert (sFGUID2 == null || eis2.KN.abu.equals(sFGUID2));
        assert (eis2.fnR.abu.equals(sFGUID3));
        return eis2;
    }

    public final dbe J(SFGUID sFGUID, SFGUID sFGUID2) {
        eis eis2 = this.I(sFGUID, sFGUID2);
        if (eis2 == null) {
            return null;
        }
        return eis2.fnQ;
    }

    public final void iq(SFGUID sFGUID) {
        this.hLS = sFGUID;
    }

    private SFGUID K(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID.equals(this.hLO)) {
            assert (sFGUID2 == null);
            return bvd.cXI;
        }
        if (sFGUID.equals(this.hLS)) {
            assert (sFGUID2 == null);
            return this.hLS;
        }
        if (sFGUID2 == null) {
            // empty if block
        }
        return sFGUID2;
    }

    private void a(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, boolean bl2) {
        eis eis2 = null;
        for (eis eis3 : this.hLK.values()) {
            if (eis3.fnS != sFInventoryConstants$InventoryType || eis3 instanceof dbe != bl2) continue;
            eis2 = eis3;
            break;
        }
        if (eis2 != null) {
            eis2.dispose();
        }
    }

    private static int xW(int n2) {
        Random random = new Random();
        random.setSeed(System.currentTimeMillis());
        int n3 = random.nextInt(n2);
        aP.debug("" + n3);
        return n3;
    }

    private void L(SFGUID sFGUID, SFGUID sFGUID2) {
        eis eis2 = this.I(sFGUID, sFGUID2);
        if (eis2 == null) {
            return;
        }
        if (!eis2.isActive()) {
            return;
        }
        eis2.aDy();
        if (eis2.fnR != null && eis2.fnR.abu != null && eis2.fnR.abu.getObjectSpaceGUID() == bvd.cXH.getObjectSpaceGUID()) {
            this.hLP.bZ(eis2.fnR.abu);
        }
    }

    public final gve blk() {
        return this.hLW;
    }

    public final lqj bll() {
        assert (this.hLU != null);
        return this.hLU;
    }

    public final dbe blm() {
        assert (this.hLU != null);
        return this.hLV;
    }

    public final void a(dbe dbe2, lqj lqj2) {
        assert (lqj2 != null);
        assert (dbe2 != null);
        this.hLU = lqj2;
        this.hLV = dbe2;
        this.hLW.aKM();
        this.hLU = null;
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, fwo.class, this.hLQ);
        this.fq.dIH.a(bl2, hoj.class, this.hLR);
    }

    static /* synthetic */ void a(gwx gwx2, SFGUID sFGUID, SFGUID sFGUID2) {
        gwx2.L(sFGUID, sFGUID2);
    }
}

