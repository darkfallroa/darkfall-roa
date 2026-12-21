// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jqb
extends ebf {
    final SFGUID L;

    public jqb(fdn fdn2, SFGUID sFGUID) {
        super(fdn2, 5);
        this.L = sFGUID;
    }

    @Override
    public void start() {
        if (this.L != null) {
            String string = "Call DeleteClan(" + this.L.getGUID() + ")";
            this.a(new ckc(this, string));
            return;
        }
        this.pO(-1);
    }

    @Override
    protected void ni() {
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }
}

