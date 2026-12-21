// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lcc
extends kay {
    private static final int bbhc = 8;
    private static final int bbhd = 3;
    private static final int bbhe = 24;
    private static final int bbhf = 4;
    private static final int bbhg = 16;
    private static final SFColorRGBA bbhh = sjj.cwbv;
    private static final nkh bbhi = new nkh(32, 32, "gui/resources/question_mark.dds", true, true);
    private final SFGuiDarkfall bbhj;

    public lcc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, String string2, String string3, List list, List list2, List list3) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(n, 0));
        int n2;
        this.bbhj = sFGuiDarkfall;
        kvo kvo2 = new kvo((kbr)this.bbhj, null, SFPoint.ZERO, new SFSize(n, 1), this.bbhj.annr.awhl);
        kvo2.abw(bbhh);
        this.aal(kvo2);
        int n3 = n - 16;
        int n4 = this.aae(this.bbhj.awyk);
        int n5 = this.aae(this.bbhj.awyl);
        int n6 = 8;
        SFComponentText sFComponentText = new SFComponentText(this.bbhj, null, new SFPoint(8, n6), new SFSize(n3, n4), this.bbhj.awyk, string2);
        this.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.bbhj, null, new SFPoint(8, n6 += n4 + 3), new SFSize(n3, n5), this.bbhj.awyl, string3);
        this.aal(sFComponentText2);
        if (list != null && !list.isEmpty()) {
            n2 = Math.min(8 + sFComponentText2.pqk() + 4, n - 8 - 16);
            lck lck2 = new lck(this.bbhj, null, new SFPoint(n2, n6 + (n5 - 16) / 2), new SFSize(16, 16), bbhi, "Applies to:", list);
            this.aal(lck2);
        }
        n6 += n5 + 3;
        if (list2 != null && !list2.isEmpty()) {
            n2 = 8;
            for (int i = 0; i < list2.size(); ++i) {
                String string4 = list3 != null && i < list3.size() ? (String)list3.get(i) : "";
                LinkedList<String> linkedList = new LinkedList<String>();
                linkedList.add(string4);
                lck lck3 = new lck(this.bbhj, null, new SFPoint(n2, n6), new SFSize(24, 24), (nkh)list2.get(i), null, linkedList);
                this.aal(lck3);
                n2 += 28;
            }
            n6 += 27;
        }
        kvo2.ahm(n, n6 += 8);
        this.ddx(n6);
        this.aaa(this.bbhj.awyn);
    }

    private int aae(kwy kwy2) {
        return Math.round(kwy2.bapz.axkb * 2);
    }
}

