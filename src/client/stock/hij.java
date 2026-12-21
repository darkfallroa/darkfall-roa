// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.util.SFGUID;

public class hij
extends lhs {
    public final lid alem;
    public final hib alen;
    private final ndk aleo = new hik(this);
    private final ndf alep = new hil(this);

    public hij(SFGUID sFGUID, nda nda2, nde nde2, lnd lnd2, SFApplicationWindow sFApplicationWindow, lmc lmc2, njj njj2, njj njj3, lid lid2, ndk ndk2) {
        super(sFGUID, nda2, nde2, lnd2, sFApplicationWindow, lmc2, njj2, njj3);
        this.alem = lid2;
        this.bal(true);
        this.alen = new hib(this, lid2, ndk2, this.bcaq.pwr().getSize());
    }

    public final void lxo() {
        assert (this.pyb());
        this.bcar.btqb.aah(gxt.aat(this.bcar.btqa, net.bowd));
    }

    @Override
    protected void lxh() {
        this.bal(false);
        this.alen.oys();
        super.lxh();
    }

    private void bal(boolean bl) {
        this.bcar.btpz.aac(bl, etm.class, this.alep);
        this.bcar.btpz.aac(bl, eti.class, this.alep);
        this.bcar.btpz.aac(bl, etl.class, this.alep);
        this.bcar.btpz.aac(bl, eth.class, this.alep);
        this.bcaq.pww().aaa(bl, this.aleo);
    }
}

