// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew$Mode;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class SFComponentInventoryEnchantingNew
extends SFComponentInventory {
    public static final SFSize arbz = new SFSize(88, 16);
    private static final int arca = 16;
    public static final SFSize arcb = new SFSize(10, 25);
    private final SFControlButton arcc;
    public final hsa arcd;
    public final SFComponentInventoryEnchantingNew$Mode arce;
    private final EnumMap arcf = new EnumMap(SFEnchantmentConstants$EnchantmentType.class);
    private final nky arcg = new nky();
    public final jac arch;
    private final lev arci;
    private final SFComponentText arcj;
    private final SFComponentText arck;
    private final nky arcl = new nky();
    public izh arcm;
    private lev arcn;
    private SFComponentText arco;
    private SFComponentText arcp;
    public let arcq;
    private final ndk arcr = new inh(this);
    private SFEnchantmentConstants$EnchantmentType arcs = SFEnchantmentConstants$EnchantmentType.PREFIX;
    private final List arct = new ArrayList();
    public SFEnchantmentConstants$EnchantmentSlotTypes arcu = null;
    public SFComponentText arcv = null;
    private SFComponentText arcw = null;
    private final List arcx = new ArrayList();
    private SFComponentText arcy = null;
    private dej arcz = null;
    private iod arda = null;
    private SFPoint ardb = null;
    private SFComponentText ardc = null;
    private kvo ardd = null;
    private SFComponentText arde = null;
    private iuk ardf = null;
    private inz ardg = null;
    private lft ardh = null;
    private kvo ardi = null;
    private SFComponentText ardj = null;
    private final ndk ardk = new inq(this);
    private final ndk ardl = new inr(this);
    public String ardm = "";
    private boolean ardn = false;
    private boolean ardo = false;
    private boolean ardp = false;
    private final ndk ardq = new ins(this);
    private final ndk ardr = new inu(this);
    private SFComponentText ards = null;
    private SFComponentText ardt = null;
    private SFComponentText ardu = null;
    public boolean ardv = false;
    public lfp ardw = null;
    private final ndk ardx = new inv(this);
    private final ndn ardy = new inw(this);
    private final ndk ardz = new inx(this);
    private final ndk area = new iny(this);
    private final ndk areb = new ini(this);
    private final ndk arec = new inj(this);
    private final ndk ared = new ink(this);
    private final ndk aree = new inl(this);
    private final ndk aref = new inm(this);
    private boolean Initialized;
    private iod areg;
    private final ArrayList areh = new ArrayList();
    public hsc arbb;
    private final int arei;
    private SFComponentText aqxe;
    private leg arej;
    private SFControlButton arek;

    public void ndv() {
        if (this.ardf == null) {
            return;
        }
        hjv hjv2 = this.ndf().aofr.oaf();
        boolean bl = hjv2.aljo && hjv2.aljn != null && hjv2.aljn.mkk().aab(hsa.aoeh);
        this.ardf.bew(!bl);
        if (this.ardg != null) {
            this.ardg.bew(!bl);
            if (bl) {
                this.ardg.bdx(this.ardm);
            }
        }
        if (this.ardh != null) {
            this.ardh.bew(!bl);
        }
        if (bl) {
            double d = hjv2.aljs - hjv2.aljq;
            this.ardf.abh(0.0f, 1.0f);
            this.ardf.ahn(d > 0.0 ? (this.nde().axkj.ryj() - hjv2.aljq) / d : 0.0);
        }
    }

    public String ndw() {
        izm izm2;
        if (this.arcm != null && (izm2 = (izm)this.arcm.prk()) != null && !izm2.nqx() && izm2.aswc != null && izm2.aswc.trim().length() > 0) {
            return izm2.aswc;
        }
        if (this.arbb != null) {
            return this.arbb.mia().fjh();
        }
        return "";
    }

    public void ndx() {
        if (this.ardi == null || this.ardj == null) {
            return;
        }
        boolean bl = this.nea() != null;
        this.ardi.bew(!bl);
        this.ardj.bew(!bl);
        if (bl) {
            int n = 100;
            this.ardj.bdx(Integer.toString(n * this.neu()));
        }
    }

    public SFComponentInventoryEnchantingNew(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, htr htr2, hsa hsa2) {
        this(sFGuiDarkfall, string, sFPoint, htr2, hsa2, SFComponentInventoryEnchantingNew$Mode.ENCHANT);
    }

    public SFComponentInventoryEnchantingNew(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, htr htr2, hsa hsa2, SFComponentInventoryEnchantingNew$Mode sFComponentInventoryEnchantingNew$Mode) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(760, 500), new lbb(sFGuiDarkfall.annr.andp, SFColorRGBA.COLORSHIFT_NEUTRAL), htr2, null);
        this.arcd = hsa2;
        this.arce = sFComponentInventoryEnchantingNew$Mode;
        if (sFComponentInventoryEnchantingNew$Mode == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE) {
            this.arcs = SFEnchantmentConstants$EnchantmentType.TRANSMUTATION;
        }
        this.arbb = null;
        kuh kuh2 = new kuh(sFGuiDarkfall, null, new SFPoint(8, 56), new SFSize(412, 144), sFGuiDarkfall.axar);
        this.aal(kuh2);
        int n = sFGuiDarkfall.annr.anel.H;
        this.areg = new iod(this, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM, new SFPoint(14, 80));
        this.aqxe = new SFComponentText(sFGuiDarkfall, null, new SFPoint(26, 6), new SFSize(400, 16), sFGuiDarkfall.awwn, nfb.brdy.fjh());
        this.aal(this.aqxe);
        this.aqxe.bew(true);
        this.arcj = new SFComponentText(sFGuiDarkfall, null, new SFPoint(22, 45), new SFSize(293, 16), sFGuiDarkfall.awvu, nfb.brdz.fjh());
        this.aal(this.arcj);
        this.arcj.bew(true);
        this.ards = new SFComponentText(sFGuiDarkfall, null, new SFPoint(14, 60), new SFSize(80, 16), sFGuiDarkfall.awwn, (sFComponentInventoryEnchantingNew$Mode == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE ? nfb.brht : nfb.brhs).fjh());
        this.aal(this.ards);
        this.ardu = new SFComponentText(sFGuiDarkfall, null, new SFPoint(100, 60), new SFSize(200, 16), sFGuiDarkfall.awwn, nfb.brhu.fjh());
        this.aal(this.ardu);
        this.ardt = new SFComponentText(sFGuiDarkfall, null, new SFPoint(330, 60), new SFSize(80, 16), sFGuiDarkfall.awwn, nfb.brhv.fjh());
        this.aal(this.ardt);
        this.arcy = new SFComponentText(sFGuiDarkfall, null, new SFPoint(14, 180), new SFSize(440, 16), sFGuiDarkfall.awwn, "");
        this.aal(this.arcy);
        this.arcy.bew(true);
        this.arde = new SFComponentText(sFGuiDarkfall, null, new SFPoint(14, 202), new SFSize(260, 16), sFGuiDarkfall.awwn, "");
        this.aal(this.arde);
        this.arde.bew(true);
        this.arck = new SFComponentText(sFGuiDarkfall, null, new SFPoint(336, 180), new SFSize(120, 250), sFGuiDarkfall.awwf, nfb.brea.fjh());
        this.aal(this.arck);
        this.arck.bew(true);
        int n2 = 20;
        n = 66;
        kuh kuh3 = new kuh(sFGuiDarkfall, null, new SFPoint(n2 - 4, n - 4), new SFSize(301, 109), sFGuiDarkfall.axar);
        this.aal(kuh3);
        kuh3.bew(true);
        this.arci = new lev((kbr)sFGuiDarkfall, null, new SFPoint(n2, n), new SFSize(293, 101), sFGuiDarkfall.axad);
        n += this.arci.ovu();
        n += sFGuiDarkfall.annr.andy.Y;
        this.aal(this.arci);
        this.arci.bew(true);
        hsa hsa3 = hsa.cxo(SFSkillConstants.wgw);
        this.arch = new jac(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.arcg, sFGuiDarkfall.annr.amqy);
        this.arci.pvk().ouf().aaa(this.arch);
        this.arei = n;
        n += sFGuiDarkfall.annr.anel.H;
        n2 = sFGuiDarkfall.annr.aneo.W * 2 + sFGuiDarkfall.annr.anel.W;
        int n3 = (this.ovt() - n2) / 2;
        int n4 = 478;
        if (sFComponentInventoryEnchantingNew$Mode == SFComponentInventoryEnchantingNew$Mode.ENCHANT) {
            this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(478, 290), new SFSize(120, 16), sFGuiDarkfall.awwn, nfb.bria.fjh()));
            this.arej = new leg(sFGuiDarkfall, null, new SFPoint(478, 308), new SFSize(78, 28), sFGuiDarkfall.axbz, 1.0, 100.0, 1.0, 0, 1.0);
            this.aal(this.arej);
            this.arek = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(564, 308), new SFSize(56, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brib.fjh());
            this.arek.pti().aaa(true, this.area);
            this.aal(this.arek);
        }
        this.arcc = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(478, 348), new SFSize(200, 34), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqys.fjh());
        this.arcc.pti().aaa(true, this.ardz);
        this.aal(this.arcc);
        this.arcc.bga(true);
        ium ium2 = new ium(sFGuiDarkfall.annr.amyh, new SFColorRGBA(0.34117648f, 0.34117648f, 0.34117648f, 1.0f), sFGuiDarkfall.annr.amyj, sFGuiDarkfall.annr.amyv);
        this.ardf = new iuk(sFGuiDarkfall, null, new SFPoint(478, 388), new SFSize(200, 20), ium2, 0.0f, 100.0f, 0.0f, nly.bube);
        this.aal(this.ardf);
        this.ardf.bew(true);
        this.ardg = new inz(sFGuiDarkfall, null, new SFPoint(478, 392), new SFSize(200, 14), sFGuiDarkfall.awwd, "");
        this.aal(this.ardg);
        this.ardg.bew(true);
        this.ardh = new lft((kbr)sFGuiDarkfall, null, new SFPoint(682, 389), new SFSize(18, 18), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, new nki(24, 24, "gui/crafting/queue_item_cancel.dds", "gui/crafting/queue_item_cancel.dds", true, true));
        this.ardh.pti().aaa(true, this.ardl);
        this.aal(this.ardh);
        this.ardh.bew(true);
        this.ardi = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(680, 350), new SFSize(20, 20), new nkh(64, 64, "gui/background/coins.dds", true, true));
        this.aal(this.ardi);
        this.ardj = new SFComponentText(sFGuiDarkfall, null, new SFPoint(702, 353), new SFSize(54, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.ardj);
        this.ardi.bew(true);
        this.ardj.bew(true);
        this.ardw = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(336, 226), new SFSize(120, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brhy.fjh());
        this.ardw.pti().aaa(true, this.ardx);
        this.aal(this.ardw);
        this.ardw.bew(true);
        n3 += this.arcc.ovt();
        n3 += sFGuiDarkfall.annr.anel.W;
        n += this.arcc.ovu();
        n += sFGuiDarkfall.annr.anel.W;
        n2 = 478;
        this.arco = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 8), new SFSize(285, 16), sFGuiDarkfall.awwn, (sFComponentInventoryEnchantingNew$Mode == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE ? nfb.brid : nfb.bric).fjh());
        this.aal(this.arco);
        this.arcq = new let(sFGuiDarkfall, null, new SFPoint(n2, 26), new SFSize(281, 22), sFGuiDarkfall.axag, 40);
        this.aal(this.arcq);
        kuh kuh4 = new kuh(sFGuiDarkfall, null, new SFPoint(n2 - 4, 52), new SFSize(289, 222), sFGuiDarkfall.axar);
        this.aal(kuh4);
        this.arcn = new lev((kbr)sFGuiDarkfall, null, new SFPoint(n2, 56), new SFSize(281, 214), sFGuiDarkfall.axad);
        this.aal(this.arcn);
        this.ndy();
        this.arcm = new izh(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.arcl);
        this.arcn.pvk().ouf().aaa(this.arcm);
        this.arcm.aaa(new inn(this));
        this.arcm.nqs();
        this.ardd = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(14, 20), new SFSize(30, 30), nkh.btxu);
        this.aal(this.ardd);
        this.ardd.bew(true);
        this.ardc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(48, 24), new SFSize(414, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.ardc);
        this.ndn();
        this.ndm();
    }

    private void ndy() {
        this.bba(null);
    }

    public void bba(String string) {
        Object object;
        Object object2;
        boolean bl;
        this.arcl.slr();
        String string2 = string == null ? "" : string.trim().toLowerCase();
        boolean bl2 = bl = string2.length() > 0;
        if (this.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE) {
            this.aao(string2, bl);
            return;
        }
        LinkedHashMap<Object, izm> linkedHashMap = new LinkedHashMap<Object, izm>();
        for (Object object3 : SFGamelogicInfo.scd().values()) {
            Object object4 = SFEnchantRecipeCatalog.aab((dej)object3, false);
            if (bl && (object4 == null || !((String)object4).toLowerCase().contains(string2))) continue;
            object2 = new izm((String)object4, (dej)object3, false);
            if (bl) {
                this.arcl.aaa(object2, (Object)null, (Object)null);
                continue;
            }
            object = this.aaa((SFRecipeEnchantment)object3);
            izm izm2 = (izm)linkedHashMap.get(object);
            if (izm2 == null) {
                izm2 = new izm((String)object, null, false);
                linkedHashMap.put(object, izm2);
                this.arcl.aaa((Object)izm2, (Object)null, (Object)null);
            }
            this.arcl.aaa(object2, (Object)izm2, null);
        }
        Object object5 = null;
        for (Object object4 : SFGamelogicInfo.sce().values()) {
            if (!((SFRecipeTransmutation)object4).isGemRecipe()) continue;
            object2 = SFEnchantRecipeCatalog.aab((dej)object4, true);
            if (bl && (object2 == null || !((String)object2).toLowerCase().contains(string2))) continue;
            object = new izm((String)object2, (dej)object4, true);
            if (bl) {
                this.arcl.aaa(object, (Object)null, (Object)null);
                continue;
            }
            if (object5 == null) {
                object5 = new izm(nfb.cxqo.fjh(), null, false);
                this.arcl.aaa(object5, (Object)null, (Object)null);
            }
            this.arcl.aaa(object, object5, null);
        }
    }

    private void aao(String string, boolean bl) {
        int n;
        int n2 = n = this.arbb != null ? this.arbb.aobs.Type : 0;
        if (n <= 0 || this.aoj(n)) {
            return;
        }
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            if (!this.aaa(sFRecipeTransmutation, n)) continue;
            String string2 = SFEnchantRecipeCatalog.aab(sFRecipeTransmutation, true);
            if (bl && (string2 == null || !string2.toLowerCase().contains(string))) continue;
            this.arcl.aaa((Object)new izm(string2, sFRecipeTransmutation, true), (Object)null, (Object)null);
        }
    }

    public boolean cyz(int n) {
        if (this.aoj(n)) {
            return false;
        }
        if (SFResourceConstants.buf(n)) {
            return false;
        }
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            SFResourceGroup sFResourceGroup = dho.arc(sFRecipeTransmutation.ResourceGroupName);
            if (sFResourceGroup == null || !sFResourceGroup.containsResource(n)) continue;
            return true;
        }
        return false;
    }

    private boolean aoj(int n) {
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            if (sFRecipeTransmutation.TargetResourceType != n) continue;
            return true;
        }
        return false;
    }

    private boolean aaa(SFRecipeTransmutation sFRecipeTransmutation, int n) {
        SFResourceGroup sFResourceGroup = dho.arc(sFRecipeTransmutation.ResourceGroupName);
        if (sFResourceGroup == null || !sFResourceGroup.containsResource(n)) {
            return false;
        }
        if (sFRecipeTransmutation.TargetResourceType <= 0) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return sFListItemTree.adz(sFRecipeTransmutation.TargetResourceType, sFListItemTree.dxi(n));
    }

    private String aaa(SFRecipeEnchantment sFRecipeEnchantment) {
        String string = sFRecipeEnchantment.getResourceGroupName();
        if (string == null) {
            return "Other";
        }
        String string2 = string.trim().toLowerCase();
        if (string2.equals("weapons")) {
            return "Weapons";
        }
        if (string2.equals("magestaffs")) {
            return "Staves";
        }
        if (string2.equals("general")) {
            return "Attribute Bonuses";
        }
        if (string2.equals("apparel")) {
            String string3;
            String string4 = sFRecipeEnchantment.getEnchantmentName();
            if (string4 != null && ((string3 = string4.toLowerCase()).contains("protection") || string3.contains("resist"))) {
                return "Protection";
            }
            return "Apparel";
        }
        if (string2.length() > 0) {
            return Character.toUpperCase(string.charAt(0)) + string.substring(1);
        }
        return "Other";
    }

    private String aaa(SFRecipeTransmutation sFRecipeTransmutation) {
        if (sFRecipeTransmutation.TargetResourceType <= 0) {
            return "Other";
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = sFListItemTree.dxi(sFRecipeTransmutation.TargetResourceType);
        if (n <= 0) {
            return "Other";
        }
        String string = SFResourceConstants.brs(n).fjh();
        if (string == null || string.trim().length() == 0) {
            string = sFListItemTree.dww(n);
        }
        return string != null && string.trim().length() > 0 ? string : "Other";
    }

    public void ndz() {
        Object object;
        if (this.arcm == null) {
            return;
        }
        izm izm2 = (izm)this.arcm.prk();
        if (izm2 == null || izm2.nqx() || izm2.aswd == null) {
            if (this.ardc != null) {
                this.ardc.bdx("");
            }
            if (this.ardd != null) {
                this.ardd.bew(true);
            }
            return;
        }
        if (this.arcz != null && izm2.aswd != this.arcz) {
            this.nen();
        }
        this.arcz = izm2.aswd;
        this.ardo = true;
        this.neq();
        if (this.ardc != null) {
            this.ardc.bdx(izm2.aswc);
        }
        if (this.ardd != null) {
            object = SFEnchantRecipeCatalog.aag(izm2);
            if (object != null) {
                this.ardd.aag((nkh)object);
                this.ardd.bew(false);
            } else {
                this.ardd.bew(true);
            }
        }
        Object object2 = object = izm2.aswe ? SFEnchantmentConstants$EnchantmentType.TRANSMUTATION : SFEnchantmentConstants$EnchantmentType.PREFIX;
        if (object != this.arcs) {
            this.arcs = object;
            this.ndn();
        }
        this.nej();
        this.nem();
        this.nec();
        this.mzm();
    }

    private String aai(String string, int n, int n2) {
        int n3 = this.cza(n);
        String string2 = n3 < n2 ? "! " : "";
        return string2 + string + SFResourceConstants.brs(n).fjh() + " x" + n2 + "   (have " + n3 + ")\n";
    }

    private int cza(int n) {
        int n2 = 0;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        htz htz2 = this.ndf().aofz.aumq;
        for (hsc hsc2 : nle.aaa(htz2.mmo(), hsc.class)) {
            if (hsc2 == null || !sFListItemTree.adz(hsc2.aobs.Type, n)) continue;
            n2 += hsc2.mjz();
        }
        return n2;
    }

    private dej nea() {
        if (this.arcm == null) {
            return null;
        }
        izm izm2 = (izm)this.arcm.prk();
        if (izm2 == null || izm2.nqx()) {
            return null;
        }
        return izm2.aswd;
    }

    public int aas(hsc hsc2) {
        int n = hsc2.aobs.Type;
        if (this.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE ? this.cyz(n) : SFResourceConstants.bri(n)) {
            return SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal();
        }
        dej dej2 = this.nea();
        if (dej2 == null) {
            return -1;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (dej2.RareIngredient != null && sFListItemTree.adz(n, dej2.RareIngredient.ResourceType)) {
            return this.neb();
        }
        if (dej2.Ingredients != null) {
            int n2 = dej2.Ingredients.length;
            for (int i = 0; i < n2; ++i) {
                if (dej2.Ingredients[i] == null || !sFListItemTree.adz(n, dej2.Ingredients[i].ResourceType)) continue;
                return this.czb(i);
            }
        }
        return -1;
    }

    private int neb() {
        return this.arcs == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION ? SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT.ordinal() : SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT.ordinal();
    }

    private int czb(int n) {
        if (this.arcs == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION) {
            switch (n) {
                case 0: {
                    return SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_1.ordinal();
                }
                case 1: {
                    return SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_2.ordinal();
                }
            }
            return SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_3.ordinal();
        }
        switch (n) {
            case 0: {
                return SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_1.ordinal();
            }
            case 1: {
                return SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_2.ordinal();
            }
        }
        return SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_3.ordinal();
    }

    private void nec() {
        boolean bl;
        this.ndx();
        if (this.arcy == null) {
            return;
        }
        ioc ioc2 = this.arcs != null ? (ioc)this.arcf.get((Object)this.arcs) : null;
        boolean bl2 = bl = this.arbb != null && ioc2 != null && ioc2.ndq();
        if (!bl) {
            this.arcy.bew(true);
            return;
        }
        izm izm2 = this.arcm != null ? (izm)this.arcm.prk() : null;
        String string = null;
        if (izm2 != null && !izm2.nqx()) {
            float f = this.ned();
            String string2 = string = f >= 0.0f ? izm2.aswc + " " + SFComponentInventoryEnchantingNew.asy(f) : izm2.aswc;
        }
        if (string != null) {
            StringBuilder stringBuilder = new StringBuilder();
            float f = this.nef();
            if (f >= 0.0f) {
                stringBuilder.append(nfb.brie.aad(new nly(SFComponentInventoryEnchantingNew.asy(f))).fjh()).append("   ");
            }
            stringBuilder.append((this.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE ? nfb.brig : nfb.brif).aad(new nly(string)).fjh());
            this.arcy.bdx(stringBuilder.toString());
            this.arcy.bew(false);
        } else {
            this.arcy.bew(true);
        }
    }

    private float ned() {
        dej dej2 = this.nea();
        if (!(dej2 instanceof SFRecipeEnchantment)) {
            return -1.0f;
        }
        azm azm2 = ((SFRecipeEnchantment)dej2).getEnchantmentInfo();
        if (azm2 == null) {
            return -1.0f;
        }
        float f = azm2.getEnchantmentMagnitude();
        float f2 = this.nee();
        if (f2 < 0.0f) {
            return -1.0f;
        }
        float f3 = (1.2f * f2 + 5.0f) * f / 85.0f;
        if (f3 > 100.0f) {
            f3 = 100.0f;
        }
        return f3;
    }

    private float nee() {
        SFEnchantmentConstants$SlotType[] sFEnchantmentConstants$SlotTypeArray;
        ioc ioc2;
        ioc ioc3 = ioc2 = this.arcs != null ? (ioc)this.arcf.get((Object)this.arcs) : null;
        if (ioc2 == null) {
            return -1.0f;
        }
        float f = 0.0f;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : sFEnchantmentConstants$SlotTypeArray = new SFEnchantmentConstants$SlotType[]{SFEnchantmentConstants$SlotType.INGREDIENT_1, SFEnchantmentConstants$SlotType.INGREDIENT_2, SFEnchantmentConstants$SlotType.INGREDIENT_3}) {
            hsc hsc2;
            iod iod2 = ioc2.aac(sFEnchantmentConstants$SlotType);
            hsc hsc3 = hsc2 = iod2 != null ? this.aaa(iod2) : null;
            if (hsc2 == null) continue;
            f += this.czc(hsc2.aobs.Type);
        }
        return f * 5.0f;
    }

    private float nef() {
        float f = this.nee();
        return f < 0.0f ? -1.0f : f / 15.0f;
    }

    private static String asy(float f) {
        String string = String.format("%1.2f", Float.valueOf(f));
        if (string.indexOf(46) >= 0) {
            int n;
            for (n = string.length(); n > 0 && string.charAt(n - 1) == '0'; --n) {
            }
            if (n > 0 && string.charAt(n - 1) == '.') {
                --n;
            }
            string = string.substring(0, n);
        }
        return string;
    }

    private float czc(int n) {
        afu afu2 = (afu)SFResourceConstants.adv(n, 1088);
        return afu2 != null ? afu2.aom() : 0.0f;
    }

    public void bbb(String string) {
        if (this.arde == null) {
            return;
        }
        this.arde.bdx(string);
        this.arde.bew(false);
    }

    public void neg() {
        if (this.arde != null) {
            this.arde.bew(true);
        }
    }

    private int neh() {
        ioc ioc2 = this.arcs != null ? (ioc)this.arcf.get((Object)this.arcs) : null;
        dej dej2 = this.nea();
        if (this.arbb == null || ioc2 == null || dej2 == null) {
            return 0;
        }
        int n = this.arbb.mjz();
        if (dej2.RareIngredient != null) {
            iod iod2 = ioc2.aac(SFEnchantmentConstants$SlotType.RARE_INGREDIENT);
            hsc hsc2 = iod2 != null ? this.aaa(iod2) : null;
            int n2 = Math.max(1, dej2.RareIngredient.gjm);
            n = Math.min(n, (hsc2 != null ? hsc2.mjz() : 0) / n2);
        }
        if (dej2.Ingredients != null) {
            int n3 = dej2.Ingredients.length;
            for (int i = 0; i < n3 && i < SFEnchantmentConstants$SlotType.ListOfValue.size(); ++i) {
                ddz ddz2 = dej2.Ingredients[i];
                if (ddz2 == null) continue;
                iod iod3 = ioc2.aac((SFEnchantmentConstants$SlotType)((Object)SFEnchantmentConstants$SlotType.ListOfValue.get(i)));
                hsc hsc3 = iod3 != null ? this.aaa(iod3) : null;
                int n4 = Math.max(1, ddz2.gjm);
                n = Math.min(n, (hsc3 != null ? hsc3.mjz() : 0) / n4);
            }
        }
        return Math.max(0, n);
    }

    private void nei() {
        ioc ioc2;
        if (this.ards != null && this.areg != null) {
            this.ards.abk(new SFPoint(this.areg.arfy.X, 60));
        }
        ioc ioc3 = ioc2 = this.arcs != null ? (ioc)this.arcf.get((Object)this.arcs) : null;
        if (ioc2 == null) {
            return;
        }
        iod iod2 = ioc2.aac(SFEnchantmentConstants$SlotType.INGREDIENT_1);
        iod iod3 = ioc2.aac(SFEnchantmentConstants$SlotType.RARE_INGREDIENT);
        if (this.ardu != null && iod2 != null) {
            this.ardu.abk(new SFPoint(iod2.arfy.X, 60));
        }
        if (this.ardt != null && iod3 != null) {
            this.ardt.abk(new SFPoint(iod3.arfy.X, 60));
        }
    }

    private void nej() {
        for (SFComponent sFComponent : this.arcx) {
            sFComponent.ous();
        }
        this.arcx.clear();
        if (this.arbb == null) {
            return;
        }
        dej dej2 = this.nea();
        if (dej2 == null) {
            return;
        }
        int n = 26;
        for (ioc ioc2 : this.arcf.values()) {
            for (iod iod2 : ioc2.ney()) {
                int n2 = -1;
                if (SFEnchantmentConstants$EnchantmentSlotTypes.isRareIngredient(iod2.arfx)) {
                    if (dej2.RareIngredient != null) {
                        n2 = dej2.RareIngredient.ResourceType;
                    }
                } else {
                    int n3 = this.aag(iod2.arfx);
                    if (n3 >= 0 && dej2.Ingredients != null && n3 < dej2.Ingredients.length && dej2.Ingredients[n3] != null) {
                        n2 = dej2.Ingredients[n3].ResourceType;
                    }
                }
                if (n2 <= 0) continue;
                SFSize sFSize = iod2.arfz.ovl();
                int n4 = iod2.arfy.X + (sFSize.W - 26) / 2;
                int n5 = iod2.arfy.Y + sFSize.H + 2;
                iob iob2 = new iob(this, this.nde(), null, new SFPoint(n4, n5), new SFSize(26, 26), hry.cxk(n2).fja(), SFResourceConstants.brs(n2).fjh());
                this.aal(iob2);
                this.arcx.add(iob2);
                int n6 = (int)iod2.arga;
                if (n6 < 1) continue;
                inz inz2 = new inz(this.nde(), null, new SFPoint(n4, n5 + 26 - 12), new SFSize(26, 12), this.nde().awwd, "x" + n6);
                this.aal(inz2);
                this.arcx.add(inz2);
            }
        }
    }

    private int aag(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes.SlotType == SFEnchantmentConstants$SlotType.INGREDIENT_1) {
            return 0;
        }
        if (sFEnchantmentConstants$EnchantmentSlotTypes.SlotType == SFEnchantmentConstants$SlotType.INGREDIENT_2) {
            return 1;
        }
        if (sFEnchantmentConstants$EnchantmentSlotTypes.SlotType == SFEnchantmentConstants$SlotType.INGREDIENT_3) {
            return 2;
        }
        return -1;
    }

    private void nek() {
        for (SFComponent sFComponent : this.arct) {
            sFComponent.ous();
        }
        this.arct.clear();
        this.arcu = null;
        if (this.arcv != null) {
            this.arcv.bew(true);
        }
        if (this.arcw != null) {
            this.arcw.bew(true);
        }
        if (this.ardw != null) {
            this.ardw.bew(true);
        }
    }

    public void aah(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        int n;
        int n2;
        Object object22;
        if (sFEnchantmentConstants$EnchantmentSlotTypes != SFEnchantmentConstants$EnchantmentSlotTypes.ITEM && this.arbb == null) {
            this.nek();
            return;
        }
        this.nek();
        this.arcu = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.neq();
        float f = 0.0f;
        hsf hsf2 = this.ndf().aofz.aag(hsa.aoeh);
        if (hsf2 != null) {
            f = hsf2.mkr();
        }
        int n3 = sFEnchantmentConstants$EnchantmentSlotTypes.ordinal();
        boolean bl = SFEnchantmentConstants.aab(sFEnchantmentConstants$EnchantmentSlotTypes);
        htz htz2 = this.ndf().aofz.aumq;
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (Object object22 : nle.aaa(htz2.mmo(), hsc.class)) {
            if (object22 == null) continue;
            int n4 = ((hsc)object22).aobs.Type;
            Integer n5 = (Integer)hashMap.get(n4);
            hashMap.put(n4, (n5 == null ? 0 : n5) + ((hsc)object22).mjz());
        }
        boolean bl2 = sFEnchantmentConstants$EnchantmentSlotTypes != SFEnchantmentConstants$EnchantmentSlotTypes.ITEM || this.arce != SFComponentInventoryEnchantingNew$Mode.TRANSMUTE;
        object22 = new HashSet();
        ArrayList<hsc> arrayList = new ArrayList<hsc>();
        for (hsc hsc2 : nle.aaa(htz2.mmo(), hsc.class)) {
            if (hsc2 == null) continue;
            n2 = hsc2.aobs.Type;
            if (bl2 && !object22.add(n2) || this.aas(hsc2) != n3 || bl && this.arbb != null && SFResourceConstants.bri(this.arbb.aobs.Type) && !SFEnchantmentConstants.abp(this.arbb.aobs.Type, n2)) continue;
            int n4 = n = !bl || SFEnchantmentConstants.aaf(n2, f) ? 1 : 0;
            if (n == 0 && !this.ardv) continue;
            arrayList.add(hsc2);
        }
        if (sFEnchantmentConstants$EnchantmentSlotTypes == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM && this.arce == SFComponentInventoryEnchantingNew$Mode.ENCHANT) {
            Collections.sort(arrayList, new ino(this));
        }
        int n7 = 14;
        int n8 = 250;
        n2 = 64;
        if (sFEnchantmentConstants$EnchantmentSlotTypes == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM && this.arce == SFComponentInventoryEnchantingNew$Mode.ENCHANT) {
            n = 14;
            int n9 = 246;
            int n10 = 3;
            int n11 = 72;
            int n12 = 70;
            ArrayList n24 = new ArrayList();
            float n25 = Float.NEGATIVE_INFINITY;
            for (hsc i : arrayList) {
                float n14 = this.czd(i.aobs.Type);
                if (n14 != n25) {
                    n24.add(new ArrayList());
                    n25 = n14;
                }
                ((List)n24.get(n24.size() - 1)).add(i);
            }
            int n26 = 250;
            for (int list = 0; list < n24.size(); list += 2) {
                int i = 0;
                for (int hsc6 = 0; hsc6 < 2 && list + hsc6 < n24.size(); ++hsc6) {
                    int n5;
                    List n31 = (List)n24.get(list + hsc6);
                    int bl4 = hsc6 == 0 ? 14 : 246;
                    float n32 = this.czd(((hsc)n31.get((int)0)).aobs.Type);
                    inz inz2 = new inz(this.nde(), null, new SFPoint(bl4, n26), new SFSize(220, 14), this.nde().awwn, nfb.brih.aad(new nls((int)n32)).fjh());
                    this.aal(inz2);
                    this.arct.add(inz2);
                    for (n5 = 0; n5 < n31.size(); ++n5) {
                        hsc hsc2 = (hsc)n31.get(n5);
                        int n6 = hsc2.aobs.Type;
                        boolean bl3 = !bl || SFEnchantmentConstants.aaf(n6, f);
                        int n13 = hashMap.containsKey(n6) ? (Integer)hashMap.get(n6) : 0;
                        int n14 = bl4 + n5 % 3 * 72;
                        int n15 = n26 + 16 + n5 / 3 * 70;
                        this.aaa(hsc2, n6, n14, n15, 64, bl3, n13);
                    }
                    n5 = (n31.size() + 3 - 1) / 3;
                    int hsc4 = 16 + n5 * 70;
                    if (hsc4 <= i) continue;
                    i = hsc4;
                }
                n26 += i + 8;
            }
        } else if (sFEnchantmentConstants$EnchantmentSlotTypes == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            n = 76;
            int n22 = 70;
            int n23 = 6;
            for (int i = 0; i < arrayList.size(); ++i) {
                hsc hsc5 = (hsc)arrayList.get(i);
                int n28 = hsc5.aobs.Type;
                int arrayList3 = 14 + i % 6 * 76;
                int inz3 = 250 + i / 6 * 70;
                this.aaa(hsc5, n28, arrayList3, inz3, 64, true, hsc5.mjz());
            }
        } else {
            n = 88;
            int n27 = 72;
            TreeMap<Integer, ArrayList<hsc>> treeMap = new TreeMap<Integer, ArrayList<hsc>>();
            for (hsc object3 : arrayList) {
                int entry = this.cze(object3.aobs.Type);
                ArrayList<hsc> n30 = (ArrayList<hsc>)treeMap.get(entry);
                if (n30 == null) {
                    n30 = new ArrayList<hsc>();
                    treeMap.put(entry, n30);
                }
                n30.add(object3);
            }
            int n29 = 0;
            for (Map.Entry entry : treeMap.entrySet()) {
                int n16 = 14 + n29 * 88;
                inz inz3 = new inz(this.nde(), null, new SFPoint(n16, 250), new SFSize(88, 14), this.nde().awwn, nfb.brii.aad(new nls((Integer)entry.getKey())).fjh());
                this.aal(inz3);
                this.arct.add(inz3);
                List list = (List)entry.getValue();
                for (int i = 0; i < list.size(); ++i) {
                    hsc hsc3 = (hsc)list.get(i);
                    int n17 = hsc3.aobs.Type;
                    boolean bl4 = !bl || SFEnchantmentConstants.aaf(n17, f);
                    int n18 = hashMap.containsKey(n17) ? (Integer)hashMap.get(n17) : 0;
                    this.aaa(hsc3, n17, n16, 266 + i * 72, 64, bl4, n18);
                }
                ++n29;
            }
        }
        if (this.arcv == null) {
            this.arcv = new SFComponentText(this.nde(), null, new SFPoint(14, 226), new SFSize(440, 20), this.nde().aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Choose an item:");
            this.aal(this.arcv);
        }
        if (!this.arct.isEmpty()) {
            this.arcv.bdx(nfb.brhw.fjh());
            this.arcv.bew(false);
            this.nel();
        } else {
            this.arcv.bew(true);
            this.bbc(this.aai(sFEnchantmentConstants$EnchantmentSlotTypes));
        }
        this.ardw.bew(!bl || this.nea() == null);
        this.ardw.ovx();
    }

    private String aai(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        boolean bl;
        boolean bl2 = bl = this.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE;
        if (sFEnchantmentConstants$EnchantmentSlotTypes == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            return bl ? nfb.brhm.fjh() : nfb.brhl.fjh();
        }
        if (this.nea() == null) {
            return bl ? nfb.brho.fjh() : nfb.brhn.fjh();
        }
        return nfb.brhp.fjh();
    }

    private void bbc(String string) {
        if (this.arcw == null) {
            this.arcw = new SFComponentText(this.nde(), null, new SFPoint(14, 250), new SFSize(448, 80), this.nde().awus, "");
            this.aal(this.arcw);
        }
        this.arcw.bdx(string);
        this.arcw.bew(false);
    }

    private void nel() {
        if (this.arcw != null) {
            this.arcw.bew(true);
        }
    }

    public float czd(int n) {
        azl azl2 = SFEnchantmentConstants.aoh(n);
        return azl2 != null ? azl2.chh() : 0.0f;
    }

    private int cze(int n) {
        afu afu2 = (afu)SFResourceConstants.adv(n, 1088);
        if (afu2 == null) {
            return 5;
        }
        int n2 = Math.round(afu2.aom());
        return Math.max(1, Math.min(5, n2));
    }

    private void aaa(hsc hsc2, int n, int n2, int n3, int n4, boolean bl, int n5) {
        String string = SFResourceConstants.brs(n).fjh();
        nkh nkh2 = this.nde().annr.amuq;
        nkh nkh3 = this.nde().annr.amuy;
        kvo kvo2 = new kvo((kbr)this.nde(), null, new SFPoint(n2, n3), new SFSize(n4, n4), nkh2);
        this.aal(kvo2);
        this.arct.add(kvo2);
        nkh nkh4 = hsc2.aobs.fja();
        int n6 = nkh4.btxx.W > 0 ? nkh4.btxx.W : n4;
        int n7 = nkh4.btxx.H > 0 ? nkh4.btxx.H : n4;
        int n8 = n2 + (n4 - n6) / 2;
        int n9 = n3 + (n4 - n7) / 2;
        ioa ioa2 = new ioa(this, this.nde(), null, new SFPoint(n8, n9), new SFSize(n6, n7), nkh4, hsc2, string);
        ioa2.aaa(kvo2, nkh2, nkh3);
        this.aal(ioa2);
        this.arct.add(ioa2);
        String string2 = (bl ? "x" : "!x") + (n5 > 999 ? "999+" : String.valueOf(n5));
        inz inz2 = new inz(this.nde(), null, new SFPoint(n2 + 2, n3 + n4 - 14), new SFSize(n4 - 2, 14), this.nde().awvu, string2);
        this.aal(inz2);
        this.arct.add(inz2);
    }

    public void aat(hsc hsc2) {
        if (this.arcu == null || hsc2 == null) {
            return;
        }
        int n = this.arcu.ordinal();
        hsc hsc3 = this.czf(hsc2.aobs.Type);
        if (hsc3 == null) {
            hsc3 = hsc2;
        }
        this.ndf().aaa(hsc3, this, null, n, true);
        this.nek();
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.arej != null && this.arej.ovv().contains(this.ovk())) {
            this.arej.owt();
        }
        if (this.arcq != null && this.arcq.ovv().contains(this.ovk())) {
            this.arcq.owt();
        }
        this.arda = null;
        this.ardb = null;
        iod iod2 = this.aap(this.ovk());
        if (iod2 != null && iod2.arfx != SFEnchantmentConstants$EnchantmentSlotTypes.ITEM && this.arbb != null && this.aaa(iod2) != null) {
            this.arda = iod2;
            this.ardb = this.ovk();
        }
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.arda != null && this.ardb != null) {
            SFPoint sFPoint = this.ovk();
            int n = sFPoint.X - this.ardb.X;
            int n2 = sFPoint.Y - this.ardb.Y;
            boolean bl = n * n + n2 * n2 <= 16;
            iod iod2 = this.arda;
            this.arda = null;
            this.ardb = null;
            if (bl && this.arbb != null && this.aaa(iod2) != null) {
                this.aah(iod2.arfx);
            }
        }
    }

    private iod aap(SFPoint sFPoint) {
        for (iod iod2 : this.areh) {
            if (!new SFRectangle(iod2.arfy, iod2.arfz.ovl()).contains(sFPoint)) continue;
            return iod2;
        }
        return null;
    }

    private iod aaj(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        for (iod iod2 : this.areh) {
            if (iod2.arfx != sFEnchantmentConstants$EnchantmentSlotTypes) continue;
            return iod2;
        }
        return null;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.ardn = true;
        this.ndm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public boolean cww(int n) {
        if (this.arci != null) {
            this.arci.ddz(n);
        }
        if (this.arcn != null) {
            this.arcn.ddz(n);
        }
        return true;
    }

    @Override
    public void lzv() {
        assert (this.Initialized);
        super.lzv();
        this.ndm();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
    }

    @Override
    protected SFPoint aal(hsc hsc2) {
        iod iod2 = this.aau(hsc2);
        if (iod2 == null) {
            return new SFPoint(0, 0);
        }
        return this.aaa(hsc2, iod2);
    }

    @Override
    protected boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        iod iod2;
        Object object;
        assert (n == -1);
        hsc hsc2 = ipi2.ngb();
        if (!bl) {
            Object object2 = object = hsc2.mkd() == null ? "outside" : "at " + String.valueOf(this.aau(hsc2));
        }
        if ((iod2 = this.aab((SFPoint)(object = this.ovk()), hsc2)) == null) {
            return false;
        }
        if (!iod2.aaw(hsc2)) {
            return false;
        }
        if (this.arbb != null && SFResourceConstants.bri(this.arbb.aobs.Type)) {
            if (this.bcg(this.ndf().aofv.ojh()) >= 1 && !bl) {
                this.ndf().aaa(null, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_TOO_MANY_INGREDIENTS);
                return false;
            }
            if (SFEnchantmentConstants.aab(iod2.arfx) && !SFEnchantmentConstants.abp(this.arbb.aobs.Type, hsc2.aobs.Type)) {
                return false;
            }
        }
        return super.aaa(ipi2, bl, bl2, iod2.arfx.ordinal());
    }

    @Override
    protected void ndd() {
        Object object;
        hsc hsc2 = null;
        for (Object object2 : this.aqzq.mmo()) {
            if (!(object2 instanceof hsc) || ((hsc)(object = (hsc)object2)).mkd() != SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) continue;
            hsc2 = object;
            break;
        }
        this.aap(hsc2);
        for (Object object2 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
            object = (ioc)this.arcf.get(object2);
            if (object == null) continue;
            aft aft2 = this.arbb != null ? this.arbb.cxr(((SFEnchantmentConstants$EnchantmentType)((Object)object2)).AttributeType) : null;
            ((ioc)object).aag(aft2);
        }
        super.ndd();
        this.ndm();
    }

    @Override
    protected Collection mmz() {
        ArrayList<hsc> arrayList = new ArrayList<hsc>(super.mmz());
        for (ioc ioc2 : this.arcf.values()) {
            for (iod iod2 : ioc2.ney()) {
                hsc hsc2 = iod2.nfa();
                if (hsc2 == null) continue;
                arrayList.add(hsc2);
            }
        }
        return arrayList;
    }

    @Override
    protected void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint, int n3) {
        assert (n3 == -1);
        iod iod2 = this.aab(sFPoint, hsc2);
        if (iod2 == null) {
            return;
        }
        if (!iod2.aaw(hsc2)) {
            return;
        }
        super.aaa(hsc2, n, n2, sFPoint, iod2.arfx.ordinal());
    }

    @Override
    public boolean aap(SFPersistence sFPersistence) {
        assert (nfe.ahn(sFPersistence));
        return false;
    }

    @Override
    protected boolean aab(hsc hsc2, SFPoint sFPoint) {
        return false;
    }

    private iod aau(hsc hsc2) {
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = hsc2.mkd();
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return null;
        }
        for (iod iod2 : this.areh) {
            if (sFEnchantmentConstants$EnchantmentSlotTypes != iod2.arfx) continue;
            return iod2;
        }
        return null;
    }

    private SFPoint aaa(hsc hsc2, iod iod2) {
        SFRectangle sFRectangle = hsc2.mjw().ftw();
        SFPoint sFPoint = iod2.arfy;
        SFSize sFSize = iod2.arfz.ovl();
        sFPoint = new SFPoint(sFPoint.X + (sFSize.W - sFRectangle.W) / 2, sFPoint.Y + (sFSize.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    public void ndm() {
        boolean bl;
        boolean bl2;
        if (this.ardn && !this.ndf().aofv.ojh() && this.nde().anru.ory() != null) {
            this.ardn = false;
            this.neo();
        }
        if (this.ardp && !this.ndf().aofv.ojh() && this.nde().anru.ory() != null) {
            this.ardp = false;
            this.nen();
        }
        this.arcc.bga(!(bl2 = this.bcf(bl = this.ndf().aofv.ojh())));
        if (this.arbb == null) {
            this.aqxe.bdx(nfb.brdy.fjh());
        } else {
            this.aqxe.bdx(this.arbb.mia().fjh());
        }
        for (ipi ipi2 : nle.aaa(this.oxp(), ipi.class)) {
            hsc hsc2 = ipi2.ngb();
            iod iod2 = this.aau(hsc2);
            if (iod2 == null) continue;
            SFPoint sFPoint = this.aaa(hsc2, iod2);
            ipi2.aaa(sFPoint, (float)this.axfv.ozj());
        }
        this.nem();
        if (this.arej != null) {
            int n = this.net();
            if ((int)this.arej.pvh().oub() > n) {
                this.arej.pvh().ahg(n);
            }
        }
        this.nec();
        this.mzm();
    }

    private void nem() {
        boolean bl = this.arbb != null;
        for (iod iod2 : this.areh) {
            boolean bl2;
            boolean bl3 = iod2.arfx == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM;
            boolean bl4 = !bl3 && !bl;
            iod2.aus(bl4);
            boolean bl5 = bl2 = this.aaa(iod2) != null;
            if (bl2 || bl4) {
                iod2.bch(false);
                continue;
            }
            iod2.bbd(nfb.brhx.fjh());
            iod2.bch(true);
        }
    }

    public void mzm() {
        this.nep();
        htz htz2 = this.ndf().aofz.aumq;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        Collection collection = htz2.mmo();
        this.arcg.slr();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        int n = 0;
        for (hrv hrv2 : collection) {
            if (hrv2 instanceof hsc && !hashSet.add(hrv2.aobs.Type) || !(hrv2 instanceof hsc)) continue;
            ngx ngx2 = sFListItemTree.dxj(hrv2.aobs.Type);
            n += this.aaa(this.arcg, (hsc)hrv2, null);
        }
        this.arch.nrf();
    }

    private int aaa(nky nky2, hsc hsc2, hsc hsc3) {
        if (SFGamelogicInfo.sby().adz(hsc2.aobs.Type, SFResourceConstants.umi)) {
            return 0;
        }
        if (this.aas(hsc2) < 0) {
            return 0;
        }
        nky2.aaa((Object)hsc2, (Object)hsc3, null);
        return 1;
    }

    private boolean bcf(boolean bl) {
        if (bl) {
            return false;
        }
        if (this.areg == null || this.aaa(this.areg) == null) {
            return false;
        }
        for (ioc ioc2 : this.arcf.values()) {
            if (!ioc2.ndq()) continue;
            return true;
        }
        return false;
    }

    private int bcg(boolean bl) {
        if (bl) {
            return 0;
        }
        int n = 0;
        for (ioc ioc2 : this.arcf.values()) {
            if (!ioc2.ndq()) continue;
            ++n;
        }
        return n;
    }

    private iod aab(SFPoint sFPoint, hsc hsc2) {
        iod iod2 = this.aaq(sFPoint);
        if (iod2 != null) {
            return iod2;
        }
        iod2 = this.aab(sFPoint, hsc2, true);
        if (iod2 != null) {
            return iod2;
        }
        iod2 = this.aab(sFPoint, hsc2, false);
        return iod2;
    }

    private iod aaq(SFPoint sFPoint) {
        for (iod iod2 : this.areh) {
            if (!iod2.arfz.ovv().contains(sFPoint)) continue;
            return iod2;
        }
        return null;
    }

    private iod aab(SFPoint sFPoint, hsc hsc2, boolean bl) {
        iod iod2 = null;
        int n = 0;
        for (iod iod3 : this.areh) {
            hsc hsc3;
            if (hsc2 != null && !iod3.aaw(hsc2) || bl && (iod3.nfa() != null || (hsc3 = this.aaa(iod3)) != null && hsc3 != hsc2)) continue;
            int n2 = sFPoint.distanceSq(iod3.nez());
            if (iod2 != null && n2 >= n) continue;
            iod2 = iod3;
            n = n2;
        }
        return iod2;
    }

    public static final nlg aab(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType) {
        switch (sFEnchantmentConstants$EnchantmentType) {
            case PREFIX: {
                return nfb.brec;
            }
            case POSTFIX: {
                return nfb.bred;
            }
            case TRANSMUTATION: {
                return nfb.bree;
            }
        }
        assert (false);
        return null;
    }

    private static final nlg aab(SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType) {
        switch (sFEnchantmentConstants$SlotType) {
            case INGREDIENT_1: {
                return nfb.breg;
            }
            case INGREDIENT_2: {
                return nfb.breh;
            }
            case INGREDIENT_3: {
                return nfb.brei;
            }
            case RARE_INGREDIENT: {
                return nfb.brej;
            }
        }
        assert (false);
        return null;
    }

    private void aap(hsc hsc2) {
        if (hsc2 == this.arbb) {
            return;
        }
        boolean bl = this.arbb != null && hsc2 == null;
        this.arbb = hsc2;
        this.czh(1);
        if (bl) {
            this.nen();
        }
        this.ndn();
    }

    private void nen() {
        if (this.ndf().aofv.ojh()) {
            this.ardp = true;
            return;
        }
        SFComponentInventory sFComponentInventory = this.nde().anru.ory();
        if (sFComponentInventory == null) {
            return;
        }
        for (ioc ioc2 : this.arcf.values()) {
            for (iod iod2 : ioc2.ney()) {
                hsc hsc2;
                if (iod2.arfx == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM || (hsc2 = this.aaa(iod2)) == null) continue;
                this.ndf().aaa(hsc2, sFComponentInventory);
            }
        }
    }

    private void neo() {
        SFComponentInventory sFComponentInventory = this.nde().anru.ory();
        if (sFComponentInventory == null) {
            return;
        }
        ArrayList<hsc> arrayList = new ArrayList<hsc>();
        for (hrv hrv2 : this.aqzq.mmo()) {
            if (!(hrv2 instanceof hsc)) continue;
            arrayList.add((hsc)hrv2);
        }
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            this.ndf().aaa((hsc)arrayList.get(i), sFComponentInventory);
        }
    }

    private void nep() {
        if (!this.ardo) {
            return;
        }
        if (this.ndf().aofv.ojh()) {
            return;
        }
        if (this.arbb == null) {
            return;
        }
        ioc ioc2 = this.arcs != null ? (ioc)this.arcf.get((Object)this.arcs) : null;
        dej dej2 = this.nea();
        if (ioc2 == null || dej2 == null || dej2.RareIngredient == null) {
            this.ardo = false;
            return;
        }
        iod iod2 = ioc2.aac(SFEnchantmentConstants$SlotType.RARE_INGREDIENT);
        if (iod2 == null) {
            this.ardo = false;
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        hsc hsc2 = this.aaa(iod2);
        if (hsc2 != null) {
            if (sFListItemTree.adz(hsc2.aobs.Type, dej2.RareIngredient.ResourceType)) {
                this.ardo = false;
            }
            return;
        }
        if (this.nde().anru.ory() == null) {
            return;
        }
        this.ardo = false;
        hsc hsc3 = this.czg(dej2.RareIngredient.ResourceType);
        if (hsc3 != null) {
            this.ndf().aaa(hsc3, this, null, iod2.arfx.ordinal(), true);
        }
    }

    private void neq() {
        if (this.ndf().aofv.ojh()) {
            return;
        }
        htz htz2 = this.ndf().aofz.aumq;
        HashMap<Long, ArrayList<Object>> hashMap = new HashMap<Long, ArrayList<Object>>();
        for (Object object : nle.aaa(htz2.mmo(), hsc.class)) {
            int n;
            if (object == null || !SFResourceConstants.buv(n = ((hsc)object).aobs.Type) || this.aas((hsc)object) < 0) continue;
            boolean bl = SFResourceConstants.acu(n, ((hsc)object).acz(12592) != null);
            long l = (long)n << 1 | (bl ? 1L : 0L);
            ArrayList<Object> arrayList = (ArrayList<Object>)hashMap.get(l);
            if (arrayList == null) {
                arrayList = new ArrayList<Object>();
                hashMap.put(l, arrayList);
            }
            arrayList.add(object);
        }
        for (Object object : hashMap.values()) {
            if (((ArrayList)object).size() <= 1) continue;
            hsc hsc2 = (hsc)((ArrayList)object).get(0);
            int n = ((ArrayList)object).size();
            for (int i = 1; i < n; ++i) {
                if (((hsc)((ArrayList)object).get(i)).mjz() <= hsc2.mjz()) continue;
                hsc2 = (hsc)((ArrayList)object).get(i);
            }
            ArrayList<hsc> arrayList = new ArrayList<hsc>();
            int n2 = ((ArrayList)object).size();
            for (n = 0; n < n2; ++n) {
                if (((ArrayList)object).get(n) == hsc2) continue;
                arrayList.add((hsc)((ArrayList)object).get(n));
            }
            this.ndf().aaa(arrayList.toArray(new hsc[arrayList.size()]), hsc2);
        }
    }

    public hsc czf(int n) {
        htz htz2 = this.ndf().aofz.aumq;
        hsc hsc2 = null;
        for (hsc hsc3 : nle.aaa(htz2.mmo(), hsc.class)) {
            if (hsc3 == null || hsc3.aobs.Type != n || hsc2 != null && hsc3.mjz() <= hsc2.mjz()) continue;
            hsc2 = hsc3;
        }
        return hsc2;
    }

    private hsc czg(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        htz htz2 = this.ndf().aofz.aumq;
        hsc hsc2 = null;
        for (hsc hsc3 : nle.aaa(htz2.mmo(), hsc.class)) {
            if (hsc3 == null || !sFListItemTree.adz(hsc3.aobs.Type, n) || hsc2 != null && hsc3.mjz() <= hsc2.mjz()) continue;
            hsc2 = hsc3;
        }
        return hsc2;
    }

    public boolean aaa(dej dej2) {
        if (dej2 == null) {
            return false;
        }
        if (!this.ner()) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (dej2.Ingredients != null) {
            for (ddz ddz2 : dej2.Ingredients) {
                if (ddz2 == null || ddz2.ResourceType <= 0 || this.aaa(sFListItemTree, ddz2.ResourceType) >= 5) continue;
                return false;
            }
        }
        return dej2.RareIngredient == null || dej2.RareIngredient.ResourceType <= 0 || this.aaa(sFListItemTree, dej2.RareIngredient.ResourceType) >= 1;
    }

    private boolean ner() {
        if (this.arbb != null && this.arbb.mjz() >= 1) {
            return true;
        }
        htz htz2 = this.ndf().aofz.aumq;
        for (hsc hsc2 : nle.aaa(htz2.mmo(), hsc.class)) {
            if (hsc2 == null) continue;
            int n = hsc2.aobs.Type;
            if (!(this.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE ? this.cyz(n) : SFResourceConstants.bri(n))) continue;
            return true;
        }
        return false;
    }

    private int aaa(SFListItemTree sFListItemTree, int n) {
        int n2 = 0;
        htz htz2 = this.ndf().aofz.aumq;
        for (Object object : nle.aaa(htz2.mmo(), hsc.class)) {
            if (object == null || !sFListItemTree.adz(((hsc)object).aobs.Type, n)) continue;
            n2 += ((hsc)object).mjz();
        }
        for (Object object : this.arcf.values()) {
            for (iod iod2 : ((ioc)object).ney()) {
                hsc hsc2 = this.aaa(iod2);
                if (hsc2 == null || !sFListItemTree.adz(hsc2.aobs.Type, n)) continue;
                n2 += hsc2.mjz();
            }
        }
        return n2;
    }

    private int nes() {
        if (this.arbb == null) {
            return 1;
        }
        int n = this.arbb.mjz();
        int n2 = 101;
        return Math.max(1, Math.min(n, n2));
    }

    public int net() {
        int n = this.neh();
        if (n <= 0) {
            return this.nes();
        }
        int n2 = 101;
        return Math.max(1, Math.min(n, n2));
    }

    public void czh(int n) {
        if (this.arej == null) {
            return;
        }
        int n2 = this.net();
        int n3 = Math.max(1, Math.min(n, n2));
        this.arej.pvh().ahg(n3);
    }

    public int neu() {
        if (this.arej == null) {
            return 1;
        }
        int n = (int)this.arej.pvh().oub();
        return Math.max(1, Math.min(n, this.net()));
    }

    private void ndn() {
        int n;
        boolean bl;
        SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray;
        int n2 = 80;
        for (ioc ioc2 : this.arcf.values()) {
            ioc2.nex();
        }
        this.arcf.clear();
        this.areh.clear();
        this.areh.add(this.areg);
        if (this.arbb == null) {
            sFEnchantmentConstants$EnchantmentTypeArray = new SFEnchantmentConstants$EnchantmentType[]{};
            this.aqxe.bdx(nfb.brdy.fjh());
        } else {
            sFEnchantmentConstants$EnchantmentTypeArray = SFEnchantmentConstants.aol(this.arbb.aobs.Type);
            this.aqxe.bdx(this.arbb.mia().fjh());
        }
        boolean bl2 = bl = sFEnchantmentConstants$EnchantmentTypeArray.length == 0;
        if (this.arcs != null) {
            n = 88;
            ioc ioc3 = new ioc(this, this.arcs, n, n2);
            this.arcf.put(this.arcs, ioc3);
            this.areh.addAll(ioc3.ney());
            n2 += ioc3.arfr;
            n2 += SFComponentInventoryEnchantingNew.arcb.H;
            n2 += SFComponentInventoryEnchantingNew.arcb.H;
            this.nej();
        } else {
            for (SFComponent sFComponent : this.arcx) {
                sFComponent.ous();
            }
            this.arcx.clear();
        }
        this.nei();
        this.nem();
        if (this.arce == SFComponentInventoryEnchantingNew$Mode.TRANSMUTE && this.arcm != null) {
            this.bba(this.arcq != null ? this.arcq.pvj().mvl() : null);
            this.arcm.nqs();
        }
        n = this.nde().annr.aneo.W * 2 + this.nde().annr.anel.W;
        int n3 = (this.ovt() - n) / 2;
        n2 += this.arcc.ovu();
        n2 += this.nde().annr.anel.W;
    }

    public nkh aae(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes) {
            case ITEM: {
                return this.nde().annr.amuq;
            }
            case POSTFIX_RARE_INGREDIENT: 
            case PREFIX_RARE_INGREDIENT: 
            case TRANSMUTATION_RARE_INGREDIENT: {
                return this.nde().annr.amuz;
            }
        }
        return this.nde().annr.amuy;
    }

    public SFSize aaf(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return this.aae((SFEnchantmentConstants$EnchantmentSlotTypes)sFEnchantmentConstants$EnchantmentSlotTypes).btxx;
    }

    public boolean aac(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType) {
        for (ioc ioc2 : this.arcf.values()) {
            if (ioc2.arfq == sFEnchantmentConstants$EnchantmentType) continue;
            for (iod iod2 : ioc2.ney()) {
                if (iod2.arfx == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM || this.aaa(iod2) == null) continue;
                return true;
            }
        }
        return false;
    }

    public hsc aaa(iod iod2) {
        Collection collection = this.aqzq.mmo();
        for (hrv hrv2 : collection) {
            hsc hsc2;
            if (!(hrv2 instanceof hsc) || (hsc2 = (hsc)hrv2).mkd() != iod2.arfx) continue;
            return hsc2;
        }
        return null;
    }

    private void bal(boolean bl) {
        this.ndf().aofz.aumr.mma().aaa(bl, this.arec);
        this.ndf().aofv.ojg().aaa(bl, this.areb);
        this.aaa(bl, this.ardy, 27, SFKeyModifier.SetOfNone);
        this.arch.bavg.pbq().aaa(bl, this.ared);
        this.arch.prj().aaa(bl, this.aref);
        if (this.arcm != null) {
            this.arcm.bavg.pbq().aaa(bl, this.aree);
        }
        if (this.arcq != null) {
            this.arcq.pvj().mvk().aaa(bl, this.arcr);
        }
        this.ndf().aofr.oae().aaa(bl, this.ardq);
        this.nde().axkj.rym().aaa(bl, this.ardr);
        if (this.arej != null) {
            this.arej.pvh().oua().aaa(bl, this.ardk);
        }
    }
}

