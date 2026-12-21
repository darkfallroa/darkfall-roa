// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dhp {
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public boolean aaa(njq njq2) {
        String string = (njq2.getName() + ".xml").toLowerCase();
        String string2 = SFDarkfallConfig.bptx + string;
        boolean bl = lqq.bey(string2);
        String string3 = SFDarkfallConfig.bpuv + string;
        boolean bl2 = lqq.bey(string3);
        if (SFDarkfallConfig.sag()) {
            bl2 = true;
        } else if (SFDarkfallConfig.sal()) {
            bl = true;
        }
        if (!bl) {
            nhv.aav(5, "SFSkillTypeChecker", "canCreateSkill(): Client file for " + njq2.getName() + " not found");
            return false;
        }
        if (!bl2) {
            nhv.aav(5, "SFSkillTypeChecker", "canCreateSkill(): Server file for " + njq2.getName() + " not found");
            return false;
        }
        return true;
    }

    public void aab(String string, List list) {
        this.aaa(string, 0.0f, list);
    }

    public void aaa(String string, float f, List list) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (f < 1.0f || f > 100.0f) {
            return;
        }
        if (list == null) {
            return;
        }
        ngx ngx2 = kps.sgl();
        if (ngx2 == null) {
            return;
        }
        this.aaa(ngx2, string.toLowerCase(), f, list);
    }

    public void aaa(njq njq2, float f, List list) {
        assert (njq2 != null);
        assert (f >= 1.0f);
        assert (list != null);
        njq njq3 = (njq)kps.aag(njq2);
        while (njq3 != null) {
            if (this.aaa(njq3)) {
                dni dni2 = new dni();
                dni2.SkillType = njq3.getType();
                dni2.SkillLevel = f;
                list.add(dni2);
            }
            this.aaa(njq3, f, list);
            njq3 = (njq)kps.aah(njq3);
        }
    }

    public void aaa(int n, float f, List list) {
        if (n < 0) {
            return;
        }
        if (f < 1.0f || f > 100.0f) {
            return;
        }
        if (list == null) {
            return;
        }
        njq njq2 = (njq)kps.dxj(n);
        dni dni2 = null;
        if (this.aaa(njq2)) {
            dni2 = new dni();
            dni2.SkillType = n;
            dni2.SkillLevel = f;
            list.add(dni2);
        }
        if (kps.aag(njq2) != null) {
            this.aaa(njq2, f, list);
        }
    }

    private void aaa(ngx ngx2, String string, float f, List list) {
        njq njq2 = (njq)kps.aag(ngx2);
        while (njq2 != null) {
            if (njq2.getName().toLowerCase().indexOf(string) >= 0) {
                this.aaa(njq2.getType(), f, list);
            }
            this.aaa(njq2, string, f, list);
            njq2 = (njq)kps.aah(njq2);
        }
    }
}

