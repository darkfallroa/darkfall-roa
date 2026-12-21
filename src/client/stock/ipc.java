// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ipc
extends kpb {
    private List arjj = ner.rzo();
    private cdj[] arjk;

    public ipc(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2) {
        super(kbr2, string, sFPoint, sFSize, kpe2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aae(this.arjk);
    }

    void aae(cdj[] cdjArray) {
        Object object2;
        this.arjk = cdjArray;
        if (!this.ouu()) {
            return;
        }
        for (Object object2 : this.arjj) {
            ((SFComponent)object2).ous();
        }
        this.arjj.clear();
        if (cdjArray == null) {
            return;
        }
        int n = 5;
        object2 = (SFGuiDarkfall)this.axfv;
        for (cdj cdj2 : cdjArray) {
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(5, n), new SFSize(this.ovl().W - 10, 14), ((SFGuiDarkfall)object2).awub, this.aaa(cdj2));
            this.aal(sFComponentText);
            this.arjj.add(sFComponentText);
            n += 15;
        }
        this.ahm(this.ovl().W - 20, n);
    }

    private String aaa(cdj cdj2) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdj2.ResourceType);
        if (njb2 == null) {
            return "null";
        }
        return cdj2.gjm + " " + njb2.getNameUtterance().fjh() + " (" + njb2.getName() + ")";
    }
}

