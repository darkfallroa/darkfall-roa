// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class eqn
implements djv {
    public static final int fvU = 1;
    public static final int fvV = 2;
    public static final int fvW = 4;
    public static final int fvX = 8;
    public static final int fvY = 16;
    public static final int fvZ = 32;
    public static final int fwa = 64;
    public static final int fwb = 128;
    public static final int fwc = 256;
    public static final int fwd = 512;
    public static final xr bK = xr.Xf;
    public final String bup;
    public final String buq;
    protected final bcs Ud;
    protected final int fwe;
    private final cef buw;
    public final hcz fwf = new kbe(this);
    private final fak aEG = new kbd(this);
    private final hcz fwg = new kay(this);
    private final hcz fju = new kaw(this);
    private boolean bO;
    private egc fwh;
    private final fbp fwi = new fbp();

    public eqn(bcs bcs2, String string, String string2, int n2, cef cef2) {
        assert (bcs2 != null);
        assert (string == null || string.length() > 0);
        assert (string2 != null);
        assert (eoq.ij(string2));
        assert ((n2 & 0x100) == 0 || (n2 & 0x10) != 0);
        assert ((n2 & 0x20) == 0 || (n2 & 0x100) != 0);
        this.Ud = bcs2;
        this.bup = string;
        this.buq = string2;
        this.fwe = n2;
        this.buw = cef2;
        this.bO = true;
        this.aD(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final egc aGP() {
        assert (this.fwh != null);
        return this.fwh;
    }

    public final boolean aGQ() {
        return this.fwh != null;
    }

    public final void aGR() {
        if (this.aGQ()) {
            egc egc2 = this.aGP();
            if (egc2.isFocusOwner()) {
                return;
            }
            egc2.aGt();
        } else {
            this.hA(true);
        }
    }

    public final void hz(boolean bl2) {
        boolean bl3;
        boolean bl4 = bl3 = this.aGQ() && (this.Ud.IY() || this.hasAttribute(256) && this.aGP().aBV());
        if (bl3) {
            if (!this.Ud.IY() && this.aGQ()) {
                this.aGP().g(false, true);
            }
            this.hA(false);
        } else {
            this.hA(true);
            if (!this.Ud.IY()) {
                if (this.aGQ()) {
                    this.aGP().g(true, true);
                } else {
                    this.fwi.c(SFPersistentStore$Direction.OUTPUT).persist("Sticky", true);
                }
            }
        }
    }

    public final void aGS() {
        assert (!this.aGQ());
        this.hA(true);
    }

    public final void aGT() {
        assert (this.aGQ());
        this.hA(false);
    }

    public final void hA(boolean bl2) {
        if (bl2 == this.aGQ()) {
            return;
        }
        this.aC(bl2);
        if (bl2 && this.fwh != null) {
            this.e(SFPersistentStore$Direction.INPUT);
            if (!this.hasAttribute(512)) {
                this.fwh.aGt();
            }
            if (this.hasAttribute(64) && !this.Ud.IZ()) {
                this.Ud.c(true, true);
            }
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        return this.a(sFPersistence);
    }

    public String toString() {
        return null;
    }

    protected abstract egc jT();

    protected boolean a(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            sFPersistence.persist("Window", this.fwi);
        }
        if (sFPersistence.isWriting() && this.aGQ()) {
            this.e(SFPersistentStore$Direction.OUTPUT);
        }
        boolean bl2 = this.hasAttribute(1);
        if (this.hasAttribute(2)) {
            if (sFPersistence.isWriting()) {
                bl2 = this.aGQ();
            }
            bl2 = sFPersistence.persist("IsOpen", bl2);
        }
        if (sFPersistence.isReading() && bl2 && !this.aGQ()) {
            this.aBh();
        }
        if (sFPersistence.isReading() && this.aGQ()) {
            this.e(SFPersistentStore$Direction.INPUT);
        }
        if (sFPersistence.isWriting()) {
            sFPersistence.persist("Window", this.fwi);
        }
        return sFPersistence.isReading();
    }

    protected void aC(boolean bl2) {
        assert (bl2 == !this.aGQ());
        if (bl2) {
            this.fwh = this.jT();
            this.Ud.bAF.c(this.fwh);
            this.Ud.bAF.a((eqi)this.fwh, 0.0f);
        } else {
            this.e(SFPersistentStore$Direction.OUTPUT);
            this.fwh.remove();
            this.fwh = null;
        }
    }

    protected void ah() {
        assert (this.bO);
        if (this.aGQ()) {
            this.hA(false);
        }
        this.aD(false);
        this.bO = false;
    }

    protected void aBh() {
        this.aC(true);
    }

    protected void Sm() {
        if (this.hasAttribute(128) && this.aGQ() && !this.Ud.IY()) {
            this.hA(false);
        }
    }

    private void e(SFPersistentStore$Direction sFPersistentStore$Direction) {
        this.j(this.fwi.c(sFPersistentStore$Direction));
    }

    private void j(SFPersistence sFPersistence) {
        eqi eqi2;
        boolean bl2;
        if (this.hasAttribute(16) && this.hasAttribute(256)) {
            bl2 = this.hasAttribute(32);
            if (sFPersistence.isWriting()) {
                bl2 = this.fwh.aBV();
            }
            bl2 = sFPersistence.persist("Sticky", bl2);
            this.fwh.g(bl2, false);
        }
        bl2 = true;
        if (this.hasAttribute(16) && !(bl2 = this.fwh.aBX())) {
            this.fwh.h(true, false);
            assert (this.fwh.aBX());
        }
        if (this.hasAttribute(8)) {
            SFSize sFSize = this.fwh.getSize();
            sFSize = (SFSize)sFPersistence.persist("Size", sFSize, SFSize.Persistor);
            this.fwh.e(sFSize);
        }
        float f2 = this.fwh.aBY();
        f2 = sFPersistence.persist("Opacity", f2);
        this.fwh.fx(f2);
        if (this.hasAttribute(4)) {
            SFPoint sFPoint = this.fwh.aFX();
            sFPoint = this.Ud.d(sFPoint, this.fwh.getSize());
            sFPoint = (SFPoint)sFPersistence.persist("Position", sFPoint, SFPoint.Persistor);
            sFPoint = this.Ud.e(sFPoint, this.fwh.getSize());
            this.fwh.x(sFPoint);
        }
        if (this.hasAttribute(16)) {
            this.fwh.h(bl2, false);
        }
        if (this.fwh instanceof djv) {
            djv djv2 = (djv)((Object)this.fwh);
            sFPersistence.persist("Window", djv2);
        }
        if ((eqi2 = this.fwh.bTL()) instanceof djv) {
            djv djv3 = (djv)((Object)eqi2);
            if (sFPersistence.isWriting()) {
                sFPersistence.persistObject("Component", null, null);
            }
            sFPersistence.persist("Component", djv3);
        }
    }

    protected final boolean hasAttribute(int n2) {
        assert (eoq.rc(n2) == 1);
        return (this.fwe & n2) != 0;
    }

    private void aD(boolean bl2) {
        this.Ud.aDt().a(bl2, this.fwg);
        if (this.hasAttribute(128)) {
            this.Ud.IW().a(bl2, this.fju);
        }
        if (this.buw != null) {
            this.Ud.cN().gN.a(bl2, this.buw, this.aEG);
        }
    }

    static /* synthetic */ boolean a(eqn eqn2) {
        return eqn2.bO;
    }

    static /* synthetic */ cef b(eqn eqn2) {
        return eqn2.buw;
    }
}

