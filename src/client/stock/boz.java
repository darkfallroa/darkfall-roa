// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class boz
extends cgf
implements cgi,
cqp {
    private static final int lxz = 1;
    private static final int lya = 2;
    private static final float lyb = 10.0f;
    private bnl lje = null;
    private boi lyc = null;
    private int lxs = 0;
    private int lyd = 0;
    private Set lxt = ner.rzl();
    private Map lye = ner.rzk();
    private Map lyf = ner.rzk();
    private Map lxu = ner.rzk();
    private Map lyg = ner.rzk();

    public boz(bnl bnl2, boi boi2) {
        this.lje = bnl2;
        this.lyc = boi2;
    }

    public int eqh() {
        return this.lxs;
    }

    public int eqj() {
        return this.lyd;
    }

    public void awp(int n) {
        this.lyd = n;
    }

    public final Set eqk() {
        return this.lxt;
    }

    public nhz aah(crp crp2) {
        return (nhz)this.lyg.get(crp2.gwv());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17412: {
                this.aac((eor)sFMessageBase);
                break;
            }
            case 12550: {
                this.aaa((flz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aab(mbt mbt2) {
        if (mbt2 == null) {
            return;
        }
        int[] nArray = null;
        SFVector3[] sFVector3Array = null;
        String[] stringArray = null;
        SFGUID[] sFGUIDArray = null;
        String[] stringArray2 = null;
        if (this.lxs > 0) {
            nArray = new int[this.lxs];
            sFVector3Array = new SFVector3[this.lxs];
            stringArray = new String[this.lxs];
            sFGUIDArray = new SFGUID[this.lxs];
            stringArray2 = new String[this.lxs];
            int n = 0;
            for (crp crp2 : this.lxt) {
                nArray[n] = crp2.getResourceType();
                sFVector3Array[n] = crp2.gwv();
                stringArray[n] = crp2.bvv();
                sFGUIDArray[n] = (SFGUID)((nhz)this.lyg.get((Object)crp2.gwv())).bszv;
                stringArray2[n] = (String)((nhz)this.lyg.get((Object)crp2.gwv())).bszw;
                ++n;
            }
        }
        mbt2.lso = nArray;
        mbt2.lsp = sFVector3Array;
        mbt2.lsq = stringArray;
        mbt2.ahfb = this.lyd;
        mbt2.ahkf = sFGUIDArray;
        mbt2.ahkg = stringArray2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.lxu.isEmpty()) {
            Iterator iterator = this.lxu.values().iterator();
            while (iterator.hasNext()) {
                ckg ckg2 = (ckg)iterator.next();
                ckg2.doTick(sFGameTime);
                if (!ckg2.gdx()) continue;
                iterator.remove();
            }
        }
    }

    public crp aab(SFGUID sFGUID, SFGUID sFGUID2, String string) {
        for (crp crp2 : this.lxt) {
            if (crp2.bvv() == null || !crp2.bvv().toLowerCase().equals(string.toLowerCase())) continue;
            crp2.abx(sFGUID, sFGUID2);
            return crp2;
        }
        return null;
    }

    public boolean ann(SFGUID sFGUID) {
        for (crp crp2 : this.lxt) {
            if (crp2.awf(sFGUID) != 13) continue;
            return true;
        }
        return false;
    }

    public boolean aam(SFGUID sFGUID, String string) {
        for (crp crp2 : this.lxt) {
            if (!crp2.bvv().equalsIgnoreCase(string) || crp2.awf(sFGUID) != 13) continue;
            return true;
        }
        return false;
    }

    public void aiw(boolean bl) {
        for (crp crp2 : this.lxt) {
            crp2.ajp(!bl);
        }
    }

    public void aaa(int n, SFVector3 sFVector3, SFGUID sFGUID, String string) {
        float f = (float)(Math.PI * 2 * Math.random());
        ++this.lxs;
        if (this.lxs > this.lyd) {
            this.lyd = this.lxs;
        }
        String string2 = SFResourceConstants.brt(n) + " " + njw.dyh(this.lxs) + "::st::" + this.lje.awc();
        this.lyg.put(sFVector3, new nhz(sFGUID, string));
        eoq eoq2 = (eoq)this.MessageDelegator.aap(17411, this.GUID, net.bpaa);
        eoq2.blt(1);
        eoq2.ResourceType = n;
        eoq2.gao = string2;
        eoq2.Position = sFVector3;
        eoq2.Rotation = new nir(new SFVector3(0.0f, f, 0.0f));
        eoq2.afsg = true;
        eoq2.bgf(this.getGUID());
        this.MessageDelegator.abd(eoq2);
    }

    public void aaa(int n, SFVector3 sFVector3, String string, SFGUID sFGUID, String string2) {
        float f = (float)(Math.PI * 2 * Math.random());
        ++this.lxs;
        if (this.lxs > this.lyd) {
            this.lyd = this.lxs;
        }
        this.lyg.put(sFVector3, new nhz(sFGUID, string2));
        if (!string.contains("::st::")) {
            string = string.replace(":", "::st::");
        }
        eoq eoq2 = (eoq)this.MessageDelegator.aap(17411, this.GUID, net.bpaa);
        eoq2.blt(2);
        eoq2.ResourceType = n;
        eoq2.gao = string;
        eoq2.Position = sFVector3;
        eoq2.Rotation = new nir(new SFVector3(0.0f, f, 0.0f));
        eoq2.afsg = true;
        eoq2.bgf(this.getGUID());
        this.MessageDelegator.abd(eoq2);
    }

    public void ekl() {
        if (!this.lxu.isEmpty()) {
            for (Object object : this.lxu.values()) {
                ((ckg)object).gdv();
            }
        }
        for (Object object : this.lxt) {
            ((crp)object).bhy(12);
            this.aaf((crp)object);
            this.MessageDelegator.aoi(((SFObject)object).getGUID());
        }
        this.lxt.clear();
        this.lxu.clear();
        this.lxs = 0;
        this.lyd = 0;
    }

    private void aaf(crp crp2) {
        assert (crp2 != null);
        epe epe2 = (epe)this.MessageDelegator.aap(17414, this.GUID, net.bpaa);
        epe2.avp(true);
        epe2.alr(crp2.getGUID());
        this.MessageDelegator.abd(epe2);
    }

    private void aac(eor eor2) {
        if (eor2.hqo() == 1) {
            this.aad(eor2);
        } else if (eor2.hqo() == 2) {
            this.aab(eor2);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "handleBindStoneCreateResponseMessage() : Unrecognised message tag received!");
        }
    }

    private void aad(eor eor2) {
        if (eor2.kqi() == null) {
            assert (false);
            --this.lxs;
            if (this.lxs < 0) {
                assert (false);
                this.lxs = 0;
            }
            return;
        }
        if (!(eor2.kqi() instanceof crp)) {
            assert (false);
            --this.lxs;
            if (this.lxs < 0) {
                assert (false);
                this.lxs = 0;
            }
            return;
        }
        crp crp2 = (crp)eor2.kqi();
        if (!this.lyc.eik().isActivePhase()) {
            this.aaf(crp2);
            return;
        }
        crp2.aaa(this);
        crp2.aaa(this);
        crp2.awl(this.lje.getGUID());
        crp2.aoi(this.lje.awc());
        crp2.gxe();
        SFVector3 sFVector3 = this.aag(crp2);
        SFVector3 sFVector32 = crp2.gdz().gav();
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector32.subtract(sFVector3);
        crp2.gdz().ado(sFVector32);
        this.MessageDelegator.aaa(crp2);
        crp2.ajp(!this.lyc.eiv());
        this.lxt.add(crp2);
        SFVector3 sFVector34 = sFVector32;
        SFVector3 sFVector35 = sFVector33;
        nir nir2 = crp2.gdz().gax();
        ckg ckg2 = new ckg();
        ckg2.ams(true);
        ckg2.amt(false);
        ckg2.aad(crp2.gdz());
        ckg2.setMessageDelegator(this.MessageDelegator);
        ckg2.aeh(10.0);
        ckg2.adw(sFVector34);
        ckg2.aan(nir2);
        ckg2.ady(sFVector35);
        ckg2.aao(nir2);
        ckg2.setStartTime(this.MessageDelegator.fcs().TotalTime);
        ckg2.initialize();
        this.lxu.put(crp2, ckg2);
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, crp2.getGUID(), crp2.getGUID());
        gdl2.StartPosition = sFVector34;
        gdl2.EndPosition = sFVector35;
        gdl2.aivs = nir2;
        gdl2.aivt = nir2;
        gdl2.Duration = 10.0;
        gdl2.StartTime = this.MessageDelegator.fcs().TotalTime;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.GUID, net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 10.0f;
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
        if (SFClanConquestConfig.enj()) {
            box box2 = new box(crp2, this.MessageDelegator);
            this.lye.put(crp2, box2);
        }
        this.lyc.aaa(crp2);
    }

    private void aab(eor eor2) {
        assert (eor2.kqi() != null);
        assert (eor2.kqi() instanceof crp);
        crp crp2 = (crp)eor2.kqi();
        crp2.aaa(this);
        crp2.aaa(this);
        crp2.awl(this.lje.getGUID());
        crp2.aoi(this.lje.awc());
        crp2.gxe();
        this.MessageDelegator.aaa(crp2);
        crp2.ajp(!this.lyc.eiv());
        this.lxt.add(crp2);
        if (SFClanConquestConfig.enj()) {
            box box2 = new box(crp2, this.MessageDelegator);
            this.lye.put(crp2, box2);
        }
        this.lyc.aab(crp2);
    }

    private void aaa(eoj eoj2, crp crp2) {
        int n = crp2.aaa(eoj2);
        if (n != 1) {
            crp2.aaa(eoj2, n, this.lje.getGUID());
            return;
        }
        if (this.lje.getGUID().equals(eoj2.kpy())) {
            crp2.abx(eoj2.kpx(), eoj2.kpy());
            crp2.aaa(eoj2, n, this.lje.getGUID());
            return;
        }
        crp2.aaa(eoj2, 11, this.lje.getGUID());
    }

    private void aaa(flz flz2) {
        crp crp2 = (crp)this.lyf.remove(flz2.bsf());
        if (crp2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleDamageEventSummaryResponseMessage() : Damage event summary response received, but no dead siege-stone can be found matching the damaged object!!!");
            assert (false);
            return;
        }
        crp2.bhy(12);
        ckg ckg2 = (ckg)this.lxu.remove(crp2);
        if (ckg2 != null) {
            ckg2.gdv();
        }
        --this.lxs;
        this.lxt.remove(crp2);
        this.lyc.aaa(crp2, flz2);
        this.aaf(crp2);
        this.MessageDelegator.aoi(crp2.getGUID());
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof crp);
        crp crp2 = (crp)sFPhysicalObject;
        assert (this.lxt.contains(sFPhysicalObject));
        box box2 = (box)this.lye.get(crp2);
        if (box2 != null) {
            fly fly2 = (fly)this.MessageDelegator.aap(12549, this.GUID, crp2.getGUID());
            fly2.awu(true);
            box2.aaa(fly2);
            this.lyf.put(crp2.getGUID(), crp2);
        } else {
            crp2.bhy(12);
            ckg ckg2 = (ckg)this.lxu.remove(crp2);
            if (ckg2 != null) {
                ckg2.gdv();
            }
            --this.lxs;
            this.lxt.remove(crp2);
            this.lyc.aaa(crp2, null);
            this.aaf(crp2);
            this.MessageDelegator.aoi(crp2.getGUID());
        }
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        if (!(cgf2 instanceof crp)) {
            return false;
        }
        switch (sFMessageBase.kor()) {
            case 17409: {
                this.aaa((eoj)sFMessageBase, (crp)cgf2);
                return true;
            }
        }
        return false;
    }

    protected SFVector3 aag(crp crp2) {
        cjc cjc2 = crp2.gdz();
        if (cjc2 == null) {
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() : MeshObject == NULL");
            assert (false);
            return new SFVector3();
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() : AttachPointMap == null");
            assert (false);
            return new SFVector3();
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        if (afk2 == null) {
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() : AttachPoint == null");
            assert (false);
            return new SFVector3();
        }
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        sFVector3.z = 0.0f;
        sFVector3.x = 0.0f;
        return sFVector3;
    }

    @Override
    public String toString() {
        String string = "For Challenge = " + this.lyc.toString();
        return this.getClass().getSimpleName() + " :: " + string;
    }
}

