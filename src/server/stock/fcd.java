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

public class fcd
extends lmn {
    protected SFIOManager fzY = null;
    protected SFInputModuleManager fzZ = null;
    protected SFGuiModuleManager fAa;
    protected int fAb;
    protected String fAc;
    protected String fAd;
    protected String fVP;
    private int NodeID = -1;
    private int lf = -1;

    public fcd() {
        hip.icV = true;
        hip.ieO = 1;
        hip.idW = true;
        hip.ies = false;
        aN = true;
        this.fAb = 27;
        this.fAc = "config_client";
        this.fAd = "configuration_client.xml";
        this.fVP = "Darkfall Client";
    }

    @Override
    public void a(int n2, int n3, int n4, String string, SFGameTime sFGameTime) {
        awr awr2;
        super.initialize();
        bvd.cSg = n2;
        this.NodeID = n2;
        this.lf = n3;
        assert (this.NodeID > 0);
        this.a("xml-files/config/" + string);
        this.aHZ();
        hip.fHv = hip.gQ.getObjectSpaceGUID() == 0;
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
        lp.hR().setNodeID(this.NodeID);
        bvd.V(this.NodeID, this.lf);
        System.out.println("SFCentralControlUnitClient.initialize() SystemOSGUID=" + bvd.cUM);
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
            new SFAudioModuleManager();
        }
        if (hip.ikb) {
            this.fAa = new SFGuiModuleManager();
            this.fzZ = new SFInputModuleManager();
        }
    }

    @Override
    public void d(SFGameTime sFGameTime) {
        this.aO.a(jtq.jQt, sFGameTime);
        this.aO.a(jtq.jQx, sFGameTime);
        if (hip.ikb) {
            this.aO.a(jtq.jQu, sFGameTime);
        }
        this.aO.a(jtq.jQs, sFGameTime);
        if (hip.iee) {
            this.aO.a(jtq.jQw, sFGameTime);
        }
    }
}

