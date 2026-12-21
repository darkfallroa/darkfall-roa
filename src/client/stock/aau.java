// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.SFMainClient;
import spenefett.audio.SFAudioModuleManager;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gui.SFGuiModuleManager;
import spenefett.input.SFInputModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.translations.SFLocale;

public class aau
extends aav {
    protected SFIOManager adr = null;
    protected SFInputModuleManager adv = null;
    protected SFGuiModuleManager adw;
    protected int adx;
    protected String ady;
    protected String adq;
    protected String adz;
    private int NodeID = -1;
    private int adp = -1;

    public aau() {
        nhv.dxo(SFMainClient.cfx(System.getProperty("df.loglevel", "info")));
        SFDarkfallConfig.bpil = true;
        SFDarkfallConfig.bpmh = 1;
        SFDarkfallConfig.bpkp = true;
        SFDarkfallConfig.bpll = false;
        adh = true;
        this.adx = 27;
        this.ady = "config_client";
        this.adq = "configuration_client.xml";
        this.adz = "Darkfall Client";
    }

    @Override
    public void aaa(int n, int n2, int n3, String string, SFGameTime sFGameTime) {
        hho hho2;
        super.initialize();
        net.boqm = n;
        this.NodeID = n;
        this.adp = n2;
        assert (this.NodeID > 0);
        this.aah("xml-files/config/" + string);
        this.aaz();
        SFDarkfallConfig.aat = SFDarkfallConfig.aom.getObjectSpaceGUID() == 0;
        this.aac(sFGameTime);
        this.aau();
        this.aav();
        this.aas();
        hhp.akxx = hho2 = new hho("xml-files/client/gui/language_mapping.xml");
        hho2.cwk(1);
        ntu.aaa(SFLocale.getCurrent());
        smr.yri();
        if (SFDarkfallConfig.bpye) {
            this.adw.initialize();
        }
        System.gc();
    }

    protected void aaz() {
        ngb.sbn().dwz(this.NodeID);
        net.ajr(this.NodeID, this.adp);
        System.out.println("SFCentralControlUnitClient.initialize() SystemOSGUID=" + String.valueOf(net.bowd));
    }

    @Override
    protected void aas() {
        if (this.adr != null) {
            this.adr.bfl("xml-files/worlddata/" + SFDarkfallConfig.bpmi);
        }
    }

    @Override
    public void aac(SFGameTime sFGameTime) {
        this.adk = new SFObjectLogicModuleManager(this.abd());
        this.adk.aaf(sFGameTime);
        this.adr = new SFIOManager();
        if (SFDarkfallConfig.bpkx) {
            new SFAudioModuleManager();
        }
        if (SFDarkfallConfig.bpye) {
            this.adw = new SFGuiModuleManager();
            this.adv = new SFInputModuleManager();
        }
    }

    @Override
    public void aad(SFGameTime sFGameTime) {
        this.adi.aaa(max.bizf, sFGameTime);
        this.adi.aaa(max.bizj, sFGameTime);
        if (SFDarkfallConfig.bpye) {
            this.adi.aaa(max.bizg, sFGameTime);
        }
        this.adi.aaa(max.bize, sFGameTime);
        if (SFDarkfallConfig.bpkx) {
            this.adi.aaa(max.bizi, sFGameTime);
        }
    }
}

