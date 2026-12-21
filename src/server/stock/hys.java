// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hys
extends aga {
    private final for iGb;
    private final SFGUID iGc;
    private int eqJ = 0;
    private aer iGd = null;
    private SFVector3 dCt = null;
    private TreeMap dEJ = kvs.cgJ();
    private List iGe = kvs.cgy();
    private chp iGf = new chp();
    private int iGg = 1;

    public hys(for for_, jcc jcc2) {
        assert (jcc2 != null);
        assert (jcc2.TZ == 0);
        assert (jcc2.YO() != null);
        this.iGc = jcc2.YO();
        this.iGb = for_;
        jcc2.TZ = this.iGg++;
        this.dEJ.put(this.iGc, jcc2);
        this.iGe.add(this.iGc);
    }

    public void Br(int n2) {
        this.eqJ = n2;
    }

    public aer bzk() {
        return this.iGd;
    }

    public void e(aer aer2) {
        this.iGd = aer2;
    }

    @Override
    public void cleanUp() {
        assert (this.iGd != null);
        super.cleanUp();
        Iterator iterator = this.dEJ.values().iterator();
        while (iterator.hasNext()) {
            this.b(((jcc)iterator.next()).YO(), this.iGd);
        }
        this.MessageDelegator.bv(this.iGf.getGUID());
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.iGd != null);
        assert (this.iGd.Type == 3);
        assert (this.dEJ.size() == 1);
        jcc jcc2 = (jcc)this.dEJ.get(this.iGc);
        SFGUID sFGUID = bvd.f(bvd.cUM, jcc2.ano, jcc2.cD().getObjectSpaceGUID());
        this.ju(sFGUID);
        this.a(jcc2.YO(), this.iGd);
        this.a(jcc2, true);
        this.o(jcc2.TZ, jcc2.YO());
        this.iGf.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iGf);
        this.iGf.a(this.dEJ);
        this.iGf.a(this);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17933: {
                this.a((eku)sFMessageBase);
                break;
            }
            case 17935: {
                this.a((hku)sFMessageBase);
                break;
            }
            case 17925: {
                this.a((cfy)sFMessageBase);
                break;
            }
            case 17938: {
                this.b((fga)sFMessageBase);
                break;
            }
            case 17940: {
                this.a((lyz)sFMessageBase);
                break;
            }
            case 17927: {
                this.a((foi)sFMessageBase);
                break;
            }
            case 17945: {
                this.a((dov)sFMessageBase);
                break;
            }
            case 17948: {
                this.a((alu)sFMessageBase);
                break;
            }
            case 20994: {
                this.b((jme)sFMessageBase);
                break;
            }
            case 2315: {
                this.a((jaz)sFMessageBase);
                break;
            }
            case 2305: {
                this.a((heu)sFMessageBase);
                break;
            }
            case 19733: {
                this.iGf.a((btd)sFMessageBase);
                break;
            }
            case 11109: {
                this.a((hgv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void bzl() {
        if (!this.dEJ.isEmpty()) {
            return;
        }
        this.iGb.a(this);
    }

    private void a(jaz jaz2) {
        for (SFGUID sFGUID : this.dEJ.keySet()) {
            jaz jaz3 = (jaz)jaz2.clone();
            jaz3.hD(sFGUID);
            this.MessageDelegator.d(jaz3);
        }
    }

    private void a(heu heu2) {
        for (SFGUID sFGUID : this.dEJ.keySet()) {
            heu heu3 = (heu)heu2.clone();
            heu3.hD(sFGUID);
            this.MessageDelegator.d(heu3);
        }
    }

    private void a(lyz lyz2) {
        int n2;
        int n3;
        Object object;
        Cloneable cloneable2;
        SFGUID sFGUID = lyz2.cC();
        ArrayList arrayList = kvs.cgy();
        int n4 = 1000;
        int n5 = -1000;
        for (Cloneable cloneable2 : this.dEJ.keySet()) {
            object = (jcc)this.dEJ.get(cloneable2);
            n3 = ((jcc)object).uw();
            if (!arrayList.contains(n3)) {
                arrayList.add(n3);
            }
            if ((n2 = ((jcc)object).getAlignment()) > n5) {
                n5 = n2;
            }
            if (n2 >= n4) continue;
            n4 = n2;
        }
        cloneable2 = (cnv)this.MessageDelegator.a(17941, this.getGUID(), sFGUID);
        ((cnv)cloneable2).lZ(this.dEJ.size());
        ((cnv)cloneable2).de(n5);
        ((cnv)cloneable2).df(n4);
        object = new int[arrayList.size()];
        n2 = arrayList.size();
        for (n3 = 0; n3 < n2; ++n3) {
            object[n3] = (Integer)arrayList.get(n3);
        }
        ((cnv)cloneable2).p((int[])object);
        this.MessageDelegator.w((SFMessageBase)cloneable2);
    }

    private void a(alu alu2) {
        if (alu2.aHp == null) {
            return;
        }
        jcc jcc2 = (jcc)this.dEJ.get(alu2.cC());
        if (jcc2 == null) {
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cVY, jcc2.YO().getNodeID());
        jtt jtt2 = (jtt)this.MessageDelegator.a(20996, this.GUID, sFGUID);
        jtt2.RV = 1;
        jtt2.jva = jcc2.jva;
        jtt2.aHp = alu2.aHp;
        this.MessageDelegator.w(jtt2);
    }

    private void a(eku eku2) {
        SFGUID sFGUID = eku2.aEe();
        if (sFGUID == null) {
            return;
        }
        this.iGe.add(sFGUID);
        ibr ibr2 = (ibr)this.MessageDelegator.a(17934, this.getGUID(), sFGUID);
        ibr2.ge(sFGUID);
        ibr2.gf(this.getGUID());
        this.MessageDelegator.w(ibr2);
    }

    private void a(hku hku2) {
        SFGUID sFGUID = hku2.cT;
        if (sFGUID == null) {
            return;
        }
        if (!this.iGe.remove(sFGUID)) {
            return;
        }
        exa exa2 = (exa)this.MessageDelegator.a(17936, this.getGUID(), sFGUID);
        exa2.ge(sFGUID);
        exa2.gf(this.getGUID());
        this.MessageDelegator.w(exa2);
    }

    private void a(cfy cfy2) {
        SFGUID sFGUID = cfy2.cC();
        if (sFGUID == null) {
            return;
        }
        if (this.dEJ.containsKey(sFGUID)) {
            cfe cfe2 = (cfe)this.MessageDelegator.a(17926, this.getGUID(), sFGUID);
            cfe2.cW = 1;
            this.MessageDelegator.w(cfe2);
            return;
        }
        jcc jcc2 = new jcc();
        jcc2.bv(this.MessageDelegator.yx().TotalTime);
        jcc2.TZ = this.iGg++;
        jcc2.dU(cfy2.cC());
        jcc2.m(cfy2.gQ);
        jcc2.kA(cfy2.dCC);
        jcc2.setAlignment(cfy2.kS);
        jcc2.dp(cfy2.dCD);
        jcc2.dr(cfy2.dCE);
        jcc2.bK(cfy2.kV);
        jcc2.bL(cfy2.kW);
        jcc2.ano = cfy2.ano;
        this.dEJ.put(sFGUID, jcc2);
        SFGUID sFGUID2 = bvd.f(bvd.cUM, jcc2.ano, jcc2.cD().getObjectSpaceGUID());
        this.ju(sFGUID2);
        this.a(jcc2.YO(), this.iGd);
        this.a(jcc2, true);
        this.o(jcc2.TZ, jcc2.YO());
        SFGUID sFGUID3 = bvd.f(this.GUID, jcc2.ano, jcc2.cD().getObjectSpaceGUID());
        this.js(sFGUID3);
        cfe cfe3 = (cfe)this.MessageDelegator.a(17926, this.getGUID(), sFGUID);
        cfe3.cW = 3;
        this.MessageDelegator.w(cfe3);
        this.iGe.add(sFGUID);
        int n2 = this.iGe.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID4 = (SFGUID)this.iGe.get(i2);
            dgs dgs2 = (dgs)this.MessageDelegator.a(17930, this.getGUID(), sFGUID4);
            dgs2.UY = this.GUID;
            dgs2.eqJ = this.eqJ;
            dgs2.eqK = this.dEJ.size();
            this.MessageDelegator.w(dgs2);
        }
    }

    private void b(fga fga2) {
        SFGUID sFGUID = fga2.cC();
        if (!this.dEJ.containsKey(sFGUID)) {
            ebz ebz2 = (ebz)this.MessageDelegator.a(17939, this.getGUID(), sFGUID);
            ebz2.cW = 1;
            this.MessageDelegator.w(ebz2);
            return;
        }
        jcc jcc2 = (jcc)this.dEJ.remove(sFGUID);
        this.b(jcc2.YO(), this.iGd);
        this.a(jcc2, false);
        SFGUID sFGUID2 = bvd.f(this.GUID, jcc2.ano, jcc2.cD().getObjectSpaceGUID());
        this.jt(sFGUID2);
        SFGUID sFGUID3 = bvd.i(bvd.cVY, jcc2.YO().getNodeID());
        this.N(sFGUID3, jcc2.jva);
        ebz ebz3 = (ebz)this.MessageDelegator.a(17939, this.getGUID(), sFGUID);
        ebz3.cW = 2;
        this.MessageDelegator.w(ebz3);
        if (!this.iGe.remove(sFGUID)) {
            // empty if block
        }
        for (int i2 = 0; i2 < this.iGe.size(); ++i2) {
            SFGUID sFGUID4 = (SFGUID)this.iGe.get(i2);
            dgs dgs2 = (dgs)this.MessageDelegator.a(17930, this.getGUID(), sFGUID4);
            dgs2.UY = this.GUID;
            dgs2.eqJ = this.eqJ;
            dgs2.eqK = this.dEJ.size();
            this.MessageDelegator.w(dgs2);
        }
        this.bzl();
    }

    private void a(foi foi2) {
        SFGUID sFGUID = foi2.cC();
        if (!this.dEJ.containsKey(sFGUID)) {
            return;
        }
        jcc jcc2 = (jcc)this.dEJ.remove(sFGUID);
        this.b(jcc2.YO(), this.iGd);
        this.a(jcc2, false);
        SFGUID sFGUID2 = bvd.f(this.GUID, jcc2.ano, jcc2.cD().getObjectSpaceGUID());
        this.jt(sFGUID2);
        SFGUID sFGUID3 = bvd.i(bvd.cVY, jcc2.YO().getNodeID());
        this.N(sFGUID3, jcc2.jva);
        if (!this.iGe.remove(sFGUID)) {
            // empty if block
        }
        int n2 = this.iGe.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID4 = (SFGUID)this.iGe.get(i2);
            dgs dgs2 = (dgs)this.MessageDelegator.a(17930, this.GUID, sFGUID4);
            dgs2.UY = this.GUID;
            dgs2.eqJ = this.eqJ;
            dgs2.eqK = this.dEJ.size();
            this.MessageDelegator.w(dgs2);
        }
        this.bzl();
    }

    private void a(dov dov2) {
        if (dov2.eya) {
            if (dov2.dCt == null) {
                return;
            }
            this.dCt = dov2.dCt;
        } else {
            this.dCt = null;
        }
        this.bzm();
    }

    private void a(SFGUID sFGUID, aer aer2) {
        assert (sFGUID != null);
        assert (aer2 != null);
        cul cul2 = (cul)this.MessageDelegator.a(18947, this.GUID, sFGUID);
        cul2.cHt = aer2;
        this.MessageDelegator.w(cul2);
    }

    private void b(SFGUID sFGUID, aer aer2) {
        assert (sFGUID != null);
        assert (aer2 != null);
        hfc hfc2 = (hfc)this.MessageDelegator.a(18948, this.GUID, sFGUID);
        hfc2.cHt = aer2;
        this.MessageDelegator.w(hfc2);
    }

    private void a(jcc jcc2, boolean bl2) {
        assert (jcc2 != null);
        assert (jcc2.TZ > 0);
        cbi cbi2 = (cbi)this.MessageDelegator.a(12043, this.GUID, bvd.cVY);
        if (bl2) {
            cbi2.aGI = 1;
            cbi2.OB = jcc2.cD();
            cbi2.ResourceType = igs.bD(jcc2.uw(), jcc2.uy());
        } else {
            cbi2.aGI = 4;
        }
        cbi2.TZ = jcc2.TZ;
        cbi2.kS = jcc2.getAlignment();
        this.MessageDelegator.w(cbi2);
    }

    private void bzm() {
        evy evy2 = (evy)this.MessageDelegator.a(12044, this.GUID, bvd.cVY);
        evy2.RV = 1;
        evy2.dCt = this.dCt;
        this.MessageDelegator.w(evy2);
    }

    private void a(hgv hgv2) {
        SFGUID sFGUID = hgv2.cC();
        SFGUID sFGUID2 = hgv2.cT;
        SFGUID sFGUID3 = hgv2.hXj;
        assert (sFGUID != null);
        assert (sFGUID3 != null);
        lyj lyj2 = (lyj)this.MessageDelegator.a(11110, this.getGUID(), sFGUID);
        this.MessageDelegator.a(hgv2, lyj2);
        if (!this.dEJ.containsKey(sFGUID2)) {
            lyj2.lBN = false;
            this.MessageDelegator.w(lyj2);
            return;
        }
        if (!this.dEJ.containsKey(sFGUID3)) {
            lyj2.lBN = false;
            this.MessageDelegator.w(lyj2);
            return;
        }
        lyj2.lBN = true;
        this.MessageDelegator.w(lyj2);
    }

    private void js(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (jcc jcc2 : this.dEJ.values()) {
            if (jcc2.jva == null) continue;
            SFGUID sFGUID2 = bvd.i(bvd.cVY, jcc2.YO().getNodeID());
            this.a(sFGUID2, jcc2.jva, true, new SFGUID[]{sFGUID});
        }
    }

    private SFGUID[] bzn() {
        SFGUID[] sFGUIDArray = new SFGUID[this.dEJ.size()];
        int n2 = 0;
        for (jcc jcc2 : this.dEJ.values()) {
            SFGUID sFGUID = bvd.f(this.GUID, jcc2.ano, jcc2.cD().getObjectSpaceGUID());
            sFGUIDArray[n2++] = sFGUID;
        }
        return sFGUIDArray;
    }

    private jcc Bs(int n2) {
        for (jcc jcc2 : this.dEJ.values()) {
            if (jcc2.TZ != n2) continue;
            return jcc2;
        }
        return null;
    }

    private void b(jme jme2) {
        if (jme2.jva == null) {
            return;
        }
        jcc jcc2 = this.Bs(jme2.ac());
        if (jcc2 == null) {
            return;
        }
        jcc2.jva = jme2.jva;
        SFGUID sFGUID = bvd.i(bvd.cVY, jcc2.YO().getNodeID());
        SFGUID[] sFGUIDArray = this.bzn();
        this.a(sFGUID, jcc2.jva, true, sFGUIDArray);
    }

    private void jt(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (jcc jcc2 : this.dEJ.values()) {
            if (jcc2.jva == null) continue;
            SFGUID sFGUID2 = bvd.i(bvd.cVY, jcc2.YO().getNodeID());
            this.a(sFGUID2, jcc2.jva, false, new SFGUID[]{sFGUID});
        }
    }

    private void o(int n2, SFGUID sFGUID) {
        assert (sFGUID != null);
        ayb ayb2 = (ayb)this.MessageDelegator.a(20993, this.GUID, sFGUID);
        ayb2.j(n2);
        ayb2.a(SFStateObjectConstants$CompositeStateObjectTypes.PARTY_MEMBER_INFO);
        this.MessageDelegator.w(ayb2);
    }

    private void N(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        jiv jiv2 = (jiv)this.MessageDelegator.a(20995, this.GUID, sFGUID);
        jiv2.jva = sFGUID2;
        this.MessageDelegator.w(jiv2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, boolean bl2, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUIDArray != null);
        jtt jtt2 = (jtt)this.MessageDelegator.a(20996, this.GUID, sFGUID);
        jtt2.RV = bl2 ? 2 : 4;
        jtt2.jva = sFGUID2;
        jtt2.boX = sFGUIDArray;
        this.MessageDelegator.w(jtt2);
    }

    private void ju(SFGUID sFGUID) {
        assert (sFGUID != null);
        eil eil2 = (eil)this.MessageDelegator.a(11069, this.GUID, bvd.cWm);
        eil2.mv = sFGUID;
        this.MessageDelegator.w(eil2);
    }
}

