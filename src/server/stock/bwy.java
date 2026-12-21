// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bwy
extends hfa {
    private bcs aK;
    private aep dds;
    private lzk ddt = new lzk(512, 512, "gui/map/world/512/a01.dds");
    private att ddu;
    private List ans = kvs.cgy();

    public bwy(bcs bcs2, String string) {
        super((hnf)bcs2, string, SFPoint.ZERO, bcs2.bzp.cOD.ang, new tu(bcs2.bzp, SFPoint.ZERO, SFPoint.ZERO, bcs2.bzp.cOD.ang));
        this.aK = bcs2;
        this.dds = ((amh)this.aK.fbb).aHZ;
        this.ddu = new att((hnf)bcs2, "Map", SFPoint.ZERO, this.ddt.ang, this.ddt);
        this.c(this.ddu);
        this.Yp();
    }

    private void Yp() {
        float f2 = hip.idQ.x - hip.idP.x;
        float f3 = hip.idQ.z - hip.idP.z;
        for (int i2 = 0; i2 < this.dds.uF(); ++i2) {
            lfs lfs2 = new lfs(this.aK, "Exit Point " + i2, SFPoint.ZERO, SFSize.llm, this.dds.dw(i2), this);
            this.ans.add(lfs2);
            this.c(lfs2);
            SFSize sFSize = this.ddu.getSize();
            float f4 = (this.dds.dw((int)i2).Position.x - hip.idP.x) / f2;
            int n2 = (int)(f4 * (float)sFSize.W);
            n2 -= lfs2.getSize().W / 2;
            n2 = izc.w(n2, 0, sFSize.W - lfs2.getSize().W);
            float f5 = 1.0f - (this.dds.dw((int)i2).Position.z - hip.idP.z) / f3;
            int n3 = (int)(f5 * (float)sFSize.H);
            n3 -= lfs2.getSize().H / 2;
            n3 = izc.w(n3, 0, sFSize.H - lfs2.getSize().H);
            lfs2.aI(n2, n3);
        }
    }

    void a(hje hje2) {
        for (int i2 = 0; i2 < this.ans.size(); ++i2) {
            if (hje2 != ((lfs)this.ans.get((int)i2)).kXN) continue;
            this.aK.bAq.mW(i2);
        }
    }
}

