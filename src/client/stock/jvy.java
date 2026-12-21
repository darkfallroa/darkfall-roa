// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;

public abstract class jvy
extends hpd {
    public final nra awae;
    final ndk awaf = new jvz(this);
    final ndk awag = new jwa(this);
    protected final lmh awah = new jwb(this);
    protected final lmh awai = new jwc(this);
    private final ndk awaj = new jwd(this);
    boolean awak;

    public jvy(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2, nra nra2) {
        super(sFGuiDarkfall, string, string2, n, lml2);
        this.awae = nra2;
        this.bat(true);
    }

    public final void abg(int n, boolean bl) {
        this.awak = bl;
        this.awae.eah(n);
        this.awak = false;
    }

    @Override
    protected void lxh() {
        this.bat(false);
        super.lxh();
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = false;
        bl |= sFPersistence.persist("SelectorOfZoom", this.awae);
        return bl |= super.aac(sFPersistence);
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (this.amlx.anwh != null) {
            ActionObservers$EVENT.MAP_TAB.triggerEvent();
        }
    }

    protected abstract void bet(boolean var1);

    protected final hwe osd() {
        return (hwe)this.mfl();
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
        this.awae.sqw().aaa(bl, this.awaj);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jvy jvy2) {
        return jvy2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jvy jvy2) {
        return jvy2.amlx;
    }
}

