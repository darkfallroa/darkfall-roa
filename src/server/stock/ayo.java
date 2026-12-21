// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ayo {
    private static dux Xl = hsj.bvK();

    public boolean a(big big2) {
        String string = (big2.getName() + ".xml").toLowerCase();
        String string2 = hip.iii + string;
        boolean bl2 = kqo.qG(string2);
        String string3 = hip.iiF + string;
        boolean bl3 = kqo.qG(string3);
        if (hip.bqz()) {
            bl3 = true;
        } else if (hip.bqD()) {
            bl2 = true;
        }
        if (!bl2) {
            dkh.c(5, "SFSkillTypeChecker", "canCreateSkill(): Client file for " + big2.getName() + " not found");
            return false;
        }
        if (!bl3) {
            dkh.c(5, "SFSkillTypeChecker", "canCreateSkill(): Server file for " + big2.getName() + " not found");
            return false;
        }
        return true;
    }

    public void a(String string, List list) {
        this.a(string, 0.0f, list);
    }

    public void a(String string, float f2, List list) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (f2 < 1.0f || f2 > 100.0f) {
            return;
        }
        if (list == null) {
            return;
        }
        fcv fcv2 = Xl.awh();
        if (fcv2 == null) {
            return;
        }
        this.a(fcv2, string.toLowerCase(), f2, list);
    }

    public void a(big big2, float f2, List list) {
        assert (big2 != null);
        assert (f2 >= 1.0f);
        assert (list != null);
        big big3 = (big)Xl.d(big2);
        while (big3 != null) {
            if (this.a(big3)) {
                amg amg2 = new amg();
                amg2.SkillType = big3.getType();
                amg2.SkillLevel = f2;
                list.add(amg2);
            }
            this.a(big3, f2, list);
            big3 = (big)Xl.e(big3);
        }
    }

    public void a(int n2, float f2, List list) {
        if (n2 < 0) {
            return;
        }
        if (f2 < 1.0f || f2 > 100.0f) {
            return;
        }
        if (list == null) {
            return;
        }
        big big2 = (big)Xl.pi(n2);
        amg amg2 = null;
        if (this.a(big2)) {
            amg2 = new amg();
            amg2.SkillType = n2;
            amg2.SkillLevel = f2;
            list.add(amg2);
        }
        if (Xl.d(big2) != null) {
            this.a(big2, f2, list);
        }
    }

    private void a(fcv fcv2, String string, float f2, List list) {
        big big2 = (big)Xl.d(fcv2);
        while (big2 != null) {
            if (big2.getName().toLowerCase().indexOf(string) >= 0) {
                this.a(big2.getType(), f2, list);
            }
            this.a(big2, string, f2, list);
            big2 = (big)Xl.e(big2);
        }
    }
}

