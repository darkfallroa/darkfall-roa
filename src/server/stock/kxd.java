// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kxd
extends esw
implements lct {
    private Set kOH = kvs.cgA();
    private lle inK = null;
    private boolean kOI = true;
    private boolean kOJ = false;
    private Map kOK = kvs.cgz();
    private Set jHu = kvs.cgA();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17950: {
                this.a((ezc)sFMessageBase);
                break;
            }
            case 17951: {
                this.a((ibb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.jHu.isEmpty()) {
            Iterator iterator = this.jHu.iterator();
            while (iterator.hasNext()) {
                dll dll2 = (dll)iterator.next();
                if (dll2.bu() == null || !dll2.bu().dY() || dll2.bu().Jr() == null) continue;
                iterator.remove();
                if (!this.kOJ && dll2.eS()) continue;
                assert (!this.kOK.containsKey(dll2));
                SFGUID sFGUID = this.j(dll2);
                this.kOK.put(dll2, sFGUID);
            }
        }
    }

    private void a(ibb ibb2) {
        boolean bl2 = this.kOI;
        boolean bl3 = this.kOI = !this.kOI;
        if (this.kOK != null && !this.kOK.isEmpty()) {
            Map map2 = kvs.cgz();
            for (Map.Entry entry : this.kOK.entrySet()) {
                if (bl2) {
                    assert (entry.getValue() != null);
                    this.la((SFGUID)entry.getValue());
                    map2.put(entry.getKey(), null);
                    continue;
                }
                assert (entry.getValue() == null);
                SFGUID sFGUID = this.j((dll)entry.getKey());
                map2.put(entry.getKey(), sFGUID);
            }
            this.kOK = map2;
        }
    }

    private void a(ezc ezc2) {
        if (ezc2.fJr) {
            this.cib();
            return;
        }
        if (ezc2.OB == null) {
            return;
        }
        if (ezc2.aeo) {
            if (this.kOH.contains(ezc2.OB)) {
                return;
            }
            this.mv(ezc2.OB);
        } else {
            this.km(ezc2.OB);
        }
    }

    private void cib() {
        this.jHu.clear();
        for (SFGUID sFGUID : this.kOK.values()) {
            if (sFGUID == null) continue;
            this.la(sFGUID);
        }
        this.kOK.clear();
        this.kOH.clear();
    }

    private void mv(SFGUID sFGUID) {
        this.kOH.add(sFGUID);
        dll dll2 = this.inK.mN(sFGUID);
        if (dll2 == null) {
            return;
        }
        this.jHu.add(dll2);
    }

    public void h(dll dll2) {
        if (dll2 == null) {
            return;
        }
        if (!this.kOH.contains(dll2.getGUID())) {
            return;
        }
        this.jHu.add(dll2);
    }

    public void i(dll dll2) {
        if (dll2 == null) {
            return;
        }
        this.jHu.remove(dll2);
        SFGUID sFGUID = (SFGUID)this.kOK.remove(dll2);
        if (sFGUID != null) {
            this.la(sFGUID);
        }
    }

    private void km(SFGUID sFGUID) {
        Object object;
        Object object2 = this.jHu.iterator();
        while (object2.hasNext()) {
            object = (dll)object2.next();
            if (object == null || !sFGUID.equals(((kof)object).getGUID())) continue;
            object2.remove();
            break;
        }
        object2 = null;
        object = this.kOK.keySet().iterator();
        while (object.hasNext()) {
            dll dll2 = (dll)object.next();
            if (dll2 == null || !sFGUID.equals(dll2.getGUID())) continue;
            object2 = dll2;
            break;
        }
        if (object2 != null && (object = (SFGUID)this.kOK.remove(object2)) != null) {
            this.la((SFGUID)object);
        }
        this.kOH.remove(sFGUID);
    }

    public final lle cic() {
        return this.inK;
    }

    public final void a(lle lle2) {
        this.inK = lle2;
    }

    private SFGUID j(dll dll2) {
        if (!this.kOI) {
            return null;
        }
        SFGUID sFGUID = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.SpecialEffectType = lut.lyc;
        gmp2.kl = sFGUID;
        gmp2.kt(false);
        gmp2.ku(false);
        gmp2.TargetObjectGUID = dll2.bu().getGUID();
        gmp2.TargetPosition = dll2.bu().getPosition();
        this.MessageDelegator.w(gmp2);
        return sFGUID;
    }

    private void la(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.MessageDelegator.w(cvu2);
    }
}

