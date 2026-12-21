// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class hvt
extends esw
implements lct {
    protected boolean ServerObject = false;
    private int iCr = 1;
    private int iCs = 0;
    private static Map alw = hsj.bvN();
    private Map iCt = kvs.cgz();
    private cir iCu = new cir();
    private cir iCv = new cir();
    private Map iCw = kvs.cgz();
    private Set iCx = kvs.cgA();
    protected boolean iCy = false;
    private irf iCz;
    private List lJR = kvs.cgy();

    public static final Map bvN() {
        return alw;
    }

    public void bym() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.U(sFGameTime);
        this.V(sFGameTime);
    }

    protected void U(SFGameTime sFGameTime) {
        if (this.iCy) {
            return;
        }
        this.X(sFGameTime);
        this.cwp();
        this.W(sFGameTime);
        this.byo();
    }

    public int byn() {
        return this.iCw.size();
    }

    @Override
    public void initialize() {
        super.initialize();
        SFSpecialEffectAtom.setSpecialEffectMessageDelegator(this.MessageDelegator);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1027: {
                this.handleObjectRemoveMessage((aon)sFMessageBase);
                break;
            }
            case 13057: {
                this.a((gmp)sFMessageBase);
                break;
            }
            case 13058: {
                this.a((cvu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected final SFSpecialEffect jo(SFGUID sFGUID) {
        return (SFSpecialEffect)this.iCw.get(sFGUID);
    }

    protected final SFSpecialEffect Bc(int n2) {
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)alw.get(n2);
        if (sFSpecialEffect == null) {
            return null;
        }
        SFSpecialEffect sFSpecialEffect2 = sFSpecialEffect.createCopy();
        sFSpecialEffect2.setServerObject(false);
        return sFSpecialEffect2;
    }

    protected final void fi(SFGUID sFGUID) {
        if (this.jq(sFGUID)) {
            return;
        }
        if (this.jp(sFGUID)) {
            return;
        }
        if (this.iCy) {
            this.MessageDelegator.gA(sFGUID);
            return;
        }
    }

    protected final void c(SFSpecialEffect sFSpecialEffect) {
        assert (sFSpecialEffect != null);
        if (this instanceof dpb) {
            if (!lut.lxC) {
                return;
            }
            sFSpecialEffect.setServerObject(false);
        } else {
            sFSpecialEffect.setServerObject(true);
        }
        ++this.iCr;
        sFSpecialEffect.setEffectInstanceID(this.iCr);
        if (sFSpecialEffect.getGUID() == null) {
            sFSpecialEffect.setGUID(this.MessageDelegator.DT());
        }
        this.iCt.put(sFSpecialEffect.getGUID(), sFSpecialEffect);
        assert (sFSpecialEffect.getStartTime() != null);
        assert (sFSpecialEffect.getStartTime().TotalTime >= 0.1);
        this.iCu.a(sFSpecialEffect.getStartTime().TotalTime, sFSpecialEffect);
        if (sFSpecialEffect.getGUID().getObjectSpaceGUID() != this.GUID.getObjectSpaceGUID()) {
            SFGUID sFGUID = sFSpecialEffect.getGUID().getOSGUID();
            if (((guv)this.MessageDelegator).bkz().bu(sFGUID) == null) {
                ((guv)this.MessageDelegator).bkz().bs(sFGUID);
            }
        }
    }

    protected void V(SFGameTime sFGameTime) {
        if (this.iCw.isEmpty()) {
            return;
        }
        for (SFSpecialEffect sFSpecialEffect : this.iCw.values()) {
            sFSpecialEffect.doTick(sFGameTime);
        }
    }

    private void W(SFGameTime sFGameTime) {
        List list = this.iCv.W(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        for (SFSpecialEffect sFSpecialEffect : list) {
            assert (!sFSpecialEffect.hasInfiniteDuration());
            if (sFSpecialEffect.getState() != 5) {
                // empty if block
            }
            this.iCw.remove(sFSpecialEffect.getGUID());
            this.removeEffect(sFSpecialEffect.getGUID());
        }
    }

    private void removeEffect(SFGUID sFGUID) {
        if (this.iCy) {
            this.MessageDelegator.gA(sFGUID);
            return;
        }
        if (sFGUID.getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
            this.MessageDelegator.bv(sFGUID);
            return;
        }
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
        aon2.eE(aon.aMk);
        this.MessageDelegator.w(aon2);
    }

    private void X(SFGameTime sFGameTime) {
        List list = this.iCu.W(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        for (SFSpecialEffect sFSpecialEffect : list) {
            this.iCt.remove(sFSpecialEffect.getGUID());
            if (!sFSpecialEffect.hasInfiniteDuration()) {
                if (sFSpecialEffect.getAudioDuration() != null) {
                    this.lJR.add(sFSpecialEffect);
                } else {
                    this.iCv.a(sFSpecialEffect.getStartTime().TotalTime + sFSpecialEffect.getDuration() + (double)sFSpecialEffect.getEffectDelayTime(), sFSpecialEffect);
                }
            }
            this.iCw.put(sFSpecialEffect.getGUID(), sFSpecialEffect);
            if (this.iCy) continue;
            this.MessageDelegator.a(sFSpecialEffect);
        }
    }

    private void byo() {
        if (this.iCx.isEmpty()) {
            return;
        }
        Iterator iterator = this.iCx.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            SFSpecialEffect sFSpecialEffect = this.jo(sFGUID);
            if (sFSpecialEffect == null) {
                iterator.remove();
                continue;
            }
            if (sFSpecialEffect.getState() != 5) continue;
            iterator.remove();
            this.removeEffect(sFGUID);
        }
    }

    @Override
    protected final void handleObjectRemoveMessage(aon aon2) {
        if (aon2.bT == null) {
            return;
        }
        if (aon2.aj().equals(this.GUID)) {
            return;
        }
        this.fi(aon2.bT);
    }

    protected void a(gmp gmp2) {
        Object object;
        SFSpecialEffect sFSpecialEffect = this.Bc(gmp2.getSpecialEffectType());
        if (sFSpecialEffect == null) {
            return;
        }
        if (gmp2.ayd() != null) {
            sFSpecialEffect.setGUID(gmp2.ayd());
        }
        sFSpecialEffect.setTargetObjectGUID(gmp2.getTargetObjectGUID());
        sFSpecialEffect.setTargetPosition(gmp2.getTargetPosition());
        if (sFSpecialEffect.isMainEffect()) {
            if (sFSpecialEffect.getTargetObjectGUID() != null) {
                // empty if block
            }
            object = this.MessageDelegator.DT();
            sFSpecialEffect.setTargetObjectGUID((SFGUID)object);
        } else if (sFSpecialEffect.getTargetObjectGUID() == null) {
            return;
        }
        if (gmp2.bfQ() > 0) {
            int n2 = gmp2.bfQ();
            if ((n2 & 1) > 0) {
                if (gmp2.getSourceObjectGUID() == null) {
                    return;
                }
                sFSpecialEffect.setSourceObjectGUID(gmp2.getSourceObjectGUID());
            }
            if ((n2 & 2) > 0) {
                if (gmp2.getSourcePosition() == null) {
                    return;
                }
                sFSpecialEffect.setSourcePosition(gmp2.getSourcePosition());
            }
            if ((n2 & 4) > 0) {
                if (gmp2.getSourceRotation() == null) {
                    return;
                }
                sFSpecialEffect.setSourceRotation(gmp2.getSourceRotation());
            }
            if ((n2 & 8) > 0) {
                if (gmp2.getDuration() <= 0.0 && gmp2.getDuration() != -2.0) {
                    return;
                }
                sFSpecialEffect.setDuration(gmp2.getDuration());
            }
            if ((n2 & 0x10) > 0) {
                if (gmp2.getPower() <= 0.0f || gmp2.getPower() > 1.0f) {
                    return;
                }
                sFSpecialEffect.setPower(gmp2.getPower());
            }
            if ((n2 & 0x20) > 0) {
                sFSpecialEffect.setTargetObjectExistsInEngineOnly(true);
            }
        }
        object = null;
        object = gmp2.bfO() ? new SFGameTime(0.0, this.MessageDelegator.yx().TotalTime + gmp2.getStartTime(), 0, 0) : this.MessageDelegator.yx();
        sFSpecialEffect.setStartTime((SFGameTime)object);
        this.c(sFSpecialEffect);
        if (gmp2.bfP()) {
            ecw ecw2 = (ecw)this.MessageDelegator.a(13059, this.GUID, gmp2.cC());
            ecw2.kl = sFSpecialEffect.getGUID();
            if (sFSpecialEffect.isMainEffect()) {
                ecw2.MainObjectGUID = sFSpecialEffect.getTargetObjectGUID();
            }
            this.MessageDelegator.a(gmp2, ecw2);
            this.MessageDelegator.w(ecw2);
        }
    }

    private void a(cvu cvu2) {
        switch (cvu2.eer) {
            case 1: {
                this.fi(cvu2.kl);
                break;
            }
            case 2: {
                for (SFSpecialEffect sFSpecialEffect : this.iCw.values()) {
                    this.removeEffect(sFSpecialEffect.getGUID());
                }
                this.iCw.clear();
                this.iCv.clear();
                this.iCt.clear();
                this.iCu.clear();
                break;
            }
            default: {
                return;
            }
        }
    }

    private boolean jp(SFGUID sFGUID) {
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)this.iCw.remove(sFGUID);
        if (sFSpecialEffect == null) {
            return false;
        }
        if (!sFSpecialEffect.hasInfiniteDuration()) {
            this.iCv.b(sFSpecialEffect.getStartTime().TotalTime + sFSpecialEffect.getDuration(), sFSpecialEffect);
        }
        this.removeEffect(sFGUID);
        return true;
    }

    private boolean jq(SFGUID sFGUID) {
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)this.iCt.remove(sFGUID);
        if (sFSpecialEffect != null) {
            this.iCu.b(sFSpecialEffect.getStartTime().TotalTime, sFSpecialEffect);
            return true;
        }
        return false;
    }

    private void cwp() {
        Iterator iterator = this.lJR.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)iterator.next();
            if (sFSpecialEffect.getAudioDuration().floatValue() == -1.0f) continue;
            double d2 = sFSpecialEffect.getDuration();
            if ((double)sFSpecialEffect.getAudioDuration().floatValue() > d2) {
                d2 = sFSpecialEffect.getAudioDuration().floatValue();
            }
            this.iCv.a(sFSpecialEffect.getStartTime().TotalTime + d2 + (double)sFSpecialEffect.getEffectDelayTime(), sFSpecialEffect);
            iterator.remove();
        }
    }
}

