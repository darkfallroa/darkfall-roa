// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class jrj {
    public static final nhw avrd = hhq.akxy;
    public static final String avre = "SFManagerForJournal";
    public final SFGUID avrf;
    public final int avrg;
    private final SFGUID avrh;
    private final njj avri;
    private SFGuiManagerDarkfall auqq;
    private int avrj = 0;
    private nfo avrk = new nfo();
    private int[] ajic = null;
    private nfo avrl = new nfo();
    private int[] ajid = null;
    private nfo avrm = new nfo();
    private Map avrn = ner.rzk();
    private nfo avro = new nfo();
    private Map avrp = ner.rzk();
    private nfo avrq = new nfo();
    private nfr avrr = new nfr();
    private Map avrs = ner.rzk();
    private boolean ckgh = false;
    private final nfo ckgi = new nfo();
    private Integer ciuj = null;
    private Integer ciuk = null;
    private Integer ciul = null;
    private boolean cium = false;
    private final jmd ciun = new jrk(this);
    private final ndf avrt = new quk(this);

    public jrj(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFGUID sFGUID, int n) {
        this.auqq = sFGuiManagerDarkfall;
        this.avrf = sFGUID;
        this.avrg = n;
        this.avrh = net.dwn(this.avrg);
        this.avri = njj2;
        this.ahp(true);
    }

    public void oqo() {
        this.ajic = null;
        this.ajid = null;
        this.avrn.clear();
        this.avrp.clear();
        this.avrs.clear();
        if (this.ckgh) {
            this.vza();
        }
    }

    public void vml() {
        if (!this.vmm()) {
            return;
        }
        if (this.ciuj != null && !this.ckgh) {
            this.ajic = null;
            this.avrn.remove(this.ciuj);
            this.oqp();
            this.ddh(this.ciuj);
        }
        if (this.ciuk != null) {
            this.ajid = null;
            this.avrp.remove(this.ciuk);
            this.oqq();
            this.ddi(this.ciuk);
        }
        if (this.ciul != null) {
            this.avrs.remove(this.ciul);
            this.ddj(this.ciul);
        }
    }

    private boolean vmm() {
        if (this.auqq == null) {
            return false;
        }
        SFGuiDarkfall sFGuiDarkfall = this.auqq.mkz();
        if (sFGuiDarkfall == null || sFGuiDarkfall.anrr == null) {
            return false;
        }
        return sFGuiDarkfall.anrr.mfm();
    }

    static boolean aal(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS: 
            case NOTIFICATION_ONLY_ON_SCREEN_SUB_QUEST_STARTS: 
            case NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS: 
            case NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_ENDS: 
            case NOTIFICATION_QUEST_TAB_GENERIC_COMPLEX_QUEST_COMPLETED: 
            case NOTIFICATION_QUEST_TAB_QUEST_FINISHED_TEXT: 
            case NOTIFICATION_QUEST_TAB_QUEST_EMPTY: 
            case NOTIFICATION_QUEST_TAB_QUEST_USED_SKILL_ON_TARGETS: 
            case NOTIFICATION_QUEST_TAB_QUEST_TARGET_KILLED: 
            case NOTIFICATION_QUEST_TAB_QUEST_OBJECT_GATHERED: 
            case NOTIFICATION_QUEST_TAB_QUEST_OBJECT_CREATED: 
            case NOTIFICATION_QUEST_TAB_QUEST_OBJECT_LOST: 
            case NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_TARGET_KILLED: {
                return true;
            }
        }
        return false;
    }

    static boolean aam(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        return sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS;
    }

    private void vmn() {
        if (this.cium) {
            return;
        }
        if (this.auqq == null || this.auqq.aogu == null) {
            return;
        }
        this.auqq.aogu.aaa(this.ciun);
        this.cium = true;
    }

    private void vmo() {
        if (!this.cium) {
            return;
        }
        if (this.auqq != null && this.auqq.aogu != null) {
            this.auqq.aogu.aab(this.ciun);
        }
        this.cium = false;
    }

    public void dispose() {
        this.vmo();
        this.ahp(false);
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.avri.btqa.atl(n);
    }

    public final void acd(SFMessageBase sFMessageBase) {
        this.avri.btqb.aah(sFMessageBase);
    }

    public void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.avri.btpz.aab(bl, clazz, ndf2);
    }

    private void ahp(boolean bl) {
        this.aaa(bl, glt.class, this.avrt);
    }

    public void oqp() {
        this.vmn();
        if (this.ajic != null) {
            this.avrk.say();
            return;
        }
        gls gls2 = this.ddk(0);
        this.acd(gls2);
    }

    public void oqq() {
        this.vmn();
        if (this.ajid != null) {
            this.avrl.say();
            return;
        }
        gls gls2 = this.ddk(1);
        this.acd(gls2);
    }

    public void ddh(int n) {
        this.vmn();
        this.ciuj = n;
        if (this.avrn.containsKey(n)) {
            this.avro.say();
            return;
        }
        this.eqf(n);
    }

    private void eqf(int n) {
        String string = this.ddn(n);
        gls gls2 = this.ddk(2);
        gls2.avz(string);
        this.acd(gls2);
    }

    public void vza() {
        this.ckgh = true;
        this.vmn();
        if (this.ajic != null) {
            this.vzc();
            return;
        }
        gls gls2 = this.ddk(0);
        this.acd(gls2);
    }

    private void vzb() {
        this.cab(false);
    }

    void cab(boolean bl) {
        if (!this.ckgh) {
            return;
        }
        if (bl) {
            this.ajic = null;
        }
        this.avrn.clear();
        this.vza();
    }

    private void vzc() {
        if (this.ajic == null) {
            return;
        }
        boolean bl = false;
        for (int i = 0; i < this.ajic.length; ++i) {
            if (this.avrn.containsKey(this.ajic[i])) continue;
            this.eqf(this.ajic[i]);
            bl = true;
        }
        if (!bl) {
            this.ckgi.say();
        }
    }

    public boolean ymy() {
        if (this.ajic == null) {
            return false;
        }
        for (int i = 0; i < this.ajic.length; ++i) {
            if (this.avrn.containsKey(this.ajic[i])) continue;
            return false;
        }
        return true;
    }

    public are[] vzd() {
        ArrayList<are> arrayList = new ArrayList<are>();
        for (jrh jrh2 : this.avrn.values()) {
            are[] areArray = jrh2.oqm();
            if (areArray == null) continue;
            arrayList.addAll(Arrays.asList(areArray));
        }
        return arrayList.toArray(new are[arrayList.size()]);
    }

    public nfo vze() {
        return this.ckgi;
    }

    public void ddi(int n) {
        this.vmn();
        this.ciuk = n;
        if (this.avrp.containsKey(n)) {
            this.avrq.say();
            return;
        }
        String string = this.ddn(n);
        gls gls2 = this.ddk(3);
        gls2.avz(string);
        gls2.crv(0);
        this.acd(gls2);
    }

    public void ddj(int n) {
        this.vmn();
        this.ciul = n;
        if (this.avrs.containsKey(n)) {
            this.avrr.abt((arf)this.avrs.get(n));
            return;
        }
        gls gls2 = this.ddk(4);
        gls2.crw(n);
        this.acd(gls2);
    }

    public void ahj(int n, int n2) {
        gls gls2 = this.ddk(5);
        gls2.crw(n);
        gls2.crx(n2);
        this.acd(gls2);
    }

    public void adi(int n, boolean bl) {
        gls gls2 = this.ddk(7);
        gls2.fkq(n);
        gls2.bxv(bl);
        this.acd(gls2);
    }

    private gls ddk(int n) {
        gls gls2 = (gls)this.chs(10272);
        gls2.cru(n);
        gls2.bfa(this.avrh);
        gls2.aal(this.auqq.bcan);
        gls2.blt(this.avrj++);
        return gls2;
    }

    void aaa(glt glt2) {
        int[] nArray = glt2.lkd();
        this.ajic = nArray;
        this.avrk.say();
        if (this.ckgh) {
            this.vzc();
        }
    }

    void aab(glt glt2) {
        int[] nArray = glt2.lke();
        this.ajid = nArray;
        this.avrl.say();
    }

    void aac(glt glt2) {
        if (!glt2.lkm()) {
            return;
        }
        Integer n = this.ddl(glt2.lkn());
        if (n != null) {
            this.avrn.remove(n);
            this.ddh(n);
        }
        this.avrm.say();
    }

    private Integer ddl(int n) {
        Set set2 = this.avrn.keySet();
        for (Integer n2 : set2) {
            are[] areArray = ((jrh)this.avrn.get(n2)).oqm();
            for (int i = 0; i < areArray.length; ++i) {
                if (areArray[i].gcr != n) continue;
                return n2;
            }
        }
        return null;
    }

    void aad(glt glt2) {
        int n = this.bco(glt2.ljz());
        if (glt2.lki() == null || glt2.lki().length == 0) {
            this.avrn.remove(n);
            this.ddm(n);
        } else {
            jrh jrh2 = new jrh(n, glt2.lkg(), glt2.lkh(), glt2.lki());
            this.avrn.put(n, jrh2);
        }
        this.avro.say();
        this.ckgi.say();
    }

    void fqm(int n) {
        if (n <= 0) {
            return;
        }
        for (Integer n2 : new ArrayList(this.avrn.keySet())) {
            are[] areArray;
            jrh jrh2 = (jrh)this.avrn.get(n2);
            are[] areArray2 = areArray = jrh2 == null ? null : jrh2.oqm();
            if (areArray == null) continue;
            ArrayList<are> arrayList = new ArrayList<are>();
            for (int i = 0; i < areArray.length; ++i) {
                if (areArray[i] == null || areArray[i].gcr == n) continue;
                arrayList.add(areArray[i]);
            }
            if (arrayList.size() == areArray.length) continue;
            if (arrayList.isEmpty()) {
                this.avrn.remove(n2);
                this.ddm(n2);
            } else {
                this.avrn.put(n2, new jrh(jrh2.lkf(), jrh2.lkg(), jrh2.lkh(), arrayList.toArray(new are[arrayList.size()])));
            }
            this.avro.say();
            this.ckgi.say();
            return;
        }
    }

    private void ddm(int n) {
        int n2;
        if (this.ajic == null) {
            return;
        }
        if (this.ajic.length == 0) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (n2 = 0; n2 < this.ajic.length; ++n2) {
            if (this.ajic[n2] == n) continue;
            arrayList.add(this.ajic[n2]);
        }
        this.ajic = new int[arrayList.size()];
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            this.ajic[n2] = (Integer)arrayList.get(n2);
        }
        this.avrk.say();
    }

    void aae(glt glt2) {
        int n = this.bco(glt2.ljz());
        jri jri2 = new jri(n, glt2.lkg(), glt2.lkh(), glt2.lkk());
        this.avrp.put(n, jri2);
        this.avrq.say();
    }

    void aaf(glt glt2) {
        arf arf2 = glt2.lkl();
        this.avrs.put(arf2.gcr, arf2);
        this.avrr.abt(arf2);
    }

    private int bco(String string) {
        String string2 = "r_" + string;
        return SFGamelogicInfo.sby().arm(string2);
    }

    private String ddn(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        return this.bcp(string);
    }

    private String bcp(String string) {
        return string.substring(2);
    }

    public nfo oqr() {
        return this.avrk;
    }

    public int[] lkd() {
        return this.ajic;
    }

    public nfo oqs() {
        return this.avrl;
    }

    public int[] lke() {
        return this.ajid;
    }

    public jrh ddo(int n) {
        return (jrh)this.avrn.get(n);
    }

    public nfo oqt() {
        return this.avro;
    }

    public nfo oqu() {
        return this.avrm;
    }

    public nfr oqv() {
        return this.avrr;
    }

    public jri ddp(int n) {
        return (jri)this.avrp.get(n);
    }

    public nfo oqw() {
        return this.avrq;
    }
}

