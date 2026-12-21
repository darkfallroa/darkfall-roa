// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoResolutionOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShaderOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class dbo
extends cgf
implements cgj {
    private boolean aih = true;
    private boolean tgx = false;
    private boolean tgy = false;
    private dde tgz = new dde();
    private ddh tha = new ddh();
    private ddf thb = new ddf();
    private dda thc = new dda();
    private ddi thd = new ddi();
    private ddb the = new ddb();
    private ddd thf = new ddd();
    private SFVideoShadowOptions thg = new SFVideoShadowOptions();
    private SFVideoShaderOptions thh = new SFVideoShaderOptions();
    private SFVideoTextureOptions thi = new SFVideoTextureOptions();
    private SFVideoResolutionOptions thj = new SFVideoResolutionOptions();
    private ddc thk = new ddc();
    private dcy thl = new dcy();

    public dbo() {
        this.thl.aaa(this);
    }

    public void initialize() {
        super.initialize();
    }

    private void ibv() {
        this.tgz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.tgz);
        this.tha.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.tha);
        this.thb.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thb);
        this.thc.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thc);
        this.thd.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thd);
        this.the.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.the);
        this.thf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thf);
        this.thg.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thg);
        this.thh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thh);
        this.thi.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thi);
        this.thj.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thj);
        this.thk.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.thk);
    }

    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.aoi(this.tgz.getGUID());
        this.MessageDelegator.aoi(this.tha.getGUID());
        this.MessageDelegator.aoi(this.thb.getGUID());
        this.MessageDelegator.aoi(this.thc.getGUID());
        this.MessageDelegator.aoi(this.thd.getGUID());
        this.MessageDelegator.aoi(this.the.getGUID());
        this.MessageDelegator.aoi(this.thf.getGUID());
        this.MessageDelegator.aoi(this.thg.getGUID());
        this.MessageDelegator.aoi(this.thh.getGUID());
        this.MessageDelegator.aoi(this.thi.getGUID());
        this.MessageDelegator.aoi(this.thj.getGUID());
        this.MessageDelegator.aoi(this.thl.getGUID());
        this.MessageDelegator.aoi(this.thk.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            this.aih = false;
            this.thl.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.thl);
            this.ibv();
        }
        if (this.tgy) {
            if (!this.tgx) {
                return;
            }
            this.dqu();
            this.tgy = false;
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2575: {
                this.aaa((fpy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void dqu() {
        dbk dbk2 = new dbk();
        this.tgz.aab(dbk2);
        this.tha.aab(dbk2);
        this.thb.aab(dbk2);
        this.thc.aab(dbk2);
        this.thd.aab(dbk2);
        this.the.aab(dbk2);
        this.thf.aab(dbk2);
        this.thg.aab(dbk2);
        this.thh.aab(dbk2);
        this.thi.aab(dbk2);
        this.thj.aab(dbk2);
        this.thk.aab(dbk2);
        fpy fpy2 = (fpy)this.MessageDelegator.aap(2575, this.getGUID(), net.bpct);
        fpy2.ahxz = dbk2;
        this.MessageDelegator.abd((SFMessageBase)fpy2);
    }

    private void aaa(fpy fpy2) {
        if (fpy2.ahxz == null) {
            this.tgx = true;
            return;
        }
        dbk dbk2 = fpy2.ahxz;
        if (fpy2.ahxl) {
            this.tgz.aaa(dbk2);
            this.tha.aaa(dbk2);
            this.thb.aaa(dbk2);
            this.thc.aaa(dbk2);
            this.thd.aaa(dbk2);
            int n = dbk2.iav().sti();
            if (n > 0) {
                this.the.eej(n);
            }
            boolean bl = dbk2.ujg().sse();
            this.the.bsw(bl);
            boolean bl2 = dbk2.xfc().sse();
            this.the.bxi(bl2);
            this.thf.aaa(dbk2);
            this.thg.aaa(dbk2);
            this.thh.aaa(dbk2);
            this.thi.aaa(dbk2);
            this.thk.aaa(dbk2);
            return;
        }
        this.tgz.aaa(dbk2);
        this.tha.aaa(dbk2);
        this.thb.aaa(dbk2);
        this.thc.aaa(dbk2);
        this.thd.aaa(dbk2);
        this.the.aaa(dbk2);
        this.thf.aaa(dbk2);
        this.thg.aaa(dbk2);
        this.thh.aaa(dbk2);
        this.thi.aaa(dbk2);
        this.thj.aaa(dbk2);
        this.thk.aaa(dbk2);
    }

    public dde ibw() {
        return this.tgz;
    }

    public ddh ibx() {
        return this.tha;
    }

    public ddf iby() {
        return this.thb;
    }

    public dda ibz() {
        return this.thc;
    }

    public ddi ica() {
        return this.thd;
    }

    public ddb icb() {
        return this.the;
    }

    public ddd icc() {
        return this.thf;
    }

    public SFVideoShadowOptions icd() {
        return this.thg;
    }

    public SFVideoShaderOptions ice() {
        return this.thh;
    }

    public SFVideoTextureOptions icf() {
        return this.thi;
    }

    public SFVideoResolutionOptions icg() {
        return this.thj;
    }

    public dcy ich() {
        return this.thl;
    }

    public ddc ici() {
        return this.thk;
    }

    public boolean icj() {
        return this.tgy;
    }

    public void aqc(boolean bl) {
        this.tgy = bl;
    }
}

