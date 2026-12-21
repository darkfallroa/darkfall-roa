// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fth
extends fsn {
    public static final int aieg = 1;
    public static final int aieh = 2;
    public static final int aiei = 4;
    private float aiej = 0.0f;
    private float aiek = 0.0f;
    private float aiel = 0.0f;
    private int aiem = 0;
    private int aien = 0;
    private int aieo = 0;

    fth() {
        super(2838);
    }

    public void aru(float f) {
        this.aiej = f;
    }

    public float ldz() {
        return this.aiej;
    }

    public void arv(float f) {
        this.aiek = f;
    }

    public float lea() {
        return this.aiek;
    }

    public float leb() {
        return this.aiel;
    }

    public void arw(float f) {
        this.aiel = f;
    }

    public void coy(int n) {
        this.aiem = n;
    }

    public int lec() {
        return this.aiem;
    }

    public void coz(int n) {
        this.aien = n;
    }

    public int led() {
        return this.aien;
    }

    public void cpa(int n) {
        this.aieo = n;
    }

    public int lee() {
        return this.aieo;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" XMove=");
        stringBuilder.append(this.aiej);
        stringBuilder.append(" YMove=");
        stringBuilder.append(this.aiek);
        stringBuilder.append(" MouseZMove=");
        stringBuilder.append(this.aiel);
        stringBuilder.append(" Pressed=");
        stringBuilder.append(this.aiem);
        stringBuilder.append(" Released=");
        stringBuilder.append(this.aien);
        stringBuilder.append(" Clicked=");
        stringBuilder.append(this.aieo);
        return stringBuilder.toString();
    }
}

