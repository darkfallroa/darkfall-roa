// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class iek
extends jzi {
    private static final double iMW = 5.0;
    private Map iMX = kvs.cgz();
    private Map iMY = kvs.cgz();
    private Map iMZ = kvs.cgz();
    private LinkedList exA = kvs.cgD();
    private LinkedList iNa = kvs.cgD();
    private LinkedList iNb = kvs.cgD();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.arO();
        this.bCf();
        this.bCe();
    }

    private void bCe() {
        if (this.iNb.isEmpty()) {
            return;
        }
        Iterator iterator = this.iNb.iterator();
        while (iterator.hasNext()) {
            aje aje2 = (aje)iterator.next();
            if (aje2.xr() > this.MessageDelegator.yx().TotalTime) continue;
            iterator.remove();
            this.c(aje2);
        }
    }

    private void bCf() {
        if (this.iNa.isEmpty()) {
            return;
        }
        Iterator iterator = this.iNa.iterator();
        while (iterator.hasNext()) {
            hir hir2 = (hir)iterator.next();
            mp mp2 = (mp)hir2.fGK;
            aje aje2 = (aje)hir2.fGJ;
            khv khv2 = (khv)hir2.fGI;
            kbz kbz2 = (kbz)mp2.bu();
            if (kbz2.isReadyToRun()) {
                iterator.remove();
                this.a(aje2, mp2, khv2);
                this.exA.add(hir2);
                continue;
            }
            if (!kbz2.Ju()) continue;
            dkh.c(5, "SFGunManagerServer", "checkBaseAssembleList() Could not spawn gunbase!");
            iterator.remove();
            this.d(aje2);
            this.a(aje2, khv2, false);
        }
    }

    private void a(aje aje2, khv khv2, boolean bl2) {
        bdu bdu2 = (bdu)this.MessageDelegator.a(1037, this.getGUID(), khv2.cC());
        bdu2.bT = aje2 != null ? aje2.getGUID() : null;
        bdu2.clU = bl2;
        this.MessageDelegator.w(bdu2);
        if (bl2 && aje2 != null) {
            aje2.xq();
        }
    }

    private void arO() {
        if (this.exA.isEmpty()) {
            return;
        }
        Iterator iterator = this.exA.iterator();
        while (iterator.hasNext()) {
            hir hir2 = (hir)iterator.next();
            mp mp2 = (mp)hir2.fGK;
            aje aje2 = (aje)hir2.fGJ;
            khv khv2 = (khv)hir2.fGI;
            if (!mp2.bu().isReadyToRun() || !aje2.bu().isReadyToRun()) continue;
            iterator.remove();
            aje2.j(mp2.getGUID());
            aje2.F(mp2.bu().Jr());
            aje2.K(mp2.bu().getGUID());
            aje2.iX();
            aje2.jc();
            this.a(aje2, khv2, true);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8449: {
                this.a((khv)sFMessageBase);
                break;
            }
            case 8450: {
                this.a((gco)sFMessageBase);
                break;
            }
            case 6149: {
                this.b((hpm)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(khv khv2) {
        if (khv2.cbg() < 0) {
            this.iMX.put(new Integer(this.C), khv2);
            jeg jeg2 = (jeg)this.MessageDelegator.a(6148, this.getGUID(), bvd.cXv);
            jeg2.j(this.C);
            jeg2.UG = khv2.cbf() ? this.getGUID() : khv2.acQ();
            jeg2.ResourceType = khv2.br();
            jeg2.jxi = khv2.cbe();
            jeg2.aJF = 1;
            this.MessageDelegator.w(jeg2);
            ++this.C;
        } else {
            hir hir2 = new hir();
            hir2.fGI = khv2;
            hir2.fGJ = null;
            hir2.fGK = null;
            this.iMY.put(new Integer(this.C), hir2);
            gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
            gzg2.j(this.C);
            gzg2.UG = khv2.acQ() == null ? this.GUID : khv2.acQ();
            gzg2.ResourceType = khv2.br();
            gzg2.aJF = 1;
            this.MessageDelegator.w(gzg2);
            gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
            gzg2.j(this.C);
            gzg2.UG = khv2.acQ() == null ? this.GUID : khv2.acQ();
            gzg2.ResourceType = khv2.cbg();
            gzg2.aJF = 1;
            this.MessageDelegator.w(gzg2);
            ++this.C;
        }
    }

    private void b(hpm hpm2) {
        int n2;
        khv khv2 = (khv)this.iMX.remove(new Integer(hpm2.ac()));
        assert (khv2 != null);
        if (hpm2.iuC == null) {
            dkh.c(5, "SFGunManagerServer", "handleResourceMultiResponse() ERROR Couldn't create guns");
            if (khv2.acP()) {
                this.a(khv2.cC(), khv2.ac(), null, khv2.bSN(), null);
                return;
            }
            return;
        }
        if (hpm2.iuC.length > 0) assert (hpm2.iuC[0] instanceof aje);
        aje[] ajeArray = new aje[hpm2.iuC.length];
        for (n2 = 0; n2 < hpm2.iuC.length; ++n2) {
            ajeArray[n2] = (aje)hpm2.iuC[n2];
            this.a(ajeArray[n2]);
        }
        if (khv2.acP()) {
            this.a(khv2.cC(), khv2.ac(), ajeArray, khv2.bSN(), null);
        }
        if (khv2.cbf()) {
            for (n2 = 0; n2 < ajeArray.length; ++n2) {
                this.a(ajeArray[n2], khv2);
                this.iMZ.put(ajeArray[n2].getGUID(), ajeArray[n2]);
                ajeArray[n2].kO(false);
            }
        } else {
            for (n2 = 0; n2 < ajeArray.length; ++n2) {
                ajeArray[n2].kO(false);
            }
        }
    }

    void a(ejw ejw2) {
        hir hir2 = (hir)this.iMY.get(new Integer(ejw2.ac()));
        assert (hir2 != null);
        assert (ejw2.aDe != null);
        khv khv2 = (khv)hir2.fGI;
        if (ejw2.aDe.br() == khv2.br()) {
            hir2.fGJ = ejw2.aDe;
        } else if (ejw2.aDe.br() == khv2.cbg()) {
            hir2.fGK = ejw2.aDe;
        } else {
            dkh.c(5, "SFGunManagerServer", "handleResourceCreateResponse() UNKNONW RESOURCE");
            assert (false);
        }
        if (hir2.fGJ == null || hir2.fGK == null) {
            return;
        }
        this.iMY.remove(new Integer(ejw2.ac()));
        assert (hir2.fGJ instanceof aje);
        assert (hir2.fGK instanceof mp);
        aje aje2 = (aje)hir2.fGJ;
        mp mp2 = (mp)hir2.fGK;
        mp2.a(aje2);
        mp2.j(aje2.getGUID());
        aje2.f(mp2);
        this.b(aje2);
        this.j(mp2);
        this.a(mp2, aje2);
        this.a(aje2);
        aje2.kO(true);
        if (khv2.acQ() == null) {
            this.a(mp2, khv2);
            this.iNa.add(hir2);
            aje2.c(this);
        }
        if (khv2.acP()) assert (khv2.acQ() != null);
        if (khv2.acP()) {
            aje[] ajeArray = new aje[1];
            mp[] mpArray = new mp[1];
            ajeArray[0] = aje2;
            mpArray[0] = mp2;
            this.a(khv2.cC(), khv2.ac(), ajeArray, khv2.bSN(), mpArray);
        }
    }

    private void a(aje aje2) {
        cvt cvt2 = (cvt)hsj.bvV().get(aje2.br());
        if (cvt2 == null) {
            dkh.c(5, "SFGunManagerServer", "setupGunInfo() ERROR NO CANNONINFO FOR THIS GUN:" + aje2.getResourceName());
            assert (false) : "No CannonInfo for this: " + aje2.getResourceName();
            return;
        }
        aje2.a(cvt2);
    }

    private void a(mp mp2, aje aje2) {
        assert (mp2.bu() != null);
        Map map2 = ezk.iG(mp2.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint_Gun Base Gun");
        assert (dqc2 != null);
        aje2.m(dqc2.kD());
        aje2.a(new jei(dqc2.getRotation()));
        dqc2 = (dqc)map2.get("AttachPoint_Gun Base Player");
        assert (dqc2 != null);
        aje2.bR(dqc2.kD());
        aje2.L(new jei(dqc2.getRotation()));
    }

    private void a(SFGUID sFGUID, int n2, aje[] ajeArray, int n3, mp[] mpArray) {
        jnx jnx2 = (jnx)this.MessageDelegator.a(8451, this.getGUID(), sFGUID);
        jnx2.j(n2);
        jnx2.FC(n3);
        jnx2.a(ajeArray);
        jnx2.a(mpArray);
        this.MessageDelegator.w(jnx2);
    }

    private void a(mp mp2, khv khv2) {
        Object object;
        if (khv2.Lf != null && (object = (eme)mp2.aup().js(1360)) != null) {
            ((eme)object).ib(khv2.Lf);
        }
        if (khv2.Ld > 0.0f && (object = (efr)mp2.aup().js(352)) != null) {
            ((efr)object).cL(khv2.Ld);
        }
        object = (kbz)mp2.bu();
        ((kbz)object).o(khv2.getRotation());
        SFVector3 sFVector3 = khv2.getRotation().bPb();
        sFVector3.z = 0.0f;
        sFVector3.x = 0.0f;
        ((bdf)object).setPosition(khv2.getPosition());
        ((bdf)object).setRotation(new jei(sFVector3));
        this.MessageDelegator.a(mp2);
    }

    private void b(aje aje2) {
        bdf bdf2 = aje2.bbb();
        aje2.b(bdf2);
    }

    private void j(mp mp2) {
        bdf bdf2 = mp2.bbb();
        mp2.b(bdf2);
    }

    private void a(aje aje2, mp mp2, khv khv2) {
        Object object;
        assert (mp2.bu() != null);
        assert (mp2.bu().isReadyToRun());
        if (khv2.Lf != null && (object = (eme)aje2.aup().js(1360)) != null) {
            ((eme)object).ib(khv2.Lf);
        }
        if (khv2.Ld > 0.0f && (object = (efr)aje2.aup().js(352)) != null) {
            ((efr)object).cL(khv2.Ld);
        }
        object = mp2.bu().getPosition();
        ((SFVector3)object).add(aje2.iV());
        jei jei2 = mp2.bu().getRotation();
        aje2.bu().setPosition((SFVector3)object);
        aje2.bu().setRotation(jei2);
        aje2.bu().setPosition((SFVector3)object);
        aje2.bu().setRotation(jei2);
        this.MessageDelegator.a(aje2);
        this.iMZ.put(aje2.getGUID(), aje2);
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = khv2.cbg();
        this.MessageDelegator.w(dct2);
    }

    private void a(aje aje2, khv khv2) {
        Object object;
        if (khv2.Lf != null && (object = (eme)aje2.aup().js(1360)) != null) {
            ((eme)object).ib(khv2.Lf);
        }
        if (khv2.Ld > 0.0f && (object = (efr)aje2.aup().js(352)) != null) {
            ((efr)object).cL(khv2.Ld);
        }
        object = aje2.bbb();
        aje2.b((bdf)object);
        ((bdf)object).setPosition(khv2.getPosition());
        ((bdf)object).setRotation(khv2.getRotation());
        aje2.bu().setPosition(khv2.getPosition());
        aje2.bu().setRotation(khv2.getRotation());
        this.MessageDelegator.a(aje2);
        this.iMZ.put(aje2.getGUID(), aje2);
    }

    private void a(gco gco2) {
        if (gco2.hdz == null) {
            return;
        }
        aje aje2 = (aje)this.iMZ.remove(gco2.hdz);
        if (aje2 == null) {
            dkh.c(5, "SFGunManagerServer", "handleGunRemoveMessage() Could not find gun " + gco2.hdz);
            this.a(gco2, false);
            return;
        }
        this.a((guh)aje2);
        this.a(gco2, true);
    }

    @Override
    public void a(guh guh2) {
        aje aje2 = (aje)guh2;
        assert (aje2 != null);
        aje2.be(false);
        this.iNb.add(aje2);
        aje2.A(this.MessageDelegator.yx().TotalTime + 5.0);
        aje2.xn();
    }

    private void c(aje aje2) {
        this.e(aje2);
        aje2.xm();
        aje2.iY();
        assert (aje2.xo() != null);
        this.iMZ.remove(aje2.getGUID());
        this.MessageDelegator.bv(aje2.xo().getGUID());
        this.MessageDelegator.bv(aje2.getGUID());
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = aje2.xo().br();
        this.MessageDelegator.w(dct2);
    }

    private void d(aje aje2) {
        assert (aje2 != null);
        aje2.iY();
        assert (aje2.xo() != null);
        this.iMZ.remove(aje2.getGUID());
        this.MessageDelegator.bv(aje2.xo().getGUID());
        this.MessageDelegator.bv(aje2.getGUID());
    }

    private void e(aje aje2) {
        assert (aje2 != null);
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        jic2.bt = lmr.lnI;
        jic2.SourceObjectGUID = bvd.cVR;
        jic2.TargetObjectGUID = bvd.cZl;
        jic2.IW = bvd.cVR;
        jic2.NG = aje2.br();
        jic2.IY = arc.aUa;
        jic2.IZ = 0.0f;
        jic2.Magnitude = aje2.bjD().akO();
        jic2.Duration = -3.0;
        jic2.hFe = aje2.bjD().akL();
        jic2.a(SFSkillConstants$HitLocationTypes.NO_HIT);
        jic2.hQ = 1;
        jic2.EffectType = mk.uA;
        jic2.dva = 0;
        jic2.dvb = 5;
        jic2.EffectDuration = -3.0;
        jic2.SourcePosition = aje2.bu().getPosition();
        jic2.Radius = aje2.bjD().akK();
        jic2.Position = aje2.bu().getPosition();
        jic2.cOv = new int[]{lft.kYb};
        jic2.dzd = null;
        jic2.cOw = lmr.lnF;
        jic2.dzf = false;
        jic2.IU = null;
        this.MessageDelegator.x(jic2);
    }

    private void a(gco gco2, boolean bl2) {
        byx byx2 = (byx)this.MessageDelegator.a(1044, this.GUID, gco2.cC());
        byx2.bT = gco2.hdz;
        byx2.dqy = bl2;
        this.MessageDelegator.w(byx2);
    }
}

