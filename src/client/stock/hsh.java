// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;
import spenefett.util.SFListItemTree;
import spenefett.util.SFRectangle;

public class hsh
extends hry {
    private static final nly aofc;
    public static hsh aofd;
    static final /* synthetic */ boolean aofe;

    private hsh() {
        super(-1, true);
    }

    @Override
    public nkh fja() {
        return null;
    }

    @Override
    public boolean ftt() {
        return false;
    }

    @Override
    public nei ftv() {
        return null;
    }

    @Override
    public SFRectangle ftw() {
        return null;
    }

    @Override
    public SFRectangle miu() {
        return null;
    }

    @Override
    public boolean aga(int n, int n2) {
        if (!aofe && !nfe.dwt(n + n2)) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public hrv aaa(SFStore sFStore, SFGUID sFGUID) {
        return new hsg(sFStore, sFGUID);
    }

    @Override
    public SFGuiItemClass cxj(int n) {
        if (!aofe && !nfe.dwt(n)) {
            throw new AssertionError();
        }
        if (!aofe) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public SFListItemTree mix() {
        if (!aofe) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public nlg mil() {
        return aofc;
    }

    static {
        aofe = !hsg.class.desiredAssertionStatus();
        aofc = new nly("Unknown");
        aofd = new hsh();
    }
}

