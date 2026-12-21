// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;

final class idk
implements jzy {
    public final SFGuiDarkfall apsh;
    public final hkg apsi;
    static final /* synthetic */ boolean apsj;

    public idk(SFGuiDarkfall sFGuiDarkfall, hkg hkg2) {
        this.apsh = sFGuiDarkfall;
        this.apsi = hkg2;
    }

    @Override
    public String getName() {
        return this.apsi.almk.mir().fjh();
    }

    @Override
    public nkh fja() {
        return this.apsi.almk.fja();
    }

    @Override
    public void adk(List list) {
    }

    public boolean aaa(idk idk2) {
        return this.apsi.aaa(idk2.apsi);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof idk) {
            return this.aaa((idk)object);
        }
        if (!apsj) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.apsi.hashCode();
    }

    static {
        apsj = !ide.class.desiredAssertionStatus();
    }
}

