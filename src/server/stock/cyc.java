// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cyc
extends lnv {
    public static final float egD = 0.0f;
    public float egE = 0.0f;
    public SFMessageBase dzr = null;
    private Set egF = null;

    cyc() {
        super(11055);
    }

    public void eV(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.egF == null) {
            this.egF = kvs.cgA();
        } else assert (!this.egF.contains(sFGUID));
        this.egF.add(sFGUID);
    }

    public boolean eW(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.egF == null) {
            return false;
        }
        return this.egF.contains(sFGUID);
    }
}

