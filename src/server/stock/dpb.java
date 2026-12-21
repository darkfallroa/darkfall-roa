// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomGarbageCollector;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dpb
extends hvt {
    private boolean vJ = true;
    private cgq SpecialEffectCameraManager = null;
    private kdq SpecialEffectSplatterManager = null;
    private kdf SpecialEffectParticleManager = null;
    private gcv SpecialEffectHitSoundManager = null;
    private bbf SpecialEffectAttachPointManager = null;
    private akf SpecialEffectDynamicHitManager = null;
    private SFSpecialEffectAtomGarbageCollector SpecialEffectAtomGarbageCollector = null;
    private gqz acF = null;

    public dpb() {
        this.ServerObject = false;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.iCy) {
            super.U(sFGameTime);
            return;
        }
        if (hip.bqy() || this.GUID.getNodeID() == 7000) {
            assert (false) : "doTick() should not be called! Active = " + this.isActive();
            return;
        }
        if (this.vJ) {
            this.arT();
            this.arU();
            this.SpecialEffectCameraManager = new cgq();
            this.SpecialEffectSplatterManager = new kdq();
            this.SpecialEffectParticleManager = new kdf();
            this.SpecialEffectHitSoundManager = new gcv();
            this.SpecialEffectAttachPointManager = new bbf();
            this.SpecialEffectDynamicHitManager = new akf();
            this.SpecialEffectAtomGarbageCollector = new SFSpecialEffectAtomGarbageCollector();
            SFSpecialEffect.setSpecialEffectCameraManager(this.SpecialEffectCameraManager);
            SFSpecialEffect.setSpecialEffectSplatterManager(this.SpecialEffectSplatterManager);
            SFSpecialEffect.setSpecialEffectParticleManager(this.SpecialEffectParticleManager);
            SFSpecialEffect.setSpecialEffectHitSoundManager(this.SpecialEffectHitSoundManager);
            SFSpecialEffect.setSpecialEffectAttachPointManager(this.SpecialEffectAttachPointManager);
            SFSpecialEffect.setSpecialEffectDynamicHitManager(this.SpecialEffectDynamicHitManager);
            SFSpecialEffectAtom.setSpecialEffectAtomGarbageCollector(this.SpecialEffectAtomGarbageCollector);
            this.SpecialEffectSplatterManager.setGUID(this.MessageDelegator.DT());
            this.SpecialEffectParticleManager.setGUID(this.MessageDelegator.DT());
            this.SpecialEffectHitSoundManager.setGUID(this.MessageDelegator.DT());
            this.SpecialEffectAttachPointManager.setGUID(this.MessageDelegator.DT());
            this.SpecialEffectDynamicHitManager.setGUID(this.MessageDelegator.DT());
            this.SpecialEffectAtomGarbageCollector.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.SpecialEffectSplatterManager);
            this.MessageDelegator.a(this.SpecialEffectParticleManager);
            this.MessageDelegator.a(this.SpecialEffectHitSoundManager);
            this.MessageDelegator.a(this.SpecialEffectAttachPointManager);
            this.MessageDelegator.a(this.SpecialEffectDynamicHitManager);
            this.MessageDelegator.a(this.SpecialEffectAtomGarbageCollector);
            this.rw();
            this.vJ = false;
        }
        super.doTick(sFGameTime);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            if (hip.bqA() && this.GUID.getNodeID() == 7000) {
                this.iCy = true;
            } else if (hip.bqy()) {
                this.iCy = true;
            }
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12294: {
                this.a((kae)sFMessageBase);
                break;
            }
            case 11033: {
                this.a((brv)sFMessageBase);
                break;
            }
            case 13062: {
                this.a((ccc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(gmp gmp2) {
        if (gmp2.getPower() > 0.0f && gmp2.getPower() <= 1.0f) {
            gmp2.setSpecialEffectType(lut.z(gmp2.getSpecialEffectType(), gmp2.getPower()));
        }
        super.a(gmp2);
    }

    public void a(gqz gqz2) {
        assert (!hip.bqD());
        assert (gqz2 != null);
        this.SpecialEffectCameraManager.a(gqz2);
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (hip.bqy() || this.GUID.getNodeID() == 7000) {
            return;
        }
        if (this.SpecialEffectCameraManager != null) {
            this.MessageDelegator.bv(this.SpecialEffectCameraManager.getGUID());
        }
        if (this.SpecialEffectParticleManager != null) {
            this.MessageDelegator.bv(this.SpecialEffectParticleManager.getGUID());
        }
        if (this.SpecialEffectSplatterManager != null) {
            this.MessageDelegator.bv(this.SpecialEffectSplatterManager.getGUID());
        }
        if (this.SpecialEffectHitSoundManager != null) {
            this.MessageDelegator.bv(this.SpecialEffectHitSoundManager.getGUID());
        }
        if (this.SpecialEffectAttachPointManager != null) {
            this.MessageDelegator.bv(this.SpecialEffectAttachPointManager.getGUID());
        }
        if (this.SpecialEffectDynamicHitManager != null) {
            this.MessageDelegator.bv(this.SpecialEffectDynamicHitManager.getGUID());
        }
        if (this.SpecialEffectAtomGarbageCollector != null) {
            this.MessageDelegator.bv(this.SpecialEffectAtomGarbageCollector.getGUID());
        }
    }

    private void a(kae kae2) {
        this.ru();
        if (this.acF != null) {
            this.SpecialEffectCameraManager.setGUID(this.MessageDelegator.DT());
            this.SpecialEffectCameraManager.a(this.acF);
            this.MessageDelegator.a(this.SpecialEffectCameraManager);
        }
    }

    private void ru() {
        assert (this.acF == null);
        this.acF = (gqz)((guv)this.MessageDelegator).bkz().br(bvd.cyr);
        if (this.acF == null) assert (false);
    }

    private void rw() {
        assert (this.Initialized);
        assert (this.MessageDelegator != null);
        if (bvd.cyr == null && hip.bqE()) {
            return;
        }
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = 1;
        kz2.rj = bvd.cyr;
        this.MessageDelegator.w(kz2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 1) {
            exm exm2 = (exm)sFResourceResponseBase;
            if (exm2.getResult() != 0) return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    private void arT() {
        if (dpb.bvN().isEmpty()) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (SFSpecialEffect sFSpecialEffect : dpb.bvN().values()) {
            String string = sFSpecialEffect.getMeshFileNameForRepository();
            if (string == null) continue;
            arrayList.add(string);
        }
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                this.gH((String)arrayList.get(i2));
            }
        }
    }

    private void a(brv brv2) {
        switch (brv2.aGI) {
            case 1: {
                this.b(brv2);
                break;
            }
            case 2: {
                this.c(brv2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void b(brv brv2) {
        izl izl2 = (izl)brv2.Li[0];
        SFSpecialEffectConfig sFSpecialEffectConfig = izl2.jqx;
        int n2 = sFSpecialEffectConfig.SpecialEffectType;
        SFSpecialEffect sFSpecialEffect = this.Bc(n2);
        if (sFSpecialEffect == null) {
            return;
        }
        sFSpecialEffect.setGUID(brv2.bT);
        sFSpecialEffect.setServerObject(false);
        sFSpecialEffect.handleSpecialEffectConfig(sFSpecialEffectConfig, this.MessageDelegator.yx());
        this.c(sFSpecialEffect);
    }

    private void c(brv brv2) {
        SFGUID sFGUID = brv2.bT;
        this.fi(sFGUID);
    }

    private void a(ccc ccc2) {
        if (ccc2.kl == null) {
            return;
        }
        if (ccc2.dxf == null) {
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = ccc2.dxf;
        SFSpecialEffect sFSpecialEffect = this.Bc(sFSpecialEffectConfig.getEffectiveSpecialEffectType());
        if (sFSpecialEffect == null) {
            return;
        }
        sFSpecialEffect.setGUID(this.convertToLocalGUID(ccc2.kl));
        sFSpecialEffect.setServerObject(false);
        sFSpecialEffect.handleSpecialEffectConfig(sFSpecialEffectConfig, this.MessageDelegator.yx());
        this.c(sFSpecialEffect);
    }

    private void c(SFGUID sFGUID, SFGUID sFGUID2, boolean bl2) {
        SFGUID sFGUID3 = bvd.cUM;
        if (hip.bqA() && this.GUID.getNodeID() == 7000) {
            sFGUID3 = bvd.i(bvd.cUM, this.GUID.getNodeID());
        }
        krf krf2 = (krf)this.MessageDelegator.a(11029, sFGUID3, sFGUID);
        krf2.bT = sFGUID2;
        krf2.clU = bl2;
        this.MessageDelegator.d(krf2);
    }

    private void gH(String string) {
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.i(this.GUID);
        adf2.dh(1);
        adf2.di(64);
        adf2.aH(true);
        adf2.bt(string);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(new SFVector3());
        adf2.c(this.GUID);
        this.MessageDelegator.a(adf2);
    }

    private void arU() {
        kyj kyj2 = (kyj)this.MessageDelegator.ef(1540);
        kyj2.i(this.getGUID());
        kyj2.ey(false);
        kyj2.mP(false);
        kyj2.gh(this.getGUID());
        SFColorRGBA sFColorRGBA = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.05f);
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.1f);
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.2f);
        SFColorRGBA sFColorRGBA4 = new SFColorRGBA(0.3f, 0.0f, 0.0f, 0.6f);
        SFColorRGBA sFColorRGBA5 = new SFColorRGBA(0.0f, 0.0f, 0.5f, 0.8f);
        SFColorRGBA sFColorRGBA6 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.6f);
        SFColorRGBA sFColorRGBA7 = new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f);
        kyj2.lr(kyj.dCX | kyj.dCY | kyj.dCZ | kyj.dDa | kyj.dCR | kyj.dCS | kyj.dCT);
        kyj2.v(sFColorRGBA);
        kyj2.w(sFColorRGBA2);
        kyj2.x(sFColorRGBA3);
        kyj2.A(sFColorRGBA4);
        kyj2.B(sFColorRGBA5);
        kyj2.C(sFColorRGBA6);
        kyj2.D(sFColorRGBA7);
        this.MessageDelegator.a(kyj2);
    }
}

