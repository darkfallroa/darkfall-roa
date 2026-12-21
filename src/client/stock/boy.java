// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class boy
extends cgf
implements cgi,
cqp {
    private final bok lxr;
    private int lxs = 0;
    private Set lxt = ner.rzl();
    private Map lxu = ner.rzk();
    private static final int lxv = 1;
    private static final int lxw = 2;
    private static final float lxx = 10.0f;

    public boy(bok bok2) {
        this.lxr = bok2;
    }

    public void aiw(boolean bl) {
        for (crp crp2 : this.lxt) {
            boolean bl2 = !bl;
            crp2.ajp(bl2);
        }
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

    public boolean abb(SFGUID sFGUID, int n) {
        for (crp crp2 : this.lxt) {
            if (!crp2.awe(sFGUID)) continue;
            crp2.abt(sFGUID, 9);
            return true;
        }
        return false;
    }

    public void ekl() {
        if (!this.lxu.isEmpty()) {
            for (Object object : this.lxu.values()) {
                if (((ckg)object).gdx()) continue;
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
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17412: {
                this.aac((eor)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.lxu.isEmpty()) {
            boolean bl = true;
            for (ckg ckg2 : this.lxu.values()) {
                ckg2.doTick(sFGameTime);
                if (ckg2.gdx()) continue;
                bl = false;
            }
            if (bl) {
                this.lxu.clear();
            }
        }
    }

    public void aah(int n, SFVector3 sFVector3) {
        float f = (float)(Math.PI * 2 * Math.random());
        ++this.lxs;
        String string = this.lxr.lpx.awc() + " " + njw.dyh(this.lxs);
        eoq eoq2 = (eoq)this.MessageDelegator.aap(17411, this.getGUID(), net.bpaa);
        eoq2.ResourceType = n;
        eoq2.blt(1);
        eoq2.gao = string;
        eoq2.Position = sFVector3;
        eoq2.Rotation = new nir(new SFVector3(0.0f, f, 0.0f));
        eoq2.afsg = true;
        eoq2.bgf(this.getGUID());
        this.MessageDelegator.abd(eoq2);
    }

    public void aaa(int n, SFVector3 sFVector3, String string) {
        float f = (float)(Math.PI * 2 * Math.random());
        ++this.lxs;
        eoq eoq2 = (eoq)this.MessageDelegator.aap(17411, this.getGUID(), net.bpaa);
        eoq2.ResourceType = n;
        eoq2.blt(2);
        eoq2.gao = string;
        eoq2.Position = sFVector3;
        eoq2.Rotation = new nir(new SFVector3(0.0f, f, 0.0f));
        eoq2.afsg = true;
        eoq2.bgf(this.getGUID());
        this.MessageDelegator.abd(eoq2);
    }

    private void aaa(eor eor2) {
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
        if (!this.lxr.ejz()) {
            this.aaf(crp2);
            return;
        }
        crp2.aaa(this);
        crp2.aaa(this);
        crp2.awl(this.lxr.lpx.getGUID());
        crp2.aoi(this.lxr.lpx.awc());
        crp2.gxe();
        SFVector3 sFVector3 = this.aag(crp2);
        SFVector3 sFVector32 = crp2.gdz().gav();
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector32.subtract(sFVector3);
        crp2.gdz().ado(sFVector32);
        this.MessageDelegator.aaa(crp2);
        crp2.ajp(true);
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
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 10.0f;
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
        this.lxr.aaa(crp2);
    }

    private void aab(eor eor2) {
        assert (eor2.kqi() != null);
        assert (eor2.kqi() instanceof crp);
        crp crp2 = (crp)eor2.kqi();
        crp2.aaa(this);
        crp2.aaa(this);
        crp2.awl(this.lxr.lpx.getGUID());
        crp2.aoi(this.lxr.lpx.awc());
        crp2.gxe();
        this.MessageDelegator.aaa(crp2);
        crp2.ajp(true);
        this.lxt.add(crp2);
        this.lxr.aab(crp2);
    }

    private void aac(eor eor2) {
        if (eor2.hqo() == 1) {
            this.aaa(eor2);
        } else if (eor2.hqo() == 2) {
            this.aab(eor2);
        } else {
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "handleBindStoneCreateResponseMessage() ");
        }
    }

    private void aaf(crp crp2) {
        assert (crp2 != null);
        epe epe2 = (epe)this.MessageDelegator.aap(17414, this.getGUID(), net.bpaa);
        epe2.avp(true);
        epe2.alr(crp2.getGUID());
        this.MessageDelegator.abd(epe2);
    }

    public int eqh() {
        return this.lxs;
    }

    public final Set eqi() {
        return this.lxt;
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof crp);
        crp crp2 = (crp)sFPhysicalObject;
        assert (this.lxt.contains(sFPhysicalObject));
        --this.lxs;
        crp2.bhy(12);
        ckg ckg2 = (ckg)this.lxu.remove(crp2);
        if (ckg2 != null && !ckg2.gdx()) {
            ckg2.gdv();
        }
        this.lxt.remove(crp2);
        this.lxr.aae(crp2);
        this.aaf(crp2);
        this.MessageDelegator.aoi(crp2.getGUID());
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
        switch (sFMessageBase.kor()) {
            case 17409: {
                assert (cgf2 instanceof crp);
                if (!(cgf2 instanceof crp)) {
                    return false;
                }
                this.aaa((eoj)sFMessageBase, (crp)cgf2);
                return true;
            }
        }
        return false;
    }

    private void aaa(eoj eoj2, crp crp2) {
        int n = -1;
        n = crp2.aaa(eoj2);
        if (n != 1) {
            crp2.aaa(eoj2, n, this.lxr.lpx.getGUID());
            return;
        }
        if (this.lxr.lpx.getGUID().equals(eoj2.kpy())) {
            crp2.abx(eoj2.kpx(), eoj2.kpy());
            crp2.aaa(eoj2, n, this.lxr.lpx.getGUID());
            return;
        }
        crp2.aaa(eoj2, 11, this.lxr.lpx.getGUID());
    }

    public crp aab(SFGUID sFGUID, SFGUID sFGUID2, String string) {
        for (crp crp2 : this.lxt) {
            if (crp2.bvv() == null || !crp2.bvv().toLowerCase().equals(string.toLowerCase())) continue;
            crp2.abx(sFGUID, sFGUID2);
            return crp2;
        }
        return null;
    }

    protected SFVector3 aag(crp crp2) {
        SFVector3 sFVector3 = null;
        cjc cjc2 = crp2.gdz();
        if (cjc2 == null) {
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() MO == NULL");
            sFVector3 = new SFVector3();
            return sFVector3;
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            assert (false);
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() AttMap == null");
            sFVector3 = new SFVector3();
            return sFVector3;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        if (afk2 == null) {
            assert (false);
            nhv.aav(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() SpawnPoint == null");
            sFVector3 = new SFVector3();
            return sFVector3;
        }
        sFVector3 = new SFVector3(afk2.amy());
        sFVector3.z = 0.0f;
        sFVector3.x = 0.0f;
        return sFVector3;
    }
}

