// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmd
extends nlg {
    private final String bubo;
    private final nlg[] bubp;

    protected nmd() {
        this.bubo = null;
        this.bubp = null;
    }

    public nmd(String string, nlg[] nlgArray) {
        for (int i = 0; i < nlgArray.length; ++i) {
            assert (nlgArray[i] != null);
        }
        this.bubo = string;
        this.bubp = nlgArray;
    }

    @Override
    public String fjh() {
        String[] stringArray = new String[this.bubp.length];
        for (int i = 0; i < this.bubp.length; ++i) {
            stringArray[i] = this.bubp[i].fjh();
        }
        return hhp.akxx.aaa(this.bubo, stringArray);
    }

    public final String ysc() {
        return this.bubo;
    }

    public final nlg[] ysd() {
        return this.bubp;
    }

    public boolean aaa(nmd nmd2) {
        if (!this.bubo.equals(nmd2.bubo)) {
            return false;
        }
        if (this.bubp.length != nmd2.bubp.length) {
            return false;
        }
        for (int i = 0; i < this.bubp.length; ++i) {
            if (this.bubp[i].aal(nmd2.bubp[i])) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nmd) {
            return this.aaa((nmd)object);
        }
        return super.equals(object);
    }
}

