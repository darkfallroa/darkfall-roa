// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixm
extends ixk {
    SFGuiDarkfall pxr;
    private Map asoo = ner.rzt();

    public ixm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ixl ixl2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, ixl2, false, false);
        this.pxr = sFGuiDarkfall;
    }

    public void aaa(String string, cdj[] cdjArray) {
        if (cdjArray == null) {
            ixn ixn2 = (ixn)this.asoo.remove(string);
            if (ixn2 != null) {
                super.aab(ixn2);
            }
        } else {
            ixn ixn3 = (ixn)this.asoo.get(string);
            if (ixn3 == null) {
                ixn3 = new ixn(this, string);
                this.asoo.put(string, ixn3);
                super.aaa(ixn3);
                if (this.asoo.size() == 1) {
                    this.banq.aaa((kag)ixn3, true);
                }
            }
            ixn3.aae(cdjArray);
        }
    }
}

