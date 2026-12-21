// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

@XStreamAlias(value="RecipeTransmutation")
public class SFRecipeTransmutation
extends dej {
    public int TargetResourceType = 0;
    public int[] gcx = null;
    public String TargetResourceName = null;
    public String[] TargetResourceNames = null;

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.TargetResourceType);
    }

    public boolean isGemRecipe() {
        return this.gcx != null && this.gcx.length > 0;
    }

    public int getGemTarget(int n) {
        if (!this.isGemRecipe() || n <= 0) {
            return 0;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n2 = sFListItemTree.dxi(n);
        if (n2 <= 0) {
            return 0;
        }
        for (int i = 0; i < this.gcx.length; ++i) {
            if (!sFListItemTree.adz(this.gcx[i], n2)) continue;
            return this.gcx[i];
        }
        return 0;
    }

    public String getGemWeaponTypeNames() {
        StringBuilder stringBuilder = new StringBuilder();
        if (!this.isGemRecipe()) {
            return "";
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (int i = 0; i < this.gcx.length; ++i) {
            int n = sFListItemTree.dxi(this.gcx[i]);
            if (n <= 0) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(sFListItemTree.dxj(n).getNameUtterance().fjh());
        }
        return stringBuilder.toString();
    }

    public static SFRecipeTransmutation getGemRecipe(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            if (!sFRecipeTransmutation.isGemRecipe() || !string.equals(sFRecipeTransmutation.ResourceGroupName)) continue;
            return sFRecipeTransmutation;
        }
        return null;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.isGemRecipe()) {
            for (int i = 0; i < this.gcx.length; ++i) {
                if (this.gcx[i] > 0) continue;
                throw new acf("TargetResourceTypes[" + i + "] is invalid.");
            }
        } else if (this.TargetResourceType <= 0) {
            throw new acf("TargetResourceType is invalid.");
        }
    }
}

