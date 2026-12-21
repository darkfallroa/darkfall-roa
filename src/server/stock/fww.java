// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fww
extends esw
implements lct {
    private int State = 0;
    private double gXk = 0.0;
    private double gXl = 0.5;
    private double gXm = 1.0;
    private double gXn = 2.0;
    private boolean gXo = false;
    private float dsl = 0.0f;
    private float gXp = 0.0f;
    private float gXq = 0.0f;
    private float gXr = 1.5708f;
    private SFVector3 gXs = new SFVector3(-220.0f, 50.0f, 0.0f);
    private boolean gXt = false;
    private boolean gXu = false;

    @Override
    public void initialize() {
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "No Observer Objects to Control!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            switch (this.State) {
                case 0: {
                    this.J(sFGameTime);
                    break;
                }
                case 1: {
                    this.K(sFGameTime);
                    break;
                }
                case 2: {
                    this.L(sFGameTime);
                    break;
                }
                case 3: {
                    this.M(sFGameTime);
                    break;
                }
                case 4: {
                    this.N(sFGameTime);
                }
            }
            for (int i2 = 0; i2 < this.ObserverObjects.size(); ++i2) {
                this.hr((SFGUID)this.ObserverObjects.get(i2));
            }
        }
        this.gXo = false;
    }

    private void J(SFGameTime sFGameTime) {
        if (this.gXo) {
            this.gXk = sFGameTime.TotalTime;
            this.State = 1;
        }
    }

    private void K(SFGameTime sFGameTime) {
        double d2 = sFGameTime.TotalTime;
        double d3 = d2 - this.gXk;
        if (d3 > this.gXl) {
            d3 = this.gXl;
        }
        double d4 = d3 / this.gXl;
        float f2 = (float)Math.sin(d4 * 1.5708);
        this.dsl = this.gXq + (this.gXr - this.gXq) * f2;
        if (d4 >= 1.0) {
            this.gXk = sFGameTime.TotalTime;
            this.State = 2;
        }
    }

    private void L(SFGameTime sFGameTime) {
        double d2 = sFGameTime.TotalTime;
        double d3 = d2 - this.gXk;
        if (d3 > this.gXm) {
            d3 = this.gXm;
        }
        double d4 = d3 / this.gXm;
        double d5 = (1.0 - d4) * 0.1;
        double d6 = d4 * 3.1415 * 2.0 * 4.0;
        float f2 = 1.0f + (float)d5 * (float)Math.sin(d6);
        this.dsl = this.gXq + (this.gXr - this.gXq) * f2;
        if (d4 >= 1.0) {
            this.gXk = sFGameTime.TotalTime;
            this.State = 3;
        }
    }

    private void M(SFGameTime sFGameTime) {
        if (this.gXo) {
            this.gXk = sFGameTime.TotalTime;
            this.State = 4;
        }
    }

    private void N(SFGameTime sFGameTime) {
        double d2 = sFGameTime.TotalTime;
        double d3 = d2 - this.gXk;
        if (d3 > this.gXn) {
            d3 = this.gXn;
        }
        double d4 = d3 / this.gXn;
        float f2 = 1.0f - (float)d4;
        this.dsl = this.gXq + (this.gXr - this.gXq) * f2;
        if (d4 >= 1.0) {
            this.gXk = sFGameTime.TotalTime;
            this.State = 0;
            this.gXt = false;
        }
    }

    private void hr(SFGUID sFGUID) {
        Object object;
        if (!this.gXu) {
            dkh.c(0, "SFSkillFunctionInventorySensor", "handleSkillFunctionMessage() Sending PhysicsRequests.");
            object = (igp)this.MessageDelegator.ef(3329);
            ((igp)object).Cn(1);
            ((zc)object).c(this.MessageDelegator.DT());
            ((jad)object).i(this.GUID);
            ((igp)object).setCollider(false);
            this.MessageDelegator.a((jad)object);
            object = (igp)this.MessageDelegator.ef(3329);
            ((igp)object).Cn(1);
            ((zc)object).c(this.MessageDelegator.DT());
            ((jad)object).i(this.GUID);
            ((jad)object).i(this.GUID);
            ((igp)object).setCollider(false);
            this.MessageDelegator.a((jad)object);
            this.gXu = true;
        }
        object = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector3 = new SFVector3(0.0f, 1.5708f, 0.0f);
        object = new SFVector3(0.0f, 0.0f, 0.0f);
        sFVector3 = new SFVector3(0.0f, 0.0f, this.dsl - this.gXp);
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.cIC = ((SFVector3)object).x;
        bog2.cID = ((SFVector3)object).y;
        bog2.cIE = ((SFVector3)object).z;
        jei jei2 = new jei(sFVector3);
        bog2.cym = jei2.x;
        bog2.cyn = jei2.y;
        bog2.cyo = jei2.z;
        bog2.cIF = jei2.jxk;
        bog2.c(sFGUID);
        bog2.i(this.GUID);
        bog2.ey(false);
        bog2.cIB = 2;
        this.MessageDelegator.a(bog2);
        if (this.dsl > this.gXp && (double)this.dsl > 1.3 && !this.gXt) {
            SFGUID sFGUID2 = this.aXJ();
            this.hs(sFGUID2);
            this.gXt = true;
        }
        this.gXp = this.dsl;
    }

    private SFGUID aXJ() {
        izh izh2 = new izh();
        izh2.setGUID(this.MessageDelegator.bk(this.GUID));
        izh2.setObjectDescriptionFilename("all_bucket001.xml");
        izh2.setPosition(new SFVector3(61656.79f, 8430.707f, 45708.043f));
        izh2.x(new SFVector3(0.0f, 0.0f, 0.0f));
        dkh.c(0, "SFCatapultOP", "createProjectile() Creating projectile " + izh2.getGUID());
        this.MessageDelegator.a(izh2);
        return izh2.getGUID();
    }

    private void hs(SFGUID sFGUID) {
        lcf lcf2 = (lcf)this.MessageDelegator.a(6401, this.GUID, sFGUID);
        lcf2.IP(4);
        lcf2.ae(this.gXs);
        dkh.c(0, "SFCatapultOP", "launchProjectile() Applying force " + this.gXs + " on " + sFGUID);
        this.MessageDelegator.d(lcf2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        dkh.c(0, "SFCatapultOP", "receiveMessage() Toggled.");
    }
}

