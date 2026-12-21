// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class pb
extends jfm {
    private kcx Kf = new kcx(this);
    private fwj Kg = null;
    private fwj Kh = null;
    private boolean Ki = false;
    private double Kj = 0.0;
    private double Kk = 60.0;
    private double Kl = 0.0;
    private boolean Km = false;
    private boolean Kn = false;
    private double Ko = 1.0;
    private double Kp = 0.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        String string;
        super.doTick(sFGameTime);
        if (this.Kh == null) {
            return;
        }
        if (lft.JN(this.Kh.br()) && (this.lH() || this.lJ() || this.lK()) && (string = this.getDisplayName()) != null) {
            this.Kh.kg(string);
            this.T(false);
        }
    }

    public int lB() {
        double d2;
        if (!this.Xw() || !this.isEnabled()) {
            return 1;
        }
        if (this.jxX == null || this.jxX.aiv() == null) {
            return 0;
        }
        if (this.Kl != 0.0 && (d2 = this.MessageDelegator.yx().TotalTime) < this.Kl + this.Kk) {
            return 3;
        }
        if (this.lK() && (d2 = this.MessageDelegator.yx().TotalTime) < this.Kj + 3600.0) {
            return 11;
        }
        return 6;
    }

    public String getDisplayName() {
        if (this.Kh == null || this.MessageDelegator == null) {
            return "";
        }
        String string = lft.Jo(this.Kh.br()).h();
        switch (this.lB()) {
            case 1: {
                this.U(false);
                this.V(false);
                return string + " Inactive";
            }
            case 0: {
                this.U(false);
                this.V(false);
                return string + " No owner";
            }
            case 3: {
                if (this.MessageDelegator.yx().TotalTime < this.Kp + this.Ko) {
                    return null;
                }
                double d2 = this.Kl + this.Kk - this.MessageDelegator.yx().TotalTime;
                if (d2 <= 0.0) {
                    this.U(false);
                    this.T(false);
                    return string + " Active";
                }
                this.Kp = this.MessageDelegator.yx().TotalTime;
                return string + " Recharging " + (int)Math.ceil(d2);
            }
            case 11: {
                if (this.MessageDelegator.yx().TotalTime < this.Kj + this.Ko) {
                    return null;
                }
                long l2 = (long)(this.Kj + 3600.0 - this.MessageDelegator.yx().TotalTime);
                if (l2 <= 0L) {
                    this.V(false);
                    this.T(false);
                    return string + " Active";
                }
                this.Kp = this.MessageDelegator.yx().TotalTime;
                String string2 = String.format("%d min, %d sec", TimeUnit.MILLISECONDS.toMinutes(l2 *= 1000L), TimeUnit.MILLISECONDS.toSeconds(l2) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(l2)));
                return string + " Restoring " + string2;
            }
            case 6: {
                this.U(false);
                this.V(false);
                return string + " Active";
            }
        }
        return "Unknown State";
    }

    public void bF(int n2) {
        if (n2 == 0) {
            this.Kk = 60.0;
            return;
        }
        if (n2 == 1) {
            this.Kk = 45.0;
            return;
        }
        if (n2 == 2) {
            this.Kk = 30.0;
            return;
        }
        assert (false) : "Level :" + n2;
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            case 19458: {
                this.a((hgk)sFMessageBase);
                break;
            }
            case 7965: 
            case 7982: 
            case 11107: 
            case 12811: 
            case 13887: 
            case 18180: 
            case 18703: 
            case 18736: 
            case 24582: {
                this.Kf.L(sFMessageBase);
                break;
            }
            default: {
                return false;
            }
        }
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19458: {
                this.a((hgk)sFMessageBase);
                break;
            }
            case 7965: 
            case 7982: 
            case 11107: 
            case 12812: 
            case 13887: 
            case 18180: 
            case 18703: 
            case 18736: 
            case 24582: {
                this.Kf.L(sFMessageBase);
            }
        }
    }

    @Override
    protected void n(int n2, int n3) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "createStructure(): MessageDelegator is null");
            assert (false);
            return;
        }
        if (this.jxW == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "createStructure(): ElementInfo is null");
            assert (false);
            return;
        }
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.S(n2);
        hyl2.j(n3);
        hyl2.ep(true);
        hyl2.setPosition(this.jxW.getPosition());
        hyl2.setRotation(this.jxW.getRotation());
        hyl2.eu(this.getGUID());
        this.MessageDelegator.w(hyl2);
    }

    @Override
    protected void a(hgk hgk2) {
        if (hgk2.hXb == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "handleBuildingCreateResponse(): Building is null");
            this.jxV = true;
            assert (false);
            return;
        }
        if (hgk2.Xd == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "handleBuildingCreateResponse(): BuildingGUID is null");
            this.jxV = true;
            assert (false);
            return;
        }
        if (lft.JP(hgk2.hXb.br())) {
            if (hgk2.ac() < jya) {
                super.a(hgk2);
                return;
            }
            this.jxV = true;
            if (hgk2.ac() == jyb) {
                this.b(hgk2);
                return;
            }
            if (hgk2.ac() == jya) {
                if (this.Kh == null) {
                    dkh.c(5, "SFTeleportationChamberStructure", "handleBuildingCreateResponse(): ExternalBuildingServer is null");
                    assert (false);
                    return;
                }
                this.a(this.Kh);
                this.Kh = null;
                this.acg = null;
            }
            this.Kh = hgk2.bpJ();
            this.acg = this.Kh;
            this.Kh.c(this);
            this.bF(this.bda());
            if (hgk2.ac() == jyd) {
                this.bPs();
                this.Kh.jo();
                this.bPt();
                if (lft.JN(this.Kh.br())) {
                    this.bG(jyc);
                }
            } else {
                this.bBS();
                this.Kh.jo();
            }
            if (hgk2.ac() != jyd) {
                this.a(this.acg, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
            }
            return;
        }
        this.Kg = hgk2.bpJ();
        SFVector3 sFVector3 = this.jxW.getPosition();
        this.Kg.bu().setPosition(sFVector3);
        this.Kg.bu().setRotation(this.jxW.getRotation());
        this.MessageDelegator.a(this.Kg);
        this.Kg.jo();
        this.Kg.c(this);
    }

    @Override
    protected void lC() {
        super.lC();
        if (this.Kh == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "notifyAnimationUpDone(): ExternalBuildingServer is null");
            assert (false);
            return;
        }
        if (lft.JN(this.Kh.br())) {
            this.bG(jyc);
            this.T(true);
        } else {
            this.T(true);
        }
    }

    @Override
    protected void lD() {
        super.lD();
        this.T(true);
    }

    @Override
    protected void lE() {
        if (this.Kg == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "startAnimatingDown(): InternalBuildingServer is null");
            assert (false);
            return;
        }
        this.a(this.Kg);
        this.Kg = null;
        super.lE();
        this.T(true);
    }

    private void bG(int n2) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "createPortal(): MessageDelegator is null");
            assert (false);
            return;
        }
        if (this.jxW == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "createPortal(): ElementInfo is null");
            assert (false);
            return;
        }
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.S(lft.JQ(this.Kh.br()));
        hyl2.j(n2);
        hyl2.ep(true);
        hyl2.setPosition(this.jxW.getPosition());
        hyl2.setRotation(this.jxW.getRotation());
        hyl2.eu(this.getGUID());
        this.MessageDelegator.w(hyl2);
    }

    private void b(hgk hgk2) {
        if (hgk2.bpJ() == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "changeStructureDamage(): Message.Building is null");
            assert (false);
            return;
        }
        super.s(hgk2.bpJ());
        this.Kh = hgk2.bpJ();
        this.Kh.c(this);
        this.Kh.c(this);
        this.Kh.jo();
    }

    @Override
    public void lF() {
        super.lF();
    }

    @Override
    public void lG() {
        if (this.Kg != null) {
            this.a(this.Kg);
            this.Kg = null;
        }
        if (this.Kh != null) {
            this.Kh = null;
        }
        super.lG();
    }

    @Override
    protected void disable() {
        super.disable();
        this.T(true);
    }

    @Override
    protected void a(gcu gcu2) {
        if (gcu2 == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "removeStructure(): PO is null");
            assert (false);
            return;
        }
        if (!(gcu2 instanceof fwj)) {
            dkh.c(5, "SFTeleportationChamberStructure", "removeStructure(): PO isn't SFBuildingServer but " + gcu2);
            assert (false);
            return;
        }
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFTeleportationChamberStructure", "removeStructure(): MessageDelegator is null");
            assert (false);
            return;
        }
        fwj fwj2 = (fwj)gcu2;
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWB);
        cjx2.aw(fwj2.getGUID());
        cjx2.ex(true);
        this.MessageDelegator.w(cjx2);
        this.MessageDelegator.bv(fwj2.getGUID());
        super.a(gcu2);
        this.T(true);
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        boolean bl2 = this.isEnabled();
        super.a(gcu2, efr2);
        if (!bl2 && this.isEnabled() && this.Kh != null && lft.JN(this.Kh.br())) {
            this.Kj = this.MessageDelegator.yx().TotalTime;
            this.V(true);
            this.T(true);
        }
    }

    @Override
    public ld jE() {
        if (this.Kh == null) {
            return null;
        }
        return this.Kh.jE();
    }

    public boolean lH() {
        return this.Km;
    }

    public void T(boolean bl2) {
        this.Km = bl2;
    }

    public double lI() {
        return this.Kl;
    }

    public void n(double d2) {
        this.Kl = d2;
    }

    public boolean lJ() {
        return this.Kn;
    }

    public void U(boolean bl2) {
        this.Kn = bl2;
    }

    public boolean lK() {
        return this.Ki;
    }

    public void V(boolean bl2) {
        this.Ki = bl2;
    }
}

