// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class bcq
extends cgf {
    protected SFGUID ien;
    protected SFGUID ieo;
    protected SFGUID iep;
    protected SFGUID ieq;
    protected SFGUID ier;
    protected final float ies;
    protected final SFVector3 iet;
    protected final SFAIMonsterInfo ieu;
    protected final int iev;
    protected boolean iew = false;
    protected final bgh iex;
    protected boolean egg;

    public bcq(boolean bl, String string, ekm ekm2, SFVector3 sFVector3) {
        this.ObjectType = 80;
        this.iev = SFGamelogicInfo.sby().arm(string);
        this.ieu = (SFAIMonsterInfo)SFGamelogicInfo.scz().get(this.iev);
        this.iex = (bgh)SFGamelogicInfo.sda().get(this.iev);
        this.egg = bl;
        this.MessageDelegator = ekm2;
        this.GUID = this.MessageDelegator.kbu();
        this.iet = sFVector3.createCopy();
        this.ies = (float)SFAIConstants.aaf(-Math.PI, Math.PI);
        this.MessageDelegator.aaa(this);
    }

    @Override
    public void cleanUp() {
        this.ien = null;
        this.ieo = null;
        this.iep = null;
        this.ieq = null;
        this.ier = null;
    }

    public void crn() {
        if (this.iew) {
            return;
        }
        gyr gyr2 = (gyr)this.MessageDelegator.aap(11030, this.GUID, this.ien);
        this.MessageDelegator.abd(gyr2);
    }

    public int getResourceType() {
        return this.iev;
    }

    @Override
    public void initialize() {
        super.initialize();
        gwx gwx2 = (gwx)this.MessageDelegator.aap(11015, this.GUID, net.bowe);
        gwx2.akag = false;
        gwx2.dny = this.GUID;
        gwx2.aai = "Monster";
        gwx2.drp = this.iev;
        gwx2.ajra = this.iet;
        gwx2.akah = new nir(0.0f, this.ies, 0.0f);
        gwx2.egc = 1.0f;
        gwx2.egg = this.egg;
        gwx2.afno = 30.0f;
        if (this.iex != null && (double)this.iex.jfv > 0.0 && (double)this.iex.jfu > 0.0) {
            gwx2.ehg = this.iex.jfv - (float)Math.random();
            gwx2.ehf = this.iex.jfu * (1.0f + 0.5f * (float)Math.random());
            gwx2.ehe = true;
        }
        this.MessageDelegator.abd(gwx2);
    }

    public boolean cro() {
        return this.iew;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13317: {
                this.aaa((elc)sFMessageBase);
                break;
            }
            case 13315: {
                this.crp();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void arj(int n) {
        if (this.ieo == null) {
            return;
        }
        ekz ekz2 = (ekz)this.MessageDelegator.aap(13332, this.GUID, this.ieo);
        ekz2.afms = true;
        ekz2.glg = n;
        this.MessageDelegator.abd(ekz2);
    }

    public void wnv() {
        if (this.ieo == null) {
            return;
        }
        ekz ekz2 = (ekz)this.MessageDelegator.aap(13332, this.GUID, this.ieo);
        ekz2.afms = false;
        this.MessageDelegator.abd(ekz2);
    }

    public void aaa(int n, SFGUID sFGUID, SFVector3 sFVector3) {
        if (this.ieo == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(n);
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.y -= 1.0f;
        gsk2.adm(sFVector32);
        gsk2.setStartTime(0.0);
        gsk2.ays(true);
        gsk2.aix(null);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.ctm(2);
        gsk2.adl(sFVector3);
        this.MessageDelegator.abd(gsk2);
    }

    public void aag(int n, SFVector3 sFVector3) {
        if (this.ieo == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = null;
        gsk2.TargetPosition = sFVector3.createCopy();
        this.MessageDelegator.abd(gsk2);
    }

    public void aaa(int n, SFVector3 sFVector3, float f) {
        if (n <= 0 || sFVector3 == null) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        if (gsk2 == null) {
            return;
        }
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = net.bpgj;
        gsk2.TargetResourceType = SFResourceConstants.ulj;
        gsk2.TargetPosition = sFVector3.createCopy();
        gsk2.SourceObjectGUID = null;
        gsk2.SourcePosition = sFVector3.createCopy();
        int n2 = 34;
        if (f > 0.0f) {
            gsk2.setDuration(f);
            n2 |= 8;
        }
        gsk2.ctm(n2);
        this.MessageDelegator.abd(gsk2);
    }

    protected void aaa(elb elb2) {
    }

    public void aaa(elc elc2) {
        this.ien = elc2.dgi;
        this.ieq = elc2.dho;
        this.ieo = elc2.den;
        this.iep = elc2.odg;
        this.ier = elc2.gft;
    }

    public void crp() {
        this.iew = true;
        this.selfDestruct();
    }
}

