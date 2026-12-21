// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.EnumMap;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class dmt {
    public final SFEnchantmentConstants$EnchantmentType EnchantmentType;
    public final int bE;
    private final dck ewo;
    private final dck ewp;
    private final EnumMap ewq = new EnumMap(SFEnchantmentConstants$SlotType.class);
    private boolean bO;
    static final /* synthetic */ boolean s;
    final /* synthetic */ bis ewr;

    public dmt(bis bis2, SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType, int n2, int n3) {
        this.ewr = bis2;
        this.EnchantmentType = sFEnchantmentConstants$EnchantmentType;
        this.ewo = new dck(bis2.fvt, null, new SFPoint(n2, n3), bis.NQ(), bis2.cM().kDJ, bis.b(sFEnchantmentConstants$EnchantmentType).h());
        bis2.c(this.ewo);
        if (sFEnchantmentConstants$EnchantmentType == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION) {
            this.ewp = null;
        } else {
            this.ewp = new dck(bis2.fvt, null, new SFPoint(n2, n3 + bis.NQ().H), bis.NQ(), bis2.cM().kDJ, "");
            bis2.c(this.ewp);
        }
        n2 += bis.NQ().W;
        n2 += bis.NR().W;
        int n4 = 0;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getValueByEnchantmentTypeAndSlotType(this.EnchantmentType, sFEnchantmentConstants$SlotType);
            fwg fwg2 = new fwg(bis2, sFEnchantmentConstants$EnchantmentSlotTypes, new SFPoint(n2 + bis.NR().W / 2, n3));
            this.ewq.put(sFEnchantmentConstants$SlotType, fwg2);
            SFSize sFSize = fwg.b(fwg2).getSize();
            n2 += sFSize.W + bis.NR().W;
            if (sFSize.H <= n4) continue;
            n4 = sFSize.H;
        }
        this.bE = n4;
        this.bO = true;
    }

    public final void dispose() {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        this.ewo.remove();
        if (this.ewp != null) {
            this.ewp.remove();
        }
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            fwg fwg2 = (fwg)this.ewq.get((Object)sFEnchantmentConstants$SlotType);
            fwg2.dispose();
        }
        this.ewq.clear();
        this.bO = false;
    }

    public final Collection arz() {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        return this.ewq.values();
    }

    public final void b(bee bee2) {
        Object object;
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (this.ewp != null) {
            if (bee2 == null) {
                object = lns.loC;
            } else {
                Object object2 = bee2.getEnchantmentName();
                if (object2 == null) {
                    object2 = "";
                }
                object = new bhq((String)object2, bee2.Kf());
            }
            this.ewp.D(object.h());
        }
        object = null;
        if (bee2 == null || (object = bee2.Ki()) == null) {
            // empty if block
        }
        if (object == null) {
            object = new gg[this.ewq.values().size()];
        }
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : this.ewq.keySet()) {
            hso hso2;
            fwg fwg2 = (fwg)this.ewq.get((Object)sFEnchantmentConstants$SlotType);
            int n2 = sFEnchantmentConstants$SlotType.ordinal();
            if (object[n2] == null) {
                hso2 = null;
            } else {
                aur aur2 = aur.gb(object[n2].ResourceType);
                hso2 = new hso(aur2, object[n2].kF);
            }
            fwg2.g(hso2);
        }
    }

    public boolean arA() {
        for (fwg fwg2 : this.ewq.values()) {
            clk clk2 = bis.a(this.ewr, fwg2);
            if (clk2 == null) {
                return false;
            }
            if (hwh.a(fwg2.eHK, clk2.eo())) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        return null;
    }

    static {
        s = !bis.class.desiredAssertionStatus();
    }
}

