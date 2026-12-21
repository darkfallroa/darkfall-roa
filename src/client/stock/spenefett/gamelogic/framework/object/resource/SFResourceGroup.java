// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

@XStreamAlias(value="ResourceGroup")
public class SFResourceGroup {
    public String Name = null;
    public int[] ResourceTypes = null;
    public boolean NeedsPrefixEnchantmentName = false;
    public boolean NeedsPostfixEnchantmentName = false;
    public String[] ResourceNames = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public boolean containsResource(int n) {
        int n2 = this.ResourceTypes.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, this.ResourceTypes[i])) continue;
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
        int n = this.ResourceTypes.length;
        for (int i = 0; i < n; ++i) {
            SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = SFEnchantmentConstants.aol(this.ResourceTypes[i]);
            int n2 = sFEnchantmentConstants$EnchantmentTypeArray.length;
            for (int j = 0; j < n2; ++j) {
                if (sFEnchantmentConstants$EnchantmentTypeArray[j] != SFEnchantmentConstants$EnchantmentType.POSTFIX) continue;
                this.NeedsPostfixEnchantmentName = true;
                return;
            }
        }
    }

    private void setNeedsPrefixEnchantmentName() {
        int n = this.ResourceTypes.length;
        for (int i = 0; i < n; ++i) {
            SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = SFEnchantmentConstants.aol(this.ResourceTypes[i]);
            int n2 = sFEnchantmentConstants$EnchantmentTypeArray.length;
            for (int j = 0; j < n2; ++j) {
                if (sFEnchantmentConstants$EnchantmentTypeArray[j] != SFEnchantmentConstants$EnchantmentType.PREFIX) continue;
                this.NeedsPrefixEnchantmentName = true;
                return;
            }
        }
    }
}

