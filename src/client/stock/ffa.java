// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ffa
extends SFMessageBase {
    public boolean afsn;

    public static final ffa aab(ndj ndj2, SFGUID sFGUID, boolean bl) {
        ffa ffa2 = (ffa)ndj2.atl(18177);
        ffa2.abl(sFGUID, bl);
        return ffa2;
    }

    public ffa() {
        super(18177);
    }

    private void abl(SFGUID sFGUID, boolean bl) {
        this.afsn = bl;
        this.aal(sFGUID);
        this.bfa(net.nlu);
    }
}

