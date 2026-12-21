// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyq
extends kpb {
    private static SFSize asss = new SFSize(650, 650);
    private SFGuiDarkfall pxr;
    private jqg asst;
    private nkh assu = new nkh(512, 512, "gui/map/world/512/a01.dds", true, true);
    private kvo assv;
    private List assw = ner.rzj();

    public iyq(SFGuiDarkfall sFGuiDarkfall, String string) {
        super((kbr)sFGuiDarkfall, string, SFPoint.ZERO, asss, new kpe(sFGuiDarkfall.anqv, SFPoint.ZERO, SFPoint.ZERO, sFGuiDarkfall.anqv.bbdt.btxx));
        this.pxr = sFGuiDarkfall;
        this.asst = ((SFGuiManagerDarkfall)this.pxr.bcbv).aogy;
        this.assv = new kvo((kbr)sFGuiDarkfall, "Map", SFPoint.ZERO, asss, this.assu);
        this.aal(this.assv);
        this.npt();
    }

    private void npt() {
        float f = SFDarkfallConfig.bpkj.x - SFDarkfallConfig.bpki.x;
        float f2 = SFDarkfallConfig.bpkj.z - SFDarkfallConfig.bpki.z;
        for (int i = 0; i < this.asst.ooa(); ++i) {
            iyr iyr2 = new iyr(this.pxr, "Exit Point " + i, SFPoint.ZERO, SFSize.btwg, this.asst.dcz(i), this);
            this.assw.add(iyr2);
            this.aal(iyr2);
            SFSize sFSize = this.assv.ovl();
            float f3 = (this.asst.dcz((int)i).Position.x - SFDarkfallConfig.bpki.x) / f;
            int n = (int)(f3 * (float)sFSize.W);
            n -= iyr2.ovl().W / 2;
            n = nhd.aad(n, 0, sFSize.W - iyr2.ovl().W);
            float f4 = 1.0f - (this.asst.dcz((int)i).Position.z - SFDarkfallConfig.bpki.z) / f2;
            int n2 = (int)(f4 * (float)sFSize.H);
            n2 -= iyr2.ovl().H / 2;
            n2 = nhd.aad(n2, 0, sFSize.H - iyr2.ovl().H);
            iyr2.ahl(n, n2);
            iyr2.bew(!this.asst.dcz((int)i).dlx);
        }
    }

    void aaa(hul hul2) {
        for (int i = 0; i < this.assw.size(); ++i) {
            if (hul2 != ((iyr)this.assw.get((int)i)).assx) continue;
            this.pxr.antp.dds(i);
        }
    }
}

