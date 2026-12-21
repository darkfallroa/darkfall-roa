// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lbi
extends kay {
    private int[] afzf;
    private SFGuiDarkfall anzq;
    private SFSize asmi;
    private SFPoint asmr;
    private SFComponentText bame;
    private lev aqdc;
    private laz aqdd;
    private kvo axhh;
    private List bbec;
    ndk bbed = new lbk(this);

    public lbi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.anzq = sFGuiDarkfall;
        this.asmi = sFSize;
        this.asmr = sFPoint;
        this.afzf = new int[0];
        this.cpz();
        this.ora();
        this.bal(true);
    }

    private void cpz() {
        this.pss();
        this.bbec = new LinkedList();
        this.axhh = new kvo((kbr)this.anzq, "", SFPoint.ZERO, this.ovl(), this.anzq.awtk.awmg);
        this.aqdc = new lev(this.anzq, null, SFPoint.ZERO, this.asmi, this.anzq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Always);
        this.aqdd = new laz(this.anzq, null, new SFPoint(1, 1), SFSize.btwg, this.anzq.axac);
        this.aqdc.pvk().ouf().aaa(this.aqdd);
        this.aqdd.ddw(this.asmi.W - 25);
    }

    private void pss() {
        this.pln().odt();
    }

    private void ora() {
        this.aal(this.axhh);
        this.aal(this.aqdc);
        this.kfg();
    }

    public SFManagerForCharacter pln() {
        return this.anzq.mfz().aofz;
    }

    public void kfg() {
        ArrayList arrayList = new ArrayList(this.bbec);
        for (SFComponent sFComponent : arrayList) {
            sFComponent.ous();
        }
        this.aqdd.ddx(Math.max(1, this.psv()));
    }

    private List pst() {
        return new ArrayList(this.pln().obk().values());
    }

    private List psu() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (nje nje2 : this.pst()) {
            arrayList.add(nje2.getResourceName());
        }
        return arrayList;
    }

    private nje dia(int n) {
        return (nje)this.pln().obk().get(n);
    }

    private nje bea(String string) {
        for (nje nje2 : this.pst()) {
            if (!nje2.getResourceName().equals(string)) continue;
            return nje2;
        }
        return null;
    }

    private String aab(nje nje2) {
        return this.beb(nje2.getResourceName());
    }

    private String beb(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        return SFResourceConstants.brt(n);
    }

    public int[] hgc() {
        return this.pln().hgc();
    }

    private int psv() {
        this.afzf = this.hgc();
        int n = 0;
        HashSet<String> hashSet = new HashSet<String>();
        for (nje object : this.pst()) {
            hashSet.add(object.getResourceName());
        }
        for (String string : hashSet) {
            List list = this.pln().bbz(string);
            if (list.size() <= 0) continue;
            kvo kvo2 = new kvo((kbr)this.anzq, "", new SFPoint(0, n), new SFSize(this.aqdd.ovt(), 24), new nkh(4, 4, "gui/background/delete-background_bright.dds"));
            this.bbec.add(kvo2);
            this.aqdd.aal(kvo2);
            SFComponentText sFComponentText = new SFComponentText(this.anzq, "", new SFPoint(0, n), new SFSize(this.aqdd.ovt(), 24), this.anzq.awtu, this.beb(string));
            this.bbec.add(sFComponentText);
            this.aqdd.aal(sFComponentText);
            n += 24;
            List list2 = this.aeo(list);
            for (nje nje2 : list2) {
                boolean bl = false;
                for (int n2 : this.afzf) {
                    if (n2 != nje2.eld()) continue;
                    bl = true;
                    break;
                }
                kqu kqu2 = new kqu(this.anzq, new SFPoint(0, n), new SFSize(this.aqdd.ovt(), 0), nje2, bl);
                this.bbec.add(kqu2);
                this.aqdd.aal(kqu2);
                n += 64;
            }
        }
        return n;
    }

    private List aeo(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new lbj(this));
        return arrayList;
    }

    public void bal(boolean bl) {
        nfo nfo2 = this.pln().oec();
        if (bl) {
            if (!nfo2.aaa(this.bbed)) {
                nfo2.aaa(true, this.bbed);
            }
        } else {
            nfo2.aaa(false, this.bbed);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void mug() {
        super.mug();
    }

    @Override
    public void muh() {
        super.muh();
    }
}

