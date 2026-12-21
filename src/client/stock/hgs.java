// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgs
extends hge {
    public static final int aksf = 1;
    public static final int aksg = 2;
    public static final int aksh = 4;
    public static final int aksi = 8;
    public static final int aksj = 16;
    public static final int aksk = 32;
    private int aksl;
    private float aksm;
    private SFGUID aksn;
    private boolean akso;
    private boolean aksp;
    private String aksq;
    private String qno;
    private String XMLFileName;
    private String aksr;
    private String akss;
    private String akst;
    private boolean aksu;
    private float Scale = 1.0f;
    private boolean aksv;
    private boolean aksw = false;
    private boolean aksx = false;
    private int aksy = 0;
    private lqo aksz = null;

    hgs() {
        super(4107);
    }

    public int ltm() {
        return this.aksl;
    }

    public void cvv(int n) {
        this.aksl = n;
    }

    public float ltn() {
        return this.aksm;
    }

    public void ass(float f) {
        this.aksm = f;
    }

    @Override
    public SFGUID bsf() {
        return this.aksn;
    }

    public void bju(SFGUID sFGUID) {
        this.aksn = sFGUID;
    }

    public boolean lto() {
        return this.akso;
    }

    public void azw(boolean bl) {
        this.akso = bl;
    }

    public boolean ltp() {
        return this.aksp;
    }

    public void azx(boolean bl) {
        this.aksp = bl;
    }

    public String ltq() {
        return this.aksq;
    }

    public void axe(String string) {
        this.aksq = string;
    }

    public String kfe() {
        return this.qno;
    }

    public void ata(String string) {
        this.qno = string;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }

    public String ltr() {
        return this.aksr;
    }

    public void axf(String string) {
        this.aksr = string;
    }

    public String lts() {
        return this.akss;
    }

    public void axg(String string) {
        this.akss = string;
    }

    public String ltt() {
        return this.akst;
    }

    public void axh(String string) {
        this.akst = string;
    }

    public boolean ltu() {
        return this.aksu;
    }

    public void azy(boolean bl) {
        this.aksu = bl;
    }

    public lqo ltv() {
        return this.aksz;
    }

    public void aae(lqo lqo2) {
        this.aksz = lqo2;
    }

    public boolean ltw() {
        return this.aksx;
    }

    public void azz(boolean bl) {
        this.aksx = bl;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public boolean ltx() {
        return this.aksv;
    }

    public void baa(boolean bl) {
        this.aksv = bl;
    }

    public boolean lty() {
        return this.aksw;
    }

    public void bab(boolean bl) {
        this.aksw = bl;
    }
}

