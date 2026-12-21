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
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class inf {
    public final SFEnchantmentConstants$EnchantmentType arbl;
    public final int arbm;
    private final SFComponentText arbn;
    private final SFComponentText arbo;
    private final EnumMap arbp = new EnumMap(SFEnchantmentConstants$SlotType.class);
    private boolean amkw;
    static final /* synthetic */ boolean arbq;
    final /* synthetic */ imz arbr;

    public inf(imz imz2, SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType, int n, int n2) {
        this.arbr = imz2;
        this.arbl = sFEnchantmentConstants$EnchantmentType;
        this.arbn = new SFComponentText(imz2.axfv, null, new SFPoint(n, n2), imz.aran, imz2.nde().awwc, imz.aaa(sFEnchantmentConstants$EnchantmentType).fjh());
        imz2.aal(this.arbn);
        if (sFEnchantmentConstants$EnchantmentType == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION) {
            this.arbo = null;
        } else {
            this.arbo = new SFComponentText(imz2.axfv, null, new SFPoint(n, n2 + imz.aran.H), imz.aran, imz2.nde().awwc, "");
            imz2.aal(this.arbo);
        }
        n += imz.aran.W;
        n += imz.arap.W;
        int n3 = 0;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getValueByEnchantmentTypeAndSlotType(this.arbl, sFEnchantmentConstants$SlotType);
            ing ing2 = new ing(imz2, sFEnchantmentConstants$EnchantmentSlotTypes, new SFPoint(n + imz.arap.W / 2, n2));
            this.arbp.put(sFEnchantmentConstants$SlotType, ing2);
            SFSize sFSize = ing2.arbu.ovl();
            n += sFSize.W + imz.arap.W;
            if (sFSize.H <= n3) continue;
            n3 = sFSize.H;
        }
        this.arbm = n3;
        this.amkw = true;
    }

    public final void ndo() {
        if (!arbq && !this.amkw) {
            throw new AssertionError();
        }
        this.arbn.ous();
        if (this.arbo != null) {
            this.arbo.ous();
        }
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            ing ing2 = (ing)this.arbp.get((Object)sFEnchantmentConstants$SlotType);
            ing2.ndt();
        }
        this.arbp.clear();
        this.amkw = false;
    }

    public final Collection ndp() {
        if (!arbq && !this.amkw) {
            throw new AssertionError();
        }
        return this.arbp.values();
    }

    public final void aaf(aft aft2) {
        Object object;
        if (!arbq && !this.amkw) {
            throw new AssertionError();
        }
        if (this.arbo != null) {
            if (aft2 == null) {
                object = nly.bube;
            } else {
                Object object2 = aft2.getEnchantmentName();
                if (object2 == null) {
                    object2 = "";
                }
                object = new nln((String)object2, aft2.aog());
            }
            this.arbo.bdx(object.fjh());
        }
        object = null;
        if (aft2 == null || (object = aft2.aoj()) == null) {
            // empty if block
        }
        if (object == null) {
            object = new azn[this.arbp.values().size()];
        }
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : this.arbp.keySet()) {
            hsb hsb2;
            ing ing2 = (ing)this.arbp.get((Object)sFEnchantmentConstants$SlotType);
            int n = sFEnchantmentConstants$SlotType.ordinal();
            if (object[n] == null) {
                hsb2 = null;
            } else {
                hry hry2 = hry.cxk(object[n].hgw);
                hsb2 = new hsb(hry2, object[n].hgx);
            }
            ing2.aaq(hsb2);
        }
    }

    public boolean ndq() {
        for (ing ing2 : this.arbp.values()) {
            hsc hsc2 = this.arbr.aaa(ing2);
            if (hsc2 == null) {
                return false;
            }
            if (SFEnchantmentConstants.aaa(ing2.arbs, hsc2.mjz())) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        return null;
    }

    static {
        arbq = !imz.class.desiredAssertionStatus();
    }
}

