// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.EnumMap;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ioc {
    public final SFEnchantmentConstants$EnchantmentType arfq;
    public final int arfr;
    private final SFComponentText arfs;
    private final SFComponentText arft;
    private final EnumMap arfu = new EnumMap(SFEnchantmentConstants$SlotType.class);
    private boolean amkw;
    static final /* synthetic */ boolean arfv;
    final /* synthetic */ SFComponentInventoryEnchantingNew arfw;

    public ioc(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew, SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType, int n, int n2) {
        this.arfw = sFComponentInventoryEnchantingNew;
        this.arfq = sFEnchantmentConstants$EnchantmentType;
        this.arfs = new SFComponentText(sFComponentInventoryEnchantingNew.axfv, null, new SFPoint(n + 8, n2 - 16), SFComponentInventoryEnchantingNew.arbz, sFComponentInventoryEnchantingNew.nde().awwn, SFComponentInventoryEnchantingNew.aab(sFEnchantmentConstants$EnchantmentType).fjh());
        sFComponentInventoryEnchantingNew.aal(this.arfs);
        this.arfs.bew(true);
        this.arft = new SFComponentText(sFComponentInventoryEnchantingNew.axfv, null, new SFPoint(n + SFComponentInventoryEnchantingNew.arbz.W + 15, n2 - 16), new SFSize(180, 16), sFComponentInventoryEnchantingNew.nde().awvu, "");
        sFComponentInventoryEnchantingNew.aal(this.arft);
        this.arft.bew(true);
        n -= 2;
        int n3 = 0;
        int n4 = 0;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getValueByEnchantmentTypeAndSlotType(this.arfq, sFEnchantmentConstants$SlotType);
            iod iod2 = new iod(sFComponentInventoryEnchantingNew, sFEnchantmentConstants$EnchantmentSlotTypes, new SFPoint(n + SFComponentInventoryEnchantingNew.arcb.W / 2, n2));
            this.arfu.put(sFEnchantmentConstants$SlotType, iod2);
            SFSize sFSize = iod2.arfz.ovl();
            n = n3 == 2 ? (n += sFSize.W + SFComponentInventoryEnchantingNew.arcb.W + 13) : (n += sFSize.W + SFComponentInventoryEnchantingNew.arcb.W);
            if (sFSize.H > n4) {
                n4 = sFSize.H;
            }
            ++n3;
        }
        this.arfr = n4;
        this.amkw = true;
    }

    public final void nex() {
        if (!arfv && !this.amkw) {
            throw new AssertionError();
        }
        this.arfs.ous();
        if (this.arft != null) {
            this.arft.ous();
        }
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            iod iod2 = (iod)this.arfu.get((Object)sFEnchantmentConstants$SlotType);
            iod2.nfb();
        }
        this.arfu.clear();
        this.amkw = false;
    }

    public final Collection ney() {
        if (!arfv && !this.amkw) {
            throw new AssertionError();
        }
        return this.arfu.values();
    }

    public final iod aac(SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType) {
        return (iod)this.arfu.get((Object)sFEnchantmentConstants$SlotType);
    }

    public final void aag(aft aft2) {
        Object object;
        if (!arfv && !this.amkw) {
            throw new AssertionError();
        }
        if (this.arft != null) {
            if (aft2 == null) {
                object = nfb.bref;
            } else {
                Object object2 = aft2.getEnchantmentName();
                if (object2 == null) {
                    object2 = "";
                }
                object = new nln((String)object2, aft2.aog());
            }
            this.arft.bdx("- " + object.fjh());
        }
        object = null;
        if (aft2 == null || (object = aft2.aoj()) == null) {
            // empty if block
        }
        if (object == null) {
            object = new azn[this.arfu.values().size()];
        }
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : this.arfu.keySet()) {
            hsb hsb2;
            iod iod2 = (iod)this.arfu.get((Object)sFEnchantmentConstants$SlotType);
            int n = sFEnchantmentConstants$SlotType.ordinal();
            if (object[n] == null) {
                hsb2 = null;
            } else {
                hry hry2 = hry.cxk(object[n].hgw);
                hsb2 = new hsb(hry2, object[n].hgx);
            }
            iod2.aav(hsb2);
        }
    }

    public boolean ndq() {
        for (iod iod2 : this.arfu.values()) {
            hsc hsc2 = this.arfw.aaa(iod2);
            if (hsc2 == null) {
                return false;
            }
            if (SFEnchantmentConstants.aaa(iod2.arfx, hsc2.mjz())) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        return null;
    }

    static {
        arfv = !SFComponentInventoryEnchantingNew.class.desiredAssertionStatus();
    }
}

