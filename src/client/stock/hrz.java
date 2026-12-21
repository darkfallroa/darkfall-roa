// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.util.SFGamelogicInfo;

public class hrz
implements Comparator {
    private int vkv;

    public hrz(int n) {
        this.vkv = n;
    }

    public int aaa(hry hry2, hry hry3) {
        deh deh2 = hry2.cxl(this.vkv);
        deh deh3 = hry3.cxl(this.vkv);
        if (deh2 != null && deh3 != null) {
            dek[] dekArray = deh2.igb();
            dek[] dekArray2 = deh3.igb();
            if (dekArray.length > 0 && dekArray2.length > 0) {
                int n;
                dek dek2 = dekArray[0];
                dek dek3 = dekArray2[0];
                boolean bl = dek2.igg().contains("Mastery");
                boolean bl2 = dek3.igg().contains("Mastery");
                if (bl && !bl2) {
                    return 1;
                }
                if (bl2 && !bl) {
                    return -1;
                }
                int n2 = Float.compare(dek2.SkillLevel, dek3.SkillLevel);
                if (n2 != 0) {
                    return n2;
                }
                dex dex2 = (dex)SFGamelogicInfo.scr().get(deh2.igd());
                dex dex3 = (dex)SFGamelogicInfo.scr().get(deh3.igd());
                if (dex2 != null && dex3 != null && (n = Float.compare(dex2.vkr, dex3.vkr)) != 0) {
                    return n;
                }
            }
        }
        return hry2.miq().aak(hry3.miq());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hry)object, (hry)object2);
    }
}

