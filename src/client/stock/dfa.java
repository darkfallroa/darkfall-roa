// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dfa
extends cgf
implements cgj {
    private SFGUID vky = null;
    private int qbb = -1;
    private int vkz = 5;
    private static final double vla = 5.0;
    private static final double vlb = 3600.0;
    private static final double vlc = 3600.0;
    private static final SFVector3 vld = new SFVector3(0.0, -1.0, 0.0);
    private static final float vle = 2000.0f;
    private double vlf = -3600.0;
    private double vlg = 0.0;
    private mhp qbi = null;
    private eqj vlh = null;
    private final dfb vli;
    private static final boolean vlj = false;

    public dfa(dfb dfb2) {
        assert (dfb2 != null);
        this.vli = dfb2;
    }

    public boolean ihb() {
        if (this.vky != null) {
            return true;
        }
        return this.vlh != null;
    }

    public boolean ihc() {
        return this.qbi != null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ihe();
    }

    public void remove() {
        if (this.vky != null) {
            this.azy(this.vky);
            this.vky = null;
        }
        this.MessageDelegator.aoi(this.getGUID());
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aaa((eqk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public boolean ihd() {
        if (!this.ihb()) {
            return false;
        }
        if (this.vky == null) {
            return false;
        }
        this.azy(this.vky);
        this.vky = null;
        return true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void ihe() {
        if (this.ihb()) {
            if (this.vlf + 3600.0 < this.MessageDelegator.fcs().TotalTime && this.vky != null) {
                this.azy(this.vky);
                this.vky = null;
            }
        } else if (!this.ihc() && this.vlf + 3600.0 < this.MessageDelegator.fcs().TotalTime && this.vlg + 5.0 < this.MessageDelegator.fcs().TotalTime) {
            this.vlg = this.MessageDelegator.fcs().TotalTime;
            this.giy();
        }
    }

    private SFVector3 gjx() {
        float f = SFDarkfallConfig.bpkk.x;
        float f2 = SFDarkfallConfig.bpkk.z;
        float f3 = nhd.lerp(-f, f, (float)Math.random());
        float f4 = nhd.lerp(-f2, f2, (float)Math.random());
        return new SFVector3(f3, 1000.0f, f4);
    }

    private void giy() {
        SFVector3 sFVector3 = this.gjx();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(vld);
        mhp2.setLength(2000.0f);
        this.MessageDelegator.aaa(mhp2);
        this.qbi = mhp2;
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        assert (this.qbi != null);
        this.qbi = null;
        if (mrn2.ResourceTypes == null) {
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            return;
        }
        int n = 0;
        float f = SFDarkfallConfig.bpki.y;
        int n2 = -1;
        int n3 = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.aghs[i].y > f) {
                n = i;
                f = mrn2.aghs[i].y;
            }
            if (mrn2.ResourceTypes[i] == SFResourceConstants.vbm) {
                n2 = i;
                continue;
            }
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk) continue;
            n3 = i;
        }
        float f2 = 0.0f;
        if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm && n3 >= 0) {
            f2 = mrn2.aghs[n2].y - mrn2.aghs[n3].y;
        }
        if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm) {
            if (f2 > (float)this.vkz) {
                return;
            }
            if (n3 > -1) {
                n = n3;
            }
        }
        if (mrn2.ResourceTypes[n] != SFResourceConstants.ulj && mrn2.ResourceTypes[n] != SFResourceConstants.uni && mrn2.ResourceTypes[n] != SFResourceConstants.ulk) {
            return;
        }
        assert (mrn2.aghs[0] != null);
        this.aef(mrn2.aghs[0]);
    }

    private void aef(SFVector3 sFVector3) {
        assert (this.vlh == null);
        SFGUID sFGUID = null;
        if (SFDarkfallConfig.sah()) {
            sFGUID = net.bpae;
        } else {
            this.qbb = this.vli.bsb();
            sFGUID = net.acu(net.bpae, this.qbb);
        }
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), sFGUID);
        eqj2.blt(0);
        eqj2.aai(SFResourceConstants.ujy);
        eqj2.setPosition(sFVector3);
        float f = (float)(Math.PI * Math.random());
        eqj2.setRotation(new nir(new SFVector3(0.0f, f, 0.0f)));
        eqj2.avn(true);
        eqj2.bgj(null);
        this.MessageDelegator.abd(eqj2);
        this.vlh = eqj2;
    }

    private void aaa(eqk eqk2) {
        assert (this.vlh != null);
        assert (this.vky == null);
        assert (eqk2.gxz() != null);
        this.vky = eqk2.gxz();
        this.vlf = this.MessageDelegator.fcs().TotalTime;
        this.vlh = null;
        this.vli.aaa(this.vky, this);
    }

    private void azy(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = null;
        sFGUID2 = SFDarkfallConfig.sah() ? net.bpae : net.acu(net.bpae, this.qbb);
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), sFGUID2);
        eqp2.avq(false);
        eqp2.awm(sFGUID);
        this.MessageDelegator.abd(eqp2);
        this.vli.aab(sFGUID, this);
    }
}

