// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFGameTime;

public class jru
extends ag {
    private boolean jOL = true;
    private int NodeID = 0;
    private int lf = 0;
    private String fAd;
    private SFIOManager fzY = null;
    private final isd jOM = new knk(this);

    public jru() {
        hip.idW = true;
        this.fAd = "configuration_ai.xml";
        dkh.aqz().a(cze.ams());
    }

    @Override
    public boolean a(SFGameTime sFGameTime) {
        this.d(sFGameTime);
        return this.isRunning();
    }

    public final isd bTW() {
        return this.jOM;
    }

    @Override
    public void a(int n2, int n3, int n4, String string, SFGameTime sFGameTime) {
        awr awr2;
        bvd.cSg = n2;
        this.NodeID = n2;
        this.lf = n3;
        hip.ieO = n4;
        this.fAd = string;
        assert (this.NodeID > 0);
        assert (this.fAd != null);
        hip.igS = "./dfdata/";
        hip.igT = "./dfdata/";
        dkh.c(0, "SFCentralControlUnitServer", "initialize() Initializing server AI. NodeID=" + this.NodeID + ", ServerNodeID = " + this.lf + ". Initial gametime: " + sFGameTime);
        this.a(this.fAd);
        this.aHZ();
        this.c(sFGameTime);
        this.t();
        this.u();
        this.r();
        cux.eaA = awr2 = new awr("xml-files/client/gui/language_mapping.xml");
        awr2.go(1);
    }

    @Override
    public void s() {
        this.d(null);
    }

    @Override
    public void c(SFGameTime sFGameTime) {
        this.aQ = new SFObjectLogicModuleManager(this.bTW());
        this.aQ.setStartTime(sFGameTime);
        this.fzY = new SFIOManager();
    }

    @Override
    public void d(SFGameTime sFGameTime) {
        this.aO.a(jtq.jQt, sFGameTime);
        this.aO.a(jtq.jQs, sFGameTime);
    }

    @Override
    public boolean b(SFGameTime sFGameTime) {
        return super.b(sFGameTime);
    }

    protected final boolean isRunning() {
        return this.jOL;
    }

    @Override
    protected void r() {
        if (this.fzY != null) {
            this.fzY.fQ("xml-files/worlddata/" + hip.ieP);
        } else {
            String string = "No IO Module!!";
            assert (false) : string;
            dkh.c(0, this.getClass().getName(), "prepareToRun() : " + string);
        }
    }

    private void aHZ() {
        lp.hR().setNodeID(this.NodeID);
        bvd.V(this.NodeID, this.lf);
        System.out.println("SFCentralControlUnitAI: setupNodes() SystemOSGUID=" + bvd.cUM);
    }

    private void bTX() {
        this.jOL = false;
    }

    static /* synthetic */ void a(jru jru2) {
        jru2.bTX();
    }
}

