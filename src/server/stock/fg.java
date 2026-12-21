// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fg
extends kze {
    public static final int ij = 1;
    public static final int ik = 2;
    public static final int il = 4;
    private float im = 0.0f;
    private float in = 0.0f;
    private float io = 0.0f;
    private int ip = 0;
    private int iq = 0;
    private int ir = 0;

    fg() {
        super(2838);
    }

    public void y(float f2) {
        this.im = f2;
    }

    public float dr() {
        return this.im;
    }

    public void z(float f2) {
        this.in = f2;
    }

    public float ds() {
        return this.in;
    }

    public float dt() {
        return this.io;
    }

    public void A(float f2) {
        this.io = f2;
    }

    public void O(int n2) {
        this.ip = n2;
    }

    public int du() {
        return this.ip;
    }

    public void P(int n2) {
        this.iq = n2;
    }

    public int dv() {
        return this.iq;
    }

    public void Q(int n2) {
        this.ir = n2;
    }

    public int dw() {
        return this.ir;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" XMove=");
        stringBuilder.append(this.im);
        stringBuilder.append(" YMove=");
        stringBuilder.append(this.in);
        stringBuilder.append(" MouseZMove=");
        stringBuilder.append(this.io);
        stringBuilder.append(" Pressed=");
        stringBuilder.append(this.ip);
        stringBuilder.append(" Released=");
        stringBuilder.append(this.iq);
        stringBuilder.append(" Clicked=");
        stringBuilder.append(this.ir);
        return stringBuilder.toString();
    }
}

