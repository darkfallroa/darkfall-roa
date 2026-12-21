// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.audio.SFAudioModuleManager;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gui.SFGuiModuleManager;
import spenefett.input.SFInputModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFGameTime;

public class esn
extends lmn {
    protected SFIOManager fzY = null;
    protected SFInputModuleManager fzZ = null;
    protected SFGuiModuleManager fAa;
    protected int fAb;
    protected String fAc;
    protected String fAd;
    private int NodeID = -1;

    public esn() {
        hip.ieO = 2;
        hip.idW = true;
        hip.ies = true;
        aN = true;
        this.fAb = 25;
        this.fAc = "config_standalone";
        this.fAd = "configuration_standalone.xml";
    }

    @Override
    public void a(int n2, int n3, int n4, String string, SFGameTime sFGameTime) {
        awr awr2;
        super.initialize();
        this.NodeID = n2;
        assert (this.NodeID > 0);
        this.a("xml-files/config/" + string);
        this.aHZ();
        this.c(sFGameTime);
        this.t();
        this.u();
        this.r();
        cux.eaA = awr2 = new awr("xml-files/client/gui/language_mapping.xml");
        awr2.go(1);
        if (hip.ikb) {
            this.fAa.initialize();
        }
        System.gc();
    }

    protected void aHZ() {
        int n2 = 7000;
        int n3 = 1024;
        int n4 = 3;
        bvd.cSg = 1024;
        lp.hR().setNodeID(n4);
        if (hip.ieh) {
            bvd.V(n3, n4);
        } else if (hip.ieg) {
            bvd.V(n2, n4);
        }
        if (hip.iej) {
            hip.lh(true);
        }
    }

    @Override
    protected void r() {
        if (this.fzY != null) {
            this.fzY.fQ("xml-files/worlddata/" + hip.ieP);
        }
    }

    @Override
    public void c(SFGameTime sFGameTime) {
        this.aQ = new SFObjectLogicModuleManager(this.bTW());
        this.aQ.setStartTime(sFGameTime);
        this.fzY = new SFIOManager();
        if (hip.iee) {
            SFAudioModuleManager sFAudioModuleManager = new SFAudioModuleManager();
        }
        if (hip.ikb) {
            this.fAa = new SFGuiModuleManager();
            this.fzZ = new SFInputModuleManager();
        }
    }

    @Override
    public void d(SFGameTime sFGameTime) {
        this.aO.a(jtq.jQt, sFGameTime);
        if (hip.ikb) {
            this.aO.a(jtq.jQx, sFGameTime);
            this.aO.a(jtq.jQu, sFGameTime);
        }
        this.aO.a(jtq.jQs, sFGameTime);
        if (hip.iee) {
            this.aO.a(jtq.jQw, sFGameTime);
        }
    }
}

