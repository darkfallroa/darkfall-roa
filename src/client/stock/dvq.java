// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dvq
extends dvk
implements cgj {
    private static final boolean zqs = false;
    public static final int zqt = 2;
    public static final int zqu = 3;
    public static final int zqv = 4;
    public static final int zqw = 5;
    public static final int zqx = 6;
    public static final int zqy = 7;
    public static final int zqz = 8;
    public static final int zra = 9;
    public static final int zrb = 10;
    public static final int zrc = 11;
    public static final int zrd = 12;
    public static final int zre = 13;
    public static final int zrf = 14;
    public static final int zrg = 15;
    public static final int zrh = 16;
    private String zri;
    private SFVector3 zrj;
    private nir zrk;
    private nir zrl;
    private SFVector3 zrm;
    private SFVector3 zrn;
    private nir zro;
    private SFColorRGBA zrp;
    private SFColorRGBA zrq = SFColorRGBA.BRIGHT_WHITE;
    private float zrr;
    private float zrs;
    private float zrt;
    private boolean Visible;
    private boolean zru;
    private float zrv = 1.0f;
    private SFVector3 zrw = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 zrx = new SFVector3(0.0f, 0.0f, 0.0f);

    public dvq(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        this.zpf = sFEnvironmentObjectTypes;
        this.ObjectType = 58;
    }

    @Override
    public void initialize() {
        brk.aad(this.zpf);
        if (this.Initialized) assert (false) : "Already initialized.";
        super.initialize();
        this.zro = new nir();
        this.zrn = new SFVector3(1.0f, 1.0f, 1.0f);
        this.apo(0.0f);
        this.atp(true);
        this.Initialized = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.atp(false);
            this.znf = 0;
        }
    }

    public SFVector3 jub() {
        return this.zrj;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1797: {
                this.aaa((flk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(flk flk2) {
        int n = flk2.lbd();
        if (n == 2) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        if ((n & 0x200) != 0) {
            this.atq(flk2.isActive());
        }
        if ((n & 4) != 0) {
            this.agh(flk2.jub());
        }
        if ((n & 0x80) != 0) {
            this.apq(flk2.jum());
        }
        if ((n & 0x40) != 0) {
            this.aao(flk2.jul());
        }
        if ((n & 0x20) != 0) {
            this.agj(flk2.jui());
        }
        if ((n & 8) != 0) {
            this.app(flk2.juk());
        }
        if ((n & 0x10) != 0) {
            this.agi(flk2.juh());
        }
        if ((n & 0x400) != 0) {
            this.agk(flk2.juj());
        }
        if ((n & 0x100) != 0) {
            this.setVisible(flk2.isVisible());
        }
        if ((n & 0x800) != 0) {
            this.agg(flk2.jug());
        }
        if ((n & 0x1000) != 0) {
            this.agf(flk2.juo());
        }
    }

    protected void atp(boolean bl) {
        if (!this.zpe) {
            this.znf = 0;
            return;
        }
        int n = 0;
        mia mia2 = (mia)this.MessageDelegator.aae(1800);
        mia2.bmg(this.GUID);
        mia2.blu(this.GUID);
        if (bl) {
            mia2.ayg(false);
            mia2.bjk(true);
            mia2.cnw(1);
            mia2.agh(this.zrj);
            mia2.app(this.zrs);
            mia2.abq(this.zrk);
            mia2.abr(this.zrl);
            mia2.aao(this.zrp);
            mia2.apq(this.zrr);
            mia2.setVisible(this.Visible);
            mia2.setActive(this.zru);
            mia2.abp(this.zro);
            mia2.agk(this.zrm);
            mia2.aan(this.zrq);
            mia2.setScale(this.zrn);
            mia2.setXMLName(this.zri);
            this.MessageDelegator.aaa(mia2);
            this.znf = 0;
            return;
        }
        if ((this.znf & 4) != 0 || bl) {
            n |= 4;
            mia2.agh(this.zrj);
        }
        if ((this.znf & 8) != 0 || bl) {
            n |= 8;
            mia2.app(this.zrs);
        }
        if ((this.znf & 0x10) != 0 || bl) {
            n |= 0x10;
            mia2.abq(this.zrk);
        }
        if ((this.znf & 0x20) != 0 || bl) {
            n |= 0x20;
            mia2.abr(this.zrl);
        }
        if ((this.znf & 0x40) != 0 || bl) {
            n |= 0x40;
            mia2.aao(this.zrp);
        }
        if ((this.znf & 0x80) != 0 || bl) {
            n |= 0x80;
            mia2.apq(this.zrr);
        }
        if ((this.znf & 0x100) != 0 || bl) {
            n |= 0x100;
            mia2.setVisible(this.Visible);
        }
        if ((this.znf & 0x200) != 0 || bl) {
            n |= 0x200;
            mia2.setActive(this.zru);
        }
        if ((this.znf & 0x400) != 0 || bl) {
            n |= 0x400;
            mia2.agk(this.zrm);
        }
        if ((this.znf & 0x800) != 0 || bl) {
            mia2.setXMLName(this.zri);
        }
        if ((this.znf & 0x2000) != 0 || bl) {
            n |= 0x1000;
            mia2.apo(this.zrt);
        }
        if ((this.znf & 0x1000) != 0 || bl) {
            n |= 0x800;
            mia2.aan(this.zrq);
        }
        if ((this.znf & 0x4000) != 0 || bl) {
            n |= 0x2000;
            mia2.abp(this.zro);
        }
        if ((this.znf & 0x8000) != 0 || bl) {
            n |= 0x4000;
            mia2.setScale(this.zrn);
        }
        mia2.cnw(n);
        this.MessageDelegator.aaa(mia2);
        this.znf = 0;
    }

    public final float juc() {
        return this.zrt;
    }

    public final void apo(float f) {
        this.znf |= 0x2000;
        this.zrt = f;
    }

    public final SFColorRGBA jud() {
        return this.zrq;
    }

    public final void aan(SFColorRGBA sFColorRGBA) {
        this.znf |= 0x1000;
        this.zrq = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.zrv);
    }

    public final nir jue() {
        return this.zro;
    }

    public final void abp(nir nir2) {
        this.znf |= 0x4000;
        this.zro = nir2;
    }

    public final SFVector3 juf() {
        return this.zrn;
    }

    public final void age(SFVector3 sFVector3) {
        this.znf |= 0x8000;
        this.zrn = sFVector3;
    }

    public final void agf(SFVector3 sFVector3) {
        this.znf |= 0x8000;
        this.zrx = sFVector3;
    }

    public final SFVector3 jug() {
        return this.zrw;
    }

    public final void agg(SFVector3 sFVector3) {
        this.zrw = sFVector3;
    }

    @Override
    public Object aqk(int n) {
        switch (n) {
            case 2: {
                return new SFVector3(this.zrj);
            }
            case 3: {
                return new Float(this.zrs);
            }
            case 4: {
                return this.zrk.shq();
            }
            case 5: {
                return this.zrl.shq();
            }
            case 6: {
                return new SFColorRGBA(this.zrp);
            }
            case 7: {
                return new Float(this.zrr);
            }
            case 16: {
                return new Float(this.zrv);
            }
        }
        nhv.aav(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n);
        assert (false);
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
        switch (n) {
            case 2: {
                this.agh((SFVector3)object);
                break;
            }
            case 3: {
                this.app(((Float)object).floatValue());
                break;
            }
            case 4: {
                this.agi((SFVector3)object);
                break;
            }
            case 5: {
                this.agj((SFVector3)object);
                break;
            }
            case 6: {
                this.aao((SFColorRGBA)object);
                break;
            }
            case 7: {
                this.apq(((Float)object).floatValue());
                break;
            }
            case 16: {
                this.apr(((Float)object).floatValue());
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n);
                assert (false);
                break;
            }
        }
    }

    public void agh(SFVector3 sFVector3) {
        this.zrj = sFVector3;
        this.znf |= 4;
    }

    public SFVector3 juh() {
        return this.zrk.shq();
    }

    public void agi(SFVector3 sFVector3) {
        this.zrk = new nir(sFVector3);
        this.znf |= 0x10;
    }

    public void abq(nir nir2) {
        this.zrk = nir2;
        this.znf |= 0x10;
    }

    public SFVector3 jui() {
        return this.zrl.shq();
    }

    public void agj(SFVector3 sFVector3) {
        this.zrl = new nir(sFVector3);
        this.znf |= 0x20;
    }

    public void abr(nir nir2) {
        this.zrl = nir2;
        this.znf |= 0x20;
    }

    public SFVector3 juj() {
        return this.zrm;
    }

    public void agk(SFVector3 sFVector3) {
        this.zrm = sFVector3;
        this.znf |= 0x400;
    }

    public float juk() {
        return this.zrs;
    }

    public void app(float f) {
        this.zrs = f;
        this.znf |= 8;
    }

    public SFColorRGBA jul() {
        return this.zrp;
    }

    public void aao(SFColorRGBA sFColorRGBA) {
        this.zrp = sFColorRGBA;
        this.znf |= 0x40;
    }

    public float jum() {
        return this.zrr;
    }

    public void apq(float f) {
        if (this.zrr == f) {
            return;
        }
        this.zrr = f;
        this.znf |= 0x80;
    }

    public String getXMLName() {
        return this.zri;
    }

    public void setXMLName(String string) {
        this.zri = string;
        this.znf |= 0x800;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        if (this.Visible == bl) {
            return;
        }
        this.Visible = bl;
        this.znf |= 0x100;
    }

    public boolean jun() {
        return this.zru;
    }

    public void atq(boolean bl) {
        if (this.zru == bl) {
            return;
        }
        this.znf |= 0x200;
        this.zru = bl;
    }

    public SFVector3 juo() {
        return this.zrx;
    }

    public float jup() {
        return this.zrv;
    }

    public void apr(float f) {
        this.zrv = f;
        this.aan(this.zrq);
    }
}

