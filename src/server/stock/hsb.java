// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hsb
implements Cloneable {
    public static final String ivM = "Default Transition";
    public static final int fsD = 0;
    public static final int fsE = 1;
    private static final double ivN = 0.35;
    private int eJL = 1;
    private double eJM = 0.35;
    private int ivO;
    private int ivP;
    private String Name = "Default Transition";
    private boolean ivQ = true;
    private double eJN;
    private double eJO;
    private boolean eJP = false;
    private boolean eJQ = false;
    private double eJR = 0.0;
    private double eJS = 1.0;
    private static hsb ivR;
    private static hsb ivS;

    public static final hsb buv() {
        if (ivR == null) {
            ivR = new hsb();
        }
        return ivR;
    }

    public static final hsb buw() {
        if (ivS == null) {
            ivS = new hsb();
            ivS.ai(0.05f);
        }
        return ivS;
    }

    public int bux() {
        return this.ivO;
    }

    public void At(int n2) {
        this.ivO = n2;
    }

    public int buy() {
        return this.ivP;
    }

    public void Au(int n2) {
        this.ivP = n2;
    }

    public boolean buz() {
        return this.ivQ;
    }

    public void ly(boolean bl2) {
        this.ivQ = bl2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    protected final Object clone() {
        hsb hsb2 = (hsb)super.clone();
        return hsb2;
    }

    public double axy() {
        return this.eJO;
    }

    public void ak(double d2) {
        this.eJO = d2;
    }

    public double axC() {
        return this.eJS;
    }

    public void am(double d2) {
        this.eJS = d2;
    }

    public double axB() {
        return this.eJR;
    }

    public void al(double d2) {
        this.eJR = d2;
    }

    public double axx() {
        return this.eJN;
    }

    public void aj(double d2) {
        this.eJN = d2;
    }

    public double axw() {
        return this.eJM;
    }

    public void ai(double d2) {
        this.eJM = d2;
    }

    public int axv() {
        return this.eJL;
    }

    public void pB(int n2) {
        this.eJL = n2;
    }

    public boolean axA() {
        return this.eJQ;
    }

    public void gx(boolean bl2) {
        this.eJQ = bl2;
    }

    public boolean axz() {
        return this.eJP;
    }

    public void gw(boolean bl2) {
        this.eJP = bl2;
    }

    public String toString() {
        return "Dur [" + this.eJM + "], Delay[" + this.eJN + ", StartPoint[" + this.eJO + "]";
    }
}

