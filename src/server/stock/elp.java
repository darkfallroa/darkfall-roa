// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class elp
extends fbc {
    private final hcz bpj = new si(this);
    private final atr fqX;
    public final gzh fqY;
    private final boolean fqZ;
    private boolean Initialized;
    private fds[] fra = new fds[0];
    private int[] frb;
    private int frc;

    private bcs Xm() {
        return (bcs)this.fvt;
    }

    private lzk a(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return this.Xm().byg.arT;
            }
            case EXTRA_DAMAGE: {
                return this.Xm().byg.arU;
            }
            case FASTER_MISSILE: {
                return this.Xm().byg.arV;
            }
            case LONGER_MAX_TRAVEL: {
                return this.Xm().byg.arW;
            }
        }
        dkh.c(5, "SFComponentTreeOfSkills", "getExtensionTexture() Unhandled extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
        return lzk.lEn;
    }

    protected elp(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, atr atr2, boolean bl2, ge ge2) {
        this(bcs2, string, sFPoint, sFSize, atr2, bl2, new hkh(ge2, 2));
    }

    private elp(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, atr atr2, boolean bl2, gzh gzh2) {
        super((hnf)bcs2, string, sFPoint, sFSize, atr2.aj, gzh2, new int[]{250, 150});
        this.fqX = atr2;
        this.fqY = gzh2;
        this.fqZ = bl2;
        this.ke(false);
    }

    public final gzh aEl() {
        return (gzh)this.aJJ;
    }

    public final void qF(int n2) {
        int n3 = this.aJL.aEJ();
        int n4 = this.aJL.yw(0);
        int n5 = n3 - n4;
        n4 = n2 - n5;
        n4 = Math.max(n4, this.aJH.kLs.eeJ);
        this.aJL.bt(0, n4);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        for (int i2 = 0; i2 < this.fra.length; ++i2) {
            if (this.fra[i2] == null) continue;
            this.fra[i2].dispose();
            this.fra[i2] = null;
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void a(int n2, int n3, int n4, int n5) {
        assert (this.Initialized);
        assert (n3 >= 0 && n3 <= n5);
        assert (n2 >= 0 && n2 <= n4);
        int n6 = n4 - n2 + 1;
        int n7 = this.fra.length;
        if (n6 != n7) {
            for (int i2 = n6; i2 < n7; ++i2) {
                this.fra[i2].dispose();
                this.fra[i2] = null;
            }
            fds[] fdsArray = new fds[n6];
            System.arraycopy(this.fra, 0, fdsArray, 0, Math.min(n7, n6));
            this.fra = fdsArray;
        }
        int n8 = this.aJJ.getFieldCount();
        this.frb = new int[n8];
        this.frc = 0;
        for (int i3 = 1; i3 < this.frb.length; ++i3) {
            int n9;
            this.frb[i3] = n9 = this.a(SFDimension.HORIZONTAL, i3);
            this.frc += n9;
        }
        super.a(n2, n3, n4, n5);
    }

    @Override
    protected void c(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        assert (this.Initialized);
        assert (kax.Gm(n3 + n5));
        int n10 = n4 - n2;
        bie bie2 = (bie)this.et(n4);
        assert (bie2 != null);
        if (this.fra[n10] == null || !this.c(bie2).isAssignableFrom(this.fra[n10].getClass())) {
            if (this.fra[n10] != null) {
                this.fra[n10].dispose();
            }
            fds fds2 = this.b(bie2) ? new ilk(this, n10) : new abu(this, n10);
            this.fra[n10] = fds2;
        }
        this.frb[0] = n8 - this.frc;
        this.fra[n10].a(bie2, n2 + n10, n6, n7, this.frb, n8, n9);
    }

    protected int a(int n2, bie bie2) {
        int n3;
        assert (kax.Gm(n2));
        if (this.b(bie2)) {
            n3 = this.cM().byg.khC;
        } else {
            this.cM().byg.getClass();
            this.cM().byg.getClass();
            n3 = 10 + 40;
        }
        return n3;
    }

    protected final boolean b(bie bie2) {
        return !bie2.No();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private Class c(bie bie2) {
        return this.b(bie2) ? ilk.class : abu.class;
    }

    private void d(boolean bl2) {
        this.Ag().a(bl2, this.bpj);
    }

    static /* synthetic */ atr a(elp elp2) {
        return elp2.fqX;
    }

    static /* synthetic */ boolean b(elp elp2) {
        return elp2.fqZ;
    }

    static /* synthetic */ lzk a(elp elp2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        return elp2.a(sFSkillExtension$ExtensionType);
    }

    static /* synthetic */ boolean c(elp elp2) {
        return elp2.Initialized;
    }
}

