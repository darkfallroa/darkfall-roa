// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class czz
extends czk {
    public static final double tae = 60.0;
    public Map taf = ner.rzk();
    private Map tag = ner.rzk();
    private Map tah = ner.rzk();
    private Map tai = ner.rzk();
    private double taj = 0.0;
    private double tak = 0.0;
    private czt tal;
    private czw tam;
    private czm tan;
    private czn rbj;
    private czs rxp;
    private String rah;
    private SFGUID tao;
    private List tap = ner.rzj();
    private static cvz rxw = null;
    private czy taq = null;
    private boolean tar = false;
    private boolean tas = false;
    private int nhc = 1;
    private Map jps = ner.rzk();

    public czz() {
        if (rxw == null) {
            luf luf2 = new luf();
            rxw = luf2.bib("houseupgradedefinitions.xml");
            assert (rxw != null);
        }
    }

    public void aaa(czt czt2) {
        this.tal = czt2;
        assert (this.rbj != null);
        assert (this.rxp != null);
        this.rah = this.tal.hxo();
        if (czt2.hxr().usesControlPlatformCapture()) {
            this.tan.acn(czt2.hxn());
        } else {
            this.tan.acn(ner.rzj());
        }
        this.rbj.aac(czt2.hxl());
        this.rxp.aco(czt2.hxm());
    }

    public void aaa(czy czy2) {
        assert (this.hye() != null);
        czy2.fid = this.hye();
        czy2.FileName = this.tal.hxp();
        this.rbj.aaa(czy2);
        this.rxp.aaa(czy2);
    }

    public void aab(czy czy2) {
        this.taq = czy2;
    }

    public int hvv() {
        return this.rxp.hvv();
    }

    public int hvu() {
        return this.rxp.hvu();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.tan = new czm(this);
        this.rbj = new czn(this);
        this.rxp = new czs(this);
        this.tan.setGUID(this.MessageDelegator.kbu());
        this.rbj.setGUID(this.MessageDelegator.kbu());
        this.rxp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.tan);
        this.MessageDelegator.aaa(this.rbj);
        this.MessageDelegator.aaa(this.rxp);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.rbj != null) {
            this.MessageDelegator.aoi(this.rbj.getGUID());
            this.rbj = null;
        }
        if (this.rxp != null) {
            this.MessageDelegator.aoi(this.rxp.getGUID());
            this.rxp = null;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object22;
        Iterator iterator;
        super.doTick(sFGameTime);
        if (this.taq != null) {
            if (!this.tar && this.rbj.hvo()) {
                this.tar = true;
                this.rbj.aab(this.taq);
            }
            if (!this.tas && this.rxp.hxf()) {
                this.tas = true;
                this.rxp.aab(this.taq);
            }
            if (this.tas && this.tar) {
                this.taq = null;
            }
        }
        if (!this.tag.isEmpty()) {
            iterator = this.tag.entrySet().iterator();
            while (iterator.hasNext()) {
                dae dae2;
                object22 = iterator.next();
                object = (dad)object22.getKey();
                double d = (Double)object22.getValue();
                if (!(sFGameTime.TotalTime > d)) continue;
                this.taf.remove(((dad)object).boo());
                if (((dad)object).azj() != null && (dae2 = this.azl(((dad)object).azj())) != null) {
                    dae2.azp(((dad)object).boo());
                    if (!dae2.evk()) {
                        this.tan.aab(dae2);
                        this.tah.remove(dae2.azj());
                    }
                }
                iterator.remove();
            }
        }
        if (this.ehz() && !this.hyb().usesDamageBasedCapture() && sFGameTime.TotalTime >= this.tak) {
            this.tak = sFGameTime.TotalTime + 1.0;
            iterator = this.tah.entrySet().iterator();
            while (iterator.hasNext()) {
                object22 = (dae)iterator.next().getValue();
                if (!((dae)object22).evk()) {
                    this.tan.aab((dae)object22);
                    iterator.remove();
                    continue;
                }
                ((dae)object22).hyq();
            }
        }
        if (sFGameTime.TotalTime >= this.taj && !this.hyb().usesDamageBasedCapture()) {
            this.taj = sFGameTime.TotalTime + 10.0;
            for (Object object22 : this.taf.keySet()) {
                object = (ery)this.MessageDelegator.aap(12812, this.GUID, (SFGUID)object22);
                this.MessageDelegator.abd((SFMessageBase)object);
            }
        }
    }

    private void amw(SFGUID sFGUID) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        this.MessageDelegator.abd(ery2);
        this.azh(sFGUID);
    }

    public void azh(SFGUID sFGUID) {
        gpk gpk2 = (gpk)this.MessageDelegator.aap(524, this.GUID, sFGUID);
        gpk2.csu(1);
        gpk2.ayi(!this.ehz());
        this.MessageDelegator.abd(gpk2);
    }

    public void azi(SFGUID sFGUID) {
        if (this.hyb().usesDamageBasedCapture()) {
            return;
        }
        if (!this.tam.acf(sFGUID, this.getGUID())) {
            this.azj(sFGUID);
        }
        this.amw(sFGUID);
    }

    private void azj(SFGUID sFGUID) {
        dad dad2 = (dad)this.taf.get(sFGUID);
        if (dad2 == null) {
            dad2 = new dad(sFGUID);
        }
        this.tag.remove(dad2);
        this.taf.put(dad2.boo(), dad2);
    }

    public void aad(erz erz2) {
        dad dad2 = (dad)this.taf.get(erz2.aej());
        if (dad2 == null) {
            return;
        }
        if (!erz2.bla()) {
            dae dae2;
            this.taf.remove(erz2.aej());
            if (erz2.azj() != null && (dae2 = this.azl(erz2.azj())) != null) {
                dae2.azp(dad2.boo());
            }
            return;
        }
        SFGUID sFGUID = dad2.azj();
        dad2.azo(erz2.azj());
        dad2.bmn(erz2.axk());
        dad2.akn(erz2.avw() + " " + erz2.avy());
        dad2.apy(erz2.ayv());
        dad2.afb(erz2.aqf());
        if (erz2.auz() != null) {
            dad2.ahp(erz2.auz());
            dad2.acy(erz2.awc());
        }
        if (sFGUID == null && dad2.azj() != null) {
            this.aac(dad2);
        }
        if (sFGUID != null && dad2.azj() == null) {
            this.aaa(sFGUID, dad2);
        }
        if (sFGUID != null && dad2.azj() != null && !sFGUID.equals(dad2.azj())) {
            this.aaa(sFGUID, dad2);
            this.aac(dad2);
        }
    }

    public void aca(SFGUID sFGUID, int n) {
        if (this.hyb().usesDamageBasedCapture()) {
            return;
        }
        if (!this.rbj.ehz()) {
            this.gyp();
            return;
        }
        if (sFGUID == null) {
            return;
        }
        this.tai.put(sFGUID, n);
        if (n >= 1200) {
            dae dae2 = this.azl(sFGUID);
            if (dae2 == null || !dae2.evk()) {
                return;
            }
            SFGUID sFGUID2 = dae2.hyt();
            String string = "";
            if (this.taf.containsKey(sFGUID2)) {
                string = ((dad)this.taf.get(sFGUID2)).awb();
            } else {
                for (SFGUID sFGUID3 : dae2.hyr()) {
                    if (!this.taf.containsKey(sFGUID3)) continue;
                    sFGUID2 = sFGUID3;
                    string = ((dad)this.taf.get(sFGUID2)).awb();
                }
            }
            this.rbj.aaa(dae2, sFGUID2, string);
            for (dae dae3 : this.tah.values()) {
                dae3.hyp();
            }
            for (dad dad2 : this.tag.keySet()) {
                this.taf.remove(dad2.boo());
            }
            this.gyp();
        }
    }

    public void gyp() {
        this.tai.clear();
        this.tag.clear();
        for (dae dae2 : this.tah.values()) {
            dae2.hyp();
        }
    }

    public void apu(boolean bl) {
        this.tan.apu(bl);
    }

    public boolean ehz() {
        return this.tan != null && this.rbj.ehz();
    }

    public boolean gyj() {
        return this.tai != null && this.tai.size() > 0;
    }

    public void aaa(SFGUID sFGUID, int n, int n2, boolean bl, int n3, int n4, int n5, int n6, float f) {
        eta eta2 = (eta)this.MessageDelegator.aap(12838, this.GUID, sFGUID);
        eta2.rah = this.rbj.eqq();
        eta2.nxv = n;
        eta2.afzr = n2;
        eta2.dlx = bl;
        eta2.afzs = n3;
        eta2.sxg = n4;
        eta2.sxh = n5;
        eta2.afzt = n6;
        eta2.tbe = f;
        this.MessageDelegator.abd(eta2);
    }

    void azk(SFGUID sFGUID) {
        if (this.hyb().usesDamageBasedCapture()) {
            return;
        }
        dad dad2 = (dad)this.taf.get(sFGUID);
        if (dad2 == null) {
            return;
        }
        if (this.ehz()) {
            dad2.apx(true);
            this.tag.put(dad2, this.MessageDelegator.fcs().TotalTime + 60.0);
        } else {
            this.taf.remove(sFGUID);
        }
    }

    public dae azl(SFGUID sFGUID) {
        return (dae)this.tah.get(sFGUID);
    }

    public Map hxw() {
        return this.tah;
    }

    public final czm hxx() {
        return this.tan;
    }

    public Map hxy() {
        return this.tai;
    }

    public int azm(SFGUID sFGUID) {
        if (sFGUID == null) {
            return 0;
        }
        Integer n = (Integer)this.tai.get(sFGUID);
        return n == null ? 0 : n;
    }

    public final czw hxz() {
        return this.tam;
    }

    public final void aaa(czw czw2) {
        this.tam = czw2;
    }

    public Map hya() {
        return this.taf;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7193: {
                this.aac((gja)sFMessageBase);
                break;
            }
            case 7192: {
                this.aad((gjh)sFMessageBase);
                break;
            }
            case 12813: {
                this.aad((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final SFPlayerVillageType hyb() {
        return this.tal != null ? this.tal.hxr() : SFPlayerVillageType.UNKNOWN_VILLAGE;
    }

    public final String hyc() {
        return this.rah;
    }

    public final void apn(String string) {
        this.rah = string;
    }

    public List hyd() {
        return this.tap;
    }

    public void acr(List list) {
        this.tap = list;
    }

    public final SFGUID hye() {
        return this.tao;
    }

    public final void azn(SFGUID sFGUID) {
        this.tao = sFGUID;
    }

    protected static final cvz hyf() {
        return rxw;
    }

    protected static final void aab(cvz cvz2) {
        rxw = cvz2;
    }

    private void aac(dad dad2) {
        SFGUID sFGUID = dad2.azj();
        if (sFGUID == null) {
            return;
        }
        dae dae2 = (dae)this.tah.get(sFGUID);
        if (dae2 == null) {
            dae2 = new dae(sFGUID, this);
        }
        dae2.aad(dad2);
        this.tah.put(sFGUID, dae2);
    }

    private void aaa(SFGUID sFGUID, dad dad2) {
        dae dae2 = (dae)this.tah.get(sFGUID);
        if (dae2 != null) {
            dae2.aae(dad2);
            if (!dae2.evk()) {
                this.tan.aab(dae2);
                this.tah.remove(sFGUID);
            }
        }
    }

    private final void aac(gja gja2) {
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.aae(SFPersistenceStorableCategory.PLAYER_VILLAGE);
        gjg2.fox = this.hye().getObjectSpaceGUID();
        gjg2.Sequence = 0;
        mct mct2 = new mct();
        mct2.fid = this.hye();
        mct2.bjds = new czy();
        this.aaa(mct2.bjds);
        gjg2.fus = mct2;
        gjg2.nhn = this.nhc;
        this.jps.put(this.nhc, gja2);
        this.MessageDelegator.abc(gjg2);
    }

    private final void aad(gjh gjh2) {
        gja gja2 = (gja)this.jps.remove(gjh2.nhn);
        if (gja2 == null) {
            nhv.aav(5, "SFPlayerVillageServer", "handlePersistenceManagerStoreObjectResponse: Couldn't find save request for tag " + gjh2.nhn);
            assert (false);
            return;
        }
        gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
        gjb2.nhn = gja2.nhn;
        gjb2.agf = gjh2.agf;
        this.MessageDelegator.abc(gjb2);
    }

    public List hxt() {
        return this.tal.hxt();
    }

    public SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig hxu() {
        return this.tal.hxu();
    }

    public int hxv() {
        return this.tal.hxv();
    }
}

