// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ntv
extends cgf
implements cgj {
    private nuf bvrm = null;
    private Random bvrn = new Random();
    private nua bvro = null;
    private double bvrp = -1.0;
    private boolean bvrq = false;
    private float svb = 200.0f;
    private float sok = 0.1f;
    private int bvrr = 0;
    private int akbm = 0;
    private List bvrs = new ArrayList();

    public void bqj(boolean bl) {
        this.bvrq = bl;
    }

    public void azr(float f) {
        this.sok = f;
    }

    public void ebd(int n) {
        this.bvrr = n;
    }

    public void ebe(int n) {
        this.akbm = n;
    }

    public void azs(float f) {
        this.svb = f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n;
        if (sFGameTime.TotalTime < this.bvrp) {
            return;
        }
        float f = (float)(sFGameTime.TotalTime - this.bvrp);
        if (f < this.sok) {
            return;
        }
        this.bvrp = sFGameTime.TotalTime;
        if (this.bvro == null) {
            return;
        }
        if (this.bvrs.size() == 0) {
            return;
        }
        assert (this.bvrs.size() == this.bvro.sxj());
        if (!this.sxd()) {
            return;
        }
        for (n = 0; n < this.bvrs.size(); ++n) {
            SFVector3 sFVector3 = new SFVector3();
            this.bvro.aab(n, f, sFVector3);
            ((ntw)this.bvrs.get(n)).aku(sFVector3);
        }
        ((ntw)this.bvrs.get(0)).ebh(this.akbm);
        n = (int)(f * (float)this.bvrr);
        if (n > this.bvrr) {
            n = this.bvrr;
        }
        for (int i = 0; i < n; ++i) {
            int n2 = Math.abs(this.bvrn.nextInt()) % this.bvrs.size();
            ((ntw)this.bvrs.get(n2)).sxf();
        }
    }

    @Override
    public void initialize() {
        String string = SFDarkfallConfig.bprh + "system/heightmap.txt";
        String string2 = "testing/distributor/asdf.txt";
        this.bvrm = new nuf(string, string2);
        this.bvro = new nua(this.bvrm);
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.sxe();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    public void azt(float f) {
        if (this.bvro == null) {
            return;
        }
        this.bvro.azt(f);
    }

    public void azu(float f) {
        if (this.bvro == null) {
            return;
        }
        this.bvro.azv(f);
    }

    public boolean ebf(int n) {
        nhv.aav(3, "SFEngineDistributorTesterManager", "setNumSimulatedObjects(" + n + ") CurrentNumObjects(" + this.bvrs.size() + ")");
        if (!this.sxd()) {
            nhv.aav(5, "SFEngineDistributorTesterManager", "Cant change the number of objects since all the objects havent been created yet!");
            return false;
        }
        this.sxe();
        this.ebg(n);
        return true;
    }

    private boolean sxd() {
        for (int i = 0; i < this.bvrs.size(); ++i) {
            ntw ntw2 = (ntw)this.bvrs.get(i);
            if (ntw2.fya()) continue;
            return false;
        }
        return true;
    }

    private void sxe() {
        for (ntw ntw2 : this.bvrs) {
            ntw2.shutdown();
            this.MessageDelegator.aoi(ntw2.getGUID());
        }
        this.bvrs.clear();
    }

    private void ebg(int n) {
        this.bvro.ebi(n);
        for (int i = 0; i < n; ++i) {
            SFVector3 sFVector3 = new SFVector3();
            this.bvro.aab(i, 0.0f, sFVector3);
            ntw ntw2 = new ntw(sFVector3, this.bvrq, this.svb);
            ntw2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(ntw2);
            this.bvrs.add(ntw2);
        }
    }
}

