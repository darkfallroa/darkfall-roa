// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;

public class hsg
extends hsc {
    public hsg(SFStore sFStore, SFGUID sFGUID) {
        super(sFStore, sFGUID, hsh.aofd);
        this.aoeo = new huh(this.hashCode());
    }

    @Override
    protected nlg mil() {
        return this.aobs.miq();
    }

    @Override
    protected huf mim() {
        return this.aoeo;
    }

    @Override
    protected void adj(List list) {
        assert (nfe.ahn(list));
    }

    @Override
    protected boolean aab(cfh cfh2) {
        assert (nfe.ahn(cfh2));
        assert (false);
        return false;
    }
}

