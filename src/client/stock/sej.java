// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sej
extends kay {
    final /* synthetic */ SFGuiDarkfall cvag;

    sej(sei sei2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFGuiDarkfall sFGuiDarkfall) {
        this.cvag = sFGuiDarkfall;
        super(kbr2, string, sFPoint, sFSize);
    }

    @Override
    public void lzu() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.cvag.axbn, nfb.bqvc.fjh()));
        linkedList.add(new kdu(this.cvag.axbn, " "));
        linkedList.add(new kdu(this.cvag.axbq, nfb.bqvd.fjh()));
        linkedList.add(new kdu(this.cvag.axbq, " "));
        linkedList.add(new kdu(this.cvag.axbh, nfb.bqve.fjh()));
        linkedList.add(new kdu(this.cvag.axbh, nfb.bqvf.fjh()));
        linkedList.add(new kdu(this.cvag.axbh, nfb.bqvg.fjh()));
        this.cvag.aaa(null, linkedList);
    }
}

