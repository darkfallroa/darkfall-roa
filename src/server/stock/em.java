// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;
import spenefett.gui.darkfall.components.SFComponentTextScroller$VerticalOrdering;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class em
implements bba {
    public static final boolean DEBUG = true;
    public final bcs aK;
    public final hyu hj = new hyu(this);
    private boolean hk = true;
    private ehh hl = null;
    private hw hm = null;
    private final Map hn = kvs.cgz();
    private final Map ho = kvs.cgz();
    private final Set hp = kvs.cgA();
    private final Set hq = kvs.cgA();
    private final List hr = kvs.cgy();
    private final List hs = kvs.cgD();
    private final List ht = kvs.cgD();
    private final List hu = kvs.cgD();
    private final hab hv;
    private final hab hw;
    private final hab hx;
    private aps hy = new lqf(this);
    private hcz hz = new lqc(this);

    public em(bcs bcs2) {
        this.aK = bcs2;
        this.aK.JP.aun().a(true, this.hz);
        this.aK.cN().fq.dIH.a(true, hni.class, this.hy);
        this.hv = new hab(this.aK, "Scroller", this.aK.kEb);
        this.hv.a(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.hw = new hab(this.aK, "Scroller", this.aK.kEc);
        this.hw.a(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.hx = new hab(this.aK, "Scroller", this.aK.kEd);
        this.hx.a(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_BOTTOM);
        this.hm = new hw(this);
        this.hm.fA();
    }

    public void dispose() {
        this.aK.JP.aun().a(false, this.hz);
        this.aK.cN().fq.dIH.a(false, hni.class, this.hy);
        this.hp.clear();
        this.hq.clear();
        this.hr.clear();
        this.hs.clear();
        for (Object object : this.hn.values()) {
            if (!((ecy)object).aAO()) continue;
            ((ecy)object).aAN();
        }
        this.hn.clear();
        for (Object object : this.ho.values()) {
            ((kxi)object).setVisible(false);
        }
        this.ho.clear();
        this.hv.remove();
        this.hw.remove();
        this.hx.remove();
        if (this.hm != null) {
            this.hm.fB();
            this.hm = null;
        }
    }

    void cP() {
        this.hj.a(this.hv, this.hj.bzt());
        this.hv.a(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_BOTTOM);
        this.hv.yo(300);
        this.hv.yp(8);
        this.hv.yq(300);
        this.hv.yr(20000);
        this.hv.ys(200);
        this.hv.yt(200);
        this.hv.yu(2);
        this.hv.yv(10);
        this.hj.a(this.hx, this.hj.bzv());
        this.hx.a(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.hx.yo(600);
        this.hx.yp(4);
        this.hx.yq(300);
        this.hx.yr(5000);
        this.hx.ys(300);
        this.hx.yt(1000);
        this.hx.yu(2);
        this.hx.yv(10);
        this.hj.a(this.hw, this.hj.bzu());
        this.hw.a(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.hw.yo(600);
        this.hw.yp(4);
        this.hw.yq(1000);
        this.hw.yr(5000);
        this.hw.ys(300);
        this.hw.yt(1000);
        this.hw.yu(2);
        this.hw.yv(10);
    }

    private void a(avz avz2) {
        this.hu.add(avz2);
        while (this.hu.size() > this.hj.bzq()) {
            this.hu.remove(0);
        }
        long l2 = System.currentTimeMillis() - (long)this.hj.bzr() * 60L * 60L * 1000L;
        while (!this.hu.isEmpty() && ((avz)this.hu.get((int)0)).blX < l2) {
            this.hu.remove(0);
        }
    }

    public void t(String string) {
        ecy ecy2 = this.a(string, "Chat", "msg " + string, string, true, true);
        if (!ecy2.aAO()) {
            ecy2.gG(true);
        } else {
            this.v(ecy2.aAM()).f(ecy2);
        }
        this.v(ecy2.aAM()).setVisible(true);
        this.v(ecy2.aAM()).D(true);
    }

    public void a(boolean bl2, avz avz2) {
        if (!SFChatConstants.RestrictRedsChatAccess && avz2.bD.startsWith("<Chaos ")) {
            return;
        }
        this.a(avz2);
        hbw hbw2 = hsj.ixU;
        gul gul2 = new gul(hbw2, avz2);
        hbw2.d(gul2);
        avz2.blY = gul2.a(SFChatFilterPropertyID.DisplayText).get().toString();
        mo mo2 = (mo)gul2.a(SFChatFilterPropertyID.DisplayTargets);
        for (String string : mo2.iB()) {
            kxi kxi2;
            Object object;
            Object object2;
            String string2 = "say";
            if (string.indexOf(124) > 0) {
                string2 = string.substring(string.indexOf(124) + 1);
                string = string.substring(0, string.indexOf(124));
            }
            gul gul3 = hbw2.a(gul2, string);
            if (string.equals("OnScreenSmall")) {
                if (bl2 || this.hj.bzt() == SFChatUIConfig$ScrollerLocation.Hidden) continue;
                this.hv.ll(avz2.FJ());
                continue;
            }
            if (string.equals("OnScreenMedium")) {
                if (bl2 || this.hj.bzu() == SFChatUIConfig$ScrollerLocation.Hidden) continue;
                this.hw.ll(avz2.FJ());
                continue;
            }
            if (string.equals("OnScreenLarge")) {
                if (bl2 || this.hj.bzv() == SFChatUIConfig$ScrollerLocation.Hidden) continue;
                this.hx.ll(avz2.FJ());
                continue;
            }
            if (string.equals("Effect")) {
                if (bl2) continue;
                this.z(((hmz)gul3.a((SFChatFilterPropertyID)SFChatFilterPropertyID.UserString1)).Value);
                continue;
            }
            if (string.equals("MessageBox")) {
                if (bl2) continue;
                object2 = new jmh(this, null);
                object = new ljj(eab.eRk);
                ((jmh)object2).jKC = new fek(this.aK, null, avz2.bma.length >= 2 ? new lns(avz2.bma[0]) : eab.eRs, new lns(avz2.FJ()), new ljj[]{object}, (ljj)object, (hcz)object2);
                ((jmh)object2).jKC.aGS();
                continue;
            }
            object2 = new lew();
            object = (String)gul3.a(SFChatFilterPropertyID.DefaultWindow).get();
            this.v((String)object);
            int n2 = (Integer)gul3.a(SFChatFilterPropertyID.HighlightLevel).get();
            if (n2 < 0 || n2 >= SFChatHighlightLevel.VALUES.length) {
                n2 = SFChatHighlightLevel.LEVEL_NONE.ordinal();
            }
            ((lew)object2).kWr = bl2 ? SFChatHighlightLevel.LEVEL_NONE : SFChatHighlightLevel.VALUES[n2];
            ((lew)object2).kWo = (String)gul3.a(SFChatFilterPropertyID.BaseColor).get();
            long l2 = System.currentTimeMillis();
            if (bl2 && avz2.blX != 0L && (l2 - avz2.blX) / 1000L > (long)(this.hj.bzr() * 60 * 60) || bl2 && avz2.blX != 0L && (l2 - avz2.blX) / 1000L > (long)(this.hj.ng(string.toLowerCase().replaceAll(" ", "_")) * 60 * 60)) continue;
            ecy ecy2 = this.a(string, (String)object, string2, string, true, true);
            ecy2.a(bl2, avz2, (lew)object2);
            if (avz2.bD != null && !avz2.bD.equals("") || (kxi2 = this.v(ecy2.aAM())) == null) continue;
            kxi2.f(ecy2);
        }
    }

    public String cQ() {
        int n2 = 1;
        while (this.ho.containsKey("custom" + n2)) {
            ++n2;
        }
        return "Custom" + n2;
    }

    public void u(String string) {
        this.hq.add(string.toLowerCase());
    }

    public ecy a(String string, String string2, String string3, String string4, boolean bl2, boolean bl3) {
        ecy ecy2 = (ecy)this.hn.get(string.toLowerCase().replaceAll(" ", "_"));
        if (ecy2 != null) {
            return ecy2;
        }
        ecy2 = new ecy(this, string.toLowerCase(), string2, string3, string4, bl2, bl3);
        this.hn.put(ecy2.ffw, ecy2);
        return ecy2;
    }

    public kxi v(String string) {
        kxi kxi2 = (kxi)this.ho.get(string.toLowerCase());
        if (kxi2 != null) {
            return kxi2;
        }
        kxi2 = new kxi(this, string);
        this.ho.put(string.toLowerCase(), kxi2);
        return kxi2;
    }

    void a(ecy ecy2) {
        this.hp.add(ecy2);
    }

    void b(ecy ecy2) {
        this.ht.remove(ecy2.ffw);
        this.ht.add(ecy2.ffw);
    }

    void c(ecy ecy2) {
        this.ht.remove(ecy2.ffw);
    }

    private void a(ecy ecy2, kxi kxi2, int n2) {
        if (ecy2.aAM() != null && ecy2.aAM().equalsIgnoreCase(kxi2.ffw)) {
            kxi2.a(ecy2, n2);
        } else {
            if (ecy2.aAO()) {
                ecy2.aAN();
            }
            ecy2.r(kxi2.ffw, n2);
        }
    }

    public void b(ecy ecy2, kxi kxi2, int n2) {
        jex jex2 = new jex(this, null);
        jex2.del = ecy2;
        jex2.fcd = kxi2;
        jex2.dG = n2;
        this.hs.add(jex2);
    }

    public void w(String string) {
        this.hr.remove(string);
        this.hr.add(string);
    }

    private void a(hni hni2) {
        switch (hni2.irb) {
            case CHAT_CONFIGURE_GLOBAL: {
                this.cR();
                break;
            }
            case CHAT_CONFIGURE_TAB: {
                this.x(hni2.bmb);
                break;
            }
            case CHAT_CONFIGURE_WINDOW: {
                this.y(hni2.bmb);
                break;
            }
            case CHAT_RENAME_WINDOW: {
                this.a(hni2.bmb, (String)hni2.irc[0]);
            }
        }
    }

    private void x(String string) {
        ecy ecy2;
        if (string != null && (ecy2 = (ecy)this.hn.get(string.toLowerCase().replaceAll(" ", "_"))) != null) {
            ecy2.aAR();
        }
    }

    private void y(String string) {
        Object object;
        String string2 = null;
        if (string != null && (object = (ecy)this.hn.get(string.toLowerCase().replaceAll(" ", "_"))) != null) {
            string2 = ((ecy)object).aAM();
        }
        if (string2 == null) {
            return;
        }
        object = (kxi)this.ho.get(string2);
        if (object == null) {
            return;
        }
        ((kxi)object).aAR();
    }

    public void cR() {
        if (this.hl == null) {
            this.hl = new ehh(this);
        }
        this.hl.hA(true);
    }

    private void a(String string, String string2) {
        Object object;
        String string3 = null;
        if (string != null && (object = (ecy)this.hn.get(string.toLowerCase().replaceAll(" ", "_"))) != null) {
            string3 = ((ecy)object).aAM();
        }
        if (string3 == null) {
            return;
        }
        object = (kxi)this.ho.get(string3);
        if (object == null) {
            return;
        }
        ((kxi)object).re(string2);
    }

    public void a(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        switch (sFChatUIConfig$ChatOption) {
            case GlobalSmallScrollerLocation: {
                this.hj.a(this.hv, this.hj.bzt());
                break;
            }
            case GlobalMediumScrollerLocation: {
                this.hj.a(this.hw, this.hj.bzu());
                break;
            }
            case GlobalLargeScrollerLocation: {
                this.hj.a(this.hx, this.hj.bzv());
                break;
            }
            case GlobalTimestamps: 
            case GlobalSecondsInTimestamps: {
                this.cS();
            }
        }
    }

    public void a(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
    }

    public void b(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
    }

    private void cS() {
    }

    public void cT() {
        String string = "system";
        if (!this.hr.isEmpty()) {
            string = (String)this.hr.get(this.hr.size() - 1);
        }
        this.v(string).setVisible(true);
        this.v(string).D(true);
    }

    public void cU() {
        LinkedList linkedList = kvs.cgD();
        linkedList.addAll(this.hn.keySet());
        kxi kxi2 = this.v("system");
        for (String string : linkedList) {
            ecy ecy2 = (ecy)this.hn.get(string);
            if (ecy2.aAO()) continue;
            if (ecy2.aAM() == null) {
                ecy2.r("system", kxi2.getViewCount());
                continue;
            }
            ecy2.gG(false);
        }
    }

    public void cV() {
        for (kxi kxi2 : this.ho.values()) {
            if (kxi2.getViewCount() <= 0) continue;
            kxi2.setVisible(true);
        }
    }

    public void cW() {
        int n2 = 0;
        int n3 = 0;
        for (Object object : this.ho.values()) {
            if (((kxi)object).getViewCount() <= 0 || !this.hj.nb(((kxi)object).ffw)) continue;
            ++n2;
            if (!((kxi)object).aGQ()) continue;
            ++n3;
        }
        boolean bl2 = n3 < n2;
        for (kxi kxi2 : this.ho.values()) {
            if (kxi2.getViewCount() <= 0 || !this.hj.nb(kxi2.ffw)) continue;
            kxi2.setVisible(bl2);
        }
    }

    public boolean b(SFPersistence sFPersistence) {
        Object object;
        int n2;
        this.hj.l(sFPersistence.newScope("Config"));
        int n3 = sFPersistence.persist("WindowCount", 0);
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                object = new kxi(this, sFPersistence.newScope("Window" + n2));
                if (this.ho.containsKey(((kxi)object).ffw)) continue;
                this.ho.put(((kxi)object).ffw, object);
                continue;
            }
            catch (iyg iyg2) {
                // empty catch block
            }
        }
        n3 = sFPersistence.persist("ViewCount", 0);
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                object = new ecy(this, sFPersistence.newScope("View" + n2));
                if (((ecy)object).getDisplayName().startsWith("Chaos") && !SFChatConstants.RestrictRedsChatAccess || this.hn.containsKey(((ecy)object).ffw)) continue;
                this.hn.put(((ecy)object).ffw, object);
                continue;
            }
            catch (iyg iyg3) {
                // empty catch block
            }
        }
        SFPersistence sFPersistence2 = sFPersistence.newScope("History");
        n3 = sFPersistence2.persist("EntryCount", 0);
        for (int i2 = 0; i2 < n3; ++i2) {
            avz avz2 = avz.d(sFPersistence2.newScope("Entry" + i2));
            this.a(avz2);
        }
        return true;
    }

    public boolean c(SFPersistence sFPersistence) {
        this.hj.e(sFPersistence.newScope("Config"));
        int n2 = 0;
        for (Iterator iterator : this.ho.values()) {
            ((kxi)((Object)iterator)).e(sFPersistence.newScope("Window" + n2));
            ++n2;
        }
        sFPersistence.persist("WindowCount", n2);
        n2 = 0;
        for (Iterator iterator : this.hn.values()) {
            ((ecy)((Object)iterator)).e(sFPersistence.newScope("View" + n2));
            ++n2;
        }
        sFPersistence.persist("ViewCount", n2);
        n2 = 0;
        SFPersistence sFPersistence2 = sFPersistence.newScope("History");
        for (avz avz2 : this.hu) {
            avz2.e(sFPersistence2.newScope("Entry" + n2));
            ++n2;
        }
        sFPersistence2.persist("EntryCount", n2);
        return true;
    }

    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading() && !sFPersistence.isWriting()) {
            return this.b(sFPersistence);
        }
        if (sFPersistence.isWriting() && !sFPersistence.isReading()) {
            return this.c(sFPersistence);
        }
        assert (false) : "wtf?";
        return false;
    }

    public void cX() {
        kxi kxi2 = (kxi)this.ho.get("system");
        if (kxi2 != null) {
            kxi2.cX();
        }
    }

    private void cY() {
        Object object;
        Object object2;
        Object object32;
        if (this.hk) {
            Object object4;
            this.hk = false;
            this.cP();
            this.aK.bAF.c(this.hv);
            this.aK.bAF.c(this.hw);
            this.aK.bAF.c(this.hx);
            for (Object object32 : this.hn.values()) {
                ((ecy)object32).aAK();
            }
            for (Object object32 : this.ho.values()) {
                ((kxi)object32).aAK();
            }
            object2 = this.a("System", "System", "say", "System", false, false);
            if (!((ecy)object2).aAO()) {
                ((ecy)object2).gG(false);
            }
            object32 = this.v("System");
            ((kxi)object32).setVisible(true);
            ((kxi)object32).D(false);
            object = kvs.cgD();
            object.addAll(this.hu);
            this.hu.clear();
            Object object5 = object.iterator();
            while (object5.hasNext()) {
                object4 = (avz)object5.next();
                this.a(true, (avz)object4);
            }
            object5 = new avz(System.currentTimeMillis(), "Welcome to Dark^N^fall", "Darkfall Server", null, SFChatConstants$ChatMessageTarget.CHATTARGET_AREA, null, 0, null);
            this.a(false, (avz)object5);
            if (!this.hp.isEmpty()) {
                object4 = kvs.cgA();
                object4.addAll(this.hp);
                this.hp.clear();
                Object object6 = object4.iterator();
                while (object6.hasNext()) {
                    ecy ecy2 = (ecy)object6.next();
                    ecy2.ffB = false;
                    ecy2.cY();
                    ecy2.ffB = true;
                }
            }
        }
        if (!this.hp.isEmpty()) {
            object2 = kvs.cgA();
            object2.addAll(this.hp);
            this.hp.clear();
            object32 = object2.iterator();
            while (object32.hasNext()) {
                object = (ecy)object32.next();
                ((ecy)object).cY();
            }
        }
        if (!this.hq.isEmpty()) {
            for (Object object32 : this.hq) {
                object = (kxi)this.ho.get(object32);
                if (object == null) continue;
                assert (((kxi)object).getViewCount() == 0);
                boolean bl2 = false;
                for (Object object6 : this.hn.values()) {
                    if (((ecy)object6).aAM() == null || !((ecy)object6).aAM().equalsIgnoreCase((String)object32)) continue;
                    bl2 = true;
                    break;
                }
                ((kxi)object).setVisible(false);
                if (bl2) continue;
                this.ho.remove(object32);
                this.hr.remove(object32);
            }
            this.hq.clear();
        }
        if (!this.hs.isEmpty()) {
            for (Object object32 : this.hs) {
                this.a(((jex)object32).del, ((jex)object32).fcd, ((jex)object32).dG);
            }
            this.hs.clear();
        }
        if (this.ht.size() > this.hj.bzz()) {
            object2 = (String)this.ht.get(0);
            this.ht.remove(0);
            object32 = (ecy)this.hn.get(object2);
            if (object32 != null) {
                this.hn.remove(object2);
            }
            this.hj.mY((String)object2);
        }
    }

    public static SFColorRGBA a(String string, SFColorRGBA sFColorRGBA) {
        for (ejn ejn2 : hsj.ixV) {
            if (!ejn2.DisplayName.equalsIgnoreCase(string)) continue;
            return ejn2.Color;
        }
        SFColorRGBA sFColorRGBA2 = dai.gl(string);
        if (sFColorRGBA2 != null) {
            return sFColorRGBA2;
        }
        return sFColorRGBA;
    }

    public egc cZ() {
        fkr fkr2 = this.aK.byJ;
        SFSize sFSize = this.aK.byg.khf;
        SFPoint sFPoint = this.aK.e(this.aK.byg.khe, sFSize);
        egc egc2 = new egc(this.aK, (String)null, sFPoint, sFSize, fkr2, new et(this.aK.byg.khg, this.aK.byg.khh), new kfn(eab.eSo), new coz(this.hl.dem), new pi(true), new kwl(true));
        kzw kzw2 = new kzw((hnf)this.aK, (String)null, SFPoint.ZERO, egc2.bWC(), this.aK.kEA, true, true, true, true, this.hl.dem, eab.eVL.h());
        this.aK.byg.getClass();
        gqc gqc2 = new gqc(this, kzw2, SFPoint.ZERO, 464);
        egc2.y(kzw2);
        kzw2.a(gqc2);
        kzw2.a(gqc2);
        return egc2;
    }

    private final void z(String string) {
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            assert (false);
            return;
        }
        gmp gmp2 = (gmp)this.hm.getMessageDelegator().a(13057, this.hm.getGUID(), bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.SourceObjectGUID = null;
        gmp2.TargetObjectGUID = null;
        gmp2.TargetPosition = SFVector3.ZERO;
        this.hm.getMessageDelegator().w(gmp2);
    }

    @Override
    public boolean a(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean b(SFMessageBase sFMessageBase) {
        return false;
    }

    @Override
    public boolean a(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean a(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResponseBase sFResponseBase) {
        return false;
    }

    static /* synthetic */ void a(em em2, hni hni2) {
        em2.a(hni2);
    }

    static /* synthetic */ void a(em em2) {
        em2.cY();
    }
}

