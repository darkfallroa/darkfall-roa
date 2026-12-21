// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public class fdu
extends fdq {
    private SFObject aguc = null;
    private SFGUID agud = null;

    fdu() {
        super(9475);
    }

    public SFObject kwx() {
        return this.aguc;
    }

    public void aao(SFObject sFObject) {
        this.aguc = sFObject;
    }

    public SFGUID kwy() {
        return this.agud;
    }

    public void bgw(SFGUID sFGUID) {
        this.agud = sFGUID;
    }
}

