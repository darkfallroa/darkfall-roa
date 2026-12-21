// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class hsl
implements ndf {
    static final /* synthetic */ boolean aojd;
    final /* synthetic */ SFGuiManagerDarkfall aoje;

    public hsl(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoje = sFGuiManagerDarkfall;
    }

    public void aab(fvn fvn2) {
        htr htr2;
        if (!aojd && !SFGuiManagerDarkfall.aak(this.aoje)) {
            throw new AssertionError();
        }
        if (fvn2.aihl == null) {
            return;
        }
        if (fvn2.aej() == null) {
            return;
        }
        if (fvn2.gpb == null) {
            // empty if block
        }
        if ((htr2 = this.aoje.aofy.acr(fvn2.aej(), fvn2.gpb)) == null) {
            return;
        }
        ArrayList<hrv> arrayList = new ArrayList<hrv>();
        for (Object object : fvn2.aihl.values()) {
            SFGUID sFGUID = object.getGUID();
            hrv hrv2 = this.aoje.aofy.avfe.bjz(sFGUID);
            if (hrv2 == null) {
                SFGuiItemClass sFGuiItemClass = this.aoje.aac((cfh)object);
                if (sFGuiItemClass == null) continue;
                hrv2 = sFGuiItemClass.aaa(this.aoje.aofy.avfe, sFGUID);
            }
            arrayList.add(hrv2);
            hrv2.aaa((cfh)object);
        }
        if (htr2 == this.aoje.aofz.aumq) {
            Object object;
            Collection collection = this.aoje.aofz.aumq.mmo();
            object = nle.aaa(collection, hsf.class);
            arrayList.addAll((Collection<hrv>)object);
        }
        htr2.aaa(arrayList, fvn2.aihn, fvn2.aihm, fvn2.aiho);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fvn)object);
    }

    static {
        aojd = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

