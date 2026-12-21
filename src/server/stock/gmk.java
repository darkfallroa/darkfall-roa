// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class gmk
extends hgy {
    private cuf gPE = null;

    public gmk() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gPE != null && this.gPE.a(sFMessageBase, this)) {
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    public void jw(String string) {
        dsy dsy2 = this.baZ().js(10432);
        if (dsy2 == null) {
            return;
        }
        if (!(dsy2 instanceof eme)) {
            return;
        }
        if (string == null) {
            string = "";
        }
        eme eme2 = (eme)dsy2;
        eme2.ib(string);
    }

    public void a(cuf cuf2) {
        this.gPE = cuf2;
    }

    public void b(cuf cuf2) {
        this.gPE = null;
    }

    public void jo() {
        this.q();
    }
}

