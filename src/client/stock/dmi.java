// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoArmorEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dmi {
    public SFGUID xoa = null;
    public int xob = 0;
    public List xoc = ner.rzj();
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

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
        if (f <= 0.0f) {
            f = 1.0f;
        } else if (f > 2.0f) {
            f = 1.0f;
        }
        return f;
    }

    public String izc() {
        if (this.xob <= 0) {
            return "NULL";
        }
        return ResourceTree.dww(this.xob);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SFArmorInfo: ItemGUID=");
        stringBuffer.append(this.xoa);
        stringBuffer.append(" ResourceType='");
        stringBuffer.append(this.izc());
        stringBuffer.append("'");
        return stringBuffer.toString();
    }
}

