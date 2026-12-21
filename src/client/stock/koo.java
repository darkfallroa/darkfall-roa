// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFSize;

public class koo
extends kom
implements jzv {
    private boolean Initialized;

    public koo(kbr kbr2, String string, SFSize sFSize, boolean bl) {
        super(kbr2, string, sFSize, bl);
    }

    public final lay pko() {
        assert (this.Initialized);
        List list = this.oxp();
        for (int i = list.size() - 1; i > 0; --i) {
            SFComponent sFComponent = (SFComponent)list.get(i);
            if (!(sFComponent instanceof lay) || !sFComponent.ouu()) continue;
            return (lay)sFComponent;
        }
        return null;
    }

    public final void aab(lay lay2) {
        assert (this.Initialized);
        assert (lay2 != null);
        lay2.aad(this);
        this.aaa(lay2, (float)this.axfv.ozj());
    }

    public final boolean aaa(lay lay2, float f) {
        return this.aaa(lay2, lay2.yqu(), this.ovw(), f);
    }

    @Override
    public final boolean aab(SFComponent sFComponent) {
        return this.aae(sFComponent);
    }

    @Override
    public final void mot() {
        this.pkp();
    }

    @Override
    public final void mou() {
        this.pkq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lyq() {
        SFComponent sFComponent;
        assert (this.Initialized);
        if (this.oxr() instanceof lay && (sFComponent = this.aaa(this.ovk(), lay.class)) == null) {
            this.aar(null);
        }
        super.lyq();
    }

    @Override
    protected void mym() {
        assert (this.Initialized);
        super.mym();
        lay lay2 = this.pko();
        if (lay2 != null) {
            this.aar(lay2);
        }
    }

    protected boolean aae(SFComponent sFComponent) {
        assert (this.Initialized);
        assert (sFComponent != null);
        return sFComponent instanceof lay;
    }

    protected void pkp() {
    }

    protected void pkq() {
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

