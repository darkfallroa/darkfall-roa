// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class klh
extends kay {
    SFGuiDarkfall amkp;
    kdw aqet;
    static final kuw ayzw = new kuw(nfb.bqla);
    static final kuw ayzx = new kuw(nfb.bqlb);
    private static final kuw ayzy = new kuw(nfb.bqlc);
    private kvo aoyk;
    private ldc ayzz;
    private ldc azaa;
    private lfp ayzk;
    private List azab;
    private List azac;
    SFSize asmi = new SFSize(640, 480);
    final ndk azad = new kli(this);
    private final ndk azae = new klj(this);
    private final ndk azaf = new klk(this);

    public klh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(320, 240));
        this.amkp = sFGuiDarkfall;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, this.asmi, sFGuiDarkfall.awtk.awmg);
        this.aal(kvo2);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(30, 10), new SFSize(200, 22), sFGuiDarkfall.awzf, nfb.brsx.fjh());
        this.aal(sFComponentText);
        Map map2 = this.amkp.mfz().aohe.oom();
        this.azab = this.amkp.mfz().aohe.ook();
        int n = this.amkp.mfz().aohe.awd();
        int n2 = this.amkp.mfz().aohe.awq();
        int n3 = 0;
        int n4 = 0;
        this.ayzz = new ldc(sFGuiDarkfall, null, new SFPoint(30, 40), new SFSize(200, 22), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, this.azae);
        this.aal(this.ayzz);
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(30, 110), new SFSize(200, 22), sFGuiDarkfall.awzf, nfb.brsy.fjh());
        this.aal(sFComponentText2);
        this.azac = this.amkp.mfz().aohe.ool();
        this.azaa = new ldc(sFGuiDarkfall, null, new SFPoint(30, 140), new SFSize(200, 22), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, this.azaf);
        ArrayList arrayList = new ArrayList(map2.values());
        Collections.sort(arrayList, new kll(this));
        block4: for (adg adg2 : arrayList) {
            switch (adg2.amv) {
                case PREFIX: {
                    if (adg2.Name.toLowerCase().equals("saint") && this.amkp.mfz().aofz.oce() != 1000 || adg2.Name.toLowerCase().equals("villain") && this.amkp.mfz().aofz.oce() != -1000) continue block4;
                    this.ayzz.bbll.bef(adg2.Name);
                    if (adg2.ID != n) continue block4;
                    n3 = this.ayzz.bbll.bee(adg2.Name);
                    continue block4;
                }
                case SUFFIX: {
                    this.azaa.bbll.bef(adg2.Name);
                    if (adg2.ID != n2) continue block4;
                    n4 = this.azaa.bbll.bee(adg2.Name);
                    continue block4;
                }
            }
            axfu.bro("Invalid title type!");
        }
        if (this.azab.size() > 0) {
            this.ayzz.bbks.dem(n3);
        }
        if (this.azac.size() > 0) {
            this.azaa.bbks.dem(n4);
        }
        this.aal(this.azaa);
        this.ayzk = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(30, 180), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqlf.fjh());
        this.ayzk.pti().aaa(true, new klm(this));
        this.aal(this.ayzk);
        this.amkp.mfz().aohe.ooj();
    }

    void pja() {
        String string = this.ayzz.bbll.diy(this.ayzz.bbks.pca()).toLowerCase();
        this.amkp.mfz().aohe.aav(string, 0);
        String string2 = this.azaa.bbll.diy(this.azaa.bbks.pca()).toLowerCase();
        this.amkp.mfz().aohe.aav(string2, 1);
    }
}

