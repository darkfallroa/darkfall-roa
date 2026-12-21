// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoArmorEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dmh {
    public SFGUID xoa = null;
    public int xob = 0;
    public List xoc = ner.rzj();
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void aae(aft aft2) {
        if (!SFAttributeTypes.aah(aft2)) {
            nhv.aav(5, "SFArmorInfo", "addDamageMultiplier() attribute is not of type MAGNITUDE_MULTIPLIER");
            return;
        }
        this.xoc.add(aft2);
    }

    public dmi izb() {
        dmi dmi2 = new dmi();
        dmi2.xoa = this.xoa;
        dmi2.xob = this.xob;
        dmi2.xoc = this.xoc;
        return dmi2;
    }

    public String izc() {
        if (this.xob <= 0) {
            return "NULL";
        }
        return ResourceTree.dww(this.xob);
    }

    public float afd(int n, int n2) {
        float f = 0.0f;
        for (aft aft2 : this.xoc) {
            float f2;
            if (aft2.getType() != n) continue;
            SFEnchantmentInfoArmorEffect sFEnchantmentInfoArmorEffect = (SFEnchantmentInfoArmorEffect)aft2.getEnchantmentInfo();
            int n3 = sFEnchantmentInfoArmorEffect.SkillType;
            if (!SFGamelogicInfo.sbz().adz(n2, n3) || !((f2 = aft2.aog()) > f)) continue;
            f = f2;
        }
        return f;
    }

    public void reset() {
        this.xoa = null;
        this.xob = -1;
        this.xoc.clear();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFArmorInfo: itemGUID=");
        stringBuilder.append(this.xoa);
        stringBuilder.append(" ResourceType=");
        stringBuilder.append(this.izc());
        return stringBuilder.toString();
    }
}

