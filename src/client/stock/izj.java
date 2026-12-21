// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class izj
extends kvo {
    private String eyj;
    final /* synthetic */ izh aswa;

    izj(izh izh2) {
        this.aswa = izh2;
        super((kbr)izh2.asvt, null, SFPoint.ZERO, new SFSize(16, 16), nkh.btxu);
        this.eyj = "";
    }

    void bbl(String string) {
        this.eyj = string;
    }

    @Override
    public void lzu() {
        if (this.eyj == null || this.eyj.length() == 0) {
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.aswa.asvt.axba, this.eyj));
        this.aswa.asvt.aaa(null, linkedList);
    }
}

