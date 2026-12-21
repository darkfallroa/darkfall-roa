// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kpr
extends kay {
    private SFSize asmi;
    private List azor;
    final /* synthetic */ kph azos;

    public kpr(kph kph2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, List list) {
        this.azos = kph2;
        super(kbr2, string, sFPoint, sFSize);
        this.azor = new ArrayList();
        this.asmi = sFSize;
        this.aem(list);
    }

    public void aem(List list) {
        for (SFComponentText sFComponentText : this.azor) {
            sFComponentText.bdx("");
            sFComponentText.bew(true);
        }
        int n = 0;
        for (int i = 0; i < list.size(); ++i) {
            SFComponentText sFComponentText;
            if (this.azor.size() > i) {
                sFComponentText = (SFComponentText)this.azor.get(i);
            } else {
                sFComponentText = new SFComponentText(this.azos.anzq, null, new SFPoint(0, n), new SFSize(130, this.asmi.H + 5), this.azos.azno, "");
                this.aal(sFComponentText);
                this.azor.add(sFComponentText);
            }
            sFComponentText.bdx(((bpi)list.get(i)).erb());
            sFComponentText.bew(false);
            n += this.asmi.H + 10;
        }
        this.ddx(n);
    }
}

