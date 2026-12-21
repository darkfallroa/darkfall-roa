// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gca
extends gbt {
    public static final int aise = 1;
    public static final int aisf = 2;
    public static final int aisg = 4;
    public static final int aish = 8;
    public static final int aisi = 16;
    public static final int aisj = 31;
    public static final int aisk = 1;
    public static final int aisl = 2;
    public static final int aism = 3;
    public double pwy = 0.0;
    public int aisn = 0;
    public SFVector3 Position = null;
    public int pxb = 0;
    public int pxc = 0;
    public int haw = 0;
    public int pxd = 0;
    public int pxe = 0;
    public int pxf = 0;
    public int pxg = 0;
    public boolean pxh;
    public float pxi = 1.0f;
    public int jtn = -1;
    public String fjk = null;
    public float jhb = 0.0f;
    public float jhc = 0.0f;
    public float jia = 0.0f;
    public float jib = 0.0f;
    public float jhk = 0.0f;
    public float jhl = 0.0f;
    public boolean pxj;
    public double pxk;
    public cla[] aiso;
    public clj[] aisp;
    public int pxo = -1;
    public int pxn = -1;

    gca() {
        super(26631);
    }

    public gca lgp() {
        gca gca2 = new gca();
        gca2.aal(this.aej());
        gca2.bfa(this.ess());
        gca2.avf(this.kos());
        gca2.nhn = this.nhn;
        gca2.pwy = this.pwy;
        gca2.aisn = this.aisn;
        gca2.Position = this.Position;
        gca2.pxb = this.pxb;
        gca2.pxc = this.pxc;
        gca2.haw = this.haw;
        gca2.pxd = this.pxd;
        gca2.pxe = this.pxe;
        gca2.pxf = this.pxf;
        gca2.pxg = this.pxg;
        gca2.pxh = this.pxh;
        gca2.pxi = this.pxi;
        gca2.jtn = this.jtn;
        gca2.fjk = this.fjk;
        gca2.jhb = this.jhb;
        gca2.jhc = this.jhc;
        gca2.jia = this.jia;
        gca2.jib = this.jib;
        gca2.jhk = this.jhk;
        gca2.jhl = this.jhl;
        gca2.pxj = this.pxj;
        gca2.pxk = this.pxk;
        if (this.aiso != null) {
            gca2.aiso = (cla[])this.aiso.clone();
        }
        if (this.aisp != null) {
            gca2.aisp = (clj[])this.aisp.clone();
        }
        gca2.pxo = this.pxo;
        gca2.pxn = this.pxn;
        return gca2;
    }
}

