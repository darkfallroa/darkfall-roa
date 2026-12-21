// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;

@XStreamAlias(value="ResourceGroup")
public class SFResourceGroup {
    public String Name = null;
    public int[] ResourceTypes = null;
    public boolean NeedsPrefixEnchantmentName = false;
    public boolean NeedsPostfixEnchantmentName = false;
    public String[] ResourceNames = null;
    private static dux ResourceTree = hsj.bvJ();

    public boolean containsResource(int n2) {
        int n3 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, this.ResourceTypes[i2])) continue;
            return true;
        }
        return false;
    }

    public void setValidationFlags() {
        this.setNeedsPrefixEnchantmentName();
        this.setNeedsPostfixEnchantmentName();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceGroup: Name='");
        stringBuilder.append(this.Name);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private void setNeedsPostfixEnchantmentName() {
        int n2 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = hwh.Bg(this.ResourceTypes[i2]);
            int n3 = sFEnchantmentConstants$EnchantmentTypeArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                if (sFEnchantmentConstants$EnchantmentTypeArray[i3] != SFEnchantmentConstants$EnchantmentType.POSTFIX) continue;
                this.NeedsPostfixEnchantmentName = true;
                return;
            }
        }
    }

    private void setNeedsPrefixEnchantmentName() {
        int n2 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = hwh.Bg(this.ResourceTypes[i2]);
            int n3 = sFEnchantmentConstants$EnchantmentTypeArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                if (sFEnchantmentConstants$EnchantmentTypeArray[i3] != SFEnchantmentConstants$EnchantmentType.PREFIX) continue;
                this.NeedsPrefixEnchantmentName = true;
                return;
            }
        }
    }
}

