// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class sfk {
    public static final String cvfa = "gui//resources//slayer_points.dds";
    private static final int cvfb = 64;
    private static final String cvfc = "Slayer Points. Spend them at Slayer Master Aero.";

    private sfk() {
    }

    public static kvp aaa(SFGuiDarkfall sFGuiDarkfall, String string, int n) {
        return new kvp(sFGuiDarkfall, string, SFPoint.ZERO, new SFSize(n, n), new nkh(64, 64, cvfa, true, true), cvfc, new nkh(64, 64, cvfa, true, true), sFGuiDarkfall.axba);
    }

    public static void aaw(SFGuiDarkfall sFGuiDarkfall) {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(sFGuiDarkfall.axba, cvfc));
        sFGuiDarkfall.aaa(new nkh(64, 64, cvfa, true, true), linkedList);
    }

    public static int aaa(SFGuiDarkfall sFGuiDarkfall, SFComponentText sFComponentText, int n) {
        kwy kwy2 = sFComponentText.pqp();
        int n2 = sFComponentText.ovm().Y;
        int n3 = sFComponentText.ovl().H;
        int n4 = sFGuiDarkfall.aaa((kbp)kwy2.bapz, (String)(sFComponentText.pqo().length() > 0 ? sFComponentText.pqo() : "0")).H;
        int n5 = n2;
        if (kwy2 instanceof kxa) {
            SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y = ((kxa)kwy2).baqe;
            if (sFComponentText$ALIGNMENT_Y == SFComponentText$ALIGNMENT_Y.BOTTOM) {
                n5 = n2 + n3 - n4;
            } else if (sFComponentText$ALIGNMENT_Y != SFComponentText$ALIGNMENT_Y.TOP) {
                n5 = n2 + (n3 - n4) / 2;
            }
        }
        return n5 + (n4 - n) / 2;
    }
}

