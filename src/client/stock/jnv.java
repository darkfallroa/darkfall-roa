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
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.darkfall.managers.HotbarEntry$CyclingMethod;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;
import spenefett.util.SFSize;

public class jnv
implements bbb,
hzk,
ndu {
    public static final SFSize avca = new SFSize(10, 10);
    private static final hhq avcb = hhq.akxy;
    static int avcc = -1;
    final SFManagerForCharacter avcd;
    private final lmc avce;
    private final jof[] avcf;
    private final jog[] avcg;
    final HotbarEntry[][] avch;
    private final nfo avci;
    private final nfo avcj;
    private final nfo avck;
    public final nrd avcl;
    public final nrc avcm;
    public final nrd avcn;
    public final nrc avco;
    public final SFDocumentHotbarEntryOptions avcp;
    private HotbarEntry avcq;
    boolean avcr;
    hsc auqo;
    private Map ariy;
    private SFGUID odg;
    private final lmg avcs;
    private final lmh avct;
    private final lmh avcu;
    private final lmg avcv;
    private final lmh avcw;
    private final lmh avcx;
    private final ndk avcy;
    private final ndk avcz;
    private final ndk avda;
    private boolean Initialized;
    private bbc aqac;
    private int cmcy;
    private int cmcz;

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

    public jnv(SFManagerForCharacter sFManagerForCharacter, lmc lmc2) {
        int n;
        this.avcf = new jof[jnv.avca.W];
        this.avcg = new jog[jnv.avca.H];
        this.avch = new HotbarEntry[jnv.avca.H][jnv.avca.W];
        this.avci = new nfo();
        this.avcj = new nfo();
        this.avck = new nfo();
        this.avcl = new nrd(0, jnv.avca.W - 1);
        this.avcm = this.avcl.stq();
        this.avcn = new nrd(0, jnv.avca.H - 1);
        this.avco = this.avcn.stq();
        this.avcp = new SFDocumentHotbarEntryOptions();
        this.avcq = null;
        this.avcr = false;
        this.ariy = ner.rzk();
        this.avcs = new jnw(this);
        this.avct = new jnx(this);
        this.avcu = new jny(this);
        this.avcv = new jnz(this);
        this.avcw = new joa(this);
        this.avcx = new job(this);
        this.avcy = new joc(this);
        this.avcz = new jod(this);
        this.avda = new joe(this);
        this.cmcy = -1;
        this.cmcz = -1;
        this.avcd = sFManagerForCharacter;
        this.avce = lmc2;
        for (n = 0; n < jnv.avca.H; ++n) {
            for (int i = 0; i < jnv.avca.W; ++i) {
                this.avch[n][i] = new HotbarEntry(this, n, i);
            }
        }
        for (n = 0; n < jnv.avca.W; ++n) {
            this.avcf[n] = new jof(this, n);
        }
        for (n = 0; n < jnv.avca.H; ++n) {
            this.avcg[n] = new jog(this, n);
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
        assert (this.avci.saz());
        this.bal(false);
        for (n = 0; n < jnv.avca.W; ++n) {
            this.avcf[n] = null;
        }
        for (n = 0; n < jnv.avca.H; ++n) {
            this.avcg[n] = null;
        }
        for (n = 0; n < jnv.avca.H; ++n) {
            for (int i = 0; i < jnv.avca.W; ++i) {
                this.avch[n][i].nyk();
                this.avch[n][i] = null;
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
        for (n = 0; n < jnv.avca.H; ++n) {
            for (int i = 0; i < jnv.avca.W; ++i) {
                this.avch[n][i] = new HotbarEntry(this, n, i);
            }
        }
        for (n = 0; n < jnv.avca.W; ++n) {
            this.avcf[n] = new jof(this, n);
        }
        for (n = 0; n < jnv.avca.H; ++n) {
            this.avcg[n] = new jog(this, n);
        }
        this.bal(true);
        this.Initialized = true;
    }

    public final nlg dck(int n) {
        assert (this.Initialized);
        int n2 = n + 1;
        if (n2 == 10) {
            n2 = 0;
        }
        return new nly(Integer.toString(n2));
    }

    public final String dcl(int n) {
        assert (this.Initialized);
        int n2 = n + 1;
        if (n2 == 10) {
            n2 = 0;
        }
        return Integer.toString(n2);
    }

    public final ndi ojm() {
        return this.avci;
    }

    public final ndi ojn() {
        return this.avcj;
    }

    public final ndi ojo() {
        return this.avck;
    }

    @Override
    public final void afu(int n, int n2) {
        assert (this.Initialized);
        assert (n >= 0 && n < jnv.avca.H);
        assert (n2 >= 0 && n2 < jnv.avca.W);
        if (this.avch[n][n2].nyl()) {
            this.mtu();
        }
    }

    @Override
    public final SFGuiItemClass agj(int n, int n2) {
        assert (this.Initialized);
        return this.avch[n][n2].nzp();
    }

    public final void adh(int n, boolean bl) {
        if (!this.Initialized || n <= 0) {
            return;
        }
        for (int i = 0; i < jnv.avca.H; ++i) {
            for (int j = 0; j < jnv.avca.W; ++j) {
                SFGuiItemClass sFGuiItemClass = this.avch[i][j].nzp();
                if (sFGuiItemClass == null || sFGuiItemClass.Type != n || sFGuiItemClass instanceof hsa != bl) continue;
                this.afu(i, j);
            }
        }
    }

    public final boolean arx(int n, int n2) {
        if (!this.Initialized || n2 <= 0 || n < 0 || n >= jnv.avca.H) {
            return false;
        }
        int n3 = this.avcm.sti();
        if (n3 < 0 || n3 >= jnv.avca.W) {
            return false;
        }
        SFGuiItemClass sFGuiItemClass = this.avch[n][n3].nzp();
        return sFGuiItemClass != null && sFGuiItemClass.Type == n2;
    }

    @Override
    public final hrv afv(int n, int n2) {
        assert (this.Initialized);
        return this.avch[n][n2].nym();
    }

    public final void aab(int n, int n2, hrv hrv2) {
        assert (this.Initialized);
        if (this.avch[n][n2].aao(hrv2)) {
            this.mtu();
        }
    }

    public void ojp() {
        this.ojq();
    }

    public static void dcm(int n) {
        avcc = n;
    }

    @Override
    public final void bbq(boolean bl) {
        assert (this.Initialized);
        int n = this.avco.sti();
        int n2 = this.avcm.sti();
        this.aaf(n2, n, bl);
    }

    public final void aaf(int n, int n2, boolean bl) {
        this.aaa(n, n2, bl, false);
    }

    public final void aaa(int n, int n2, boolean bl, boolean bl2) {
        assert (this.Initialized);
        HotbarEntry hotbarEntry = this.avch[n2][n];
        if (bl && hotbarEntry != this.avcq) {
            this.ojq();
            if (hotbarEntry.nzr() == HotbarEntry$EntryMode.CYCLING && hotbarEntry.nyu() == HotbarEntry$CyclingMethod.Cycle) {
                this.avcq = hotbarEntry;
            }
        }
        if (hotbarEntry.aaa(this.avcd, bl, bl2)) {
            this.amk(n, n2);
        }
    }

    public final void aag(int n, int n2, boolean bl) {
        assert (this.Initialized);
        HotbarEntry hotbarEntry = this.avch[n2][n];
        boolean bl2 = this.ahf(n, n2) ? hotbarEntry.nyt() : true;
        this.aaa(n, n2, bl2, bl);
    }

    public boolean ahf(int n, int n2) {
        HotbarEntry hotbarEntry = this.avch[n2][n];
        return hotbarEntry != null && hotbarEntry.nyv() && hotbarEntry.nza();
    }

    private void ojq() {
        boolean bl = false;
        for (int i = 0; i < jnv.avca.W; ++i) {
            for (int j = 0; j < jnv.avca.H; ++j) {
                HotbarEntry hotbarEntry = this.avch[j][i];
                if (hotbarEntry.nzr() != HotbarEntry$EntryMode.CYCLING || hotbarEntry.nyu() != HotbarEntry$CyclingMethod.Cycle || hotbarEntry.nzi() == -1) continue;
                hotbarEntry.dbx(-1);
                bl = true;
            }
        }
        if (bl) {
            this.mtu();
        }
    }

    @Override
    public final void agk(int n, int n2) {
        this.avco.eag(n);
        this.avcm.eag(n2);
    }

    public final void aah(int n, int n2, int n3, int n4) {
        if (this.avch[n][n2].aac(this.avch[n3][n4])) {
            this.mtu();
        }
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = false;
        bl |= sFPersistence.persist("ColumnSelector", this.avcm);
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
        for (int i = 0; i < jnv.avca.W; ++i) {
            bl |= this.aaa(i, sFPersistence.newScope("Col" + (i + 1)));
        }
        return bl;
    }

    private boolean aaa(int n, SFPersistence sFPersistence) {
        boolean bl = false;
        for (int i = 0; i < jnv.avca.H; ++i) {
            bl |= sFPersistence.persist("Row" + (i + 1), this.avch[i][n]);
        }
        return bl;
    }

    private boolean ojr() {
        boolean bl = false;
        for (int i = 0; i < jnv.avca.W; ++i) {
            for (int j = 0; j < jnv.avca.H; ++j) {
                HotbarEntry hotbarEntry = this.avch[j][i];
                if (hotbarEntry.nzp() == null) continue;
                ArrayList arrayList = hotbarEntry.nyn();
                int n = arrayList.size();
                boolean bl2 = false;
                for (int k = 0; k < n; ++k) {
                    hrv hrv2 = (hrv)arrayList.get(k);
                    if (this.avcd.aumq.aad(hrv2)) continue;
                    bl2 = true;
                    break;
                }
                if (n != 0 && !bl2 || !hotbarEntry.aad(arrayList = this.aae(hotbarEntry.nzo()))) continue;
                bl = true;
            }
        }
        return bl;
    }

    public boolean aaw(hrv hrv2) {
        return this.avcd.aumq.aad(hrv2);
    }

    public hsc oeo() {
        return this.avcd.oeo();
    }

    public void bef(boolean bl) {
        this.avcd.bef(bl);
    }

    public void aar(boolean bl, boolean bl2) {
        this.avcd.aap(bl, bl2);
    }

    public void aas(boolean bl, boolean bl2) {
        this.avcd.aaq(bl, bl2);
    }

    void nyq() {
        for (int i = 0; i < jnv.avca.H; ++i) {
            for (int j = 0; j < jnv.avca.W; ++j) {
                HotbarEntry hotbarEntry = this.avch[i][j];
                hotbarEntry.nyq();
            }
        }
    }

    public void ojs() {
        this.avck.say();
    }

    void dcn(int n) {
        hrv hrv2;
        assert (n == 1 || n == -1);
        int n2 = this.avco.sti() + n;
        if (n2 < 0) {
            n2 = jnv.avca.H - 1;
        } else if (n2 >= jnv.avca.H) {
            n2 = 0;
        }
        int n3 = n2;
        while ((hrv2 = this.afv(n2, this.avcm.sti())) == null || !hrv2.mht() || !hrv2.mic()) {
            if ((n2 += n) < 0) {
                n2 = jnv.avca.H - 1;
            } else if (n2 >= jnv.avca.H) {
                n2 = 0;
            }
            if (n2 != n3) continue;
            return;
        }
        this.avco.eag(n2);
        this.bbq(true);
    }

    void dco(int n) {
        assert (n == 1 || n == -1);
        int n2 = this.avcm.sti() + n;
        if (n2 < 0) {
            n2 = jnv.avca.W - 1;
        } else if (n2 >= jnv.avca.W) {
            n2 = 0;
        }
        this.avcm.eag(n2);
    }

    void oer() {
        if (this.ojr()) {
            this.mtu();
        }
    }

    @Override
    public final void mtu() {
        this.avci.say();
    }

    public final void ojt() {
        this.avcj.say();
    }

    public final int wjx() {
        return this.cmcy;
    }

    public final int wjy() {
        return this.cmcz;
    }

    public final void amk(int n, int n2) {
        this.cmcy = n2;
        this.cmcz = n;
        try {
            this.avci.say();
        }
        finally {
            this.cmcy = -1;
            this.cmcz = -1;
        }
    }

    @Override
    public jjn afw(int n, int n2) {
        return this.avch[n][n2];
    }

    public hrv aae(SFGuiItemClass sFGuiItemClass) {
        if (sFGuiItemClass instanceof hsa) {
            Collection collection = htq.aaa(this.avcd.aumq.mmo(), sFGuiItemClass);
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                return (hrv)iterator.next();
            }
        } else {
            assert (sFGuiItemClass instanceof hry);
            Collection collection = htq.aaa(this.avcd.aumq.mmo(), sFGuiItemClass);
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

    private void bal(boolean bl) {
        int n;
        this.avcd.aumq.mma().aaa(bl, this.avcy);
        this.avcd.oaq().aaa(bl, this.avcz);
        this.avcd.odx().aaa(bl, this.avda);
        this.avce.aaa(bl, lll.bdca, this.avcv);
        this.avce.aaa(bl, lll.bdbz, this.avcs);
        this.avce.aaa(bl, lll.bdcb, this.avct);
        this.avce.aaa(bl, lll.bdcc, this.avcu);
        this.avce.aaa(bl, lll.bdcd, this.avcw);
        this.avce.aaa(bl, lll.bdce, this.avcx);
        for (n = 0; n < jnv.avca.W; ++n) {
            this.avce.aaa(bl, lll.bdcf[n], this.avcf[n]);
        }
        for (n = 0; n < jnv.avca.H; ++n) {
            this.avce.aaa(bl, lll.bdcg[n], this.avcg[n]);
        }
        for (n = 0; n < jnv.avca.W; ++n) {
            for (int i = 0; i < jnv.avca.H; ++i) {
                this.avce.aaa(bl, lll.bdch[n][i], this.avch[i][n]);
            }
        }
    }
}

