// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sbx
extends kay {
    private final int cugg;
    final /* synthetic */ sbs cugh;

    sbx(sbs sbs2, int n, SFPoint sFPoint, int n2, String string, boolean bl) {
        this.cugh = sbs2;
        super(sbs2.cufk, null, sFPoint, new SFSize(n2, 20));
        this.cugg = n;
        SFGuiDarkfall sFGuiDarkfall = sbs2.cufk;
        sbs2.aaa(this, 24, 0, n2 - 16 - 8, 20, sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, sbs.cufu[n].fjh());
        sbs2.aaa(this, 0, 0, n2, 20, sFGuiDarkfall.awtk.awit, bl ? sjj.cwby : sjj.cwcf, SFComponentText$ALIGNMENT_X.RIGHT, string);
    }

    @Override
    public void lzu() {
        super.lzu();
        SFGuiDarkfall sFGuiDarkfall = this.cugh.cufk;
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(sFGuiDarkfall.axbn, sbs.cufu[this.cugg].fjh()));
        arrayList.add(new kdu(sFGuiDarkfall.cfun, sbs.cufv[this.cugg].fjh()));
        sFGuiDarkfall.aaa(null, arrayList);
    }
}

