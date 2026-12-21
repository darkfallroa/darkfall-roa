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
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;

public class cxx {
    public final dix[] egt;
    private static dux ResourceTree = hsj.bvJ();

    public cxx(int n2) {
        this.egt = new dix[n2];
    }

    public boolean alF() {
        int n2 = this.egt.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.egt[i2].esB == null) continue;
            return true;
        }
        return false;
    }

    public int alG() {
        switch (this.egt[0].esz.sa) {
            case PREFIX_RARE_INGREDIENT: {
                return 1600;
            }
            case POSTFIX_RARE_INGREDIENT: {
                return 1584;
            }
        }
        return -1;
    }

    public SFRecipeEnchantment mP(int n2) {
        assert (n2 > 0);
        int n3 = this.egt.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.egt[i2].esB != null) continue;
            return null;
        }
        Iterator iterator = hsj.bvP().values().iterator();
        return (SFRecipeEnchantment)this.a(n2, iterator);
    }

    public SFRecipeTransmutation mQ(int n2) {
        assert (n2 > 0);
        int n3 = this.egt.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.egt[i2].esB != null) continue;
            return null;
        }
        Iterator iterator = hsj.bvQ().values().iterator();
        return (SFRecipeTransmutation)this.a(n2, iterator);
    }

    public float alH() {
        float f2 = 0.0f;
        int n2 = this.egt.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            f2 += this.egt[i2].aqj();
        }
        return f2 * 5.0f;
    }

    public ba eo(float f2) {
        int n2 = this.egt.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.egt[i2] == null) {
                return null;
            }
            ba ba2 = this.egt[i2].eS(f2);
            if (ba2.bF) continue;
            return ba2;
        }
        return new ba(true);
    }

    private boolean d(int n2, List list) {
        assert (n2 > 0);
        assert (list != null);
        if (list.isEmpty()) {
            return false;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, (Integer)list.get(i2))) continue;
            return true;
        }
        return false;
    }

    private int a(int n2, kop kop2) {
        assert (n2 > 0);
        assert (kop2 != null);
        int n3 = kop2.Ingredients.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, kop2.Ingredients[i2].ResourceType)) continue;
            return kop2.Ingredients[i2].ResourceType;
        }
        return 0;
    }

    private kop a(int n2, Iterator iterator) {
        assert (n2 > 0);
        assert (iterator != null);
        int[] nArray = new int[]{this.egt[1].esB.br(), this.egt[2].esB.br(), this.egt[3].esB.br()};
        Arrays.sort(nArray);
        ArrayList arrayList = kvs.Il(3);
        while (iterator.hasNext()) {
            kop kop2 = (kop)iterator.next();
            SFResourceGroup sFResourceGroup = lji.rJ(kop2.ResourceGroupName);
            if (sFResourceGroup == null || !sFResourceGroup.containsResource(n2) || kop2.RareIngredient.ResourceType != this.egt[0].esB.br()) continue;
            arrayList.clear();
            boolean bl2 = true;
            int n3 = nArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.d(nArray[i2], arrayList)) {
                    bl2 = false;
                    break;
                }
                int n4 = this.a(nArray[i2], kop2);
                if (n4 == 0) {
                    bl2 = false;
                    break;
                }
                arrayList.add(n4);
            }
            if (!bl2) continue;
            return kop2;
        }
        return null;
    }
}

