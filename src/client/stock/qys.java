// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class qys
extends qye {
    final qyy ckdv;
    private boolean ckdw = false;
    private boolean ckdx = false;
    private String ckdy = null;
    private String ckdz = null;
    private String cunr = null;
    private boolean ckea = false;
    private boolean cgzt = false;
    private final ndk ckeb = new qyt(this);
    private final ndk ckec = new qyu(this);
    private final ndk cuns = new qyv(this);
    private final ndk ckqv = new qyw(this);
    private final ndk cked = new qyx(this);
    private final ndk ckee = new ram(this);
    private final ndk ckef = new rbb(this);
    private final ndk cunt = new scy(this);

    public qys(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string);
        this.ckdv = new qyy(sFGuiDarkfall, null);
        this.ckdv.bew(true);
        this.vxm();
        this.vxo();
    }

    @Override
    protected qxr vxh() {
        return this.ckat.cjxj;
    }

    @Override
    protected qyi vxi() {
        return this.ckdv;
    }

    @Override
    protected int vxk() {
        return this.foc(0);
    }

    @Override
    protected void aaa(ljb ljb2) {
        qxr qxr2 = this.vxh();
        ljb2.aaa((qxr2.wbw() ? nfb.ckwf : nfb.ckwe).fjh(), new scz(this, qxr2));
    }

    @Override
    protected int wbx() {
        return this.yde();
    }

    public static boolean cqg(String string) {
        return "quest".equals(string);
    }

    @Override
    protected boolean cpt(String string) {
        return qys.cqg(string);
    }

    @Override
    protected nkh vxj() {
        if (this.ckdw) {
            return this.ckat.annr.ckgs;
        }
        if (this.ckdx) {
            return this.ckat.annr.ckgt;
        }
        return this.ckat.annr.ckgr;
    }

    @Override
    protected void vxl() {
        this.ckdw = false;
        this.ckdx = false;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ckat.axkj.rym().aaa(true, this.ckeb);
        this.cgzt = true;
        qxs.cjxw.vwm().aaa(true, this.cunt);
    }

    @Override
    public void cne() {
        if (this.cgzt) {
            this.ckat.axkj.rym().aaa(false, this.ckeb);
            this.cgzt = false;
        }
        if (this.ckea) {
            SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckat.mfz();
            sFGuiManagerDarkfall.aogb.vze().aaa(false, this.ckec);
            sFGuiManagerDarkfall.aogo.ony().aaa(false, this.cked);
            sFGuiManagerDarkfall.aogo.onx().aaa(false, this.ckee);
            sFGuiManagerDarkfall.aofz.oas().aaa(false, this.ckef);
            this.ckat.ckpr.wbg().aaa(false, this.ckqv);
            this.ckea = false;
        }
        qxs.cjxw.vwm().aaa(false, this.cunt);
        this.vxt();
        super.cne();
    }

    private void vyr() {
        if (this.ckea) {
            return;
        }
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckat.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogb == null || sFGuiManagerDarkfall.aogo == null) {
            return;
        }
        this.ckea = true;
        sFGuiManagerDarkfall.aogb.vze().aaa(true, this.ckec);
        sFGuiManagerDarkfall.aogo.ony().aaa(true, this.cked);
        sFGuiManagerDarkfall.aogo.onx().aaa(true, this.ckee);
        sFGuiManagerDarkfall.aofz.oas().aaa(true, this.ckef);
        this.ckat.ckpr.wbg().aaa(true, this.ckqv);
        sFGuiManagerDarkfall.aogb.vza();
        this.vyu();
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        if (now2 != null) {
            now2.sqw().aaa(true, this.cuns);
        }
        this.yic();
        this.ckat.axkj.rym().aaa(false, this.ckeb);
        this.cgzt = false;
    }

    void vys() {
        this.vyr();
    }

    private void wbk() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckat.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogb == null) {
            return;
        }
        are[] areArray = sFGuiManagerDarkfall.aogb.vzd();
        if (areArray == null) {
            return;
        }
        int[] nArray = new int[areArray.length];
        for (int i = 0; i < areArray.length; ++i) {
            nArray[i] = areArray[i] == null ? 0 : areArray[i].gcr;
        }
        this.ckat.ckpr.aac(nArray, sFGuiManagerDarkfall.aogb.ymy());
    }

    void vyt() {
        this.wbk();
        String string = this.vyv();
        if (string.equals(this.ckdy)) {
            return;
        }
        boolean bl = this.ckdy == null;
        this.ckdy = string;
        if (!bl && !this.ckax) {
            this.ckdw = true;
            this.vxn();
        }
        this.vxp();
    }

    void yic() {
        String string = this.yid();
        if (string.equals(this.cunr)) {
            return;
        }
        boolean bl = this.cunr == null;
        this.cunr = string;
        qyy.abm(this.ckat.mfz());
        if (!(bl || this.ckax || this.ckdw)) {
            this.ckdx = true;
            this.vxn();
        }
        this.vxp();
    }

    private String yid() {
        if (this.ckat.mfz() == null || this.ckat.mfz().aofz == null) {
            return "";
        }
        now now2 = this.ckat.mfz().aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        if (!(now2 instanceof nrt)) {
            return "";
        }
        String string = ((nrt)now2).suf();
        return string == null ? "" : string;
    }

    void vyu() {
        String string = this.vyw();
        if (string.equals(this.ckdz)) {
            return;
        }
        boolean bl = this.ckdz == null;
        this.ckdz = string;
        if (!(bl || this.ckax || this.ckdw)) {
            this.ckdx = true;
            this.vxn();
        }
        this.vxp();
    }

    private String vyv() {
        are[] areArray = this.ckat.mfz().aogb.vzd();
        if (areArray == null || areArray.length == 0) {
            return "";
        }
        Object[] objectArray = new String[areArray.length];
        for (int i = 0; i < areArray.length; ++i) {
            objectArray[i] = areArray[i].gcr + ":" + areArray[i].gcv + ":" + qys.aad(areArray[i]);
        }
        Arrays.sort(objectArray);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < objectArray.length; ++i) {
            stringBuilder.append((String)objectArray[i]).append(';');
        }
        return stringBuilder.toString();
    }

    private static String aad(are are2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(are2.gcz ? (char)'V' : '-');
        if (are2.gcy != null) {
            for (int i = 0; i < are2.gcy.length; ++i) {
                stringBuilder.append(',').append(are2.gcy[i]);
            }
        }
        return stringBuilder.toString();
    }

    private String vyw() {
        Set set2 = this.ckat.mfz().aogo.ont();
        if (set2 == null || set2.isEmpty()) {
            return "";
        }
        Map map2 = this.ckat.mfz().aogo.ons();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (cce cce2 : set2) {
            cce cce3;
            if (cce2 == null) continue;
            cce cce4 = cce3 = map2 == null ? null : (cce)map2.get(cce2.ID);
            if (cce3 == null) {
                cce3 = cce2;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(cce3.ID).append(':').append(cce3.CurrentStage).append(cce3.fft ? "C" : "");
            if (cce3.ofr != null) {
                for (int i = 0; i < cce3.ofr.length; ++i) {
                    stringBuilder.append(',').append(cce3.ofr[i]);
                }
            }
            arrayList.add(stringBuilder.toString());
        }
        Collections.sort(arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < arrayList.size(); ++i) {
            stringBuilder.append((String)arrayList.get(i)).append(';');
        }
        return stringBuilder.toString();
    }
}

