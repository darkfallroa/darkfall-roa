// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentClanNewsTab;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qmz
extends kwe {
    final /* synthetic */ SFComponentClanNewsTab cgco;

    public qmz(SFComponentClanNewsTab sFComponentClanNewsTab, SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        this.cgco = sFComponentClanNewsTab;
        super(sFGuiDarkfall, string, sFSize, sFComponentClanNewsTab.azhx);
    }

    public int aca(String string, int n) {
        SFComponent sFComponent = (SFComponent)this.bamt.get(2);
        if (sFComponent == null) {
            return this.ovu();
        }
        int n2 = sFComponent.ovn();
        sFComponent.ous();
        kay kay2 = new kay(this.anzq, "activity text", new SFPoint(n2, 0), new SFSize(Math.max(1, n), 14));
        this.aal(kay2);
        this.bamt.put(2, kay2);
        int n3 = this.aaa(kay2, string, Math.max(1, n));
        int n4 = Math.max(14, n3 * 14);
        kay2.ddx(n4);
        return n4;
    }

    private int aaa(kay kay2, String string, int n) {
        List list = this.cgco.cdq(string);
        int n2 = 0;
        int n3 = 0;
        for (qna qna2 : list) {
            String[] stringArray;
            kwy kwy2;
            kwy kwy3 = kwy2 = qna2.cgcq ? this.cgco.cgcb : this.cgco.cgcc;
            if (qna2.cgcq) {
                int n4 = this.anzq.aaa((kbp)SFComponentClanNewsTab.cgca, (String)qna2.cgcp).W;
                if (n2 > 0 && n2 + n4 > n) {
                    n2 = 0;
                    ++n3;
                }
                this.aaa(kay2, qna2.cgcp, kwy2, n2, n3);
                n2 += n4;
                continue;
            }
            for (String string2 : stringArray = qna2.cgcp.split("(?<=\\s)")) {
                if (string2.isEmpty()) continue;
                int n5 = this.anzq.aaa((kbp)SFComponentClanNewsTab.cgca, (String)string2).W;
                if (n2 > 0 && n2 + n5 > n) {
                    n2 = 0;
                    ++n3;
                }
                this.aaa(kay2, string2, kwy2, n2, n3);
                n2 += n5;
            }
        }
        return n3 + 1;
    }

    private void aaa(kay kay2, String string, kwy kwy2, int n, int n2) {
        int n3 = this.anzq.aaa((kbp)kwy2.bapz, (String)string).W;
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "activity fragment", new SFPoint(n, n2 * 14), new SFSize(n3 + 2, 14), kwy2, string);
        kay2.aal(sFComponentText);
    }
}

