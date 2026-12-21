// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect2DWorldPosition;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingle2DAudio;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class dox
extends cgf
implements cgj {
    protected boolean ServerObject = false;
    private int yig = 1;
    private int yih = 0;
    private static Map yii = SFGamelogicInfo.jde();
    private Map yij = ner.rzk();
    private nkt yik = new nkt();
    private nkt yil = new nkt();
    private Map yim = ner.rzk();
    private Set yin = ner.rzl();
    protected boolean yio = false;
    private nkj yip;
    private List yiq = ner.rzj();
    private static final double aoqc = 10.0;

    public static final Map jde() {
        return yii;
    }

    public void jdf() {
    }

    public SFGUID xja() {
        return SFSpecialEffect2DWorldPosition.getHoveredArrowGUID();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.abr(sFGameTime);
        this.abs(sFGameTime);
    }

    protected void abr(SFGameTime sFGameTime) {
        if (this.yio) {
            return;
        }
        this.abu(sFGameTime);
        this.adk(sFGameTime);
        this.abt(sFGameTime);
        this.jdi();
    }

    public int jdh() {
        return this.yim.size();
    }

    @Override
    public void initialize() {
        super.initialize();
        SFSpecialEffectAtom.setSpecialEffectMessageDelegator(this.MessageDelegator);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1027: {
                this.handleObjectRemoveMessage((gdg)sFMessageBase);
                break;
            }
            case 13057: {
                this.aaa((gsk)sFMessageBase);
                break;
            }
            case 13058: {
                this.aaa((gsm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected final SFSpecialEffect bcb(SFGUID sFGUID) {
        return (SFSpecialEffect)this.yim.get(sFGUID);
    }

    protected final boolean abi(int n, SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        for (SFSpecialEffect sFSpecialEffect : this.yim.values()) {
            if (sFSpecialEffect.getSpecialEffectType() != n || sFSpecialEffect.getTargetObjectGUID() == null || !sFSpecialEffect.getTargetObjectGUID().equalsWithoutNodeID(sFGUID)) continue;
            return true;
        }
        for (SFSpecialEffect sFSpecialEffect : this.yij.values()) {
            if (sFSpecialEffect.getSpecialEffectType() != n || sFSpecialEffect.getTargetObjectGUID() == null || !sFSpecialEffect.getTargetObjectGUID().equalsWithoutNodeID(sFGUID)) continue;
            return true;
        }
        return false;
    }

    protected final List bwp(SFGUID sFGUID) {
        ArrayList<SFSpecialEffect> arrayList = new ArrayList<SFSpecialEffect>();
        if (sFGUID == null) {
            return arrayList;
        }
        for (SFSpecialEffect sFSpecialEffect : this.yim.values()) {
            if (sFSpecialEffect.getTargetObjectGUID() == null || !sFSpecialEffect.getTargetObjectGUID().equalsWithoutNodeID(sFGUID)) continue;
            arrayList.add(sFSpecialEffect);
        }
        for (SFSpecialEffect sFSpecialEffect : this.yij.values()) {
            if (sFSpecialEffect.getTargetObjectGUID() == null || !sFSpecialEffect.getTargetObjectGUID().equalsWithoutNodeID(sFGUID)) continue;
            arrayList.add(sFSpecialEffect);
        }
        return arrayList;
    }

    protected final SFSpecialEffect cck(int n) {
        int n2;
        int n3 = n == SFSpecialEffectConstants.yht ? 3 : (n == SFSpecialEffectConstants.yhu ? 2 : (n2 = n == SFSpecialEffectConstants.yhv ? 1 : 0));
        if (!this.ServerObject && n > 0 && n2 > 0) {
            SFSpecialEffectSingle2DAudio sFSpecialEffectSingle2DAudio = (SFSpecialEffectSingle2DAudio)new SFSpecialEffectFactory().createSpecialEffect(64);
            sFSpecialEffectSingle2DAudio.setDefaultValues();
            sFSpecialEffectSingle2DAudio.setSpecialEffectType(n);
            sFSpecialEffectSingle2DAudio.setXMLFileName("audio/duel/df_duel_countdown_" + n2 + ".xml");
            sFSpecialEffectSingle2DAudio.setServerObject(false);
            return sFSpecialEffectSingle2DAudio;
        }
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)yii.get(n);
        if (sFSpecialEffect == null) {
            return null;
        }
        SFSpecialEffect sFSpecialEffect2 = sFSpecialEffect.createCopy();
        sFSpecialEffect2.setServerObject(false);
        return sFSpecialEffect2;
    }

    protected final void bcc(SFGUID sFGUID) {
        if (this.bce(sFGUID)) {
            return;
        }
        if (this.bcd(sFGUID)) {
            return;
        }
        if (this.yio) {
            this.MessageDelegator.bel(sFGUID);
            return;
        }
    }

    protected final void aaa(SFSpecialEffect sFSpecialEffect) {
        assert (sFSpecialEffect != null);
        if (this instanceof doy) {
            if (!SFSpecialEffectConstants.ycx) {
                return;
            }
            sFSpecialEffect.setServerObject(false);
            this.aag(sFSpecialEffect);
        } else {
            sFSpecialEffect.setServerObject(true);
        }
        ++this.yig;
        sFSpecialEffect.setEffectInstanceID(this.yig);
        if (sFSpecialEffect.getGUID() == null) {
            sFSpecialEffect.setGUID(this.MessageDelegator.kbu());
        }
        if (sFSpecialEffect.getGUID() == null) {
            if (sFSpecialEffect.isMainEffect() && sFSpecialEffect.getTargetObjectGUID() != null) {
                this.MessageDelegator.bel(sFSpecialEffect.getTargetObjectGUID());
                sFSpecialEffect.setTargetObjectGUID(null);
            }
            return;
        }
        this.yij.put(sFSpecialEffect.getGUID(), sFSpecialEffect);
        assert (sFSpecialEffect.getStartTime() != null);
        assert (sFSpecialEffect.getStartTime().TotalTime >= 0.1);
        this.yik.aaa(sFSpecialEffect.getStartTime().TotalTime, sFSpecialEffect);
        if (sFSpecialEffect.getGUID().getObjectSpaceGUID() != this.GUID.getObjectSpaceGUID()) {
            SFGUID sFGUID = sFSpecialEffect.getGUID().getOSGUID();
            if (((dxg)this.MessageDelegator).kbs().beo(sFGUID) == null) {
                ((dxg)this.MessageDelegator).kbs().aaa(sFGUID);
            }
        }
    }

    private void aag(SFSpecialEffect sFSpecialEffect) {
        if (sFSpecialEffect.getShipAnchor() != null) {
            return;
        }
        rop rop2 = rop.bwv(sFSpecialEffect.getGUID());
        if (rop2 != null) {
            sFSpecialEffect.setShipAnchor(rop2);
            return;
        }
        if (sFSpecialEffect.isMainEffect() || !rop.cmr(sFSpecialEffect.getSpecialEffectName())) {
            return;
        }
        SFGUID sFGUID = sFSpecialEffect.getTargetObjectGUID();
        SFVector3 sFVector3 = sFSpecialEffect.getTargetPosition();
        if (sFGUID == null || sFVector3 == null) {
            return;
        }
        SFGUID sFGUID2 = rop.abo(((dxg)this.MessageDelegator).kbs().aad(sFGUID));
        if (sFGUID2 == null) {
            return;
        }
        rop rop3 = rop.aas(sFGUID2, sFVector3);
        if (rop3 == null) {
            return;
        }
        sFSpecialEffect.setShipAnchor(rop3);
    }

    protected void abs(SFGameTime sFGameTime) {
        if (this.yim.isEmpty()) {
            return;
        }
        for (SFSpecialEffect sFSpecialEffect : this.yim.values()) {
            sFSpecialEffect.doTick(sFGameTime);
        }
    }

    private void abt(SFGameTime sFGameTime) {
        List list = this.yil.aiz(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        for (SFSpecialEffect sFSpecialEffect : list) {
            assert (!sFSpecialEffect.hasInfiniteDuration());
            if (sFSpecialEffect.getState() != 5) {
                // empty if block
            }
            this.yim.remove(sFSpecialEffect.getGUID());
            this.removeEffect(sFSpecialEffect.getGUID());
        }
    }

    private void removeEffect(SFGUID sFGUID) {
        Object object;
        if (this.yio) {
            this.MessageDelegator.bel(sFGUID);
            return;
        }
        if (sFGUID.getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
            this.MessageDelegator.aoi(sFGUID);
            return;
        }
        if (this.GUID.getNodeID() >= 1024 && (object = this.MessageDelegator.kbw().kbs().beo(sFGUID.getOSGUID())) != null) {
            ((dxg)object).aoi(sFGUID);
            return;
        }
        nfz.bmy(sFGUID);
        object = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
        ((gdg)object).cqn(gdg.aiuy);
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void abu(SFGameTime sFGameTime) {
        List list = this.yik.aiz(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        for (SFSpecialEffect sFSpecialEffect : list) {
            this.yij.remove(sFSpecialEffect.getGUID());
            if (!sFSpecialEffect.hasInfiniteDuration()) {
                if (sFSpecialEffect.getAudioDuration() != null) {
                    this.yiq.add(sFSpecialEffect);
                } else {
                    this.yil.aaa(sFSpecialEffect.getStartTime().TotalTime + sFSpecialEffect.getDuration() + (double)sFSpecialEffect.getEffectDelayTime(), sFSpecialEffect);
                }
            }
            this.yim.put(sFSpecialEffect.getGUID(), sFSpecialEffect);
            if (this.yio) continue;
            this.MessageDelegator.aaa(sFSpecialEffect);
        }
    }

    private void jdi() {
        if (this.yin.isEmpty()) {
            return;
        }
        Iterator iterator = this.yin.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            SFSpecialEffect sFSpecialEffect = this.bcb(sFGUID);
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
    protected final void handleObjectRemoveMessage(gdg gdg2) {
        if (gdg2.eer == null) {
            return;
        }
        if (gdg2.bsf().equals(this.GUID)) {
            return;
        }
        this.bcc(gdg2.eer);
    }

    protected void aaa(gsk gsk2) {
        Object object;
        SFSpecialEffect sFSpecialEffect = this.cck(gsk2.getSpecialEffectType());
        if (sFSpecialEffect == null) {
            return;
        }
        if (gsk2.ciw() != null) {
            sFSpecialEffect.setGUID(gsk2.ciw());
        }
        sFSpecialEffect.setTargetObjectGUID(gsk2.getTargetObjectGUID());
        sFSpecialEffect.setTargetPosition(gsk2.fuw());
        if (sFSpecialEffect.isMainEffect()) {
            if (sFSpecialEffect.getTargetObjectGUID() != null) {
                // empty if block
            }
            object = this.MessageDelegator.kbu();
            sFSpecialEffect.setTargetObjectGUID((SFGUID)object);
        } else if (sFSpecialEffect.getTargetObjectGUID() == null) {
            return;
        }
        if (gsk2.lni() > 0) {
            int n = gsk2.lni();
            if ((n & 1) > 0) {
                if (gsk2.getSourceObjectGUID() == null) {
                    return;
                }
                sFSpecialEffect.setSourceObjectGUID(gsk2.getSourceObjectGUID());
            }
            if ((n & 2) > 0) {
                if (gsk2.fuv() == null) {
                    return;
                }
                sFSpecialEffect.setSourcePosition(gsk2.fuv());
            }
            if ((n & 4) > 0) {
                if (gsk2.getSourceRotation() == null) {
                    return;
                }
                sFSpecialEffect.setSourceRotation(gsk2.getSourceRotation());
            }
            if ((n & 8) > 0) {
                if (gsk2.getDuration() <= 0.0 && gsk2.getDuration() != -2.0) {
                    return;
                }
                sFSpecialEffect.setDuration(gsk2.getDuration());
            }
            if ((n & 0x10) > 0) {
                if (gsk2.ghz() <= 0.0f || gsk2.ghz() > 1.0f) {
                    return;
                }
                sFSpecialEffect.setPower(gsk2.ghz());
                sFSpecialEffect.setPowerRadius(gsk2.getPowerRadius());
            }
            if ((n & 0x40) > 0) {
                sFSpecialEffect.setWearerScale(gsk2.getPowerRadius());
            }
            if ((n & 0x20) > 0) {
                sFSpecialEffect.setTargetObjectExistsInEngineOnly(true);
            }
        }
        object = null;
        object = gsk2.lng() ? new SFGameTime(0.0, this.MessageDelegator.fcs().TotalTime + gsk2.getStartTime(), 0, 0) : this.MessageDelegator.fcs();
        sFSpecialEffect.setStartTime((SFGameTime)object);
        this.aaa(sFSpecialEffect);
        if (gsk2.lnh()) {
            gse gse2 = (gse)this.MessageDelegator.aap(13059, this.GUID, gsk2.aej());
            gse2.hjp = sFSpecialEffect.getGUID();
            if (sFSpecialEffect.isMainEffect()) {
                gse2.MainObjectGUID = sFSpecialEffect.getTargetObjectGUID();
            }
            this.MessageDelegator.aab(gsk2, gse2);
            this.MessageDelegator.abd(gse2);
        }
    }

    private void aaa(gsm gsm2) {
        switch (gsm2.ajtn) {
            case 1: {
                this.bcc(gsm2.hjp);
                break;
            }
            case 2: {
                for (SFSpecialEffect sFSpecialEffect : this.yim.values()) {
                    this.removeEffect(sFSpecialEffect.getGUID());
                }
                this.yim.clear();
                this.yil.clear();
                this.yij.clear();
                this.yik.clear();
                this.yiq.clear();
                break;
            }
            default: {
                return;
            }
        }
    }

    private boolean bcd(SFGUID sFGUID) {
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)this.yim.remove(sFGUID);
        if (sFSpecialEffect == null) {
            return false;
        }
        if (!sFSpecialEffect.hasInfiniteDuration()) {
            this.yil.aab(sFSpecialEffect.getStartTime().TotalTime + sFSpecialEffect.getDuration(), sFSpecialEffect);
        }
        if (!this.yiq.isEmpty()) {
            this.yiq.remove(sFSpecialEffect);
        }
        this.removeEffect(sFGUID);
        return true;
    }

    private boolean bce(SFGUID sFGUID) {
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)this.yij.remove(sFGUID);
        if (sFSpecialEffect != null) {
            this.yik.aab(sFSpecialEffect.getStartTime().TotalTime, sFSpecialEffect);
            return true;
        }
        return false;
    }

    private void adk(SFGameTime sFGameTime) {
        if (this.yiq.isEmpty()) {
            return;
        }
        Iterator iterator = this.yiq.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)iterator.next();
            if (sFSpecialEffect.getAudioDuration().floatValue() != -1.0f) {
                double d = sFSpecialEffect.getDuration();
                if ((double)sFSpecialEffect.getAudioDuration().floatValue() > d) {
                    d = sFSpecialEffect.getAudioDuration().floatValue();
                }
                this.yil.aaa(sFSpecialEffect.getStartTime().TotalTime + d + (double)sFSpecialEffect.getEffectDelayTime(), sFSpecialEffect);
                iterator.remove();
                continue;
            }
            if (!(sFGameTime.TotalTime - sFSpecialEffect.getStartTime().TotalTime > 10.0)) continue;
            nhv.aav(4, "SFSpecialEffectManager", "checkForExpirableEffectsAwaitingAudioDuration() '" + sFSpecialEffect.getSpecialEffectName() + "' waited 10.0s for an audio duration that never arrived - expiring it on its own duration (" + sFSpecialEffect.getDuration() + "s)");
            this.yil.aaa(sFSpecialEffect.getStartTime().TotalTime + sFSpecialEffect.getDuration() + (double)sFSpecialEffect.getEffectDelayTime(), sFSpecialEffect);
            iterator.remove();
        }
    }
}

