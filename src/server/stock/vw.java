// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class vw
extends fof {
    private int Ul = 1;
    private Map Um = kvs.cgz();
    private Map Un = kvs.cgz();
    private Map Uo = kvs.cgz();
    private Map Up = kvs.cgz();
    private LinkedList Uq = kvs.cgD();
    private LinkedList Ur = kvs.cgD();
    private Map Us = kvs.cgz();
    private float Ut = 5.0f;
    private Map Uu = kvs.cgz();
    private Map Uv = kvs.cgz();
    private int Uw = 1;
    private SFGUID Ux = null;
    private int Uy = 0;
    private int Uz = 0;
    private int UA = 0;
    private int UB = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.oA();
        this.oC();
        this.oB();
    }

    private void oA() {
        if (!this.Uq.isEmpty()) {
            Iterator iterator = this.Uq.iterator();
            while (iterator.hasNext()) {
                ink ink2;
                khe khe2 = (khe)iterator.next();
                biw biw2 = (biw)khe2.bu();
                if (biw2.isReadyToRun()) {
                    iterator.remove();
                    ink2 = (ink)this.Um.remove(khe2.ac());
                    if (ink2 == null) continue;
                    this.a(khe2, ink2, true);
                    continue;
                }
                if (!biw2.Ju()) continue;
                dkh.c(5, "SFMountManagerServer", "checkMountAssembleList() Could not spawn mount!");
                iterator.remove();
                ink2 = (ink)this.Um.remove(khe2.ac());
                if (ink2 != null) {
                    this.a(khe2, ink2, false);
                }
                this.a(khe2, false);
            }
        }
    }

    private void a(khe khe2, ink ink2, boolean bl2) {
        bdu bdu2 = (bdu)this.MessageDelegator.a(1037, this.getGUID(), ink2.cC());
        bdu2.bT = khe2 != null ? khe2.getGUID() : null;
        bdu2.clU = bl2;
        this.MessageDelegator.w(bdu2);
        if (bl2) {
            dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
            dct2.eoz = true;
            dct2.ResourceType = ink2.ResourceType;
            this.MessageDelegator.w(dct2);
            if (khe2 != null) {
                khe2.vx(lut.lyH);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 14593: {
                this.a((ink)sFMessageBase);
                break;
            }
            case 14594: {
                this.a((lfx)sFMessageBase);
                break;
            }
            case 6146: {
                this.b((ejw)sFMessageBase);
                break;
            }
            case 11093: {
                this.a((kol)sFMessageBase);
                break;
            }
            case 1044: {
                this.b((byx)sFMessageBase);
                break;
            }
            case 7956: {
                this.a((lmd)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 7193: {
                this.a((gpq)sFMessageBase);
                break;
            }
            case 7192: {
                this.a((inv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ink ink2) {
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.Ul);
        gzg2.UG = this.GUID;
        gzg2.ResourceType = ink2.ResourceType;
        gzg2.jW = 1;
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        this.Um.put(new Integer(this.Ul), ink2);
        ++this.Ul;
    }

    private final void a(khe khe2, String string) {
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = 0;
        jlr2.M = 0;
        if (khe2 != null) {
            jlr2.jKd = khe2.getResourceName() + " " + khe2.getGUID();
        }
        jlr2.bD = string;
        jlr2.a(SFMiddlewareLogMessage$LogEventType.System);
        jlr2.a(SFMiddlewareLogMessage$LogEventSubType.System_Unspawn);
        this.MessageDelegator.b(jlr2);
    }

    private final void oB() {
        if (this.Ux == null) {
            return;
        }
        if (this.Uu.isEmpty() && this.Uv.isEmpty()) {
            bpm bpm2 = (bpm)this.MessageDelegator.a(11094, this.getGUID(), this.Ux);
            bpm2.cKA = this.UA;
            bpm2.cKz = this.Uz;
            bpm2.Uy = this.Uy;
            this.MessageDelegator.d(bpm2);
            this.Ux = null;
        }
    }

    private void a(lmd lmd2) {
        khe khe2 = (khe)this.Uv.remove(lmd2.ac());
        if (khe2 == null) {
            ++this.Uy;
            dkh.c(5, "SFMountManagerServer", "handleInventoryResourceCreateResponseMessage(): No mount found for message tag " + lmd2.ac());
            this.a(null, "Resource create response for unknown mount, tag=" + lmd2.ac());
            return;
        }
        if (lmd2.lny) {
            ++this.Uz;
            this.a(khe2, "Completed addition to " + khe2.jG() + " inventory");
        } else {
            ++this.Uy;
            this.a(khe2, "Addition to " + khe2.jG() + " inventory failed");
        }
    }

    private void b(byx byx2) {
        dsy[] dsyArray;
        efr efr2;
        khe khe2 = (khe)this.Uu.remove(byx2.bT);
        if (khe2 == null) {
            ++this.Uy;
            dkh.c(5, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): Could not find " + byx2.bT + " in UnspawnAllMap");
            assert (false);
            return;
        }
        if (!byx2.dqy) {
            ++this.Uy;
            dkh.c(4, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): Not unspawned: " + khe2);
            this.a(khe2, "Removal failed");
            return;
        }
        if (khe2.jG() == null) {
            ++this.UA;
            dkh.c(4, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): No owner GUID for unspawned mount " + khe2);
            this.a(khe2, "No last owner after unspawn, object lost");
            return;
        }
        int n2 = lft.Jp(khe2.br());
        if (n2 <= 0) {
            ++this.Uy;
            dkh.c(4, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): FigurineResourceType is invalid.");
            this.a(khe2, "Figurine resource type incorrect");
            return;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), khe2.jG());
        ceu2.j(this.Uw);
        this.Uv.put(this.Uw, khe2);
        ++this.Uw;
        ceu2.ResourceTypes = new int[]{n2};
        ceu2.aMt = new int[]{1};
        ArrayList arrayList = kvs.Il(2);
        eme eme2 = (eme)khe2.aup().js(1360);
        if (eme2 != null) {
            arrayList.add(eme2.FF());
        }
        if ((efr2 = (efr)khe2.aup().js(352)) != null) {
            dsyArray = efr2.FF();
            dsyArray.setType(9472);
            arrayList.add(dsyArray);
        }
        dsyArray = new dsy[arrayList.size()];
        dsyArray = arrayList.toArray(dsyArray);
        ceu2.dBA = new dbq[]{new dbq(dsyArray)};
        this.MessageDelegator.d(ceu2);
        this.a(khe2, "Requested addition to " + ceu2.alC() + " inventory");
    }

    private void a(kol kol2) {
        assert (this.Uu.isEmpty());
        assert (this.Uv.isEmpty());
        assert (this.Ux == null);
        this.Uz = 0;
        this.Uy = 0;
        this.UA = 0;
        if (this.Ux != null) {
            dkh.c(5, "SFMountManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(1)");
            return;
        }
        if (!this.Uu.isEmpty()) {
            dkh.c(5, "SFMountManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(2)");
            return;
        }
        if (!this.Uv.isEmpty()) {
            dkh.c(5, "SFMountManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(3)");
            return;
        }
        this.Ux = kol2.cC();
        this.Uu.putAll(this.Up);
        Iterator iterator = this.Uu.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            khe khe2 = (khe)this.Uu.get(sFGUID);
            if (khe2.jG() == null) {
                ++this.UA;
                iterator.remove();
                this.a(khe2, "No last owner - not unspawning");
                continue;
            }
            if (khe2.iK()) {
                ++this.Uy;
                iterator.remove();
                this.a(khe2, "Mount is locked - not unspawning");
                continue;
            }
            lfx lfx2 = (lfx)this.MessageDelegator.a(14594, this.getGUID(), this.getGUID());
            lfx2.lhV = sFGUID;
            this.MessageDelegator.y(lfx2);
        }
    }

    private void a(lfx lfx2) {
        if (lfx2.lhV == null) {
            return;
        }
        khe khe2 = (khe)this.Up.get(lfx2.lhV);
        if (khe2 == null) {
            this.a(lfx2, false);
            return;
        }
        if (!khe2.jD() && khe2.iK()) {
            khe2.E(khe2.iG());
        }
        this.a(khe2, true);
        this.a(lfx2, true);
    }

    private void b(ejw ejw2) {
        Object object;
        asf asf2 = (asf)this.Uo.remove(ejw2.bu);
        if (asf2 != null) {
            qa qa2 = (qa)asf2.aH;
            clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
            clz2.bu = asf2.bu;
            clz2.bT = this.a(qa2, ejw2);
            clz2.fm = true;
            this.MessageDelegator.d(clz2);
            return;
        }
        Object v2 = this.Um.get(new Integer(ejw2.ac()));
        if (v2 == null) {
            dkh.c(5, "SFMountServerManagerServer", "handleResourceCreateResponseMessage() COULD NOT FIND THE KEY FOR THIS RESOURCECREATEMESSGE: " + ejw2.aDe.getResourceName());
            assert (false);
            this.c(ejw2);
            return;
        }
        assert (v2 instanceof ink);
        ink ink2 = (ink)v2;
        if (ejw2.aDe == null) {
            dkh.c(5, "SFMountServerManagerServer", "handleResourceCreateResponseMessage() Resource Created was NULL");
            assert (false);
            this.c(ejw2);
            return;
        }
        assert (ejw2.aDe instanceof khe);
        khe khe2 = (khe)ejw2.aDe;
        khe2.j(ejw2.ac());
        khe2.j(this.getGUID());
        khe2.S(ink2.vK);
        this.Up.put(khe2.getGUID(), khe2);
        eme eme2 = (eme)khe2.aup().js(1360);
        if (eme2 != null) {
            eme2.ib(ink2.Lf);
        }
        if (ink2.Ld > 0.0f && (object = (efr)khe2.aup().js(352)) != null) {
            ((efr)object).cL(ink2.Ld);
        }
        object = (biw)khe2.bu();
        SFVector3 sFVector3 = new SFVector3(ink2.Position);
        ((bdf)object).setPosition(sFVector3);
        float f2 = (float)(Math.random() * Math.PI * 2.0);
        jei jei2 = new jei(0.0f, f2, 0.0f);
        ((bdf)object).setRotation(jei2);
        ((biw)object).o(ink2.Rotation);
        this.MessageDelegator.a(khe2);
        this.Uq.add(khe2);
        this.a(khe2);
        khe2.a(this);
    }

    private SFGUID a(qa qa2, ejw ejw2) {
        Object object;
        khe khe2 = (khe)ejw2.aDe;
        khe2.j(ejw2.ac());
        khe2.j(this.getGUID());
        khe2.S(qa2.Lg);
        this.Up.put(khe2.getGUID(), khe2);
        eme eme2 = (eme)khe2.aup().js(1360);
        if (eme2 != null && qa2.Lf != null) {
            eme2.ib(qa2.Lf);
        }
        if (qa2.Ld > 0.0f && (object = (efr)khe2.aup().js(352)) != null) {
            ((efr)object).cL(qa2.Ld);
        }
        object = (biw)khe2.bu();
        ((biw)object).NW();
        ((bdf)object).setPosition(qa2.Position);
        ((bdf)object).setRotation(qa2.Rotation);
        ((biw)object).o(qa2.Rotation);
        this.MessageDelegator.a(khe2);
        this.Uq.add(khe2);
        this.a(khe2);
        khe2.a(this);
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = khe2.br();
        this.MessageDelegator.w(dct2);
        return khe2.getGUID();
    }

    private void a(khe khe2) {
        assert (khe2.bu() != null);
        assert (khe2.bu().getFileName() != null);
        assert (khe2.bu() != null);
        Map map2 = ezk.iG(khe2.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint_Mount_Rider1 BaseOffset");
        assert (dqc2 != null);
        khe2.T(new jei(dqc2.getRotation()));
        assert (dqc2.kD() != null);
        khe2.cR(dqc2.kD());
        dqc2 = (dqc)map2.get("AttachPoint_Mount_Rider1");
        assert (dqc2 != null);
        khe2.qj(dqc2.oo());
        khe2.cP(dqc2.getRotation());
        khe2.cQ(dqc2.kD());
    }

    private void c(ejw ejw2) {
        if (ejw2.aDe != null) {
            return;
        }
    }

    @Override
    public void a(ber ber2) {
        khe khe2 = (khe)ber2;
        assert (khe2 != null);
        khe2.bH(this.MessageDelegator.yx().TotalTime + (double)this.Ut);
        this.Ur.add(khe2);
    }

    private void oC() {
        khe khe2;
        if (this.Ur.isEmpty()) {
            return;
        }
        Iterator iterator = this.Ur.iterator();
        while (iterator.hasNext() && (khe2 = (khe)iterator.next()).caT() <= this.MessageDelegator.yx().TotalTime) {
            iterator.remove();
            this.a(khe2, true);
        }
    }

    private void a(khe khe2, boolean bl2) {
        khe khe3 = (khe)this.Up.remove(khe2.getGUID());
        if (khe3 == null) {
            dkh.c(5, "SFMountManagerServer", "removeMount() Could not find mount " + khe2.getGUID());
            assert (false);
            return;
        }
        khe2.iI();
        this.MessageDelegator.bv(khe2.getGUID());
        if (bl2) {
            dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
            dct2.ResourceType = khe3.br();
            dct2.eoz = false;
            this.MessageDelegator.w(dct2);
        }
    }

    private void a(lfx lfx2, boolean bl2) {
        byx byx2 = (byx)this.MessageDelegator.a(1044, this.GUID, lfx2.cC());
        byx2.bT = lfx2.lhV;
        byx2.dqy = bl2;
        this.MessageDelegator.w(byx2);
    }

    private void a(gpq gpq2) {
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.bu = this.Ul;
        this.Us.put(this.Ul, gpq2);
        ++this.Ul;
        ab2.aG = this.getGUID().getNodeID();
        ab2.Sequence = 1;
        ab2.a(SFPersistenceStorableCategory.SPAWNABLE);
        ejs ejs2 = new ejs();
        ejs2.foM = this.oD();
        ab2.aH = ejs2;
        this.MessageDelegator.d(ab2);
    }

    private void a(inv inv2) {
        gpq gpq2 = (gpq)this.Us.remove(inv2.bu);
        if (gpq2 == null) {
            dkh.c(5, "SFBoatManagerServer", "handlePersistenceManagerStoreObjectResponseMessage(): No SaveRequest for tag " + inv2.bu);
            assert (false);
            return;
        }
        kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
        kzv2.bu = gpq2.bu;
        kzv2.fm = inv2.fm;
        this.MessageDelegator.d(kzv2);
    }

    private qa[] oD() {
        ArrayList arrayList = kvs.Il(this.Up.size());
        for (khe khe2 : this.Up.values()) {
            if (khe2 == null || khe2.bu() == null || !khe2.bu().dY() || khe2.baZ() == null || khe2.jF() || khe2.bu().Jr() == null || khe2.bu().Js() == null || khe2.bu().Jt() == null) continue;
            efr efr2 = khe2.baZ().jt(352);
            efr efr3 = khe2.baZ().jt(354);
            eme eme2 = (eme)khe2.aup().js(1360);
            if (efr2 == null || efr3 == null || efr2.OX() <= 0.0f) continue;
            qa qa2 = new qa();
            qa2.ResourceType = khe2.br();
            qa2.Ld = efr2.OX();
            qa2.Le = efr3.OX();
            qa2.Lf = eme2 != null ? eme2.toString() : "";
            qa2.Position = khe2.bu().getPosition();
            qa2.Rotation = khe2.bu().getRotation();
            qa2.Lg = khe2.jG();
            arrayList.add(qa2);
        }
        qa[] qaArray = new qa[arrayList.size()];
        qaArray = arrayList.toArray(qaArray);
        return qaArray;
    }

    private void a(asf asf2) {
        qa qa2 = (qa)asf2.aH;
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.Ul);
        this.Uo.put(this.Ul, asf2);
        ++this.Ul;
        gzg2.UG = this.GUID;
        gzg2.ResourceType = qa2.ResourceType;
        gzg2.jW = 1;
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
    }
}

