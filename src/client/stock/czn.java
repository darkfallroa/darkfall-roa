// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class czn
extends cgf
implements cgi,
cqp {
    private static Map sxj = ner.rzk();
    private static List sxk = ner.rzj();
    private static List sxl = ner.rzj();
    private static Map sxm = ner.rzk();
    private static Map sxn = ner.rzk();
    private static Map sxo = ner.rzk();
    private czz sws;
    private czr sxp;
    private czl sxq;
    private csj swp = null;

    public czn(czz czz2) {
        this.sws = czz2;
    }

    public void aac(czr czr2) {
        this.sxp = czr2;
        assert (this.sxp.hwx());
        fir fir2 = (fir)this.MessageDelegator.aap(24065, this.getGUID(), net.bpap);
        fir2.acom = true;
        fir2.Position = this.sxp.hxc();
        fir2.Rotation = this.sxp.hxd();
        fir2.ResourceType = this.sxp.hxb();
        fir2.afsg = true;
        fir2.bhg(this.getGUID());
        this.MessageDelegator.abd(fir2);
    }

    public boolean hvo() {
        return this.swp != null;
    }

    public void aaa(czy czy2) {
        if (czy2.tac == null) {
            czy2.tac = new csi();
        }
        if (this.hvo()) {
            this.swp.aab(czy2.tac);
        } else {
            nhv.aav(5, "SFPlayerVillageControlPointManager", "save(): isAllLoaded() is false for " + this.eqq());
        }
    }

    public void aab(czy czy2) {
        assert (this.hvo());
        assert (this.swp != null);
        this.swp.aaa(czy2.tac);
    }

    public void aaa(dae dae2, SFGUID sFGUID, String string) {
        if (dae2 == null) {
            return;
        }
        this.swp.aaa(dae2, sFGUID, string);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24066: {
                this.aaa((fis)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public int hvu() {
        return this.sws.hvu();
    }

    public int hvv() {
        return this.sws.hvv();
    }

    public String eqq() {
        return this.sws.hyc();
    }

    public SFGUID hvw() {
        return this.sws.hye();
    }

    public czz hvp() {
        return this.sws;
    }

    public SFPlayerVillageType getVillageType() {
        return this.sws.hyb();
    }

    private void aaa(fis fis2) {
        this.swp = fis2.lar();
        this.swp.aaa(this);
        this.swp.aaa((cgi)this);
        this.MessageDelegator.aaa(this.swp);
        SFPlayerVillageType sFPlayerVillageType = this.sws.hyb();
        if (sFPlayerVillageType.usesControlPlatformCapture()) {
            this.swp.aoh(this.sws.hyc() + " Active::st::Control Platforms Open For Capture.");
        } else {
            this.swp.aoh(this.sws.hyc() + " Active::st::Village Stone Open For Siege.");
        }
        this.sxq = new czl(this.sxp, this.swp);
        this.sxq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sxq);
    }

    public void apv(boolean bl) {
        if (this.sxq == null) {
            return;
        }
        this.sxq.apt(bl);
    }

    public boolean azc(SFGUID sFGUID) {
        return this.sxq.azc(sFGUID);
    }

    public boolean ehz() {
        return this.swp != null && this.swp.ehz();
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        return false;
    }

    public Set hvx() {
        Map map2 = ner.rzk();
        Set set2 = ner.rzl();
        if (this.sws == null) {
            return set2;
        }
        try {
            czo czo2;
            for (Map.Entry entry : sxj.entrySet()) {
                czo2 = (czo)entry.getValue();
                if (czo2 == null) continue;
                map2.put((Integer)entry.getKey(), czo2);
            }
            if (sxm.containsKey(this.sws.hyc().toLowerCase())) {
                for (Map.Entry entry : ((Map)sxm.get(this.sws.hyc().toLowerCase())).entrySet()) {
                    map2.put((Integer)entry.getKey(), (czo)entry.getValue());
                }
            }
            for (Map.Entry entry : map2.entrySet()) {
                czo2 = (czo)entry.getValue();
                if (czo2 == null) continue;
                set2.add(czo2);
            }
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "getItemRewards() : Error occurred while collating item rewards!!! Exception = " + String.valueOf(exception));
            set2.clear();
        }
        return set2;
    }

    public Set hvy() {
        ArrayList arrayList = ner.rzj();
        Set set2 = ner.rzl();
        if (this.sws == null) {
            return set2;
        }
        try {
            float f;
            niu niu2;
            List list;
            float f2;
            for (Object object : sxk) {
                f2 = ((Float)((nhz)object).bszw).floatValue();
                list = (List)((nhz)object).bszv;
                niu2 = niu.six();
                f = niu2.dxw(1);
                if (!(f <= f2) || list == null) continue;
                czn.aaa(list, arrayList);
            }
            if (sxn.containsKey(this.sws.hyc().toLowerCase())) {
                for (Object object : (List)sxn.get(this.sws.hyc().toLowerCase())) {
                    f2 = ((Float)((nhz)object).bszw).floatValue();
                    list = (List)((nhz)object).bszv;
                    niu2 = niu.six();
                    f = niu2.dxw(1);
                    if (!(f <= f2) || list == null) continue;
                    czn.aaa(list, arrayList);
                }
            }
            for (Object object : arrayList) {
                if (object == null) continue;
                int n = ((dea)object).gjm;
                if (((dea)object).ngp > 0 && ((dea)object).ngo > 0) {
                    n = Math.round(niu.six().siy() * (float)(((dea)object).ngp - ((dea)object).ngo)) + ((dea)object).ngo;
                }
                set2.add(new nhz(((dea)object).ResourceType, n));
            }
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "getItemRewards() : Error occurred while collating item rewards!!! Exception = " + String.valueOf(exception));
            set2.clear();
        }
        return set2;
    }

    public Set hvz() {
        ArrayList arrayList = ner.rzj();
        Set set2 = ner.rzl();
        if (this.sws == null) {
            return set2;
        }
        try {
            float f;
            niu niu2;
            List list;
            float f2;
            for (Object object : sxl) {
                f2 = ((Float)((nhz)object).bszw).floatValue();
                list = (List)((nhz)object).bszv;
                niu2 = niu.six();
                f = niu2.dxw(1);
                if (!(f <= f2) || list == null) continue;
                czn.aaa(list, arrayList);
            }
            if (sxo.containsKey(this.sws.hyc().toLowerCase())) {
                for (Object object : (List)sxo.get(this.sws.hyc().toLowerCase())) {
                    f2 = ((Float)((nhz)object).bszw).floatValue();
                    list = (List)((nhz)object).bszv;
                    niu2 = niu.six();
                    f = niu2.dxw(1);
                    if (!(f <= f2) || list == null) continue;
                    czn.aaa(list, arrayList);
                }
            }
            for (Object object : arrayList) {
                if (object == null) continue;
                int n = ((dea)object).gjm;
                if (((dea)object).ngp > 0 && ((dea)object).ngo > 0) {
                    n = Math.round(niu.six().siy() * (float)(((dea)object).ngp - ((dea)object).ngo)) + ((dea)object).ngo;
                }
                set2.add(new nhz(((dea)object).ResourceType, n));
            }
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "getItemRewards() : Error occurred while collating item rewards!!! Exception = " + String.valueOf(exception));
            set2.clear();
        }
        return set2;
    }

    private static void aaa(List list, List list2) {
        assert (list != null);
        assert (list2 != null);
        float f = niu.six().siy();
        float f2 = 0.0f;
        for (dea dea2 : list) {
            if (!((f2 += dea2.Probability) > f)) continue;
            list2.add(dea2);
            return;
        }
    }

    public static void aaa(String string, List list, float f) {
        if (string == null || list.isEmpty()) {
            return;
        }
        if (string.compareToIgnoreCase("ALL") == 0) {
            sxk.add(new nhz(list, Float.valueOf(f)));
        } else {
            List list2 = (List)sxn.get(string);
            if (list2 == null) {
                list2 = ner.rzj();
                sxn.put(string, list2);
            }
            list2.add(new nhz(list, Float.valueOf(f)));
        }
    }

    public static void aab(String string, List list, float f) {
        if (string == null || list.isEmpty()) {
            return;
        }
        if (string.compareToIgnoreCase("ALL") == 0) {
            sxl.add(new nhz(list, Float.valueOf(f)));
        } else {
            List list2 = (List)sxo.get(string);
            if (list2 == null) {
                list2 = ner.rzj();
                sxo.put(string, list2);
            }
            list2.add(new nhz(list, Float.valueOf(f)));
        }
    }

    public static void aaa(String string, String string2, float f, int n, int n2) {
        if (string == null || string2 == null || f <= 0.0f || f > 1.0f || n <= 0) {
            return;
        }
        if (!SFGamelogicInfo.sby().aje(string2)) {
            return;
        }
        Integer n3 = SFGamelogicInfo.sby().arm(string2);
        czo czo2 = new czo();
        czo2.ResourceType = n3;
        czo2.Probability = f;
        czo2.gjm = n;
        czo2.ngp = n2;
        if (string.compareToIgnoreCase("ALL") == 0) {
            sxj.put(n3, czo2);
        } else {
            Map map2 = (Map)sxm.get(string.toLowerCase());
            if (map2 == null) {
                map2 = ner.rzk();
                sxm.put(string.toLowerCase(), map2);
            }
            map2.put(n3, czo2);
        }
    }
}

