// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bvb
extends cgf
implements cgj {
    private int ndt = 0;
    private boolean ndu = false;
    private Map ndv = ner.rzk();
    private Map ndw = ner.rzk();
    private Map ndx = ner.rzk();

    SFGUID aaa(int n, bvh bvh2) {
        bvd bvd2 = new bvd(this);
        bvd2.GUID = this.MessageDelegator.kbu();
        bvd2.nec = bvh2;
        bvd2.ned = n;
        bvd2.nee = 0;
        bvd2.nef = 0;
        this.ndx.put(bvd2.GUID, bvd2);
        return bvd2.GUID;
    }

    boolean aat(SFGUID sFGUID, boolean bl) {
        bvd bvd2 = (bvd)this.ndx.remove(sFGUID);
        if (bvd2 == null) {
            return false;
        }
        if (bl) {
            bvd2.nec.fac();
        }
        this.MessageDelegator.bel(bvd2.GUID);
        return true;
    }

    SFGUID aaa(bve bve2, float f, float f2, float f3, float f4) {
        bvc bvc2 = new bvc(this);
        bvc2.GUID = this.MessageDelegator.kbu();
        bvc2.nea = bve2;
        mmj mmj2 = (mmj)this.MessageDelegator.aae(532);
        mmj2.bmgb = true;
        mmj2.blu(this.GUID);
        mmj2.bjk(true);
        mmj2.ayg(true);
        mmj2.bni(true);
        mmj2.bll(SFGUID.DUMMY_GUID);
        mmj2.OuterRadius = f4;
        mmj2.bmgz = new SFVector3(f, f2, f3);
        this.MessageDelegator.aaa(mmj2);
        bvc2.ndz = mmj2;
        this.ndv.put(bvc2.GUID, bvc2);
        return bvc2.GUID;
    }

    void aau(SFGUID sFGUID, boolean bl) {
        bvc bvc2 = (bvc)this.ndv.get(sFGUID);
        if (bvc2.ndz != null) {
            bvc2.ScheduledForRemoval = true;
        } else {
            this.apj(bvc2.GUID);
        }
        if (bl) {
            bvc2.nea.ezz();
        }
    }

    void apj(SFGUID sFGUID) {
        bvc bvc2 = (bvc)this.ndv.remove(sFGUID);
        assert (bvc2.dhk != null);
        assert (bvc2.ndz == null);
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.blu(this.GUID);
        mmm2.bjk(false);
        mmm2.bll(bvc2.dhk);
        this.MessageDelegator.aaa(mmm2);
        this.MessageDelegator.bel(sFGUID);
        this.ndw.remove(bvc2.dhk);
    }

    public void aaa(mtm mtm2) {
        for (bvc bvc2 : this.ndv.values()) {
            if (bvc2.ndz == null || !bvc2.ndz.getGUID().equals(mtm2.agm)) continue;
            bvc2.ndz = null;
            if (mtm2.kph() != 0) {
                bvc2.dhk = SFGUID.RESERVED_GUID;
            } else {
                bvc2.dhk = mtm2.gau();
                this.ndw.put(bvc2.dhk, bvc2);
            }
            return;
        }
    }

    public void aaa(msr msr2) {
        bvc bvc2 = (bvc)this.ndw.get(msr2.ple);
        if (bvc2 == null) {
            return;
        }
        boolean bl = false;
        if (msr2.bnen != null && msr2.bnen.length != 0) {
            for (SFGUID sFGUID : msr2.bnen) {
                if (!bvc2.neb.remove(sFGUID)) continue;
                bl = true;
            }
        }
        if (msr2.bnek != null && msr2.bnek.length != 0) {
            int n = msr2.bnek.length;
            for (int i = 0; i < n; ++i) {
                SFGUID sFGUID;
                int n2 = msr2.bnel[i];
                if (!SFResourceConstants.buq(n2) || bvc2.neb.contains(sFGUID = msr2.bnek[i])) continue;
                bvc2.neb.add(sFGUID);
                bl = true;
            }
        }
        if (bl) {
            bvc2.nea.ayi(bvc2.neb.size());
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 530: {
                this.aaa((msr)sFResponseBase);
                break;
            }
            case 531: {
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    void aaa(gwp gwp2) {
        this.ndu = false;
        for (bvd bvd2 : this.ndx.values()) {
            if (bvd2.nee + bvd2.ned > this.ndt) continue;
            bvd2.nee = this.ndt;
            bvd2.nef = gwp2.kym;
            bvd2.nec.ayj(bvd2.nef);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11086: {
                this.aaa((gwp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ndx.isEmpty()) {
            return;
        }
        if (this.ndu) {
            return;
        }
        if (sFGameTime.TotalTime - (double)this.ndt >= 1.0) {
            this.ndt = (int)sFGameTime.TotalTime;
            gwo gwo2 = (gwo)this.MessageDelegator.aap(11085, this.getGUID(), net.aagg);
            this.MessageDelegator.abg(gwo2);
            this.ndu = true;
        }
    }
}

