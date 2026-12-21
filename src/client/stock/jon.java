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
import spenefett.gui.darkfall.SFStore;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class jon {
    public static final boolean avfa = true;
    public static final float avfb = 2.0f;
    public static final boolean avfc = false;
    public static final nhw avfd = hhq.akxy;
    public final SFStore avfe = new SFStore();
    private final nfo avff = new nfo();
    private final njj avfg;
    private final Map avfh = new HashMap();
    private final Collection avfi = Collections.unmodifiableCollection(this.avfh.values());
    public final htz avfj;
    public final hua avfk;
    public final hua avfl;
    private final SFGUID avfm;
    private final nda avfn;
    public final nde avfo;
    private final ndf avfp = new joo(this);
    private final ndf avfq = new jop(this);
    private boolean amkw;
    private SFGUID avfr;
    private Map avfs = new HashMap();
    private hua avft;
    private hrv avfu;
    private hua avfv;
    private final nfo avfw = new nfo();

    public final SFGUID vcc() {
        return this.avfm;
    }

    public final void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFGUID sFGUID3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2, nlg nlg2, SFGUID sFGUID4) {
        Object object;
        assert (SFInventoryConstants$InventoryType.isValidRootInventoryType(sFInventoryConstants$InventoryType));
        htr htr2 = this.acr(sFGUID, sFGUID2);
        if (htr2 != null) {
            if (!htr2.aolx.aoly.aobr.equals(sFGUID3)) {
                htr2.mlq();
                htr2 = null;
            } else {
                if (htr2.aoma != sFInventoryConstants$InventoryType2) {
                    return;
                }
                if (htr2.aolx.aoma != sFInventoryConstants$InventoryType) {
                    return;
                }
            }
        }
        if (htr2 == null) {
            Object object2;
            object = this.acs(sFGUID, sFGUID3);
            if (object == null) {
                if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT4 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT5) {
                    if (this.avfs.get(sFInventoryConstants$InventoryType.ordinal()) != null) {
                        object2 = (hua)this.avfs.get(sFInventoryConstants$InventoryType.ordinal());
                        this.aaa((hua)object2);
                        this.avfs.remove(sFInventoryConstants$InventoryType.ordinal());
                        ((htr)object2).mlq();
                    }
                    if ((object2 = this.bxx(sFGUID3)) == null) {
                        return;
                    }
                    hsc hsc2 = this.avfe.aaa(sFGUID3, SFStore$Expected.Failure);
                    object = new hua(null, this.avfg, this, hsc2, (hsc)object2, sFInventoryConstants$InventoryType, nlg2, "Clan Vault Root " + sFInventoryConstants$InventoryType.ordinal());
                    this.avfs.put(sFInventoryConstants$InventoryType.ordinal(), object);
                } else if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION) {
                    if (this.avft != null) {
                        this.aaa(this.avft);
                        this.avft.mlq();
                    }
                    if ((object2 = this.bxx(sFGUID3)) == null) {
                        return;
                    }
                    hsc hsc3 = this.avfe.aaa(sFGUID3, SFStore$Expected.Failure);
                    object = new hua(null, this.avfg, this, hsc3, (hsc)object2, sFInventoryConstants$InventoryType, nlg2, "Bank Extension Root " + String.valueOf(sFInventoryConstants$InventoryType));
                } else {
                    object2 = this.bxx(sFGUID3);
                    if (object2 == null) {
                        return;
                    }
                    hsc hsc4 = this.avfe.aaa(sFGUID3, SFStore$Expected.Failure);
                    object = new hua(null, this.avfg, this, hsc4, (hsc)object2, sFInventoryConstants$InventoryType, nlg2, "Unknown Root");
                }
            }
            object2 = this.avfe.aaa(sFGUID2, SFStore$Expected.Success);
            htr2 = new htr(nlg2 == null ? "" : nlg2.fjh(), this.avfg, this, (hua)object, (hsc)object2, (hsc)object2, sFInventoryConstants$InventoryType2, nlg2, false);
        }
        object = this.avfe.aaa(sFGUID4, SFStore$Expected.Failure);
        htr2.aad((hsc)object);
    }

    private hsc bxx(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.avfn.lwl();
        if (sFGUID2 == null) {
            avfd.brs("sessionStart(): no GUI GUID left for the key of inventory root " + String.valueOf(sFGUID) + ", not opening it");
            return null;
        }
        return this.avfe.aaa(sFGUID2, SFStore$Expected.Failure);
    }

    private void aaa(hua hua2) {
        ArrayList<htr> arrayList = new ArrayList<htr>();
        for (htr htr2 : this.avfh.values()) {
            if (htr2.aolx != hua2) continue;
            arrayList.add(htr2);
        }
        for (htr htr2 : arrayList) {
            if (!this.avfh.containsKey(htr2.aoly.aobr)) continue;
            htr2.mlq();
            assert (!this.avfh.containsKey(htr2.aoly.aobr));
        }
    }

    public jon(njj njj2, nda nda2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, nde nde2) {
        this.avfg = njj2;
        this.avfn = nda2;
        this.avfm = sFGUID;
        this.avfo = nde2;
        this.amkw = true;
        hsc hsc2 = this.avfe.aaa(sFGUID, SFStore$Expected.Failure);
        hsc hsc3 = this.avfe.aaa(net.bpcu, SFStore$Expected.Failure);
        this.avfj = new htz(null, this.avfg, this, hsc2, hsc3, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK, null, "Character");
        this.avfj.aad(this.avfj.aoly);
        hsc2 = this.avfe.aaa(sFGUID2, SFStore$Expected.Failure);
        hsc3 = this.avfe.aaa(net.bpcw, SFStore$Expected.Failure);
        this.avfk = new hua(null, this.avfg, this, hsc2, hsc3, SFInventoryConstants$InventoryType.INVENTORY_BANK, null, "Bank");
        this.avfk.aad(this.avfk.aoly);
        hsc2 = this.avfe.aaa(sFGUID3, SFStore$Expected.Failure);
        hsc3 = this.avfe.aaa(net.bpcx, SFStore$Expected.Failure);
        this.avfl = new hua(null, this.avfg, this, hsc2, hsc3, SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION, null, "Bank");
        this.avfl.aad(this.avfl.aoly);
        this.bal(true);
    }

    public void dispose() {
        assert (this.amkw);
        this.avfk.mlq();
        this.avfl.mlq();
        this.avfj.mlq();
        ArrayList arrayList = new ArrayList(this.avfh.values());
        for (htr htr2 : arrayList) {
            if (htr2.mmg()) {
                htr2.mmk();
            }
            htr2.mlq();
        }
        assert (this.avfh.isEmpty());
        this.bal(false);
        assert (this.avff.saz());
        this.amkw = false;
    }

    public final ndi okl() {
        return this.avff;
    }

    public final Collection okm() {
        assert (this.amkw);
        return this.avfi;
    }

    public final void aaa(boolean bl, htr htr2) {
        assert (this.amkw);
        if (bl) {
            if (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT || htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2 || htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3 || htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT4 || htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT5) {
                this.aaa(htr2.aoma, htr2 instanceof hua);
            }
            if (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
                this.aaa(htr2.aoma, htr2 instanceof hua);
            }
            if (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM) {
                this.aaa(htr2.aoma, htr2 instanceof hua);
            }
            if (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER) {
                this.aaa(htr2.aoma, htr2 instanceof hua);
            }
            htr htr3 = this.avfh.put(htr2.aolz.aobr, htr2);
            assert (htr3 == null);
        } else {
            htr htr4 = (htr)this.avfh.remove(htr2.aolz.aobr);
            assert (htr4 == htr2);
        }
        this.avff.say();
    }

    public final htr bko(SFGUID sFGUID) {
        return (htr)this.avfh.get(sFGUID);
    }

    public final htr acr(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.act(sFGUID, sFGUID2);
        if (sFGUID3 == null) {
            return null;
        }
        htr htr2 = (htr)this.avfh.get(sFGUID3);
        if (htr2 == null) {
            return null;
        }
        assert (sFGUID2 == null || htr2.aoly.aobr.equals(sFGUID2));
        assert (htr2.aolz.aobr.equals(sFGUID3));
        return htr2;
    }

    public final hua acs(SFGUID sFGUID, SFGUID sFGUID2) {
        htr htr2 = this.acr(sFGUID, sFGUID2);
        if (htr2 == null) {
            return null;
        }
        return htr2.aolx;
    }

    public final void bkp(SFGUID sFGUID) {
        this.avfr = sFGUID;
    }

    private SFGUID act(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID.equals(this.avfm)) {
            assert (sFGUID2 == null);
            return net.bpcu;
        }
        if (sFGUID.equals(this.avfr)) {
            assert (sFGUID2 == null);
            return this.avfr;
        }
        if (sFGUID2 == null) {
            // empty if block
        }
        return sFGUID2;
    }

    private void aaa(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, boolean bl) {
        htr htr2 = null;
        for (htr htr3 : this.avfh.values()) {
            if (htr3.aoma != sFInventoryConstants$InventoryType || htr3 instanceof hua != bl) continue;
            htr2 = htr3;
            break;
        }
        if (htr2 != null) {
            htr2.mlq();
        }
    }

    private static int dcp(int n) {
        Random random = new Random();
        random.setSeed(System.currentTimeMillis());
        int n2 = random.nextInt(n);
        avfd.brn("" + n2);
        return n2;
    }

    void acu(SFGUID sFGUID, SFGUID sFGUID2) {
        htr htr2 = this.acr(sFGUID, sFGUID2);
        if (htr2 == null) {
            return;
        }
        if (!htr2.mmg()) {
            return;
        }
        htr2.mmn();
        if (htr2.aolz != null && htr2.aolz.aobr != null && htr2.aolz.aobr.getObjectSpaceGUID() == net.bpct.getObjectSpaceGUID()) {
            this.avfn.bjy(htr2.aolz.aobr);
        }
    }

    public final ndi okn() {
        return this.avfw;
    }

    public final hrv oko() {
        assert (this.avfu != null);
        return this.avfu;
    }

    public final hua okp() {
        assert (this.avfu != null);
        return this.avfv;
    }

    public final void aaa(hua hua2, hrv hrv2) {
        assert (hrv2 != null);
        assert (hua2 != null);
        this.avfu = hrv2;
        this.avfv = hua2;
        this.avfw.say();
        this.avfu = null;
    }

    private void bal(boolean bl) {
        this.avfg.btpz.aab(bl, gug.class, this.avfp);
        this.avfg.btpz.aab(bl, gue.class, this.avfq);
    }
}

