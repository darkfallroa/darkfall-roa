// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class clc {
    public final clg pxp;
    public final String pxq;
    public SFGuiDarkfall pxr;
    public jvu pxs;
    ixm pxt;
    private Map fwf = ner.rzt();
    private final ndk pxu = new cld(this);

    public clc(clg clg2, String string) {
        this.pxp = clg2;
        this.pxq = string;
    }

    public hus gii() {
        SFPoint sFPoint = new SFPoint(200, 100);
        hus hus2 = new hus(this.pxr, this.pxq, sFPoint, new SFSize(400, 585), this.pxr.anoz, new hvc(new nmc(this.pxq + " item list")), new kec(this.pxu), new hvd(true), new hva(this.pxs.org()));
        SFSize sFSize = hus2.ovl().aav(hus2.mpd().aorp.axdw.axud.piq());
        this.pxt = new ixm(this.pxr, null, SFPoint.ZERO, sFSize, this.pxr.axco);
        hus2.aaz(this.pxt);
        return hus2;
    }

    public void gij() {
        if (SFGuiManagerDarkfall.aoff == null) {
            assert (false);
            return;
        }
        this.pxr = SFGuiManagerDarkfall.aoff.mkz();
        this.pxs = new jvu(this);
        this.pxs.mfo();
        for (Integer n : this.fwf.keySet()) {
            this.pxt.aaa(this.bey(n), (cdj[])this.fwf.get(n));
        }
    }

    private final String bey(int n) {
        switch (n) {
            case 1: {
                return "Backpack";
            }
            case 2: {
                return "Bank";
            }
            case 5: {
                return "Clan Bank";
            }
            case 3: {
                return "House Bank";
            }
            case 4: {
                return "House Vendor";
            }
            case 6: {
                return "Bank Extension";
            }
        }
        return "" + n;
    }

    public void aaa(gbs gbs2) {
        cdj[] cdjArray = this.aaa(gbs2.aisa);
        this.fwf.put(gbs2.aisb, cdjArray);
        if (this.pxt != null) {
            this.pxt.aaa(this.bey(gbs2.aisb), cdjArray);
        }
    }

    private cdj[] aaa(cdj[] cdjArray) {
        TreeMap treeMap = ner.rzt();
        for (cdj cdj2 : cdjArray) {
            String string = SFGamelogicInfo.sby().dww(cdj2.ResourceType);
            cdj cdj3 = (cdj)treeMap.get(string);
            if (cdj3 == null) {
                cdj3 = new cdj();
                treeMap.put(string, cdj3);
                cdj3.gjm = cdj2.gjm;
                cdj3.ResourceType = cdj2.ResourceType;
                continue;
            }
            cdj3.gjm += cdj2.gjm;
        }
        return treeMap.values().toArray(new cdj[treeMap.size()]);
    }
}

