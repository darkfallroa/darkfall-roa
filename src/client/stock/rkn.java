// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class rkn
extends rkl {
    private SFGUID nvq = null;

    public rkn() {
        super(false);
    }

    @Override
    protected void aaa(fun fun2) {
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        roc.aaa(this.MessageDelegator, this.GUID, this.nvq, fun2);
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.nvq = null;
    }
}

