// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFTimeOfDay;

public class brm
extends brk {
    private final double mmu = 20.0;
    private static final boolean mmv = true;
    private boolean aih = true;
    private SFEnvironment mmw = null;
    private SFEnvironment mmx = null;
    private SFEnvironment mmy = null;
    private boolean mmz = false;
    private double mna;
    private double mnb = 20.0;
    private static final int cnbn = 600;
    private boolean cnbo = false;
    private boolean mnc = false;
    private boolean mnd = true;
    private aer mne;
    private brp mnf;
    private dvv mng;
    private dvo mnh;
    private dvw mni;
    private pze ccal;
    private pzf ccam;
    private fld mnj;
    private boolean mlc;
    public static final int ccan = 0;
    public static final int ccao = 1;
    public static final int ccap = 2;
    private int ccaq = 0;
    private boolean ccar = false;
    private double ccas = 0.0;
    private float ccat = -1.0f;
    private float ccau = 0.0f;
    private static final float ccav = 120.0f;
    private static final float ccaw = 0.25f;
    private static final float ccax = 1.0f;
    private static final String ccay = "lut_filmic_default.dds";
    private Map ccaz = null;
    private boolean ccba = false;
    private String ccbb = "";
    private static final float ccbc = 5.0f;
    private static final float ccbd = 7.0f;
    private static final float ccbe = 17.0f;
    private static final float ccbf = 19.0f;
    private static final String ccbg = "lut_tod_dawn.dds";
    private static final String ccbh = "lut_tod_day.dds";
    private static final String ccbi = "lut_tod_dusk.dds";
    private static final String ccbj = "lut_tod_night.dds";
    private String ccbk = "";
    private boolean ccbl = false;
    private static final String ccbm = brm.uiy();
    private static SFGUID cnbp = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n = this.abb(sFGameTime);
        if (this.aih) {
            if (SFDarkfallConfig.bplk && !SFDarkfallConfig.sal()) {
                this.evx();
                this.mnf.abd(sFGameTime);
            }
            this.ewy();
            this.aih = false;
            return;
        }
        if (!this.mlc) {
            if (this.ewz() && this.mnj != null) {
                this.aaa(this.mnj);
                this.mnj = null;
            }
            return;
        }
        this.eeg(n);
        SFTimeOfDay.fsh(n);
        if (!SFDarkfallConfig.bplk) {
            return;
        }
        if (!this.ccar) {
            this.acw(sFGameTime);
        } else {
            this.acx(sFGameTime);
        }
        super.doTick(sFGameTime);
        if (this.mnd) {
            this.mne.doTick(sFGameTime);
        }
        this.mnf.abd(sFGameTime);
        if (this.mnc && this.mmw != null) {
            this.mmw.axm(n);
            this.mnc = false;
        }
        if (this.mmw != null) {
            if (this.mkt) {
                this.mmw.ajg(this.mkt);
                this.mkt = false;
            }
            if (this.mmz) {
                this.mmw.ajf(false);
            }
            if (this.mnd) {
                this.mmw.axk(n);
            }
        }
        if (this.mmz) {
            this.mmx.ajf(false);
            this.abc(sFGameTime);
        }
        if (this.mmy != null && !this.mmz && this.mmy.ewc() == SFClientStateInfo.mod) {
            this.aaa(this.mmy, (float)this.mnb);
            this.mmy = null;
        }
    }

    private void ewx() {
    }

    private void ewy() {
        dvt dvt2 = new dvt();
        dvt2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(dvt2);
    }

    private void abc(SFGameTime sFGameTime) {
        Object object;
        brj brj2;
        brj brj3;
        int n;
        if (!this.mmz) {
            return;
        }
        if (sFGameTime.TotalTime > this.mna + this.mnb) {
            this.mmz = false;
            SFEnvironment sFEnvironment = this.mmw;
            this.mmw = this.mmx;
            this.mmx = sFEnvironment;
            this.mmw.ajf(true);
            this.mmx.ajf(false);
            ArrayList arrayList = ner.rzj();
            if (this.cnbo) {
                for (Object object2 : this.mmw.ewe()) {
                    if (!brm.aad((brj)object2)) continue;
                    arrayList.add(object2);
                }
            }
            this.mmw.ewb();
            int n2 = this.abb(sFGameTime);
            for (brj brj4 : arrayList) {
                int n3 = Math.max(brj4.ewo() - brj4.ewr(), 600);
                this.mmw.aaa(brj4.ewt(), brj4.ewq(), brj4.ewp(), n2, n3);
            }
            if (this.mmx != null) {
                this.mmo.remove(this.mmx.getGUID());
                this.MessageDelegator.aoi(this.mmx.getGUID());
                this.mmx = null;
            }
            return;
        }
        float f = (float)((sFGameTime.TotalTime - this.mna) / this.mnb);
        f = nhd.aax(f, 0.0f, 1.0f);
        Map map2 = null;
        if (this.mmw != null) {
            map2 = this.mmw.ewf();
            this.mmw.ajf(true);
        } else {
            map2 = ner.rzt();
        }
        Map map3 = this.mmx.ewf();
        int n4 = this.abb(sFGameTime);
        Iterator iterator = map2.keySet().iterator();
        while (iterator.hasNext()) {
            n = (Integer)iterator.next();
            brj3 = (brj)map2.get(n);
            brj2 = (brj)map3.get(n);
            if (this.cnbo && brm.aad(brj3)) continue;
            if (brj2 == null) {
                if (n4 > brj3.ewo()) {
                    brj3.aan(brj3.ewp());
                    this.mmw.aaa(brj3);
                    continue;
                }
                object = this.mmw.aaa(brj3, brj3.ews(), brj3.ewp(), f);
                if (object == null) continue;
                brj3.aan(object);
                this.mmw.aaa(brj3);
                continue;
            }
            object = null;
            object = this.mmw.aaa(brj3, brj3.eww(), brj2.eww(), f);
            brj3.aan(object);
            if (object == null) {
                this.aab(brj2);
                continue;
            }
            this.mmw.aaa(brj3);
        }
        iterator = map3.keySet().iterator();
        while (iterator.hasNext()) {
            n = (Integer)iterator.next();
            brj3 = (brj)map2.get(n);
            brj2 = (brj)map3.get(n);
            if (brj3 != null || this.cnbo && brm.aad(brj2)) continue;
            object = this.mmw.aaa(brj2, brj2.ews(), brj2.ewp(), f);
            if (object == null) {
                this.aab(brj2);
                continue;
            }
            brj2.aan(object);
            this.mmw.aaa(brj2);
        }
        this.mmw.ajf(false);
    }

    private static boolean aad(brj brj2) {
        if (brj2 == null || brj2.ewt() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE) {
            return false;
        }
        int n = brj2.ewq() & 0xFF;
        return n == 1 || n == 2;
    }

    private void aab(brj brj2) {
        if (brj2 == null || !(brj2.ewp() instanceof Boolean)) {
            return;
        }
        SFEnvironmentObjectTypes sFEnvironmentObjectTypes = brj2.ewt();
        if (sFEnvironmentObjectTypes != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM && sFEnvironmentObjectTypes != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN && sFEnvironmentObjectTypes != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW && sFEnvironmentObjectTypes != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SAND) {
            return;
        }
        if (brj2.ewp().equals(brj2.ews())) {
            return;
        }
        brj2.aan(brj2.ewp());
        this.mmw.aaa(brj2);
        brj2.aam(brj2.ewp());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1802: {
                if (!this.mlc) {
                    this.mnj = (fld)sFMessageBase;
                    break;
                }
                this.aaa((fld)sFMessageBase);
                break;
            }
            case 1803: {
                this.aaa((fli)sFMessageBase);
                break;
            }
            case 1804: {
                this.aaa((flg)sFMessageBase);
                break;
            }
            case 1805: {
                this.aaa((flr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(flr flr2) {
        if (flr2.ahqv == null) {
            return;
        }
        SFEnvironment sFEnvironment = flr2.ahqv;
        float f = flr2.ahqw;
        this.aaa(sFEnvironment, f);
    }

    private void aaa(SFEnvironment sFEnvironment, float f) {
        if (sFEnvironment == null) {
            return;
        }
        if (this.mmz) {
            this.mmy = sFEnvironment;
            return;
        }
        if (this.mmx != null) {
            this.mmo.remove(this.mmx.getGUID());
            this.MessageDelegator.aoi(this.mmx.getGUID());
            this.mmx = null;
        }
        this.mmx = sFEnvironment;
        this.mnb = f;
        this.cnbo = this.mmw != null && this.mmw.ewc() != 0 && sFEnvironment.ewc() != 0;
        this.mmz = true;
        this.mna = this.MessageDelegator.fcs().TotalTime;
        this.mmx.setGUID(this.MessageDelegator.kbu());
        if (!this.mmx.isInitialized()) {
            this.MessageDelegator.aaa(this.mmx);
        }
        if (!this.mnd) {
            this.mmw.axm(0);
            this.mmx.axm(0);
        } else {
            this.mmx.axl(this.abb(this.MessageDelegator.fcs()));
            if (!SFDarkfallConfig.bpix) {
                this.aab(this.mmx);
            }
        }
        this.mmo.add(this.mmx.getGUID());
        if (this.mmx.ewh() != SFEnvironment$AllowedEffects.RAIN && this.mmx.ewh() != SFEnvironment$AllowedEffects.SEASTORM && this.mng != null) {
            this.mng.att(false);
        }
        if (this.mmx.ewh() != SFEnvironment$AllowedEffects.SNOW && this.mni != null) {
            this.mni.atu(false);
        }
        if (this.mmx.ewh() != SFEnvironment$AllowedEffects.SANDSTORM && this.ccal != null) {
            this.ccal.bsz(false);
        }
        if (this.mmx.ewh() != SFEnvironment$AllowedEffects.SEASTORM && this.ccam != null) {
            this.ccam.bta(false);
        }
        if (this.mmw != null) {
            this.mmw.aaa(this.mmx.ewh());
        }
    }

    private void aaa(flg flg2) {
        boolean bl = flg2.ahhx;
        if (this.mnd != flg2.ahpc) {
            this.mnd = flg2.ahpc;
            if (!this.mnd && this.mne != null) {
                this.mne.ahx();
            }
        }
        if (bl == SFDarkfallConfig.bplk) {
            return;
        }
        SFDarkfallConfig.bplk = bl;
        if (this.mmw == null) {
            return;
        }
        if (!bl) {
            this.mmw.ewa();
        } else {
            this.mnc = true;
        }
    }

    private void aaa(fli fli2) {
        if (fli2.ahpl) {
            // empty if block
        }
    }

    private void aaa(fld fld2) {
        int n;
        nhv.aav(0, this.getClass().getSimpleName(), "handleClientUpdateMessage() : AreaID = " + fld2.ewc());
        SFEnvironment sFEnvironment = new SFEnvironment();
        sFEnvironment.axr(fld2.ewc());
        brs[] brsArray = fld2.lav();
        for (n = 0; n < brsArray.length; ++n) {
            brsArray[n].exg();
            sFEnvironment.aaa(brsArray[n]);
        }
        n = fld2.lay();
        if (n == SFEnvironment$AllowedEffects.NONE.ordinal()) {
            n = this.aac(brsArray);
        }
        sFEnvironment.axs(n);
        this.aaa(sFEnvironment, 20.0f);
        if (this.mnf != null) {
            this.mnf.exd();
        }
        this.eef(fld2.ewc());
    }

    private int aac(brs[] brsArray) {
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        for (int i = 0; i < brsArray.length; ++i) {
            brs brs2 = brsArray[i];
            if (brs2 == null) continue;
            SFEnvironmentObjectTypes sFEnvironmentObjectTypes = brs2.ewt();
            if (sFEnvironmentObjectTypes == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM && brs2.exi() == 1 && Boolean.TRUE.equals(brs2.anl())) {
                bl = true;
                continue;
            }
            if (sFEnvironmentObjectTypes == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN && brs2.exi() == 1 && Boolean.TRUE.equals(brs2.anl())) {
                bl2 = true;
                continue;
            }
            if (sFEnvironmentObjectTypes != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW || brs2.exi() != 1 || !Boolean.TRUE.equals(brs2.anl())) continue;
            bl3 = true;
        }
        if (bl) {
            return SFEnvironment$AllowedEffects.SEASTORM.ordinal();
        }
        if (bl2) {
            return SFEnvironment$AllowedEffects.RAIN.ordinal();
        }
        if (bl3) {
            return SFEnvironment$AllowedEffects.SNOW.ordinal();
        }
        return SFEnvironment$AllowedEffects.NONE.ordinal();
    }

    private void eef(int n) {
        try {
            String string = null;
            Map map2 = this.uiz();
            if (map2 != null) {
                string = (String)map2.get(n);
            }
            if (string == null || string.length() == 0) {
                string = ccay;
            }
            if (string.equals(this.ccbb)) {
                return;
            }
            met met2 = (met)this.MessageDelegator.cfr(14);
            met2.blt(this.getGUID());
            met2.blu(this.getGUID());
            met2.bjjq = 8;
            met2.bjjr = string;
            this.MessageDelegator.aab(met2);
            this.ccbb = string;
        }
        catch (Throwable throwable) {
            nhv.aav(4, this.getClass().getSimpleName(), "sendMoodLutForArea() : Failed to send mood LUT, skipping (weather/music update continues). " + String.valueOf(throwable));
        }
    }

    private static String uiy() {
        String string = System.getenv("DF_TOD_FORCE");
        if (string == null || string.length() == 0) {
            return null;
        }
        String string2 = string.trim().toLowerCase();
        if (string2.equals("dawn")) {
            return ccbg;
        }
        if (string2.equals("day")) {
            return ccbh;
        }
        if (string2.equals("dusk")) {
            return ccbi;
        }
        if (string2.equals("night")) {
            return ccbj;
        }
        nhv.aav(4, "SFEnvironmentManagerClient", "resolveTodForceOverrideLut() : Ignoring invalid DF_TOD_FORCE value [" + string + "]. Expected dawn|day|dusk|night.");
        return null;
    }

    private void eeg(int n) {
        try {
            String string = ccbm;
            if (string == null) {
                float f = (float)n / 3600.0f;
                if (f < 0.0f || f >= 24.0f) {
                    if (!this.ccbl) {
                        this.ccbl = true;
                        nhv.aav(4, this.getClass().getSimpleName(), "updateTimeOfDayLut() : Hour out of range [" + f + "] from GameTimeForThisDay = " + n + ". Falling back to day (warned once).");
                    }
                    string = ccbh;
                } else {
                    string = f >= 5.0f && f < 7.0f ? ccbg : (f >= 7.0f && f < 17.0f ? ccbh : (f >= 17.0f && f < 19.0f ? ccbi : ccbj));
                }
            }
            if (string.equals(this.ccbk)) {
                return;
            }
            met met2 = (met)this.MessageDelegator.cfr(14);
            met2.blt(this.getGUID());
            met2.blu(this.getGUID());
            met2.bjjq = 16;
            met2.bjjr = string;
            this.MessageDelegator.aab(met2);
            this.ccbk = string;
        }
        catch (Throwable throwable) {
            nhv.aav(4, this.getClass().getSimpleName(), "updateTimeOfDayLut() : Failed to send tod LUT, skipping (weather/music/mood update continues). " + String.valueOf(throwable));
        }
    }

    private Map uiz() {
        if (this.ccba) {
            return this.ccaz;
        }
        this.ccba = true;
        Map map2 = ner.rzk();
        try {
            ltx ltx2 = new ltx();
            List list = ltx2.qov();
            if (list != null) {
                for (dvf dvf2 : list) {
                    if (dvf2 == null || dvf2.ccek == null || dvf2.ccek.length() == 0 || dvf2.zoj == null) continue;
                    for (String string : dvf2.zoj) {
                        int n = SFDarkfallConfig.bqs(string.toLowerCase());
                        map2.put(n, dvf2.ccek);
                    }
                }
            }
        }
        catch (Throwable throwable) {
            nhv.aav(4, this.getClass().getSimpleName(), "getTileMoodLutMap() : Failed to load mood LUT map, defaulting all Areas to neutral. " + String.valueOf(throwable));
        }
        this.ccaz = map2;
        return this.ccaz;
    }

    @Override
    public void addRelation(dyr dyr2) {
        if (dyr2.ccb().equals(this.GUID) && !dyr2.ccc().equals(this.GUID)) {
            SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
            if (sFObject != null && sFObject instanceof dvk) {
                this.mmo.add(sFObject.getGUID());
            } else {
                nhv.aav(4, this.getClass().getName(), "addRelation() : Object-Type not SFEnvironmentObjectInterface! Object= " + String.valueOf(sFObject));
            }
        } else {
            String string = "Cannot add Relation for Object [" + String.valueOf(this.GUID) + "]. StartPoint doesnt have matching GUID, or Endpoint has matching GUID. The Relation is: " + String.valueOf(dyr2) + ".";
            nhv.aav(5, "spenefett.gamelogic.framework.object.logicobject.SFLogicObject", "addRelation() : " + string);
            assert (false) : string;
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private boolean ewz() {
        if (this.mlc) {
            return true;
        }
        dvk dvk2 = (dvk)this.MessageDelegator.aad(net.bpfn);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfm);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfh);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfi);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfk);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfj);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfo);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfl);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfp);
        if (dvk2 == null) {
            return false;
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfq);
        if (dvk2 == null) {
            return false;
        }
        this.mlc = true;
        return true;
    }

    private void acw(SFGameTime sFGameTime) {
        this.ccar = true;
        this.ccas = sFGameTime.TotalTime;
        this.ccat = -1.0f;
        this.ccau = 0.0f;
        switch (this.ccaq) {
            case 1: {
                if (this.mng != null) {
                    this.mng.att(false);
                }
                if (this.mni == null) break;
                this.mni.apw(0.25f);
                this.mni.atu(true);
                break;
            }
            case 2: {
                if (this.mni != null) {
                    this.mni.atu(false);
                }
                if (this.mng == null) break;
                this.mng.apv(0.5f);
                this.mng.att(true);
                break;
            }
            default: {
                if (this.mni != null) {
                    this.mni.atu(false);
                }
                if (this.mng == null) break;
                this.mng.att(false);
            }
        }
    }

    private void acx(SFGameTime sFGameTime) {
        if (this.ccaq != 1 || this.mni == null) {
            return;
        }
        if (!this.mni.jvc()) {
            this.mni.atu(true);
        }
        if (Math.abs(1.0f - this.ccat) > 0.01f) {
            this.ccat = 1.0f;
            this.mni.apw(1.0f);
        }
    }

    public float uja() {
        return this.ccau;
    }

    public void eeh(int n) {
        this.ccaq = n;
        this.ccar = false;
    }

    private SFObject abn(SFObject sFObject) {
        SFObject sFObject2 = this.MessageDelegator.aad(sFObject.getGUID());
        if (sFObject2 == null) {
            this.MessageDelegator.aaa(sFObject);
            return sFObject;
        }
        if (sFObject2.getClass() == sFObject.getClass()) {
            nhv.aav(3, "SFEnvironmentManagerClient", "registerEnvironmentObject() " + String.valueOf(sFObject.getGUID()) + " is still registered from the previous world (cluster transfer) - adopting it.");
            return sFObject2;
        }
        nhv.aav(5, "SFEnvironmentManagerClient", "registerEnvironmentObject() " + String.valueOf(sFObject.getGUID()) + " is registered as " + sFObject2.getClass().getName() + ", not " + sFObject.getClass().getName() + " - the environment will be incomplete until the next login.");
        return sFObject;
    }

    private void evx() {
        dvx dvx2 = new dvx();
        dvx2.setGUID(net.bpfo);
        this.abn(dvx2);
        assert (net.bpfl != null);
        dvs dvs2 = new dvs();
        dvs2.setGUID(net.bpfl);
        this.abn(dvs2);
        this.mnh = new dvo();
        this.mnh.setGUID(net.bpfn);
        this.mnh = (dvo)this.abn(this.mnh);
        dvp dvp2 = new dvp();
        dvp2.setGUID(net.bpfm);
        this.abn(dvp2);
        this.mng = new dvv();
        this.mng.setGUID(net.bpfp);
        this.mng = (dvv)this.abn(this.mng);
        this.mni = new dvw();
        this.mni.setGUID(net.bpfq);
        this.mni = (dvw)this.abn(this.mni);
        this.ccal = new pze();
        this.ccal.setGUID(net.ccgj);
        this.ccal = (pze)this.abn(this.ccal);
        this.ccam = new pzf();
        this.ccam.setGUID(net.ccgk);
        this.ccam = (pzf)this.abn(this.ccam);
        this.mnf = new brp();
        this.mnf.setGUID(net.bpfu);
        this.mnf = (brp)this.abn(this.mnf);
        if (cnbp != null && this.MessageDelegator.aad(cnbp) != null) {
            this.MessageDelegator.aoi(cnbp);
        }
        this.mne = new aer();
        this.mne.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.mne);
        cnbp = this.mne.getGUID();
        this.exa();
    }

    private void exa() {
        SFEnvironment sFEnvironment = new SFEnvironment();
        String string = "xml-files/object/environment/" + SFDarkfallConfig.bpzs;
        lty lty2 = new lty();
        lty2.aaa(string, sFEnvironment);
        sFEnvironment.ajf(true);
        sFEnvironment.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(sFEnvironment);
        this.mmo.add(sFEnvironment.getGUID());
        this.mmw = sFEnvironment;
        this.aab(sFEnvironment);
    }

    private void exb() {
        SFEnvironment sFEnvironment = new SFEnvironment();
        String string = "xml-files/object/environment/human_cloudy.xml";
        lty lty2 = new lty();
        lty2.aaa(string, sFEnvironment);
        sFEnvironment.ajf(true);
        sFEnvironment.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(sFEnvironment);
        this.mmo.add(sFEnvironment.getGUID());
        this.mmx = sFEnvironment;
        brt brt2 = null;
        brt2 = new brt();
        brt2.axw(57600);
        brt2.axx(360);
        brt2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brt2.axy(1);
        brt2.ajj(true);
        sFEnvironment.aaa(brt2);
        brt2 = new brt();
        brt2.axw(68400);
        brt2.axx(360);
        brt2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brt2.axy(1);
        brt2.ajj(false);
        sFEnvironment.aaa(brt2);
    }

    private void aab(SFEnvironment sFEnvironment) {
        Object var2_2 = null;
    }
}

