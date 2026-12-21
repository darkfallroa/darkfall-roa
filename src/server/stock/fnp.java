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

class fnp {
    public final SFEnchantmentConstants$EnchantmentType EnchantmentType;
    public final int bE;
    private final dck ewo;
    private final dck ewp;
    private final EnumMap ewq = new EnumMap(SFEnchantmentConstants$SlotType.class);
    private boolean bO;
    static final /* synthetic */ boolean s;
    final /* synthetic */ jap eHO;

    public fnp(jap jap2, SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType, int n2, int n3) {
        this.eHO = jap2;
        this.EnchantmentType = sFEnchantmentConstants$EnchantmentType;
        this.ewo = new dck(jap2.fvt, null, new SFPoint(n2 + 8, n3 - 16), jap.NQ(), jap2.cM().kDF, jap.b(sFEnchantmentConstants$EnchantmentType).h());
        jap2.c(this.ewo);
        this.ewp = new dck(jap2.fvt, null, new SFPoint(n2 + jap.NQ().W + 15, n3 - 16), new SFSize(180, 16), jap2.cM().kDF, "");
        jap2.c(this.ewp);
        n2 -= 2;
        int n4 = 0;
        int n5 = 0;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getValueByEnchantmentTypeAndSlotType(this.EnchantmentType, sFEnchantmentConstants$SlotType);
            dvl dvl2 = new dvl(jap2, sFEnchantmentConstants$EnchantmentSlotTypes, new SFPoint(n2 + jap.NR().W / 2, n3));
            this.ewq.put(sFEnchantmentConstants$SlotType, dvl2);
            SFSize sFSize = dvl.a(dvl2).getSize();
            n2 = n4 == 2 ? (n2 += sFSize.W + jap.NR().W + 13) : (n2 += sFSize.W + jap.NR().W);
            if (sFSize.H > n5) {
                n5 = sFSize.H;
            }
            ++n4;
        }
        this.bE = n5;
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
            dvl dvl2 = (dvl)this.ewq.get((Object)sFEnchantmentConstants$SlotType);
            dvl2.dispose();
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
                object = eab.eYi;
            } else {
                Object object2 = bee2.getEnchantmentName();
                if (object2 == null) {
                    object2 = "";
                }
                object = new bhq((String)object2, bee2.Kf());
            }
            this.ewp.D("- " + object.h());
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
            dvl dvl2 = (dvl)this.ewq.get((Object)sFEnchantmentConstants$SlotType);
            int n2 = sFEnchantmentConstants$SlotType.ordinal();
            if (object[n2] == null) {
                hso2 = null;
            } else {
                aur aur2 = aur.gb(object[n2].ResourceType);
                hso2 = new hso(aur2, object[n2].kF);
            }
            dvl2.g(hso2);
        }
    }

    public boolean arA() {
        for (dvl dvl2 : this.ewq.values()) {
            clk clk2 = jap.a(this.eHO, dvl2);
            if (clk2 == null) {
                return false;
            }
            if (hwh.a(dvl2.eHK, clk2.eo())) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        return null;
    }

    static {
        s = !jap.class.desiredAssertionStatus();
    }
}

