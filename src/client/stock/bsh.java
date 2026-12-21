// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class bsh
extends cgf {
    protected final SFPhysicalObject msw;
    protected final List msx = ner.dwb(2);
    private final Map msy = ner.rzk();
    private final Map msz = ner.rzk();
    private Set mta = ner.rzl();

    public bsh(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        assert (sFPhysicalObject.gvu());
        this.msw = sFPhysicalObject;
    }

    public final void abe(SFGameTime sFGameTime) {
        if (!this.msx.isEmpty()) {
            this.msx.clear();
        }
    }

    public final void exy() {
        this.msx.clear();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12545: {
                this.aaa((fmb)sFMessageBase);
                break;
            }
            case 12546: {
                this.aaa((fma)sFMessageBase);
                break;
            }
            case 12547: {
                this.aaa((fmf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final bse bvc(SFGUID sFGUID) {
        for (int i = this.msx.size() - 1; i >= 0; --i) {
            bse bse2 = (bse)this.msx.get(i);
            if (bse2 == null || bse2.hjk == null || sFGUID != null && bse2.hjk.equals(sFGUID) || !(bse2 instanceof bsc)) continue;
            bsc bsc2 = (bsc)bse2;
            if (bsc2.AttributeType != 352 || bsc2.Type != 2 || bsc2.Magnitude >= 0.0f) continue;
            return bse2;
        }
        return null;
    }

    public final bse exz() {
        if (this.msx.isEmpty()) {
            return null;
        }
        return (bse)this.msx.get(this.msx.size() - 1);
    }

    public final void aaa(int n, bsc bsc2) {
        this.aaa(n, bsc2.hjk, bsc2.hjl, bsc2.hjm, bsc2.AttributeType, bsc2.EffectType, bsc2.Magnitude, true, bsc2.hjo);
    }

    public final void aaa(int n, SFGUID sFGUID, int n2, int n3, int n4, int n5, float f, boolean bl, int n6) {
        if (n <= 0) {
            nhv.aav(5, "SFEventManager", "notifyEffectEventOccured() EventType is invalid.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFEventManager", "notifyEffectEventOccured() CauseObjectGUID is null.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFEventManager", "notifyEffectEventOccured() CauseResourceType is invalid.");
        } else if (n3 <= 0) {
            nhv.aav(5, "SFEventManager", "notifyEffectEventOccured() CauseSkillType is invalid.");
        } else {
            if (n4 <= 0) {
                nhv.aav(5, "SFEventManager", "notifyEffectEventOccured() AttributeType is invalid.");
                return;
            }
            if (n5 <= 0) {
                nhv.aav(5, "SFEventManager", "notifyEffectEventOccured() EffectType is invalid.");
                return;
            }
        }
        bsc bsc2 = new bsc();
        bsc2.Type = n;
        bsc2.mrz = this.msw.getMessageDelegator().fcs().TotalTime;
        bsc2.hjk = sFGUID;
        bsc2.TargetObjectGUID = this.msw.getGUID();
        bsc2.hjl = n2;
        bsc2.TargetResourceType = this.msw.getResourceType();
        bsc2.AttributeType = n4;
        bsc2.hjm = n3;
        bsc2.EffectType = n5;
        bsc2.Magnitude = f;
        bsc2.hjo = n6;
        this.aaa(bsc2, bl);
        if (n4 == 352 && f < 0.0f) {
            this.aad(f, sFGUID, this.msw.gvx().adb(352).aom() + f <= 0.0f);
        }
    }

    protected void aaa(bse bse2, boolean bl) {
        assert (bse2 != null);
        this.msx.add(bse2);
        if (bl) {
            this.aad(bse2);
        }
    }

    protected void aad(bse bse2) {
        assert (bse2 != null);
        List list = (List)this.msz.get(bse2.Type);
        if (list == null) {
            return;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            bsg bsg2 = (bsg)list.get(i);
            this.aaa(bsg2.GUID, bse2);
        }
    }

    protected abstract void aaa(SFGUID var1, bse var2);

    private void aaa(bsg bsg2) {
        assert (bsg2 != null);
        int[] nArray = bsg2.msu;
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(bsg2, nArray[i]);
        }
        this.msy.put(bsg2.GUID, bsg2);
    }

    private void aaa(fma fma2) {
        if (fma2.ahsc == null) {
            nhv.aav(5, "SFEventManager", "handleAddEffectEventListenerMessage() EventListenerGUID is null.");
            return;
        }
        if (fma2.msu == null || fma2.msu.length == 0) {
            nhv.aav(5, "SFEventManager", "handleAddEffectEventListenerMessage() EventTypes array is null or empty.");
            return;
        }
        if (fma2.mrx == null || fma2.mrx.length == 0) {
            nhv.aav(5, "SFEventManager", "handleAddEffectEventListenerMessage() EffectTypes array is null or empty.");
            return;
        }
        if (this.msy.containsKey(fma2.ahsc)) {
            nhv.aav(5, "SFEventManager", "handleAddEffectEventListenerMessage() EventListener " + String.valueOf(fma2.ahsc) + " is already added.");
            return;
        }
        bsd bsd2 = new bsd();
        bsd2.GUID = fma2.ahsc;
        bsd2.msu = fma2.msu;
        bsd2.mrx = fma2.mrx;
        this.aaa(bsd2);
    }

    private void aaa(fmb fmb2) {
        if (fmb2.ahsc == null) {
            nhv.aav(5, "SFEventManager", "handleAddEventListenerMessage() EventListenerGUID is null.");
            return;
        }
        if (fmb2.msu == null || fmb2.msu.length == 0) {
            nhv.aav(5, "SFEventManager", "handleAddEventListenerMessage() EventTypes array is null or empty.");
            return;
        }
        if (this.msy.containsKey(fmb2.ahsc)) {
            nhv.aav(5, "SFEventManager", "handleAddEventListenerMessage() EventListener " + String.valueOf(fmb2.ahsc) + " is already added.");
            return;
        }
        bsg bsg2 = new bsg();
        bsg2.GUID = fmb2.ahsc;
        bsg2.msu = fmb2.msu;
        this.aaa(bsg2);
    }

    private void aaa(fmf fmf2) {
        if (fmf2.ahsc == null) {
            nhv.aav(5, "SFEventManager", "handleRemoveEventListenerMessage() EventListenerGUID is null.");
            return;
        }
        bsg bsg2 = (bsg)this.msy.remove(fmf2.ahsc);
        if (bsg2 == null) {
            nhv.aav(5, "SFEventManager", "handleRemoveEventListenerMessage() EventListener " + String.valueOf(fmf2.ahsc) + " was not found.");
            return;
        }
        int[] nArray = bsg2.msu;
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            this.aab(bsg2, nArray[i]);
        }
    }

    private void aaa(bsg bsg2, int n) {
        assert (bsg2 != null);
        assert (n > 0);
        List list = (List)this.msz.get(n);
        if (list == null) {
            list = ner.dwb(3);
            this.msz.put(n, list);
        }
        if (list.contains(bsg2)) {
            nhv.aav(5, "SFEventManager", "registerEventListener() Listener " + String.valueOf(bsg2.GUID) + " has already been registered.");
            assert (false);
            return;
        }
        list.add(bsg2);
    }

    private void aab(bsg bsg2, int n) {
        assert (bsg2 != null);
        assert (n > 0);
        List list = (List)this.msz.get(n);
        if (list == null) {
            nhv.aav(5, "SFEventManager", "unregisterEventListener() Unable to remove listener " + String.valueOf(bsg2.GUID) + " from event '" + bsf.amb(n) + "'");
            return;
        }
        if (!list.remove(bsg2)) {
            nhv.aav(5, "SFEventManager", "unregisterEventListener() Listener " + String.valueOf(bsg2.GUID) + " was not listening to event '" + bsf.amb(n) + "'");
            assert (false);
            return;
        }
        if (list.isEmpty()) {
            this.msz.remove(n);
        }
    }

    public void aaa(bss bss2) {
        if (bss2 != null) {
            this.mta.add(bss2);
        }
    }

    public void aab(bss bss2) {
        if (bss2 != null) {
            this.mta.remove(bss2);
        }
    }

    private void aad(float f, SFGUID sFGUID, boolean bl) {
        for (bss bss2 : this.mta) {
            bss2.aac(f, sFGUID, bl);
        }
    }
}

