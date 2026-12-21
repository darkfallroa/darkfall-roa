// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class aas
extends aar {
    private boolean ado = true;
    private int NodeID = 0;
    private int adp = 0;
    private String adq;
    private SFIOManager adr = null;
    private final abh ads = new aat(this);

    public aas() {
        SFDarkfallConfig.bpkp = true;
        this.adq = "configuration_ai.xml";
        nhv.sgx().aaa(nsf.sum());
    }

    @Override
    public boolean aaa(SFGameTime sFGameTime) {
        aas.aax();
        this.aad(sFGameTime);
        return this.isRunning();
    }

    public final abh aay() {
        return this.ads;
    }

    @Override
    public void aaa(int n, int n2, int n3, String string, SFGameTime sFGameTime) {
        hho hho2;
        net.boqm = n;
        this.NodeID = n;
        this.adp = n2;
        SFDarkfallConfig.bpmh = n3;
        this.adq = string;
        assert (this.NodeID > 0);
        assert (this.adq != null);
        SFDarkfallConfig.bprg = "./dfdata/";
        SFDarkfallConfig.bprh = "./dfdata/";
        nhv.aav(0, "SFCentralControlUnitServer", "initialize() Initializing server AI. NodeID=" + this.NodeID + ", ServerNodeID = " + this.adp + ". Initial gametime: " + String.valueOf(sFGameTime));
        this.aah(this.adq);
        this.aaz();
        this.aac(sFGameTime);
        this.aau();
        this.aav();
        this.aas();
        hhp.akxx = hho2 = new hho("xml-files/client/gui/language_mapping.xml");
        hho2.cwk(1);
    }

    @Override
    public void aat() {
        this.aad(null);
    }

    @Override
    public void aac(SFGameTime sFGameTime) {
        this.adk = new SFObjectLogicModuleManager(this.aay());
        this.adk.aaf(sFGameTime);
        this.adr = new SFIOManager();
    }

    @Override
    public void aad(SFGameTime sFGameTime) {
        this.adi.aaa(max.bizf, sFGameTime);
        this.adi.aaa(max.bize, sFGameTime);
    }

    @Override
    public boolean aab(SFGameTime sFGameTime) {
        return super.aab(sFGameTime);
    }

    protected final boolean isRunning() {
        return this.ado;
    }

    @Override
    protected void aas() {
        if (this.adr != null) {
            this.adr.bfl("xml-files/worlddata/" + SFDarkfallConfig.bpmi);
        } else {
            String string = "No IO Module!!";
            assert (false) : string;
            nhv.aav(0, this.getClass().getName(), "prepareToRun() : " + string);
        }
    }

    private void aaz() {
        ngb.sbn().dwz(this.NodeID);
        net.ajr(this.NodeID, this.adp);
        System.out.println("SFCentralControlUnitAI: setupNodes() SystemOSGUID=" + String.valueOf(net.bowd));
    }

    void aba() {
        this.ado = false;
    }
}

