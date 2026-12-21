// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kez
extends esw
implements arh,
lct {
    public static final double knQ = 5.0;
    public static final double knR = 1.0;
    public static final int knS = 1;
    public static final int knT = 3;
    private final dlp knU;
    private final ggl knV;
    private final idd knW;
    private final aye knX;
    private jnw qY = null;
    private Map knY = kvs.cgz();
    private Map knZ = kvs.cgz();
    private List koa = kvs.Il(20);
    private List kob = kvs.cgy();
    private List koc = kvs.cgy();
    private LinkedList kod = kvs.cgD();
    private List koe = kvs.cgy();
    private List kof = kvs.cgy();
    private static int gVo = 1;

    public kez() {
        this.knU = new dlp(this);
        this.knV = new ggl(this);
        this.knW = new idd(this);
        this.knX = new aye();
    }

    public final ggl bYx() {
        return this.knV;
    }

    public final aye bYy() {
        return this.knX;
    }

    public final jnw bYz() {
        return this.qY;
    }

    public final void a(jnw jnw2) {
        this.qY = jnw2;
    }

    public final void GY(int n2) {
        gVo = n2;
    }

    public final int baS() {
        return gVo;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.kod.isEmpty()) {
            Iterator iterator = this.kod.iterator();
            while (iterator.hasNext()) {
                eq eq2 = (eq)iterator.next();
                SFGUID sFGUID = eq2.hK.cC();
                if (this.cn(sFGUID) != null || this.lA(sFGUID)) {
                    iterator.remove();
                    this.receiveMessage(eq2.hK);
                    continue;
                }
                ++eq2.hJ;
                if (eq2.hJ <= 50) continue;
                dkh.c(5, "SFWorldStateManager", "doTick() Expiring " + eq2.hK);
                iterator.remove();
            }
        }
        this.bYA();
        this.bYB();
        this.bG(sFGameTime.TotalTime);
        this.bYC();
    }

    public gct cn(SFGUID sFGUID) {
        return this.knX.cn(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.knV.setMessageDelegator(this.MessageDelegator);
        this.knU.setGUID(bvd.cWi);
        this.MessageDelegator.a(this.knU);
    }

    public final boolean lA(SFGUID sFGUID) {
        if (this.kob.isEmpty()) {
            return false;
        }
        int n2 = this.kob.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            kof kof2 = (kof)this.kob.get(i2);
            if (!kof2.getGUID().equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 768: {
                blv blv2 = (blv)sFMessageBase;
                if (blv2.rI() != 1280) {
                    return;
                }
                this.e(blv2);
                break;
            }
            case 12032: {
                this.a((cps)sFMessageBase);
                break;
            }
            case 20992: {
                this.knV.a((flj)sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 13063: {
                        this.a((cjj)sFMessageBase);
                        break block0;
                    }
                    case 13064: {
                        this.a((lqr)sFMessageBase);
                        break block0;
                    }
                    case 16652: {
                        this.a((ern)sFMessageBase);
                        break block0;
                    }
                    case 21249: {
                        this.a((lcv)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                dky dky2 = (dky)sFMiddlewareMessage;
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        switch (lpv2.lqO) {
            case 11065: {
                break;
            }
            case 11009: {
                break;
            }
        }
    }

    private void e(blv blv2) {
        switch (blv2.caC()) {
            case 770: {
                bvf bvf2 = (bvf)blv2;
                lzu lzu2 = this.cs(bvf2.RelationGUID);
                if (lzu2 != null) {
                    this.lB(lzu2.getGUID());
                    break;
                }
                if (this.knU.fv(bvf2.RelationGUID)) {
                    this.knU.fw(bvf2.RelationGUID);
                    break;
                }
                Iterator iterator = this.koe.iterator();
                while (iterator.hasNext()) {
                    ko ko2 = (ko)iterator.next();
                    if (!ko2.getGUID().equals(bvf2.RelationGUID)) continue;
                    iterator.remove();
                    return;
                }
                break;
            }
            case 774: {
                kkf kkf2 = (kkf)blv2;
                jsw jsw2 = (jsw)this.knW.a(SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION, kkf2.jh());
                jsw2.setObjectType(37);
                jsw2.er(kkf2.RelationType);
                jsw2.aI(kkf2.vj());
                jsw2.aJ(kkf2.vk());
                jsw2.E(kkf2.aet());
                jsw2.dK(kkf2.wc());
                jsw2.bd(kkf2.oo());
                jsw2.bT(kkf2.bpB());
                jsw2.bU(kkf2.bpC());
                jsw2.ac(kkf2.os());
                this.koe.add(jsw2);
                break;
            }
            case 775: {
                kgi kgi2 = (kgi)blv2;
                fcp fcp2 = (fcp)this.knW.a(SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION, kgi2.jh());
                fcp2.setObjectType(37);
                fcp2.er(kgi2.RelationType);
                fcp2.aI(kgi2.vj());
                fcp2.aJ(kgi2.vk());
                fcp2.E(kgi2.aet());
                fcp2.sA(kgi2.cap());
                fcp2.sB(kgi2.caq());
                fcp2.setCollider(kgi2.isCollider());
                fcp2.setDeltaPos(kgi2.getDeltaPos());
                fcp2.setDeltaRot(kgi2.getDeltaRot());
                this.koe.add(fcp2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(ern ern2) {
        if (ern2.FO <= 0) {
            return;
        }
        switch (ern2.FO) {
            case 3: {
                this.knX.cl(ern2.bT);
                break;
            }
            case 7: {
                this.knX.GA();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(cjj cjj2) {
        if (cjj2.kl == null) {
            return;
        }
        if (cjj2.dxf == null) {
            return;
        }
        if (this.knX.cm(cjj2.kl)) {
            gct gct2 = this.knX.cn(cjj2.kl);
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = cjj2.dxf;
        if (!this.knX.cm(sFSpecialEffectConfig.TargetObjectGUID)) {
            if (this.lA(sFSpecialEffectConfig.TargetObjectGUID)) {
                this.c(sFSpecialEffectConfig.TargetObjectGUID, cjj2);
            }
            return;
        }
        hgz hgz2 = this.knW.a(cjj2.kl, cjj2.dxf);
        if (hgz2 == null) {
            return;
        }
        hgz2.a(this);
        hgz2.vr(0);
        boolean bl2 = this.knX.e(hgz2);
        if (!bl2) {
            return;
        }
        this.qY.b(hgz2);
    }

    private void a(lqr lqr2) {
        if (lqr2.kl == null) {
            return;
        }
        gct gct2 = this.knX.cp(lqr2.kl);
        if (gct2 == null) {
            return;
        }
        this.qY.i(gct2);
    }

    private void a(lcv lcv2) {
        if (lcv2.bT == null) {
            return;
        }
        gct gct2 = this.knX.cn(lcv2.bT);
        if (gct2 == null) {
            if (this.lA(lcv2.bT)) {
                this.c(lcv2.bT, lcv2);
                return;
            }
            return;
        }
        switch (lcv2.RV) {
            case 1: {
                if (gct2.baP() == lcv2.hdO) {
                    return;
                }
                gct2.jZ(lcv2.hdO);
                break;
            }
            case 2: {
                if (lcv2.kVe == null || lcv2.kVe.length == 0) {
                    return;
                }
                int[] nArray = lcv2.kVe;
                for (int i2 = 0; i2 < nArray.length; ++i2) {
                    gct2.vs(nArray[i2]);
                }
                break;
            }
            case 3: {
                if (lcv2.kVe == null || lcv2.kVe.length == 0) {
                    return;
                }
                int[] nArray = lcv2.kVe;
                for (int i3 = 0; i3 < nArray.length; ++i3) {
                    gct2.vu(nArray[i3]);
                }
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(cps cps2) {
        if (cps2.caC() == 12047) {
            dac dac2 = (dac)cps2;
            lzu lzu2 = this.knX.cs(dac2.RelationGUID);
            if (lzu2 == null) {
                return;
            }
            lzu2.a(cps2, gVo);
        } else {
            gct gct2 = this.knX.cn(cps2.cC());
            if (gct2 == null) {
                if (this.lA(cps2.cC())) {
                    this.c(cps2.cC(), cps2);
                } else {
                    if (!(cps2 instanceof czm) && !(cps2 instanceof awd)) {
                        dkh.c(4, "SFWorldStateManager", "handleUpdateMessage() Received a message from object " + cps2.cC() + " without a stateobject.");
                        dkh.c(4, "SFWorldStateManager", "handleUpdateMessage() Postponing " + cps2);
                    }
                    eq eq2 = new eq(this, null);
                    eq2.hJ = 0;
                    eq2.hK = cps2;
                    this.kod.add(eq2);
                }
            } else {
                gct2.a(cps2, gVo);
            }
        }
    }

    private void bYA() {
        if (this.kob.isEmpty()) {
            return;
        }
        Iterator iterator = this.kob.iterator();
        while (iterator.hasNext()) {
            kof kof2 = (kof)iterator.next();
            if (kof2.isCleanedUp()) {
                iterator.remove();
                continue;
            }
            boolean bl2 = true;
            if (kof2 instanceof gqn) {
                bl2 = false;
            } else if (kof2 instanceof fy) {
                bl2 = false;
            } else if (kof2 instanceof bdf) {
                bdf bdf2 = (bdf)kof2;
                if (bdf2.isReadyToRun()) {
                    if (this.koc.contains(bdf2.getGUID())) {
                        this.koc.remove(bdf2.getGUID());
                    }
                } else {
                    if (this.koc.contains(bdf2.getGUID())) continue;
                    this.koc.add(bdf2.getGUID());
                    continue;
                }
            }
            iterator.remove();
            if (!bl2) continue;
            if (kof2 instanceof abg) {
                this.g((abg)kof2);
                continue;
            }
            this.D(kof2);
        }
    }

    private void bYB() {
        if (this.koe.isEmpty()) {
            return;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        boolean bl5 = false;
        Iterator iterator = this.koe.iterator();
        while (iterator.hasNext()) {
            ko ko2 = (ko)iterator.next();
            if (this.GUID.getNodeID() != ko2.rG().getNodeID()) {
                iterator.remove();
                continue;
            }
            gct gct2 = this.cn(ko2.rG());
            if (gct2 == null) {
                bl2 = false;
                bl3 = this.lA(ko2.rG());
            } else {
                if (!(gct2 instanceof bph)) {
                    iterator.remove();
                    continue;
                }
                bl2 = true;
                bl3 = true;
            }
            gct2 = this.cn(ko2.rH());
            if (gct2 == null) {
                bl4 = false;
                bl5 = this.GUID.getNodeID() != ko2.rH().getNodeID() ? false : this.lA(ko2.rH());
            } else {
                if (!(gct2 instanceof bph)) {
                    iterator.remove();
                    continue;
                }
                bl4 = true;
            }
            if (bl2 && bl4) {
                this.c(ko2);
                iterator.remove();
                continue;
            }
            if (bl3 && bl5) continue;
            this.knU.a(ko2, !bl3, !bl5);
            iterator.remove();
        }
    }

    private void bYC() {
        if (this.kof.isEmpty()) {
            return;
        }
        int n2 = this.kof.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            kof kof2 = (kof)this.kof.get(i2);
            if (kof2 instanceof abg) {
                if (!this.knX.cq(kof2.getGUID())) continue;
                this.lB(kof2.getGUID());
                continue;
            }
            if (this.knX.cm(kof2.getGUID())) {
                this.E(kof2);
                continue;
            }
            if (!this.koc.contains(kof2.getGUID())) continue;
            this.koc.remove(kof2.getGUID());
        }
        this.kof.clear();
    }

    public final void a(ko ko2) {
        if (ko2 == null) {
            return;
        }
        this.c(ko2);
    }

    public void b(gct gct2, int n2) {
        if (!this.O(gct2.getGUID(), n2)) {
            return;
        }
        this.Q(gct2.getGUID(), n2);
    }

    public void c(gct gct2, int n2) {
        if (this.O(gct2.getGUID(), n2)) {
            return;
        }
        this.P(gct2.getGUID(), n2);
    }

    public final void a(SFGUID sFGUID, irq irq2) {
        assert (sFGUID != null);
        assert (irq2 != null);
        Set set = irq2.baW().keySet();
        if (set.isEmpty()) {
            return;
        }
        for (cyl cyl2 : set) {
            SFGUID sFGUID2 = bvd.i(bvd.cVZ, sFGUID.getNodeID());
            cko cko2 = (cko)this.MessageDelegator.a(21762, this.GUID, sFGUID2);
            cko2.mv = cyl2.GUID;
            cko2.cKp = new SFGUID[]{sFGUID};
            cko2.dHH = null;
            cko2.dHI = true;
            this.MessageDelegator.w(cko2);
        }
    }

    public final void b(SFGUID sFGUID, irq irq2) {
        assert (sFGUID != null);
        assert (irq2 != null);
        Set set = irq2.baW().keySet();
        if (set.isEmpty()) {
            return;
        }
        for (cyl cyl2 : set) {
            SFGUID sFGUID2 = bvd.i(bvd.cVZ, sFGUID.getNodeID());
            gno gno2 = (gno)this.MessageDelegator.a(21764, this.GUID, sFGUID2);
            gno2.mv = cyl2.GUID;
            gno2.cKp = new SFGUID[]{sFGUID};
            gno2.hvi = null;
            gno2.dHI = true;
            gno2.aNO = irq2.getGUID();
            this.MessageDelegator.w(gno2);
        }
    }

    public final void j(gct gct2) {
        if (gct2.baP()) {
            return;
        }
        this.qY.j(gct2);
    }

    private void c(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        assert (sFGUID != null);
        assert (sFMessageBase != null);
        List list = (List)this.knY.get(sFGUID);
        if (list == null) {
            list = kvs.Il(2);
            this.knY.put(sFGUID, list);
        }
        list.add(sFMessageBase);
    }

    private void k(gct gct2) {
        assert (gct2 != null);
        List list = (List)this.knY.get(gct2.getGUID());
        if (list == null) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            SFMessageBase sFMessageBase = (SFMessageBase)iterator.next();
            if (sFMessageBase instanceof cps) {
                this.a((cps)sFMessageBase);
            } else if (sFMessageBase instanceof lcv) {
                this.a((lcv)sFMessageBase);
            } else if (sFMessageBase instanceof cjj) {
                this.a((cjj)sFMessageBase);
            }
            iterator.remove();
        }
        this.knY.remove(gct2.getGUID());
    }

    private void D(kof kof2) {
        assert (kof2 != null);
        gct gct2 = this.knW.A(kof2);
        if (gct2 == null) {
            return;
        }
        gct2.a(this);
        gct2.vr(0);
        boolean bl2 = this.knX.e(gct2);
        if (!bl2) {
            return;
        }
        this.k(gct2);
        this.qY.h(gct2);
    }

    private void E(kof kof2) {
        assert (kof2 != null);
        gct gct2 = this.knX.cp(kof2.getGUID());
        if (gct2 == null) {
            return;
        }
        this.l(gct2);
        this.lC(gct2.getGUID());
        this.knY.remove(gct2.getGUID());
        this.qY.i(gct2);
    }

    public final lzu cs(SFGUID sFGUID) {
        return this.knX.cs(sFGUID);
    }

    public final List cr(SFGUID sFGUID) {
        return this.knX.cr(sFGUID);
    }

    public final List cu(SFGUID sFGUID) {
        return this.knX.cu(sFGUID);
    }

    private void c(lzu lzu2) {
        assert (lzu2 != null);
        lzu2.a(this);
        lzu2.vr(0);
        boolean bl2 = this.knX.a(lzu2);
        if (!bl2) {
            return;
        }
        this.k(lzu2);
        this.qY.h(lzu2);
    }

    private void d(int n2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        lzu lzu2 = this.knW.c(n2, sFGUID, sFGUID2, sFGUID3);
        assert (lzu2 != null);
        this.c(lzu2);
    }

    private void g(abg abg2) {
        assert (abg2 != null);
        lzu lzu2 = (lzu)this.knW.A(abg2);
        if (lzu2 == null) {
            return;
        }
        this.c(lzu2);
    }

    private void l(gct gct2) {
        lzu lzu2;
        SFGUID sFGUID;
        int n2;
        List list = this.cu(gct2.getGUID());
        if (list != null && !list.isEmpty()) {
            n2 = 0;
            while (n2 < list.size()) {
                sFGUID = (SFGUID)list.get(n2);
                lzu2 = this.cs(sFGUID);
                if (lzu2 instanceof ko) {
                    this.lB(sFGUID);
                    continue;
                }
                ++n2;
            }
        }
        if ((list = this.cr(gct2.getGUID())) != null && !list.isEmpty()) {
            n2 = 0;
            while (n2 < list.size()) {
                sFGUID = (SFGUID)list.get(n2);
                lzu2 = this.cs(sFGUID);
                if (lzu2 instanceof ko) {
                    this.lB(sFGUID);
                    continue;
                }
                ++n2;
            }
        }
    }

    private void lB(SFGUID sFGUID) {
        lzu lzu2 = this.knX.cs(sFGUID);
        if (lzu2 == null) {
            return;
        }
        this.knX.b(lzu2);
        this.knY.remove(lzu2.getGUID());
        this.qY.i(lzu2);
    }

    public boolean O(SFGUID sFGUID, int n2) {
        List list = (List)this.knZ.get(sFGUID);
        if (list == null) {
            return false;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            lz lz2 = (lz)list.get(i2);
            if (lz2.tj != n2) continue;
            return true;
        }
        return false;
    }

    private void P(SFGUID sFGUID, int n2) {
        lz lz2 = null;
        if (this.koa.size() > 0) {
            lz2 = (lz)this.koa.remove(0);
            lz2.reset();
        } else {
            lz2 = new lz();
            this.koa.add(new lz());
        }
        List list = (List)this.knZ.get(sFGUID);
        if (list == null) {
            list = kvs.Il(2);
            this.knZ.put(sFGUID, list);
        }
        lz2.tj = n2;
        lz2.mM = this.MessageDelegator.yx().TotalTime + 5.0;
        list.add(lz2);
    }

    private void bG(double d2) {
        if (this.knZ.isEmpty()) {
            return;
        }
        Iterator iterator = this.knZ.entrySet().iterator();
        if (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SFGUID sFGUID = (SFGUID)entry.getKey();
            List list = (List)entry.getValue();
            assert (!list.isEmpty());
            this.a(sFGUID, list, d2);
            if (list.isEmpty()) {
                iterator.remove();
            }
            return;
        }
    }

    private void a(SFGUID sFGUID, List list, double d2) {
        if (this.knZ.isEmpty()) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            lz lz2 = (lz)iterator.next();
            if (!(lz2.mM <= d2)) continue;
            iterator.remove();
            gct gct2 = this.cn(sFGUID);
            if (gct2 != null) {
                gct2.nb(lz2.tj);
            }
            lz2.reset();
            this.koa.add(lz2);
        }
    }

    private void Q(SFGUID sFGUID, int n2) {
        List list = (List)this.knZ.get(sFGUID);
        if (list == null) {
            return;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            lz lz2 = (lz)list.get(i2);
            if (lz2.tj != n2) continue;
            list.remove(i2);
            lz2.reset();
            this.koa.add(lz2);
            if (list.isEmpty()) {
                this.knZ.remove(sFGUID);
            }
            return;
        }
    }

    private void lC(SFGUID sFGUID) {
        List list = (List)this.knZ.remove(sFGUID);
        if (list == null) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            lz lz2 = (lz)iterator.next();
            iterator.remove();
            lz2.reset();
            this.koa.add(lz2);
        }
    }

    @Override
    public SFMessageBase l(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public SFMessageBase m(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public boolean b(kof kof2) {
        return true;
    }

    @Override
    public void c(kof kof2) {
        int n2;
        assert (kof2 != null);
        assert (kof2.getGUID() != null);
        if (!kof2.isInitialized()) {
            // empty if block
        }
        if (kof2.getObjectType() < 0) {
            return;
        }
        if (kof2 instanceof abg) {
            if (this.knX.cq(kof2.getGUID())) {
                lzu lzu2 = this.knX.cs(kof2.getGUID());
                return;
            }
        } else if (this.knX.cm(kof2.getGUID())) {
            gct gct2 = this.knX.cn(kof2.getGUID());
            return;
        }
        if (this.lA(kof2.getGUID())) {
            gct gct3 = this.knX.cn(kof2.getGUID());
            return;
        }
        if (hip.bqA() && !hip.zl(n2 = kof2.getGUID().getNodeID())) {
            return;
        }
        this.kob.add(kof2);
    }

    @Override
    public void d(kof kof2) {
        if (hip.bqA() && kof2.getGUID().getNodeID() != this.GUID.getNodeID()) {
            return;
        }
        this.kof.add(kof2);
    }

    @Override
    public boolean e(kof kof2) {
        return true;
    }

    @Override
    public void c(guv guv2) {
    }
}

