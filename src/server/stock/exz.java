// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;

public class exz {
    private boolean fHE = false;
    private List fHF = kvs.Il(2);

    public final void z(SFMessageBase sFMessageBase) {
        if (this.fHE) {
            assert (false);
            return;
        }
        this.fHF.add(sFMessageBase);
    }

    public final List aKp() {
        this.fHE = true;
        return this.fHF;
    }
}

