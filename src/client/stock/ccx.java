// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ccx {
    public final ccw[] ohu;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public ccx(int n) {
        this.ohu = new ccw[n];
    }

    public boolean fma() {
        int n = this.ohu.length;
        for (int i = 0; i < n; ++i) {
            if (this.ohu[i].ohr == null) continue;
            return true;
        }
        return false;
    }

    public int fmb() {
        switch (this.ohu[0].ohp.hha) {
            case PREFIX_RARE_INGREDIENT: {
                return 1600;
            }
            case POSTFIX_RARE_INGREDIENT: {
                return 1584;
            }
        }
        return -1;
    }

    public SFRecipeEnchantment bbm(int n) {
        assert (n > 0);
        int n2 = this.ohu.length;
        for (int i = 0; i < n2; ++i) {
            if (this.ohu[i].ohr != null) continue;
            return null;
        }
        Iterator iterator = SFGamelogicInfo.scd().values().iterator();
        return (SFRecipeEnchantment)this.aaa(n, iterator);
    }

    public SFRecipeTransmutation bbn(int n) {
        assert (n > 0);
        int n2 = this.ohu.length;
        for (int i = 0; i < n2; ++i) {
            if (this.ohu[i].ohr != null) continue;
            return null;
        }
        if (!SFResourceConstants.bri(n)) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            if (!sFRecipeTransmutation.isGemRecipe()) continue;
            arrayList.add(sFRecipeTransmutation);
        }
        return (SFRecipeTransmutation)this.aaa(n, arrayList.iterator());
    }

    public float fmc() {
        float f = 0.0f;
        int n = this.ohu.length;
        for (int i = 1; i < n; ++i) {
            f += this.ohu[i].flz();
        }
        return f * 5.0f;
    }

    public ayz ahh(float f) {
        int n = this.ohu.length;
        for (int i = 0; i < n; ++i) {
            if (this.ohu[i] == null) {
                return null;
            }
            ayz ayz2 = this.ohu[i].ahg(f);
            if (ayz2.hez) continue;
            return ayz2;
        }
        return new ayz(true);
    }

    private boolean aag(int n, List list) {
        assert (n > 0);
        assert (list != null);
        if (list.isEmpty()) {
            return false;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, (Integer)list.get(i))) continue;
            return true;
        }
        return false;
    }

    private int aaa(int n, dej dej2) {
        assert (n > 0);
        assert (dej2 != null);
        int n2 = dej2.Ingredients.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, dej2.Ingredients[i].ResourceType)) continue;
            return dej2.Ingredients[i].ResourceType;
        }
        return 0;
    }

    private dej aaa(int n, Iterator iterator) {
        assert (n > 0);
        assert (iterator != null);
        int[] nArray = new int[]{this.ohu[1].ohr.getResourceType(), this.ohu[2].ohr.getResourceType(), this.ohu[3].ohr.getResourceType()};
        Arrays.sort(nArray);
        ArrayList arrayList = ner.dwb(3);
        while (iterator.hasNext()) {
            dej dej2 = (dej)iterator.next();
            SFResourceGroup sFResourceGroup = dho.arc(dej2.ResourceGroupName);
            if (sFResourceGroup == null || !SFResourceConstants.bri(n) && !sFResourceGroup.containsResource(n) || dej2.RareIngredient.ResourceType != this.ohu[0].ohr.getResourceType()) continue;
            arrayList.clear();
            boolean bl = true;
            int n2 = nArray.length;
            for (int i = 0; i < n2; ++i) {
                if (this.aag(nArray[i], arrayList)) {
                    bl = false;
                    break;
                }
                int n3 = this.aaa(nArray[i], dej2);
                if (n3 == 0) {
                    bl = false;
                    break;
                }
                arrayList.add(n3);
            }
            if (!bl) continue;
            return dej2;
        }
        return null;
    }
}

