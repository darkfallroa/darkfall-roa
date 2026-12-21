// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public final class SFResourceConstants$MonsterCategories
extends Enum {
    public static final /* enum */ SFResourceConstants$MonsterCategories NONE = new SFResourceConstants$MonsterCategories("NONE", 0);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_1 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_1", 1);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_2 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_2", 2);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_3 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_3", 3);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_4 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_4", 4);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_5 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_5", 5);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_6 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_6", 6);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_7 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_7", 7);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_8 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_8", 8);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_9 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_9", 9);
    public static final /* enum */ SFResourceConstants$MonsterCategories MONSTER_CATEGORY_10 = new SFResourceConstants$MonsterCategories("MONSTER_CATEGORY_10", 10);
    public static final int HIGHSCORE_EXTRA_GOLD_CAP = 1000;
    private static final /* synthetic */ SFResourceConstants$MonsterCategories[] vjg;

    public static SFResourceConstants$MonsterCategories[] values() {
        return (SFResourceConstants$MonsterCategories[])vjg.clone();
    }

    public static SFResourceConstants$MonsterCategories valueOf(String string) {
        return Enum.valueOf(SFResourceConstants$MonsterCategories.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFResourceConstants$MonsterCategories() {
        void var2_-1;
        void var1_-1;
    }

    public static int getMonsterCategoryFromHealth(int n) {
        if (n > 0 && n < 70) {
            return MONSTER_CATEGORY_1.ordinal();
        }
        if (n >= 70 && n < 125) {
            return MONSTER_CATEGORY_2.ordinal();
        }
        if (n >= 125 && n < 200) {
            return MONSTER_CATEGORY_3.ordinal();
        }
        if (n >= 200 && n < 400) {
            return MONSTER_CATEGORY_4.ordinal();
        }
        if (n >= 400 && n < 650) {
            return MONSTER_CATEGORY_5.ordinal();
        }
        if (n >= 650 && n < 1000) {
            return MONSTER_CATEGORY_6.ordinal();
        }
        if (n >= 1000 && n < 2000) {
            return MONSTER_CATEGORY_7.ordinal();
        }
        if (n >= 2000 && n < 4000) {
            return MONSTER_CATEGORY_8.ordinal();
        }
        if (n >= 4000 && n < 10000) {
            return MONSTER_CATEGORY_9.ordinal();
        }
        if (n > 10000 && n < 100000) {
            return MONSTER_CATEGORY_10.ordinal();
        }
        return MONSTER_CATEGORY_1.ordinal();
    }

    public static int getGoldRewardPieces(int n, int n2) {
        int n3;
        int n4 = 1;
        float f = 0.0f;
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        boolean bl = SFGamelogicInfo.sby().aae(ngx2);
        if (bl) {
            f = SFResourceConstants.bry(n);
            n4 = SFResourceConstants$MonsterCategories.getMonsterCategoryFromHealth((int)f);
        } else {
            n3 = 0;
            List list = SFGamelogicInfo.sby().aaa(ngx2, true);
            for (ngx ngx3 : list) {
                n3 += (int)SFResourceConstants.bry(ngx3.getType());
            }
            int n5 = list.size();
            if (n3 != 0) {
                if (n5 > 0) {
                    f = n3 / list.size();
                }
                n4 = SFResourceConstants$MonsterCategories.getMonsterCategoryFromHealth((int)f);
            }
        }
        if (n4 > 0 && n2 > 0) {
            n3 = (int)f / (n4 * 20) * n2;
            if (n3 > 1000) {
                n3 = 1000;
            }
            return n3;
        }
        return 0;
    }

    private static /* synthetic */ SFResourceConstants$MonsterCategories[] igr() {
        return new SFResourceConstants$MonsterCategories[]{NONE, MONSTER_CATEGORY_1, MONSTER_CATEGORY_2, MONSTER_CATEGORY_3, MONSTER_CATEGORY_4, MONSTER_CATEGORY_5, MONSTER_CATEGORY_6, MONSTER_CATEGORY_7, MONSTER_CATEGORY_8, MONSTER_CATEGORY_9, MONSTER_CATEGORY_10};
    }

    static {
        vjg = SFResourceConstants$MonsterCategories.igr();
    }
}

