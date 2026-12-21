// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;
import spenefett.gui.darkfall.components.SFComponentTextScroller;
import spenefett.gui.darkfall.components.SFComponentTextScroller$VerticalOrdering;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class hyl
implements bbb {
    public static final boolean apdd = true;
    public final SFGuiDarkfall apde;
    public final SFChatUIConfig apdf = new SFChatUIConfig(this);
    private boolean apdg = true;
    private boolean cswm = false;
    private boolean clfr = false;
    private jsn apdh = null;
    private qlz cfjs = null;
    private jtz apdi = null;
    private bbc apdj = null;
    private String apdk = null;
    private String[] apdl;
    private ndk[] aoxq;
    private final Map apdm = ner.rzk();
    private final Map apdn = ner.rzk();
    private final Set apdo = ner.rzl();
    private final Set apdp = ner.rzl();
    private final List apdq = ner.rzj();
    private final List apdr = ner.rzo();
    private final List apds = ner.rzo();
    private final List apdt = ner.rzo();
    private final SFComponentTextScroller apdu;
    private final SFComponentTextScroller apdv;
    private final SFComponentTextScroller apdw;
    private final SFComponentTextScroller apdx;
    private ndf apdy = new hym(this);
    private ndk alid = new hys(this);
    private boolean cfjt = false;
    private scr cswn;
    private String cswo = "";
    private boolean cswp = false;
    private final List cswq = new ArrayList();
    private boolean cswr = false;
    private static final Set csws = new HashSet<String>(Arrays.asList("new_player_chat", "quest", "all_messages"));
    private final Set cswt = new TreeSet();
    private static final int ciuh = 6;

    public hyl(SFGuiDarkfall sFGuiDarkfall) {
        this.apde = sFGuiDarkfall;
        qjt.uyy();
        qjs.cfjb.uyy();
        this.apde.axkj.rym().aaa(true, this.alid);
        this.apde.mfz().bcar.btpz.aab(true, evb.class, this.apdy);
        this.apdu = new SFComponentTextScroller(this.apde, "Scroller", this.apde.awyz);
        this.apdu.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.apdv = new SFComponentTextScroller(this.apde, "Scroller", this.apde.awza);
        this.apdv.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.apdw = new SFComponentTextScroller(this.apde, "Scroller", this.apde.awzb);
        this.apdw.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_BOTTOM);
        this.apdx = new SFComponentTextScroller(this.apde, "GMBroadcastScroller", this.apde.awzc);
        this.apdx.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.apdx.bdg(true);
        this.apdj = new bbc(this);
        this.apdj.ckr();
        this.msh();
    }

    public void dispose() {
        this.apde.axkj.rym().aaa(false, this.alid);
        this.apde.mfz().bcar.btpz.aab(false, evb.class, this.apdy);
        this.apdo.clear();
        this.apdp.clear();
        this.apdq.clear();
        this.apdr.clear();
        if (this.cswn != null) {
            if (this.cswn.ouu()) {
                this.cswn.ous();
            }
            this.cswn = null;
        }
        for (Object object : this.apdm.values()) {
            if (!((hzc)object).mtf()) continue;
            ((hzc)object).mte();
        }
        this.apdm.clear();
        for (Object object : this.apdn.values()) {
            ((hze)object).setVisible(false);
        }
        this.apdn.clear();
        this.apdu.ous();
        this.apdv.ous();
        this.apdw.ous();
        this.apdx.ous();
        if (this.apdj != null) {
            this.apdj.cks();
            this.apdj = null;
        }
    }

    void msg() {
        this.apdf.aaa(this.apdu, this.apdf.mrv());
        this.apdu.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_BOTTOM);
        this.apdu.daj(300);
        this.apdu.dak(8);
        this.apdu.dal(300);
        this.apdu.dam(20000);
        this.apdu.dan(200);
        this.apdu.dao(200);
        this.apdu.dap(2);
        this.apdu.daq(10);
        this.apdf.aaa(this.apdw, this.apdf.mrx());
        this.apdw.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.apdw.daj(600);
        this.apdw.dak(4);
        this.apdw.dal(300);
        this.apdw.dam(5000);
        this.apdw.dan(300);
        this.apdw.dao(1000);
        this.apdw.dap(2);
        this.apdw.daq(10);
        this.apdf.aaa(this.apdx, SFChatUIConfig$ScrollerLocation.UpperCenter);
        this.apdx.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.apdx.daj(900);
        this.apdx.dak(3);
        this.apdx.dal(3000);
        this.apdx.dam(8000);
        this.apdx.dan(300);
        this.apdx.dao(1000);
        this.apdx.dap(2);
        this.apdx.daq(10);
        this.apdx.bdg(true);
        this.apdf.aaa(this.apdv, this.apdf.mrw());
        this.apdv.aaa(SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP);
        this.apdv.daj(600);
        this.apdv.dak(4);
        this.apdv.dal(1000);
        this.apdv.dam(5000);
        this.apdv.dan(300);
        this.apdv.dao(1000);
        this.apdv.dap(2);
        this.apdv.daq(10);
    }

    private void aab(biz biz2) {
        this.apdt.add(biz2);
        while (this.apdt.size() > this.apdf.mrs()) {
            this.apdt.remove(0);
        }
        long l = System.currentTimeMillis() - (long)this.apdf.mrt() * 60L * 60L * 1000L;
        while (!this.apdt.isEmpty() && ((biz)this.apdt.get((int)0)).jte < l) {
            this.apdt.remove(0);
        }
    }

    public boolean uzg() {
        boolean bl = this.cfjt;
        this.cfjt = false;
        return bl;
    }

    public void baa(String string) {
        hzc hzc2 = this.cpn(string);
        if ((hzc2 == null || hyl.cpl(hzc2.mtd())) && this.yay() != null) {
            hzc hzc3 = this.aaa(string, hyl.cpm(string), "msg " + string, string, true, true);
            this.aan(hzc3);
            this.yay().aac(hzc3, false);
            if (this.cswp) {
                this.aab(hzc3, true);
            } else {
                this.yay().aaw(hzc3);
            }
            this.cfjt = true;
            return;
        }
        hzc hzc4 = this.aaa(string, "Chat", "msg " + string, string, true, true);
        hze hze2 = this.bad(hzc4.mtd());
        hze2.setVisible(true);
        if (!hzc4.mtf()) {
            hzc4.bbn(true);
        } else {
            hze2.aae(hzc4);
        }
        hze2.bbo(true);
        this.cfjt = true;
    }

    public void bab(String string) {
        this.apdk = string;
        this.apde.aaa(this.apdl, this.aoxq);
    }

    private void msh() {
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        arrayList.add("Whisper");
        arrayList.add("Invite to Party");
        arrayList.add("Link Party");
        arrayList.add(nfb.bskj.fjh());
        arrayList.add("Ignore");
        arrayList.add("Unignore");
        arrayList.add("Add to Friend List");
        arrayList.add("Check Aliases");
        arrayList2.add(new hyt(this));
        arrayList2.add(new hyu(this));
        arrayList2.add(new hyv(this));
        arrayList2.add(new hyw(this));
        arrayList2.add(new hyx(this));
        arrayList2.add(new hyy(this));
        arrayList2.add(new hyz(this));
        arrayList2.add(new hyn(this));
        if (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.EXPERIENCED.ordinal()) {
            arrayList.add("GM: TP to Player");
            arrayList.add("GM: Monitor Player");
            arrayList.add("GM: Attach to Player");
            arrayList.add("GM: Recall Player");
            arrayList2.add(new hyo(this));
            arrayList2.add(new hyp(this));
            arrayList2.add(new hyq(this));
            arrayList2.add(new hyr(this));
        }
        this.apdl = arrayList.toArray(new String[arrayList.size()]);
        this.aoxq = arrayList2.toArray(new ndk[arrayList2.size()]);
    }

    void msi() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.baa(this.apdk);
    }

    void msj() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("invite " + this.apdk, null, "");
    }

    void vgf() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("linkparty " + this.apdk, null, "");
    }

    void msk() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("duel_invite " + this.apdk, null, "");
    }

    void msl() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("ignore \"" + this.apdk + "\" \"Ignored with right click\"", null, "");
    }

    void msm() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("unignore \"" + this.apdk + "\"", null, "");
    }

    void msn() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("friend_add " + this.apdk, null, "");
    }

    void mso() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("player_aliases '" + this.apdk + "'", null, "");
    }

    void msp() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("gm_quick_teleport_to_player \"" + this.apdk + "\"", null, "");
    }

    void msq() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("gm_player_monitor \"" + this.apdk + "\"", null, "");
    }

    void msr() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        String[] stringArray = this.apdk.split(" ", 2);
        if (stringArray.length < 2) {
            return;
        }
        this.apde.mfz().aad("gm_attach \"" + stringArray[0] + "\" \"" + stringArray[1] + "\"", null, "");
    }

    void mss() {
        if (this.apdk == null || this.apdk.isEmpty()) {
            return;
        }
        this.apde.mfz().aad("gm_force_recall_of_player \"" + this.apdk + "\"", null, "");
    }

    public void aab(boolean bl, biz biz2) {
        Object object;
        Object object2;
        if (!SFChatConstants.RestrictRedsChatAccess && biz2.gnq.startsWith("<Chaos ")) {
            return;
        }
        this.aab(biz2);
        bkw bkw2 = SFGamelogicInfo.btdh;
        bla bla2 = new bla(bkw2, biz2);
        bkw2.aab(bla2);
        biz2.jtf = bla2.aab(SFChatFilterPropertyID.DisplayText).dwt().toString();
        biz2.jtf = qjt.aad(biz2, biz2.jtf);
        biz2.jtf = hkc.cfr(biz2.jtf);
        biz2.jtf = hkc.cny(biz2.jtf);
        biz2.jtf = hkc.fkr(biz2.cmqd) + biz2.jtf;
        bli bli2 = (bli)bla2.aab(SFChatFilterPropertyID.DisplayTargets);
        Set set2 = ner.rzl();
        Object object3 = null;
        SFChatHighlightLevel sFChatHighlightLevel = SFChatHighlightLevel.LEVEL_NONE;
        for (Object object4 : bli2.dwv()) {
            hze hze2;
            Object object5;
            object2 = "say";
            if (((String)object4).indexOf(124) > 0) {
                object2 = ((String)object4).substring(((String)object4).indexOf(124) + 1);
                object4 = ((String)object4).substring(0, ((String)object4).indexOf(124));
            }
            object = bkw2.aaa(bla2, (String)object4);
            String string = ((blh)((bla)object).aab((SFChatFilterPropertyID)SFChatFilterPropertyID.Market)).Value;
            if (string != null && string != "") {
                this.apde.mfz().aoft.bcm(string);
            }
            if (((String)object4).equals("OnScreenSmall")) {
                if (bl || this.apdf.mrv() == SFChatUIConfig$ScrollerLocation.Hidden) continue;
                this.apdu.bbn(biz2.dsz());
                continue;
            }
            if (((String)object4).equals("OnScreenMedium")) {
                if (bl || this.apdf.mrw() == SFChatUIConfig$ScrollerLocation.Hidden) continue;
                this.apdv.bbn(biz2.dsz());
                continue;
            }
            if (((String)object4).equals("GMBroadcastCenter")) {
                if (bl) continue;
                this.apdx.bbn(biz2.dsz());
                continue;
            }
            if (((String)object4).equals("OnScreenLarge")) {
                boolean bl2;
                boolean bl3 = bl2 = biz2.pje() && qjt.cfs(biz2.jtg.name());
                if (!bl && bl2 && this.apdf.mrx() != SFChatUIConfig$ScrollerLocation.Hidden) {
                    this.apdw.bbn(biz2.dsz());
                    continue;
                }
                if (bl || bl2) continue;
                object5 = biz2.pje() ? qjt.cpg(biz2.jtg.name()) : null;
                qxs.cjxw.aam(biz2.dsz(), qjt.aaa(biz2, (String)object4), (String)object5);
                continue;
            }
            if (((String)object4).equals("Effect")) {
                if (bl) continue;
                this.bah(((blh)((bla)object).aab((SFChatFilterPropertyID)SFChatFilterPropertyID.UserString1)).Value);
                continue;
            }
            if (((String)object4).equals("MessageBox")) {
                if (bl) continue;
                hza hza2 = new hza(this);
                object5 = new kuw(nfb.bqlc);
                hza2.apep = new jte(this.apde, null, biz2.jti.length >= 2 ? new nly(biz2.jti[0]) : nfb.bqlk, new nly(biz2.dsz()), new kuw[]{object5}, (kuw)object5, hza2);
                hza2.apep.mfe();
                continue;
            }
            hyj hyj2 = new hyj();
            object5 = (String)((bla)object).aab(SFChatFilterPropertyID.DefaultWindow).dwt();
            boolean bl4 = hyl.cpk((String)object2);
            if (bl4) {
                hzc hzc2 = this.cpn((String)object4);
                if (!(hzc2 == null || hyl.cpl(hzc2.mtd()) || bl || this.bad(hzc2.mtd()).mfc())) {
                    if (hzc2.mtf()) {
                        hzc2.mte();
                    }
                    this.aar(hzc2);
                }
                object5 = hzc2 == null || hyl.cpl(hzc2.mtd()) ? hyl.cpm((String)object4) : hzc2.mtd();
            }
            this.bad((String)object5);
            int n = (Integer)((bla)object).aab(SFChatFilterPropertyID.HighlightLevel).dwt();
            if (n < 0 || n >= SFChatHighlightLevel.VALUES.length) {
                n = SFChatHighlightLevel.LEVEL_NONE.ordinal();
            }
            hyj2.apct = bl ? SFChatHighlightLevel.LEVEL_NONE : SFChatHighlightLevel.VALUES[n];
            hyj2.apcq = (String)((bla)object).aab(SFChatFilterPropertyID.BaseColor).dwt();
            long l = System.currentTimeMillis();
            if (bl && biz2.jte != 0L && (l - biz2.jte) / 1000L > (long)(this.apdf.mrt() * 60 * 60) || bl && biz2.jte != 0L && (l - biz2.jte) / 1000L > (long)(this.apdf.azy(((String)object4).toLowerCase().replaceAll(" ", "_")) * 60 * 60)) continue;
            if (qjt.cer((String)object4) && this.aac(biz2, (String)object4)) {
                if (object3 != null) continue;
                object3 = object4;
                sFChatHighlightLevel = hyj2.apct;
                continue;
            }
            hzc hzc3 = this.aaa((String)object4, (String)object5, (String)object2, (String)object4, true, true);
            qju qju2 = hzc3.uzo();
            if (qju2 != null && !qju2.aab(biz2, (String)object4)) {
                if (object3 != null) continue;
                object3 = object4;
                sFChatHighlightLevel = hyj2.apct;
                continue;
            }
            if (this.apdf.ccy(hzc3.aper)) {
                hyj2.cfjd = qjt.aaa(biz2, (String)object4, hzc3.aper, hzc3.uzo()) + biz2.dsz();
            }
            if (bl4 && hyl.cpl(hzc3.mtd())) {
                this.aan(hzc3);
            }
            hzc3.aaa(bl, biz2, hyj2);
            set2.add(hzc3);
            if (bl4 && hyl.cpl(hzc3.mtd()) && this.yay() != null) {
                this.yay().aac(hzc3, bl);
                if (this.cswp && !bl && !this.cswq.contains(hzc3)) {
                    this.cswq.add(hzc3);
                }
            }
            if (object3 == null) {
                object3 = object4;
                sFChatHighlightLevel = hyj2.apct;
            }
            if (biz2.gnq != null && !biz2.gnq.equals("") || (hze2 = this.bad(hzc3.mtd())) == null || bl) continue;
            if (!hzc3.mtf()) {
                hzc3.bbn(true);
                continue;
            }
            hze2.aae(hzc3);
        }
        for (Object object4 : this.apdm.values()) {
            if (set2.contains(object4) || (object2 = ((hzc)object4).uzo()) == null || !((qju)object2).aab(biz2, (String)object3)) continue;
            object = new hyj();
            ((hyj)object).apcq = "white";
            ((hyj)object).apct = sFChatHighlightLevel;
            if (this.apdf.ccy(((hzc)object4).aper)) {
                ((hyj)object).cfjd = qjt.aaa(biz2, object3, ((hzc)object4).aper, ((hzc)object4).uzo()) + biz2.dsz();
            }
            ((hzc)object4).aaa(bl, biz2, (hyj)object);
        }
    }

    public String mst() {
        int n = 1;
        while (this.apdn.containsKey("custom" + n)) {
            ++n;
        }
        return "Custom" + n;
    }

    public String uzh() {
        int n = 1;
        while (this.apdm.containsKey("customview" + n)) {
            ++n;
        }
        return "CustomView" + n;
    }

    public hzc aaa(String string, qju qju2, String string2) {
        Object object;
        String string3 = "say";
        if (qju2 != null && qju2.uze() != null && (object = qjt.cct(qju2.uze())) != null) {
            string3 = object;
        }
        object = this.aaa(this.uzh(), string2, string3, string, true, true);
        ((hzc)object).aab(qju2);
        this.wfa();
        return object;
    }

    private void yaw() {
        Set set2 = qjt.yau();
        if (set2.isEmpty()) {
            return;
        }
        LinkedList linkedList = ner.rzo();
        boolean bl = false;
        for (hzc hzc2 : this.apdm.values()) {
            qju qju2 = hzc2.uzo();
            if (qju2 == null || !qju2.abx(set2)) continue;
            bl = true;
            if (!qju2.uzf().isEmpty()) continue;
            linkedList.add(hzc2);
        }
        for (hzc hzc2 : linkedList) {
            this.aai(hzc2);
        }
        if (bl) {
            this.wfa();
        }
    }

    public void aai(hzc hzc2) {
        if (csws.contains(hzc2.aper)) {
            this.cswt.add(hzc2.aper);
        }
        if ("quest".equals(hzc2.aper)) {
            boolean bl = false;
            for (hzc hzc3 : this.apdm.values()) {
                if (hzc3 == hzc2 || hzc3.uzo() == null || !hzc3.uzo().uzf().contains("quest")) continue;
                bl = true;
            }
            hzc hzc4 = (hzc)this.apdm.get("system");
            if (!bl && hzc4 != null && hzc4.uzo() != null && !hzc4.uzo().uzf().isEmpty()) {
                hzc4.uzo().uzf().add("quest");
            }
        }
        if (hzc2.mtf()) {
            hzc2.mte();
        }
        this.apds.remove(hzc2.aper);
        this.apdm.remove(hzc2.aper);
        this.apdf.azq(hzc2.aper);
        this.wfa();
    }

    public void bac(String string) {
        this.apdp.add(string.toLowerCase());
    }

    private boolean aac(biz biz2, String string) {
        for (hzc hzc2 : this.apdm.values()) {
            qju qju2 = hzc2.uzo();
            if (qju2 == null || !qju2.aab(biz2, string)) continue;
            return true;
        }
        return false;
    }

    public hzc aaa(String string, String string2, String string3, String string4, boolean bl, boolean bl2) {
        hzc hzc2 = (hzc)this.apdm.get(string.toLowerCase().replaceAll(" ", "_"));
        if (hzc2 != null) {
            return hzc2;
        }
        hzc2 = new hzc(this, string.toLowerCase(), string2, string3, string4, bl, bl2);
        this.apdm.put(hzc2.aper, hzc2);
        return hzc2;
    }

    public boolean yax() {
        return this.cswp;
    }

    public void byr(boolean bl) {
        if (bl == this.cswp) {
            return;
        }
        this.cswp = bl;
        this.wfa();
        if (this.yay() != null) {
            this.yay().yht();
        }
    }

    public scr yay() {
        if (this.cswn == null && this.apde.anux != null) {
            this.cswn = new scr(this.apde, this);
            this.apde.anux.aal(this.cswn);
        }
        return this.cswn;
    }

    public static boolean cpk(String string) {
        return string != null && string.startsWith("msg ");
    }

    public static boolean cpl(String string) {
        return string != null && string.toLowerCase().startsWith("pm_");
    }

    public static String cpm(String string) {
        StringBuilder stringBuilder = new StringBuilder("pm_");
        for (char c : string.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z' || c >= '0' && c <= '9') {
                stringBuilder.append(c);
                continue;
            }
            if (c == ' ') {
                stringBuilder.append('_');
                continue;
            }
            stringBuilder.append('-').append(Integer.toHexString(c)).append('-');
        }
        return stringBuilder.toString();
    }

    public hzc cpn(String string) {
        return (hzc)this.apdm.get(string.toLowerCase().replaceAll(" ", "_"));
    }

    void aan(hzc hzc2) {
        this.apdf.aab(hzc2.aper, SFChatUIConfig$ChatOption.ViewAutoAttachOnChange, Boolean.FALSE);
        this.apdf.aab(hzc2.aper, SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise, Boolean.FALSE);
        this.apdf.aaa(hzc2.mtd(), SFChatUIConfig$ChatOption.WindowAutoShowOnAttach, (Object)Boolean.FALSE);
        if (!hzc2.mtf()) {
            hzc2.bbn(false);
        }
    }

    public void aaa(hzc hzc2, int n, int n2, int n3) {
        this.aan(hzc2);
        hze hze2 = this.bad(hzc2.mtd());
        hze2.aae(hzc2);
        hze2.setVisible(true);
        hze2.acl(n, n2, n3);
        hze2.bbo(true);
        hzc2.hum();
    }

    public void aao(hzc hzc2) {
        hze hze2 = this.bad(hzc2.mtd());
        if (hze2.mfc()) {
            hze2.setVisible(false);
        }
    }

    public boolean aap(hzc hzc2) {
        return this.bad(hzc2.mtd()).mfc();
    }

    public void aaa(hzc hzc2, SFPoint sFPoint) {
        this.aaa(hzc2, sFPoint, true);
    }

    public void aaa(hzc hzc2, SFPoint sFPoint, boolean bl) {
        this.apdf.aaf(hzc2.aper, SFChatUIConfig$ChatOption.ViewAutoAttachOnChange);
        this.apdf.aaf(hzc2.aper, SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise);
        this.aao(hzc2);
        String string = this.mst().toLowerCase();
        hzc2.aas(string, 0);
        hze hze2 = this.bad(string);
        hze2.cswv = true;
        if (!hze2.mfc()) {
            hze2.setVisible(true);
        }
        hze2.aae(hzc2);
        hze2.aak(sFPoint);
        if (bl) {
            hze2.bbo(true);
            hzc2.hum();
        }
        if (this.yay() != null) {
            this.yay().yht();
        }
    }

    private String yaz() {
        hzc hzc2 = this.cpn("System");
        String string = hzc2 == null ? null : hzc2.mtd();
        return string == null || string.isEmpty() || hyl.cpl(string) ? "System" : string;
    }

    private boolean yba() {
        if (this.apde.mgd()) {
            return true;
        }
        hze hze2 = this.cpo(this.yaz());
        return hze2 != null && hze2.mfc();
    }

    public void aab(hzc hzc2, boolean bl) {
        this.apdf.aaf(hzc2.aper, SFChatUIConfig$ChatOption.ViewAutoAttachOnChange);
        this.apdf.aaf(hzc2.aper, SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise);
        this.aao(hzc2);
        String string = hzc2.mtd();
        String string2 = this.yaz();
        hze hze2 = this.bad(string2);
        hzc2.aad(string2, hze2.mtm(), bl);
        if (hyl.cpl(string)) {
            this.bac(string);
        }
        if (!hze2.mfc()) {
            hze2.setVisible(true);
        }
        if (bl) {
            hze2.aae(hzc2);
            hze2.bbo(true);
            hzc2.hum();
        }
        if (this.yay() != null) {
            this.yay().yht();
        }
    }

    public void aaq(hzc hzc2) {
        String string = hzc2.mtd();
        this.aao(hzc2);
        this.aai(hzc2);
        this.bac(string);
        String string2 = hyl.cpm(hzc2.getDisplayName());
        if (!string2.equalsIgnoreCase(string)) {
            this.bac(string2);
        }
    }

    void aar(hzc hzc2) {
        hzc2.cpq(hyl.cpm(hzc2.getDisplayName()));
        this.aan(hzc2);
        if (this.yay() != null) {
            this.yay().aac(hzc2, false);
        }
    }

    void aas(hzc hzc2) {
        if (this.cswn != null && hyl.cpl(hzc2.mtd())) {
            this.cswn.yht();
        }
    }

    private void ybb() {
        Object object3;
        Object object22;
        for (Object object22 : new ArrayList(this.apdm.values())) {
            if (!hyl.cpk(((hzc)object22).mtg()) || !"chat".equalsIgnoreCase(((hzc)object22).mtd())) continue;
            if (((hzc)object22).mtf()) {
                ((hzc)object22).mte();
            }
            ((hzc)object22).cpq(hyl.cpm(((hzc)object22).getDisplayName()));
        }
        hze hze2 = this.cpo("chat");
        if (hze2 != null && hze2.mtm() == 0) {
            this.bac("chat");
        }
        for (Object object3 : this.apdn.values()) {
            if (!hyl.cpl(((hze)object3).apfm) || !((hze)object3).mfc()) continue;
            ((hze)object3).setVisible(false);
        }
        if (this.yay() == null) {
            return;
        }
        this.cswr = true;
        object22 = new ArrayList<hzc>();
        for (String string : this.cswo.split("\\|")) {
            hzc hzc2;
            hzc hzc3 = hzc2 = string.isEmpty() ? null : (hzc)this.apdm.get(string);
            if (hzc2 == null || !hyl.cpl(hzc2.mtd()) || object22.contains(hzc2)) continue;
            object22.add(hzc2);
        }
        for (hzc hzc4 : this.apdm.values()) {
            if (!hyl.cpl(hzc4.mtd()) || object22.contains(hzc4)) continue;
            object22.add(hzc4);
        }
        object3 = object22.iterator();
        while (object3.hasNext()) {
            hzc hzc5 = (hzc)object3.next();
            this.aan(hzc5);
            this.yay().aac(hzc5, true);
        }
    }

    public hze bad(String string) {
        hze hze2 = (hze)this.apdn.get(string.toLowerCase());
        if (hze2 != null) {
            return hze2;
        }
        hze2 = new hze(this, string);
        this.apdn.put(string.toLowerCase(), hze2);
        return hze2;
    }

    void aaa(hzc hzc2) {
        this.apdo.add(hzc2);
    }

    void aab(hzc hzc2) {
        this.apds.remove(hzc2.aper);
        this.apds.add(hzc2.aper);
    }

    void aac(hzc hzc2) {
        this.apds.remove(hzc2.aper);
    }

    private void aaa(hzc hzc2, hze hze2, int n) {
        if (hzc2.mtd() != null && hzc2.mtd().equalsIgnoreCase(hze2.apfm)) {
            hze2.aaa(hzc2, n);
        } else {
            if (hzc2.mtf()) {
                hzc2.mte();
            }
            hzc2.aas(hze2.apfm, n);
        }
    }

    public void aab(hzc hzc2, hze hze2, int n) {
        hzb hzb2 = new hzb(this);
        hzb2.alik = hzc2;
        hzb2.alts = hze2;
        hzb2.edw = n;
        this.apdr.add(hzb2);
    }

    public void bae(String string) {
        this.apdq.remove(string);
        if (hyl.cpl(string)) {
            return;
        }
        this.apdq.add(string);
    }

    void aaa(evb evb2) {
        switch (evb2.agdh) {
            case CHAT_CONFIGURE_GLOBAL: {
                this.msv();
                break;
            }
            case CHAT_CONFIGURE_TAB: {
                this.baf(evb2.jtj);
                break;
            }
            case CHAT_CONFIGURE_WINDOW: {
                this.bag(evb2.jtj);
                break;
            }
            case CHAT_RENAME_WINDOW: {
                this.abh(evb2.jtj, (String)evb2.agdi[0]);
                break;
            }
            case GM_DYNAMIC_PORTALS: {
                this.msu();
                break;
            }
            case GM_PLAY_SOUND: {
                this.wcj();
            }
        }
    }

    private void msu() {
        if (this.apdi == null) {
            this.apdi = new jtz(this.apde);
        }
        this.apdi.bay(true);
    }

    private void wcj() {
        if (SFDarkfallConfig.dep == null || !SFDarkfallConfig.dep.isAdmin()) {
            return;
        }
        this.apde.ckrm.mfn();
    }

    private void baf(String string) {
        hzc hzc2;
        if (string != null && (hzc2 = (hzc)this.apdm.get(string.toLowerCase().replaceAll(" ", "_"))) != null) {
            hzc2.mti();
        }
    }

    private void bag(String string) {
        Object object;
        String string2 = null;
        if (string != null && (object = (hzc)this.apdm.get(string.toLowerCase().replaceAll(" ", "_"))) != null) {
            string2 = ((hzc)object).mtd();
        }
        if (string2 == null) {
            return;
        }
        object = (hze)this.apdn.get(string2);
        if (object == null) {
            return;
        }
        ((hze)object).mti();
    }

    public void msv() {
        if (this.apdh == null) {
            this.apdh = new jsn(this);
        }
        this.apdh.bay(true);
    }

    /*
     * WARNING - void declaration
     */
    public void vmj() {
        void var5_10;
        Object stringArray2;
        String[] stringArray = this.apde.mfz().mle();
        ArrayList arrayList = ner.rzj();
        arrayList.add(hyl.cew("Chat commands"));
        if (stringArray == null || stringArray.length == 0) {
            arrayList.add("  (none available yet - try again once you are fully logged in)");
        } else {
            stringArray2 = ner.rzt();
            for (String string : stringArray) {
                int n = string.indexOf(95);
                String string2 = n > 0 ? string.substring(0, n) : "general";
                List list = (List)stringArray2.get(string2);
                if (list == null) {
                    list = ner.rzj();
                    stringArray2.put(string2, list);
                }
                list.add(string);
            }
            arrayList.add("  " + hyl.aeg("silver", stringArray.length + " commands available to you. Type /help <command> for what one does."));
            for (Map.Entry entry : stringArray2.entrySet()) {
                arrayList.add("  " + hyl.aeg("gold", (String)entry.getKey()) + hyl.aeg("silver", ":"));
                StringBuilder string = new StringBuilder("    ");
                int n = 0;
                for (String string2 : (List)entry.getValue()) {
                    string.append(hyl.aeg("cyan", "/" + string2)).append("  ");
                    if (++n < 6) continue;
                    arrayList.add(string.toString());
                    string = new StringBuilder("    ");
                    n = 0;
                }
                if (n <= 0) continue;
                arrayList.add(string.toString());
            }
        }
        arrayList.add(hyl.cew("Text modifiers"));
        arrayList.add("  " + hyl.aeg("silver", "Prefix your message, e.g. ") + hyl.aeg("acid", "flash:red:Hey guys"));
        stringArray2 = SFChatTextModifier.vmd();
        int n = ((String[])stringArray2).length;
        boolean bl = false;
        while (var5_10 < n) {
            String string = stringArray2[var5_10];
            arrayList.add("  " + string);
            ++var5_10;
        }
        for (hzc hzc2 : this.vmk()) {
            for (String string : arrayList) {
                hzc2.bai(string);
            }
        }
    }

    private static String cew(String string) {
        return hyl.aaa('W', "700") + hyl.aeg("gold", "=== " + string + " ===");
    }

    private static String aeg(String string, String string2) {
        return hyl.aaa('C', string) + string2;
    }

    private static String aaa(char c, String string) {
        return "^" + c + string + "^";
    }

    public void cgz(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        for (hzc hzc2 : this.vmk()) {
            hzc2.bai(string);
        }
    }

    private List vmk() {
        ArrayList arrayList = ner.rzj();
        for (Object object : this.apdn.values()) {
            hzc hzc2;
            int n = ((hze)object).mtl();
            if (n < 0 || (hzc2 = ((hze)object).cyc(n)) == null || arrayList.contains(hzc2)) continue;
            arrayList.add(hzc2);
        }
        if (arrayList.isEmpty()) {
            for (Object object : this.apdm.values()) {
                if (!((hzc)object).mtf()) continue;
                arrayList.add(object);
                break;
            }
        }
        return arrayList;
    }

    public void uzi() {
        if (this.cfjs == null) {
            this.cfjs = new qlz(this);
        }
        this.cfjs.bay(true);
    }

    public void uzj() {
        String[] stringArray;
        Object object;
        Map map2 = ner.rzk();
        for (String object2 : qjt.uza()) {
            object = qjs.cfjb.cck(object2);
            if (object == null || ((String)object).isEmpty()) continue;
            stringArray = (String[])map2.get(object);
            if (stringArray == null) {
                stringArray = ner.rzl();
                map2.put(object, stringArray);
            }
            stringArray.add(object2);
        }
        for (Map.Entry entry : map2.entrySet()) {
            object = this.aaa((String)entry.getKey(), "Chat", "say", (String)entry.getKey(), true, true);
            stringArray = ((Set)entry.getValue()).toArray(new String[((Set)entry.getValue()).size()]);
            ((hzc)object).aaa(new qju().ack(stringArray));
        }
    }

    public hus uzk() {
        hvf hvf2 = this.apde.anpi;
        SFSize sFSize = this.apde.annr.anhk;
        SFPoint sFPoint = this.apde.aae(this.apde.annr.anhj, sFSize);
        hus hus2 = new hus(this.apde, null, sFPoint, sFSize, hvf2, new ked(this.apde.annr.anhl, this.apde.annr.anhm), new hvc(new nly("Message Categories")), new kec(this.cfjs.cfsg), new hvd(true), new hva(true));
        koz koz2 = new koz((kbr)this.apde, null, SFPoint.ZERO, hus2.pcy(), this.apde.axaw, true, true, true, true, this.cfjs.cfsg, nfb.bqyj.fjh());
        Objects.requireNonNull(this.apde.annr);
        qhs qhs2 = new qhs(this, koz2, SFPoint.ZERO, 540);
        hus2.aaz(koz2);
        koz2.aaa(qhs2);
        koz2.aaa(qhs2);
        return hus2;
    }

    private void abh(String string, String string2) {
        Object object;
        String string3 = null;
        if (string != null && (object = (hzc)this.apdm.get(string.toLowerCase().replaceAll(" ", "_"))) != null) {
            string3 = ((hzc)object).mtd();
        }
        if (string3 == null) {
            return;
        }
        object = (hze)this.apdn.get(string3);
        if (object == null) {
            return;
        }
        ((hze)object).bal(string2);
    }

    public void aaf(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        switch (sFChatUIConfig$ChatOption) {
            case GlobalSmallScrollerLocation: {
                this.apdf.aaa(this.apdu, this.apdf.mrv());
                break;
            }
            case GlobalMediumScrollerLocation: {
                this.apdf.aaa(this.apdv, this.apdf.mrw());
                break;
            }
            case GlobalLargeScrollerLocation: {
                this.apdf.aaa(this.apdw, this.apdf.mrx());
                break;
            }
            case GlobalTimestamps: 
            case GlobalSecondsInTimestamps: {
                this.msw();
            }
        }
    }

    public void aag(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
    }

    public void aah(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
    }

    private void msw() {
    }

    hze cpo(String string) {
        return string == null ? null : (hze)this.apdn.get(string.toLowerCase());
    }

    String cpp(String string) {
        for (int i = this.apdq.size() - 1; i >= 0; --i) {
            Object object = (String)this.apdq.get(i);
            hze hze2 = (hze)this.apdn.get(object);
            if (hze2 == null || ((String)object).equals(string) || hyl.cpl((String)object) || !hze2.mfc()) continue;
            return object;
        }
        for (Object object : this.apdn.values()) {
            if (((hze)object).apfm.equals(string) || hyl.cpl(((hze)object).apfm) || !((hze)object).mfc()) continue;
            return ((hze)object).apfm;
        }
        return null;
    }

    public void mgy() {
        String string = "System";
        for (int i = this.apdq.size() - 1; i >= 0; --i) {
            String string2 = (String)this.apdq.get(i);
            if (hyl.cpl(string2) || !this.apdn.containsKey(string2)) continue;
            string = string2;
            break;
        }
        this.bad(string).setVisible(true);
        this.bad(string).bbo(true);
    }

    public void msx() {
        LinkedList linkedList = ner.rzo();
        linkedList.addAll(this.apdm.keySet());
        hze hze2 = this.bad("System");
        for (String string : linkedList) {
            hzc hzc2 = (hzc)this.apdm.get(string);
            if (hzc2.mtf()) continue;
            if (hzc2.mtd() == null) {
                hzc2.aas("System", hze2.mtm());
                continue;
            }
            hzc2.bbn(false);
        }
    }

    public void msy() {
        for (hze hze2 : this.apdn.values()) {
            if (hze2.mtm() <= 0) continue;
            hze2.setVisible(true);
        }
    }

    public void msz() {
        int n = 0;
        int n2 = 0;
        for (Object object : this.apdn.values()) {
            if (((hze)object).mtm() <= 0 || !this.apdf.azt(((hze)object).apfm)) continue;
            ++n;
            if (!((hze)object).mfc()) continue;
            ++n2;
        }
        boolean bl = n2 < n;
        for (hze hze2 : this.apdn.values()) {
            if (hze2.mtm() <= 0 || !this.apdf.azt(hze2.apfm)) continue;
            hze2.setVisible(bl);
        }
    }

    public boolean aan(SFPersistence sFPersistence) {
        this.apdf.aam(sFPersistence.newScope("Config"));
        int n = sFPersistence.persist("WindowCount", 0);
        for (int i = 0; i < n; ++i) {
            try {
                hze hze2 = new hze(this, sFPersistence.newScope("Window" + i));
                if (this.apdn.containsKey(hze2.apfm)) continue;
                this.apdn.put(hze2.apfm, hze2);
                continue;
            }
            catch (acf acf2) {
                // empty catch block
            }
        }
        this.cswo = sFPersistence.persist("PmStripOrder", "");
        this.cswp = sFPersistence.persist("PmAutoPopOut", false);
        this.cswt.clear();
        for (String string : sFPersistence.persist("DismissedDefaultTabs", "").split("\\|")) {
            if (!csws.contains(string)) continue;
            this.cswt.add(string);
        }
        n = sFPersistence.persist("ViewCount", 0);
        for (int i = 0; i < n; ++i) {
            try {
                hzc hzc2 = new hzc(this, sFPersistence.newScope("View" + i));
                if (hzc2.getDisplayName().startsWith("Chaos") && !SFChatConstants.RestrictRedsChatAccess || this.apdm.containsKey(hzc2.aper)) continue;
                this.apdm.put(hzc2.aper, hzc2);
                continue;
            }
            catch (acf acf3) {
                // empty catch block
            }
        }
        this.cswm = sFPersistence.persist("QuestTabDefaulted", n > 0);
        return true;
    }

    public boolean aao(SFPersistence sFPersistence) {
        this.apdf.aab(sFPersistence.newScope("Config"));
        int n = 0;
        for (Iterator iterator : this.apdn.values()) {
            ((hze)((Object)iterator)).aab(sFPersistence.newScope("Window" + n));
            ++n;
        }
        sFPersistence.persist("WindowCount", n);
        n = 0;
        for (Iterator iterator : this.apdm.values()) {
            ((hzc)((Object)iterator)).aab(sFPersistence.newScope("View" + n));
            ++n;
        }
        sFPersistence.persist("ViewCount", n);
        sFPersistence.persist("QuestTabDefaulted", this.cswm);
        StringBuilder stringBuilder = new StringBuilder();
        if (this.cswn != null && this.cswr) {
            for (String string : this.cswn.yhs()) {
                stringBuilder.append(stringBuilder.length() == 0 ? "" : "|").append(string);
            }
        } else {
            stringBuilder.append(this.cswo);
        }
        sFPersistence.persist("PmStripOrder", stringBuilder.toString());
        sFPersistence.persist("PmAutoPopOut", this.cswp);
        sFPersistence.persist("DismissedDefaultTabs", String.join((CharSequence)"|", this.cswt));
        return true;
    }

    public boolean aar(SFPersistence sFPersistence) {
        if (sFPersistence.isReading() && !sFPersistence.isWriting()) {
            return this.aan(sFPersistence);
        }
        if (sFPersistence.isWriting() && !sFPersistence.isReading()) {
            return this.aao(sFPersistence);
        }
        assert (false) : "wtf?";
        return false;
    }

    private boolean aas(SFPersistence sFPersistence) {
        SFPersistence sFPersistence2 = sFPersistence.newScope("History");
        int n = sFPersistence2.persist("EntryCount", 0);
        for (int i = 0; i < n; ++i) {
            biz biz2 = biz.aaa(sFPersistence2.newScope("Entry" + i));
            this.aab(biz2);
        }
        return true;
    }

    private boolean aat(SFPersistence sFPersistence) {
        int n = 0;
        SFPersistence sFPersistence2 = sFPersistence.newScope("History");
        for (biz biz2 : this.apdt) {
            biz2.aab(sFPersistence2.newScope("Entry" + n));
            ++n;
        }
        sFPersistence2.persist("EntryCount", n);
        return true;
    }

    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading() && !sFPersistence.isWriting()) {
            return this.aas(sFPersistence);
        }
        if (sFPersistence.isWriting() && !sFPersistence.isReading()) {
            return this.aat(sFPersistence);
        }
        assert (false) : "wtf?";
        return false;
    }

    public boolean bii() {
        for (hze hze2 : this.apdn.values()) {
            if (!hze2.mfc()) continue;
            return true;
        }
        return false;
    }

    public void mgs() {
        hze hze2 = (hze)this.apdn.get("system");
        if (hze2 != null) {
            hze2.mgs();
        }
    }

    public void wfa() {
        this.clfr = true;
    }

    void tick() {
        Object object;
        Object object222;
        Object object3;
        if (!this.cswq.isEmpty() && !this.apdg) {
            object3 = new ArrayList(this.cswq);
            this.cswq.clear();
            object222 = object3.iterator();
            while (object222.hasNext()) {
                object = (hzc)object222.next();
                if (!this.cswp || this.yay() == null || !this.apdm.containsValue(object) || !hyl.cpl(((hzc)object).mtd())) continue;
                if (!this.yba()) {
                    this.cswq.add(object);
                    continue;
                }
                if (this.yay().cqe(((hzc)object).aper)) {
                    this.yay().yhu();
                }
                this.aab((hzc)object, false);
            }
        }
        if (!this.apdg && this.clfr) {
            this.clfr = false;
            this.apde.aad(SFPersistentStore$Direction.OUTPUT);
        }
        if (this.apdg) {
            Object object2;
            Object object6;
            Object object7;
            this.apdg = false;
            this.msg();
            this.apde.anux.aal(this.apdu);
            this.apde.anux.aal(this.apdv);
            this.apde.anux.aal(this.apdw);
            this.apde.anux.aal(this.apdx);
            for (Object object222 : this.apdm.values()) {
                object222.mtb();
            }
            for (Object object222 : this.apdn.values()) {
                object222.mtb();
            }
            this.yaw();
            this.ybb();
            object3 = this.aaa("System", "System", "say", "System Messages", false, false);
            if (!((hzc)object3).vgh()) {
                object222 = qjt.uzc();
                object222.remove("quest");
                ((hzc)object3).aaa(new qju().ack(object222.toArray(new String[0])));
            }
            if (!((hzc)object3).mtf()) {
                ((hzc)object3).bbn(false);
            }
            if (!this.cswt.contains("new_player_chat")) {
                object222 = this.aaa("New Player Chat", "System", "say_newplayers", "Help", true, true);
                if (!object222.vgh()) {
                    object222.aaa(new qju().ack("newplayers").ccx("newplayers"));
                }
                if (!object222.mtf()) {
                    object222.bbn(false);
                }
            }
            if (!this.cswt.contains("quest")) {
                object222 = this.aaa("Quest", "System", "say", "Quest", true, true);
                if (!object222.vgh()) {
                    object222.aaa(new qju().ack("quest"));
                }
                if (!object222.mtf()) {
                    object222.bbn(!this.cswm);
                } else if (!this.cswm) {
                    this.bad(object222.mtd()).aat((hzc)object222);
                }
                if (!this.cswm) {
                    this.cswm = true;
                    this.wfa();
                }
            }
            if (!this.cswt.contains("all_messages")) {
                object222 = this.aaa("All Messages", "System", "say", "All Chat", true, true);
                if (!object222.vgh()) {
                    object222.aaa(new qju().ack(qjt.yav().toArray(new String[0])));
                }
                if (!object222.mtf()) {
                    object222.bbn(false);
                }
            }
            object222 = new String[]{"gm", "admins", "mgm", "global"};
            for (int i = 0; i < ((String[])object222).length; ++i) {
                object7 = object222[i];
                object6 = qjt.cct((String)object7);
                String string = qjt.ccr((String)object7);
                if (object6 == null || string == null || !qjt.chf((String)object7)) continue;
                hzc hzc2 = this.aaa("Staff " + (String)object7, "Staff Chat", (String)object6, string, true, true);
                if (!hzc2.vgh()) {
                    hzc2.aaa(new qju().ack(new String[]{object7}).ccx((String)object7));
                }
                if (hzc2.mtf()) continue;
                hzc2.bbn(false);
            }
            object = "Staff Race Chats";
            object7 = this.bad("Staff Race Chats");
            if (!this.apdf.aaa(((hze)object7).apfm, SFChatUIConfig$ChatOption.WindowAutoShowOnAttach)) {
                this.apdf.aaa(((hze)object7).apfm, SFChatUIConfig$ChatOption.WindowAutoShowOnAttach, (Object)Boolean.FALSE);
            }
            for (SFChatConstants$GMRaceChannel object52 : SFChatConstants$GMRaceChannel.values()) {
                object2 = object52.CategoryKey;
                if (!object52.isAvailable() || !qjt.chf((String)object2)) continue;
                hzc hzc2 = this.aaa("Staff " + (String)object2, "Staff Race Chats", object52.Command, object52.Label, true, true);
                if (!hzc2.vgh()) {
                    hzc2.aaa(new qju().ack(new String[]{object2}).ccx((String)object2));
                }
                if (hzc2.mtf()) continue;
                hzc2.bbn(false);
            }
            object6 = ner.rzo();
            for (hzc hzc4 : this.apdm.values()) {
                qju qju2 = hzc4.uzo();
                object2 = qju2 == null ? null : qju2.uze();
                if (object2 == null || !qjt.cdv((String)object2) || qjt.chf((String)object2)) continue;
                object6.add(hzc4);
            }
            Object object8 = object6.iterator();
            while (object8.hasNext()) {
                hzc hzc5 = (hzc)object8.next();
                this.aai(hzc5);
            }
            if (this.bad("Staff Chat") != null && qjt.chf("gm")) {
                object6 = this.bad("Staff Chat");
                ((hze)object6).setVisible(true);
                ((hze)object6).bbo(false);
            }
            object6 = this.bad("System");
            ((hze)object6).setVisible(true);
            ((hze)object6).bbo(false);
            object8 = ner.rzo();
            object8.addAll(this.apdt);
            this.apdt.clear();
            Object object9 = object8.iterator();
            while (object9.hasNext()) {
                biz biz2 = (biz)object9.next();
                this.aab(true, biz2);
            }
            if (!this.apdo.isEmpty()) {
                object9 = ner.rzl();
                object9.addAll(this.apdo);
                this.apdo.clear();
                Iterator iterator = object9.iterator();
                while (iterator.hasNext()) {
                    object2 = (hzc)iterator.next();
                    ((hzc)object2).apew = false;
                    ((hzc)object2).tick();
                    ((hzc)object2).apew = true;
                }
            }
        }
        if (!this.apdo.isEmpty()) {
            object3 = ner.rzl();
            object3.addAll(this.apdo);
            this.apdo.clear();
            object222 = object3.iterator();
            while (object222.hasNext()) {
                object = (hzc)object222.next();
                ((hzc)object).tick();
            }
        }
        if (!this.apdp.isEmpty()) {
            for (Object object222 : this.apdp) {
                object = (hze)this.apdn.get(object222);
                if (object == null || ((hze)object).mtm() > 0) continue;
                boolean bl = false;
                for (Object object8 : this.apdm.values()) {
                    if (((hzc)object8).mtd() == null || !((hzc)object8).mtd().equalsIgnoreCase((String)object222)) continue;
                    bl = true;
                    break;
                }
                ((hze)object).setVisible(false);
                if (bl) continue;
                this.apdn.remove(object222);
                this.apdq.remove(object222);
                if (!hyl.cpl((String)object222)) continue;
                this.apdf.azp((String)object222);
            }
            this.apdp.clear();
        }
        if (!this.apdr.isEmpty()) {
            for (Object object222 : this.apdr) {
                this.aaa(object222.alik, object222.alts, object222.edw);
            }
            this.apdr.clear();
        }
        if (this.apds.size() > this.apdf.msb()) {
            object3 = (String)this.apds.get(0);
            this.apds.remove(0);
            object222 = (hzc)this.apdm.get(object3);
            if (object222 != null) {
                this.apdm.remove(object3);
            }
            this.apdf.azq((String)object3);
        }
    }

    public static SFColorRGBA aaa(String string, SFColorRGBA sFColorRGBA) {
        if (string == null) {
            return sFColorRGBA;
        }
        for (hyi hyi2 : SFGamelogicInfo.btdi) {
            if (!hyi2.apcl.equalsIgnoreCase(string)) continue;
            return hyi2.apcm;
        }
        SFColorRGBA sFColorRGBA2 = lsc.bge(string);
        if (sFColorRGBA2 != null) {
            return sFColorRGBA2;
        }
        return sFColorRGBA;
    }

    public hus mta() {
        hvf hvf2 = this.apde.anpi;
        SFSize sFSize = this.apde.annr.anhk;
        SFPoint sFPoint = this.apde.aae(this.apde.annr.anhj, sFSize);
        hus hus2 = new hus(this.apde, null, sFPoint, sFSize, hvf2, new ked(this.apde.annr.anhl, this.apde.annr.anhm), new hvc(nfb.bqnk), new kec(this.apdh.avuh), new hvd(true), new hva(true));
        koz koz2 = new koz((kbr)this.apde, null, SFPoint.ZERO, hus2.pcy(), this.apde.axaw, true, true, true, true, this.apdh.avuh, nfb.bqyj.fjh());
        Objects.requireNonNull(this.apde.annr);
        hll hll2 = new hll(this, koz2, SFPoint.ZERO, 540);
        hus2.aaz(koz2);
        koz2.aaa(hll2);
        koz2.aaa(hll2);
        return hus2;
    }

    private final void bah(String string) {
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            assert (false);
            return;
        }
        gsk gsk2 = (gsk)this.apdj.getMessageDelegator().aap(13057, this.apdj.getGUID(), net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = null;
        gsk2.TargetPosition = SFVector3.ZERO;
        this.apdj.getMessageDelegator().abd(gsk2);
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }
}

