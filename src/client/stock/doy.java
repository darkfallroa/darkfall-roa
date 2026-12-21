// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomGarbageCollector;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class doy
extends dox {
    private boolean aih = true;
    private dou SpecialEffectCameraManager = null;
    private dpc SpecialEffectSplatterManager = null;
    private dpa SpecialEffectParticleManager = null;
    private dow SpecialEffectHitSoundManager = null;
    private dot SpecialEffectAttachPointManager = null;
    private dov SpecialEffectDynamicHitManager = null;
    private SFSpecialEffectAtomGarbageCollector SpecialEffectAtomGarbageCollector = null;
    private dpv rha = null;
    private rol cpgd = null;
    private int cpge = 0;
    private static volatile int cpgf;
    private static final long ckov = 120L;
    private static final long ckow = 400L;
    private static final int ckox = 0;
    private static final int ckoy = 1;
    private static final int ckoz = 2;
    private final HashMap cpgg = new HashMap();
    private static final int cpgh = 0;
    private static final int cpgi = 1;
    private static final int cpgj = 2;
    private long ckpc = 0L;
    private final ArrayList ckpd = new ArrayList();

    public doy() {
        this.ServerObject = false;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.yio) {
            super.abr(sFGameTime);
            return;
        }
        if (SFDarkfallConfig.saf() || this.GUID.getNodeID() == 7000) {
            assert (false) : "doTick() should not be called! Active = " + this.isActive();
            return;
        }
        this.wba();
        if (this.aih) {
            this.jdk();
            this.jdl();
            this.SpecialEffectCameraManager = new dou();
            this.SpecialEffectSplatterManager = new dpc();
            this.SpecialEffectParticleManager = new dpa();
            this.SpecialEffectHitSoundManager = new dow();
            this.SpecialEffectAttachPointManager = new dot();
            this.SpecialEffectDynamicHitManager = new dov();
            this.SpecialEffectAtomGarbageCollector = new SFSpecialEffectAtomGarbageCollector();
            SFSpecialEffect.setSpecialEffectCameraManager(this.SpecialEffectCameraManager);
            SFSpecialEffect.setSpecialEffectSplatterManager(this.SpecialEffectSplatterManager);
            SFSpecialEffect.setSpecialEffectParticleManager(this.SpecialEffectParticleManager);
            SFSpecialEffect.setSpecialEffectHitSoundManager(this.SpecialEffectHitSoundManager);
            SFSpecialEffect.setSpecialEffectAttachPointManager(this.SpecialEffectAttachPointManager);
            SFSpecialEffect.setSpecialEffectDynamicHitManager(this.SpecialEffectDynamicHitManager);
            SFSpecialEffectAtom.setSpecialEffectAtomGarbageCollector(this.SpecialEffectAtomGarbageCollector);
            this.SpecialEffectSplatterManager.setGUID(this.MessageDelegator.kbu());
            this.SpecialEffectParticleManager.setGUID(this.MessageDelegator.kbu());
            this.SpecialEffectHitSoundManager.setGUID(this.MessageDelegator.kbu());
            this.SpecialEffectAttachPointManager.setGUID(this.MessageDelegator.kbu());
            this.SpecialEffectDynamicHitManager.setGUID(this.MessageDelegator.kbu());
            this.SpecialEffectAtomGarbageCollector.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.SpecialEffectSplatterManager);
            this.MessageDelegator.aaa(this.SpecialEffectParticleManager);
            this.MessageDelegator.aaa(this.SpecialEffectHitSoundManager);
            this.MessageDelegator.aaa(this.SpecialEffectAttachPointManager);
            this.MessageDelegator.aaa(this.SpecialEffectDynamicHitManager);
            this.MessageDelegator.aaa(this.SpecialEffectAtomGarbageCollector);
            this.hcr();
            this.cpgd = new rol(this.MessageDelegator);
            this.aih = false;
        }
        if (this.cpgd != null) {
            this.cpgd.aej(this.MessageDelegator.fcs().TotalTime);
        }
        super.doTick(sFGameTime);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            if (SFDarkfallConfig.sah() && this.GUID.getNodeID() == 7000) {
                this.yio = true;
            } else if (SFDarkfallConfig.saf()) {
                this.yio = true;
            }
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.aaa((get)sFMessageBase);
                break;
            }
            case 11033: {
                this.aab((gze)sFMessageBase);
                break;
            }
            case 13062: {
                this.aaa((gsl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(gsk gsk2) {
        if (gsk2.ghz() > 0.0f && gsk2.ghz() <= 1.0f) {
            gsk2.setSpecialEffectType(SFSpecialEffectConstants.abd(gsk2.getSpecialEffectType(), gsk2.ghz()));
        }
        this.aac(gsk2);
        super.aaa(gsk2);
    }

    public static int xjb() {
        return cpgf;
    }

    private void aac(gsk gsk2) {
        try {
            if (gsk2 == null) {
                return;
            }
            if (this.cpge <= 0) {
                this.cpge = SFSpecialEffectConstants.ago("se_damage_number");
            }
            if (this.cpge <= 0 || gsk2.getSpecialEffectType() != this.cpge) {
                return;
            }
            SFVector3 sFVector3 = gsk2.fuv();
            if (sFVector3 != null && sFVector3.x < 0.0f) {
                return;
            }
            ++cpgf;
            if (this.cpgd != null) {
                this.cpgd.aal(gsk2.fuw(), this.MessageDelegator.fcs().TotalTime);
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFSpecialEffectManagerClient", "noteDamageNumberHit() failed: " + String.valueOf(throwable));
        }
    }

    public void aaa(dpv dpv2) {
        assert (!SFDarkfallConfig.sal());
        assert (dpv2 != null);
        this.SpecialEffectCameraManager.aaa(dpv2);
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (SFDarkfallConfig.saf() || this.GUID.getNodeID() == 7000) {
            return;
        }
        if (this.SpecialEffectCameraManager != null) {
            this.MessageDelegator.aoi(this.SpecialEffectCameraManager.getGUID());
        }
        if (this.SpecialEffectParticleManager != null) {
            this.MessageDelegator.aoi(this.SpecialEffectParticleManager.getGUID());
        }
        if (this.SpecialEffectSplatterManager != null) {
            this.MessageDelegator.aoi(this.SpecialEffectSplatterManager.getGUID());
        }
        if (this.SpecialEffectHitSoundManager != null) {
            this.MessageDelegator.aoi(this.SpecialEffectHitSoundManager.getGUID());
        }
        if (this.SpecialEffectAttachPointManager != null) {
            this.MessageDelegator.aoi(this.SpecialEffectAttachPointManager.getGUID());
        }
        if (this.SpecialEffectDynamicHitManager != null) {
            this.MessageDelegator.aoi(this.SpecialEffectDynamicHitManager.getGUID());
        }
        if (this.SpecialEffectAtomGarbageCollector != null) {
            this.MessageDelegator.aoi(this.SpecialEffectAtomGarbageCollector.getGUID());
        }
    }

    private void aaa(get get2) {
        this.ajv();
        if (this.rha != null) {
            this.SpecialEffectCameraManager.setGUID(this.MessageDelegator.kbu());
            this.SpecialEffectCameraManager.aaa(this.rha);
            this.MessageDelegator.aaa(this.SpecialEffectCameraManager);
        }
    }

    private void ajv() {
        assert (this.rha == null);
        this.rha = (dpv)((dxg)this.MessageDelegator).kbs().aad(net.bbr);
        if (this.rha == null) assert (false);
    }

    private void hcr() {
        assert (this.Initialized);
        assert (this.MessageDelegator != null);
        if (net.bbr == null && SFDarkfallConfig.sam()) {
            return;
        }
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = net.bbr;
        this.MessageDelegator.abd(gep2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 1) {
            mqd mqd2 = (mqd)sFResourceResponseBase;
            if (mqd2.kph() != 0) return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    private void jdk() {
        if (doy.jde().isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (SFSpecialEffect sFSpecialEffect : doy.jde().values()) {
            String string = sFSpecialEffect.getMeshFileNameForRepository();
            if (string == null) continue;
            arrayList.add(string);
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); ++i) {
                this.arp((String)arrayList.get(i));
            }
        }
    }

    private void aab(gze gze2) {
        switch (gze2.goz) {
            case 1: {
                this.aad(gze2);
                break;
            }
            case 2: {
                this.aae(gze2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aad(gze gze2) {
        ast ast2 = (ast)gze2.ajzz[0];
        SFSpecialEffectConfig sFSpecialEffectConfig = ast2.gno;
        int n = sFSpecialEffectConfig.SpecialEffectType;
        SFSpecialEffect sFSpecialEffect = this.cck(n);
        if (sFSpecialEffect == null) {
            return;
        }
        sFSpecialEffect.setGUID(gze2.eer);
        sFSpecialEffect.setServerObject(false);
        sFSpecialEffect.handleSpecialEffectConfig(sFSpecialEffectConfig, this.MessageDelegator.fcs());
        this.aaa(sFSpecialEffect);
    }

    private void aae(gze gze2) {
        SFGUID sFGUID = gze2.eer;
        for (int i = 0; i < this.ckpd.size(); ++i) {
            if (!((rae)this.ckpd.get((int)i)).ckpe.getGUID().equals(sFGUID)) continue;
            this.MessageDelegator.bel(sFGUID);
            this.ckpd.remove(i);
            return;
        }
        this.bcc(sFGUID);
    }

    private void aaa(gsl gsl2) {
        int n;
        nhv.aav(0, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT recv start-on-client, type=" + (gsl2.ajth != null ? gsl2.ajth.SpecialEffectType : -999) + " effectGUID=" + String.valueOf(gsl2.hjp));
        if (gsl2.hjp == null) {
            nhv.aav(5, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT DROP: SpecialEffectGUID is null.");
            return;
        }
        if (gsl2.ajth == null) {
            nhv.aav(5, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT DROP: SpecialEffectConfig is null.");
            return;
        }
        if (gsl2.ajth.SpecialEffectType == -1) {
            this.bcc(this.convertToLocalGUID(gsl2.hjp));
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = gsl2.ajth;
        SFSpecialEffect sFSpecialEffect = this.cck(sFSpecialEffectConfig.getEffectiveSpecialEffectType());
        if (sFSpecialEffect == null) {
            nhv.aav(5, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT DROP: effect type " + sFSpecialEffectConfig.getEffectiveSpecialEffectType() + " ('" + sFSpecialEffectConfig.getSpecialEffectName() + "') not in client map - cannot clone.");
            return;
        }
        sFSpecialEffect.setGUID(this.convertToLocalGUID(gsl2.hjp));
        sFSpecialEffect.setServerObject(false);
        sFSpecialEffect.handleSpecialEffectConfig(sFSpecialEffectConfig, this.MessageDelegator.fcs());
        long l = System.currentTimeMillis();
        if (this.aaa(sFSpecialEffect, sFSpecialEffectConfig)) {
            this.ckpc = l;
            this.wbb();
        }
        if ((n = this.aaa(sFSpecialEffect, sFSpecialEffectConfig, l)) == 2) {
            nhv.aav(5, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT DROP: ward verdict WARD_DROP.");
            this.MessageDelegator.bel(sFSpecialEffect.getGUID());
            return;
        }
        if (n == 1) {
            nhv.aav(5, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT HOLD: ward verdict WARD_HOLD.");
            this.ckpd.add(new rae(sFSpecialEffect, l));
            return;
        }
        nhv.aav(0, "SFSpecialEffectManagerClient", "[GMSOUND] CLIENT startSpecialEffect() type=" + sFSpecialEffectConfig.SpecialEffectType + " xml handled - should play now.");
        this.aaa(sFSpecialEffect);
    }

    private int fha(int n) {
        Integer n2 = n;
        Integer n3 = (Integer)this.cpgg.get(n2);
        if (n3 == null) {
            String string;
            String string2 = string = n > 0 ? SFSpecialEffectConstants.cch(n) : null;
            int n4 = qsz.clo(string) ? 2 : (qsz.clp(string) ? 1 : 0);
            n3 = n4;
            this.cpgg.put(n2, n3);
        }
        return n3;
    }

    private boolean bwq(SFGUID sFGUID) {
        for (SFSpecialEffect sFSpecialEffect : this.bwp(sFGUID)) {
            if (this.fha(sFSpecialEffect.getSpecialEffectType()) != 1) continue;
            return true;
        }
        return false;
    }

    private dxb waz() {
        if (this.MessageDelegator.kbw() == null || this.MessageDelegator.kbw().kbs() == null) {
            return null;
        }
        SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
        return sFSystemObjectSpace == null ? null : sFSystemObjectSpace.kdm();
    }

    private boolean aaa(SFSpecialEffect sFSpecialEffect, SFSpecialEffectConfig sFSpecialEffectConfig) {
        if (this.fha(sFSpecialEffect.getSpecialEffectType()) != 2) {
            return false;
        }
        dxb dxb2 = this.waz();
        return dxb2 != null && dxb2.gft != null && sFSpecialEffectConfig.TargetObjectGUID != null && sFSpecialEffectConfig.TargetObjectGUID.equalsWithoutNodeID(dxb2.gft);
    }

    private int aaa(SFSpecialEffect sFSpecialEffect, SFSpecialEffectConfig sFSpecialEffectConfig, long l) {
        boolean bl;
        Object object;
        SFObject sFObject;
        boolean bl2;
        boolean bl3 = bl2 = sFSpecialEffect.isMainEffect() && sFSpecialEffectConfig.TargetPosition != null;
        if (!bl2 && sFSpecialEffectConfig.TargetObjectGUID == null) {
            return 0;
        }
        dxb dxb2 = this.waz();
        if (dxb2 == null) {
            return 0;
        }
        if (bl2) {
            if (dxb2.aady == null) {
                return 0;
            }
            sFObject = this.MessageDelegator.kbw().kbs().aad(dxb2.aady);
            if (!(sFObject instanceof cjc)) {
                return 0;
            }
            object = ((cjc)sFObject).gav();
            if (object == null || SFVector3.distanceSquared(sFSpecialEffectConfig.TargetPosition, (SFVector3)object) > 6.25f) {
                return 0;
            }
            if (!this.cgg(SFSpecialEffectConstants.cch(sFSpecialEffect.getSpecialEffectType()))) {
                return 0;
            }
        } else {
            if (dxb2.gft == null || !sFSpecialEffectConfig.TargetObjectGUID.equalsWithoutNodeID(dxb2.gft)) {
                return 0;
            }
            if (this.fha(sFSpecialEffect.getSpecialEffectType()) != 0) {
                return 0;
            }
            if (!this.cgg(SFSpecialEffectConstants.cch(sFSpecialEffect.getSpecialEffectType()))) {
                return 0;
            }
        }
        if (dxb2.aadx == null) {
            return 0;
        }
        sFObject = this.MessageDelegator.kbw().kbs().aad(dxb2.aadx);
        if (!(sFObject instanceof css)) {
            return 0;
        }
        object = ((css)sFObject).had();
        if (object == null) {
            return 0;
        }
        SFActiveSkill sFActiveSkill = ((diz)object).bzi(SFSkillConstants.wdz);
        if (sFActiveSkill == null || !sFActiveSkill.iml()) {
            return 0;
        }
        boolean bl4 = this.bwq(dxb2.gft);
        boolean bl5 = bl = l - this.ckpc < 400L;
        if (!bl4 && !bl) {
            return 0;
        }
        Boolean bl6 = this.aaa(sFSpecialEffectConfig, dxb2);
        if (bl6 != null && !bl6.booleanValue()) {
            return 0;
        }
        return bl ? 2 : 1;
    }

    private Boolean aaa(SFSpecialEffectConfig sFSpecialEffectConfig, dxb dxb2) {
        float f;
        if ((sFSpecialEffectConfig.ConfigType & 2) == 0 || sFSpecialEffectConfig.SourcePosition == null || dxb2.aady == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(dxb2.aady);
        if (!(sFObject instanceof cjc)) {
            return null;
        }
        SFVector3 sFVector3 = ((cjc)sFObject).gav();
        if (sFVector3 == null || ((cjc)sFObject).gax() == null) {
            return null;
        }
        if (SFVector3.distanceSquared(sFSpecialEffectConfig.SourcePosition, sFVector3) < 1.0E-4f) {
            return null;
        }
        float f2 = ((cjc)sFObject).gax().shr();
        float f3 = (float)(-Math.atan2(sFSpecialEffectConfig.SourcePosition.x - sFVector3.x, -(sFSpecialEffectConfig.SourcePosition.z - sFVector3.z)));
        float f4 = Math.signum(f2) != Math.signum(f3) ? ((double)(f = Math.abs(f2) + Math.abs(f3)) > Math.PI ? (float)(Math.PI * 2 - (double)f) : f) : Math.abs(f2 - f3);
        return f4 <= 0.7854f;
    }

    private boolean cgg(String string) {
        return qsz.cgd(string);
    }

    private void wba() {
        if (this.ckpd.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        int n = 0;
        while (n < this.ckpd.size()) {
            rae rae2 = (rae)this.ckpd.get(n);
            if (l - rae2.ckpf < 120L) {
                ++n;
                continue;
            }
            this.ckpd.remove(n);
            if (rae2.ckpe.isOverWriteStartTimeWithCurrentTime()) {
                rae2.ckpe.setStartTime(this.MessageDelegator.fcs());
            }
            this.aaa(rae2.ckpe);
        }
    }

    private void wbb() {
        for (int i = 0; i < this.ckpd.size(); ++i) {
            this.MessageDelegator.bel(((rae)this.ckpd.get((int)i)).ckpe.getGUID());
        }
        this.ckpd.clear();
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        SFGUID sFGUID3 = net.bowd;
        if (SFDarkfallConfig.sah() && this.GUID.getNodeID() == 7000) {
            sFGUID3 = net.acu(net.bowd, this.GUID.getNodeID());
        }
        gyd gyd2 = (gyd)this.MessageDelegator.aap(11029, sFGUID3, sFGUID);
        gyd2.eer = sFGUID2;
        gyd2.aiti = bl;
        this.MessageDelegator.abc(gyd2);
    }

    private void arp(String string) {
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.blu(this.GUID);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.bnr(true);
        mpd2.bmk(string);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(new SFVector3());
        mpd2.ahm(this.GUID);
        this.MessageDelegator.aaa(mpd2);
    }

    private void jdl() {
        mik mik2 = (mik)this.MessageDelegator.aae(1540);
        mik2.blu(this.getGUID());
        mik2.bjk(false);
        mik2.avf(false);
        mik2.bhx(this.getGUID());
        SFColorRGBA sFColorRGBA = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.05f);
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.1f);
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.2f);
        SFColorRGBA sFColorRGBA4 = new SFColorRGBA(0.3f, 0.0f, 0.0f, 0.6f);
        SFColorRGBA sFColorRGBA5 = new SFColorRGBA(0.0f, 0.0f, 0.5f, 0.8f);
        SFColorRGBA sFColorRGBA6 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.6f);
        SFColorRGBA sFColorRGBA7 = new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f);
        mik2.cpr(mik.aioe | mik.aiof | mik.aiog | mik.aioh | mik.ainy | mik.ainz | mik.aioa);
        mik2.aap(sFColorRGBA);
        mik2.aaq(sFColorRGBA2);
        mik2.aar(sFColorRGBA3);
        mik2.aau(sFColorRGBA4);
        mik2.aav(sFColorRGBA5);
        mik2.aaw(sFColorRGBA6);
        mik2.aax(sFColorRGBA7);
        this.MessageDelegator.aaa(mik2);
    }
}

