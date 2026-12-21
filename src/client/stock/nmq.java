// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmq {
    protected int buel = 0;
    protected String buem = "Animation";
    protected float buen = 0.0f;
    protected float bueo = 0.0f;
    protected boolean aits = false;
    protected float buep = 0.0f;

    public nmq() {
    }

    public nmq(int n, float f, float f2, boolean bl) {
        this.buel = n;
        this.buen = f;
        this.bueo = f2;
        this.aits = bl;
    }

    public int sms() {
        return this.buel;
    }

    public void dyq(int n) {
        this.buel = n;
    }

    public String smt() {
        return this.buem;
    }

    public void btl(String string) {
        this.buem = string;
    }

    public float smu() {
        return this.buen;
    }

    public void ayl(float f) {
        this.buen = f;
    }

    public float smv() {
        return this.bueo;
    }

    public void aym(float f) {
        this.bueo = f;
    }

    public boolean lhl() {
        return this.aits;
    }

    public void axr(boolean bl) {
        this.aits = bl;
    }

    public float smw() {
        return this.buep;
    }

    public void ayn(float f) {
        this.buep = f;
    }

    public nmq smx() {
        nmq nmq2 = new nmq();
        nmq2.dyq(this.buel);
        nmq2.btl(this.buem);
        nmq2.ayl(this.buen);
        nmq2.aym(this.bueo);
        nmq2.axr(this.aits);
        nmq2.ayn(this.buep);
        return nmq2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnimationName=");
        stringBuilder.append(this.buem);
        stringBuilder.append(" StartValue=");
        stringBuilder.append(this.buen);
        stringBuilder.append(" StartEnd=");
        stringBuilder.append(this.bueo);
        return stringBuilder.toString();
    }
}

