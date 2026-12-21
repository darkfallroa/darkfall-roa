// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hfd
extends hfa {
    private final kqn hWn;
    private final bfc hWo;
    private final bfc hWp;
    private final bfc hWq;
    private final cpi hWr;
    private final bfc hWs;
    private final bfc hWt;
    private final bfc hWu;
    private final hcz amO = new hqb(this);
    private boolean Initialized;

    public hfd(bcs bcs2, String string, SFPoint sFPoint, int n2, kqn kqn2) {
        this(bcs2, string, sFPoint, n2, bcs2.kEz, kqn2);
    }

    private hfd(bcs bcs2, String string, SFPoint sFPoint, int n2, tu tu2, kqn kqn2) {
        super((hnf)bcs2, string, sFPoint, new SFSize(n2, 1000), tu2);
        this.hWn = kqn2;
        int n3 = tu2.Rc.X;
        int n4 = tu2.Rc.Y;
        int n5 = 22;
        int n6 = 10;
        int n7 = 140;
        int n8 = this.getWidth() - (tu2.Rc.X * 2 + n7 + tu2.Rd.X);
        this.hWo = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5), bcs2.gkd, kqn2.ceB(), "Catch Exceptions");
        this.c(this.hWo);
        this.hWp = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4 += this.hWo.getHeight() + n6), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5), bcs2.gkd, kqn2.ceC(), "Full Gui Debug");
        this.c(this.hWp);
        this.hWq = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4 += this.hWp.getHeight() + n6), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5), bcs2.gkd, kqn2.ceD(), "Yield Enabled");
        this.c(this.hWq);
        this.hWr = new cpi(this.fvt, null, new SFPoint(n3 + n7 / 2, n4 += this.hWq.getHeight() + n6), new SFSize(n7 / 2, n5), bcs2.kEI, kqn2.ceF(), 0, 1.0);
        this.c(this.hWr);
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3 += n7 + tu2.Rd.X, n4), new SFSize(n8, n5), bcs2.kDF, "Yield Milliseconds");
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.hWs = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4 += this.hWr.getHeight() + n6), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5), bcs2.gkd, kqn2.ceG(), "Dump 2D Requests");
        this.c(this.hWs);
        n3 = tu2.Rc.X;
        this.hWt = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4 += this.hWs.getHeight() + n6), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5), bcs2.gkd, kqn2.ceH(), "Precreate Browsers");
        this.c(this.hWt);
        n3 = tu2.Rc.X;
        this.hWu = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4 += this.hWt.getHeight() + n6), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5), bcs2.gkd, kqn2.ceE(), "Display Bandwidth");
        this.c(this.hWu);
        n3 = tu2.Rc.X;
        bpb bpb2 = new bpb(this.fvt, "test", new SFPoint(tu2.Rc.X + n7 - bcs2.gkd.ftk.ang.W, n4 += this.hWu.getHeight() + n6), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n8, n5 * 4), bcs2.kEp, 1000);
        this.c(bpb2);
        n3 = tu2.Rc.X;
        bpb2.Uy().iJ("When the ancient Greeks had questions or problems that were worrying them, they would often turn to one of their gods for answers by consulting an oracle.\r\n\r\nThe word \"oracle\" has several meanings. It can refer to the god's answer, to the shrine the worshippers went to when seeking advice, or to a person through whom the god communicated, usually in the form of cryptic verse. (The words \"oracular\" and \"oracle\" trace back to the Latin verb \"orare,\" which means \"to speak.\")\r\nToday, \"oracle\" can simply mean an authoritative pronouncement or a person who makes such pronouncements (\"a designer who is an oracle of fashion\"). The related adjective \"oracular\" is used in similar contexts (\"a designer who is the oracular voice of fashion\").");
        this.aJ(n2, n4 += bpb2.getHeight() + n6);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.oY();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void nh() {
        super.nh();
        this.oY();
    }

    private void oY() {
        boolean bl2 = this.hWn.ceD().getValue();
        this.hWr.pv(!bl2);
    }

    private void d(boolean bl2) {
        this.hWn.gO().a(bl2, this.amO);
    }
}

