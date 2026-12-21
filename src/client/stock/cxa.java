// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cxa
extends cwy {
    private cgi rwd = null;

    public cxa() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.rwd != null && this.rwd.aaa(sFMessageBase, this)) {
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    public void aos(String string) {
        afm afm2 = this.gvz().acx(10432);
        if (afm2 == null) {
            return;
        }
        if (!(afm2 instanceof agi)) {
            return;
        }
        if (string == null) {
            string = "";
        }
        agi agi2 = (agi)afm2;
        agi2.ach(string);
    }

    public void aab(cgi cgi2) {
        this.rwd = cgi2;
    }

    public void aac(cgi cgi2) {
        this.rwd = null;
    }

    public void gxe() {
        this.gwm();
    }
}

