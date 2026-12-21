// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nnn
implements Cloneable {
    public static final String bvbw = "Default Transition";
    public static final int bvbx = 0;
    public static final int bvby = 1;
    private static final double bvbz = 0.35;
    private int bvca = 1;
    private double bvcb = 0.35;
    private int bvcc;
    private int bvcd;
    private String Name = "Default Transition";
    private boolean bvce = true;
    private double bvcf;
    private double bvcg;
    private boolean bvch = false;
    private boolean bvci = false;
    private double bvcj = 0.0;
    private double bvck = 1.0;
    private static nnn bvcl;
    private static nnn bvcm;

    public static final nnn spk() {
        if (bvcl == null) {
            bvcl = new nnn();
        }
        return bvcl;
    }

    public static final nnn spl() {
        if (bvcm == null) {
            bvcm = new nnn();
            bvcm.ajj(0.05f);
        }
        return bvcm;
    }

    public int spm() {
        return this.bvcc;
    }

    public void dzo(int n) {
        this.bvcc = n;
    }

    public int spn() {
        return this.bvcd;
    }

    public void dzp(int n) {
        this.bvcd = n;
    }

    public boolean spo() {
        return this.bvce;
    }

    public void bpy(boolean bl) {
        this.bvce = bl;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    protected final Object clone() {
        nnn nnn2 = (nnn)super.clone();
        return nnn2;
    }

    public double spp() {
        return this.bvcg;
    }

    public void ajf(double d) {
        this.bvcg = d;
    }

    public double spq() {
        return this.bvck;
    }

    public void ajg(double d) {
        this.bvck = d;
    }

    public double spr() {
        return this.bvcj;
    }

    public void ajh(double d) {
        this.bvcj = d;
    }

    public double sps() {
        return this.bvcf;
    }

    public void aji(double d) {
        this.bvcf = d;
    }

    public double spt() {
        return this.bvcb;
    }

    public void ajj(double d) {
        this.bvcb = d;
    }

    public int spu() {
        return this.bvca;
    }

    public void dzq(int n) {
        this.bvca = n;
    }

    public boolean spv() {
        return this.bvci;
    }

    public void bpz(boolean bl) {
        this.bvci = bl;
    }

    public boolean spw() {
        return this.bvch;
    }

    public void bqa(boolean bl) {
        this.bvch = bl;
    }

    public String toString() {
        return "Dur [" + this.bvcb + "], Delay[" + this.bvcf + ", StartPoint[" + this.bvcg + "]";
    }
}

