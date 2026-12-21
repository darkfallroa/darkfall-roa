// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qto
extends kgd {
    private static final int cmah = 790;
    public static final SFSize cikd = new SFSize(810, 790);
    private static final int cmai = 990;
    static final int cike = 660;
    static final int cikf = Math.min(96, 85);
    static final int cikg = cikf - 8;
    static final int cikk = 30;
    static final int cikl = 23;
    static final int cikm = 336;
    static final int cikn = 26;
    static final int ciko = 356;
    static final int cikp = 170;
    static final int cikq = 534;
    static final int cikr = 80;
    static final int ciks = 622;
    static final int cikt = 16;
    static final int ciku = 6;
    private static final int cikv = 20;
    private static final int cikw = 300;
    private static final int cikx = 76;
    private static final int ciky = 52;
    private static final int cikz = 350;
    private static final int cila = 440;
    static final int cmaj = 340;
    static final int cmak = 450;
    static final int cmal = 28;
    static final int cmam = 6;
    static final int cman = 40;
    static final int cmao = 202;
    static final int cmap = 290;
    static final int cmaq = 154;
    static final SFColorRGBA cmar = sjj.cwcw;
    static final SFColorRGBA cmas = sjj.cwck;
    private static final int cilb = 156;
    private static final int cilc = 54;
    private static final int cild = 712;
    private static final int cile = 17;
    private static final int cilf = 5;
    private static final int cilg = 28;
    private static final int cilh = 180;
    private static final int cili = 420;
    private static final int cilj = 572;
    private static final int cilk = 600;
    private static final int cill = 190;
    private static final int cilm = 728;
    private static final int ciln = 750;
    private static final int cilo = qto.cikd.W - 20 - 220;
    private static final String[] cilp = new String[]{"strength", "dexterity", "vitality", "quickness", "intelligence", "wisdom"};
    private static final int cilq = 120;
    static final int cilr = 22;
    static final int cils = 34;
    static final int cilt = 46;
    static final SFColorRGBA cilu = sjj.cwbu;
    static final SFColorRGBA cilv = new SFColorRGBA(new Color(255, 200, 100));
    static final SFColorRGBA cilw = new SFColorRGBA(new Color(92, 98, 108));
    static final boolean cilx = true;
    static final int cmat = 16;
    private static final int cuna = 678;
    private static final int cunb = 32;
    private static final int cmau = 96;
    private static final int cmav = 32;
    private static final int cmaw = 130;
    private static final int cmax = 16;
    private static final int ckqi = 148;
    private static final int ckqj = 32;
    private static final int cmay = 186;
    private static final int cmaz = 46;
    private static final int cmba = 232;
    private static final int cmbb = 238;
    private static final int cmbc = 28;
    private static final int cmbd = 200;
    private static final int cmbe = 560;
    private static final int cmbf = 200;
    private static final int cunc = 272;
    private static final int cund = 410;
    private static final int cune = 300;
    static final int cikh = 322;
    private static final int cunf = 1110;
    private static final int cmbg = 52;
    static final int ciki = 366;
    static final int cikj = 390;
    private static final int cmbh = 548;
    private static final int cmbi = 96;
    static final int ckqk = 44;
    static final int ckql = 50;
    static final SFColorRGBA cily = SFColorRGBA.COLORSHIFT_NEUTRAL;
    static final SFColorRGBA cilz = new SFColorRGBA(new Color(196, 150, 70));
    static final SFColorRGBA cima = new SFColorRGBA(new Color(255, 210, 120));
    static final SFColorRGBA cimb = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.45f);
    static final SFColorRGBA cimc = new SFColorRGBA(new Color(255, 200, 100));
    static final SFColorRGBA cimd = sjj.cwbw;
    static final SFColorRGBA cime = sjj.cwbx;
    static final SFColorRGBA cimf = sjj.cwbu;
    private static final float cimi = 0.5f;
    private static final float cimj = 0.6f;
    static final int cimk = 10;
    static final String[] ciml = new String[]{null, "gui//resources//mastery_emblem_berserker.dds", "gui//resources//mastery_emblem_cutthroat.dds", "gui//resources//mastery_emblem_vanguard.dds", "gui//resources//mastery_emblem_elementalist.dds", "gui//resources//mastery_emblem_oracle.dds", "gui//resources//mastery_emblem_blightcaller.dds", "gui//resources//mastery_emblem_deadeye.dds"};
    static final String[] cimm = new String[]{null, "gui//skills//spells//necromancy_devoursoul01.dds", "gui//skills//combat_knife_rend01.dds", "gui//skills//combat_parry01.dds", "gui//skills//spells//arcanemagic_augmentmagic01.dds"};
    static final String[] cimn = new String[]{null, "gui//skills//spells//necromancy_vampiretouch01.dds", "gui//skills//combat_disabling_blow_knives.dds", "gui//skills//spells//earthmagic_ironskin01.dds", "gui//skills//spells//arcanemagic_arcanesphere01.dds"};
    static final String[] cimo = new String[]{null, "gui//skills//spells//witchcraft_bloodlust01.dds", "gui//skills//combat_knife_quickstrike01.dds", "gui//skills//leveling_fortitudebonus01.dds", "gui//skills//spells//arcanemagic_absorbmana01.dds"};
    static final String[] cimp = new String[]{null, "gui//skills//spells//necromancy_pestilence01.dds", "gui//skills//spells//necromancy_shadowform01.dds", "gui//skills//extension_indestructable.dds", "gui//skills//spells//arcanemagic_manashield01.dds"};
    static final String[] cimq = new String[]{null, "gui//skills//spells//witchcraft_bloodcurse01.dds", "gui//skills//combat_knife_mastery.dds", "gui//skills//extension_guardsman.dds", "gui//skills//spells//arcanemagic_arcanesphere01.dds"};
    static final String[] cims = new String[]{null, "mastery_alt_blood_drinker", "mastery_alt_backstab", "mastery_alt_bulwark_depth", "mastery_alt_arcane_focus"};
    static final String[] cimt = new String[]{null, "mastery_alt_vampiric_touch", "mastery_alt_damaging_blow", "mastery_alt_ironskin", "mastery_alt_echo"};
    static final String[] cimu = new String[]{null, "mastery_alt_blood_feast", "mastery_alt_killers_momentum", "mastery_alt_battle_fortitude", "mastery_alt_soul_siphon"};
    static final String[] cimv = new String[]{null, "mastery_alt_corpse_explosion", "mastery_alt_shadowstep", "mastery_alt_last_stand", "mastery_alt_mana_shield"};
    static final String[] cimw = new String[]{null, "mastery_alt_crimson_communion", "mastery_alt_twin_blades", "mastery_alt_reactive_plating", "mastery_alt_resonant_echo"};
    static final String[] ckqm = new String[]{null, "mastery_track_rule_berserker", "mastery_track_rule_cutthroat", "mastery_track_rule_vanguard", null, "mastery_track_rule_oracle", null, "mastery_track_rule_deadeye"};
    static final String[] cmbj = new String[]{null, "mastery_role_berserker", "mastery_role_cutthroat", "mastery_role_vanguard", "mastery_role_elementalist", "mastery_role_oracle", "mastery_role_blightcaller", "mastery_role_deadeye"};
    static final String[] cmbk = new String[]{null, "mastery_weapon_berserker", "mastery_weapon_cutthroat", "mastery_weapon_vanguard", "mastery_weapon_elementalist", "mastery_weapon_oracle", "mastery_weapon_blightcaller", "mastery_weapon_deadeye"};
    static final String cmbl = "gui//resources//mastery_role_dps.dds";
    static final String cmbm = "gui//resources//mastery_role_tank.dds";
    static final String cmbn = "gui//resources//mastery_role_healer.dds";
    static final String[] cmbo = new String[]{null, "gui//resources//mastery_role_dps.dds", "gui//resources//mastery_role_dps.dds", "gui//resources//mastery_role_tank.dds", "gui//resources//mastery_role_dps.dds", "gui//resources//mastery_role_healer.dds", "gui//resources//mastery_role_dps.dds", "gui//resources//mastery_role_dps.dds"};
    static final int cmbp = 26;
    static final String[][] cung = new String[][]{null, {"gui/resources/waw_sword_2handed_element_holy_01.dds", "gui/resources/waw_axe_special_01.dds", "gui/resources/waw_greatclub_headcrusher_01.dds", "gui/resources/waw_halberd_special_10.dds"}, {"gui/resources/waw_dagger_advanced_alfar_01.dds"}, {"gui/resources/waw_shield003.dds"}, null, {"gui/resources/waw_staff_egyptianskeleton_01.dds"}, null, {"gui/resources/waw_bow_silverbranch_01.dds"}};
    static final int cunh = 18;
    static final int cuni = 2;
    private static final String cimy = "gui//resources//mastery_essence.dds";
    private static final String cimz = "gui//skills//combat_parry01.dds";
    private final now[] cina;
    private SFComponentText ciiz;
    private SFComponentText cinb;
    private final qty[] cinc = new qty[7];
    private kvo cind;
    private SFComponentText cine;
    private SFComponentText cinf;
    private iuk cing;
    private SFComponentText cinh;
    private SFComponentText cini;
    private SFComponentText cinj;
    private SFComponentText cink;
    private SFComponentText cinl;
    final SFComponentText[] cinm = new SFComponentText[5];
    final kvo[] cinn = new kvo[5];
    final SFComponentText[] cino = new SFComponentText[5];
    final iuk[] cinp = new iuk[5];
    private SFComponentText cinq;
    private SFComponentText cinr;
    private SFComponentText cins;
    private SFComponentText cunj;
    private SFComponentText ckqn;
    private SFComponentText cmbq;
    private SFComponentText cmbr;
    private SFComponentText cmbs;
    private lfp cmbt;
    private SFComponentText cunk;
    private SFComponentText cunl;
    private final rei[] cmbu = new rei[5];
    int cmbv = 0;
    kdw cmbw = null;
    static final kuw cmbx = new kuw(nfb.bqla);
    private static final kuw cmby = new kuw(nfb.bqlb);
    private static final kuw cmbz = new kuw(nfb.bqlc);
    private SFComponentText ckqo;
    private int ckqp;
    private SFComponentText cunm;
    private String ckqq = "";
    private final List ckqr = new ArrayList();
    int cint = 0;
    int cinu = 1;
    private final List cinv = new ArrayList();
    private lfp cinw;
    private boolean Initialized;
    private final ndk cmca = new qtp(this);
    private final ndk cinx = new qtq(this);
    private final ndk ckqs = new qtr(this);
    private static final String[] ciny = new String[]{"gui//skills//leveling_fortitudebonus01.dds", "gui//skills//combat_parry01.dds", "gui//skills//extension_indestructable.dds", "gui//skills//spells//arcanemagic_augmentmagic01.dds", "gui//skills//spells//arcanemagic_arcanesphere01.dds"};
    private static final String cinz = "gui//skills//combat_knife_quickstrike01.dds";

    static int[][] end(int n) {
        int[] nArray = qsz.eld((int)n);
        int[][] nArrayArray = new int[5][];
        for (int i = 1; i <= 5; ++i) {
            int n2 = (i - 1) * 10 + 1;
            int n3 = i * 10;
            int n4 = 0;
            for (int j = 0; j < nArray.length; ++j) {
                if (nArray[j] < n2 || nArray[j] > n3) continue;
                ++n4;
            }
            int[] nArray2 = new int[n4];
            int n5 = 0;
            for (int j = 0; j < nArray.length; ++j) {
                if (nArray[j] < n2 || nArray[j] > n3) continue;
                nArray2[n5++] = nArray[j];
            }
            nArrayArray[i - 1] = nArray2;
        }
        return nArrayArray;
    }

    static String eni(int n) {
        return hhp.akxx.ayf(qsz.elj((int)n));
    }

    static String enj(int n) {
        String string = n >= 0 && n < ciml.length ? ciml[n] : null;
        return string != null ? string : cimy;
    }

    static String aaa(String[] stringArray, int n, String string) {
        String string2 = stringArray != null && n >= 0 && n < stringArray.length ? stringArray[n] : null;
        return hhp.akxx.ayf(string2 != null ? string2 : string);
    }

    public qto(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n;
        int n2;
        SFManagerForCharacter sFManagerForCharacter = this.vlp().aofz;
        ArrayList<jlv> arrayList = new ArrayList<jlv>();
        arrayList.add(SFManagerForCharacter.ciot);
        for (n2 = 0; n2 < 7; ++n2) {
            arrayList.add(SFManagerForCharacter.cipj[n2]);
        }
        for (n2 = 0; n2 < 7; ++n2) {
            arrayList.add(SFManagerForCharacter.cipk[n2]);
        }
        arrayList.add(SFManagerForCharacter.cipc);
        arrayList.add(SFManagerForCharacter.cmck);
        arrayList.add(SFManagerForCharacter.cvio);
        jlv[] jlvArray = arrayList.toArray(new jlv[arrayList.size()]);
        this.cina = new now[jlvArray.length];
        for (n = 0; n < jlvArray.length; ++n) {
            this.cina[n] = sFManagerForCharacter.auoo.btz(jlvArray[n].auuh);
        }
        this.ciiz = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(20, 8), new SFSize(300, 30), sFGuiDarkfall.aaa(SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.MIDDLE, false), hhp.akxx.ayf("mastery_window_title"));
        this.aal(this.ciiz);
        this.cinb = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(320, 8), new SFSize(sFSize.W - 40 - 300, 30), sFGuiDarkfall.aab(SFComponentText.ALIGNMENT_X.RIGHT, SFComponentText.ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cinb);
        this.aab(sFGuiDarkfall, 20, 42, sFSize.W - 40);
        for (n = 0; n < this.cinc.length; ++n) {
            this.cinc[n] = new qty(this, sFGuiDarkfall, n + 1, new SFPoint(20, 52 + n * cikf), new SFSize(300, cikg));
            this.aal((SFComponent)this.cinc[n]);
        }
        kvo kvo2 = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(334, 52), new SFSize(1, this.cinc.length * cikf - 8), sFGuiDarkfall.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(cilu);
        this.cind = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 52), new SFSize(44, 44), new nkh(new SFSize(64, 64), qto.enj(1), true));
        this.aal(this.cind);
        this.cine = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(406, 52), new SFSize(384, 22), sFGuiDarkfall.aab(SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cine);
        this.cinf = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(406, 78), new SFSize(384, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.cinf);
        this.cmbq = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 96), new SFSize(440, 32), sFGuiDarkfall.awwf, "");
        this.aal(this.cmbq);
        this.cmbr = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 130), new SFSize(440, 16), sFGuiDarkfall.awvw, "");
        this.aal(this.cmbr);
        this.ckqn = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 148), new SFSize(440, 32), sFGuiDarkfall.awwf, "");
        this.aal(this.ckqn);
        this.cing = new iuk(sFGuiDarkfall, null, new SFPoint(350, 186), new SFSize(440, 12), qto.aab(sFGuiDarkfall, sFGuiDarkfall.annr.amyv), 0.0f, 1.0f, 0.0f, (nlg)nly.bube);
        this.aal((SFComponent)this.cing);
        this.cing.bew(false);
        this.cinh = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 202), new SFSize(214, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.cinh);
        this.cinh.bew(false);
        this.aab(sFGuiDarkfall, 350, 232, 440);
        lfp lfp2 = this.aaa(sFGuiDarkfall, 350, 238, 200, hhp.akxx.ayf("mastery_open_track_button"));
        this.cmbt = this.aaa(sFGuiDarkfall, 560, 238, 200, hhp.akxx.aaa("mastery_activate_button", new String[]{qto.eni(6)}));
        this.aal((SFComponent)this.cmbt);
        this.cmbt.pti().aaa(true, (ndm)new qts(this));
        this.cunk = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 278), new SFSize(410, 16), sFGuiDarkfall.awvw, "");
        this.aal(this.cunk);
        this.cunk.bew(true);
        this.cunl = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(560, 1110), new SFSize(200, 16), sFGuiDarkfall.awvw, hhp.akxx.ayf("mastery_learn_at_slayer_master"));
        this.aal(this.cunl);
        this.cunl.bew(true);
        lfp2.pti().aaa(true, (ndm)new qtt(this));
        this.aal((SFComponent)lfp2);
        this.cins = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(20, 660), new SFSize(300, 16), sFGuiDarkfall.awvw, "");
        this.aal(this.cins);
        this.cunj = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(20, 678), new SFSize(300, 32), sFGuiDarkfall.awwf, hhp.akxx.ayf("mastery_essence_hint"));
        this.aal(this.cunj);
        this.aab(sFGuiDarkfall, 350, 314, 440);
        this.cink = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 322), new SFSize(440, 16), sFGuiDarkfall.awvw, hhp.akxx.ayf("mastery_next_unlock_caption"));
        this.aal(this.cink);
        this.cinl = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 342), new SFSize(440, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.cinl);
        this.cink.bew(false);
        this.cinl.bew(false);
        this.cinr = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(570, 202), new SFSize(220, 16), sFGuiDarkfall.awwc, "");
        this.aal(this.cinr);
        this.cinr.bew(false);
        this.aab(sFGuiDarkfall, 350, 358, 440);
        this.cini = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 366), new SFSize(260, 16), sFGuiDarkfall.awvw, "");
        this.aal(this.cini);
        this.cinj = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(500, 366), new SFSize(290, 16), sFGuiDarkfall.aab(SFComponentText.ALIGNMENT_X.RIGHT, SFComponentText.ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cinj);
        int n3 = 390;
        for (int i = 0; i < this.cinm.length; ++i) {
            this.aaa(sFGuiDarkfall, i, n3, true);
            n3 += 30;
        }
        n3 += 23;
        this.cmbs = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 548), new SFSize(440, 96), sFGuiDarkfall.awwf, "");
        this.aal(this.cmbs);
        n3 = 652;
        this.cinq = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, 990), new SFSize(440, 14), sFGuiDarkfall.awvu, "");
        this.aal(this.cinq);
        this.ckqo = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(350, n3), new SFSize(440, 14), sFGuiDarkfall.awvw, hhp.akxx.ayf("mastery_hotbar_hint"));
        this.aal(this.ckqo);
        this.ckqp = n3 + 18;
        this.aab(sFGuiDarkfall, 20, 720, sFSize.W - 40);
        SFComponentText sFComponentText = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(20, 728), new SFSize(cilo - 20 - 8, 14), sFGuiDarkfall.awvu, hhp.akxx.ayf("mastery_orb_hint"));
        this.aal(sFComponentText);
        sFComponentText.bew(false);
        this.vlm();
    }

    private void aal(SFGuiDarkfall sFGuiDarkfall) {
        int n = 750;
        SFComponentText sFComponentText = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(20, n + 3), new SFSize(40, 16), sFGuiDarkfall.awvu, "DEV:");
        this.aal(sFComponentText);
        this.cinv.add(sFComponentText);
        int n2 = 64;
        int[] nArray = new int[]{0, 1, 10, 30, 50};
        for (int i = 0; i < nArray.length; ++i) {
            int n3 = nArray[i];
            n2 = this.aaa(sFGuiDarkfall, n2, n, 0, "Lv " + n3, (ndk)new qtu(this, n3));
        }
        n2 = this.aaa(sFGuiDarkfall, n2 + 10, n, 0, "Essence Max", (ndk)new qtv(this));
        n2 = this.aaa(sFGuiDarkfall, n2, n, 0, "Essence 0", (ndk)new qtw(this));
        n2 = this.aaa(sFGuiDarkfall, n2 + 10, n, 0, "Make Powerful", (ndk)new qtx(this));
        n2 = this.aaa(sFGuiDarkfall, n2, n, 0, "Invuln 120s", (ndk)new rak(this));
        n2 = this.aaa(sFGuiDarkfall, n2 + 10, n, 0, "Debuff Me", (ndk)new ral(this));
        this.aaa(sFGuiDarkfall, n2 + 10, n, 0, "PvP Mark", (ndk)new rec(this));
    }

    void vlh() {
        this.cel("skill_add_all 100");
        this.cel("skill_set_level_for_all 100");
        for (int i = 0; i < cilp.length; ++i) {
            this.cel("attribute_set " + cilp[i] + " 120");
        }
        this.cel("attribute_set_vitalstats_max");
    }

    private int aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, String string, ndk ndk2) {
        lfp lfp2 = n3 > 0 ? qtz.aaa((SFGuiDarkfall)sFGuiDarkfall, (lfq)sFGuiDarkfall.awyx, (int)n, (int)n2, (int)n3, (String)string) : qtz.aaa((SFGuiDarkfall)sFGuiDarkfall, (lfq)sFGuiDarkfall.awyx, (int)n, (int)n2, (String)string);
        lfp2.pti().aaa(true, (ndm)ndk2);
        this.aal((SFComponent)lfp2);
        this.cinv.add(lfp2);
        return n + lfp2.ovt() + 4;
    }

    private void aam(SFGuiDarkfall sFGuiDarkfall) {
        this.cinw = qtz.aaa((SFGuiDarkfall)sFGuiDarkfall, (lfq)sFGuiDarkfall.awyx, (int)cilo, (int)724, (String)"Exit player preview");
        this.cinw.ahl(qto.cikd.W - 20 - this.cinw.ovt(), 724);
        this.cinw.pti().aaa(true, (ndm)new red(this));
        this.aal((SFComponent)this.cinw);
    }

    void vli() {
        boolean bl = qto.vlk();
        for (int i = 0; i < this.cinv.size(); ++i) {
            ((SFComponent)this.cinv.get(i)).bew(!bl);
        }
        if (this.cinw != null) {
            this.cinw.setText(bl ? "Preview as player" : "Exit player preview");
        }
    }

    static boolean vlj() {
        return SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal();
    }

    static boolean vlk() {
        return qto.vlj() && !SFDarkfallConfig.cipu;
    }

    private void cho(String string) {
        this.cel(string);
    }

    void cel(String string) {
        nhv.aav((int)3, (String)"SFComponentPveMastery", (String)("sendDevCommand() " + string));
        this.vlp().aad(string, null, "");
    }

    private lfp aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, String string) {
        SFSize sFSize = qtz.aaa((SFGuiDarkfall)sFGuiDarkfall, (lfq)sFGuiDarkfall.awyx, (String)string);
        return new ree(this, (kbr)((Object)sFGuiDarkfall), null, new SFPoint(n, n2), new SFSize(n3 > 0 ? n3 : sFSize.W, sFSize.H), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, string);
    }

    private void aab(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3) {
        kvo kvo2 = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(n, n2), new SFSize(n3, 1), sFGuiDarkfall.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(cilu);
    }

    public static ium aab(SFGuiDarkfall sFGuiDarkfall, SFColorRGBA sFColorRGBA) {
        return new ium(sFGuiDarkfall.annr.amyh, new SFColorRGBA(0.34117648f, 0.34117648f, 0.34117648f, 1.0f), sFGuiDarkfall.annr.amyj, sFColorRGBA);
    }

    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
        this.vlm();
    }

    public void cne() {
        this.wbj();
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    private void ahp(boolean bl) {
        for (int i = 0; i < this.cina.length; ++i) {
            if (this.cina[i] == null) continue;
            this.cina[i].sqw().aaa(bl, (ndm)this.cinx);
        }
        this.vlp().aofz.aumq.mma().aaa(bl, (ndm)this.ckqs);
    }

    private int enk(int n) {
        now now2 = this.cina[n];
        if (!(now2 instanceof nra)) {
            return 0;
        }
        return ((nra)now2).sti();
    }

    private static String enl(int n) {
        String string = Integer.toString(n);
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        for (int i = string.length() - 1; i >= 0; --i) {
            stringBuilder.append(string.charAt(i));
            if (++n2 % 3 != 0 || i <= 0 || !Character.isDigit(string.charAt(i - 1))) continue;
            stringBuilder.append(',');
        }
        return stringBuilder.reverse().toString();
    }

    private static String bda(float f) {
        float f2 = (float)Math.round(f * 10.0f) / 10.0f;
        if ((double)f2 == Math.floor(f2)) {
            return String.valueOf((int)f2);
        }
        return String.valueOf(f2);
    }

    private static int emy(int n) {
        return n;
    }

    private static int emz(int n) {
        return 7 + n;
    }

    private static int vll() {
        return 15;
    }

    private static int wjs() {
        return 16;
    }

    void vlm() {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        boolean bl = sFPveMasteryConfig != null && sFPveMasteryConfig.getLevelMpThresholds().length == 50;
        int n8 = this.enk(0);
        int n9 = this.enk(qto.vll());
        boolean bl2 = qsz.elf((int)n8);
        if (this.cint > 0 && sFPveMasteryConfig != null && !sFPveMasteryConfig.isMasteryAvailable(this.cint)) {
            this.cint = 0;
        }
        int n10 = qsz.elf((int)this.cint) ? this.cint : (bl2 ? n8 : (sFPveMasteryConfig != null ? sFPveMasteryConfig.getFirstAvailableMastery() : 1));
        this.cinu = n10;
        this.cinb.bdx(bl2 ? hhp.akxx.aaa("mastery_active_header", new String[]{qto.eni(n8)}) : hhp.akxx.ayf("mastery_no_active_header"));
        int n11 = 0;
        for (n7 = 0; n7 < this.cinc.length; ++n7) {
            if (sFPveMasteryConfig != null && !sFPveMasteryConfig.isMasteryAvailable(n7 + 1)) continue;
            ++n11;
        }
        n7 = n11 <= 0 ? cikf : Math.min(cikf, 600 / n11);
        int n12 = 0;
        for (n6 = 0; n6 < this.cinc.length; ++n6) {
            n5 = n6 + 1;
            n4 = this.enk(qto.emy(n5));
            n3 = bl ? sFPveMasteryConfig.getLevelForMp(n4) : 0;
            boolean bl3 = n5 == n8;
            this.cinc[n6].ciol.abw(n5 == n10 ? cilv : cilw);
            n2 = sFPveMasteryConfig != null && !sFPveMasteryConfig.isMasteryAvailable(n5) ? 1 : 0;
            this.cinc[n6].bew(n2 != 0);
            if (n2 != 0) {
                this.cinc[n6].ahl(20, 660);
                continue;
            }
            this.cinc[n6].ahl(20, 52 + n12 * n7);
            ++n12;
            this.cinc[n6].abj(bl3 ? hhp.akxx.aaa("mastery_row_name_active", new String[]{qto.eni(n5)}) : qto.eni(n5), bl3);
            n = this.enk(qto.emz(n5)) > 0 ? 1 : 0;
            this.cinc[n6].cioo.bdx(n != 0 ? hhp.akxx.aaa("mastery_row_level", new String[]{String.valueOf(n3)}) : hhp.akxx.ayf("mastery_row_not_learned"));
            this.cinc[n6].ciop.bdx("");
            this.aaa(this.cinc[n6].cioq, sFPveMasteryConfig, bl, n4, n3);
        }
        n6 = this.enk(qto.emy(n10));
        n5 = Math.max(1, this.enk(qto.emz(n10)));
        n4 = Math.min(n5 * 10, 50);
        n3 = bl ? sFPveMasteryConfig.getLevelForMp(n6) : 0;
        this.cind.aag(new nkh(new SFSize(64, 64), qto.enj(n10), true));
        this.abm(n10, n3, n4);
        this.cine.bdx(qto.eni(n10));
        this.cmbq.bdx(qto.aad(cmbj, n10));
        this.cmbr.bdx(qto.aad(cmbk, n10));
        this.ckqn.bdx(qto.eri(n10));
        this.cinf.bdx(hhp.akxx.aaa("mastery_detail_level_mp", new String[]{String.valueOf(n3), String.valueOf(n4), qto.enl(n6)}));
        this.aaa(this.cing, sFPveMasteryConfig, bl, n6, n3);
        if (bl && n3 < 50) {
            int[] nArray = sFPveMasteryConfig.getLevelMpThresholds();
            n2 = n3 > 0 ? nArray[n3 - 1] : 0;
            n = nArray[n3];
            if (n3 >= n4) {
                this.cinh.bdx(hhp.akxx.aaa("mastery_orb_needed", new String[]{String.valueOf(n4)}));
            } else {
                this.cinh.bdx(hhp.akxx.aaa("mastery_xp_to_next", new String[]{qto.enl(n6 - n2), qto.enl(n - n2)}));
            }
        } else {
            this.cinh.bdx(bl ? hhp.akxx.ayf("mastery_max_level") : hhp.akxx.aaa("mastery_mp_amount", new String[]{qto.enl(n6)}));
        }
        this.aaa(n10, n3, n5, n10 == n8, sFPveMasteryConfig);
        this.aac(n10, n3, sFPveMasteryConfig);
        this.aad(n10, n8, sFPveMasteryConfig);
        this.aad(n10, n8, n3, sFPveMasteryConfig);
        this.erk(n10);
        int n13 = sFPveMasteryConfig != null ? sFPveMasteryConfig.getEssencePoolCap() : 0;
        this.cins.bdx(n13 > 0 ? hhp.akxx.aaa("mastery_essence_value_capped", new String[]{qto.enl(n9), qto.enl(n13)}) : hhp.akxx.aaa("mastery_essence_value", new String[]{qto.enl(n9)}));
    }

    private void aaa(iuk iuk2, SFPveMasteryConfig sFPveMasteryConfig, boolean bl, int n, int n2) {
        if (bl && n2 < 50) {
            int[] nArray = sFPveMasteryConfig.getLevelMpThresholds();
            int n3 = n2 > 0 ? nArray[n2 - 1] : 0;
            int n4 = nArray[n2];
            qto.aaa(iuk2, (double)(n - n3), n4 - n3);
        } else {
            qto.aaa(iuk2, bl ? 1.0 : 0.0, 1.0);
        }
    }

    private void aac(int n, int n2, SFPveMasteryConfig sFPveMasteryConfig) {
        if (sFPveMasteryConfig == null || !qsz.elf((int)n)) {
            this.cmbs.bdx("");
            return;
        }
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(n);
        if (qsxArray == null || qsxArray.length == 0) {
            this.cmbs.bdx("");
            return;
        }
        if (this.cmbv < 0 || this.cmbv >= qsxArray.length) {
            this.cmbv = 0;
        }
        qsx qsx2 = qsxArray[this.cmbv];
        String string = qto.aej(qsx2.vvb(), qsx2.getName());
        String string2 = qto.aej(qsx2.vvc(), qsx2.getDescription());
        this.cmbs.bdx(hhp.akxx.aaa(n2 >= qsx2.vja() ? "mastery_alt_detail" : "mastery_alt_detail_locked", new String[]{string, String.valueOf(qsx2.vja()), string2}));
        for (int i = 0; i < this.cmbu.length; ++i) {
            if (this.cmbu[i] == null) continue;
            this.cmbu[i].bew(i >= qsxArray.length);
            this.cmbu[i].aap(i == this.cmbv);
        }
    }

    private void aad(int n, int n2, int n3, SFPveMasteryConfig sFPveMasteryConfig) {
        int n4;
        if (this.cunk == null) {
            return;
        }
        int n5 = n4 = qsz.elf((int)n) ? this.enk(qto.emz(n)) : 0;
        if (sFPveMasteryConfig == null || n != n2 || n4 < 1 || n4 >= 5 || sFPveMasteryConfig.getGateCost(n4) == null) {
            this.cunk.bew(true);
            return;
        }
        int n6 = n4 * 10;
        this.cunk.bdx(hhp.akxx.aaa(n3 < n6 ? "mastery_gate_trial_locked" : "mastery_gate_trial_ready", new String[]{qsz.fao((int)n4), String.valueOf(n6)}));
        this.cunk.bew(false);
    }

    private void aad(int n, int n2, SFPveMasteryConfig sFPveMasteryConfig) {
        if (this.cmbt == null) {
            return;
        }
        boolean bl = sFPveMasteryConfig != null && sFPveMasteryConfig.isMasteryAvailable(n);
        boolean bl2 = n == n2;
        boolean bl3 = bl && this.enk(qto.emz(n)) > 0;
        this.cmbt.bew(!bl3);
        if (this.cunl != null) {
            boolean bl4 = bl && !bl3;
            this.cunl.bew(!bl4);
            this.cunl.aaj(560, bl4 ? 244 : 1110, 200, 16);
        }
        if (!bl3) {
            this.cmbt.bga(true);
            return;
        }
        this.cmbt.setText(hhp.akxx.aaa(bl2 ? "mastery_activate_current" : "mastery_activate_button", new String[]{qto.eni(n)}));
        this.cmbt.bga(bl2);
    }

    private int aae(SFPveMasteryConfig sFPveMasteryConfig) {
        if (sFPveMasteryConfig == null || this.enk(0) == 0) {
            return 0;
        }
        int n = this.enk(qto.wjs());
        if (n <= 0) {
            return 0;
        }
        int n2 = (int)(sFPveMasteryConfig.getSwapCooldownHours() * 3600.0f);
        int n3 = n + n2 - (int)(System.currentTimeMillis() / 1000L);
        if (n3 > n2) {
            nhv.aav((int)3, (String)"SFComponentPveMastery", (String)("swapCooldownRemaining() " + n3 + "s is more than the " + n2 + "s cooldown - this PC's clock disagrees with the server's; leaving the answer to the server"));
            return 0;
        }
        return n3 > 0 ? n3 : 0;
    }

    private static String emn(int n) {
        if (n >= 3600) {
            int n2 = n / 3600;
            int n3 = n % 3600 / 60;
            return n3 > 0 ? n2 + "h " + n3 + "m" : n2 + "h";
        }
        if (n >= 60) {
            return n / 60 + "m " + n % 60 + "s";
        }
        return n + "s";
    }

    void bvv(boolean bl) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n = this.cinu;
        if (sFPveMasteryConfig == null || !qsz.elf((int)n) || n == this.enk(0)) {
            nhv.aav((int)5, (String)"SFComponentPveMastery", (String)("activateClicked() nothing to activate: config=" + (sFPveMasteryConfig != null) + " selected=" + n + " active=" + this.enk(0)));
            return;
        }
        if (this.vlp().aofz.obi()) {
            nhv.aav((int)3, (String)"SFComponentPveMastery", (String)"activateClicked() refused: in combat");
            this.vlo().aaa(hhp.akxx.ayf("mastery_swap_in_combat"), null, new kuw[]{cmbz}, null, cmbz, cmbz, null);
            return;
        }
        int n2 = this.aae(sFPveMasteryConfig);
        if (n2 > 0) {
            nhv.aav((int)3, (String)"SFComponentPveMastery", (String)("activateClicked() refused: cooldown " + n2 + "s"));
            this.vlo().aaa(hhp.akxx.aaa("mastery_swap_on_cooldown", new String[]{qto.emn(n2)}), null, new kuw[]{cmbz}, null, cmbz, cmbz, null);
            return;
        }
        if (!bl) {
            String string = hhp.akxx.aaa("mastery_swap_confirm_free", new String[]{qto.eni(n), "0", String.valueOf(7)});
            this.cmbw = this.vlo().aaa(string, null, new kuw[]{cmbx, cmby}, null, cmbx, cmby, this.cmca);
            return;
        }
        this.cho("mastery_swap " + n);
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, boolean bl) {
        ref ref2 = new ref(this, sFGuiDarkfall, n, new SFPoint(340, n2), bl, n);
        this.cmbu[n] = ref2;
        this.aal((SFComponent)ref2);
    }

    private void abm(int n, int n2, int n3) {
        int[][] nArray = qto.end(n);
        for (int i = 0; i < nArray.length; ++i) {
            for (int j = 0; j < nArray[i].length; ++j) {
                int n4 = nArray[i][j];
                if (n4 <= n2) continue;
                if (qsz.elt((int)n) && !qsz.fbh((int)n2) && 2 < n4) {
                    n4 = 2;
                }
                String string = qto.alv(n, n4);
                if (n4 > n3) {
                    this.cinl.bdx(hhp.akxx.aaa("mastery_next_unlock_blocked", new String[]{String.valueOf(n4), string, String.valueOf(n3)}));
                } else {
                    this.cinl.bdx(hhp.akxx.aaa("mastery_next_unlock_entry", new String[]{String.valueOf(n4), string}));
                }
                return;
            }
        }
        this.cinl.bdx(hhp.akxx.ayf("mastery_all_unlocked"));
    }

    private void aaa(int n, int n2, int n3, boolean bl, SFPveMasteryConfig sFPveMasteryConfig) {
        this.cini.bdx(hhp.akxx.ayf("mastery_alterations_caption"));
        this.cinj.bdx(hhp.akxx.ayf(bl ? "mastery_active_note" : "mastery_preview_note"));
        if (sFPveMasteryConfig == null || !qsz.elf((int)n)) {
            return;
        }
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(n);
        String string = this.vlp().aofz.ylj();
        for (int i = 0; i < this.cinm.length; ++i) {
            qsx qsx2;
            qsx qsx3 = qsx2 = i < qsxArray.length ? qsxArray[i] : null;
            if (qsx2 == null) {
                this.cinm[i].bdx("");
                this.cino[i].bdx("");
                this.cinn[i].bew(true);
                this.aae(i, 0.0f, 1.0f);
                continue;
            }
            String string2 = qsx2.vjb();
            if (string2 != null && string2.length() > 0) {
                this.cinn[i].bew(false);
                this.cinn[i].aag(new nkh(new SFSize(64, 64), string2, true));
                this.cinn[i].abw(n2 >= qsx2.vja() ? cily : cimb);
            } else {
                this.cinn[i].bew(true);
            }
            int n4 = qsx2.ekq(n2);
            int n5 = qsx2.ekq(qsz.aae((int)n, (int)qsx2.vjd(), (int)n2, (String)string));
            if (n2 >= qsx2.vja()) {
                this.cinm[i].bdx(hhp.akxx.aaa("mastery_alt_rank_label", new String[]{qto.aej(qsx2.vvb(), qsx2.getName()), String.valueOf(n5), String.valueOf(qsz.fbb((int)n))}));
                this.cino[i].bdx(n5 < n4 ? hhp.akxx.aaa("mastery_alt_rank_lowered", new String[]{String.valueOf(n4)}) : "");
            } else {
                this.cinm[i].bdx(qto.aej(qsx2.vvb(), qsx2.getName()));
                this.cino[i].bdx(hhp.akxx.aaa("mastery_unlocks_at", new String[]{String.valueOf(qsx2.vja())}));
            }
            this.acn(i, hhp.akxx.aaa("mastery_alt_rank_bar_title", new String[]{qto.aej(qsx2.vvb(), qsx2.getName())}));
            this.aae(i, n5, qsz.fbb((int)n));
        }
        this.cinq.bdx("");
        this.cinr.bdx("");
    }

    private void acn(int n, String string) {
        if (n < this.cinp.length && this.cinp[n] != null) {
            this.cinp[n].aaf((nlg)new nly(string));
        }
    }

    private void aae(int n, float f, float f2) {
        if (n >= this.cinp.length || this.cinp[n] == null) {
            return;
        }
        qto.aaa(this.cinp[n], f, f2);
    }

    public static void aaa(iuk iuk2, double d, double d2) {
        float f = (float)(d2 > 0.0 ? d2 : 1.0);
        iuk2.abh(0.0f, f + 1.0f);
        iuk2.abh(0.0f, f);
        iuk2.ahn(d);
    }

    static qsx aab(int n, int n2, SFPveMasteryConfig sFPveMasteryConfig) {
        if (sFPveMasteryConfig == null) {
            return null;
        }
        int n3 = qsz.alj((int)n, (int)n2);
        if (n3 < 0) {
            return null;
        }
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(n);
        for (int i = 0; i < qsxArray.length; ++i) {
            if (qsxArray[i].vjd() != n3) continue;
            return qsxArray[i];
        }
        return null;
    }

    static int[][] vln() {
        int[][] nArrayArray = new int[5][];
        for (int i = 1; i <= 5; ++i) {
            int[] nArray = new int[10];
            for (int j = 0; j < nArray.length; ++j) {
                nArray[j] = (i - 1) * 10 + 1 + j;
            }
            nArrayArray[i - 1] = nArray;
        }
        return nArrayArray;
    }

    static String enm(int n) {
        String string = qsz.eli((int)n);
        if (string == null || string.length() == 0) {
            return cinz;
        }
        return "gui//resources//mastery_buff_" + string.toLowerCase(Locale.ENGLISH) + "_aura.dds";
    }

    private static String bdb(float f) {
        float f2 = (float)Math.round(f * 1000.0f) / 10.0f;
        return (f2 == (float)Math.round(f2) ? String.valueOf((int)f2) : String.valueOf(f2)) + "%";
    }

    static String alu(int n, int n2) {
        qsx qsx2 = qto.aab(n, n2, SFGamelogicInfo.vlv());
        if (qsx2 != null && qsx2.vjb().length() > 0) {
            return qsx2.vjb();
        }
        if (qsz.elt((int)n) && (qsz.all((int)n, (int)n2) || qsz.aln((int)n, (int)n2))) {
            return qto.enm(n);
        }
        if (!qsz.alk((int)n, (int)n2)) {
            return cinz;
        }
        int n3 = qsz.alj((int)n, (int)n2);
        if (n3 >= 0 && n3 < ciny.length) {
            return ciny[n3];
        }
        return cimz;
    }

    static String alv(int n, int n2) {
        if (qsz.all((int)n, (int)n2)) {
            return hhp.akxx.ayf("mastery_node_aura");
        }
        qsx qsx2 = qto.aab(n, n2, SFGamelogicInfo.vlv());
        if (qsx2 == null) {
            return hhp.akxx.aaa("mastery_node_level", new String[]{String.valueOf(n2)});
        }
        if (n2 == qsx2.vja()) {
            return qto.aej(qsx2.vvb(), qsx2.getName());
        }
        return hhp.akxx.aaa("mastery_node_rank_name", new String[]{qto.aej(qsx2.vvb(), qsx2.getName()), String.valueOf(qsx2.ekq(n2))});
    }

    static int alw(int n, int n2) {
        if (qsz.all((int)n, (int)n2)) {
            return 0;
        }
        qsx qsx2 = qto.aab(n, n2, SFGamelogicInfo.vlv());
        if (qsx2 == null || n2 == qsx2.vja()) {
            return 0;
        }
        return qsx2.ekq(n2);
    }

    static String alx(int n, int n2) {
        qsx qsx2;
        qsx qsx3 = qsx2 = qsz.all((int)n, (int)n2) ? null : qto.aab(n, n2, SFGamelogicInfo.vlv());
        if (qsx2 == null || n2 == qsx2.vja()) {
            return qto.alv(n, n2);
        }
        return qto.aej(qsx2.vvb(), qsx2.getName());
    }

    static String aab(int n, int n2, int n3, SFPveMasteryConfig sFPveMasteryConfig) {
        if (qsz.all((int)n, (int)n2)) {
            return hhp.akxx.aaa("mastery_node_desc_aura_grant", new String[]{hhp.akxx.ayf(qsz.els((int)n)), qto.bdb(qsz.alm((int)n, (int)2)), hhp.akxx.ayf(qsz.elr((int)n)), qto.bdb(qsz.elp((int)n)), String.valueOf(50)});
        }
        qsx qsx2 = qto.aab(n, n2, sFPveMasteryConfig);
        if (qsx2 == null) {
            if (qsz.elt((int)n) && qsz.aln((int)n, (int)n2)) {
                float f = qsz.alm((int)n, (int)n2);
                boolean bl = f >= qsz.elp((int)n);
                return hhp.akxx.aaa(bl ? "mastery_node_desc_aura_step_capped" : "mastery_node_desc_aura_step", new String[]{qto.bdb(qsz.elu((int)n)), qto.bdb(f), hhp.akxx.ayf(qsz.elr((int)n))});
            }
            return "";
        }
        if (n2 == qsx2.vja()) {
            return qto.aej(qsx2.vvc(), qsx2.getDescription());
        }
        int n4 = qsx2.ekq(n2);
        return hhp.akxx.aaa("mastery_node_desc_rank", new String[]{String.valueOf(n4), String.valueOf(qsz.fbb((int)n)), qto.aej(qsx2.enf(n4), qsx2.ekp(n4))});
    }

    static String aej(String string, String string2) {
        String string3 = hhp.akxx.ayf(string);
        return string.equals(string3) ? string2 : string3;
    }

    static String aad(String[] stringArray, int n) {
        String string;
        String string2 = string = n >= 0 && n < stringArray.length ? stringArray[n] : null;
        if (string == null) {
            return "";
        }
        String string3 = hhp.akxx.ayf(string);
        return string.equals(string3) ? "" : string3;
    }

    static String eri(int n) {
        String string;
        String string2 = string = n >= 0 && n < ckqm.length ? ckqm[n] : null;
        if (string == null) {
            return "";
        }
        String string3 = hhp.akxx.ayf(string);
        return string.equals(string3) ? "" : string3;
    }

    static String erj(int n) {
        return "s_" + qsz.eli((int)n) + " Skills";
    }

    void erk(int n) {
        int n2;
        ngx ngx2;
        if (!this.Initialized) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        ngx ngx3 = sFListItemTree != null && qsz.elf((int)n) ? sFListItemTree.brf(qto.erj(n)) : null;
        ArrayList<ngx> arrayList = new ArrayList<ngx>();
        ngx ngx4 = ngx2 = ngx3 != null ? sFListItemTree.aag(ngx3) : null;
        while (ngx2 != null) {
            if (!(ngx2 instanceof njq) || ((njq)ngx2).mjr()) {
                if (ngx2.getName() != null && ngx2.getName().endsWith(" Aura")) {
                    arrayList.add(0, ngx2);
                } else {
                    arrayList.add(ngx2);
                }
            }
            ngx2 = sFListItemTree.aah(ngx2);
        }
        ngx2 = new hsa[arrayList.size()];
        hsf[] hsfArray = new hsf[arrayList.size()];
        boolean bl = qsz.elt((int)n) && !qsz.fbh((int)this.foz(n));
        StringBuilder stringBuilder = new StringBuilder().append(n).append(bl ? ":locked" : ":open");
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            ngx2[n2] = hsa.cxo((int)((ngx)arrayList.get(n2)).getType());
            hsfArray[n2] = this.vlp().aofz.aag((hsa)ngx2[n2]);
            stringBuilder.append(':').append(hsfArray[n2] == null ? "-" : hsfArray[n2].aobr.toString());
        }
        if (stringBuilder.toString().equals(this.ckqq)) {
            return;
        }
        this.wbj();
        n2 = 350;
        for (int i = 0; i < arrayList.size(); ++i) {
            ngx ngx5 = ngx2[i];
            hsf hsf2 = hsfArray[i];
            boolean bl2 = bl && qto.aal((ngx)arrayList.get(i));
            reg reg2 = new reg(this, this.vlo(), null, new SFPoint(n2, this.ckqp), (hsa)ngx5, hsf2, true, true, bl2);
            reg2.ahm(44, 44);
            this.aal((SFComponent)reg2);
            this.ckqr.add(reg2);
            n2 += 50;
        }
        this.ckqq = stringBuilder.toString();
        this.aas(bl, n2);
        this.ckqo.bew(false);
    }

    private void wbj() {
        for (int i = 0; i < this.ckqr.size(); ++i) {
            iqg iqg2 = (iqg)this.ckqr.get(i);
            if (!iqg2.ouu()) continue;
            iqg2.ous();
        }
        this.ckqr.clear();
        this.ckqq = "";
        this.aas(false, 350);
    }

    private static boolean aal(ngx ngx2) {
        return ngx2 != null && ngx2.getName() != null && ngx2.getName().endsWith(" Aura");
    }

    private int foz(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !qsz.elf((int)n) || sFPveMasteryConfig.getLevelMpThresholds().length == 0) {
            return 0;
        }
        return sFPveMasteryConfig.getLevelForMp(this.enk(qto.emy(n)));
    }

    private void aas(boolean bl, int n) {
        if (!this.Initialized) {
            return;
        }
        if (this.cunm == null) {
            if (!bl) {
                return;
            }
            SFGuiDarkfall sFGuiDarkfall = this.vlo();
            this.cunm = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(n, this.ckqp), new SFSize(16, 14), sFGuiDarkfall.awvw, "");
            this.aal(this.cunm);
        }
        this.cunm.bew(!bl);
        if (!bl) {
            return;
        }
        int n2 = Math.max(16, 790 - n - 6);
        this.cunm.ahm(n2, 14);
        this.cunm.ahl(n + 6, this.ckqp + 15);
        this.cunm.bdx(hhp.akxx.aaa("mastery_aura_locked", new String[]{String.valueOf(2)}));
    }

    protected final SFGuiDarkfall vlo() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall vlp() {
        return this.vlo().mfz();
    }

    void vvg() {
        qua qua2 = ((SFGuiDarkfall)((Object)this.axfv)).cihu;
        if (!qua2.mfm()) {
            return;
        }
        SFComponent sFComponent = qua2.mfl().pcu();
        if (sFComponent instanceof qti) {
            ((qti)sFComponent).epp(this.cinu);
        }
    }
}

