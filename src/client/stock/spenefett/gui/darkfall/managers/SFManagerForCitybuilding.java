// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;
import spenefett.util.SFGUID;

public class SFManagerForCitybuilding {
    public static final nhw auvd = hhq.akxy;
    private final njj auve;
    private final SFManagerForCharacter auvf;
    public final nfo auvg = new nfo();
    private final nfo auvh = new nfo();
    private final nfo auvi = new nfo();
    private final nfo auvj = new nfo();
    public final List auvk = new ArrayList();
    private final List auvl = Collections.unmodifiableList(this.auvk);
    public final List auvm = new ArrayList();
    private final List auvn = Collections.unmodifiableList(this.auvm);
    private double kxr = 0.0;
    private int kxq = 0;
    private final ndf auvo = new jme(this);
    private final ndf auvp = new jmf(this);
    private final ndf auvq = new jmg(this);
    private final ndf auvr = new jmh(this);
    private final ndf auvs = new jmi(this);
    private final ndf auvt = new jmj(this);
    private final ndf auvu = new jmk(this);
    public SFGUID auvv;
    public SFManagerForCitybuilding$SESSIONSTATE auvw = SFManagerForCitybuilding$SESSIONSTATE.INACTIVE;
    public hkg auvx;

    public SFManagerForCitybuilding(njj njj2, SFManagerForCharacter sFManagerForCharacter) {
        this.auve = njj2;
        this.auvf = sFManagerForCharacter;
        assert (nfe.ahn(this.auvf));
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.auvg.saz());
        assert (this.auvi.saz());
    }

    public final ndi ofr() {
        return this.auvg;
    }

    public final ndi ofs() {
        return this.auvh;
    }

    public final ndi oft() {
        return this.auvi;
    }

    public final ndi ofu() {
        return this.auvj;
    }

    public final SFManagerForCitybuilding$SESSIONSTATE ofv() {
        return this.auvw;
    }

    public final List ofw() {
        return this.auvn;
    }

    public final List ofx() {
        return this.auvl;
    }

    public final double ofy() {
        return this.kxr;
    }

    public int dzz() {
        return this.kxq;
    }

    public final void ofz() {
        assert (this.auvw == SFManagerForCitybuilding$SESSIONSTATE.ITEMS);
        this.auvw = SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES;
        this.auvg.say();
    }

    public final void aaa(hkh hkh2, SFCityBuildingOperationType sFCityBuildingOperationType) {
        assert (this.auvw == SFManagerForCitybuilding$SESSIONSTATE.ITEMS);
        this.auve.btqb.aah(eyc.aaa(this.auve.btqa, this.auvv, hkh2.almm, hkh2.almn.almk.Type, sFCityBuildingOperationType));
    }

    public final void oga() {
        assert (this.auvw == SFManagerForCitybuilding$SESSIONSTATE.MAINTENANCE);
        SFCityBuildingOperationType sFCityBuildingOperationType = this.kxq == 1 ? SFCityBuildingOperationType.MaintenanceCity : SFCityBuildingOperationType.MaintenanceHamlet;
        this.auve.btqb.aah(eyi.aaa(this.auve.btqa, this.auvv, sFCityBuildingOperationType));
    }

    public final void ogb() {
        assert (this.auvw != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE);
        this.auve.btqb.aah(eyf.aac(this.auve.btqa, this.auvv));
    }

    public final void ogc() {
        assert (this.auvw != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE);
        this.auve.btqb.aah(eyl.aad(this.auve.btqa, this.auvv));
    }

    public final void aaa(hkg hkg2) {
        this.auvx = hkg2;
        this.auve.btqb.aah(exz.aac(this.auve.btqa, this.auvv, hkg2.almk.Type));
    }

    public final void aab(hkg hkg2) {
        assert (nfe.ahn(hkg2));
    }

    public final void aab(hkh hkh2) {
        assert (nfe.ahn(hkh2));
    }

    public final void aac(hkh hkh2) {
        this.auve.btqb.aah(eyc.aaa(this.auve.btqa, this.auvv, hkh2.almm, hkh2.almn.almk.Type, SFCityBuildingOperationType.View));
    }

    public void ack(int[] nArray) {
        this.auvm.clear();
        int n = nArray.length;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Categories (" + n + "): ");
        for (int i = 0; i < n; ++i) {
            int n2 = nArray[i];
            hry hry2 = hry.cxk(n2);
            stringBuilder.append("#" + i + ":" + String.valueOf(hry2) + "  ");
            hkg hkg2 = new hkg(hry2);
            this.auvm.add(hkg2);
        }
        this.auvh.say();
        if (this.auvw == SFManagerForCitybuilding$SESSIONSTATE.ITEMS && !this.auvm.contains(this.auvx)) {
            this.auvw = SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES;
            this.auvg.say();
        }
    }

    public void aaa(double d, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaintenanceHamlet (" + d + "): ");
        this.kxr = d;
        this.kxq = n;
        this.auvj.say();
    }

    public void aaa(List list, List list2, List list3, List list4) {
        int n = list.size();
        this.auvk.clear();
        for (int i = 0; i < n; ++i) {
            int n2 = (Integer)list.get(i);
            hry hry2 = hry.cxk(n2);
            Set set2 = (Set)list3.get(i);
            hkh hkh2 = new hkh((Integer)list4.get(i), this.auvx, hry2, (Integer)list2.get(i), set2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("#" + i + ": " + String.valueOf(hry2) + ": ");
            for (SFCityBuildingOperationType sFCityBuildingOperationType : set2) {
                stringBuilder.append(" " + String.valueOf((Object)sFCityBuildingOperationType));
            }
            this.auvk.add(hkh2);
        }
        this.auvi.say();
    }

    private void bal(boolean bl) {
        this.auve.btpz.aab(bl, eyd.class, this.auvo);
        this.auve.btpz.aab(bl, eye.class, this.auvp);
        this.auve.btpz.aab(bl, eya.class, this.auvs);
        this.auve.btpz.aab(bl, eyb.class, this.auvq);
        this.auve.btpz.aab(bl, exy.class, this.auvr);
        this.auve.btpz.aab(bl, eyj.class, this.auvt);
        this.auve.btpz.aab(bl, eyk.class, this.auvu);
    }
}

