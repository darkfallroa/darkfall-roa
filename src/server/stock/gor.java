// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class gor {
    private String Name = null;
    private int auY = 0;
    private int hwY = 0;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int vp() {
        return this.auY;
    }

    public void dG(int n2) {
        this.auY = n2;
    }

    public int JV() {
        return this.hwY;
    }

    public void wR(int n2) {
        this.hwY = n2;
    }

    public Class bht() {
        return gor.wS(this.auY);
    }

    public static Class wS(int n2) {
        switch (n2) {
            case 1: 
            case 4: 
            case 6: {
                return Integer.TYPE;
            }
            case 2: {
                return Boolean.TYPE;
            }
            case 3: {
                return Double.TYPE;
            }
            case 5: {
                return Float.TYPE;
            }
            case 7: {
                return Long.TYPE;
            }
            case 8: {
                return SFColorRGBA.class;
            }
            case 9: {
                return new SFVector3().getClass();
            }
            case 11: {
                return new SFVector2().getClass();
            }
            case 10: {
                return "".getClass();
            }
        }
        return null;
    }

    public String vr() {
        return lsq.LL(this.auY);
    }

    public String bhu() {
        return lsq.LM(this.hwY);
    }

    public String toString() {
        return "SFField: Name='" + this.Name + "' ValueType='" + this.vr() + "' ConstraintType='" + this.bhu() + "'";
    }
}

