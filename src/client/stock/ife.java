// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import spenefett.gui.darkfall.SFCraftingQuestIndicator;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ife
extends kay {
    SFGuiDarkfall amkp;
    jmy aofs;
    private kof apyt;
    private SFComponent apyu;
    private ifi apyv;
    private final ndk apyw = new iff(this);

    public ife(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        Object object;
        this.amkp = sFGuiDarkfall;
        this.aofs = this.amkp.mfz().aofs;
        ArrayList<isl> arrayList = new ArrayList<isl>();
        if (!this.aofs.ohm()) {
            if (!this.amkp.ansa.mfm()) {
                this.amkp.mfz().aofz.ocj();
            }
        } else {
            arrayList = new ArrayList();
            object = sFGuiDarkfall.mfz().aofs.oho();
            Arrays.sort(object, new ifg(this));
            for (hsa hsa2 : object) {
                ifh ifh2 = null;
                if (sFGuiDarkfall.mfz().aofz.aag(hsa2) != null) {
                    ifh2 = new ifh(this, hsa2);
                }
                isl isl2 = new isl(ifh2, hsa2.miq());
                arrayList.add(isl2);
            }
        }
        this.apyu = new iem(sFGuiDarkfall, null, new SFPoint(0, 0), sFGuiDarkfall.anum.mhd(), sFGuiDarkfall.anum.mhe());
        this.aal(this.apyu);
        this.apyv = new ifi(this.amkp, null, new SFPoint(sFGuiDarkfall.annr.andz, 0), new SFSize(this.ovt() / 2, this.ovu()), this.amkp.anou, this.amkp.annr.anee, arrayList, this.apyw);
        this.aal(this.apyv);
        object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFGuiDarkfall.annr.andz + 112, 8), new SFSize(200, 26), sFGuiDarkfall.awwn, "Crafting Professions");
        this.aal((SFComponent)object);
        this.apyt = new kof(sFGuiDarkfall, null, new SFPoint(437, 340), new SFSize(330, 345), this.amkp.mfz().mkz().ansa.mfl());
        this.aal(this.apyt);
        this.xyc();
    }

    public void aaa(kok kok2) {
        if (this.apyt != null) {
            this.apyt.aag(kok2);
        }
    }

    public boolean myf() {
        return this.apyt.myf();
    }

    public void myg() {
        this.apyu.ous();
        this.apyu = new iem(this.amkp, null, new SFPoint(0, 0), this.amkp.anum.mhd(), this.amkp.anum.mhe());
        this.aal(this.apyu);
        this.xyc();
    }

    public void xyc() {
        Set set2 = this.amkp.xtz();
        if (this.apyv != null) {
            this.apyv.aca(this.abz(set2));
        }
        if (this.apyu instanceof iem) {
            ((iem)this.apyu).aby(set2);
        }
    }

    private Set abz(Set set2) {
        Set set3 = ner.rzl();
        if (set2 == null || set2.isEmpty() || !this.aofs.ohm()) {
            return set3;
        }
        hsa[] hsaArray = this.aofs.oho();
        if (hsaArray == null) {
            return set3;
        }
        for (int i = 0; i < hsaArray.length; ++i) {
            if (hsaArray[i] == null || this.amkp.mfz().aofz.aag(hsaArray[i]) == null || SFCraftingQuestIndicator.aac(hsaArray[i].Type, set2).isEmpty()) continue;
            set3.add(hsaArray[i].miq().fjh().toLowerCase());
        }
        return set3;
    }

    @Override
    public void cne() {
        super.cne();
        this.aofs.ohq();
        this.amkp.ansa.mxx();
    }
}

