// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFHudBarLayout$Slot;

public class qpv {
    public int chae;
    public int chaf;
    public int chag;
    public int chah;
    public boolean chai;
    public float erh = 1.0f;

    public qpv(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        this.chae = sFHudBarLayout$Slot.DefaultOffsetX;
        this.chaf = sFHudBarLayout$Slot.DefaultOffsetY;
        this.chag = sFHudBarLayout$Slot.DefaultLength;
        this.chah = sFHudBarLayout$Slot.DefaultThickness;
        this.chai = false;
        this.erh = 1.0f;
    }

    public int ovt() {
        return this.chai ? this.chah : this.chag;
    }

    public int ovu() {
        return this.chai ? this.chag : this.chah;
    }

    public boolean aaa(qpv qpv2) {
        return qpv2 != null && qpv2.chae == this.chae && qpv2.chaf == this.chaf && qpv2.chag == this.chag && qpv2.chah == this.chah && qpv2.chai == this.chai && qpv2.erh == this.erh;
    }

    public qpv vft() {
        qpv qpv2 = new qpv(SFHudBarLayout$Slot.CASTING);
        qpv2.chae = this.chae;
        qpv2.chaf = this.chaf;
        qpv2.chag = this.chag;
        qpv2.chah = this.chah;
        qpv2.chai = this.chai;
        qpv2.erh = this.erh;
        return qpv2;
    }
}

