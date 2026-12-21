// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kgf
extends kyv {
    private String ayah;
    private String agrx = "";
    private boolean clrw = false;
    private boolean clrx = false;

    public kgf(kge kge2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, String string3, kdv kdv2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, kwy2, string2, string3, kdv2);
        this.ayah = string2;
    }

    public String pep() {
        return this.ayah;
    }

    public String kkr() {
        return this.agrx;
    }

    public void auv(String string) {
        this.agrx = string;
        this.whq();
    }

    public void bvq(boolean bl) {
        this.clrw = bl;
        this.whq();
    }

    public boolean whp() {
        return this.clrw;
    }

    public void bvr(boolean bl) {
        this.clrx = bl;
        this.whq();
    }

    private void whq() {
        if (this.clrw) {
            this.bdx(this.ayah + (this.clrx ? "... *" : "..."));
        } else if ("ASC".equalsIgnoreCase(this.agrx)) {
            this.bdx(this.ayah + "  ^");
        } else if ("DESC".equalsIgnoreCase(this.agrx)) {
            this.bdx(this.ayah + "  v");
        } else {
            this.bdx(this.ayah);
        }
    }
}

