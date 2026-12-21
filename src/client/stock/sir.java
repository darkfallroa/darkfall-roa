// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sir
extends hus {
    final /* synthetic */ jtt cvyu;

    sir(jtt jtt2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, kea ... keaArray) {
        this.cvyu = jtt2;
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, keaArray);
    }

    @Override
    public void lzj() {
        super.lzj();
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<ndk> arrayList2 = new ArrayList<ndk>();
        if (this.xyg() != null) {
            this.xyg().aan(arrayList, arrayList2);
        }
        arrayList.add(nfb.bqli.fjh());
        arrayList2.add(this.cvyu.cvys);
        this.axfv.aaa(arrayList.toArray(new String[arrayList.size()]), arrayList2.toArray(new ndk[arrayList2.size()]));
    }
}

