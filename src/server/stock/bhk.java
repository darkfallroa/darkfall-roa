// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class bhk {
    private Map csv = kvs.cgz();
    private gwn csw = null;
    private boolean csx = true;
    private static dux Xl = hsj.bvK();

    public bhk(boolean bl2) {
        this.csx = bl2;
        if (this.csx) {
            ags ags2 = new ags();
            ags2.a(this);
            this.csw = ags2;
        } else {
            this.csw = new fmu();
        }
    }

    public gwn Mf() {
        return this.csw;
    }

    public kor dJ(String string) {
        return this.d(string, false);
    }

    public kor d(String string, boolean bl2) {
        if (string == null) {
            return null;
        }
        return this.j(Xl.getType(string), bl2);
    }

    public kor hG(int n2) {
        return this.j(n2, false);
    }

    public kor j(int n2, boolean bl2) {
        if (n2 <= 0) {
            return null;
        }
        String string = Xl.getName(n2);
        if (string == null) {
            return null;
        }
        kor kor2 = (kor)this.csv.get(n2);
        if (kor2 == null) {
            String string2 = this.dK(string);
            kor2 = this.e(string2, bl2);
            if (kor2 == null) {
                return null;
            }
            this.csv.put(n2, kor2);
        }
        return kor2.cdv();
    }

    private kor e(String string, boolean bl2) {
        assert (string != null);
        try {
            return this.csw.m(string.toLowerCase(), bl2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private String dK(String string) {
        if (this.csx) {
            return hip.iiF + string + ".xml";
        }
        return hip.iii + string + ".xml";
    }
}

