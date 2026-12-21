// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hwa
extends hus {
    private final kay aove;
    final iqt aovf;
    private final SFComponentText aovg;
    private boolean Initialized;
    private static final int aovh = 14;
    private static final SimpleDateFormat aovi = new SimpleDateFormat("yyyy-MM-dd");
    private static final long aovj = 86400000L;
    private static final long csfw = 630720000000L;
    private static final double aovk = 1.0;
    private final nkq aovl;
    private final ndk aovm = new hwb(this);
    private final ndk aovn = new hwc(this);
    private final ndk csfx = new hwd(this);
    private final ndk aovo = new rvv(this);
    private boolean aovp = false;

    public hwa(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        this(sFGuiDarkfall, string, sFPoint, sFGuiDarkfall.anpw);
    }

    private hwa(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hvf hvf2) {
        super(sFGuiDarkfall, string, sFPoint, SFSize.btwg, hvf2, new kea[]{new hvd(true), new hve(true), new jzq(true), new hva(true), new hvb(true)});
        this.aove = new kay((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg);
        this.aaz((SFComponent)this.aove);
        this.aovf = new iqt(sFGuiDarkfall, null, SFPoint.ZERO, this.aovo);
        this.aove.aal((SFComponent)this.aovf);
        this.aovg = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, this.aovf.ovu()), new SFSize(this.aovf.ovt(), 14), sFGuiDarkfall.awub, "");
        this.aove.aal((SFComponent)this.aovg);
        this.aovl = new nkq(sFGuiDarkfall.mfz().bcam, true);
        this.aovl.aiv(1.0);
        this.aak(this.mqa());
    }

    final SFSize mqa() {
        if (this.aovf == null) {
            return SFSize.btwg;
        }
        SFSize sFSize = this.aovf.ovl();
        return new SFSize(sFSize.W, sFSize.H + 14);
    }

    void mqb() {
        LocalCombatHud.hideAccountType(this.aovg);
    }

    private static String abn(long l) {
        long l2 = l / 1000L;
        long l3 = l2 / 3600L;
        long l4 = l2 % 3600L / 60L;
        long l5 = l2 % 60L;
        StringBuilder stringBuilder = new StringBuilder(8);
        if (l3 < 10L) {
            stringBuilder.append('0');
        }
        stringBuilder.append(l3).append(':');
        if (l4 < 10L) {
            stringBuilder.append('0');
        }
        stringBuilder.append(l4).append(':');
        if (l5 < 10L) {
            stringBuilder.append('0');
        }
        stringBuilder.append(l5);
        return stringBuilder.toString();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
        this.imx();
        this.mpb();
        this.bbh(false);
        this.agh(28, 6);
        this.agg(28, 19);
        this.agd(12, 12);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    public void lxy() {
        super.lxy();
    }

    public void lyq() {
        SFRectangle sFRectangle;
        assert (this.Initialized);
        if (!this.axfv.paf() && (sFRectangle = new SFRectangle(2, 2, 50, 50)).contains(this.ovk())) {
            this.mpg();
        }
        super.lyq();
    }

    public void lxz() {
        this.aovp = false;
        super.lxz();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        super.lzu();
    }

    public void lzw() {
        super.lzw();
        this.imx();
    }

    void imx() {
        this.aak(this.mqa());
        this.mqb();
    }

    protected SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    private void bat(boolean bl) {
        this.lyu().aofz.oej().aaa(bl, (ndm)this.aovm);
        this.lyu().crkm.ymt().aaa(bl, (ndm)this.csfx);
        this.aovl.slb().aaa(bl, (ndm)this.aovn);
        if (bl) {
            if (!this.aovl.sla()) {
                this.aovl.aiw(1.0);
            }
        } else if (this.aovl.sla()) {
            this.aovl.slc();
        }
    }
}

