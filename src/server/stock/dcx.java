// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dcx
extends fwe {
    private SFGUID[] eoA = null;
    private int[] eoB = null;
    private float[] eoC = null;

    public dcx() {
        this.fdI = 529;
    }

    public SFGUID[] aoH() {
        return this.eoA;
    }

    public void f(SFGUID[] sFGUIDArray) {
        this.eoA = sFGUIDArray;
    }

    public int[] aoI() {
        return this.eoB;
    }

    public void q(int[] nArray) {
        this.eoB = nArray;
    }

    public float[] aoJ() {
        return this.eoC;
    }

    public void d(float[] fArray) {
        this.eoC = fArray;
    }
}

