// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwk
extends cwi {
    protected String gct = null;
    private SFVector3 gkx = new SFVector3();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    public cwk() {
        super(true);
        this.ObjectType = 152;
    }

    public String fge() {
        return this.gct;
    }

    public void alg(String string) {
        this.gct = string;
    }

    public SFVector3 hln() {
        return this.gkx;
    }

    public void aes(SFVector3 sFVector3) {
        this.gkx = sFVector3;
    }
}

