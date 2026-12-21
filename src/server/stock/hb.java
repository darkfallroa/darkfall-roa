// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class hb
implements Cloneable {
    public static final int lU = 0;
    public static final int lV = 1;
    private int lW;
    private int lX;
    private boolean Looping = true;
    private float lY = 0.0f;
    private boolean lZ;
    private boolean ma = false;
    private String SetName;
    private int mb = 0;
    private float jy = 1.0f;
    private List mc;
    private int[] md;
    private boolean me = false;
    private float mf = 0.0f;
    private boolean mg = false;
    private boolean mh = false;
    private List mi;

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        assert (object instanceof hb) : "Error Other object is " + object.getClass().getSimpleName();
        hb hb2 = (hb)object;
        if (this.Looping != hb2.Looping) {
            return false;
        }
        if (this.lW != hb2.lW) {
            return false;
        }
        if (this.lX != hb2.lX) {
            return false;
        }
        if (this.lY != hb2.lY) {
            return false;
        }
        if (this.lZ != hb2.lZ) {
            return false;
        }
        if (this.ma != hb2.ma) {
            return false;
        }
        if (!this.SetName.equals(hb2.SetName)) {
            return false;
        }
        if (this.mb != hb2.mb) {
            return false;
        }
        if (this.jy != hb2.jy) {
            return false;
        }
        if (this.me != hb2.me) {
            return false;
        }
        return this.mg == hb2.mg;
    }

    public int fk() {
        return this.lW;
    }

    public void ae(int n2) {
        this.lW = n2;
    }

    public String toString() {
        String string = byg.ku(this.lW);
        if (string == null) {
            string = "none";
        }
        string = string.trim();
        int n2 = 50;
        try {
            string = String.format("%1$-" + n2 + "s", string);
        }
        catch (Exception exception) {
            dkh.c(0, this.getClass().getSimpleName(), "toString() " + exception.getMessage());
        }
        String string2 = string + ", ID = " + this.lW + ", PurePartial [" + this.ma + "]";
        return string2;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl2) {
        this.Looping = bl2;
    }

    public boolean isPartial() {
        return this.ma;
    }

    public void t(boolean bl2) {
        this.ma = bl2;
    }

    public float fl() {
        return this.lY;
    }

    public void F(float f2) {
        this.lY = f2;
    }

    public final Object clone() {
        hb hb2 = (hb)super.clone();
        return hb2;
    }

    public int fm() {
        return this.lX;
    }

    public void af(int n2) {
        this.lX = n2;
    }

    public boolean fn() {
        return this.lZ;
    }

    public void u(boolean bl2) {
        this.lZ = bl2;
    }

    public List fo() {
        return this.mc;
    }

    public void e(List list) {
        this.mc = list;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }

    public int fp() {
        return this.mb;
    }

    public void ag(int n2) {
        this.mb = n2;
    }

    public float dP() {
        return this.jy;
    }

    public void B(float f2) {
        this.jy = f2;
    }

    public int[] fq() {
        return this.md;
    }

    public void c(int[] nArray) {
        this.md = nArray;
    }

    public float fr() {
        return this.mf;
    }

    public void G(float f2) {
        this.mf = f2;
    }

    public boolean fs() {
        return this.me;
    }

    public void v(boolean bl2) {
        this.me = bl2;
    }

    public List ft() {
        return this.mi;
    }

    public void a(eyb eyb2) {
        if (this.mi == null) {
            this.mi = kvs.Il(2);
        }
        this.mi.add(eyb2);
    }

    public void f(List list) {
        this.mi = list;
    }

    public boolean fu() {
        return this.mg;
    }

    public void w(boolean bl2) {
        this.mg = bl2;
    }

    public boolean fv() {
        return this.mh;
    }

    public void x(boolean bl2) {
        this.mh = bl2;
    }
}

