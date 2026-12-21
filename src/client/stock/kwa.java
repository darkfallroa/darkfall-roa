// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwa
extends SFControlButton {
    protected int bamb = -1;
    protected int bamc = -1;
    protected final nkd bamd = new nkd();
    protected SFComponentText bame;

    public kwa(SFGuiDarkfall sFGuiDarkfall, String string, int n, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2) {
        this(sFGuiDarkfall, string, n, -1, sFPoint, sFSize, kwy2, string2);
    }

    public kwa(SFGuiDarkfall sFGuiDarkfall, String string, int n, int n2, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, SFControlButton$Mode.Click, sFGuiDarkfall.awyr);
        this.bamb = n;
        this.bamc = n2;
        this.bame = new SFComponentText(this.axfv, null, new SFPoint(0, 0), new SFSize(sFSize.W, sFSize.H), kwy2, string2);
        this.aal(this.bame);
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = this.ovt();
        this.bame.ddw(n);
        int n2 = this.ovu();
        this.bame.ddx(n2);
    }

    @Override
    public void lys() {
        this.bamd.dyj(this.bamb);
    }

    public nkd ppt() {
        return this.bamd;
    }

    public SFComponentText ppu() {
        return this.bame;
    }

    public int ppv() {
        return this.bamb;
    }

    public void reset() {
        this.bame.ddw(this.ovt());
    }
}

