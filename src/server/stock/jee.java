// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jee
extends hfa {
    private final gh jxd;
    private final gh jxe;
    private final eys ivo = new eys();
    private final hcz jxf = new bpx(this);
    private final hcz jxg = new bpv(this);
    private final kii baV = new bqg(this);
    private final kii Wd = new bqe(this);
    private boolean Initialized;
    private SFComponentQuestView$OutcomeEnum jxh;

    public jee(bcs bcs2, String string, SFPoint sFPoint, ffu ffu2) {
        super((hnf)bcs2, string, sFPoint, SFSize.llm, bcs2.end);
        duq duq2 = bcs2.kDZ;
        SFSize sFSize = new SFSize(81, 38);
        int n2 = 8;
        int n3 = 8;
        Object object = new SFSize(588, 401);
        Object object2 = new lzk(((SFSize)object).W, ((SFSize)object).H, "gui/quest_factions/qf_background.dds");
        eqi eqi2 = new att((hnf)bcs2, (String)null, new SFPoint(0, 0), (SFSize)object, (lzk)object2);
        this.c(eqi2);
        ((ifs)eqi2).b(SFColorRGBA.COLORSHIFT_NEUTRAL);
        object = bcs2.kDE;
        object2 = ffu2.aOu().h();
        eqi2 = new dck(bcs2, null, new SFPoint(28, 15), new SFSize(350, 24), (evp)object, (String)object2);
        this.c(eqi2);
        object = new SFSize(199, 283);
        object2 = ffu2.kS();
        eqi2 = new att((hnf)bcs2, (String)null, new SFPoint(385, 36), (SFSize)object, (lzk)object2);
        this.c(eqi2);
        ((ifs)eqi2).b(SFColorRGBA.COLORSHIFT_NEUTRAL);
        object = new SFSize(359, 256);
        object2 = new SFPoint(18, 39);
        eqi2 = new cvv(bcs2, null, (SFPoint)object2, (SFSize)object, bcs2.kEn, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Always);
        this.c(eqi2);
        bcd bcd2 = new bcd(bcs2, (String)null, ((SFSize)object).W - 38, ffu2);
        ((cvv)eqi2).akR().bPe().a(bcd2);
        object = new SFPoint(400, 346);
        this.jxd = new bua(bcs2, null, (SFPoint)object, sFSize, SFControlButton$Mode.Click, duq2, eab.eRn.h());
        this.jxd.eB().a(true, this.jxf);
        this.c(this.jxd);
        object = new SFPoint(400 + sFSize.W + n3, 346);
        this.jxe = new bua(bcs2, null, (SFPoint)object, sFSize, SFControlButton$Mode.Click, duq2, eab.eRo.h());
        this.jxe.eB().a(true, this.jxg);
        this.c(this.jxe);
        this.a(bcs2, ffu2);
        this.e(new SFSize(588, 401));
    }

    private void a(bcs bcs2, ffu ffu2) {
        int n2 = 320;
        int n3 = 17;
        int n4 = 10;
        int n5 = 64;
        int n6 = 64;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 8;
        int n12 = 18;
        int n13 = n2 + n6 - n12;
        int n14 = 40;
        dux dux2 = hsj.bvJ();
        for (bdy bdy2 : ffu2.aOy()) {
            Comparable comparable = dux2.pi(bdy2.ResourceType);
            aur aur2 = aur.gb(((fcv)comparable).getType());
            comparable = aur2.aDl();
            if (bdy2.jW > 0) {
                comparable = new ezl(bdy2.jW);
            }
            String string = ((hbe)comparable).h();
            SFSize sFSize = ((inm)aur2).kS().ang;
            if (sFSize.H > 60 || sFSize.W > 60) {
                sFSize = new SFSize(60, 60);
            }
            if (n9 > 4) {
                dkh.c(5, this.getClass().getSimpleName(), "makeRewards() : Text = " + string + ".No more slots for rewards.");
                assert (false);
                return;
            }
            n8 = n2 + (n6 / 2 - sFSize.H / 2);
            n7 = n9 == 0 ? n3 + (n5 / 2 - sFSize.W / 2) : n3 + n9 * (n5 + n4) + n5 / 2 - sFSize.W / 2;
            SFPoint sFPoint = new SFPoint(n7, n8);
            hgi hgi2 = new hgi(bcs2, null, sFPoint, sFSize, null, aur2, false, false, true);
            this.c(hgi2);
            if (bdy2.ResourceType != lft.laE) {
                n10 = String.valueOf(bdy2.jW).length();
                SFPoint sFPoint2 = null;
                n14 = n10 > 3 ? (n14 -= n11 * (n10 - 3)) : 40;
                sFPoint2 = n9 == 0 ? new SFPoint(n3 + n14, n13) : new SFPoint(n3 + n9 * (n5 + n4) + n14, n13);
                fow fow2 = new fow(this.fvt, null, sFPoint2, new SFSize(n10 * n11, n12), bcs2.kDu, string);
                this.c(fow2);
            }
            ++n9;
        }
    }

    public final SFComponentQuestView$OutcomeEnum bOV() {
        return this.jxh;
    }

    public final gve adY() {
        return this.ivo;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    private void a(SFComponentQuestView$OutcomeEnum sFComponentQuestView$OutcomeEnum) {
        assert (this.Initialized);
        assert (this.jxh == null);
        this.jxh = sFComponentQuestView$OutcomeEnum;
        this.ivo.aKM();
    }

    private void d(boolean bl2) {
        this.a(bl2, this.baV, 13, SFKeyModifier.SetOfNone);
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ boolean a(jee jee2) {
        return jee2.Initialized;
    }

    static /* synthetic */ void a(jee jee2, SFComponentQuestView$OutcomeEnum sFComponentQuestView$OutcomeEnum) {
        jee2.a(sFComponentQuestView$OutcomeEnum);
    }
}

