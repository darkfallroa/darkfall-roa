// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.audio.SFAudioModuleManager;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gui.SFGuiModuleManager;
import spenefett.input.SFInputModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class aay
extends aav {
    protected SFIOManager adr = null;
    protected SFInputModuleManager adv = null;
    protected SFGuiModuleManager adw;
    protected int adx;
    protected String ady;
    protected String adq;
    private int NodeID = -1;

    public aay() {
        SFDarkfallConfig.bpmh = 2;
        SFDarkfallConfig.bpkp = true;
        SFDarkfallConfig.bpll = true;
        adh = true;
        this.adx = 25;
        this.ady = "config_standalone";
        this.adq = "configuration_standalone.xml";
    }

    @Override
    public void aaa(int n, int n2, int n3, String string, SFGameTime sFGameTime) {
        hho hho2;
        super.initialize();
        this.NodeID = n;
        assert (this.NodeID > 0);
        this.aah("xml-files/config/" + string);
        this.aaz();
        this.aac(sFGameTime);
        this.aau();
        this.aav();
        this.aas();
        hhp.akxx = hho2 = new hho("xml-files/client/gui/language_mapping.xml");
        hho2.cwk(1);
        if (SFDarkfallConfig.bpye) {
            this.adw.initialize();
        }
        System.gc();
    }

    protected void aaz() {
        int n = 7000;
        int n2 = 1024;
        int n3 = 3;
        net.boqm = 1024;
        ngb.sbn().dwz(n3);
        if (SFDarkfallConfig.bpla) {
            net.ajr(n2, n3);
        } else if (SFDarkfallConfig.bpkz) {
            net.ajr(n, n3);
        }
        if (SFDarkfallConfig.bplc) {
            SFDarkfallConfig.bpb(true);
        }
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
            SFAudioModuleManager sFAudioModuleManager = new SFAudioModuleManager();
        }
        if (SFDarkfallConfig.bpye) {
            this.adw = new SFGuiModuleManager();
            this.adv = new SFInputModuleManager();
        }
    }

    @Override
    public void aad(SFGameTime sFGameTime) {
        this.adi.aaa(max.bizf, sFGameTime);
        if (SFDarkfallConfig.bpye) {
            this.adi.aaa(max.bizj, sFGameTime);
            this.adi.aaa(max.bizg, sFGameTime);
        }
        this.adi.aaa(max.bize, sFGameTime);
        if (SFDarkfallConfig.bpkx) {
            this.adi.aaa(max.bizi, sFGameTime);
        }
    }
}

