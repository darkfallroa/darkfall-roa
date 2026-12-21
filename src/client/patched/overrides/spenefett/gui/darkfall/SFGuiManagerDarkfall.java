// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFMessageGuiPersist;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForConquest;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl;
import spenefett.gui.framework.SFItemInteractionDispatcher;
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFGuiManagerDarkfall
extends lhs
implements ndu {
    public static SFGuiManagerDarkfall aoff;
    private static final int aofg = 100;
    private static final String aofh = "xml-files/client/gui/gui_config.xml";
    public final lid aofi;
    public final nfo aofj = new nfo();
    private final nfo aofk = new nfo();
    public final nfo aofl = new nfo();
    private final Map aofm = new HashMap();
    public final hog aofn = new hog();
    private final String[] aofo;
    public final Random aofp = new Random();
    public final jqm aofq;
    public final jjx aofr;
    public final jmy aofs;
    public final jpf aoft;
    public final jpv aofu;
    public final sfv crkk;
    public final jno aofv;
    public final joh aofw;
    public final jok aofx;
    public final jon aofy;
    public final SFManagerForCharacter aofz;
    public final jrd aoga;
    public final jrj aogb;
    public final jnm aogc;
    public final jrg aogd;
    public final jrl aoge;
    public final qeo cedu;
    public final qep cedv;
    public final qeq cedw;
    public final jqb aogf;
    public final jnv aogg;
    public final jqw aogh;
    public final jmv aogi;
    public final jpb aogj;
    public final jmq aogk;
    public final jpo aogl;
    public final SFManagerForCitybuilding aogm;
    public final SFManagerForTerritoryControl aogn;
    public final qcv cdri;
    public final jqd aogo;
    public final jpz aogp;
    public final rde clkq;
    public final sgm crkl;
    public final sgq crkm;
    public final jjq aogq;
    public final jju aogr;
    public final jnk aogs;
    public final sgg crkn;
    public final jqs aogt;
    public final sgo crko;
    public final qwe cjjs;
    public final jmc aogu;
    public final jns aogv;
    public final jjs aogw;
    public final jps aogx;
    public final jqg aogy;
    public final qas cctp;
    public final qsp chmt;
    public final qau cctq;
    public final qaw cctr;
    public final jqp aogz;
    public final jlx aoha;
    public final jpj aohb;
    public final sgb crkp;
    public final jml aohc;
    public final ras ckrn;
    public final SFManagerForConquest aohd;
    public final jqk aohe;
    public final jnc aohf;
    public final jos aohg;
    public final qlw cezh;
    public final qlt cezi;
    public final lms aohh;
    private final ndk aohi = new hsi(this);
    private final ndk aohj = new hst(this);
    private final ndk aohk = new hte(this);
    private final ndk aohl = new htj(this);
    private final ndk aohm = new htk(this);
    private final ndk aohn = new htl(this);
    private final ndk cgzb = new htm(this);
    private final ndf aoho = new htn(this);
    private final ndf aohp = new hto(this);
    private final ndf aohq = new hsj(this);
    private final ndf aohr = new hsk(this);
    private final ndf aohs = new hsl(this);
    private final ndf aoht = new hsm(this);
    private final ndf aohu = new hsn(this);
    private final ndf chjb = new hso(this);
    private final ndf aohv = new hsp(this);
    private final ndf crkq = new hsq(this);
    private final ndf aohw = new hsr(this);
    private final ndf aohx = new hss(this);
    private final ndf aohy = new hsu(this);
    private final ndf aohz = new hsv(this);
    private final ndf aoia = new hsw(this);
    private final ndf aoib = new hsx(this);
    private final ndf aoic = new hsy(this);
    private final ndf aoid = new hsz(this);
    private final ndf aoie = new hta(this);
    private final ndf aoif = new htb(this);
    private final ndf aoig = new htc(this);
    private final ndf aoih = new htd(this);
    private final ndf aoii = new htf(this);
    private final ndf aoij = new htg(this);
    private final lmh aoik = new hth(this);
    private final lmh clqe = new hti(this);
    public final ndv aoil = new qpq(this);
    private final ndk aoim = new qsb(this);
    public final ndv aoin = new rdp(this);
    public ndg aoio;
    private nkq aoip;
    public boolean aoiq;
    public int aoir;
    public jzh aois;
    public hka aoit;
    public String ahxy;
    public ndf aoiu;
    public ndf aoiv;
    private int aoiw;
    private boolean dvo;

    public void wha() {
        hsc hsc2 = this.aofz.whb();
        if (hsc2 != null) {
            this.aofz.aav((hrv)hsc2);
        }
    }

    public SFGuiManagerDarkfall(SFGUID sFGUID, nda nda2, nde nde2, lnd lnd2, lms lms2, SFApplicationWindow sFApplicationWindow, lmc lmc2, njj njj2, njj njj3, lid lid2, SFGUID sFGUID2, int n, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5, SFGUID sFGUID6, SFGUID sFGUID7, SFGUID sFGUID8, String[] stringArray, boolean bl) {
        super(sFGUID, nda2, nde2, lnd2, sFApplicationWindow, lmc2, njj2, njj3);
        aoff = this;
        this.aofi = lid2;
        this.aofi.pyi();
        this.aofo = stringArray;
        this.aohh = lms2;
        this.dvo = bl;
        this.aofn.mco().bqe(SFDarkfallConfig.bpim);
        this.aofy = new jon(njj2, nda2, sFGUID3, sFGUID7, sFGUID8, nde2);
        this.aofz = new SFManagerForCharacter(this, njj2, this.aofy, nda2, sFGUID2, n, sFGUID3, sFGUID4, sFGUID5, sFGUID6, sFGUID7, sFGUID8);
        this.aoga = new jrd(njj2, this, n);
        this.aogb = new jrj(this, njj2, sFGUID2, n);
        this.aogc = new jnm(this, njj2, n);
        this.aogd = new jrg(this, njj2, sFGUID2, n);
        this.aoge = new jrl(this, njj2, sFGUID2, n);
        this.cedu = new qeo(this, njj2, sFGUID2, n);
        this.cedv = new qep(this, njj2, sFGUID2, n);
        this.cedw = new qeq(this, njj2, sFGUID2, n);
        this.aogf = new jqb(njj2);
        this.aofq = new jqm(njj2, this.aofy);
        this.aofr = new jjx(njj2, this.aofy.avfe);
        this.aofs = new jmy(njj2, this.aofz, this.aofr, this.aofy);
        this.aoft = new jpf(this, njj2, this.aofz, this.aofy);
        this.aofu = new jpv(njj2, this.aofz, this.aofr);
        this.crkk = new sfv(this);
        this.aofv = new jno(njj2, this.aofz, this.aofr);
        this.aofw = new joh(njj2);
        this.aofx = new jok(njj2, this.aofy, this.aofz);
        this.aogh = new jqw(this.aofz, this.bcat);
        this.aogg = new jnv(this.aofz, this.bcat);
        this.aogi = new jmv(njj2, this.aofz);
        this.aogj = new jpb(njj2, this.aofz);
        this.aogk = new jmq(njj2);
        this.aogl = new jpo(njj2, this.aofz);
        this.aogm = new SFManagerForCitybuilding(njj2, this.aofz);
        this.aogn = new SFManagerForTerritoryControl(njj2, this.aofz);
        this.cdri = new qcv(njj2);
        this.aogo = new jqd(njj2);
        this.aogp = new jpz(njj2);
        this.clkq = new rde(njj2);
        this.crkl = new sgm(njj2);
        this.crkm = new sgq(njj2);
        this.aogq = new jjq(njj2, this);
        this.aogr = new jju(njj2);
        this.aogs = new jnk(this, njj2);
        this.crkn = new sgg(this, njj2);
        this.aogt = new jqs(this, njj2);
        this.cjjs = new qwe(this, njj2);
        this.aogu = new jmc(njj2);
        this.aogv = new jns(njj2);
        this.aogw = new jjs(njj2);
        this.aogx = new jps(this, sFGUID2);
        this.aogy = new jqg(this, njj2);
        this.cctp = new qas(this, njj2);
        this.chmt = new qsp(this, njj2);
        this.cctq = new qau(this, njj2);
        this.cctr = new qaw(this, njj2);
        this.aogz = new jqp(this);
        this.aoha = new jlx(this, njj2);
        this.aohb = new jpj(this, njj2);
        this.crkp = new sgb(this, njj2);
        this.aohc = new jml(this, njj2);
        this.ckrn = new ras(this, njj2);
        this.aohd = new SFManagerForConquest(njj2, nde2);
        this.crko = new sgo(this, nde2);
        this.aohe = new jqk(this, njj2);
        this.aohf = new jnc(this, njj2, this.aofz, n);
        this.aohg = new jos(njj2);
        this.cezh = new qlw(njj2);
        this.cezi = new qlt(njj2);
        this.aoip = new nkq(this.bcam, true);
        this.aoip.aiw(1.0);
        this.bal(true);
        fpy fpy2 = (fpy)this.bcar.btqa.atl(2575);
        fpy2.aal(net.bpct);
        fpy2.bfa(net.bpbx);
        fpy2.ahxz = null;
        fpy2.ahxl = false;
        this.bcar.btqb.aah((Object)fpy2);
        fpy2 = (fpm)this.bcar.btqa.atl(2576);
        fpy2.aal(net.bpct);
        fpy2.bfa(net.bpby);
        fpy2.ahxk = null;
        fpy2.ahxl = false;
        this.bcar.btqb.aah((Object)fpy2);
        this.mlk();
        this.mli();
        assert (this.aois != null);
        this.bbe(true);
    }

    public final String mku() {
        assert (this.pyb());
        assert (this.ahxy != null);
        return this.ahxy;
    }

    public final void mkv() {
    }

    public final void mkw() {
    }

    public final void mkx() {
        SFVector3 sFVector3 = this.aofz.obb();
        sFVector3.x += this.asu(20.0f);
        sFVector3.y += this.asu(20.0f);
        sFVector3.z += this.asu(20.0f);
        this.bcar.btqb.aah((Object)SFGuiMarkerRequestMessage.aaa((ndj)this.bcar.btqa, (SFGUID)this.bcan, (SFGUID)this.bcao.lwl(), (nlg)new nly("Test"), (nkh)new nkh(16, 16, "gui/button/tree_expand_normal.dds"), (SFVector3)sFVector3, (float)0.0f, (SFVector2)new SFVector2(1.0f, 1.0f), (String)"", (int)SFRaceAlliance.UNKNOWN.ordinal()));
    }

    private float asu(float f) {
        return this.aofp.nextFloat() % (f * 2.0f) - f;
    }

    public final jzh mky() {
        return this.aois;
    }

    public final SFGuiDarkfall mkz() {
        return (SFGuiDarkfall)this.aois;
    }

    public final boolean mla() {
        return this.dvo;
    }

    public final ndi mlb() {
        return this.aofj;
    }

    public final ndi mlc() {
        return this.aofk;
    }

    public final ndi mld() {
        assert (this.pyb());
        return this.aofl;
    }

    public final void aaa(boolean bl, hka hka2) {
        assert (this.pyb());
        if (bl) {
            assert (this.aoit == null);
            this.aoit = hka2;
        } else {
            assert (this.aoit == hka2);
            this.aoit = null;
        }
    }

    public final void aaa(nlg nlg2, String string) {
        assert (this.pyb());
        euj euj2 = (euj)this.bcar.btqa.atl(2305);
        euj2.bfa(net.bpdb);
        euj2.agbe = new nlg[]{nlg2};
        euj2.jtj = string;
        this.bcar.btqb.aah((Object)euj2);
    }

    public final void aaa(nlg[] nlgArray, SFChatConstants.ChatNotificationType chatNotificationType) {
        euj euj2 = (euj)this.bcar.btqa.atl(2305);
        euj2.bfa(net.bpdb);
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray;
        this.bcar.btqb.aah((Object)euj2);
    }

    public final void aad(String string, String string2, String string3) {
        assert (this.pyb());
        this.bcar.btqb.aah((Object)eua.aaa((ndj)this.bcar.btqa, (SFGUID)net.bpda, (String)string, (String)string2, (String)string3));
    }

    public final String[] mle() {
        assert (this.pyb());
        String[] stringArray = new String[this.aofo.length];
        System.arraycopy(this.aofo, 0, stringArray, 0, stringArray.length);
        return stringArray;
    }

    public final void vkd() {
        this.aac(SFPersistentStore.Direction.OUTPUT);
        if (this.aois != null) {
            this.aois.aad(SFPersistentStore.Direction.OUTPUT);
        }
    }

    public final void mlf() {
        assert (this.pyb());
        this.vkd();
        fsk fsk2 = (fsk)new ekn().chs(2818);
        fsk2.bfa(net.bpbg);
        fsk2.aal(this.aofz.aumn);
        fsk2.agur = lnj.bdvo;
        fsk2.aicl = true;
        this.bcar.btqb.aah((Object)fsk2);
    }

    public final void agb(int n, int n2) {
        assert (this.pyb());
        this.bcar.btqb.aah((Object)euf.aab((ndj)this.bcar.btqa, (SFGUID)net.bpdb, (int)n, (int)n2));
    }

    public final boolean mlg() {
        assert (this.pyb());
        return this.aofn.mcp().sse();
    }

    public final void aaa(boolean bl, ndg ndg2) {
        assert (this.pyb());
        if (bl) {
            assert (this.aoio == null) : this.aoio;
            this.aoio = ndg2;
        } else {
            assert (this.aoio == ndg2) : this.aoio;
            this.aoio = null;
        }
    }

    public final void aaa(hsc hsc2, boolean bl) {
        this.bcar.btqb.aah((Object)fvw.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, null, null, (int)-1, (int)-1, (boolean)bl, (boolean)false));
    }

    public final void aac(hsc hsc2) {
        if (hsc2 == null) {
            return;
        }
        this.bcar.btqb.aah((Object)fvw.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, null, null, (int)-1, (int)-1, (boolean)true, (boolean)true));
    }

    public final void mlh() {
        this.bcar.btqb.aah((Object)fus.aan((ndj)this.bcar.btqa, (SFGUID)this.aofz.aumn));
    }

    public final void aaa(hsc hsc2, SFComponentInventory sFComponentInventory, int n, boolean bl) {
        this.bcar.btqb.aah((Object)fvw.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (SFGUID)sFComponentInventory.aqzq.aoly.aobr, (SFGUID)sFComponentInventory.aqzq.aolx.aoly.aobr, (int)n, (int)-1, (boolean)bl, (boolean)false));
    }

    public final void aaa(hsc[] sFGUID, SFComponentInventory sFComponentInventory, SFPoint[] sFPointArray) {
        SFGUID[] sFGUIDArray = new SFGUID[((hsc[])sFGUID).length];
        int n = 0;
        for (hsc hsc2 : sFGUID) {
            sFGUIDArray[n] = hsc2.aobr;
            ++n;
        }
        SFGUID sFGUID2 = null;
        SFGUID sFGUID3 = null;
        if (sFComponentInventory != null) {
            sFGUID2 = sFComponentInventory.aqzq.aoly.aobr;
            sFGUID3 = sFComponentInventory.aqzq.aolx.aoly.aobr;
        }
        fuv fuv2 = (fuv)this.chs(8012);
        fuv2.bfa(sFGUID[0].mjy());
        fuv2.zbe = sFGUID[0].mjx();
        fuv2.aigu = sFGUIDArray;
        fuv2.zbf = sFGUID2;
        fuv2.aigv = sFGUID3;
        this.aaa((SFMessageBase)fuv2);
    }

    public final void aaa(hsc hsc2, SFComponentInventory sFComponentInventory) {
        this.aaa(hsc2, sFComponentInventory, null, -1, false);
    }

    public final void aaa(hsc hsc2, SFComponentInventory sFComponentInventory, SFPoint sFPoint, int n, boolean bl) {
        int n2;
        if (sFPoint == null) {
            n2 = -1;
        } else {
            n2 = ++this.aoiw;
            htp htp2 = new htp(sFComponentInventory, n2, sFPoint);
            this.aofm.put(new Integer(n2), htp2);
        }
        this.bcar.btqb.aah((Object)fvw.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (SFGUID)sFComponentInventory.aqzq.aoly.aobr, (SFGUID)sFComponentInventory.aqzq.aolx.aoly.aobr, (int)n, (int)n2, (boolean)bl, (boolean)false));
    }

    public final void aaa(hsc hsc2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.bcar.btqb.aah((Object)fvw.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (SFGUID)sFGUID, (SFGUID)sFGUID2, (int)-1, (int)-1, (boolean)true, (boolean)false));
    }

    public final boolean aab(hsc hsc2, hsc hsc3) {
        if (hsc2.mjx().equals((Object)hsc3.aobr)) {
            return false;
        }
        this.bcar.btqb.aah((Object)fvw.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (SFGUID)hsc3.aobr, (SFGUID)hsc3.mjy(), (int)-1, (int)-1, (boolean)true, (boolean)false));
        return true;
    }

    public final void aaa(hsc hsc2, int n, SFComponentInventory sFComponentInventory, int n2, SFPoint sFPoint, int n3) {
        int n4;
        if (n == 0) {
            this.aaa(hsc2, sFComponentInventory, sFPoint, n3, true);
            return;
        }
        if (sFPoint == null) {
            n4 = -1;
        }
        n4 = ++this.aoiw;
        htp htp2 = new htp(sFComponentInventory, n4, sFPoint);
        this.aofm.put(new Integer(n4), htp2);
        this.bcar.btqb.aah((Object)fwb.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (int)2, (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (int)n, (int)n2, (int)n3, (SFGUID)sFComponentInventory.aqzq.aolx.aoly.aobr, (SFGUID)sFComponentInventory.aqzq.aoly.aobr, null, (int)n4));
    }

    public final void aaa(hsc hsc2, int n, SFComponentInventory sFComponentInventory, int n2, SFPoint sFPoint) {
        if (n == 0) {
            this.aac(hsc2);
            return;
        }
        int n3 = -1;
        this.bcar.btqb.aah((Object)fwb.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (int)16, (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (int)n, (int)n2, (int)-1, (SFGUID)sFComponentInventory.aqzq.aolx.aoly.aobr, (SFGUID)sFComponentInventory.aqzq.aoly.aobr, null, (int)n3));
    }

    public final void aaa(hsc hsc2, int n, int n2) {
        if (n == 0) {
            this.aaa(hsc2, true);
            return;
        }
        this.bcar.btqb.aah((Object)fwb.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (int)4, (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (int)n, (int)n2, (int)-1, null, null, null, (int)-1));
    }

    public final void aac(hsc hsc2, hsc hsc3) {
        if (LocalInventoryStack.deferSameBag(this, hsc2, hsc3)) {
            return;
        }
        this.bcar.btqb.aah((Object)fwb.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (int)1, (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (int)0, (int)0, (int)-1, (SFGUID)hsc3.mjy(), (SFGUID)hsc3.mjx(), (SFGUID)hsc3.aobr, (int)-1));
    }

    public final void aaa(hsc[] hscArray, hsc hsc2) {
        SFGUID[] sFGUIDArray = new SFGUID[hscArray.length];
        SFGUID sFGUID = hscArray[0].mjy();
        for (int i = 0; i < hscArray.length; ++i) {
            sFGUIDArray[i] = hscArray[i].aobr;
            if (sFGUID == hscArray[i].mjy()) continue;
            return;
        }
        fwb fwb2 = (fwb)this.bcar.btqa.atl(7969);
        fwb2.rjq = 32;
        fwb2.bfa(sFGUID);
        fwb2.zbe = sFGUID;
        fwb2.aiin = sFGUIDArray;
        fwb2.aiip = hsc2.aobr;
        fwb2.aigv = hsc2.mjy();
        fwb2.zbf = hsc2.mjx();
        this.bcar.btqb.aah((Object)fwb2);
    }

    public final void aaa(hsc hsc2, int n, hsc hsc3, int n2) {
        if (n == 0) {
            this.aac(hsc2, hsc3);
            return;
        }
        this.bcar.btqb.aah((Object)fwb.aaa((ndj)this.bcar.btqa, (SFGUID)hsc2.mjy(), (int)8, (SFGUID)hsc2.mjx(), (SFGUID)hsc2.aobr, (int)n, (int)n2, (int)-1, (SFGUID)hsc3.mjy(), (SFGUID)hsc3.mjx(), (SFGUID)hsc3.aobr, (int)-1));
    }

    public final void aac(now now2) {
        this.bcar.btqb.aah((Object)fsu.aaa((ndj)this.bcar.btqa, (now)now2));
    }

    public final void aaa(jzh jzh2) {
        assert (this.pyb());
        assert (this.aois == null);
        assert (jzh2 != null);
        this.aois = jzh2;
        this.aois.aad(SFPersistentStore.Direction.INPUT);
    }

    private SFMessageBase chs(int n) {
        return (SFMessageBase)this.bcar.btqa.atl(n);
    }

    private void aaa(SFMessageBase sFMessageBase) {
        this.bcar.btqb.aah((Object)sFMessageBase);
    }

    private void mli() {
        SFGuiDarkfall sFGuiDarkfall;
        try {
            sFGuiDarkfall = new SFGuiDarkfall(this, this.aofi);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav((int)5, (String)"SFGuiManagerDarkfall", (String)("SFGuiDarkfall constructor failed: " + String.valueOf(runtimeException)));
            nhv.aad((String)"SFGuiManagerDarkfall", (Throwable)runtimeException);
            throw runtimeException;
        }
        catch (Error error) {
            nhv.aav((int)5, (String)"SFGuiManagerDarkfall", (String)("SFGuiDarkfall constructor failed: " + String.valueOf(error)));
            nhv.aad((String)"SFGuiManagerDarkfall", (Throwable)error);
            throw error;
        }
        this.aaa(sFGuiDarkfall);
        sFGuiDarkfall.mgf();
    }

    public final void mlj() {
        assert (this.aois != null);
        this.aois.aad(SFPersistentStore.Direction.OUTPUT);
        this.aois.oys();
        this.aois = null;
    }

    public final String azb(String string) {
        assert (this.pyb());
        return string + ".xml";
    }

    public final boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = false;
        bl |= sFPersistence.persist("Hotbar", (ndu)this.aogg);
        bl |= sFPersistence.persist("WeaponBar", (ndu)this.aogh);
        bl |= sFPersistence.persist("DebugOptions", (ndu)this.aofn);
        bl |= sFPersistence.persist("EngineOptions", (ndu)this.aogv);
        return bl |= sFPersistence.persist("AudioOptions", (ndu)this.aogw);
    }

    public void aaa(OBSERVER_SOURCE oBSERVER_SOURCE, SFGUID sFGUID) {
        switch (oBSERVER_SOURCE.ordinal()) {
            case 0: {
                assert (false);
                return;
            }
            case 1: {
                this.aofz.ocq();
                return;
            }
            case 2: {
                this.aofz.ocr();
                return;
            }
            case 3: {
                this.aofz.ods();
                return;
            }
            case 4: {
                this.aofz.oco();
                return;
            }
            case 5: {
                this.aofz.ocp();
                return;
            }
            case 6: {
                this.aofk.say();
                return;
            }
            case 7: {
                this.aofx.ojw();
                return;
            }
            case 8: 
            case 9: {
                this.bcar.btqb.aah((Object)fvm.aao((ndj)this.bcar.btqa, (SFGUID)sFGUID));
                return;
            }
            case 10: {
                if (this.aofq.oop()) {
                    this.aofq.ooz();
                }
                return;
            }
            case 11: {
                this.aogf.uvq();
                return;
            }
        }
        assert (false) : oBSERVER_SOURCE;
    }

    public void lxh() {
        this.aac(SFPersistentStore.Direction.OUTPUT);
        this.mlj();
        assert (this.aois == null);
        this.bal(false);
        this.aoft.dispose();
        this.aofu.dispose();
        this.aogq.dispose();
        this.aogr.dispose();
        this.aogs.dispose();
        this.crkn.dispose();
        this.aogt.dispose();
        this.cjjs.dispose();
        this.aohb.dispose();
        this.aohc.dispose();
        this.aohe.dispose();
        this.aogz.dispose();
        this.aogm.dispose();
        this.aogn.dispose();
        this.cdri.dispose();
        this.aoha.dispose();
        this.crkp.dispose();
        this.aogo.dispose();
        this.aogp.dispose();
        this.clkq.dispose();
        this.crkl.dispose();
        this.crkm.dispose();
        this.aogl.dispose();
        this.aogk.dispose();
        this.aogj.dispose();
        this.aogi.dispose();
        this.aogg.dispose();
        this.aogh.dispose();
        this.aofx.dispose();
        this.aofw.dispose();
        this.aofv.dispose();
        this.aofs.dispose();
        this.aofr.dispose();
        this.aofq.dispose();
        this.aogf.dispose();
        this.aofz.dispose();
        this.aogb.dispose();
        this.aogc.dispose();
        this.aofy.dispose();
        this.aogu.dispose();
        this.aogv.dispose();
        this.aogw.dispose();
        this.aogx.dispose();
        this.aogy.dispose();
        this.cctp.dispose();
        this.chmt.dispose();
        this.cctq.dispose();
        this.crkk.dispose();
        this.cctr.dispose();
        this.aohd.dispose();
        this.crko.dispose();
        this.aoga.dispose();
        this.aohf.dispose();
        this.aohg.dispose();
        this.cezh.dispose();
        this.cezi.dispose();
        this.aoip.slc();
        this.aoip = null;
        assert (this.aofj.saz());
        assert (this.aofk.saz());
        assert (this.aofl.saz());
        super.lxh();
        aoff = null;
    }

    private void mlk() {
        if (!this.aac(SFPersistentStore.Direction.INPUT)) {
            this.aogg.aab(0, 0, (hrv)new hsf(null, null, hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_Stamina to Health"))));
            this.aogg.aab(1, 0, (hrv)new hsf(null, null, hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_Mana to Stamina"))));
            this.aogg.aab(2, 0, (hrv)new hsf(null, null, hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_Health to Mana"))));
            this.aogg.aab(3, 0, (hrv)new hsf(null, null, hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_Heal Self"))));
            this.aogg.aab(4, 0, (hrv)new hsf(null, null, hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_Mana Missile"))));
            this.aogg.aab(5, 0, (hrv)new hsc(null, null, new hry(SFGamelogicInfo.sby().arm("r_Berry Oatmeal"))));
            this.aogg.aab(7, 0, (hrv)new hsf(null, null, hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_Summon Mount"))));
            this.aac(SFPersistentStore.Direction.OUTPUT);
            this.aogg.reset();
            this.aac(SFPersistentStore.Direction.INPUT);
        }
    }

    public boolean aac(SFPersistentStore.Direction direction) {
        String string = this.azb("gui_manager_persistence");
        return nie.aaa((ndu)this, (SFPersistentStore.Direction)direction, (String)string, (String)"GuiManagerPersistence", (boolean)SFDarkfallConfig.bpim);
    }

    public void mll() {
        kbx kbx2 = this.aois.paa();
        jzh jzh2 = this.aois;
        this.mlj();
        this.aaa(jzh2);
        this.aois.aac(kbx2);
    }

    public final void acl(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        this.aoha.acp(sFGUID, sFGUID2);
    }

    public final void acm(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        this.aohb.acv(sFGUID, sFGUID2);
    }

    public final void acn(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        this.aohc.acq(sFGUID, sFGUID2);
    }

    public final void aab(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        this.aogz.aac(sFGUID, sFGUID2, sFVector3);
    }

    public void aaa(boolean bl, int n, int n2, fwj fwj2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        htp htp2;
        htr htr2;
        htr htr3;
        hsc hsc2 = this.aofy.avfe.bka(sFGUID);
        if (hsc2 != null && hsc2.mjy().equals((Object)this.aofz.aumv.aolx.aoly.aobr)) {
            this.aofz.aumv.mmj();
        }
        if (sFGUID2 == null) {
            htr3 = null;
        } else {
            htr3 = this.aofy.acr(fwj2.aej(), sFGUID2);
            if (htr3 == null) {
                return;
            }
        }
        if (sFGUID4 == null) {
            htr2 = null;
        } else {
            htr2 = this.aofy.acr(fwj2.aej(), sFGUID4);
            if (htr2 == null) {
                return;
            }
        }
        if (n2 == -1) {
            htp2 = null;
        } else {
            htp2 = (htp)this.aofm.remove(new Integer(n2));
            assert (htp2 != null);
        }
        if (!bl) {
            if (htr3 != null) {
                htr3.mml();
            }
            if (htr2 != null) {
                htr2.mml();
            }
        } else {
            switch (n) {
                case -1: {
                    break;
                }
                case 2: 
                case 64: {
                    assert (n2 != -1);
                    break;
                }
                case 8: {
                    assert (n2 == -1);
                    break;
                }
                case 16: {
                    break;
                }
                default: {
                    assert (n2 == -1);
                    break;
                }
            }
            if (htp2 != null) {
                SFGUID sFGUID5 = sFGUID3 == null ? sFGUID : sFGUID3;
                hsc hsc3 = this.aofy.avfe.bka(sFGUID5);
                if (!(hsc3 == null || htp2.aolb.aqzq.mlp() && htp2.aolb.aqzq.aad((hrv)hsc3))) {
                    hsc3 = null;
                }
                if (hsc3 == null) {
                    if (htp2.aole < 100) {
                        ++htp2.aole;
                        fwj2.aal(this.bcan);
                        this.bcar.btqb.aah((Object)fwj2);
                        this.aofm.put(n2, htp2);
                    } else {
                        if (htr3 != null) {
                            htr3.mml();
                        }
                        if (htr2 != null) {
                            htr2.mml();
                        }
                    }
                    return;
                }
                htp2.aolb.aaa(hsc3, htp2.aold);
            }
        }
    }

    public final SFGuiItemClass aac(cfh cfh2) {
        if (LocalVendorSafety.invalid(cfh2)) {
            return null;
        }
        int n = cfh2.fso().getType();
        if (cfh2 instanceof cfj) {
            return new hry(n);
        }
        if (cfh2 instanceof cfk) {
            return new hsa(n);
        }
        return null;
    }

    private void bbe(boolean bl) {
        this.aois.axlo.aaa(bl, SFResourceConstants.umi, SFItemInteractionDispatcher.InteractionType.CLICK, (kaa)this.aofv, new SFItemInteractionDispatcher.InteractionEvent[]{SFItemInteractionDispatcher.InteractionEvent.LEFT_CLICK_PRESSED, SFItemInteractionDispatcher.InteractionEvent.RIGHT_CLICK_PRESSED, SFItemInteractionDispatcher.InteractionEvent.KEY_PRESSED});
        this.aois.axlo.aaa(bl, SFResourceConstants.umk, SFItemInteractionDispatcher.InteractionType.CLICK, (kaa)this.aofu, new SFItemInteractionDispatcher.InteractionEvent[]{SFItemInteractionDispatcher.InteractionEvent.LEFT_CLICK_PRESSED, SFItemInteractionDispatcher.InteractionEvent.RIGHT_CLICK_PRESSED, SFItemInteractionDispatcher.InteractionEvent.KEY_PRESSED});
    }

    private void bal(boolean bl) {
        nle.aaa((boolean)bl, (njj)this.bcar, (SFGUID)net.bpdb, (int)1, (int)OBSERVER_SOURCE.CHAT_LOG_UPDATED.ordinal());
        this.bcat.aaa(bl, lll.bdby, this.aoik);
        this.bcat.aaa(bl, lll.clqj, this.clqe);
        this.bcal.rym().aaa(bl, (ndm)this.aohi);
        this.bcaq.pww().aaa(bl, (ndm)this.aoim);
        this.aoip.slb().aaa(bl, (ndm)this.aohj);
        this.aofn.mco().sqw().aaa(bl, (ndm)this.aohk);
        this.aofn.mct().sqw().aaa(bl, (ndm)this.aohl);
        this.aogg.ojn().aaa(bl, (ndm)this.aohm);
        this.aogh.opi().aaa(bl, (ndm)this.aohn);
        this.aogv.avbx.sqw().aaa(bl, (ndm)this.cgzb);
        this.bcar.btpz.aab(bl, fsw.class, this.aohx);
        this.bcar.btpz.aab(bl, ges.class, this.aoho);
        this.bcar.btpz.aab(bl, fpq.class, this.aohp);
        this.bcar.btpz.aab(bl, fvn.class, this.aohs);
        this.bcar.btpz.aab(bl, fvq.class, this.aohr);
        this.bcar.btpz.aab(bl, fpx.class, this.aoht);
        this.bcar.btpz.aab(bl, eug.class, this.aohu);
        this.bcar.btpz.aab(bl, qsa.class, this.chjb);
        this.bcar.btpz.aab(bl, hfw.class, this.aohv);
        this.bcar.btpz.aab(bl, fwc.class, this.aohw);
        this.bcar.btpz.aab(bl, fzj.class, this.crkq);
        this.bcar.btpz.aab(bl, fsx.class, this.aohy);
        this.bcar.btpz.aab(bl, SFMessageGuiPersist.class, this.aohz);
        this.bcar.btpz.aab(bl, fqk.class, this.aoia);
        this.bcar.btpz.aab(bl, ftb.class, this.aoib);
        this.bcar.btpz.aab(bl, gko.class, this.aohq);
        this.bcar.btpz.aab(bl, fvx.class, this.aoic);
        this.bcar.btpz.aab(bl, fuy.class, this.aoid);
        this.bcar.btpz.aab(bl, fqd.class, this.aoih);
        this.bcar.btpz.aab(bl, fpn.class, this.aoie);
        this.bcar.btpz.aab(bl, fpw.class, this.aoig);
        this.bcar.btpz.aab(bl, fpp.class, this.aoif);
        this.bcar.btpz.aab(bl, fps.class, this.aoii);
        this.bcar.btpz.aab(bl, fuw.class, this.aoij);
        this.bcar.btqb.aah((Object)ffa.aab((ndj)this.bcar.btqa, (SFGUID)this.bcan, (boolean)bl));
    }

    public static /* synthetic */ boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aab(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aac(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aad(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aae(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aaf(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aag(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aah(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aai(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aaj(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aak(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aal(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aam(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aan(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aao(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aap(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aaq(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aar(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aas(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aat(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aau(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aav(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }

    public static /* synthetic */ boolean aax(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.pyb();
    }
}

