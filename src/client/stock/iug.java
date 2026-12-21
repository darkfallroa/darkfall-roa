// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iug
extends iuh {
    private SFGuiDarkfall pxr = null;
    private kdv ascn = null;

    public iug(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, float f, float f2, kdv kdv2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anom, 0.0f, f, f2, new nmc("Bind-Stone Health"));
        this.pxr = sFGuiDarkfall;
        this.ascn = kdv2;
    }

    @Override
    public void lzu() {
        if (this.ascn == null) {
            return;
        }
        LinkedList linkedList = ner.rzo();
        linkedList.add(new kdu(this.ascn, "Bind-Stone Health: " + Integer.toString((int)this.pnu()) + " / " + Integer.toString((int)this.pnt()) + " (" + Integer.toString((int)(this.pnu() / this.pnt() * 100.0)) + "%)"));
        this.pxr.aaa(null, linkedList);
    }
}

