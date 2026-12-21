// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class iat {
    private int hsQ = -1;
    private SFColorRGBA Color = null;

    public iat() {
    }

    public iat(int n2, SFColorRGBA sFColorRGBA) {
        this.hsQ = n2;
        this.Color = sFColorRGBA;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public int bfN() {
        return this.hsQ;
    }

    public void wB(int n2) {
        this.hsQ = n2;
    }
}

