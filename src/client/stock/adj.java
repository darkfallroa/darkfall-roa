// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorManager;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class adj
extends cgf
implements cgj {
    private SFGUID aob;
    private List aoc;
    private List aod;
    private List aoe = ner.rzj();
    private List aof = ner.rzj();
    private List aog = ner.rzj();
    private boolean aih = true;
    SFCharacterCreatorManager aoh;
    private boolean aoi;

    public adj(SFCharacterCreatorManager sFCharacterCreatorManager) {
        this.aoh = sFCharacterCreatorManager;
        assert (sFCharacterCreatorManager != null);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    private void aeg() {
        int n;
        int[] nArray = new int[this.aoe.size()];
        for (int i = 0; i < this.aoe.size(); ++i) {
            nArray[i] = (Integer)this.aoe.get(i);
        }
        int[] nArray2 = new int[this.aof.size()];
        for (int i = 0; i < this.aof.size(); ++i) {
            nArray2[i] = (Integer)this.aof.get(i);
        }
        float[] fArray = new float[this.aog.size()];
        for (n = 0; n < this.aog.size(); ++n) {
            fArray[n] = ((Float)this.aog.get(n)).floatValue();
        }
        n = this.aoc.indexOf(this.aoh.aez());
        int n2 = n - 1;
        if (n == 0) {
            n2 = n + 1;
        }
        if (n == -1) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupController() : Problem with keyponts");
            n = 1;
            n2 = 0;
        }
        this.aob = this.MessageDelegator.kbu();
        mgw mgw2 = (mgw)this.MessageDelegator.aae(2053);
        mgw2.dpa(117);
        mgw2.bgk(net.bbr);
        mgw2.blu(this.GUID);
        mgw2.aak(this.aob);
        mgw2.aai(this.aoc.toArray(new SFVector3[this.aoc.size()]));
        mgw2.aaa(this.aod.toArray(new nir[this.aod.size()]));
        mgw2.acu(nArray);
        mgw2.acv(nArray2);
        mgw2.aai(fArray);
        mgw2.dpb(n2);
        mgw2.dpc(n);
        this.MessageDelegator.aaa(mgw2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            this.aih = false;
            this.aeg();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 2307) {
            this.aaa((mqu)sFResponseBase);
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void aaa(mqu mqu2) {
        nhv.aav(0, this.getClass().getSimpleName(), "handlerAnimatedCameraControllerResponse() : Got it! ID = " + mqu2.rnw());
        if (this.aoi) {
            this.aoh.aey();
        }
    }

    public void aaa(SFVector3 sFVector3, nir nir2) {
        int n = this.aoc.indexOf(sFVector3);
        assert (n != -1);
        mgw mgw2 = (mgw)this.MessageDelegator.aae(2053);
        mgw2.dpa(64);
        mgw2.bgk(net.bbr);
        mgw2.blu(this.GUID);
        mgw2.aak(this.aob);
        mgw2.dpc(n);
        this.MessageDelegator.aaa(mgw2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        mgx mgx2 = (mgx)this.MessageDelegator.aae(2057);
        mgx2.dpd(2);
        mgx2.bgk(net.bbr);
        mgx2.blu(this.GUID);
        mgx2.aak(this.aob);
        this.MessageDelegator.aaa(mgx2);
    }

    public void aad(List list) {
        this.aoc = list;
    }

    public void aae(List list) {
        this.aod = list;
    }

    public void aak(SFGUID sFGUID) {
        this.aob = sFGUID;
    }

    public void aaf(List list) {
        this.aof = list;
    }

    public void aag(List list) {
        this.aog = list;
    }

    public void aah(List list) {
        this.aoe = list;
    }

    public boolean aeh() {
        return this.aoi;
    }

    public void aam(boolean bl) {
        this.aoi = bl;
    }
}

