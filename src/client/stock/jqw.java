// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFDocumentWeaponBarEntryOptions;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jqw
implements bbb,
hzk,
ndu {
    public static final SFSize avoo = new SFSize(6, 1);
    private static final hhq avop = hhq.akxy;
    final SFManagerForCharacter avoq;
    private final lmc avor;
    private final jra[] avos;
    private final jrb[] avot;
    final jrc[][] avou;
    private final nfo avov;
    private final nfo avow;
    private final nfo avox;
    public final nrd avoy;
    public final nrc avoz;
    public final nrd avpa;
    public final nrc avpb;
    public final SFDocumentWeaponBarEntryOptions avpc;
    boolean avcr;
    private SFPoint avpd;
    SFPoint avpe;
    SFPoint avpf;
    private Map ariy;
    private SFGUID odg;
    private final ndk avpg;
    private final ndk avph;
    private final ndk avpi;
    private boolean Initialized;
    private bbc aqac;

    public SFPoint opg() {
        return this.avpf;
    }

    public void abd(SFPoint sFPoint) {
        this.avpf = sFPoint;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11012: {
                this.aaa((gwh)sFMessageBase);
                return true;
            }
            case 12291: {
                this.aac((ges)sFMessageBase);
                return true;
            }
            case 7945: {
                this.aaa((fvn)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    public jqw(SFManagerForCharacter sFManagerForCharacter, lmc lmc2) {
        this.avos = new jra[jqw.avoo.W];
        this.avot = new jrb[jqw.avoo.H];
        this.avou = new jrc[jqw.avoo.H][jqw.avoo.W];
        this.avov = new nfo();
        this.avow = new nfo();
        this.avox = new nfo();
        this.avoy = new nrd(0, jqw.avoo.W - 1);
        this.avoz = this.avoy.stq();
        this.avpa = new nrd(0, jqw.avoo.H - 1);
        this.avpb = this.avpa.stq();
        this.avpc = new SFDocumentWeaponBarEntryOptions();
        this.avcr = false;
        this.avpd = null;
        this.avpe = null;
        this.avpf = null;
        this.ariy = ner.rzk();
        this.avpg = new jqx(this);
        this.avph = new jqy(this);
        this.avpi = new jqz(this);
        this.avoq = sFManagerForCharacter;
        this.avor = lmc2;
        for (int i = 0; i < jqw.avoo.H; ++i) {
            for (int j = 0; j < jqw.avoo.W; ++j) {
                this.avou[i][j] = new jrc(this, i, j);
            }
        }
        this.bal(true);
        this.Initialized = true;
        this.aqac = new bbc(this);
        this.aqac.ckr();
        gwg gwg2 = (gwg)this.aqac.getMessageDelegator().aap(11011, this.aqac.getGUID(), net.bowd);
        this.aqac.getMessageDelegator().abc(gwg2);
    }

    public void dispose() {
        int n;
        assert (this.Initialized);
        assert (this.avov.saz());
        this.bal(false);
        for (n = 0; n < jqw.avoo.W; ++n) {
            this.avos[n] = null;
        }
        for (n = 0; n < jqw.avoo.H; ++n) {
            this.avot[n] = null;
        }
        for (n = 0; n < jqw.avoo.H; ++n) {
            for (int i = 0; i < jqw.avoo.W; ++i) {
                this.avou[n][i].opo();
                this.avou[n][i] = null;
            }
        }
        if (this.aqac != null) {
            if (this.odg != null) {
                geu geu2 = (geu)this.aqac.getMessageDelegator().aap(12290, this.aqac.getGUID(), this.odg);
                geu2.aiph = 1;
                this.aqac.getMessageDelegator().abc(geu2);
                this.odg = null;
            }
            this.aqac.cks();
            this.aqac = null;
        }
        this.Initialized = false;
    }

    public void reset() {
        int n;
        this.dispose();
        for (n = 0; n < jqw.avoo.H; ++n) {
            for (int i = 0; i < jqw.avoo.W; ++i) {
                this.avou[n][i] = new jrc(this, n, i);
            }
        }
        for (n = 0; n < jqw.avoo.W; ++n) {
            this.avos[n] = new jra(this, n);
        }
        for (n = 0; n < jqw.avoo.H; ++n) {
            this.avot[n] = new jrb(this, n);
        }
        this.bal(true);
        this.Initialized = true;
    }

    public final ndi oph() {
        return this.avov;
    }

    public final ndi opi() {
        return this.avow;
    }

    public final ndi opj() {
        return this.avox;
    }

    @Override
    public final void afu(int n, int n2) {
        assert (this.Initialized);
        assert (n >= 0 && n < jqw.avoo.H);
        assert (n2 >= 0 && n2 < jqw.avoo.W);
        if (this.avou[n][n2].opp()) {
            this.mtu();
        }
    }

    @Override
    public final SFGuiItemClass agj(int n, int n2) {
        assert (this.Initialized);
        return this.avou[n][n2].oqe();
    }

    @Override
    public final hrv afv(int n, int n2) {
        assert (this.Initialized);
        return this.avou[n][n2].nym();
    }

    public final void aac(int n, int n2, hrv hrv2) {
        assert (this.Initialized);
        if (this.avou[n][n2].aax(hrv2)) {
            this.avou[n][n2].opn().setEnabled(false);
            this.mtu();
        }
    }

    @Override
    public final void bbq(boolean bl) {
        assert (this.Initialized);
        int n = this.avpb.sti();
        int n2 = this.avoz.sti();
        this.aah(n2, n, bl);
    }

    public final void aah(int n, int n2, boolean bl) {
        this.aaa(n, n2, bl, false, false);
    }

    public final void aaa(int n, int n2, boolean bl, boolean bl2, boolean bl3) {
        assert (this.Initialized);
        jrc jrc2 = this.avou[n2][n];
        if (jrc2.aaa(this.avoq, bl, bl2, bl3)) {
            this.mtu();
        }
    }

    public final void aaa(int n, int n2, boolean bl, int n3, int n4, boolean bl2) {
        assert (this.Initialized);
        this.avpf = new SFPoint(n3, n4);
        this.aaa(n, n2, bl, true, bl2);
    }

    @Override
    public final void agk(int n, int n2) {
        this.avpb.eag(n);
        this.avoz.eag(n2);
    }

    public final boolean[] ymw() {
        boolean[] blArray = new boolean[jqw.avoo.W];
        for (int i = 0; i < blArray.length; ++i) {
            blArray[i] = this.agj(0, i) != null;
        }
        return blArray;
    }

    public final int ymx() {
        return this.avoz.sti();
    }

    public final void fql(int n) {
        if (n != this.avoz.sti()) {
            this.avoz.eag(n);
        }
    }

    public final void aai(int n, int n2, int n3, int n4) {
        if (this.avou[n][n2].aae(this.avou[n3][n4])) {
            this.mtu();
        }
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = false;
        bl |= sFPersistence.persist("ColumnSelector", this.avoz);
        bl |= this.aaq(sFPersistence.newScope("Items"));
        if (sFPersistence.isReading()) {
            bl |= this.ojr();
        }
        if (bl) {
            this.mtu();
        }
        return bl;
    }

    private boolean aaq(SFPersistence sFPersistence) {
        boolean bl = false;
        for (int i = 0; i < jqw.avoo.W; ++i) {
            bl |= this.aaa(i, sFPersistence.newScope("Col" + (i + 1)));
        }
        return bl;
    }

    private boolean aaa(int n, SFPersistence sFPersistence) {
        boolean bl = false;
        for (int i = 0; i < jqw.avoo.H; ++i) {
            bl |= sFPersistence.persist("Row" + (i + 1), this.avou[i][n]);
        }
        return bl;
    }

    private boolean ojr() {
        boolean bl = false;
        jct jct2 = new jct(this.avoq.aumq);
        for (int i = 0; i < jqw.avoo.W; ++i) {
            for (int j = 0; j < jqw.avoo.H; ++j) {
                jrc jrc2 = this.avou[j][i];
                if (jrc2 != null && jrc2.oqf() && jrc2.aaa(jct2)) {
                    bl = true;
                    continue;
                }
                if (jrc2.oqe() == null) continue;
                ArrayList arrayList = jrc2.nyn();
                int n = arrayList.size();
                boolean bl2 = false;
                for (int k = 0; k < n; ++k) {
                    hrv hrv2 = (hrv)arrayList.get(k);
                    if (this.avoq.aumq.aad(hrv2)) continue;
                    bl2 = true;
                    break;
                }
                if (n != 0 && !bl2 || !jrc2.aad(arrayList = this.aae(jrc2.nzo()))) continue;
                bl = true;
            }
        }
        return bl;
    }

    public boolean aaw(hrv hrv2) {
        return this.avoq.aumq.aad(hrv2);
    }

    public hsc oeo() {
        return this.avoq.oeo();
    }

    public void abe(SFPoint sFPoint) {
        this.avpd = sFPoint;
    }

    public SFPoint opk() {
        return this.avpd;
    }

    public SFPoint opl() {
        return this.avpe;
    }

    public void abf(SFPoint sFPoint) {
        this.avpe = sFPoint;
    }

    public void bef(boolean bl) {
        this.avoq.bef(bl);
    }

    public void aar(boolean bl, boolean bl2) {
        this.avoq.aap(bl, bl2);
    }

    public void aas(boolean bl, boolean bl2) {
        this.avoq.aaq(bl, bl2);
    }

    void nyq() {
        for (int i = 0; i < jqw.avoo.H; ++i) {
            for (int j = 0; j < jqw.avoo.W; ++j) {
                jrc jrc2 = this.avou[i][j];
                jrc2.nyq();
            }
        }
    }

    public void ojs() {
        this.avox.say();
    }

    void oer() {
        if (this.ojr()) {
            this.mtu();
        }
    }

    @Override
    public final void mtu() {
        this.fql(sgu.aad(this.ymw(), this.ymx()));
        this.avov.say();
    }

    public final void opm() {
        this.avow.say();
    }

    @Override
    public jjn afw(int n, int n2) {
        return this.avou[n][n2];
    }

    public hrv aae(SFGuiItemClass sFGuiItemClass) {
        if (sFGuiItemClass instanceof hsa) {
            Collection collection = htq.aaa(this.avoq.aumq.mmo(), sFGuiItemClass);
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                return (hrv)iterator.next();
            }
        } else {
            assert (sFGuiItemClass instanceof hry);
            Collection collection = htq.aaa(this.avoq.aumq.mmo(), sFGuiItemClass);
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                return (hrv)iterator.next();
            }
        }
        return null;
    }

    private ArrayList aae(ArrayList arrayList) {
        int n = arrayList.size();
        ArrayList<hrv> arrayList2 = new ArrayList<hrv>();
        for (int i = 0; i < n; ++i) {
            hrv hrv2 = this.aae((SFGuiItemClass)arrayList.get(i));
            if (hrv2 == null) continue;
            arrayList2.add(hrv2);
        }
        return arrayList2;
    }

    private void aaa(gwh gwh2) {
        if (this.aqac == null) {
            return;
        }
        if (gwh2.jto == null || gwh2.jto.aaea == null || gwh2.jto.aaef == null) {
            gwg gwg2 = (gwg)this.aqac.getMessageDelegator().aap(11011, this.aqac.getGUID(), net.bowd);
            this.aqac.getMessageDelegator().abc(gwg2);
            return;
        }
        this.odg = gwh2.jto.aaea;
        SFMessageBase sFMessageBase = (geo)this.aqac.getMessageDelegator().aap(12289, this.aqac.getGUID(), this.odg);
        sFMessageBase.aiph = 1;
        sFMessageBase.pnz = 1;
        this.aqac.getMessageDelegator().abc(sFMessageBase);
        sFMessageBase = (fvm)this.aqac.getMessageDelegator().aap(7944, this.aqac.getGUID(), this.odg);
        this.aqac.getMessageDelegator().abc(sFMessageBase);
    }

    private void aac(ges ges2) {
        if (this.aqac == null) {
            return;
        }
        if (ges2.pnz == 1 && this.odg != null) {
            fvm fvm2 = (fvm)this.aqac.getMessageDelegator().aap(7944, this.aqac.getGUID(), this.odg);
            this.aqac.getMessageDelegator().abc(fvm2);
        }
    }

    private void aaa(fvn fvn2) {
        if (this.odg != null && fvn2.aej().equals(this.odg)) {
            this.ariy.clear();
            for (cfh cfh2 : fvn2.aihl.values()) {
                if (cfh2 == null || !(cfh2 instanceof cfj)) continue;
                cfj cfj2 = (cfj)cfh2;
                int n = cfj2.byd() != 0 ? cfj2.byd() : 1;
                Integer n2 = (Integer)this.ariy.get(cfj2.getResourceType());
                n2 = n2 == null ? Integer.valueOf(n) : Integer.valueOf(n2 + n);
                this.ariy.put(cfj2.getResourceType(), n2);
            }
        }
    }

    @Override
    public int cye(int n) {
        Integer n2 = (Integer)this.ariy.get(n);
        return n2 == null ? 0 : n2;
    }

    public boolean ahi(int n, int n2) {
        jrc jrc2 = this.avou[n2][n];
        if (jrc2 == null) {
            return false;
        }
        hrv hrv2 = jrc2.nym();
        return hrv2 != null;
    }

    private void bal(boolean bl) {
        this.avoq.aumq.mma().aaa(bl, this.avpg);
        this.avoq.odx().aaa(bl, this.avph);
        this.avoq.ody().aaa(bl, this.avpi);
        for (int i = 0; i < jqw.avoo.W; ++i) {
            for (int j = 0; j < jqw.avoo.H; ++j) {
                this.avor.aaa(bl, lll.bdcj[i][j], this.avou[j][i]);
            }
        }
    }
}

