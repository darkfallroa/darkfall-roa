// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aed
extends cgf
implements cgj {
    private int State = 0;
    private double avb = 0.0;
    private double avc = 0.5;
    private double avd = 1.0;
    private double ave = 2.0;
    private boolean avf = false;
    private float avg = 0.0f;
    private float avh = 0.0f;
    private float avi = 0.0f;
    private float avj = 1.5708f;
    private SFVector3 avk = new SFVector3(-220.0f, 50.0f, 0.0f);
    private boolean avl = false;
    private boolean avm = false;

    @Override
    public void initialize() {
        if (this.ObserverObjects != null && this.ObserverObjects.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "No Observer Objects to Control!");
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
            switch (this.State) {
                case 0: {
                    this.aag(sFGameTime);
                    break;
                }
                case 1: {
                    this.aah(sFGameTime);
                    break;
                }
                case 2: {
                    this.aai(sFGameTime);
                    break;
                }
                case 3: {
                    this.aaj(sFGameTime);
                    break;
                }
                case 4: {
                    this.aak(sFGameTime);
                }
            }
            for (int i = 0; i < this.ObserverObjects.size(); ++i) {
                this.aat((SFGUID)this.ObserverObjects.get(i));
            }
        }
        this.avf = false;
    }

    private void aag(SFGameTime sFGameTime) {
        if (this.avf) {
            this.avb = sFGameTime.TotalTime;
            this.State = 1;
        }
    }

    private void aah(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime;
        double d2 = d - this.avb;
        if (d2 > this.avc) {
            d2 = this.avc;
        }
        double d3 = d2 / this.avc;
        float f = (float)Math.sin(d3 * 1.5708);
        this.avg = this.avi + (this.avj - this.avi) * f;
        if (d3 >= 1.0) {
            this.avb = sFGameTime.TotalTime;
            this.State = 2;
        }
    }

    private void aai(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime;
        double d2 = d - this.avb;
        if (d2 > this.avd) {
            d2 = this.avd;
        }
        double d3 = d2 / this.avd;
        double d4 = (1.0 - d3) * 0.1;
        double d5 = d3 * 3.1415 * 2.0 * 4.0;
        float f = 1.0f + (float)d4 * (float)Math.sin(d5);
        this.avg = this.avi + (this.avj - this.avi) * f;
        if (d3 >= 1.0) {
            this.avb = sFGameTime.TotalTime;
            this.State = 3;
        }
    }

    private void aaj(SFGameTime sFGameTime) {
        if (this.avf) {
            this.avb = sFGameTime.TotalTime;
            this.State = 4;
        }
    }

    private void aak(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime;
        double d2 = d - this.avb;
        if (d2 > this.ave) {
            d2 = this.ave;
        }
        double d3 = d2 / this.ave;
        float f = 1.0f - (float)d3;
        this.avg = this.avi + (this.avj - this.avi) * f;
        if (d3 >= 1.0) {
            this.avb = sFGameTime.TotalTime;
            this.State = 0;
            this.avl = false;
        }
    }

    private void aat(SFGUID sFGUID) {
        Object object;
        if (!this.avm) {
            nhv.aav(0, "SFSkillFunctionInventorySensor", "handleSkillFunctionMessage() Sending PhysicsRequests.");
            object = (mkj)this.MessageDelegator.aae(3329);
            ((mkj)object).drg(1);
            ((mkn)object).ahm(this.MessageDelegator.kbu());
            ((mfr)object).blu(this.GUID);
            ((mkj)object).afd(false);
            this.MessageDelegator.aaa((mfr)object);
            object = (mkj)this.MessageDelegator.aae(3329);
            ((mkj)object).drg(1);
            ((mkn)object).ahm(this.MessageDelegator.kbu());
            ((mfr)object).blu(this.GUID);
            ((mfr)object).blu(this.GUID);
            ((mkj)object).afd(false);
            this.MessageDelegator.aaa((mfr)object);
            this.avm = true;
        }
        object = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector3 = new SFVector3(0.0f, 1.5708f, 0.0f);
        object = new SFVector3(0.0f, 0.0f, 0.0f);
        sFVector3 = new SFVector3(0.0f, 0.0f, this.avg - this.avh);
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blad = ((SFVector3)object).x;
        miz2.blae = ((SFVector3)object).y;
        miz2.blaf = ((SFVector3)object).z;
        nir nir2 = new nir(sFVector3);
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        miz2.ahm(sFGUID);
        miz2.blu(this.GUID);
        miz2.bjk(false);
        miz2.blac = 2;
        this.MessageDelegator.aaa(miz2);
        if (this.avg > this.avh && (double)this.avg > 1.3 && !this.avl) {
            SFGUID sFGUID2 = this.ahu();
            this.aau(sFGUID2);
            this.avl = true;
        }
        this.avh = this.avg;
    }

    private SFGUID ahu() {
        duw duw2 = new duw();
        duw2.setGUID(this.MessageDelegator.azx(this.GUID));
        duw2.setObjectDescriptionFilename("all_bucket001.xml");
        duw2.setPosition(new SFVector3(61656.79f, 8430.707f, 45708.043f));
        duw2.aab(new SFVector3(0.0f, 0.0f, 0.0f));
        nhv.aav(0, "SFCatapultOP", "createProjectile() Creating projectile " + String.valueOf(duw2.getGUID()));
        this.MessageDelegator.aaa(duw2);
        return duw2.getGUID();
    }

    private void aau(SFGUID sFGUID) {
        gjr gjr2 = (gjr)this.MessageDelegator.aap(6401, this.GUID, sFGUID);
        gjr2.crk(4);
        gjr2.ahh(this.avk);
        nhv.aav(0, "SFCatapultOP", "launchProjectile() Applying force " + String.valueOf(this.avk) + " on " + String.valueOf(sFGUID));
        this.MessageDelegator.abc(gjr2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        nhv.aav(0, "SFCatapultOP", "receiveMessage() Toggled.");
    }
}

