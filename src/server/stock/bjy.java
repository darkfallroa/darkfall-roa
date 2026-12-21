// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class bjy
extends gra
implements fal {
    private final SFSize cwU = new SFSize(250, 65);
    private final SFSize cwV = new SFSize(0, 75);
    private final SFSize os = new SFSize(15, 20);
    private static final int cwW = 4;
    private jvn cwX;
    private bpb cwY;
    private bpb cwZ;
    private int cxa;
    private int cxb;
    private boolean Initialized;
    private final hcz cxc = new gsf(this);
    private final kii bjK = new gse(this);
    private final hcz cxd = new gsi(this);
    private final hcz cxe = new gsh(this);
    private final hcz cxf = new gsk(this);
    private final hcz cxg = new gsj(this);
    private final hcz cxh = new gsm(this);

    public bjy(fna fna2, SFPoint sFPoint) {
        super(fna2, "", sFPoint, new SFSize(cvh.ebn.ang.W, fna2.iqK.getSize().H - 40), bjy.OU());
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        int n2 = this.cwU.W;
        int n3 = this.cwU.H;
        int n4 = this.cwV.H;
        int n5 = 150;
        int n6 = 24;
        Object object = new SFSize(280, 50);
        Object object2 = new SFPoint(140, 12);
        Object object3 = new dck(this.fvt, "", (SFPoint)object2, (SFSize)object, ((fna)this.fvt).giF, "Choose character name");
        this.c((eqi)object3);
        object = ((fna)this.fvt).w(5, true);
        ((jyi)object).a(this);
        this.OV().giY.c((eqi)object);
        object2 = null;
        object3 = new SFSize(150, 50);
        SFPoint sFPoint = new SFPoint(n2, n3);
        eqi eqi2 = new dck(this.fvt, "", sFPoint, (SFSize)object3, ((fna)this.fvt).giE, imk.iWz.h());
        this.c(eqi2);
        object3 = this.OT().kEo.Tq.ewK.Tl;
        int n7 = ((iri)object3).bIv() + ((iri)object3).bIx();
        object2 = new SFRectangle(n2, n3 + this.os.H, n5, 16 + n7);
        this.cwY = new bpb(this.fvt, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), this.OT().kEo, 20);
        this.c(this.cwY);
        n2 = n2 + 4 + 15;
        object2 = new SFRectangle(n2, (n3 += 26) + this.os.H, n5 - 30, n6);
        eqi2 = new bua(this.fvt, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), SFControlButton$Mode.Click, this.OT().kEa, imk.iWB.h());
        ((gh)eqi2).eB().a(true, this.cxe);
        this.c(eqi2);
        n2 = this.cwU.W;
        object3 = new SFSize(200, 50);
        SFPoint sFPoint2 = new SFPoint(n2, n3 += n4);
        eqi2 = new dck(this.fvt, "", sFPoint2, (SFSize)object3, ((fna)this.fvt).giE, imk.iWA.h());
        this.c(eqi2);
        object3 = this.OT().kEo.Tq.ewK.Tl;
        int n8 = ((iri)object3).bIv() + ((iri)object3).bIx();
        object2 = new SFRectangle(n2, n3 + this.os.H, n5, 16 + n8);
        this.cwZ = new bpb(this.fvt, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), this.OT().kEo, 20);
        this.c(this.cwZ);
        n2 = n2 + 4 + 15;
        object2 = new SFRectangle(n2, (n3 += 26) + this.os.H, n5 - 30, n6);
        eqi2 = new bua(this.fvt, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), SFControlButton$Mode.Click, this.OT().kEa, imk.iWB.h());
        ((gh)eqi2).eB().a(true, this.cxd);
        this.c(eqi2);
        n2 = this.cwU.W;
        n3 = n3 + n4 - 20;
        object2 = new SFRectangle(n2, n3 + this.os.H, n5, n6);
        object3 = new bua(this.fvt, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), SFControlButton$Mode.Click, this.OT().kEa, imk.iWC.h());
        ((gh)object3).eB().a(true, this.cxc);
        this.c((eqi)object3);
        this.d(true);
    }

    public String OR() {
        return this.cwY.Uy().Dq();
    }

    public void dT(String string) {
        this.cwY.Uy().iJ(string);
    }

    public String OS() {
        return this.cwZ.Uy().Dq();
    }

    public void dU(String string) {
        this.cwZ.Uy().iJ(string);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private fna OT() {
        return (fna)this.fvt;
    }

    private static lty OU() {
        return new lty(cvh.ebn, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    private void d(boolean bl2) {
        this.aFU().a(bl2, this.cxf);
        this.a(bl2, this.bjK, 9, SFKeyModifier.SetOfNone);
        this.cwZ.aFR().a(bl2, this.cxg);
        this.cwY.aFR().a(bl2, this.cxh);
    }

    public void a(jvn jvn2) {
        this.cwX = jvn2;
    }

    public void ig(int n2) {
        this.cxb = n2;
    }

    public void ih(int n2) {
        this.cxa = n2;
    }

    @Override
    public void ii(int n2) {
        Object object;
        hcb[] hcbArray = null;
        if ((n2 & 0xFF) == 4) {
            hcbArray = new hcb[2];
            object = new hcb();
            ((hcb)object).h(dyd.eKy);
            ((hcb)object).ai(this.OR());
            hcbArray[0] = object;
            hcb hcb2 = new hcb();
            hcb2.h(dyd.eKz);
            hcb2.ai(this.OS());
            hcbArray[1] = hcb2;
            String string = null;
            switch (ehz.a(this.OR(), this.OS(), hip.acL, null)) {
                case AlreadyInUse: {
                    string = imk.iWY.h();
                    break;
                }
                case ContainsReservedWord: {
                    string = imk.iWX.h();
                    break;
                }
                case InvalidCharacters: {
                    string = imk.iWU.h();
                    break;
                }
                case NotLongEnough: {
                    string = imk.iWV.h();
                    break;
                }
                case ServerError: {
                    string = imk.iXa.h();
                    break;
                }
                case TooLong: {
                    string = imk.iWW.h();
                    break;
                }
                case TooManyDigits: {
                    string = imk.iWZ.h();
                    break;
                }
            }
            if (string != null) {
                this.OT().jj(string);
                return;
            }
        }
        object = (bdg)this.OT().fbb.fq.kyT.bR(14341);
        ((bdg)object).he(n2);
        ((bdg)object).a(hcbArray);
        ((SFMessageBase)object).hD(bvd.cZq);
        this.OT().fbb.fq.kyU.l(object);
    }

    protected final fna OV() {
        return (fna)this.fvt;
    }

    static /* synthetic */ boolean a(bjy bjy2) {
        return bjy2.Initialized;
    }

    static /* synthetic */ fna b(bjy bjy2) {
        return bjy2.OT();
    }

    static /* synthetic */ bpb c(bjy bjy2) {
        return bjy2.cwY;
    }

    static /* synthetic */ bpb d(bjy bjy2) {
        return bjy2.cwZ;
    }

    static /* synthetic */ int e(bjy bjy2) {
        return bjy2.cxa;
    }

    static /* synthetic */ jvn f(bjy bjy2) {
        return bjy2.cwX;
    }

    static /* synthetic */ int g(bjy bjy2) {
        return bjy2.cxb;
    }
}

