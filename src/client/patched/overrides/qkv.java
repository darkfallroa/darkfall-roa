// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qkv
extends koq {
    private static final SFSize cfnv = new SFSize(4, 4);
    private static final int cfnw = 24;
    private static final int cfnx = 34;
    private static final int cfny = 24;
    private static final int cfnz = 22;
    private static final int cusa = 8;
    private static final int cfoa = 10;
    private static final int cfob = 100;
    private static final int cfoc = 180;
    private static final int cfod = 120;
    private static final int cusb = 860;
    private static final int cusc = 120;
    private static final int cusd = 20;
    private static final double cuse = 0.6;
    private static final int cusf = 240;
    private static final nki cusg = new nki(16, 16, "gui/icons/chevron_left.dds", "gui/icons/chevron_left.dds");
    private static final nki cush = new nki(16, 16, "gui/icons/chevron_right.dds", "gui/icons/chevron_right.dds");
    private static final boolean cfoe = true;
    private final ixj cfof;
    private final hsa[] cfog;
    private final nky cfoh = new nky();
    private qkq cfoi;
    private lev almu;
    private jam aqyy;
    qjg cfoj;
    SFComponentAbilitiesListPanel cfok;
    qii cfol;
    private lft cusi;
    private kvo cusj;
    private kvo cusk;
    private boolean cusl;
    boolean cusm;
    private List cfom;
    private Map cfon;
    private kvo cfdz;
    private kgb cena;
    private lfp cfoo;
    lez cusn;
    boolean cqzs;
    private SFAbilityEntry cfop;
    SFAbilityEntry ciui;
    private boolean cfoq = false;
    private static final Map cfor = qkv.vao();
    private static final Set cfos = qkv.vaq();
    private static final Set cfot = qkv.vas();
    private static final Set ckkr = qkv.vzm();
    private static final int cfov = SFSkillConstants.aqr("s_Enchantment");
    private static final Set cfow = qkv.vat();
    private static final Set cfox = qkv.vau();
    private static final Map cfoy = qkv.vav();
    private Set cfoz;
    private boolean cfpa;
    private final ndk cfpb = new qkw(this);
    private final ndk cfpc = new qle(this);
    private final ndn cfpd = new qlf(this);
    private final ndk cfpe = new qlg(this);
    private final ndk cfpf = new qlh(this);
    private boolean cuso = false;
    private int cusp = 0;
    private long cusq = 0L;
    private long cusr = 0L;
    private final ndk cfpg = new qli(this);
    private final ndk cfph = new qlj(this);
    int cuss = Arrays.hashCode(SFClientStateInfo.kaj().kas());
    private final ndk cust = new qlk(this);
    private final List cusu = new ArrayList();
    private final ndk cusv = new qll(this);
    private boolean Initialized;

    private static Map vao() {
        HashMap<hsa, nlg> hashMap = new HashMap<hsa, nlg>();
        hsa hsa2 = hsa.cxo((int)SFSkillConstants.wdg);
        hsa hsa3 = hsa.cxo((int)SFSkillConstants.way);
        hsa hsa4 = hsa.cxo((int)SFSkillConstants.wad);
        hsa hsa5 = qkv.vap();
        if (hsa2 != null) {
            hashMap.put(hsa2, nfb.cgmh);
        }
        if (hsa3 != null) {
            hashMap.put(hsa3, nfb.cgmi);
        }
        if (hsa4 != null) {
            hashMap.put(hsa4, nfb.cgmj);
        }
        if (hsa5 != null) {
            hashMap.put(hsa5, nfb.cgmk);
        }
        return hashMap;
    }

    private static hsa vap() {
        return hsa.cxo((int)SFSkillConstants.aqr("s_Stamina"));
    }

    private static Set vaq() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        hashSet.add(SFSkillConstants.wbv);
        hashSet.add(SFSkillConstants.wbs);
        hashSet.add(SFSkillConstants.wbt);
        hashSet.add(SFSkillConstants.wbu);
        hashSet.add(SFSkillConstants.wbo);
        hashSet.add(SFSkillConstants.wbn);
        hashSet.add(SFSkillConstants.wbr);
        hashSet.add(SFSkillConstants.wbp);
        hashSet.add(SFSkillConstants.wbw);
        hashSet.add(SFSkillConstants.wbq);
        return hashSet;
    }

    private static Set vas() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        hashSet.add(SFSkillConstants.aqr("s_Axe Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Club and Mace Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Greataxe Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Greatclub Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Greatsword Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Knife Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Polearm Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Sithra Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Sword Skills"));
        hashSet.add(SFSkillConstants.aqr("s_Melee Powers"));
        return hashSet;
    }

    private static Set vzm() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        hashSet.add(SFSkillConstants.aqr("s_Push"));
        hashSet.add(SFSkillConstants.aqr("s_Camp"));
        hashSet.add(SFSkillConstants.aqr("s_Cooking Mastery"));
        return hashSet;
    }

    private static Set vat() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        hashSet.add(SFSkillConstants.aqr("s_Esoteric"));
        hashSet.add(SFSkillConstants.aqr("s_Focus"));
        hashSet.add(SFSkillConstants.aqr("s_Mana Conservation"));
        hashSet.add(SFSkillConstants.aqr("s_Reagent Conservation"));
        hashSet.add(SFSkillConstants.aqr("s_Veteran Mage"));
        return hashSet;
    }

    private static Set vau() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        hashSet.add(SFSkillConstants.aqr("s_Teleport Anchor"));
        hashSet.add(SFSkillConstants.aqr("s_Gank"));
        hashSet.add(SFSkillConstants.aqr("s_Siege Hammer"));
        hashSet.add(SFSkillConstants.aqr("s_Throwing"));
        hashSet.add(SFSkillConstants.aqr("s_Rage"));
        return hashSet;
    }

    private static Map vav() {
        HashMap hashMap = new HashMap();
        qkv.aaa(hashMap, "s_Armorsmithing", "Anvil");
        qkv.aaa(hashMap, "s_Bloodcraft", "Anvil");
        qkv.aaa(hashMap, "s_Engineering", "Anvil");
        qkv.aaa(hashMap, "s_Weaponsmithing", "Anvil");
        qkv.aaa(hashMap, "s_Bowyer", "Workbench");
        qkv.aaa(hashMap, "s_Construction", "Workbench");
        qkv.aaa(hashMap, "s_Shadecraft", "Workbench");
        qkv.aaa(hashMap, "s_Shipbuilding", "Workbench");
        qkv.aaa(hashMap, "s_Staff Crafting", "Workbench");
        qkv.aaa(hashMap, "s_Tailoring", "Workbench");
        qkv.aaa(hashMap, "s_Tanning", "Workbench");
        qkv.aaa(hashMap, "s_Weaving", "Workbench");
        qkv.aaa(hashMap, "s_Woodcutting", "Workbench");
        qkv.aaa(hashMap, "s_Cooking", "Oven");
        qkv.aaa(hashMap, "s_Alchemy", "Laboratory");
        qkv.aaa(hashMap, "s_Dye Crafting", "Laboratory");
        qkv.aaa(hashMap, "s_Jewelsmithing", "Laboratory");
        qkv.aaa(hashMap, "s_Mixing", "Laboratory");
        qkv.aaa(hashMap, "s_Scribing", "Laboratory");
        qkv.aaa(hashMap, "s_Smelting", "Smelter");
        return hashMap;
    }

    private static void aaa(Map map, String string, String string2) {
        int n = SFSkillConstants.aqr(string);
        if (n > 0) {
            map.put(n, string2);
        }
    }

    private static nkh cdi(String string) {
        if (string.equals("Anvil")) {
            return hry.aodx.fja();
        }
        if (string.equals("Workbench")) {
            return hry.aoea.fja();
        }
        if (string.equals("Laboratory")) {
            return hry.aodw.fja();
        }
        if (string.equals("Oven")) {
            return hry.aody.fja();
        }
        if (string.equals("Smelter")) {
            return hry.aodz.fja();
        }
        return null;
    }

    private static String cdj(String string) {
        int n = SFGamelogicInfo.sby().arm("r_" + string);
        hry hry2 = n <= 0 ? null : hry.cxk((int)n);
        return hry2 == null ? string : hry2.miq().fjh();
    }

    boolean yit() {
        int n = 0;
        long l = 0L;
        long l2 = 0L;
        for (hrv hrv2 : this.vbc().aofz.aumq.mmo()) {
            if (!(hrv2 instanceof hsf)) continue;
            ++n;
            if (!(hrv2.aobs instanceof hsa)) continue;
            long l3 = ((hsa)hrv2.aobs).Type;
            l += l3;
            l2 ^= l3;
        }
        if (this.cuso && n == this.cusp && l == this.cusq && l2 == this.cusr) {
            return false;
        }
        this.cuso = true;
        this.cusp = n;
        this.cusq = l;
        this.cusr = l2;
        return true;
    }

    private void yiu() {
        this.yiv();
        for (hrv hrv2 : this.vbc().aofz.aumq.mmo()) {
            if (!(hrv2 instanceof hsf)) continue;
            hsf hsf2 = (hsf)hrv2;
            hsf2.mih().aaa(true, (ndm)this.cusv);
            this.cusu.add(hsf2);
        }
    }

    private void yiv() {
        for (int i = 0; i < this.cusu.size(); ++i) {
            ((hsf)this.cusu.get(i)).mih().aaa(false, (ndm)this.cusv);
        }
        this.cusu.clear();
    }

    void yiw() {
        if (this.cfon == null) {
            return;
        }
        HashMap<Integer, Double> hashMap = new HashMap<Integer, Double>();
        for (int i = 0; i < this.cusu.size(); ++i) {
            hsf hsf2 = (hsf)this.cusu.get(i);
            if (!(hsf2.aobs instanceof hsa)) continue;
            hashMap.put(((hsa)hsf2.aobs).Type, Double.valueOf(hsf2.mkr()));
        }
        for (hsf hsf2 : this.cfon.values()) {
            if (hsf2.cezr == null) continue;
            Double d = (Double)hashMap.get(hsf2.cezr.Type);
            hsf2.cfaf = d == null ? 0.0 : d;
        }
        if (this.cfoj != null) {
            this.cfoj.vmh();
        }
        if (this.cfok != null) {
            this.cfok.vmh();
        }
        if (this.cfol != null) {
            this.cfol.vmh();
        }
    }

    public qkv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ixj ixj2, hsa[] hsaArray) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, sFSize, ixj2.asoh, false, false, false, false, null, null);
        assert (hsaArray != null);
        assert (hsaArray.length > 0);
        this.cfof = ixj2;
        this.cfog = hsaArray;
        this.aad(sFGuiDarkfall, sFSize);
        this.vbc().aofz.ocq();
    }

    private void aac(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        int n = qkv.cfnv.W;
        int n2 = qkv.cfnv.H;
        this.cfoi = new qkq(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(sFSize.W - qkv.cfnv.W * 2, 0), this.cfof.asok);
        this.aal((SFComponent)this.cfoi);
        n2 += this.cfoi.ovu();
        this.almu = new lev(this.axfv, null, new SFPoint(n, n2 += qkv.cfnv.H), SFSize.btwg, this.cfof.asoi);
        this.aal((SFComponent)this.almu);
        n2 += this.almu.ovu();
        n2 += qkv.cfnv.H;
        this.aqyy = new jam(this.vbb(), null, SFPoint.ZERO, SFSize.btwg, this.cfof.asoj, false, this.cfoh, cfor);
        this.almu.pvk().ouf().aaa((laz)this.aqyy);
        hsa hsa2 = qkv.vap();
        hsa hsa3 = hsa.cxo((int)SFSkillConstants.wde);
        if (hsa2 != null && hsa3 != null) {
            this.aqyy.aaa(hsa2, hsa3.fja(), new SFColorRGBA(1.0f, 0.85f, 0.15f, 1.0f));
        }
    }

    private void aad(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        this.cfdz = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(24, 24), sFGuiDarkfall.annr.amnw.dyk(0));
        this.aal(this.cfdz);
        this.cfoo = new lfp((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, SFControlButton.Mode.Click, this.cfof.asok, nfb.cgmx.fjh());
        this.cfoo.pti().aaa(true, (ndm)new qkx(this));
        this.aal((SFComponent)this.cfoo);
        this.cena = new kgb(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(200, 24));
        this.aal((SFComponent)this.cena);
        this.cena.aaj(nfb.cgmw);
        this.cena.pen().aaa(true, (ndm)new qky(this));
        String string = nfb.cxoc.fjh();
        SFSize sFSize2 = lez.aaa((kbr)((Object)sFGuiDarkfall), (lfa)sFGuiDarkfall.awys, (String)string);
        this.cusn = new lez((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, sFSize2, sFGuiDarkfall.awys, string);
        this.aal((SFComponent)this.cusn);
        this.cusn.pti().aaa(true, (ndm)new qkz(this));
        this.cfoj = new qjg(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.cfof.asoi, sjj.aaa((kwy)this.cfof.asoj.atbl, (SFColorRGBA)sjj.cwca));
        this.aal((SFComponent)this.cfoj);
        this.cfoj.aaa((ndq)new qla(this));
        this.cfoj.aai((ndk)new qlb(this));
        this.cfok = new SFComponentAbilitiesListPanel(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.cfof.asoi, sjj.aaa((kwy)this.cfof.asoj.atbl, (SFColorRGBA)sjj.cwca), sjj.aaa((kwy)this.cfof.asoj.atbm, (SFColorRGBA)sjj.cwcc), this.cfof.asok);
        this.aal((SFComponent)this.cfok);
        this.cfok.aaa((ndq)new qlc(this));
        this.cfok.aab((ndq)new qld(this));
        this.cfok.aah((ndk)new sdo(this));
        this.cusj = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(-200, 0), new SFSize(32, 32), sFGuiDarkfall.annr.awhl);
        this.cusj.abw(sjj.cwcy);
        this.cusj.bew(true);
        this.aal(this.cusj);
        this.cusk = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(-200, 0), new SFSize(1, 32), sFGuiDarkfall.annr.awhl);
        this.cusk.abw(sjj.cwbt);
        this.cusk.bew(true);
        this.aal(this.cusk);
        this.cfol = new qii(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.cfof.asoi, sjj.aaa((kwy)this.cfof.asoj.atbl, (SFColorRGBA)sjj.cwca), sjj.aaa((kwy)this.cfof.asoj.atbm, (SFColorRGBA)sjj.cwcc));
        this.aal((SFComponent)this.cfol);
        this.cusi = new lft((kbr)((Object)sFGuiDarkfall), null, new SFPoint(-200, 0), null, SFControlButton.Mode.Click, sFGuiDarkfall.awyr, cusg, new kdu(sFGuiDarkfall.axba, nfb.cydn.fjh()));
        this.cusi.bew(true);
        this.aal((SFComponent)this.cusi);
        this.cusi.pti().aaa(true, (ndm)new sdp(this));
    }

    void aao(SFAbilityEntry sFAbilityEntry) {
        if (!this.cqzs) {
            this.cena.setText("");
        }
        this.cfok.uyo();
        this.cfop = sFAbilityEntry;
        this.vax();
        if (sFAbilityEntry.cezs == SFAbilityEntry.Kind.CRAFTING_SKILL) {
            this.cfok.aah(sFAbilityEntry);
            this.ciui = null;
            this.cfol.aac(null);
            this.cfok.acj(this.ejm(sFAbilityEntry.cezr.Type));
            this.vaw();
            return;
        }
        boolean bl = sFAbilityEntry.cezs == SFAbilityEntry.Kind.SCHOOL || sFAbilityEntry.cezs == SFAbilityEntry.Kind.WEAPON_CATEGORY || sFAbilityEntry.cezs == SFAbilityEntry.Kind.SUBCATEGORY;
        this.cfok.aah(sFAbilityEntry);
        this.ciui = bl ? sFAbilityEntry : null;
        this.cfol.aac((SFAbilityEntry)(bl ? sFAbilityEntry : null));
        this.vaw();
    }

    private List aax(SFAbilityEntry sFAbilityEntry) {
        ArrayList<SFAbilityEntry> arrayList = new ArrayList<SFAbilityEntry>();
        if (sFAbilityEntry == null) {
            return arrayList;
        }
        if (sFAbilityEntry.cezs == SFAbilityEntry.Kind.CRAFTING_SKILL) {
            arrayList.add(sFAbilityEntry);
            return arrayList;
        }
        this.aab(sFAbilityEntry, arrayList);
        return arrayList;
    }

    private void aab(SFAbilityEntry sFAbilityEntry, List list) {
        for (SFAbilityEntry sFAbilityEntry2 : sFAbilityEntry.getChildren()) {
            if (sFAbilityEntry2.cezs == SFAbilityEntry.Kind.CRAFTING_SKILL) {
                list.add(sFAbilityEntry2);
                continue;
            }
            this.aab(sFAbilityEntry2, list);
        }
    }

    void vaw() {
        Object object;
        String string = this.cena.getText();
        if (string != null && string.trim().length() > 0) {
            this.cdk(string.trim().toLowerCase());
            return;
        }
        List list = this.aax(this.cfop);
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object object2 : list) {
                if (((SFAbilityEntry)object2).cezr == null) continue;
                arrayList.addAll(this.ejl(((SFAbilityEntry)object2).cezr.Type));
            }
            ArrayList arrayList2 = new ArrayList();
            for (qjr qjr2 : arrayList) {
                if (!this.cfok.aab(qjr2)) continue;
                arrayList2.add(qjr2);
            }
            this.cfok.ahs((List)arrayList2);
            return;
        }
        Object object3 = this.cfop != null ? this.cfop.uxw() : new ArrayList();
        ArrayList<SFAbilityEntry> arrayList = new ArrayList<SFAbilityEntry>();
        Object object4 = object3.iterator();
        while (object4.hasNext()) {
            object = (SFAbilityEntry)object4.next();
            if (qkv.aap((SFAbilityEntry)object)) continue;
            arrayList.add((SFAbilityEntry)object);
        }
        object3 = arrayList;
        object4 = new ArrayList();
        object = object3.iterator();
        while (object.hasNext()) {
            SFAbilityEntry sFAbilityEntry = (SFAbilityEntry)object.next();
            if (!this.cfok.aag(sFAbilityEntry)) continue;
            object4.add(sFAbilityEntry);
        }
        object3 = object4;
        this.cfok.acg((List)object3);
    }

    private void cdk(String string) {
        Object object;
        Object object2;
        Object object3;
        Object object42;
        Object object5 = new ArrayList();
        if (this.cfon != null) {
            for (Object object42 : this.cfon.values()) {
                if (((SFAbilityEntry)object42).cezs != SFAbilityEntry.Kind.ABILITY && ((SFAbilityEntry)object42).cezs != SFAbilityEntry.Kind.CRAFTING_SKILL || !((SFAbilityEntry)object42).cezt.toLowerCase().contains(string)) continue;
                object5.add(object42);
            }
        }
        ArrayList arrayList = new ArrayList();
        object42 = object5.iterator();
        while (object42.hasNext()) {
            object3 = (SFAbilityEntry)object42.next();
            if (qkv.aap((SFAbilityEntry)object3)) continue;
            arrayList.add(object3);
        }
        object5 = arrayList;
        object42 = new ArrayList();
        object3 = object5.iterator();
        while (object3.hasNext()) {
            object2 = (SFAbilityEntry)object3.next();
            if (!this.cfok.aag((SFAbilityEntry)object2)) continue;
            object42.add(object2);
        }
        object5 = object42;
        object3 = this.cdl(string);
        object2 = new ArrayList();
        Object object6 = object3.iterator();
        while (object6.hasNext()) {
            object = (qjr)object6.next();
            if (!this.cfok.aab((qjr)object)) continue;
            object2.add(object);
        }
        object3 = object2;
        if (this.cqzs && this.cfop != null) {
            Object object72;
            Object object8;
            object6 = new ArrayList();
            object = object5.iterator();
            while (object.hasNext()) {
                object8 = (SFAbilityEntry)object.next();
                if (!qkv.aaf((SFAbilityEntry)object8, this.cfop)) continue;
                object6.add(object8);
            }
            object5 = object6;
            object = new HashSet();
            for (Object object72 : this.aax(this.cfop)) {
                if (((SFAbilityEntry)object72).cezt == null) continue;
                object.add(((SFAbilityEntry)object72).cezt.toLowerCase());
            }
            object8 = new ArrayList();
            object72 = object3.iterator();
            while (object72.hasNext()) {
                qjr qjr2 = (qjr)object72.next();
                if (qjr2.cfis == null || !object.contains(qjr2.cfis.toLowerCase())) continue;
                object8.add(qjr2);
            }
            object3 = object8;
        }
        this.cfok.aah(null);
        this.cfok.aag((List)object5, (List)object3);
    }

    private static boolean aaf(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        SFAbilityEntry sFAbilityEntry3 = sFAbilityEntry;
        while (sFAbilityEntry3 != null) {
            if (sFAbilityEntry3 == sFAbilityEntry2) {
                return true;
            }
            sFAbilityEntry3 = sFAbilityEntry3.cfal;
        }
        return false;
    }

    private static boolean aap(SFAbilityEntry sFAbilityEntry) {
        return sFAbilityEntry.cfal != null && (sFAbilityEntry.cfal.cezs == SFAbilityEntry.Kind.SCHOOL || sFAbilityEntry.cfal.cezs == SFAbilityEntry.Kind.WEAPON_CATEGORY) && sFAbilityEntry.cezw.contains("Mastery");
    }

    void vax() {
        qhj qhj2 = this.vbb().ceza;
        qhj2.abn(this.cfoj.uxg());
        qhj2.eiv(this.cfop == null || this.cfop.cezr == null ? -1 : this.cfop.cezr.Type);
        qhj2.bxw(this.cqzs);
    }

    private void vay() {
        SFAbilityEntry sFAbilityEntry;
        qhj qhj2 = this.vbb().ceza;
        this.cqzs = qhj2.xrr();
        this.cusn.bgn(this.cqzs);
        this.cfoj.abn(qhj2.uxg());
        this.cfoj.acg(this.cfom);
        int n = qhj2.uxh();
        SFAbilityEntry sFAbilityEntry2 = sFAbilityEntry = n == -1 ? null : (SFAbilityEntry)this.cfon.get(n);
        if (sFAbilityEntry != null) {
            this.cfoj.aal(sFAbilityEntry);
        }
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.mrg();
        this.nbn();
        this.xyc();
    }

    public void xyc() {
        Set set = this.acb(this.vbb().xuc());
        if (this.cfoj != null) {
            this.cfoj.abw(set);
        }
        if (this.cfok != null) {
            this.cfok.abw(set);
        }
        if (this.aqyy != null) {
            this.aqyy.acd(set);
        }
    }

    private Set acb(Set set) {
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>(set);
        if (this.cfon != null) {
            for (Integer n : set) {
                SFAbilityEntry sFAbilityEntry = (SFAbilityEntry)this.cfon.get(n);
                while (sFAbilityEntry != null) {
                    hashSet.add(sFAbilityEntry.uxv());
                    sFAbilityEntry = sFAbilityEntry.cfal;
                }
            }
        }
        if (this.aqyy != null) {
            this.aaa(null, set, hashSet);
        }
        return hashSet;
    }

    private void aaa(hsa hsa2, Set set, Set set2) {
        hsa hsa3 = (hsa)this.cfoh.abw((Object)hsa2);
        while (hsa3 != null) {
            if (set.contains(hsa3.Type)) {
                hsa hsa4 = (hsa)this.cfoh.aby((Object)hsa3);
                while (hsa4 != null) {
                    set2.add(hsa4.Type);
                    hsa4 = (hsa)this.cfoh.aby((Object)hsa4);
                }
            }
            this.aaa(hsa3, set, set2);
            hsa3 = (hsa)this.cfoh.abx((Object)hsa3);
        }
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.yiv();
        if (this.cfoj != null) {
            this.cfoj.abw(null);
        }
        if (this.cfok != null) {
            this.cfok.abw(null);
        }
        if (this.aqyy != null) {
            this.aqyy.acd(null);
        }
        super.cne();
        this.Initialized = false;
    }

    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mrg();
    }

    protected void lzv() {
        super.lzv();
    }

    protected boolean mbs() {
        return false;
    }

    public void lzu() {
        super.lzu();
    }

    public boolean cww(int n) {
        if (this.cfol != null && this.cfol.own()) {
            return this.cfol.ddz(n);
        }
        if (this.cfoj != null && this.cfoj.own()) {
            return this.cfoj.ddz(n);
        }
        if (this.cfok != null && this.cfok.own()) {
            return this.cfok.ddz(n);
        }
        return super.cww(n);
    }

    void mrg() {
        this.vba();
    }

    private void vaz() {
        int n = this.ovt() - qkv.cfnv.W * 2;
        this.cfoi.ahm(n, this.cfoi.ovu());
        int n2 = qkv.cfnv.H + this.cfoi.ovu() + qkv.cfnv.H;
        this.almu.ahl(qkv.cfnv.W, n2);
        int n3 = this.ovu() - n2 - qkv.cfnv.H;
        this.almu.ahm(n, n3);
        int n4 = this.almu.pvk().ouf().otl().W;
        if (n4 < 460) {
            n4 = 460;
        }
        if (n4 > 520) {
            n4 = 520;
        }
        this.aqyy.dav(n4);
    }

    private void vba() {
        int n;
        int n2;
        int n3;
        int n4 = this.ovt() - qkv.cfnv.W * 2;
        boolean bl = this.cusl = n4 < 860;
        if (!this.cusl) {
            n3 = Math.max(100, (int)((double)n4 * 0.22));
            n2 = Math.max(120, (int)((double)n4 * 0.3));
            n = Math.max(180, n4 - n3 - n2 - qkv.cfnv.W * 2);
        } else {
            n3 = Math.max(120, (int)((double)n4 * 0.22));
            n = Math.max(1, n4 - n3 - qkv.cfnv.W - 20);
            n2 = Math.min(n, Math.max(240, (int)((double)n * 0.6)));
        }
        this.eji(n3);
        int n5 = qkv.cfnv.H + 34 + qkv.cfnv.H;
        int n6 = this.ovu() - n5 - qkv.cfnv.H;
        int n7 = qkv.cfnv.W;
        this.cfoj.ahl(n7, n5);
        this.cfoj.ahm(n3, n6);
        this.cfok.ahl(n7 += n3 + qkv.cfnv.W, n5);
        this.cfok.ahm(n, n6);
        n7 += n + qkv.cfnv.W;
        if (!this.cusl) {
            this.cfol.bew(false);
            this.cfol.ahl(n7, n5);
            this.cfol.ahm(n2, n6);
            this.yix();
            return;
        }
        int n8 = this.ovt() - qkv.cfnv.W - 20;
        this.cusi.bew(false);
        this.cusi.ahl(n8 + (20 - qkv.cusg.btyc.W) / 2, n5 + 2);
        this.cusi.aaa(this.cusm ? cush : cusg);
        this.cfol.ahm(n2, n6);
        if (this.cusm) {
            int n9 = n8 - n2;
            this.cusj.aaj(n9 - 1, n5, n2 + 1, n6);
            this.cusj.abi((float)(n2 + 1) / 32.0f, (float)n6 / 32.0f);
            this.cusj.bew(false);
            this.cusk.aaj(n9 - 1, n5, 1, n6);
            this.cusk.abi(0.03125f, (float)n6 / 32.0f);
            this.cusk.bew(false);
            this.cfol.bew(false);
            this.cfol.ahl(n9, n5);
            this.aam(this.cusj);
            this.aam(this.cusk);
            this.aam((SFComponent)this.cfol);
            this.aam((SFComponent)this.cusi);
        } else {
            this.cfol.bew(true);
            this.cfol.ahl(-n2 - 100, n5);
            this.cusj.bew(true);
            this.cusj.ahl(-this.cusj.ovt() - 100, n5);
            this.cusk.bew(true);
            this.cusk.ahl(-100, n5);
        }
    }

    private void yix() {
        this.cusi.bew(true);
        this.cusi.ahl(-100, 0);
        this.cusj.bew(true);
        this.cusj.ahl(-this.cusj.ovt() - 100, 0);
        this.cusk.bew(true);
        this.cusk.ahl(-100, 0);
    }

    private void eji(int n) {
        int n2 = qkv.cfnv.H + 5;
        this.cfdz.ahl(qkv.cfnv.W, n2);
        int n3 = qkv.cfnv.W + 24 + 6;
        int n4 = Math.min(200, Math.max(60, Math.min(n - 8, qkv.cfnv.W + n - n3)));
        int n5 = Math.max(n3, qkv.cfnv.W + (n - n4) / 2);
        this.cena.ahl(n5, qkv.cfnv.H + 5);
        this.cena.ahm(n4, 24);
        SFSize sFSize = this.cusn.ovl();
        this.cusn.ahl(n5 + n4 + 8, qkv.cfnv.H + (34 - sFSize.H) / 2);
        SFSize sFSize2 = this.vbb().aaa(this.cfof.asok.bbug.bapz, this.cfoo.getText());
        SFSize sFSize3 = this.cfof.asok.aaq(sFSize2);
        int n6 = this.ovt() - qkv.cfnv.W - sFSize3.W;
        this.cfoo.ahl(n6, qkv.cfnv.H + 6);
        this.cfoo.ahm(sFSize3.W, 22);
    }

    protected final SFGuiDarkfall vbb() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall vbc() {
        return this.vbb().mfz();
    }

    void nbn() {
        hsa hsa2;
        hsa hsa3;
        Object object;
        Object object22;
        this.cfoh.slr();
        hsa hsa4 = this.aab(hsa.aoee, SFSkillConstants.wdg);
        hsa hsa5 = this.aab(hsa.aoee, SFSkillConstants.way);
        hsa hsa6 = this.aab(hsa.aoee, SFSkillConstants.aqr("s_Combat Skills"));
        hsa hsa7 = this.aab(hsa.aoee, SFSkillConstants.wdc);
        hsa hsa8 = this.aab(hsa.aoee, SFSkillConstants.wde);
        hsa hsa9 = hsa.cxo((int)SFSkillConstants.wad);
        hsa hsa10 = qkv.vap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.aaa(hsa4, linkedHashSet);
        this.aaa(hsa.aoef, linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        this.aaa(hsa5, linkedHashSet2);
        LinkedHashSet<hsa> linkedHashSet3 = new LinkedHashSet<hsa>();
        LinkedHashSet<hsa> linkedHashSet4 = new LinkedHashSet<hsa>();
        for (Object object22 : linkedHashSet2) {
            if (object22.aac((SFGuiItemClass)hsa9)) continue;
            if (this.ejn(object22.Type)) {
                linkedHashSet4.add((hsa)object22);
                continue;
            }
            linkedHashSet3.add((hsa)object22);
        }
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        this.aaa(hsa6, linkedHashSet5);
        object22 = new LinkedHashSet();
        this.aaa(hsa7, (Set)object22);
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        this.aaa(hsa8, linkedHashSet6);
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.addAll(this.abo(linkedHashSet));
        linkedHashSet7.addAll(this.abo(linkedHashSet3));
        linkedHashSet7.addAll(this.abo(linkedHashSet4));
        linkedHashSet7.addAll(this.abo(linkedHashSet5));
        linkedHashSet7.addAll(this.abo((Set)object22));
        linkedHashSet7.addAll(this.abo(linkedHashSet6));
        hsa hsa11 = hsa.cxo((int)SFSkillConstants.aqr("s_Slayer"));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.addAll(this.aaa(linkedHashSet, hsa11));
        linkedHashSet8.addAll(this.aaa(linkedHashSet3, hsa11));
        linkedHashSet8.addAll(this.aaa(linkedHashSet4, hsa11));
        linkedHashSet8.addAll(this.aaa((Set)linkedHashSet5, hsa11));
        linkedHashSet8.addAll(this.aaa((Set)object22, hsa11));
        linkedHashSet8.addAll(this.aaa(linkedHashSet6, hsa11));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.addAll(this.aab(linkedHashSet, cfow));
        hsa hsa12 = this.aaa(linkedHashSet, SFSkillConstants.aqr("s_Archmage"));
        if (hsa12 == null) {
            hsa12 = hsa.cxo((int)SFSkillConstants.aqr("s_Archmage"));
        }
        LinkedHashSet<hsa> linkedHashSet10 = new LinkedHashSet<hsa>();
        linkedHashSet10.addAll(this.aab(linkedHashSet, cfox));
        linkedHashSet10.addAll(this.aab(linkedHashSet3, cfox));
        linkedHashSet10.addAll(this.aab(linkedHashSet4, cfox));
        linkedHashSet10.addAll(this.aab(linkedHashSet5, cfox));
        linkedHashSet10.addAll(this.aab((Set)object22, cfox));
        linkedHashSet10.addAll(this.aab(linkedHashSet6, cfox));
        Object object3 = cfox.iterator();
        while (object3.hasNext()) {
            int n = (Integer)object3.next();
            boolean bl = false;
            object = linkedHashSet10.iterator();
            while (object.hasNext()) {
                hsa3 = (hsa)object.next();
                if (hsa3.Type != n) continue;
                bl = true;
            }
            if (bl || (object = hsa.cxo((int)n)) == null) continue;
            linkedHashSet10.add((hsa)object);
        }
        object3 = this.abp(linkedHashSet3);
        linkedHashSet3.removeAll((Collection<?>)object3);
        Set set = this.abp(linkedHashSet4);
        linkedHashSet4.removeAll(set);
        HashSet<hsa> hashSet = new HashSet<hsa>();
        object = linkedHashSet5.iterator();
        while (object.hasNext()) {
            hsa3 = (hsa)object.next();
            if (this.aae(hsa3, linkedHashSet3) != null) {
                linkedHashSet3.add(hsa3);
                hashSet.add(hsa3);
                continue;
            }
            if (this.aae(hsa3, linkedHashSet4) == null) continue;
            linkedHashSet4.add(hsa3);
            hashSet.add(hsa3);
        }
        this.cfoz = new HashSet(hashSet);
        this.cfoz.addAll(linkedHashSet7);
        this.cfoz.addAll(linkedHashSet8);
        if (hsa11 != null && !linkedHashSet8.isEmpty()) {
            this.cfoz.add(hsa11);
        }
        this.cfoz.addAll(linkedHashSet10);
        object = ckkr.iterator();
        while (object.hasNext()) {
            int n = (Integer)object.next();
            hsa2 = hsa.cxo((int)n);
            if (hsa2 == null) continue;
            this.cfoz.add(hsa2);
        }
        for (object = hsa.aoee.mjs(); object != null; object = object.mjt()) {
            if (object.aac((SFGuiItemClass)hsa4) || object.aac((SFGuiItemClass)hsa5)) continue;
            this.cfpa = object.aac((SFGuiItemClass)hsa6);
            this.aab(null, (hsa)object);
        }
        this.cfpa = false;
        this.cfoz = null;
        this.aad(hsa4, linkedHashSet);
        this.aad(hsa5, linkedHashSet3);
        this.aad(hsa9, linkedHashSet4);
        if (hsa11 != null && !linkedHashSet8.isEmpty()) {
            this.aad(hsa11, linkedHashSet8);
        }
        this.aaa(hsa10, linkedHashSet7, hsa8);
        if (hsa12 != null) {
            this.aaa(hsa12, linkedHashSet9, hsa8);
        }
        if (hsa6 != null && this.cfoh.abz((Object)hsa6)) {
            object = new LinkedHashSet();
            object.addAll(object3);
            object.addAll(set);
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                hsa2 = (hsa)iterator.next();
                if (!this.aal(hsa2) || this.cfoh.abz((Object)hsa2)) continue;
                this.cfoh.aaa((Object)hsa2, (Object)hsa6, null);
            }
        }
        if (hsa8 != null && this.cfoh.abz((Object)hsa8)) {
            object = linkedHashSet10.iterator();
            while (object.hasNext()) {
                hsa hsa13 = (hsa)object.next();
                if (!this.aal(hsa13) || this.cfoh.abz((Object)hsa13)) continue;
                this.cfoh.aaa((Object)hsa13, (Object)hsa8, null);
            }
        }
        this.cfoh.aaa(null, (Comparator)hsa.aoed, true);
        this.vbd();
        this.yiu();
        if (!this.cfoq) {
            this.cfoq = true;
            this.vay();
        } else {
            this.cfoj.acg(this.cfom);
            if (this.cfop != null && this.cfop.cezr != null && (object = (SFAbilityEntry)this.cfon.get(this.cfop.cezr.Type)) != null) {
                this.cfop = object;
                this.cfok.aah((SFAbilityEntry)object);
                this.vaw();
            }
            if (this.ciui != null && this.ciui.cezr != null && (object = (SFAbilityEntry)this.cfon.get(this.ciui.cezr.Type)) != null) {
                this.ciui = object;
                this.cfol.aac((SFAbilityEntry)object);
            }
        }
        this.xyc();
    }

    private void vbd() {
        ArrayList<SFAbilityEntry> arrayList = new ArrayList<SFAbilityEntry>();
        HashMap hashMap = new HashMap();
        hsa hsa2 = (hsa)this.cfoh.abw(null);
        while (hsa2 != null) {
            arrayList.add(this.aaa(hsa2, null, hashMap));
            hsa2 = (hsa)this.cfoh.abx((Object)hsa2);
        }
        this.ahw(arrayList);
        this.aht(arrayList);
        this.ahu(arrayList);
        this.ahv(arrayList);
        this.cfom = arrayList;
        this.cfon = hashMap;
    }

    private void aht(List list) {
        SFAbilityEntry sFAbilityEntry3;
        hsa hsa2 = this.aab(hsa.aoee, SFSkillConstants.wdg);
        if (hsa2 == null) {
            return;
        }
        SFAbilityEntry sFAbilityEntry2 = null;
        for (SFAbilityEntry sFAbilityEntry3 : list) {
            if (!hsa2.aac((SFGuiItemClass)sFAbilityEntry3.cezr)) continue;
            sFAbilityEntry2 = sFAbilityEntry3;
            break;
        }
        if (sFAbilityEntry2 == null) {
            return;
        }
        List list2 = qkv.aab(sFAbilityEntry2, SFSkillConstants.wbk, SFSkillConstants.wbe);
        if (list2 == null) {
            return;
        }
        sFAbilityEntry3 = qkv.aaj(list2, SFSkillConstants.wbk);
        list2.remove(sFAbilityEntry3);
        int n = list2.indexOf(qkv.aaj(list2, SFSkillConstants.wbe));
        list2.add(n + 1, sFAbilityEntry3);
    }

    private static List aab(SFAbilityEntry sFAbilityEntry, int n, int n2) {
        List list = sFAbilityEntry.getChildren();
        if (qkv.aaj(list, n) != null && qkv.aaj(list, n2) != null) {
            return list;
        }
        for (SFAbilityEntry sFAbilityEntry2 : list) {
            List list2 = qkv.aab(sFAbilityEntry2, n, n2);
            if (list2 == null) continue;
            return list2;
        }
        return null;
    }

    private static SFAbilityEntry aaj(List list, int n) {
        for (SFAbilityEntry sFAbilityEntry : list) {
            if (sFAbilityEntry.cezr == null || sFAbilityEntry.cezr.Type != n) continue;
            return sFAbilityEntry;
        }
        return null;
    }

    private void ahu(List list) {
        Object object3;
        Object object2 = null;
        for (Object object3 : list) {
            if (((SFAbilityEntry)object3).cezr == null || ((SFAbilityEntry)object3).cezr.Type != SFSkillConstants.wdc) continue;
            object2 = object3;
            break;
        }
        if (object2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(object2.getChildren());
        object3 = arrayList.iterator();
        while (object3.hasNext()) {
            SFAbilityEntry sFAbilityEntry;
            SFAbilityEntry sFAbilityEntry2 = (SFAbilityEntry)object3.next();
            if (sFAbilityEntry2.cezs != SFAbilityEntry.Kind.CRAFTING_SKILL || sFAbilityEntry2.cezr == null || (sFAbilityEntry = qkv.aaa(sFAbilityEntry2, arrayList)) == null) continue;
            object2.aab(sFAbilityEntry2);
            sFAbilityEntry2.cfal = sFAbilityEntry;
            sFAbilityEntry.aaa(sFAbilityEntry2);
        }
    }

    private static SFAbilityEntry aaa(SFAbilityEntry sFAbilityEntry, List list) {
        SFTrainingRule sFTrainingRule = dho.byx(sFAbilityEntry.cezr.Type);
        if (sFTrainingRule == null) {
            return null;
        }
        for (del del2 : sFTrainingRule.Requirements) {
            if (!(del2 instanceof SFRequirementForSkill)) continue;
            int n = ((SFRequirementForSkill)del2).SkillType;
            for (SFAbilityEntry sFAbilityEntry2 : list) {
                if (sFAbilityEntry2 == sFAbilityEntry || sFAbilityEntry2.cezr == null || sFAbilityEntry2.cezr.Type != n) continue;
                return sFAbilityEntry2;
            }
        }
        return null;
    }

    private void ahv(List list) {
        Object object3;
        Object object2 = null;
        for (Object object3 : list) {
            if (((SFAbilityEntry)object3).cezr == null || ((SFAbilityEntry)object3).cezr.Type != SFSkillConstants.wdc) continue;
            object2 = object3;
            break;
        }
        if (object2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        object3 = new ArrayList(object2.getChildren());
        Iterator iterator = object3.iterator();
        while (iterator.hasNext()) {
            String string;
            SFAbilityEntry sFAbilityEntry = (SFAbilityEntry)iterator.next();
            if (sFAbilityEntry.cezs != SFAbilityEntry.Kind.CRAFTING_SKILL || sFAbilityEntry.cezr == null || (string = (String)cfoy.get(sFAbilityEntry.cezr.Type)) == null) continue;
            SFAbilityEntry sFAbilityEntry2 = (SFAbilityEntry)hashMap.get(string);
            if (sFAbilityEntry2 == null) {
                int n = -("workstation_" + string).hashCode();
                sFAbilityEntry2 = new SFAbilityEntry(qkv.cdj(string), qkv.cdi(string), (SFAbilityEntry)object2, n);
                hashMap.put(string, sFAbilityEntry2);
                object2.aaa(sFAbilityEntry2);
            }
            object2.aab(sFAbilityEntry);
            sFAbilityEntry.cfal = sFAbilityEntry2;
            sFAbilityEntry2.aaa(sFAbilityEntry);
        }
        Collections.sort(object2.getChildren(), new sdq(this));
    }

    static int aaq(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry.cezr == null) {
            return Integer.MAX_VALUE;
        }
        if (sFAbilityEntry.cezr.Type == cfov) {
            return 0;
        }
        if (sFAbilityEntry.cezr.Type == SFSkillConstants.aqr("s_Taming")) {
            return 1;
        }
        if (sFAbilityEntry.cezr.Type == SFSkillConstants.aqr("s_Harvesting Skills")) {
            return 2;
        }
        return Integer.MAX_VALUE;
    }

    private void ahw(List list) {
        ArrayList<hsa> arrayList = new ArrayList<hsa>();
        arrayList.add(this.aab(hsa.aoee, SFSkillConstants.wde));
        arrayList.add(this.aab(hsa.aoee, SFSkillConstants.wdc));
        arrayList.add(this.aab(hsa.aoee, SFSkillConstants.wdg));
        arrayList.add(hsa.cxo((int)SFSkillConstants.wad));
        arrayList.add(this.aab(hsa.aoee, SFSkillConstants.way));
        Collections.sort(list, new sdr(this, arrayList));
    }

    static int aaa(List list, hsa hsa2) {
        for (int i = 0; i < list.size(); ++i) {
            if (list.get(i) == null || !hsa2.aac((SFGuiItemClass)list.get(i))) continue;
            return i;
        }
        return list.size();
    }

    private static boolean ejj(int n) {
        if (n == cfov) {
            return !SFGamelogicInfo.scd().isEmpty();
        }
        Map map = dhc.bwe(n);
        if (map != null && !map.isEmpty()) {
            return true;
        }
        return !qkv.ejk(n).isEmpty();
    }

    private static Map ejk(int n) {
        String string = SFSkillConstants.bwq(n).getName();
        int n2 = string.indexOf(" Mastery");
        if (n2 < 0) {
            return Collections.emptyMap();
        }
        int n3 = SFSkillConstants.aqr(string.substring(0, n2));
        if (n3 <= 0) {
            return Collections.emptyMap();
        }
        Map map = dhc.bwe(n3);
        if (map == null || map.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap<Integer, deh> hashMap = new HashMap<Integer, deh>();
        for (Map.Entry entry : map.entrySet()) {
            if (!qkv.aaa((deh)((Object)entry.getValue()), n)) continue;
            hashMap.put((Integer)entry.getKey(), (deh)((Object)entry.getValue()));
        }
        return hashMap;
    }

    private static boolean aaa(deh deh2, int n) {
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return false;
        }
        for (dek dek2 : dekArray) {
            if (dek2.SkillType != n) continue;
            return true;
        }
        return false;
    }

    private List cdl(String string) {
        ArrayList<qjr> arrayList = new ArrayList<qjr>();
        if (this.cfon == null) {
            return arrayList;
        }
        for (SFAbilityEntry sFAbilityEntry : this.cfon.values()) {
            if (sFAbilityEntry.cezs != SFAbilityEntry.Kind.CRAFTING_SKILL) continue;
            for (qjr qjr2 : this.ejl(sFAbilityEntry.cezr.Type)) {
                if (!qjr2.cfio.toLowerCase().contains(string)) continue;
                arrayList.add(qjr2);
            }
        }
        return arrayList;
    }

    private List ejl(int n) {
        if (n == cfov) {
            return this.vbe();
        }
        ArrayList<qjr> arrayList = new ArrayList<qjr>();
        Map map = dhc.bwe(n);
        if (map == null || map.isEmpty()) {
            map = qkv.ejk(n);
        }
        if (map == null) {
            return arrayList;
        }
        hsa hsa2 = hsa.cxo((int)n);
        hsf hsf2 = hsa2 == null ? null : this.vbc().aofz.aag(hsa2);
        double d = hsf2 == null ? 0.0 : (double)hsf2.mkr();
        String string = hsa2 == null ? "" : hsa2.miq().fjh();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (Map.Entry entry : map.entrySet()) {
            int n2 = (Integer)entry.getKey();
            deh deh2 = (deh)((Object)entry.getValue());
            hry hry2 = hry.cxk((int)n2);
            if (hry2 == null) continue;
            double d2 = qkv.aab(deh2, n);
            String string2 = qkv.aab(sFListItemTree, n2);
            boolean bl = deh2.igc();
            boolean bl2 = !bl || SFClientStateInfo.kaj().agt(deh2.getResourceType());
            arrayList.add(new qjr(n2, hry2.miq().fjh(), hry2.mir().fjh(), hry2.fja(), d2, string, string2, d >= d2, qkv.aal(deh2), bl, bl2));
        }
        return arrayList;
    }

    private List vbe() {
        ArrayList<qjr> arrayList = new ArrayList<qjr>();
        hsa hsa2 = hsa.cxo((int)cfov);
        nkh nkh2 = hsa2 == null ? nkh.btxu : hsa2.fja();
        for (SFRecipeEnchantment sFRecipeEnchantment : SFGamelogicInfo.scd().values()) {
            arrayList.add(new qjr(sFRecipeEnchantment.Type, sFRecipeEnchantment.EnchantmentName, "", qkv.aaa(sFRecipeEnchantment, nkh2), 0.0, "Enchantment", qkv.cdm(sFRecipeEnchantment.ResourceGroupName), true, qkv.aab(sFRecipeEnchantment)));
        }
        return arrayList;
    }

    private static nkh aaa(SFRecipeEnchantment sFRecipeEnchantment, nkh nkh2) {
        nkh nkh3 = SFEnchantRecipeCatalog.aag((izm)new izm(sFRecipeEnchantment.Name, (dej)sFRecipeEnchantment, false));
        return nkh3 != null ? nkh3 : nkh2;
    }

    private static String cdm(String string) {
        if (string == null || string.length() == 0) {
            return "";
        }
        return Character.toUpperCase(string.charAt(0)) + string.substring(1).toLowerCase();
    }

    private static qjq[] aab(SFRecipeEnchantment sFRecipeEnchantment) {
        hry hry2;
        ArrayList<qjq> arrayList = new ArrayList<qjq>();
        if (sFRecipeEnchantment.Ingredients != null) {
            hry2 = sFRecipeEnchantment.Ingredients;
            int n = ((ddz[])hry2).length;
            for (int i = 0; i < n; ++i) {
                hry hry3 = hry2[i];
                hry hry4 = hry.cxk((int)hry3.ResourceType);
                if (hry4 == null) continue;
                arrayList.add(new qjq(hry4.miq().fjh(), hry4.fja(), hry3.gjm));
            }
        }
        if (sFRecipeEnchantment.RareIngredient != null && (hry2 = hry.cxk((int)sFRecipeEnchantment.RareIngredient.ResourceType)) != null) {
            arrayList.add(new qjq(hry2.miq().fjh(), hry2.fja(), sFRecipeEnchantment.RareIngredient.gjm));
        }
        return arrayList.toArray(new qjq[arrayList.size()]);
    }

    private static qjq[] aal(deh deh2) {
        ddz[] ddzArray = deh2.Ingredients;
        if (ddzArray == null) {
            return new qjq[0];
        }
        ArrayList<qjq> arrayList = new ArrayList<qjq>();
        for (ddz ddz2 : ddzArray) {
            hry hry2 = hry.cxk((int)ddz2.ResourceType);
            if (hry2 == null) continue;
            arrayList.add(new qjq(hry2.miq().fjh(), hry2.fja(), ddz2.gjm));
        }
        return arrayList.toArray(new qjq[arrayList.size()]);
    }

    private String[] ejm(int n) {
        TreeSet<String> treeSet = new TreeSet<String>();
        for (qjr qjr2 : this.ejl(n)) {
            if (qjr2.buev == null || qjr2.buev.length() <= 0) continue;
            treeSet.add(qjr2.buev);
        }
        return treeSet.toArray(new String[treeSet.size()]);
    }

    private static double aab(deh deh2, int n) {
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return 0.0;
        }
        for (int i = 0; i < dekArray.length; ++i) {
            if (dekArray[i].SkillType != n) continue;
            return dekArray[i].SkillLevel;
        }
        return 0.0;
    }

    private static String aab(SFListItemTree sFListItemTree, int n) {
        ngx ngx2 = sFListItemTree.dxj(n);
        if (ngx2 == null) {
            return "";
        }
        ngx ngx3 = sFListItemTree.aai(ngx2);
        if (ngx3 == null) {
            return "";
        }
        hry hry2 = hry.cxk((int)ngx3.getType());
        return hry2 == null ? sFListItemTree.dww(ngx3.getType()) : hry2.miq().fjh();
    }

    /*
     * WARNING - void declaration
     */
    private SFAbilityEntry aaa(hsa hsa2, SFAbilityEntry sFAbilityEntry, Map map) {
        void var18_22;
        Object object4;
        Object object2;
        Object object3;
        boolean bl;
        boolean bl2 = this.cfoh.aca((Object)hsa2);
        qlo qlo2 = (qlo)qlo.vbh().get(hsa2.Type);
        boolean bl3 = bl = sFAbilityEntry != null && qkv.ejj(hsa2.Type);
        SFAbilityEntry.Kind kind = sFAbilityEntry == null ? SFAbilityEntry.Kind.CATEGORY : (bl ? SFAbilityEntry.Kind.CRAFTING_SKILL : (bl2 ? SFAbilityEntry.Kind.ABILITY : (qlo2 != null && !qlo2.cfql.isEmpty() ? SFAbilityEntry.Kind.SCHOOL : (qlo2 != null && !qlo2.cfqm.isEmpty() ? SFAbilityEntry.Kind.WEAPON_CATEGORY : SFAbilityEntry.Kind.SUBCATEGORY))));
        hsf hsf2 = this.vbc().aofz.aag(hsa2);
        double d = hsf2 == null ? 0.0 : (double)hsf2.mkr();
        Double d2 = null;
        String string = null;
        boolean bl4 = true;
        SFTrainingRule sFTrainingRule = dho.byx(hsa2.Type);
        if (sFTrainingRule != null) {
            for (del object42 : sFTrainingRule.Requirements) {
                if (!(object42 instanceof SFRequirementForSkill)) continue;
                object3 = (SFRequirementForSkill)object42;
                object2 = hsa.cxo((int)((SFRequirementForSkill)object3).SkillType);
                if (object2 == null) continue;
                d2 = ((SFRequirementForSkill)object3).SkillLevel;
                object4 = this.vbc().aofz.aag((hsa)object2);
                float f = object4 == null ? 0.0f : object4.mkp();
                bl4 = f >= ((SFRequirementForSkill)object3).SkillLevel;
                string = object2.miq().fjh() + " " + (int)((SFRequirementForSkill)object3).SkillLevel;
                break;
            }
        }
        boolean bl5 = dho.aem(SFClientStateInfo.kaj().axs(), hsa2.Type) && dho.ael(SFClientStateInfo.kaj().axs(), hsa2.Type);
        int n = !bl5 || !bl4 ? 1 : 0;
        nlg nlg2 = (nlg)cfor.get(hsa2);
        String string2 = nlg2 != null ? nlg2.fjh() : hsa2.miq().fjh();
        object3 = null;
        if (sFAbilityEntry != null && string2.endsWith("_" + sFAbilityEntry.cezt)) {
            object3 = sFAbilityEntry.cezt;
        } else if (qlo2 != null) {
            for (Object object4 : qlo2.cfqm) {
                if (!string2.endsWith("_" + (String)object4)) continue;
                object3 = object4;
                break;
            }
            if (object3 == null) {
                for (Object object4 : qlo2.cfql) {
                    if (!string2.endsWith("_" + (String)object4)) continue;
                    object3 = object4;
                    break;
                }
            }
        }
        if (object3 != null) {
            String string3 = string2.substring(0, string2.length() - ((String)object3).length() - 1);
        }
        object2 = hsa2.aac((SFGuiItemClass)qkv.vap()) ? qkv.vbf() : hsa2.mir().fjh();
        object4 = new SFAbilityEntry(hsa2, kind, (String)var18_22, (String)object2, hsa2.fja(), qlo2 == null ? new HashSet() : qlo2.cfqk, qlo2 == null ? new HashSet() : qlo2.cfql, qlo2 == null ? new HashSet() : qlo2.cfqm, qlo2 == null ? new HashSet() : qlo2.cfqn, qlo2 == null ? new HashSet() : qlo2.cfqo, qlo2 == null ? new HashSet() : qlo2.cfqp, qlo2 == null ? new HashSet() : qlo2.cfqq, qlo2 != null && qlo2.cfqr, qlo2 != null && qlo2.cfqs, d, d2, string, bl5, n != 0, d > 0.0, sFAbilityEntry);
        map.put(hsa2.Type, object4);
        if (sFAbilityEntry != null) {
            sFAbilityEntry.aaa((SFAbilityEntry)object4);
        }
        hsa hsa3 = (hsa)this.cfoh.abw((Object)hsa2);
        while (hsa3 != null) {
            this.aaa(hsa3, (SFAbilityEntry)object4, map);
            hsa3 = (hsa)this.cfoh.abx((Object)hsa3);
        }
        return object4;
    }

    private static String vbf() {
        int n = SFClientStateInfo.kaj().axs();
        hry hry2 = hry.cxk((int)n);
        String string = hry2 == null ? "" : hry2.miq().fjh();
        return nfb.cgnl.aad(new nlg[]{new nly(string)}).fjh();
    }

    private void aai(hsa hsa2) {
        hsa hsa3 = (hsa)this.cfoh.abw((Object)hsa2);
        while (hsa3 != null) {
            if (this.cfoh.aca((Object)hsa3)) {
                this.aqyy.bave.abe((Object)hsa3);
            } else {
                this.aai(hsa3);
            }
            hsa3 = (hsa)this.cfoh.abx((Object)hsa3);
        }
    }

    private Set aaa(Set set, hsa hsa2) {
        LinkedHashSet<hsa> linkedHashSet = new LinkedHashSet<hsa>();
        for (hsa hsa3 : set) {
            qlo qlo2;
            if (hsa2 != null && hsa3.Type == hsa2.Type || !hsa3.mjr() || (qlo2 = (qlo)qlo.vbh().get(hsa3.Type)) == null || !qlo2.cfqk.contains("Slayer")) continue;
            linkedHashSet.add(hsa3);
        }
        set.removeAll(linkedHashSet);
        return linkedHashSet;
    }

    private Set abo(Set set) {
        LinkedHashSet<hsa> linkedHashSet = new LinkedHashSet<hsa>();
        for (hsa hsa2 : set) {
            if (!SFSkillConstants.bwx(hsa2.Type)) continue;
            linkedHashSet.add(hsa2);
        }
        set.removeAll(linkedHashSet);
        return linkedHashSet;
    }

    private Set aab(Set set, Set set2) {
        LinkedHashSet<hsa> linkedHashSet = new LinkedHashSet<hsa>();
        for (hsa hsa2 : set) {
            if (!set2.contains(hsa2.Type)) continue;
            linkedHashSet.add(hsa2);
        }
        set.removeAll(linkedHashSet);
        return linkedHashSet;
    }

    private hsa aaa(Set set, int n) {
        hsa hsa2 = null;
        for (hsa hsa3 : set) {
            if (hsa3.Type != n) continue;
            hsa2 = hsa3;
            break;
        }
        if (hsa2 != null) {
            set.remove(hsa2);
        }
        return hsa2;
    }

    private Set abp(Set set) {
        HashSet<hsa> hashSet = new HashSet<hsa>();
        for (Object object : set) {
            hsa hsa2 = this.aae((hsa)object, set);
            if (hsa2 == null) continue;
            hashSet.add(hsa2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (hsa hsa2 : set) {
            if (this.aae(hsa2, set) != null || hashSet.contains(hsa2)) continue;
            linkedHashSet.add(hsa2);
        }
        return linkedHashSet;
    }

    private hsa aab(hsa hsa2, int n) {
        for (hsa hsa3 = hsa2.mjs(); hsa3 != null; hsa3 = hsa3.mjt()) {
            if (hsa3.Type != n) continue;
            return hsa3;
        }
        return null;
    }

    private boolean ejn(int n) {
        return SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wad) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wav) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wax);
    }

    private void aaa(hsa hsa2, Set set) {
        hsa hsa3;
        if (hsa2 == null) {
            return;
        }
        for (hsa3 = hsa2.mjs(); hsa3 != null; hsa3 = hsa3.mjt()) {
            this.aab(hsa3, set);
        }
        for (hsa3 = (hsa)hsa2.miv(); hsa3 != null; hsa3 = (hsa)hsa3.miw()) {
            this.aac(hsa3, set);
        }
    }

    private void aab(hsa hsa2, Set set) {
        hsa hsa3;
        if (!cfos.contains(hsa2.Type) && !cfot.contains(hsa2.Type)) {
            set.add(hsa2);
        }
        for (hsa3 = hsa2.mjs(); hsa3 != null; hsa3 = hsa3.mjt()) {
            this.aab(hsa3, set);
        }
        for (hsa3 = (hsa)hsa2.miv(); hsa3 != null; hsa3 = (hsa)hsa3.miw()) {
            this.aac(hsa3, set);
        }
    }

    private void aac(hsa hsa2, Set set) {
        if (!hsa2.mju() && this.ejo(hsa2.Type)) {
            set.add(hsa2);
        }
        for (hsa hsa3 = (hsa)hsa2.miv(); hsa3 != null; hsa3 = (hsa)hsa3.miw()) {
            this.aac(hsa3, set);
        }
    }

    private boolean ejo(int n) {
        return dho.byx(n) != null || SFSkillConstants.bwx(n);
    }

    private void aad(hsa hsa2, Set set) {
        this.aaa(hsa2, set, (hsa)null);
    }

    private void aaa(hsa hsa2, Set set, hsa hsa3) {
        if (hsa2 == null) {
            return;
        }
        if (hsa3 != null && !this.cfoh.abz((Object)hsa3)) {
            hsa3 = null;
        }
        HashMap<hsa, ArrayList<hsa>> hashMap = new HashMap<hsa, ArrayList<hsa>>();
        for (hsa hsa4 : set) {
            ArrayList<hsa> arrayList;
            hsa hsa5 = this.aae(hsa4, set);
            if (hsa5 == null) {
                hsa5 = hsa2;
            }
            if ((arrayList = (ArrayList<hsa>)hashMap.get(hsa5)) == null) {
                arrayList = new ArrayList<hsa>();
                hashMap.put(hsa5, arrayList);
            }
            arrayList.add(hsa4);
        }
        if (!this.aab(hsa2, hashMap)) {
            return;
        }
        this.cfoh.aaa((Object)hsa2, (Object)hsa3, null);
        this.aaa(hsa2, hashMap);
    }

    private void aaa(hsa hsa2, Map map) {
        List list = (List)map.get(hsa2);
        if (list == null) {
            return;
        }
        for (hsa hsa3 : list) {
            if (!this.aab(hsa3, map)) continue;
            this.cfoh.aaa((Object)hsa3, (Object)hsa2, null);
            this.aaa(hsa3, map);
        }
    }

    private boolean aab(hsa hsa2, Map map) {
        if (this.aal(hsa2)) {
            return true;
        }
        List list = (List)map.get(hsa2);
        if (list == null) {
            return false;
        }
        for (hsa hsa3 : list) {
            if (!this.aab(hsa3, map)) continue;
            return true;
        }
        return false;
    }

    private hsa aae(hsa hsa2, Set set) {
        SFTrainingRule sFTrainingRule = dho.byx(hsa2.Type);
        if (sFTrainingRule != null) {
            for (del del2 : sFTrainingRule.Requirements) {
                hsa hsa3;
                if (!(del2 instanceof SFRequirementForSkill) || (hsa3 = hsa.cxo((int)((SFRequirementForSkill)del2).SkillType)) == null || !set.contains(hsa3)) continue;
                return hsa3;
            }
        }
        return null;
    }

    private int aab(hsa hsa2, hsa hsa3) {
        hsa hsa4;
        if (cfos.contains(hsa3.Type) || cfot.contains(hsa3.Type)) {
            return 0;
        }
        if (!this.aaj(hsa3)) {
            return 0;
        }
        this.cfoh.aaa((Object)hsa3, (Object)hsa2, null);
        int n = 0;
        for (hsa4 = hsa3.mjs(); hsa4 != null; hsa4 = hsa4.mjt()) {
            n += this.aab(hsa3, hsa4);
        }
        for (hsa4 = (hsa)hsa3.miv(); hsa4 != null; hsa4 = (hsa)hsa4.miw()) {
            n += this.aac(hsa3, hsa4);
        }
        return n;
    }

    private boolean aaj(hsa hsa2) {
        hsa hsa3;
        if (cfos.contains(hsa2.Type) || cfot.contains(hsa2.Type)) {
            return false;
        }
        if (hsa2.mjs() == null && hsa2.miv() == null) {
            return this.aal(hsa2);
        }
        for (hsa3 = hsa2.mjs(); hsa3 != null; hsa3 = hsa3.mjt()) {
            if (!this.aaj(hsa3)) continue;
            return true;
        }
        for (hsa3 = (hsa)hsa2.miv(); hsa3 != null; hsa3 = (hsa)hsa3.miw()) {
            if (!this.aak(hsa3)) continue;
            return true;
        }
        return false;
    }

    private int aac(hsa hsa2, hsa hsa3) {
        if (hsa3.mju()) {
            return 0;
        }
        if (this.cfpa && !this.ejo(hsa3.Type)) {
            return 0;
        }
        int n = this.aad(hsa2, hsa3);
        for (hsa hsa4 = (hsa)hsa3.miv(); hsa4 != null; hsa4 = (hsa)hsa4.miw()) {
            n += this.aac(hsa2, hsa4);
        }
        return n;
    }

    private boolean aak(hsa hsa2) {
        if (hsa2.mju()) {
            return false;
        }
        if (this.cfpa && !this.ejo(hsa2.Type)) {
            return false;
        }
        if (this.aal(hsa2)) {
            return true;
        }
        for (hsa hsa3 = (hsa)hsa2.miv(); hsa3 != null; hsa3 = (hsa)hsa3.miw()) {
            if (!this.aak(hsa3)) continue;
            return true;
        }
        return false;
    }

    private int aad(hsa hsa2, hsa hsa3) {
        if (!this.aal(hsa3)) {
            return 0;
        }
        this.cfoh.aaa((Object)hsa3, (Object)hsa2, null);
        return 1;
    }

    private boolean aal(hsa hsa2) {
        if (this.cfoz != null && this.cfoz.contains(hsa2)) {
            return false;
        }
        if (hsa2.aac((SFGuiItemClass)qkv.vap())) {
            return false;
        }
        if (!hsa2.mjr()) {
            return false;
        }
        if (rno.fec((int)hsa2.Type)) {
            return false;
        }
        if (!this.aam(hsa2)) {
            return false;
        }
        return this.cfoi == null || !this.cfoi.val() || this.aan(hsa2);
    }

    private boolean aam(hsa hsa2) {
        if (this.cfoi == null) {
            return true;
        }
        qlo qlo2 = (qlo)qlo.vbh().get(hsa2.Type);
        for (String string : qkq.cfnj) {
            if (!this.cfoi.cdc(string) || qlo2 != null && qlo2.cfqk.contains(string)) continue;
            return false;
        }
        for (String string : qkq.cfnk) {
            if (!this.cfoi.cdd(string) || qlo2 != null && qlo2.cfql.contains(string)) continue;
            return false;
        }
        for (String string : qkq.cfnl) {
            if (!this.cfoi.cde(string) || qlo2 != null && qlo2.cfqm.contains(string)) continue;
            return false;
        }
        for (String string : qkq.cfnm) {
            if (!this.cfoi.cdf(string) || qlo2 != null && qlo2.cfqn.contains(string)) continue;
            return false;
        }
        for (String string : qkq.cfnn) {
            if (!this.cfoi.cdg(string) || qlo2 != null && qlo2.cfqo.contains(string)) continue;
            return false;
        }
        for (String string : qkq.cfno) {
            if (!this.cfoi.cdh(string) || qlo2 != null && qlo2.cfqp.contains(string)) continue;
            return false;
        }
        if (this.cfoi.vag() && (qlo2 == null || !qlo2.cfqs)) {
            return false;
        }
        if (this.cfoi.vah() && (qlo2 == null || qlo2.cfqs)) {
            return false;
        }
        if (this.cfoi.vai() && (qlo2 == null || !qlo2.cfqr)) {
            return false;
        }
        if (this.cfoi.vaj() || this.cfoi.vak()) {
            boolean bl;
            boolean bl2 = bl = dho.aem(SFClientStateInfo.kaj().axs(), hsa2.Type) && dho.ael(SFClientStateInfo.kaj().axs(), hsa2.Type);
            if (this.cfoi.vaj() && !bl) {
                return false;
            }
            if (this.cfoi.vak() && bl) {
                return false;
            }
        }
        return true;
    }

    private boolean aan(hsa hsa2) {
        hsf hsf2 = this.vbc().aofz.aag(hsa2);
        return hsf2 != null && hsf2.mkr() > 0.0f;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.cfpd, 27, SFKeyModifier.SetOfNone);
        this.vbc().aofz.aumq.mma().aaa(bl, (ndm)this.cfpg);
        this.vbc().aofz.odz().aaa(bl, (ndm)this.cfph);
        this.vbc().aofu.ond().aaa(bl, (ndm)this.cust);
    }
}

