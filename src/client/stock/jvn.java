// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.util.IPersistable;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jvn
extends jux
implements IPersistable {
    public final SFInventoryConstants$InventoryType avzl;
    private huf aoeo;
    private String avzm;

    public jvn(SFGuiDarkfall sFGuiDarkfall, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this(sFGuiDarkfall, sFInventoryConstants$InventoryType, jvn.aaa(sFGuiDarkfall, sFInventoryConstants$InventoryType));
    }

    private jvn(SFGuiDarkfall sFGuiDarkfall, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, jvp jvp2) {
        super(sFGuiDarkfall, null, "INVENTORY", jvp2.avzr, jvp2.avzq, false, false, true, sFInventoryConstants$InventoryType != SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC, null, jvn.aag(sFInventoryConstants$InventoryType));
        this.avzl = sFInventoryConstants$InventoryType;
    }

    private boolean whd() {
        htr htr2 = this.ndc();
        return htr2 != null && htr2.aoly != null && htr2.aoly.mkb() == SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG && htr2.aoly.mke();
    }

    @Override
    protected boolean whc() {
        if (this.avzl == SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC) {
            return this.whd();
        }
        return super.whc();
    }

    @Override
    protected boolean wgz() {
        return true;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (bl && this.mfm() && !this.amlx.mgd() && this.whd() && !this.mfl().mpc()) {
            this.mfl().aan(true, true);
        }
    }

    @Override
    protected void mfi() {
        if (this.avzl == SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC) {
            if (this.mfm() && !this.amlx.mgd()) {
                boolean bl;
                boolean bl2 = bl = this.whd() && this.mfl().mpc();
                if (!bl) {
                    this.bay(false);
                }
            }
            return;
        }
        super.mfi();
    }

    public final huf orz() {
        htr htr2 = this.ndc();
        if (htr2 == null) {
            return this.aoeo;
        }
        return htr2.mlr();
    }

    public final String osa() {
        htr htr2 = this.ndc();
        if (htr2 == null) {
            return this.avzm;
        }
        return htr2.aolx.aonf;
    }

    public final void aaa(huf huf2, String string) {
        this.aoeo = huf2;
        this.avzm = string;
    }

    @Override
    protected SFComponentInventory oru() {
        jvp jvp2 = jvn.aaa(this.amlx, this.ndc().aoma);
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = this.ndc().aoma;
        lbb lbb2 = new lbb(jvp2.avzt, SFColorRGBA.COLORSHIFT_NEUTRAL);
        if (jvn.aag(sFInventoryConstants$InventoryType)) {
            return new kkp(this.amlx, null, SFPoint.ZERO, SFSize.btwg, lbb2, this.ndc(), jvp2.avzs, null);
        }
        if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
            return new qyk(this.amlx, null, SFPoint.ZERO, SFSize.btwg, lbb2, this.ndc(), jvp2.avzs);
        }
        return new SFComponentInventory(this.amlx, null, SFPoint.ZERO, SFSize.btwg, lbb2, this.ndc(), jvp2.avzs);
    }

    @Override
    public boolean aac(SFPersistence sFPersistence) {
        return super.aac(sFPersistence);
    }

    @Override
    protected void orv() {
        this.aoeo = this.ndc().mlr();
        this.avzm = "Unknown";
        if (jvn.aag(this.avzl) && this.ndc().aolx != null) {
            this.avzm = this.ndc().aolx.aonf;
        }
        super.orv();
    }

    @Override
    public String toString() {
        return null;
    }

    private static boolean aag(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        return sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT4 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT5;
    }

    private static final jvp aaa(SFGuiDarkfall sFGuiDarkfall, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType) {
            default: {
                assert (false) : sFInventoryConstants$InventoryType;
                return jvn.aaa(sFGuiDarkfall, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC);
            }
            case INVENTORY_BANK: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amol, SFComponentInventory$PercentBarType.QUANTITY, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_BANK_EXTENSION: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amol, SFComponentInventory$PercentBarType.QUANTITY, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_CLAN_VAULT: 
            case INVENTORY_CLAN_VAULT2: 
            case INVENTORY_CLAN_VAULT3: 
            case INVENTORY_CLAN_VAULT4: 
            case INVENTORY_CLAN_VAULT5: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amol, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amok);
            }
            case INVENTORY_CONTAINER_GENERIC: {
                return new jvp(null, sFGuiDarkfall.anoz, sFGuiDarkfall.annr.amoh, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amog);
            }
            case INVENTORY_LOOT_MONSTER: {
                return new jvp(null, sFGuiDarkfall.anqi, sFGuiDarkfall.annr.amor, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoq);
            }
            case INVENTORY_LOOT_PLAYER: {
                return new jvp(null, sFGuiDarkfall.anqg, sFGuiDarkfall.annr.amor, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoq);
            }
            case INVENTORY_LOOT_DROPPED_ITEM: {
                return new jvp(null, sFGuiDarkfall.anoz, sFGuiDarkfall.annr.amoh, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amog);
            }
            case INVENTORY_PLAYER_HOUSE_BANK: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anqa, sFGuiDarkfall.annr.amon, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amom);
            }
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anqa, sFGuiDarkfall.annr.amon, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amom);
            }
            case INVENTORY_PLAYER_SHIP_FISH_BOX: {
                return new jvp(null, sFGuiDarkfall.anqc, sFGuiDarkfall.annr.amop, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoo);
            }
            case INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anpy, sFGuiDarkfall.annr.amoj, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amoi);
            }
            case INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anqa, sFGuiDarkfall.annr.amon, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amom);
            }
            case INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anqa, sFGuiDarkfall.annr.amon, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amom);
            }
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: {
                return new jvp(null, sFGuiDarkfall.anqa, sFGuiDarkfall.annr.amon, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amom);
            }
            case INVENTORY_WOODENCRATE: 
        }
        return new jvp(null, sFGuiDarkfall.anqk, sFGuiDarkfall.annr.amov, SFComponentInventory$PercentBarType.NONE, sFGuiDarkfall.annr.amou);
    }
}

