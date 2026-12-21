// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class hmt
extends esw
implements lct {
    private fju ipB = null;
    private Random ipC = new Random();
    private hqa ipD = null;
    private double ipE = -1.0;
    private boolean ipF = false;
    private float emK = 200.0f;
    private float emH = 0.1f;
    private int ipG = 0;
    private int emL = 0;
    private List ipH = new ArrayList();

    public void lp(boolean bl2) {
        this.ipF = bl2;
    }

    public void hf(float f2) {
        this.emH = f2;
    }

    public void zL(int n2) {
        this.ipG = n2;
    }

    public void zM(int n2) {
        this.emL = n2;
    }

    public void hg(float f2) {
        this.emK = f2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n2;
        if (sFGameTime.TotalTime < this.ipE) {
            return;
        }
        float f2 = (float)(sFGameTime.TotalTime - this.ipE);
        if (f2 < this.emH) {
            return;
        }
        this.ipE = sFGameTime.TotalTime;
        if (this.ipD == null) {
            return;
        }
        if (this.ipH.size() == 0) {
            return;
        }
        assert (this.ipH.size() == this.ipD.bud());
        if (!this.bsA()) {
            return;
        }
        for (n2 = 0; n2 < this.ipH.size(); ++n2) {
            SFVector3 sFVector3 = new SFVector3();
            this.ipD.b(n2, f2, sFVector3);
            ((jvv)this.ipH.get(n2)).cH(sFVector3);
        }
        ((jvv)this.ipH.get(0)).FU(this.emL);
        n2 = (int)(f2 * (float)this.ipG);
        if (n2 > this.ipG) {
            n2 = this.ipG;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = Math.abs(this.ipC.nextInt()) % this.ipH.size();
            ((jvv)this.ipH.get(n3)).bVh();
        }
    }

    @Override
    public void initialize() {
        String string = hip.igT + "system/heightmap.txt";
        String string2 = "testing/distributor/asdf.txt";
        this.ipB = new fju(string, string2);
        this.ipD = new hqa(this.ipB);
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bsB();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    public void hh(float f2) {
        if (this.ipD == null) {
            return;
        }
        this.ipD.hh(f2);
    }

    public void hi(float f2) {
        if (this.ipD == null) {
            return;
        }
        this.ipD.jw(f2);
    }

    public boolean zN(int n2) {
        dkh.c(3, "SFEngineDistributorTesterManager", "setNumSimulatedObjects(" + n2 + ") CurrentNumObjects(" + this.ipH.size() + ")");
        if (!this.bsA()) {
            dkh.c(5, "SFEngineDistributorTesterManager", "Cant change the number of objects since all the objects havent been created yet!");
            return false;
        }
        this.bsB();
        this.zO(n2);
        return true;
    }

    private boolean bsA() {
        for (int i2 = 0; i2 < this.ipH.size(); ++i2) {
            jvv jvv2 = (jvv)this.ipH.get(i2);
            if (jvv2.bVg()) continue;
            return false;
        }
        return true;
    }

    private void bsB() {
        for (jvv jvv2 : this.ipH) {
            jvv2.shutdown();
            this.MessageDelegator.bv(jvv2.getGUID());
        }
        this.ipH.clear();
    }

    private void zO(int n2) {
        this.ipD.Ad(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            SFVector3 sFVector3 = new SFVector3();
            this.ipD.b(i2, 0.0f, sFVector3);
            jvv jvv2 = new jvv(sFVector3, this.ipF, this.emK);
            jvv2.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(jvv2);
            this.ipH.add(jvv2);
        }
    }
}

