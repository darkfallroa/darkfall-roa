// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class bfy {
    private SFColorRGBA cpf = SFColorRGBA.BRIGHT_WHITE;
    private float Power = 0.0f;
    private float cpg = 1.0f;

    public bfy() {
    }

    public bfy(bfy bfy2) {
        if (bfy2 != null) {
            this.cpg = bfy2.cpg;
            this.Power = bfy2.Power;
            this.cpf = new SFColorRGBA(bfy2.cpf);
        } else {
            dkh.c(4, this.getClass().getName(), "getMultiplyer() : Value was null!");
            assert (false);
        }
    }

    public SFColorRGBA LA() {
        return this.cpf;
    }

    public void p(SFColorRGBA sFColorRGBA) {
        this.cpf = sFColorRGBA;
    }

    public float getPower() {
        return this.Power;
    }

    public void setPower(float f2) {
        this.Power = f2;
    }

    public float LB() {
        return this.cpg;
    }

    public void ce(float f2) {
        this.cpg = f2;
    }

    public String toString() {
        return "[Power = " + this.Power + ", Color = " + this.cpf + ", Multiplyer = " + this.cpg + "]";
    }
}

