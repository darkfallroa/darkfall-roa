// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class gsz
extends esw {
    protected final gcu acg;
    protected final List hFj = kvs.Il(2);
    private final Map hFk = kvs.cgz();
    private final Map hFl = kvs.cgz();

    public gsz(gcu gcu2) {
        assert (gcu2 != null);
        assert (gcu2.isServerObject());
        this.acg = gcu2;
    }

    public final void doTick(SFGameTime sFGameTime) {
        if (!this.hFj.isEmpty()) {
            this.hFj.clear();
        }
    }

    public final void bjl() {
        this.hFj.clear();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12545: {
                this.a((sg)sFMessageBase);
                break;
            }
            case 12546: {
                this.a((htf)sFMessageBase);
                break;
            }
            case 12547: {
                this.a((knj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final kcj bjm() {
        if (this.hFj.isEmpty()) {
            return null;
        }
        return (kcj)this.hFj.get(this.hFj.size() - 1);
    }

    public final void a(int n2, fsm fsm2) {
        this.a(n2, fsm2.IW, fsm2.NG, fsm2.IY, fsm2.AttributeType, fsm2.EffectType, fsm2.Magnitude, true, fsm2.hQ);
    }

    public final void a(int n2, SFGUID sFGUID, int n3, int n4, int n5, int n6, float f2, boolean bl2, int n7) {
        if (n2 <= 0) {
            dkh.c(5, "SFEventManager", "notifyEffectEventOccured() EventType is invalid.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFEventManager", "notifyEffectEventOccured() CauseObjectGUID is null.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFEventManager", "notifyEffectEventOccured() CauseResourceType is invalid.");
        } else if (n4 <= 0) {
            dkh.c(5, "SFEventManager", "notifyEffectEventOccured() CauseSkillType is invalid.");
        } else {
            if (n5 <= 0) {
                dkh.c(5, "SFEventManager", "notifyEffectEventOccured() AttributeType is invalid.");
                return;
            }
            if (n6 <= 0) {
                dkh.c(5, "SFEventManager", "notifyEffectEventOccured() EffectType is invalid.");
                return;
            }
        }
        fsm fsm2 = new fsm();
        fsm2.Type = n2;
        fsm2.kjk = this.acg.getMessageDelegator().yx().TotalTime;
        fsm2.IW = sFGUID;
        fsm2.TargetObjectGUID = this.acg.getGUID();
        fsm2.NG = n3;
        fsm2.TargetResourceType = this.acg.br();
        fsm2.AttributeType = n5;
        fsm2.IY = n4;
        fsm2.EffectType = n6;
        fsm2.Magnitude = f2;
        fsm2.hQ = n7;
        this.a(fsm2, bl2);
    }

    protected void a(kcj kcj2, boolean bl2) {
        assert (kcj2 != null);
        this.hFj.add(kcj2);
        if (bl2) {
            this.a(kcj2);
        }
    }

    protected void a(kcj kcj2) {
        assert (kcj2 != null);
        List list = (List)this.hFl.get(kcj2.Type);
        if (list == null) {
            return;
        }
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            hfz hfz2 = (hfz)list.get(i2);
            this.a(hfz2.GUID, kcj2);
        }
    }

    protected abstract void a(SFGUID var1, kcj var2);

    private void a(hfz hfz2) {
        assert (hfz2 != null);
        int[] nArray = hfz2.NQ;
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(hfz2, nArray[i2]);
        }
        this.hFk.put(hfz2.GUID, hfz2);
    }

    private void a(htf htf2) {
        if (htf2.NP == null) {
            dkh.c(5, "SFEventManager", "handleAddEffectEventListenerMessage() EventListenerGUID is null.");
            return;
        }
        if (htf2.NQ == null || htf2.NQ.length == 0) {
            dkh.c(5, "SFEventManager", "handleAddEffectEventListenerMessage() EventTypes array is null or empty.");
            return;
        }
        if (htf2.dCg == null || htf2.dCg.length == 0) {
            dkh.c(5, "SFEventManager", "handleAddEffectEventListenerMessage() EffectTypes array is null or empty.");
            return;
        }
        if (this.hFk.containsKey(htf2.NP)) {
            dkh.c(5, "SFEventManager", "handleAddEffectEventListenerMessage() EventListener " + htf2.NP + " is already added.");
            return;
        }
        cfd cfd2 = new cfd();
        cfd2.GUID = htf2.NP;
        cfd2.NQ = htf2.NQ;
        cfd2.dCg = htf2.dCg;
        this.a(cfd2);
    }

    private void a(sg sg2) {
        if (sg2.NP == null) {
            dkh.c(5, "SFEventManager", "handleAddEventListenerMessage() EventListenerGUID is null.");
            return;
        }
        if (sg2.NQ == null || sg2.NQ.length == 0) {
            dkh.c(5, "SFEventManager", "handleAddEventListenerMessage() EventTypes array is null or empty.");
            return;
        }
        if (this.hFk.containsKey(sg2.NP)) {
            dkh.c(5, "SFEventManager", "handleAddEventListenerMessage() EventListener " + sg2.NP + " is already added.");
            return;
        }
        hfz hfz2 = new hfz();
        hfz2.GUID = sg2.NP;
        hfz2.NQ = sg2.NQ;
        this.a(hfz2);
    }

    private void a(knj knj2) {
        if (knj2.NP == null) {
            dkh.c(5, "SFEventManager", "handleRemoveEventListenerMessage() EventListenerGUID is null.");
            return;
        }
        hfz hfz2 = (hfz)this.hFk.remove(knj2.NP);
        if (hfz2 == null) {
            dkh.c(5, "SFEventManager", "handleRemoveEventListenerMessage() EventListener " + knj2.NP + " was not found.");
            return;
        }
        int[] nArray = hfz2.NQ;
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.b(hfz2, nArray[i2]);
        }
    }

    private void a(hfz hfz2, int n2) {
        assert (hfz2 != null);
        assert (n2 > 0);
        List list = (List)this.hFl.get(n2);
        if (list == null) {
            list = kvs.Il(3);
            this.hFl.put(n2, list);
        }
        if (list.contains(hfz2)) {
            dkh.c(5, "SFEventManager", "registerEventListener() Listener " + hfz2.GUID + " has already been registered.");
            assert (false);
            return;
        }
        list.add(hfz2);
    }

    private void b(hfz hfz2, int n2) {
        assert (hfz2 != null);
        assert (n2 > 0);
        List list = (List)this.hFl.get(n2);
        if (list == null) {
            dkh.c(5, "SFEventManager", "unregisterEventListener() Unable to remove listener " + hfz2.GUID + " from event '" + aid.dQ(n2) + "'");
            return;
        }
        if (!list.remove(hfz2)) {
            dkh.c(5, "SFEventManager", "unregisterEventListener() Listener " + hfz2.GUID + " was not listening to event '" + aid.dQ(n2) + "'");
            assert (false);
            return;
        }
        if (list.isEmpty()) {
            this.hFl.remove(n2);
        }
    }
}

