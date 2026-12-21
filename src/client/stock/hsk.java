// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class hsk
implements ndf {
    final /* synthetic */ SFGuiManagerDarkfall aojc;

    public hsk(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojc = sFGuiManagerDarkfall;
    }

    public void aaa(fvq fvq2) {
        htr htr2 = this.aojc.aofy.acr(fvq2.ahwg, fvq2.ahwg);
        if (htr2 == null) {
            return;
        }
        ArrayList<hsc> arrayList = new ArrayList<hsc>();
        for (cfh cfh2 : fvq2.aihr.values()) {
            SFGUID sFGUID = cfh2.getGUID();
            hrv hrv2 = this.aojc.aofy.avfe.bjz(sFGUID);
            if (hrv2 == null) {
                SFGuiItemClass sFGuiItemClass = this.aojc.aac(cfh2);
                if (sFGuiItemClass == null) continue;
                hrv2 = sFGuiItemClass.aaa(this.aojc.aofy.avfe, sFGUID);
            }
            arrayList.add((hsc)hrv2);
            hrv2.aaa(cfh2);
        }
        htr2.aat(arrayList);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fvq)object);
    }
}

