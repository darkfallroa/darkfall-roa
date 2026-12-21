// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import java.util.List;

public enum SFResourceConstants$MonsterCategories {
    NONE,
    MONSTER_CATEGORY_1,
    MONSTER_CATEGORY_2,
    MONSTER_CATEGORY_3,
    MONSTER_CATEGORY_4,
    MONSTER_CATEGORY_5,
    MONSTER_CATEGORY_6,
    MONSTER_CATEGORY_7,
    MONSTER_CATEGORY_8,
    MONSTER_CATEGORY_9,
    MONSTER_CATEGORY_10;


    public static int getMonsterCategoryFromHealth(int n2) {
        if (n2 > 0 && n2 < 70) {
            return MONSTER_CATEGORY_1.ordinal();
        }
        if (n2 >= 70 && n2 < 125) {
            return MONSTER_CATEGORY_2.ordinal();
        }
        if (n2 >= 125 && n2 < 200) {
            return MONSTER_CATEGORY_3.ordinal();
        }
        if (n2 >= 200 && n2 < 400) {
            return MONSTER_CATEGORY_4.ordinal();
        }
        if (n2 >= 400 && n2 < 650) {
            return MONSTER_CATEGORY_5.ordinal();
        }
        if (n2 >= 650 && n2 < 1000) {
            return MONSTER_CATEGORY_6.ordinal();
        }
        if (n2 >= 1000 && n2 < 2000) {
            return MONSTER_CATEGORY_7.ordinal();
        }
        if (n2 >= 2000 && n2 < 4000) {
            return MONSTER_CATEGORY_8.ordinal();
        }
        if (n2 >= 4000 && n2 < 10000) {
            return MONSTER_CATEGORY_9.ordinal();
        }
        if (n2 > 10000 && n2 < 100000) {
            return MONSTER_CATEGORY_10.ordinal();
        }
        return MONSTER_CATEGORY_1.ordinal();
    }

    public static int getGoldRewardPieces(int n2, int n3) {
        int n4 = 1;
        float f2 = 0.0f;
        fcv fcv2 = hsj.bvJ().pi(n2);
        boolean bl2 = hsj.bvJ().b(fcv2);
        if (bl2) {
            f2 = lft.Js(n2);
            n4 = SFResourceConstants$MonsterCategories.getMonsterCategoryFromHealth((int)f2);
        } else {
            int n5 = 0;
            List list = hsj.bvJ().a(fcv2, true);
            for (fcv fcv3 : list) {
                n5 += (int)lft.Js(fcv3.getType());
            }
            int n6 = list.size();
            if (n5 != 0) {
                if (n6 > 0) {
                    f2 = n5 / list.size();
                }
                n4 = SFResourceConstants$MonsterCategories.getMonsterCategoryFromHealth((int)f2);
            }
        }
        if (n4 > 0 && n3 > 0) {
            return (int)f2 / (n4 * 20) * n3;
        }
        return 0;
    }
}

