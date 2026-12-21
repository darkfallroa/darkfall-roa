// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class hox
implements ndu {
    public static final int amkc = 1;
    public static final int amkd = 2;
    public static final int amke = 4;
    public static final int amkf = 8;
    public static final int amkg = 16;
    public static final int amkh = 32;
    public static final int amki = 64;
    public static final int amkj = 128;
    public static final int amkk = 256;
    public static final int amkl = 512;
    public static final hhq amkm = hhq.akxy;
    public final String amkn;
    public final String amko;
    protected final SFGuiDarkfall amkp;
    protected final int amkq;
    protected final lml amkr;
    public final ndk amks = new hoy(this);
    private final lmh amkt = new hoz(this);
    private final ndk amku = new hpa(this);
    private final ndk amkv = new hpb(this);
    protected boolean amkw;
    protected kel amkx;
    protected final nie amky = new nie();

    public hox(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2) {
        assert (sFGuiDarkfall != null);
        assert (string == null || string.length() > 0);
        assert (string2 != null);
        assert (nle.btf(string2));
        assert ((n & 0x100) == 0 || (n & 0x10) != 0);
        assert ((n & 0x20) == 0 || (n & 0x100) != 0);
        this.amkp = sFGuiDarkfall;
        this.amkn = string;
        this.amko = string2;
        this.amkq = n;
        this.amkr = lml2;
        this.amkw = true;
        this.ahp(true);
    }

    public final void mfa() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public kel mfb() {
        assert (this.amkx != null);
        return this.amkx;
    }

    public final boolean mfc() {
        return this.amkx != null;
    }

    public final void mfd() {
        if (this.mfc()) {
            kel kel2 = this.mfb();
            if (kel2.owp()) {
                return;
            }
            kel2.owt();
        } else {
            this.baw(true);
        }
    }

    public void bav(boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = this.mfc() && (this.amkp.mgd() || this.cxd(256) && this.mfb().pdk());
        if (bl2) {
            if (!this.amkp.mgd() && this.mfc()) {
                this.mfb().aav(false, true);
            }
            this.baw(false);
        } else {
            this.baw(true);
            if (!this.amkp.mgd()) {
                if (this.mfc()) {
                    this.mfb().aav(true, true);
                } else {
                    this.amky.aae(SFPersistentStore$Direction.OUTPUT).persist("Sticky", true);
                }
            }
        }
    }

    public final void mfe() {
        assert (!this.mfc());
        this.baw(true);
    }

    public final void mff() {
        assert (this.mfc());
        this.baw(false);
    }

    public void baw(boolean bl) {
        if (bl == this.mfc()) {
            return;
        }
        this.bax(bl);
        if (bl && this.amkx != null) {
            this.aaa(SFPersistentStore$Direction.INPUT);
            if (!this.cxd(512)) {
                this.amkx.owt();
            }
            if (this.cxd(64) && !this.amkp.mge()) {
                this.amkp.aal(true, true);
            }
        }
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aac(sFPersistence);
    }

    public String toString() {
        return null;
    }

    protected abstract kel mfg();

    protected boolean aac(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            sFPersistence.persist("Window", this.amky);
        }
        if (sFPersistence.isWriting() && this.mfc()) {
            this.aaa(SFPersistentStore$Direction.OUTPUT);
        }
        boolean bl = this.cxd(1);
        if (this.cxd(2)) {
            if (sFPersistence.isWriting()) {
                bl = this.mfc();
            }
            bl = sFPersistence.persist("IsOpen", bl);
        }
        if (sFPersistence.isReading() && bl && !this.mfc()) {
            this.mfh();
        }
        if (sFPersistence.isReading() && this.mfc()) {
            this.aaa(SFPersistentStore$Direction.INPUT);
        }
        if (sFPersistence.isWriting()) {
            sFPersistence.persist("Window", this.amky);
        }
        return sFPersistence.isReading();
    }

    protected void bax(boolean bl) {
        assert (bl == !this.mfc());
        if (bl) {
            this.amkx = this.mfg();
            this.amkp.anux.aal(this.amkx);
            this.amkp.anux.aaa(this.amkx, 0.0f);
        } else {
            this.aaa(SFPersistentStore$Direction.OUTPUT);
            this.amkx.ous();
            this.amkx = null;
        }
    }

    protected void lxh() {
        assert (this.amkw);
        if (this.mfc()) {
            this.baw(false);
        }
        this.ahp(false);
        this.amkw = false;
    }

    protected void mfh() {
        this.bax(true);
    }

    protected void mfi() {
        if (this.cxd(128) && this.mfc() && this.amkp.mgd()) {
            this.baw(false);
        }
    }

    protected void aaa(SFPersistentStore$Direction sFPersistentStore$Direction) {
        this.aad(this.amky.aae(sFPersistentStore$Direction));
    }

    protected void aad(SFPersistence sFPersistence) {
        SFComponent sFComponent;
        boolean bl;
        if (this.cxd(16) && this.cxd(256)) {
            bl = this.cxd(32);
            if (sFPersistence.isWriting()) {
                bl = this.amkx.pdk();
            }
            bl = sFPersistence.persist("Sticky", bl);
            this.amkx.aav(bl, false);
        }
        bl = true;
        if (this.cxd(16) && !(bl = this.amkx.pdl())) {
            this.amkx.aaw(true, false);
            assert (this.amkx.pdl());
        }
        if (this.cxd(8)) {
            SFSize sFSize = this.amkx.ovl();
            sFSize = (SFSize)sFPersistence.persist("Size", sFSize, SFSize.btwh);
            this.amkx.aak(sFSize);
        }
        float f = this.amkx.pdm();
        f = sFPersistence.persist("Opacity", f);
        this.amkx.atq(f);
        if (this.cxd(4)) {
            SFPoint sFPoint = this.amkx.ovm();
            sFPoint = this.amkp.aad(sFPoint, this.amkx.ovl());
            sFPoint = (SFPoint)sFPersistence.persist("Position", sFPoint, SFPoint.Persistor);
            sFPoint = this.amkp.aae(sFPoint, this.amkx.ovl());
            this.amkx.abk(sFPoint);
        }
        if (this.cxd(16)) {
            this.amkx.aaw(bl, false);
        }
        if (this.amkx instanceof ndu) {
            ndu ndu2 = (ndu)((Object)this.amkx);
            sFPersistence.persist("Window", ndu2);
        }
        if ((sFComponent = this.amkx.pdh()) instanceof ndu) {
            ndu ndu3 = (ndu)((Object)sFComponent);
            if (sFPersistence.isWriting()) {
                sFPersistence.persistObject("Component", null, null);
            }
            sFPersistence.persist("Component", ndu3);
        }
    }

    protected final boolean cxd(int n) {
        assert (nle.dym(n) == 1);
        return (this.amkq & n) != 0;
    }

    private void ahp(boolean bl) {
        this.amkp.oyx().aaa(bl, this.amku);
        if (this.cxd(128)) {
            this.amkp.mgb().aaa(bl, this.amkv);
        }
        if (this.amkr != null) {
            this.amkp.mfz().bcat.aaa(bl, this.amkr, this.amkt);
        }
    }
}

