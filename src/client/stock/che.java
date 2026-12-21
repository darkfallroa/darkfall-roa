// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class che
extends cgf
implements cgj {
    private Set pbm = ner.rzl();
    private chi pbn = null;
    private boolean pbo = true;
    private npu aoxf = null;
    private final ndk cjwg = new hwk(this);
    private boolean pbp = false;
    private Map pbq = ner.rzk();
    private Set oyo = ner.rzl();

    boolean whe() {
        if (!SFDarkfallConfig.bpii) {
            return true;
        }
        npu npu2 = SFGuiManagerDarkfall.aoff.mkz().anvb.whi();
        if (this.aoxf != npu2) {
            if (this.aoxf != null) {
                this.aoxf.sqw().aaa(false, this.cjwg);
            }
            npu2.sqw().aaa(true, this.cjwg);
            this.aoxf = npu2;
        }
        return npu2.sse();
    }

    public void bvp(boolean bl) {
        this.pbo = bl;
        if (this.pbq == null || this.pbq.isEmpty()) {
            return;
        }
        Map map2 = ner.rzk();
        for (Map.Entry entry : this.pbq.entrySet()) {
            if (!bl) {
                this.auh((SFGUID)entry.getValue());
                map2.put((cuv)entry.getKey(), null);
                continue;
            }
            map2.put((cuv)entry.getKey(), entry.getValue() == null ? this.aah((cuv)entry.getKey()) : (SFGUID)entry.getValue());
        }
        this.pbq = map2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17950: {
                this.aaa((gfm)sFMessageBase);
                break;
            }
            case 17951: {
                this.aaa((gfh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.oyo.isEmpty()) {
            Iterator iterator = this.oyo.iterator();
            while (iterator.hasNext()) {
                cuv cuv2 = (cuv)iterator.next();
                if (cuv2.isCleanedUp()) {
                    iterator.remove();
                    continue;
                }
                if (cuv2.gdz() == null || !cuv2.gdz().gas() || cuv2.gdz().gau() == null) continue;
                iterator.remove();
                if (!this.pbp && cuv2.hal()) continue;
                assert (!this.pbq.containsKey(cuv2));
                SFGUID sFGUID = this.aah(cuv2);
                this.pbq.put(cuv2, sFGUID);
            }
        }
    }

    private void aaa(gfh gfh2) {
        this.bvp(!this.pbo);
    }

    private void aaa(gfm gfm2) {
        if (gfm2.ajak) {
            this.fwk();
            return;
        }
        if (gfm2.eiy == null) {
            return;
        }
        if (gfm2.afsn) {
            if (this.pbm.contains(gfm2.eiy)) {
                return;
            }
            this.aul(gfm2.eiy);
        } else {
            this.aun(gfm2.eiy);
        }
    }

    private void fwk() {
        this.oyo.clear();
        for (SFGUID sFGUID : this.pbq.values()) {
            if (sFGUID == null) continue;
            this.auh(sFGUID);
        }
        this.pbq.clear();
        this.pbm.clear();
    }

    private void aul(SFGUID sFGUID) {
        this.pbm.add(sFGUID);
        if (this.pbn == null) {
            return;
        }
        cuv cuv2 = this.pbn.auq(sFGUID);
        if (cuv2 == null) {
            return;
        }
        this.oyo.add(cuv2);
    }

    public boolean aum(SFGUID sFGUID) {
        return this.pbm.contains(sFGUID);
    }

    public void aaf(cuv cuv2) {
        if (cuv2 == null) {
            return;
        }
        if (!this.pbm.contains(cuv2.getGUID())) {
            return;
        }
        this.oyo.add(cuv2);
    }

    public void aag(cuv cuv2) {
        if (cuv2 == null) {
            return;
        }
        this.oyo.remove(cuv2);
        SFGUID sFGUID = (SFGUID)this.pbq.remove(cuv2);
        if (sFGUID != null) {
            this.auh(sFGUID);
        }
    }

    public void aaq(cuv cuv2) {
        if (cuv2 == null || !this.pbq.containsKey(cuv2)) {
            return;
        }
        this.auh((SFGUID)this.pbq.remove(cuv2));
        this.oyo.add(cuv2);
    }

    private void aun(SFGUID sFGUID) {
        Object object;
        Object object2 = this.oyo.iterator();
        while (object2.hasNext()) {
            object = (cuv)object2.next();
            if (object == null || !sFGUID.equals(((SFObject)object).getGUID())) continue;
            object2.remove();
            break;
        }
        object2 = null;
        object = this.pbq.keySet().iterator();
        while (object.hasNext()) {
            cuv cuv2 = (cuv)object.next();
            if (cuv2 == null || !sFGUID.equals(cuv2.getGUID())) continue;
            object2 = cuv2;
            break;
        }
        if (object2 != null && (object = (SFGUID)this.pbq.remove(object2)) != null) {
            this.auh((SFGUID)object);
        }
        this.pbm.remove(sFGUID);
    }

    public final chi fwl() {
        return this.pbn;
    }

    public final void aaa(chi chi2) {
        this.pbn = chi2;
    }

    private SFGUID aah(cuv cuv2) {
        if (!this.pbo || !this.whe()) {
            return null;
        }
        if (cuv2 == null || cuv2.gdz() == null) {
            return null;
        }
        SFGUID sFGUID = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfw;
        gsk2.hjp = sFGUID;
        gsk2.ays(false);
        gsk2.ayt(false);
        gsk2.TargetObjectGUID = cuv2.gdz().getGUID();
        gsk2.TargetPosition = cuv2.gdz().gav();
        this.MessageDelegator.abd(gsk2);
        return sFGUID;
    }

    private void auh(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.MessageDelegator.abd(gsm2);
    }
}

