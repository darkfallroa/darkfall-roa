// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gxo
extends gxv {
    public static final float akbt = 0.0f;
    public float akbu = 0.0f;
    public SFMessageBase aiwv = null;
    private Set akbv = null;

    gxo() {
        super(11055);
    }

    public void biz(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.akbv == null) {
            this.akbv = ner.rzl();
        } else assert (!this.akbv.contains(sFGUID));
        this.akbv.add(sFGUID);
    }

    public boolean bja(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.akbv == null) {
            return false;
        }
        return this.akbv.contains(sFGUID);
    }
}

