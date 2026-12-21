// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qxx
extends nlg {
    private final String cezl;
    private final nlg cezm;
    private final nlg cezn;

    public qxx(String string, nlg nlg2, nlg nlg3) {
        this.cezl = string;
        this.cezm = nlg2;
        this.cezn = nlg3;
    }

    @Override
    public String fjh() {
        rct rct2 = rcq.cgq(this.cezl);
        if (rct2 == null) {
            return this.cezn != null ? this.cezn.fjh() : "";
        }
        return new nmc(rct2.cljl).fjh() + " " + this.cezm.fjh();
    }
}

