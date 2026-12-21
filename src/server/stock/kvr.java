// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;

public class kvr
extends bub
implements bba {
    public static int bry = 3;
    private final hcz fnY = new gts(this);
    private final hcz kLK = new gtv(this);
    private boolean Initialized;
    private hw kLL;
    private SFColorRGBA kLM = new SFColorRGBA(0.7f, 1.0f, 0.7f);
    private SFColorRGBA[] kLN = new SFColorRGBA[]{new SFColorRGBA(0.7f, 1.0f, 0.7f), new SFColorRGBA(1.0f, 0.4f, 0.4f)};
    private double kLO = 1.0;
    private double kLP = 0.0;
    private boolean kLQ = false;
    private SFGUID ab;
    private boolean kLR = false;
    private boolean kLS = false;
    private Set kLT = kvs.cgA();

    public kvr(bcs bcs2, String string, float f2, lgp lgp2) {
        super(bcs2, string, new SFVector2(hip.idP.x - hip.idN.x * (float)bry, hip.idP.z - hip.idN.z * (float)bry), new SFVector2(hip.idQ.x + hip.idN.x * (float)bry, hip.idQ.z + hip.idN.z * (float)bry), f2, lgp2, true, bcs2.bAJ.sv());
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
        super.B();
        this.Initialized = false;
    }

    @Override
    protected SFColorRGBA h(SFPoint sFPoint) {
        String string;
        if (!this.kLR) {
            return null;
        }
        if (this.kLT.isEmpty()) {
            for (int i2 = 0; i2 < cmo.dMN.length; ++i2) {
                this.kLT.add(cmo.dMN[i2].toLowerCase());
            }
        }
        if (this.kLT.contains(string = hip.i(new o(sFPoint.X - 3, sFPoint.Y - 3)).toLowerCase())) {
            return this.cgw();
        }
        return null;
    }

    private SFColorRGBA cgw() {
        double d2;
        if (!this.kLQ) {
            return this.kLM;
        }
        double d3 = this.fvt.JP.auk();
        for (d2 = d3 - this.kLP; d2 > this.kLO; d2 -= this.kLO) {
        }
        float f2 = d2 <= this.kLO / 2.0 ? (float)(d2 / (this.kLO / 2.0)) : 1.0f - (float)((d2 - this.kLO / 2.0) / (this.kLO / 2.0));
        float f3 = Math.min(Math.max((this.kLN[1].r - this.kLN[0].r) * f2 + this.kLN[0].r, 0.0f), 1.0f);
        float f4 = Math.min(Math.max((this.kLN[1].g - this.kLN[0].g) * f2 + this.kLN[0].g, 0.0f), 1.0f);
        float f5 = Math.min(Math.max((this.kLN[1].b - this.kLN[0].b) * f2 + this.kLN[0].b, 0.0f), 1.0f);
        float f6 = Math.min(Math.max((this.kLN[1].a - this.kLN[0].a) * f2 + this.kLN[0].a, 0.0f), 1.0f);
        return new SFColorRGBA(f3, f4, f5, f6);
    }

    private void d(boolean bl2) {
        if (bl2) {
            this.kLL = new hw(this);
            this.kLL.fA();
            this.cfc();
        } else {
            if (this.kLQ) {
                this.fvt.JP.aun().a(false, this.fnY);
                this.kLP = 0.0;
                this.kLQ = false;
            }
            this.cgx();
            this.kLL.fB();
            this.kLL = null;
        }
        this.cM().bAJ.sv().bat().gO().a(bl2, this.kLK);
    }

    private void cY() {
        this.WJ();
    }

    private void cfc() {
        ev ev2 = (ev)this.kLL.getMessageDelegator().a(521, this.kLL.getGUID(), bvd.cYH);
        ev2.ab = this.ab = this.kLL.getMessageDelegator().DT();
        ev2.ia = 1;
        this.kLL.getMessageDelegator().d(ev2);
    }

    private void cgx() {
        ev ev2 = (ev)this.kLL.getMessageDelegator().a(521, this.kLL.getGUID(), bvd.cYH);
        ev2.ab = this.ab;
        ev2.ia = 2;
        this.kLL.getMessageDelegator().d(ev2);
        this.kLL.getMessageDelegator().gA(this.ab);
        this.ab = null;
    }

    private void b(bes bes2) {
        this.kLR = bes2.cnM;
        this.kLS = bes2.cnN;
        if (this.kLS && !this.kLQ) {
            this.fvt.JP.aun().a(true, this.fnY);
            this.kLP = this.fvt.JP.aul();
            this.kLQ = true;
        } else if (this.kLQ && !this.kLS) {
            this.fvt.JP.aun().a(false, this.fnY);
            this.kLP = 0.0;
            this.kLQ = false;
        }
        this.WJ();
    }

    @Override
    public boolean a(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean b(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 522: {
                this.b((bes)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean a(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean a(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResponseBase sFResponseBase) {
        return false;
    }

    static /* synthetic */ void a(kvr kvr2) {
        kvr2.cY();
    }

    static /* synthetic */ boolean b(kvr kvr2) {
        return kvr2.Initialized;
    }
}

