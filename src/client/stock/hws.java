// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class hws
extends kay {
    final /* synthetic */ SFGuiDarkfall cshc;
    final /* synthetic */ hwh aoxn;

    hws(hwh hwh2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFGuiDarkfall sFGuiDarkfall) {
        this.aoxn = hwh2;
        this.cshc = sFGuiDarkfall;
        super(kbr2, string, sFPoint, sFSize);
    }

    @Override
    public void lzu() {
        if (this.aoxn.csgr == null) {
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.cshc.cfuh, nfb.cxqw.fjh()));
        linkedList.add(new kdu(this.cshc.cfun, this.aoxn.csgr.fjh()));
        this.cshc.aaa(null, linkedList);
    }
}

