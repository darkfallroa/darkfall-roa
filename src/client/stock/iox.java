// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iox
extends iow {
    public final SFGuiItemClass arip;
    private boolean Initialized;

    public iox(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGuiItemClass sFGuiItemClass, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiItemClass.fja(), bl ? sFGuiItemClass.miu() : sFGuiItemClass.ftw(), bl2, sFGuiItemClass.Type);
        this.arip = sFGuiItemClass;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public boolean agi(int n, int n2) {
        assert (this.Initialized);
        if (!super.agi(n, n2)) {
            return false;
        }
        return !this.arip.aga(n, n2);
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    protected void adl(List list) {
        this.nfs().aaa(null, this.arip, list);
        super.adl(list);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

