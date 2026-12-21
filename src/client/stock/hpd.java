// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.IPersistable;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class hpd
implements ndu {
    public static final int amlj = 1;
    public static final int amlk = 2;
    public static final int amll = 4;
    public static final int amlm = 8;
    public static final int amln = 16;
    public static final int amlo = 32;
    public static final int amlp = 64;
    public static final int amlq = 128;
    public static final int amlr = 256;
    public static final int amls = 512;
    public static final int amlt = 1024;
    public static final hhq amlu = hhq.akxy;
    public final String amlv;
    public final String amlw;
    protected final SFGuiDarkfall amlx;
    protected final int amly;
    final lml amlz;
    public final ndk amma = new hpe(this);
    private final lmh ammb = new hpf(this);
    private final ndk ammc = new hpg(this);
    private final ndk ammd = new hph(this);
    boolean amkw;
    private hus amme;
    private final nie ammf = new nie();

    public void mfj() {
        this.bav(false);
    }

    public hpd(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2) {
        assert (sFGuiDarkfall != null);
        assert (string == null || string.length() > 0);
        assert (string2 != null);
        assert (nle.btf(string2));
        assert ((n & 0x100) == 0 || (n & 0x10) != 0);
        assert ((n & 0x20) == 0 || (n & 0x100) != 0);
        this.amlx = sFGuiDarkfall;
        this.amlv = string;
        this.amlw = string2;
        this.amly = n;
        this.amlz = lml2;
        this.amkw = true;
        this.ahp(true);
    }

    public final void mfk() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final hus mfl() {
        assert (this.amme != null);
        return this.amme;
    }

    public final boolean mfm() {
        return this.amme != null;
    }

    public final void mfn() {
        if (this.mfm()) {
            hus hus2 = this.mfl();
            if (hus2.owp()) {
                return;
            }
            hus2.owt();
        } else {
            this.bay(true);
        }
    }

    public void bav(boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = this.mfm() && (this.amlx.mgd() || this.cxe(256) && this.mfl().mpc());
        if (bl2) {
            if (!this.amlx.mgd() && this.mfm()) {
                this.mfl().aan(false, true);
            }
            this.bay(false);
        } else {
            this.bay(true);
            if (!this.amlx.mgd()) {
                if (this.mfm()) {
                    this.mfl().aan(true, true);
                } else {
                    this.ammf.aae(SFPersistentStore$Direction.OUTPUT).persist("Sticky", true);
                }
            }
        }
    }

    public final void mfo() {
        assert (!this.mfm());
        this.bay(true);
    }

    public final void mfp() {
        assert (this.mfm());
        this.bay(false);
    }

    public final void bay(boolean bl) {
        if (bl == this.mfm()) {
            return;
        }
        this.bax(bl);
        if (bl && this.amme != null) {
            this.aaa(SFPersistentStore$Direction.INPUT);
            if (!this.cxe(512)) {
                this.amme.owt();
            }
            if (this.cxe(64) && !this.amlx.mge()) {
                this.amlx.aal(true, true);
            }
        }
    }

    public final void xtp() {
        this.ammf.csa("Position");
    }

    public final void mfq() {
        if (this.amme != null) {
            this.aaa(SFPersistentStore$Direction.OUTPUT);
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aac(sFPersistence);
    }

    public String toString() {
        return null;
    }

    protected abstract hus mfr();

    protected boolean aac(SFPersistence sFPersistence) {
        this.aae(sFPersistence);
        return false;
    }

    protected boolean aae(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            sFPersistence.persist("Window", this.ammf);
        }
        if (sFPersistence.isWriting() && this.mfm()) {
            this.aaa(SFPersistentStore$Direction.OUTPUT);
        }
        boolean bl = this.cxe(1);
        if (this.cxe(2)) {
            if (sFPersistence.isWriting()) {
                bl = this.mfm();
            }
            bl = sFPersistence.persist("IsOpen", bl);
        }
        if (sFPersistence.isReading() && bl && !this.mfm()) {
            this.mfh();
        }
        if (sFPersistence.isReading() && this.mfm()) {
            this.aaa(SFPersistentStore$Direction.INPUT);
        }
        if (sFPersistence.isWriting()) {
            sFPersistence.persist("Window", this.ammf);
        }
        return sFPersistence.isReading();
    }

    protected void bax(boolean bl) {
        assert (bl == !this.mfm());
        if (bl) {
            this.amme = this.mfr();
            this.amlx.anux.aal(this.amme);
            this.amlx.anux.aaa(this.amme, 0.0f);
        } else {
            this.aaa(SFPersistentStore$Direction.OUTPUT);
            this.amme.ous();
            this.amme = null;
        }
    }

    protected void lxh() {
        assert (this.amkw);
        if (this.mfm()) {
            this.bay(false);
        }
        this.ahp(false);
        this.amkw = false;
    }

    protected void mfh() {
        this.bax(true);
    }

    protected boolean wgz() {
        return this.cxe(128);
    }

    protected void mfi() {
        if (this.cxe(128) && this.mfm() && !this.amlx.mgd()) {
            this.bay(false);
        }
    }

    private void aaa(SFPersistentStore$Direction sFPersistentStore$Direction) {
        this.aad(this.ammf.aae(sFPersistentStore$Direction));
    }

    private void aad(SFPersistence sFPersistence) {
        SFComponent sFComponent;
        Object object;
        boolean bl;
        if (this.cxe(16) && this.cxe(256)) {
            bl = this.cxe(32);
            if (sFPersistence.isWriting()) {
                bl = this.amme.mpc();
            }
            bl = sFPersistence.persist("Sticky", bl);
            this.amme.aan(bl, false);
        }
        bl = true;
        if (this.cxe(16) && !(bl = this.amme.mpe())) {
            this.amme.aao(true, false);
            assert (this.amme.mpe());
        }
        if (this.cxe(8)) {
            SFSize sFSize = this.amme.ovl();
            sFSize = (SFSize)sFPersistence.persist("Size", sFSize, SFSize.btwh);
            this.amme.aak(sFSize);
        }
        float f = this.amme.mpf();
        f = sFPersistence.persist("Opacity", f);
        this.amme.asw(f);
        if (this.cxe(4)) {
            boolean bl2 = !this.amme.yqv();
            object = bl2 ? this.amlx.aac(this.amme) : null;
            SFPoint sFPoint = this.amme.ovm();
            sFPoint = this.amlx.aad(sFPoint, this.amme.ovl());
            sFPoint = (SFPoint)sFPersistence.persist("Position", sFPoint, SFPoint.Persistor);
            sFPoint = this.amlx.aae(sFPoint, this.amme.ovl());
            if (!bl2 || sFPersistence.isReading()) {
                this.amme.abk(sFPoint);
            }
            if (bl2) {
                if (sFPersistence.isReading()) {
                    object = this.amlx.aac(this.amme);
                }
                object = (SFPoint)sFPersistence.persist("KeptPosition", (IPersistable)object, SFPoint.Persistor);
                if (sFPersistence.isReading()) {
                    this.amlx.aaa(this.amme, (SFPoint)object);
                }
            }
        }
        if (this.cxe(16)) {
            this.amme.aao(bl, false);
        }
        if (this.amme instanceof ndu) {
            ndu ndu2 = (ndu)((Object)this.amme);
            sFPersistence.persist("Window", ndu2);
        }
        if ((sFComponent = this.amme.pcu()) instanceof ndu) {
            object = (ndu)((Object)sFComponent);
            if (sFPersistence.isWriting()) {
                sFPersistence.persistObject("Component", null, null);
            }
            sFPersistence.persist("Component", (ndu)object);
        }
    }

    protected final boolean cxe(int n) {
        assert (nle.dym(n) == 1);
        return (this.amly & n) != 0;
    }

    private void ahp(boolean bl) {
        this.amlx.oyx().aaa(bl, this.ammc);
        if (this.wgz()) {
            this.amlx.mgb().aaa(bl, this.ammd);
        }
        if (this.amlz != null) {
            this.amlx.mfz().bcat.aaa(bl, this.amlz, this.ammb);
        }
    }
}

