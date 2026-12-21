// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class fni
extends eon {
    public static final int gje = 1;
    public static final int gjf = 2;
    public static final int gjg = 4;
    public static final int gjh = 8;
    private int gji;
    private SFColorRGBA cpf;
    private float Power;
    private float ju;

    fni() {
        super(1032);
    }

    public float dT() {
        return this.ju;
    }

    public void D(float f2) {
        this.ju = f2;
    }

    public float getPower() {
        return this.Power;
    }

    public void setPower(float f2) {
        this.Power = f2;
    }

    public SFColorRGBA LA() {
        return this.cpf;
    }

    public void p(SFColorRGBA sFColorRGBA) {
        this.cpf = sFColorRGBA;
    }

    public int aRm() {
        return this.gji;
    }

    public void tT(int n2) {
        this.gji = n2;
    }
}

