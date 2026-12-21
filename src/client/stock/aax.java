// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.translations.SFLocale;

public class aax
extends aar
implements abh {
    protected SFIOManager adr = null;

    public aax() {
        adh = false;
        nhv.sgx().aaa(nsf.sum());
        nhv.brk("Current version: REFORGED-1.1.4.Final");
    }

    @Override
    public void aaa(int n, int n2, int n3, String string, SFGameTime sFGameTime) {
        SFGameTime sFGameTime2 = sFGameTime;
        int n4 = n;
        net.boqm = n;
        SFDarkfallConfig.bpmh = n3;
        if (SFDarkfallConfig.sai() || SFDarkfallConfig.sae()) {
            SFDarkfallConfig.bpil = true;
        }
        SFDarkfallConfig.bprg = "./dfdata/";
        SFDarkfallConfig.bprh = "./dfdata/";
        ngb.sbn().dwz(n4);
        net.dwo(n4);
        SFDarkfallConfig.bpkp = true;
        this.aah(string);
        net.eoz(n4);
        this.aac(sFGameTime2);
        this.aau();
        this.aav();
        this.aas();
        this.aad(sFGameTime2);
        Object object = new hho("xml-files/client/gui/language_mapping.xml");
        hhp.akxx = object;
        ((hho)object).cwk(1);
        ntu.aaa(SFLocale.getCurrent());
        object = nsf.sum();
    }

    @Override
    public boolean aaa(SFGameTime sFGameTime) {
        aax.aax();
        this.aad(sFGameTime);
        return true;
    }

    @Override
    protected void aas() {
        this.adr.qlz();
    }

    @Override
    public void aad(SFGameTime sFGameTime) {
        this.adi.aaa(max.bizf, sFGameTime);
        this.adi.aaa(max.bize, sFGameTime);
    }

    @Override
    public void aac(SFGameTime sFGameTime) {
        this.adk = new SFObjectLogicModuleManager(this);
        this.adk.aaf(sFGameTime);
        this.adr = new SFIOManager();
    }

    @Override
    public void abb() {
        assert (false);
    }
}

