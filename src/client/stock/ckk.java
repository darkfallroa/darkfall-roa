// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;

public class ckk {
    private boolean prw = false;
    private List ely = ner.dwb(2);

    public final void aaw(SFMessageBase sFMessageBase) {
        if (this.prw) {
            assert (false);
            return;
        }
        this.ely.add(sFMessageBase);
    }

    public final List gez() {
        this.prw = true;
        return this.ely;
    }
}

