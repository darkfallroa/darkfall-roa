// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jdb
extends kay {
    protected final kwy atkm;
    protected int alnd = 32;
    protected int atkn = 22;
    protected int atko = 350;
    protected int atkp = 5;
    protected jcu atkq;
    protected SFGuiDarkfall pxr;

    public jdb(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, jcu jcu2) {
        super(sFGuiDarkfall, null, sFPoint, SFSize.btwg);
        this.atkq = jcu2;
        this.atkm = sFGuiDarkfall.awyd;
        this.pxr = sFGuiDarkfall;
    }

    protected SFComponentText aaa(SFPoint sFPoint, String string) {
        int n = 10;
        SFPoint sFPoint2 = sFPoint.newAdded(n, 0);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, sFPoint2, new SFSize(1, this.alnd), this.atkm, string);
        sFComponentText.ddw(sFComponentText.pqk() + this.atkp + n);
        int n2 = sFPoint2.Y + sFComponentText.ovu() + this.atkp;
        int n3 = sFComponentText.pqk() + 2 * this.atkp + n;
        this.ahm(n3, n2);
        this.aal(sFComponentText);
        return sFComponentText;
    }

    protected lez aaa(String string, SFPoint sFPoint, nlg nlg2) {
        lez lez2 = new lez((kbr)this.pxr, null, sFPoint, new SFSize(this.atko, this.atkn), this.pxr.awys, nlg2.fjh());
        return lez2;
    }
}

