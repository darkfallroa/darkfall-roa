// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class nii {
    private int btlu = -1;
    private SFColorRGBA Color = null;

    public nii() {
    }

    public nii(int n, SFColorRGBA sFColorRGBA) {
        this.btlu = n;
        this.Color = sFColorRGBA;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public int shd() {
        return this.btlu;
    }

    public void dxv(int n) {
        this.btlu = n;
    }
}

