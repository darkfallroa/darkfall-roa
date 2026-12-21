// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lck
extends kay {
    private final SFGuiDarkfall bbio;
    private final String bbip;
    private final List bbiq;

    public lck(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, List list) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.bbio = sFGuiDarkfall;
        this.bbip = string2;
        this.bbiq = list != null ? list : new LinkedList();
        this.aal(new kvo((kbr)this.bbio, null, SFPoint.ZERO, sFSize, nkh2));
    }

    @Override
    public void lzu() {
        if (this.bbip == null && this.bbiq.isEmpty()) {
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        if (this.bbip != null) {
            linkedList.add(new kdu(this.bbio.axbn, this.bbip));
        }
        for (String string : this.bbiq) {
            linkedList.add(new kdu(this.bbio.axbq, (this.bbip != null ? "  " : "") + string));
        }
        this.bbio.aaa(null, linkedList);
    }
}

