// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class jqk {
    private final SFGuiManagerDarkfall avnc;
    int drc = 0;
    int drd = 0;
    Map avnd = ner.rzk();
    private final njj avne;
    private kdw arhk;
    private final ndf avnf = new jql(this);

    public jqk(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.avnc = sFGuiManagerDarkfall;
        this.avne = njj2;
        this.initialize();
    }

    public void dispose() {
        this.bal(false);
    }

    public void ooj() {
        this.avne.btqb.aah(esu.aab(this.avnc.bcar.btqa, net.dgh, 1));
    }

    public void aav(String string, int n) {
        if (n == 0) {
            this.avne.btqb.aah(esw.aaa(this.avnc.bcar.btqa, net.dgh, 32, string));
        }
        if (n == 1) {
            this.avne.btqb.aah(esw.aaa(this.avnc.bcar.btqa, net.dgh, 64, string));
        }
    }

    public List ook() {
        ArrayList arrayList = ner.rzj();
        for (adg adg2 : this.avnd.values()) {
            if (!adg2.amv.equals((Object)SFDarkfallConstants$TitleType.PREFIX)) continue;
            arrayList.add(adg2.Name);
        }
        return arrayList;
    }

    public List ool() {
        ArrayList arrayList = ner.rzj();
        for (adg adg2 : this.avnd.values()) {
            if (!adg2.amv.equals((Object)SFDarkfallConstants$TitleType.SUFFIX)) continue;
            arrayList.add(adg2.Name);
        }
        return arrayList;
    }

    public Map oom() {
        return this.avnd;
    }

    public int awd() {
        return this.drc;
    }

    public int awq() {
        return this.drd;
    }

    private void initialize() {
        this.bal(true);
        this.ooj();
    }

    private void bal(boolean bl) {
        this.avne.btpz.aab(bl, esv.class, this.avnf);
    }
}

