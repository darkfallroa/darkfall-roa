// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.IPersistable;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyc
extends eex
implements IPersistable {
    public final SFInventoryConstants$InventoryType jlT;
    private glt dJe;
    private String jlU;

    public iyc(bcs bcs2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this(bcs2, sFInventoryConstants$InventoryType, iyc.a(bcs2, sFInventoryConstants$InventoryType));
    }

    private iyc(bcs bcs2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, ipb ipb2) {
        super(bcs2, null, "INVENTORY", ipb2.jba, ipb2.jaZ, false, false, true, true, null);
        this.jlT = sFInventoryConstants$InventoryType;
    }

    public final glt aDk() {
        eis eis2 = this.aBg();
        if (eis2 == null) {
            return this.dJe;
        }
        return eis2.aDk();
    }

    public final String bLM() {
        eis eis2 = this.aBg();
        if (eis2 == null) {
            return this.jlU;
        }
        return eis2.fnQ.Name;
    }

    public final void a(glt glt2, String string) {
        this.dJe = glt2;
        this.jlU = string;
    }

    @Override
    protected eio SZ() {
        ipb ipb2 = iyc.a(this.Ud, this.aBg().fnS);
        SFPoint sFPoint = ipb2.jbb;
        if (sFPoint != null) {
            sFPoint = new SFPoint(sFPoint.X + this.Ud.byg.kcS.W / 2, sFPoint.Y + this.Ud.byg.kcS.H / 2);
        }
        eio eio2 = new eio(this.Ud, null, SFPoint.ZERO, SFSize.llm, new bsp(ipb2.jbc, SFColorRGBA.COLORSHIFT_NEUTRAL), this.aBg(), sFPoint);
        return eio2;
    }

    @Override
    public boolean a(SFPersistence sFPersistence) {
        return super.a(sFPersistence);
    }

    @Override
    protected void aBi() {
        this.dJe = this.aBg().aDk();
        this.jlU = "Unknown";
        super.aBi();
    }

    @Override
    public String toString() {
        return null;
    }

    private static final ipb a(bcs bcs2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType) {
            default: {
                assert (false) : sFInventoryConstants$InventoryType;
                return iyc.a(bcs2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC);
            }
            case INVENTORY_BANK: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_CLAN_VAULT: {
                return new ipb(null, bcs2.bza, bcs2.byg.jZR, null, bcs2.byg.jZQ);
            }
            case INVENTORY_CONTAINER_GENERIC: {
                return new ipb(null, bcs2.byL, bcs2.byg.jZN, null, bcs2.byg.jZM);
            }
            case INVENTORY_LOOT_MONSTER: {
                return new ipb(null, bcs2.bze, bcs2.byg.jZX, null, bcs2.byg.jZW);
            }
            case INVENTORY_LOOT_PLAYER: {
                return new ipb(null, bcs2.bzc, bcs2.byg.jZN, null, bcs2.byg.jZY);
            }
            case INVENTORY_PLAYER_HOUSE_BANK: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: {
                return new ipb(null, bcs2.byW, bcs2.byg.jZT, null, bcs2.byg.jZS);
            }
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: {
                return new ipb(null, bcs2.byW, bcs2.byg.jZT, null, bcs2.byg.jZS);
            }
            case INVENTORY_PLAYER_SHIP_FISH_BOX: {
                return new ipb(null, bcs2.byY, bcs2.byg.jZV, null, bcs2.byg.jZU);
            }
            case INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX: {
                return new ipb(null, bcs2.byU, bcs2.byg.jZP, null, bcs2.byg.jZO);
            }
            case INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX: {
                return new ipb(null, bcs2.byW, bcs2.byg.jZT, null, bcs2.byg.jZS);
            }
            case INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX: {
                return new ipb(null, bcs2.byW, bcs2.byg.jZT, null, bcs2.byg.jZS);
            }
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: {
                return new ipb(null, bcs2.byW, bcs2.byg.jZT, null, bcs2.byg.jZS);
            }
            case INVENTORY_WOODENCRATE: 
        }
        return new ipb(null, bcs2.bzg, bcs2.byg.kab, null, bcs2.byg.kaa);
    }
}

