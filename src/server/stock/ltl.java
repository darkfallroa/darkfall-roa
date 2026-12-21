// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ltl
extends esw
implements lct {
    private static final aej aP = new aej("Confirmation Server");
    private final Map ltR = new HashMap();
    private final hql ltS = new hql();
    private final List ltT = kvs.Il(5);
    private boolean Initialized;
    private SFGUID ltU;
    private boolean ltV;

    public ltl() {
        this.setGUID(bvd.cXc);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        assert (this.Initialized);
        assert (kax.bz(sFGameTime));
        LinkedList<Cloneable> linkedList = new LinkedList<Cloneable>();
        for (SFGUID sFGUID : this.ltR.keySet()) {
            object = (giv)this.ltR.get(sFGUID);
            if (!(sFGameTime.TotalTime > ((giv)object).hpu.iPe)) continue;
            linkedList.add(sFGUID);
        }
        if (!this.ltT.isEmpty()) {
            int n2 = this.ltT.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                object = (SFGUID)this.ltT.get(i2);
                linkedList.add((Cloneable)object);
            }
            this.ltT.clear();
        }
        for (SFGUID sFGUID : linkedList) {
            object = (giv)this.ltR.get(sFGUID);
            this.a(hzt.a(this.ltS, ((SFMessageBase)object).cC(), new klt(sFGUID)));
            this.ltR.remove(sFGUID);
            this.ltV = true;
        }
        if (this.ltV) {
            if (this.ltU != null) {
                void var4_9;
                Iterator<Object> iterator = new lni[this.ltR.size()];
                boolean n3 = false;
                for (giv giv2 : this.ltR.values()) {
                    iterator[++var4_9] = giv2.hpu;
                }
                assert (var4_9 == ((Iterator<Object>)iterator).length);
                this.a(ech.a(this.ltS, this.ltU, iterator));
            }
            this.ltV = false;
        }
    }

    @Override
    public void initialize() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.initialize();
    }

    @Override
    public void cleanUp() {
        assert (this.Initialized);
        super.cleanUp();
        this.Initialized = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        switch (sFMessageBase.caC()) {
            case 18177: {
                this.a((bic)sFMessageBase);
                break;
            }
            case 18179: {
                this.a((giv)sFMessageBase);
                break;
            }
            case 18181: {
                this.a((cee)sFMessageBase);
                break;
            }
            case 18182: {
                this.a((dvw)sFMessageBase);
                break;
            }
            default: {
                assert (false);
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(bic bic2) {
        if (bic2.aeo) {
            assert (this.ltU == null);
            this.ltU = bic2.cC();
        } else {
            assert (this.ltU == bic2.cC());
            this.ltU = null;
        }
    }

    private void a(dvw dvw2) {
        SFGUID sFGUID = dvw2.cC();
        this.ltT.add(sFGUID);
    }

    private void a(giv giv2) {
        SFGUID sFGUID = giv2.hpu.abu;
        if (sFGUID == null) {
            return;
        }
        if (this.ltR.containsKey(sFGUID)) {
            return;
        }
        this.ltR.put(sFGUID, giv2);
        this.ltV = true;
    }

    private void a(cee cee2) {
        sk sk2 = cee2.dAn;
        SFGUID sFGUID = sk2.NS;
        giv giv2 = (giv)this.ltR.get(sFGUID);
        if (giv2 == null) {
            aP.error("no request found for " + sFGUID + ", ConfirmationSatisfyMessage=" + cee2);
            return;
        }
        this.ltR.remove(sFGUID);
        this.ltV = true;
        this.a(hzt.a(this.ltS, giv2.cC(), sk2));
    }

    private void a(SFMessageBase sFMessageBase) {
        this.MessageDelegator.w(sFMessageBase);
    }
}

