// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bze
extends bzc {
    private static final double nuf = 5.0;
    private Map nug = ner.rzk();
    private Map nuh = ner.rzk();
    private Map nui = ner.rzk();
    private LinkedList jpn = ner.rzo();
    private LinkedList nuj = ner.rzo();
    private LinkedList nuk = ner.rzo();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.dsk();
        this.ffr();
        this.ffq();
    }

    private void ffq() {
        if (this.nuk.isEmpty()) {
            return;
        }
        Iterator iterator = this.nuk.iterator();
        while (iterator.hasNext()) {
            cyl cyl2 = (cyl)iterator.next();
            if (cyl2.hry() > this.MessageDelegator.fcs().TotalTime) continue;
            iterator.remove();
            this.aac(cyl2);
        }
    }

    private void ffr() {
        if (this.nuj.isEmpty()) {
            return;
        }
        Iterator iterator = this.nuj.iterator();
        while (iterator.hasNext()) {
            nlc nlc2 = (nlc)iterator.next();
            cys cys2 = (cys)nlc2.bszx;
            cyl cyl2 = (cyl)nlc2.bszw;
            fql fql2 = (fql)nlc2.bszv;
            cjz cjz2 = (cjz)cys2.gdz();
            if (cjz2.isReadyToRun()) {
                iterator.remove();
                this.aaa(cyl2, cys2, fql2);
                this.jpn.add(nlc2);
                continue;
            }
            if (!cjz2.gbb()) continue;
            nhv.aav(5, "SFGunManagerServer", "checkBaseAssembleList() Could not spawn gunbase!");
            iterator.remove();
            this.aad(cyl2);
            this.aaa(cyl2, fql2, false);
        }
    }

    private void aaa(cyl cyl2, fql fql2, boolean bl) {
        gcu gcu2 = (gcu)this.MessageDelegator.aap(1037, this.getGUID(), fql2.aej());
        gcu2.eer = cyl2 != null ? cyl2.getGUID() : null;
        gcu2.aiti = bl;
        this.MessageDelegator.abd(gcu2);
        if (bl && cyl2 != null) {
            cyl2.hrd();
        }
    }

    private void dsk() {
        if (this.jpn.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpn.iterator();
        while (iterator.hasNext()) {
            nlc nlc2 = (nlc)iterator.next();
            cys cys2 = (cys)nlc2.bszx;
            cyl cyl2 = (cyl)nlc2.bszw;
            fql fql2 = (fql)nlc2.bszv;
            if (!cys2.gdz().isReadyToRun() || !cyl2.gdz().isReadyToRun()) continue;
            iterator.remove();
            cyl2.axp(cys2.getGUID());
            cyl2.axr(cys2.gdz().gau());
            cyl2.axq(cys2.gdz().getGUID());
            cyl2.hkz();
            cyl2.hlb();
            this.aaa(cyl2, fql2, true);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8449: {
                this.aaa((fql)sFMessageBase);
                break;
            }
            case 8450: {
                this.aaa((fqq)sFMessageBase);
                break;
            }
            case 6149: {
                this.aab((gnw)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fql fql2) {
        if (fql2.lcy() < 0) {
            this.nug.put(new Integer(this.jnd), fql2);
            gnv gnv2 = (gnv)this.MessageDelegator.aap(6148, this.getGUID(), net.bpch);
            gnv2.blt(this.jnd);
            gnv2.dpj = fql2.lcx() ? this.getGUID() : fql2.kqz();
            gnv2.ResourceType = fql2.getResourceType();
            gnv2.ajmi = fql2.lcw();
            gnv2.aino = 1;
            this.MessageDelegator.abd(gnv2);
            ++this.jnd;
        } else {
            nlc nlc2 = new nlc();
            nlc2.bszv = fql2;
            nlc2.bszw = null;
            nlc2.bszx = null;
            this.nuh.put(new Integer(this.jnd), nlc2);
            gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
            gnx2.blt(this.jnd);
            gnx2.dpj = fql2.kqz() == null ? this.GUID : fql2.kqz();
            gnx2.ResourceType = fql2.getResourceType();
            gnx2.aino = 1;
            this.MessageDelegator.abd(gnx2);
            gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
            gnx2.blt(this.jnd);
            gnx2.dpj = fql2.kqz() == null ? this.GUID : fql2.kqz();
            gnx2.ResourceType = fql2.lcy();
            gnx2.aino = 1;
            this.MessageDelegator.abd(gnx2);
            ++this.jnd;
        }
    }

    private void aab(gnw gnw2) {
        int n;
        fql fql2 = (fql)this.nug.remove(new Integer(gnw2.hqo()));
        assert (fql2 != null);
        if (gnw2.ajmj == null) {
            nhv.aav(5, "SFGunManagerServer", "handleResourceMultiResponse() ERROR Couldn't create guns");
            if (fql2.kqg()) {
                this.aaa(fql2.aej(), fql2.hqo(), null, fql2.lcz(), null);
                return;
            }
            return;
        }
        if (gnw2.ajmj.length > 0) assert (gnw2.ajmj[0] instanceof cyl);
        cyl[] cylArray = new cyl[gnw2.ajmj.length];
        for (n = 0; n < gnw2.ajmj.length; ++n) {
            cylArray[n] = (cyl)gnw2.ajmj[n];
            this.aaa(cylArray[n]);
        }
        if (fql2.kqg()) {
            this.aaa(fql2.aej(), fql2.hqo(), cylArray, fql2.lcz(), null);
        }
        if (fql2.lcx()) {
            for (n = 0; n < cylArray.length; ++n) {
                this.aaa(cylArray[n], fql2);
                this.nui.put(cylArray[n].getGUID(), cylArray[n]);
                cylArray[n].apo(false);
            }
        } else {
            for (n = 0; n < cylArray.length; ++n) {
                cylArray[n].apo(false);
            }
        }
    }

    void aaa(gny gny2) {
        nlc nlc2 = (nlc)this.nuh.get(new Integer(gny2.hqo()));
        assert (nlc2 != null);
        assert (gny2.ajmn != null);
        fql fql2 = (fql)nlc2.bszv;
        if (gny2.ajmn.getResourceType() == fql2.getResourceType()) {
            nlc2.bszw = gny2.ajmn;
        } else if (gny2.ajmn.getResourceType() == fql2.lcy()) {
            nlc2.bszx = gny2.ajmn;
        } else {
            nhv.aav(5, "SFGunManagerServer", "handleResourceCreateResponse() UNKNONW RESOURCE");
            assert (false);
        }
        if (nlc2.bszw == null || nlc2.bszx == null) {
            return;
        }
        this.nuh.remove(new Integer(gny2.hqo()));
        assert (nlc2.bszw instanceof cyl);
        assert (nlc2.bszx instanceof cys);
        cyl cyl2 = (cyl)nlc2.bszw;
        cys cys2 = (cys)nlc2.bszx;
        cys2.aah(cyl2);
        cys2.axp(cyl2.getGUID());
        cyl2.aae(cys2);
        this.aab(cyl2);
        this.aaa(cys2);
        this.aaa(cys2, cyl2);
        this.aaa(cyl2);
        cyl2.apo(true);
        if (fql2.kqz() == null) {
            this.aaa(cys2, fql2);
            this.nuj.add(nlc2);
            cyl2.aaa(this);
        }
        if (fql2.kqg()) assert (fql2.kqz() != null);
        if (fql2.kqg()) {
            cyl[] cylArray = new cyl[1];
            cys[] cysArray = new cys[1];
            cylArray[0] = cyl2;
            cysArray[0] = cys2;
            this.aaa(fql2.aej(), fql2.hqo(), cylArray, fql2.lcz(), cysArray);
        }
    }

    private void aaa(cyl cyl2) {
        cks cks2 = (cks)SFGamelogicInfo.scj().get(cyl2.getResourceType());
        if (cks2 == null) {
            nhv.aav(5, "SFGunManagerServer", "setupGunInfo() ERROR NO CANNONINFO FOR THIS GUN:" + cyl2.gwa());
            assert (false) : "No CannonInfo for this: " + cyl2.gwa();
            return;
        }
        cyl2.aaa(cks2);
    }

    private void aaa(cys cys2, cyl cyl2) {
        assert (cys2.gdz() != null);
        Map map2 = afl.acb(cys2.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint_Gun Base Gun");
        assert (afk2 != null);
        cyl2.aer(afk2.amy());
        cyl2.aat(new nir(afk2.getRotation()));
        afk2 = (afk)map2.get("AttachPoint_Gun Base Player");
        assert (afk2 != null);
        cyl2.aex(afk2.amy());
        cyl2.aaz(new nir(afk2.getRotation()));
    }

    private void aaa(SFGUID sFGUID, int n, cyl[] cylArray, int n2, cys[] cysArray) {
        fqm fqm2 = (fqm)this.MessageDelegator.aap(8451, this.getGUID(), sFGUID);
        fqm2.blt(n);
        fqm2.cos(n2);
        fqm2.aac(cylArray);
        fqm2.aaa(cysArray);
        this.MessageDelegator.abd(fqm2);
    }

    private void aaa(cys cys2, fql fql2) {
        Object object;
        if (fql2.ont != null && (object = (agi)cys2.gvx().acx(1360)) != null) {
            ((agi)object).ach(fql2.ont);
        }
        if (fql2.jhb > 0.0f && (object = (afu)cys2.gvx().acx(352)) != null) {
            ((afu)object).aak(fql2.jhb);
        }
        object = (cjz)cys2.gdz();
        ((cjz)object).aaj(fql2.getRotation());
        SFVector3 sFVector3 = fql2.getRotation().shq();
        sFVector3.z = 0.0f;
        sFVector3.x = 0.0f;
        ((cjc)object).ado(fql2.getPosition());
        ((cjc)object).aag(new nir(sFVector3));
        this.MessageDelegator.aaa(cys2);
    }

    private void aab(cyl cyl2) {
        cjc cjc2 = cyl2.gwc();
        cyl2.aae(cjc2);
    }

    private void aaa(cys cys2) {
        cjc cjc2 = cys2.gwc();
        cys2.aae(cjc2);
    }

    private void aaa(cyl cyl2, cys cys2, fql fql2) {
        Object object;
        assert (cys2.gdz() != null);
        assert (cys2.gdz().isReadyToRun());
        if (fql2.ont != null && (object = (agi)cyl2.gvx().acx(1360)) != null) {
            ((agi)object).ach(fql2.ont);
        }
        if (fql2.jhb > 0.0f && (object = (afu)cyl2.gvx().acx(352)) != null) {
            ((afu)object).aak(fql2.jhb);
        }
        object = cys2.gdz().gav();
        ((SFVector3)object).add(cyl2.hle());
        nir nir2 = cys2.gdz().gax();
        cyl2.gdz().ado((SFVector3)object);
        cyl2.gdz().aag(nir2);
        cyl2.gdz().ado((SFVector3)object);
        cyl2.gdz().aag(nir2);
        this.MessageDelegator.aaa(cyl2);
        this.nui.put(cyl2.getGUID(), cyl2);
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = fql2.lcy();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(cyl cyl2, fql fql2) {
        Object object;
        if (fql2.ont != null && (object = (agi)cyl2.gvx().acx(1360)) != null) {
            ((agi)object).ach(fql2.ont);
        }
        if (fql2.jhb > 0.0f && (object = (afu)cyl2.gvx().acx(352)) != null) {
            ((afu)object).aak(fql2.jhb);
        }
        object = cyl2.gwc();
        cyl2.aae((cjc)object);
        ((cjc)object).ado(fql2.getPosition());
        ((cjc)object).aag(fql2.getRotation());
        cyl2.gdz().ado(fql2.getPosition());
        cyl2.gdz().aag(fql2.getRotation());
        this.MessageDelegator.aaa(cyl2);
        this.nui.put(cyl2.getGUID(), cyl2);
    }

    private void aaa(fqq fqq2) {
        if (fqq2.ahys == null) {
            return;
        }
        cyl cyl2 = (cyl)this.nui.remove(fqq2.ahys);
        if (cyl2 == null) {
            nhv.aav(5, "SFGunManagerServer", "handleGunRemoveMessage() Could not find gun " + String.valueOf(fqq2.ahys));
            this.aaa(fqq2, false);
            return;
        }
        this.aaa((cyj)cyl2);
        this.aaa(fqq2, true);
    }

    @Override
    public void aaa(cyj cyj2) {
        cyl cyl2 = (cyl)cyj2;
        assert (cyl2 != null);
        cyl2.app(false);
        this.nuk.add(cyl2);
        cyl2.afa(this.MessageDelegator.fcs().TotalTime + 5.0);
        cyl2.hrw();
    }

    private void aac(cyl cyl2) {
        this.aae(cyl2);
        cyl2.hrv();
        cyl2.hlc();
        assert (cyl2.hrx() != null);
        this.nui.remove(cyl2.getGUID());
        this.MessageDelegator.aoi(cyl2.hrx().getGUID());
        this.MessageDelegator.aoi(cyl2.getGUID());
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cyl2.hrx().getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aad(cyl cyl2) {
        assert (cyl2 != null);
        cyl2.hlc();
        assert (cyl2.hrx() != null);
        this.nui.remove(cyl2.getGUID());
        this.MessageDelegator.aoi(cyl2.hrx().getGUID());
        this.MessageDelegator.aoi(cyl2.getGUID());
    }

    private void aae(cyl cyl2) {
        assert (cyl2 != null);
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        fnj2.hig = SFFunctionConstants.nid;
        fnj2.SourceObjectGUID = net.boys;
        fnj2.TargetObjectGUID = net.bpgj;
        fnj2.hjk = net.boys;
        fnj2.hjl = cyl2.getResourceType();
        fnj2.hjm = SFSkillConstants.wgx;
        fnj2.xsw = 0.0f;
        fnj2.Magnitude = cyl2.hrl().ghe();
        fnj2.Duration = -3.0;
        fnj2.ahui = cyl2.hrl().ghb();
        fnj2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
        fnj2.hjo = 1;
        fnj2.EffectType = bsb.mqo;
        fnj2.hji = 0;
        fnj2.xku = 5;
        fnj2.EffectDuration = -3.0;
        fnj2.SourcePosition = cyl2.gdz().gav();
        fnj2.Radius = cyl2.hrl().gha();
        fnj2.Position = cyl2.gdz().gav();
        fnj2.nkm = new int[]{SFResourceConstants.ucl};
        fnj2.nkl = null;
        fnj2.xki = SFFunctionConstants.nia;
        fnj2.nkn = false;
        fnj2.njt = null;
        this.MessageDelegator.abf(fnj2);
    }

    private void aaa(fqq fqq2, boolean bl) {
        gdh gdh2 = (gdh)this.MessageDelegator.aap(1044, this.GUID, fqq2.aej());
        gdh2.eer = fqq2.ahys;
        gdh2.aiva = bl;
        this.MessageDelegator.abd(gdh2);
    }
}

