// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFGameTime;

public class jxo
extends ag
implements isd {
    protected SFIOManager fzY = null;

    public jxo() {
        aN = false;
        dkh.aqz().a(cze.ams());
    }

    @Override
    public void a(int n2, int n3, int n4, String string, SFGameTime sFGameTime) {
        SFGameTime sFGameTime2 = sFGameTime;
        int n5 = n2;
        bvd.cSg = n2;
        hip.ieO = n4;
        if (hip.bqB() || hip.bqx()) {
            hip.icV = true;
        }
        hip.igS = "./dfdata/";
        hip.igT = "./dfdata/";
        lp.hR().setNodeID(n5);
        bvd.jI(n5);
        hip.idW = true;
        this.a(string);
        this.c(sFGameTime2);
        this.t();
        this.u();
        this.r();
        this.d(sFGameTime2);
        Object object = new awr("xml-files/client/gui/language_mapping.xml");
        cux.eaA = object;
        ((awr)object).go(1);
        object = cze.ams();
    }

    @Override
    public boolean a(SFGameTime sFGameTime) {
        this.d(sFGameTime);
        return true;
    }

    @Override
    protected void r() {
        this.fzY.cch();
    }

    @Override
    public void d(SFGameTime sFGameTime) {
        this.aO.a(jtq.jQt, sFGameTime);
        this.aO.a(jtq.jQs, sFGameTime);
    }

    @Override
    public void c(SFGameTime sFGameTime) {
        this.aQ = new SFObjectLogicModuleManager(this);
        this.aQ.setStartTime(sFGameTime);
        this.fzY = new SFIOManager();
    }

    @Override
    public void aLX() {
        assert (false);
    }
}

