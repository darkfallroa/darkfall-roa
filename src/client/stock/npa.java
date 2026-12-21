// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class npa
extends nox {
    public npa(npb npb2) {
        super(npb2, (List)npb2.srm());
    }

    protected npa(npb npb2, List list) {
        super(npb2, list);
    }

    public npa(npa npa2) {
        this(npa2.sri());
        this.aai(npa2);
    }

    public final npb sri() {
        return (npb)this.src();
    }
}

