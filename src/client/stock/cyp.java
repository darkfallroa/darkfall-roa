// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class cyp
extends cys {
    private static final String sqq = "aaa_mount_collscheme_dead.static.SFSPHERECOLLECTIONCOLLISIONSCHEME.sfc";
    protected cnp sqr = null;
    private cyv sqs = null;
    private boolean sqt = true;
    private float squ = 1.0f;
    private float sqv = 3.0f;
    private float sqw = 0.0165f;
    private float sqx = 0.2f;
    protected boolean sqy = false;
    private double sqz = 0.0;
    private double sra = 0.0;

    public cyp(boolean bl) {
        super(bl);
        this.ObjectType = 86;
        this.sqr = bl ? new cnt((cyr)this) : new cnr((cyq)this);
        this.sqs = new cyv(this);
    }

    public final cnp hsr() {
        return this.sqr;
    }

    @Override
    public final cnx hah() {
        return this.sqr;
    }

    @Override
    public final boolean dpe() {
        return true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.sqr.doTick(sFGameTime);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.sqr.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sqr);
        afo afo2 = this.gvx();
    }

    private void hss() {
        float f;
        if (!this.sqt) {
            return;
        }
        if (this.sqw == 0.0f) {
            return;
        }
        if (this.sra + (double)this.sqv > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        switch (this.sqr.goy().gnl()) {
            case 4: {
                return;
            }
            case 2: 
            case 3: {
                f = this.sqw / 2.0f;
                break;
            }
            case 1: {
                f = this.sqw / 2.0f;
                break;
            }
            default: {
                f = 0.0f;
            }
        }
        if (this.sqz + (double)this.squ > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.sqz = this.MessageDelegator.fcs().TotalTime;
        if (this.gvx().adf(400) >= this.gvx().adc(400)) {
            return;
        }
        this.ajo(f);
    }

    private void hst() {
        if (!this.sqy) {
            return;
        }
        if (this.sra + (double)this.squ > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.sra = this.MessageDelegator.fcs().TotalTime;
        if (this.gvx().adf(400) <= 0.0f) {
            return;
        }
        this.ajo(-this.sqx);
    }

    private void ajo(float f) {
        if (!this.gvx().acw(400)) {
            return;
        }
        float f2 = f * this.gvx().adc(400);
        this.gvx().aaa(400, f2);
    }

    public float cto() {
        return this.gvx().adf(352);
    }

    public float ctn() {
        return this.gvx().adc(352);
    }

    public float dot() {
        return this.gvx().adf(400);
    }

    public float dou() {
        return this.gvx().adc(400);
    }

    public final void hsu() {
        if (!this.Initialized || this.ScheduledForRemoval) {
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        mkp mkp2 = (mkp)this.MessageDelegator.aae(3353);
        mkp2.blu(this.GUID);
        mkp2.ahm(this.gdz().gau());
        mkp2.blsg = sqq;
        mkp2.blsh = sqq;
        mkp2.blsi = "dummy.sfc";
        mkp2.blsf = true;
        this.MessageDelegator.aaa(mkp2);
        if (this.qva) {
            hee hee2 = (hee)this.MessageDelegator.aap(12054, this.GUID, net.boyy);
            hee2.afnn = 1;
            hee2.gst = true;
            this.MessageDelegator.abd(hee2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1042: {
                this.aaa((gcw)sFMessageBase);
                break;
            }
            case 8193: {
                if (this.gvu()) {
                    this.gvx().receiveMessage(sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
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
            case 5385: {
                this.aaa((msn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.sqr.setActive(false);
        this.MessageDelegator.aoi(this.sqr.getGUID());
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        cyp cyp2 = (cyp)sFPhysicalObject;
        if (this.sqr != null) {
            this.sqr.aab(cyp2.hsr());
        }
    }

    private void aaa(msn msn2) {
        if (!msn2.bnei) {
            return;
        }
    }

    public final void aad(float f, float f2, int n) {
        assert (!this.qva);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        assert (n > 0);
        assert (this.sqs != null);
        gcw gcw2 = (gcw)this.MessageDelegator.aap(1042, this.GUID, this.htw());
        gcw2.aitt = f;
        gcw2.aitu = f2;
        gcw2.qkm = n;
        this.MessageDelegator.abd(gcw2);
        this.sqs.aaf(f, f2, n);
    }

    public final void aad(float f, float f2, int[] nArray) {
        assert (!this.qva);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        assert (nArray != null);
        assert (this.sqs != null);
        if (nArray.length == 0) {
            return;
        }
        gcw gcw2 = (gcw)this.MessageDelegator.aap(1042, this.GUID, this.htw());
        gcw2.aitt = f;
        gcw2.aitu = f2;
        gcw2.qkn = nArray;
        this.MessageDelegator.abd(gcw2);
        this.sqs.aaf(f, f2, nArray);
    }

    public void aab(cnw cnw2, boolean bl) {
    }

    private void aaa(gcw gcw2) {
        assert (this.qva);
        if (this.gdz() == null) {
            return;
        }
        if (gcw2.aitt <= 0.0f) {
            return;
        }
        if (gcw2.aitu <= 0.0f) {
            return;
        }
        float f = 0.0f;
        float f2 = this.gvx().adf(352);
        float f3 = this.gvx().adc(352);
        if (gcw2.qkm > 0) {
            this.sqs.aaf(gcw2.aitt, gcw2.aitu, gcw2.qkm);
        } else {
            assert (gcw2.qkn != null);
            assert (gcw2.qkn.length > 0);
            this.sqs.aaf(gcw2.aitt, gcw2.aitu, gcw2.qkn);
            float f4 = this.sqs.aac(gcw2.aitt, gcw2.aitu, gcw2.qkn, f2, f3);
            if (f4 > 0.0f) {
                f4 = -f4;
                int n = 352;
                int n2 = bsb.mqd;
                int n3 = SFSkillConstants.vym;
                this.aaa(n, n2, this.getResourceType(), n3, f4, null);
            }
        }
    }
}

