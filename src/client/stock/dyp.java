// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class dyp {
    private String Name = null;
    private int aaoc = 0;
    private int aaog = 0;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int kem() {
        return this.aaoc;
    }

    public void cgk(int n) {
        this.aaoc = n;
    }

    public int keq() {
        return this.aaog;
    }

    public void cgl(int n) {
        this.aaog = n;
    }

    public Class ker() {
        return dyp.cgm(this.aaoc);
    }

    public static Class cgm(int n) {
        switch (n) {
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

    public String keo() {
        return dyq.cgn(this.aaoc);
    }

    public String kes() {
        return dyq.cgo(this.aaog);
    }

    public String toString() {
        return "SFField: Name='" + this.Name + "' ValueType='" + this.keo() + "' ConstraintType='" + this.kes() + "'";
    }
}

