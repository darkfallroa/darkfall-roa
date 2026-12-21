// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cgz
extends esw {
    private dll iL = null;
    private bnk dDY = null;
    private fk dDZ = null;
    private static String dEa = "waw/hum_u_eye_l_01.xml";
    private static String dEb = "waw/hum_u_eye_r_01.xml";
    private SFGUID el = null;
    private SFGUID eo = null;
    private SFGUID dEc = null;
    private SFGUID dEd = null;
    private boolean en = false;
    private boolean ek = false;
    private boolean dEe = false;
    private int dEf = 0;
    private int dEg = -1;
    private boolean dEh = false;
    private boolean dEi = false;

    public dll dy() {
        return this.iL;
    }

    public void a(dll dll2) {
        this.iL = dll2;
        this.dDZ.a(this.iL);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dDZ = new fk();
        this.dDZ.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.dDZ);
    }

    public void doTick(SFGameTime sFGameTime) {
        this.y(sFGameTime);
        this.x(sFGameTime);
        this.dDZ.doTick(sFGameTime);
    }

    public final void e(boolean bl2) {
        if (this.dEi) {
            return;
        }
        if (bl2) {
            if (this.el != null && this.eo != null) {
                return;
            }
            this.bs();
        } else {
            if (this.el == null && this.eo == null) {
                return;
            }
            this.bt();
        }
    }

    private void x(SFGameTime sFGameTime) {
        if (!this.dEe || this.dEh) {
            return;
        }
        assert (this.iL.bu() instanceof igg);
        igg igg2 = (igg)this.iL.bu();
        igo igo2 = igg2.bEk();
        if (igo2 == null) {
            return;
        }
        if (igo2.iQE == null) {
            return;
        }
        int n2 = byg.ks(igo2.iQE.fm());
        int n3 = 666;
        if (igo2.iQF != null) {
            n3 = byg.ks(igo2.iQF.fm());
        }
        int n4 = -1;
        switch (n2) {
            case 65536: 
            case 131072: 
            case 327680: 
            case 655360: 
            case 0x140000: 
            case 0x150000: {
                n4 = 0;
                break;
            }
            case 393216: {
                n4 = 3;
                break;
            }
            case 196608: 
            case 262144: 
            case 524288: 
            case 589824: 
            case 720896: 
            case 786432: 
            case 917504: {
                n4 = 1;
                break;
            }
            case 851968: {
                n4 = 1;
                break;
            }
            default: {
                n4 = 1;
            }
        }
        if (igo2.iQF != null) {
            int n5 = byg.ks(igo2.iQF.fk());
            if (sFGameTime.TotalTime < igo2.iQH + (double)igo2.iQF.fl() || igo2.iQF.isLooping()) {
                switch (n5) {
                    case 0x1000000: 
                    case 0x3000000: 
                    case 0x4000000: 
                    case 0x6000000: {
                        n4 = 1;
                        break;
                    }
                    case 0x2000000: {
                        n4 = 2;
                        break;
                    }
                }
            }
        }
        this.dEg = n4;
        this.dDY.iD(n4);
        this.dDY.doTick(sFGameTime);
    }

    private void y(SFGameTime sFGameTime) {
        if (this.dEe || this.dEh) {
            return;
        }
        if (this.en && this.ek && sFGameTime.TickCount > this.dEf) {
            this.aea();
        }
    }

    private void aea() {
        this.dDY = new bnk();
        this.dDY.setGUID(this.MessageDelegator.DT());
        if (this.el == null) {
            return;
        }
        if (this.eo == null) {
            return;
        }
        this.dDY.dx(this.el);
        this.dDY.dz(this.eo);
        this.dDY.dy(this.dEc);
        this.dDY.dA(this.dEd);
        this.MessageDelegator.a(this.dDY);
        this.dDY.Tl();
        this.dEe = true;
    }

    private void bs() {
        int n2 = this.iL.br();
        dEa = igs.CD(n2);
        dEb = igs.CE(n2);
        this.el = this.MessageDelegator.DT();
        this.eo = this.MessageDelegator.DT();
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        assert (adf2 != null);
        adf2.dh(1);
        adf2.di(64);
        adf2.aH(true);
        adf2.bt(dEa);
        adf2.c(this.el);
        adf2.setObjectType(0);
        adf2.i(this.getGUID());
        adf2.bD("");
        adf2.bC("");
        this.MessageDelegator.a(adf2);
        adf2 = (adf)this.MessageDelegator.eh(1);
        assert (adf2 != null);
        adf2.dh(1);
        adf2.di(64);
        adf2.aH(true);
        adf2.bt(dEb);
        adf2.c(this.eo);
        adf2.setObjectType(0);
        adf2.i(this.getGUID());
        adf2.bD("");
        adf2.bC("");
        this.MessageDelegator.a(adf2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 1: {
                exm exm2 = (exm)sFResourceResponseBase;
                if (exm2.aj().equals(this.el)) {
                    if (exm2.getResult() != 0) {
                        return;
                    }
                    Map map2 = ezk.iG(this.iL.bu().getFileName());
                    assert (map2 != null);
                    dqc dqc2 = (dqc)map2.get("AttachPoint_Left Eye");
                    if (dqc2 == null) {
                        return;
                    }
                    this.ek = true;
                    this.dEc = this.MessageDelegator.DT();
                    hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
                    hgf2.ze(1);
                    hgf2.bU(dqc2.getRotation());
                    hgf2.bT(dqc2.kD());
                    hgf2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                    hgf2.b(false);
                    hgf2.G(this.dEc);
                    hgf2.ac(false);
                    hgf2.bh(this.iL.cp());
                    hgf2.bi(this.el);
                    hgf2.bd(dqc2.oo());
                    hgf2.i(this.getGUID());
                    hgf2.ey(true);
                    hgf2.i(this.getGUID());
                    this.MessageDelegator.a(hgf2);
                    this.dEf = this.MessageDelegator.yx().TickCount + 2;
                    break;
                }
                if (!exm2.aj().equals(this.eo)) break;
                if (exm2.getResult() != 0) {
                    return;
                }
                Map map3 = ezk.iG(this.iL.bu().getFileName());
                assert (map3 != null);
                dqc dqc3 = (dqc)map3.get("AttachPoint_Right Eye");
                if (dqc3 == null) {
                    return;
                }
                this.en = true;
                this.dEd = this.MessageDelegator.DT();
                hgf hgf3 = (hgf)this.MessageDelegator.ef(775);
                hgf3.ze(1);
                hgf3.bU(dqc3.getRotation());
                hgf3.bT(dqc3.kD());
                hgf3.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                hgf3.b(false);
                hgf3.G(this.dEd);
                hgf3.ac(false);
                hgf3.bh(this.iL.cp());
                hgf3.bi(this.eo);
                hgf3.bd(dqc3.oo());
                hgf3.i(this.getGUID());
                hgf3.ey(false);
                hgf3.i(this.getGUID());
                hgf3.mP(true);
                this.MessageDelegator.a(hgf3);
                this.dEf = this.MessageDelegator.yx().TickCount + 2;
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        this.bt();
        this.MessageDelegator.bv(this.dDZ.getGUID());
    }

    private void bt() {
        jad jad2;
        if (this.dDY != null) {
            this.dDY.Tm();
            this.MessageDelegator.bv(this.dDY.getGUID());
        }
        if (this.el != null) {
            jad2 = (dyu)this.MessageDelegator.ef(1026);
            assert (jad2 != null);
            ((cxd)jad2).c(this.el);
            jad2.i(this.getGUID());
            ((dyu)jad2).eE(dyu.aMk);
            this.MessageDelegator.a(jad2);
        }
        if (this.eo != null) {
            jad2 = (dyu)this.MessageDelegator.ef(1026);
            assert (jad2 != null);
            ((cxd)jad2).c(this.eo);
            jad2.i(this.getGUID());
            ((dyu)jad2).eE(dyu.aMk);
            this.MessageDelegator.a(jad2);
        }
        if (this.dEc != null) {
            jad2 = (hgf)this.MessageDelegator.ef(775);
            ((hgf)jad2).ze(2);
            ((age)jad2).G(this.dEc);
            jad2.i(this.getGUID());
            jad2.mP(true);
            this.MessageDelegator.a(jad2);
        }
        if (this.dEd != null) {
            jad2 = (hgf)this.MessageDelegator.ef(775);
            ((hgf)jad2).ze(2);
            ((age)jad2).G(this.dEd);
            jad2.i(this.getGUID());
            jad2.mP(true);
            this.MessageDelegator.a(jad2);
        }
        this.dDY = null;
        this.en = false;
        this.ek = false;
        this.dEe = false;
        this.dEf = 0;
        this.dEg = -1;
        this.el = null;
        this.eo = null;
        this.dEc = null;
        this.dEd = null;
        this.dEh = true;
    }

    public void aeb() {
        this.dEi = true;
        this.bt();
    }
}

