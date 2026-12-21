// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lfu
extends esw
implements iis {
    private static Map lhA = kvs.cgz();
    private static Map lhB = kvs.cgz();
    private static Map lhC = kvs.cgz();
    private SFGUID eoW = null;
    private Map lhD = kvs.cgz();
    private lpw lhE = null;
    private SFGUID lhF = null;
    private SFMessageBase lhG = null;
    private final cyl gYp;
    private int lhH;
    private Map lhI = kvs.cgz();
    private int lhJ;
    private Map lhK = kvs.cgz();
    private SFGUID kT;
    private boolean lhL;
    private final boolean lhM;

    public lfu(cyl cyl2) {
        this.gYp = cyl2;
        this.lhH = 0;
        boolean bl2 = this.lhM = !this.gYp.egR;
        if (this.lhM) {
            this.lhE = new lpw();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.lhM) {
            bsu bsu2 = (bsu)this.MessageDelegator.b(266, this.getGUID(), bvd.cUA);
            bsu2.awN = 0;
            bsu2.NodeID = this.gYp.GUID.getNodeID();
            bsu2.pt = SFGUID.RESERVED_GUID;
            bsu2.ab = SFGUID.RESERVED_GUID;
            bsu2.cOK = 5000;
            this.MessageDelegator.b(bsu2);
        }
    }

    @Override
    public void cleanUp() {
        if (this.eoW != null) {
            bsu bsu2 = (bsu)this.MessageDelegator.b(266, SFGUID.RESERVED_GUID, new SFGUID(this.eoW.getNodeID(), 1800, 2));
            bsu2.awN = 2;
            bsu2.NodeID = this.gYp.GUID.getNodeID();
            bsu2.pt = SFGUID.RESERVED_GUID;
            bsu2.ab = this.eoW;
            bsu2.cOK = 5000;
            this.MessageDelegator.b(bsu2);
            this.eoW = null;
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 267: {
                this.a((fjm)sFMiddlewareMessage);
                return;
            }
            case 268: {
                this.a((dgc)sFMiddlewareMessage);
                return;
            }
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    private final void a(fjm fjm2) {
        if (!fjm2.fm) {
            return;
        }
        this.eoW = fjm2.ab;
    }

    private final void a(dgc dgc2) {
        assert (this.lhE != null);
        if (this.lhE.a(this.MessageDelegator.yx(), this.lhJ, dgc2.eqm, dgc2.eqn, dgc2.eqq, dgc2.eqo, dgc2.eqr, dgc2.eqp)) {
            float f2 = this.lhE.cpe();
            for (idi idi2 : this.lhI.values()) {
                idi2.hL(f2);
            }
        }
    }

    private SFGUID ry() {
        if (this.lhL) {
            return this.kT;
        }
        if (this.gYp instanceof lek) {
            this.kT = ((lek)this.gYp).ry();
            this.lhL = this.kT != null;
        } else {
            this.lhL = true;
        }
        return this.kT;
    }

    public final void d(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        this.lhF = sFGUID;
        this.lhG = sFMessageBase;
        if (sFGUID != null && this.lhK.containsKey(sFGUID)) {
            this.MessageDelegator.d(sFMessageBase);
            this.lhG = null;
            this.lhF = null;
        }
    }

    public final void T(SFGUID sFGUID, int n2) {
        gms gms2 = (gms)this.lhD.remove(sFGUID);
        if (gms2 == null) {
            gms2 = new gms(n2, 0);
        }
        gms gms3 = gms2;
        gms3.fGJ = (Integer)gms3.fGJ + 1;
        this.lhD.put(sFGUID, gms2);
        this.a(null, sFGUID, n2);
    }

    public final void U(SFGUID sFGUID, int n2) {
        gms gms2 = (gms)this.lhD.remove(sFGUID);
        if (gms2 == null) {
            gms2 = new gms(n2, 0);
        }
        gms gms3 = gms2;
        gms3.fGJ = (Integer)gms3.fGJ - 1;
        if ((Integer)gms2.fGJ > 0) {
            this.lhD.put(sFGUID, gms2);
        }
        this.b(null, sFGUID, n2);
    }

    public final SFGUID a(SFGUID sFGUID, float f2, int n2) {
        icr icr2 = new icr(sFGUID, f2);
        icr2.a(this);
        icr2.setGUID(this.MessageDelegator.DT());
        this.lhI.put(sFGUID, icr2);
        this.MessageDelegator.a(icr2);
        this.T(sFGUID, n2);
        return icr2.getGUID();
    }

    public final SFGUID k(SFVector3 sFVector3, float f2) {
        hsl hsl2 = new hsl(sFVector3, f2);
        hsl2.a(this);
        hsl2.setGUID(this.MessageDelegator.DT());
        this.lhI.put(hsl2.getGUID(), hsl2);
        this.MessageDelegator.a(hsl2);
        return hsl2.getGUID();
    }

    public final void mC(SFGUID sFGUID) {
        idi idi2 = (idi)this.lhI.remove(sFGUID);
        if (idi2 == null) {
            dkh.c(5, "SFAreaOfInterestNew", "removeAOI(): Could not find Engine AOI for " + sFGUID);
            return;
        }
        idi2.bBy();
        idi2.bBz();
        idi2.b(this);
        this.MessageDelegator.bv(idi2.getGUID());
        this.MessageDelegator.gA(idi2.getGUID());
    }

    public final float cli() {
        if (this.lhI.isEmpty()) {
            return 0.0f;
        }
        float f2 = 0.0f;
        for (idi idi2 : this.lhI.values()) {
            f2 += idi2.getInnerRadius();
        }
        return f2 /= (float)this.lhI.size();
    }

    public final void j(SFGUID sFGUID, float f2) {
        idi idi2 = (idi)this.lhI.get(sFGUID);
        if (idi2 != null && idi2 instanceof hsl) {
            hsl hsl2 = (hsl)idi2;
            idi2.hM(f2);
        }
    }

    public final void m(SFGUID sFGUID, SFVector3 sFVector3) {
        idi idi2 = (idi)this.lhI.get(sFGUID);
        if (idi2 != null && idi2 instanceof hsl) {
            hsl hsl2 = (hsl)idi2;
            hsl2.ci(sFVector3);
        }
    }

    public final boolean clj() {
        return !this.lhI.isEmpty();
    }

    public final void oG(boolean bl2) {
        Comparable comparable;
        if (!this.lhI.isEmpty()) {
            ArrayList arrayList = kvs.Il(this.lhI.size());
            arrayList.addAll(this.lhI.keySet());
            Object object = arrayList.iterator();
            while (object.hasNext()) {
                comparable = (SFGUID)object.next();
                this.mC((SFGUID)comparable);
            }
        }
        if (bl2 && !this.lhD.isEmpty()) {
            for (Object object : this.lhD.keySet()) {
                comparable = (gms)this.lhD.get(object);
                for (int i2 = 0; i2 < (Integer)((gms)comparable).fGJ; ++i2) {
                    this.b(null, (SFGUID)object, (Integer)((gms)comparable).fGI);
                }
            }
            this.lhD.clear();
        }
    }

    private void E(SFGUID sFGUID, boolean bl2) {
        SFGUID sFGUID2 = this.mD(sFGUID);
        edt edt2 = (edt)this.MessageDelegator.a(21763, this.GUID, sFGUID2);
        edt2.mv = this.gYp.GUID;
        edt2.bT = sFGUID;
        edt2.cZT = bl2;
        this.MessageDelegator.w(edt2);
        if (!bl2) {
            --this.lhH;
        }
    }

    private void F(SFGUID sFGUID, boolean bl2) {
        SFGUID sFGUID2 = this.mD(sFGUID);
        bvo bvo2 = (bvo)this.MessageDelegator.a(21761, this.GUID, sFGUID2);
        bvo2.mv = this.gYp.GUID;
        bvo2.my = this.ry();
        bvo2.bT = sFGUID;
        bvo2.cZT = bl2;
        bvo2.Ob = this.gYp.egR;
        bvo2.cZU = this.gYp.alU();
        this.MessageDelegator.w(bvo2);
        if (!bl2) {
            ++this.lhH;
        }
    }

    private SFGUID mD(SFGUID sFGUID) {
        if (hip.bqA()) {
            return bvd.cVZ;
        }
        return bvd.i(bvd.cVZ, sFGUID.getNodeID());
    }

    private boolean KA(int n2) {
        Boolean bl2 = (Boolean)lhA.get(n2);
        if (bl2 == null) {
            bl2 = hsj.bvJ().isDescendant(n2, lft.kYg);
            lhA.put(n2, bl2);
        }
        return bl2;
    }

    private boolean KB(int n2) {
        Boolean bl2 = (Boolean)lhB.get(n2);
        if (bl2 == null) {
            bl2 = hsj.bvJ().isDescendant(n2, lft.kYe);
            lhB.put(n2, bl2);
        }
        return bl2;
    }

    private boolean KC(int n2) {
        Boolean bl2 = (Boolean)lhC.get(n2);
        if (bl2 == null) {
            bl2 = hsj.bvJ().isDescendant(n2, lft.kYd);
            lhC.put(n2, bl2);
        }
        return bl2;
    }

    private void V(SFGUID sFGUID, int n2) {
        if (!this.KA(n2)) {
            return;
        }
        if (this.gYp.egR) {
            return;
        }
        adt adt2 = (adt)this.MessageDelegator.a(2333, this.ry(), bvd.cWb);
        adt2.alV = bvd.dO(sFGUID);
        adt2.aeo = true;
        this.MessageDelegator.d(adt2);
    }

    private void W(SFGUID sFGUID, int n2) {
        if (!this.KA(n2)) {
            return;
        }
        if (this.gYp.egR) {
            return;
        }
        adt adt2 = (adt)this.MessageDelegator.a(2333, this.ry(), bvd.cWb);
        adt2.alV = bvd.dO(sFGUID);
        adt2.aeo = false;
        this.MessageDelegator.d(adt2);
    }

    @Override
    public void a(idi idi2, SFGUID sFGUID, int n2) {
        if (hip.bqA() && !hip.zl(sFGUID.getNodeID())) {
            return;
        }
        hyd hyd2 = (hyd)this.lhK.get(sFGUID);
        if (hyd2 == null) {
            hyd2 = new hyd(this, n2);
            this.lhK.put(sFGUID, hyd2);
            this.F(sFGUID, false);
            this.V(sFGUID, n2);
            if (hyd2.iFC || hyd2.iFB || hyd2.iFD) {
                ++this.lhJ;
            }
            if (this.lhF != null && this.lhF.equals(sFGUID)) {
                this.MessageDelegator.d(this.lhG);
                this.lhG = null;
                this.lhF = null;
            }
        } else {
            ++hyd2.ipt;
        }
    }

    @Override
    public void b(idi idi2, SFGUID sFGUID, int n2) {
        if (hip.bqA() && !hip.zl(sFGUID.getNodeID())) {
            return;
        }
        hyd hyd2 = (hyd)this.lhK.get(sFGUID);
        if (hyd2 == null) {
            assert (false);
            return;
        }
        --hyd2.ipt;
        if (hyd2.ipt == 0) {
            this.E(sFGUID, false);
            this.W(sFGUID, n2);
            this.lhK.remove(sFGUID);
            if (hyd2.iFC || hyd2.iFB || hyd2.iFD) {
                --this.lhJ;
            }
        }
    }

    @Override
    public void a(idi idi2, SFGUID sFGUID) {
        if (hip.bqA() && !hip.zl(sFGUID.getNodeID())) {
            return;
        }
        hyd hyd2 = (hyd)this.lhK.get(sFGUID);
        if (hyd2 == null) {
            hyd2 = new hyd(this, 0);
            this.lhK.put(sFGUID, hyd2);
            this.F(sFGUID, true);
        } else {
            ++hyd2.ipt;
        }
    }

    @Override
    public void b(idi idi2, SFGUID sFGUID) {
        if (hip.bqA() && !hip.zl(sFGUID.getNodeID())) {
            return;
        }
        hyd hyd2 = (hyd)this.lhK.get(sFGUID);
        if (hyd2 == null) {
            assert (false);
            return;
        }
        --hyd2.ipt;
        if (hyd2.ipt == 0) {
            this.E(sFGUID, false);
            this.lhK.remove(sFGUID);
        }
    }

    public int clk() {
        return this.lhH;
    }

    public int cll() {
        return this.lhJ;
    }

    static /* synthetic */ boolean a(lfu lfu2, int n2) {
        return lfu2.KA(n2);
    }

    static /* synthetic */ boolean b(lfu lfu2, int n2) {
        return lfu2.KB(n2);
    }

    static /* synthetic */ boolean c(lfu lfu2, int n2) {
        return lfu2.KC(n2);
    }
}

