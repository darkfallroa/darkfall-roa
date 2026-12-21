// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

import java.awt.Color;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm$alignmentIcons;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentClanCreationForm
extends kuh {
    public kxb axxn;
    public SFGuiDarkfall anzq;
    private final int axxo = 20;
    private jdz axxp;
    private SFComponentText axxq;
    public kuz axxr;
    private kvo axxs;
    private lfp axxt;
    private lfp axwu;
    private static final String[] axxu = new String[]{nfb.bswe.fjh(), nfb.bswf.fjh(), nfb.bswg.fjh()};
    private static final String[] axxv = new String[]{nfb.bswh.fjh(), nfb.bswi.fjh()};
    private static final String[] axxw = new String[]{nfb.bswj.fjh(), nfb.bswk.fjh(), nfb.bswl.fjh()};
    private static final String[] axxx = new String[]{nfb.bswm.fjh(), nfb.bswn.fjh(), nfb.bswo.fjh()};
    public ndq axxy = new kfn(this);
    private ndq clhe = new kfo(this);
    public boolean clhf;
    private ndk axxz = new kfp(this);
    private ndk axya = new rci(this);

    public static String eso(int n) {
        switch (n) {
            case 1: {
                return new nmc("clan_create_error_already_creating").fjh();
            }
            case 2: {
                return new nmc("clan_create_error_already_in_clan").fjh();
            }
            case 3: {
                return new nmc("clan_create_error_invalid_name").fjh();
            }
            case 4: {
                return new nmc("clan_create_error_name_locked").fjh();
            }
            case 5: {
                return new nmc("clan_create_error_trial_account").fjh();
            }
            case 6: {
                return new nmc("clan_create_error_not_enough_gold").fjh();
            }
            case 7: {
                return new nmc("clan_create_error_name_taken").fjh();
            }
            case 8: {
                return new nmc("clan_create_error_newbie_protection").fjh();
            }
            case 10: {
                return new nmc("clan_create_error_tutorial_island").fjh();
            }
        }
        return new nmc("clan_create_error_generic").fjh();
    }

    public void bvj(boolean bl) {
        if (this.axwu != null) {
            this.axwu.bga(!bl);
        }
    }

    public SFComponentClanCreationForm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.anzq = sFGuiDarkfall;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new nkh(SFPoint.ZERO, new SFSize(512, 512), "gui/background/background2.dds", true, true));
        this.aal(kvo2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.anzq.mfz().aofz.oai();
        this.anzq.mfz().aofz.oah().aaa(true, this.axxy);
        this.anzq.mfz().aofz.wfg().aaa(true, this.clhe);
        this.pdz();
    }

    @Override
    public void cne() {
        super.cne();
        this.anzq.mfz().aofz.oah().aaa(false, this.axxy);
        this.anzq.mfz().aofz.wfg().aaa(false, this.clhe);
        this.bfn(false);
    }

    public void pdz() {
        this.axxp = kfa.aaj(this.anzq);
        this.axxp.abk(new SFPoint(this.ovt() / 2 - 16, this.ovu() / 2 - 16));
        this.aal(this.axxp);
        this.axxp.bmb();
    }

    public void pea() {
        if (this.axxp == null) {
            return;
        }
        this.axxp.stop();
        this.axxp.ous();
    }

    public void aaa(boolean bl, SFRaceAlliance sFRaceAlliance) {
        kwz kwz2 = new kwz(new kbp("Arial", 14, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        kwz kwz3 = new kwz(new kbp("Arial", 11, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        int n = this.ovl().W - 60;
        int n2 = 30;
        int n3 = 30;
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, new SFPoint(n2, 30), new SFSize(n, 40), kwz2, nfb.bryt.fjh());
        this.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, null, new SFPoint(n2, n3 += sFComponentText.ovu() + 20), new SFSize(n, 30), kwz3, nfb.bswd.fjh());
        this.aal(sFComponentText2);
        int n4 = 320;
        this.axxn = new kxb(this.anzq, null, new SFPoint((this.ovt() - n4) / 2, n3 += sFComponentText2.ovu()), new SFSize(n4, 22), this.anzq.awzt, 100, 100);
        this.axxn.barz.mvn();
        this.aal(this.axxn);
        SFComponentText sFComponentText3 = new SFComponentText(this.anzq, null, new SFPoint(n2, n3 += this.axxn.ovu() + 20), new SFSize(n, 30), kwz3, nfb.brzq.fjh());
        this.aal(sFComponentText3);
        int n5 = (this.ovt() + sFComponentText3.pqk()) / 2 + 10;
        this.aal(jdj.aaa(this.anzq, new SFPoint(n5, n3 + 10), new SFSize(14, 14), nfb.brzq.fjh(), bl ? axxu : axxv));
        this.axxr = new kuz(this.anzq, this.ovt(), new SFPoint(0, n3 += sFComponentText3.ovu()), sFRaceAlliance.getEligibleRaceTypesForClan(bl), true);
        this.aal(this.axxr);
        this.axxr.aay(sFRaceAlliance.getEligibleRaceTypesForClan(bl));
        SFComponentText sFComponentText4 = new SFComponentText(this.anzq, null, new SFPoint(n2, n3 += this.axxr.ovu() + 20), new SFSize(n, 30), kwz3, nfb.brzr.fjh());
        this.aal(sFComponentText4);
        int n6 = (this.ovt() + sFComponentText4.pqk()) / 2 + 10;
        this.aal(jdj.aaa(this.anzq, new SFPoint(n6, n3 + 10), new SFSize(14, 14), nfb.brzr.fjh(), bl ? axxw : axxx));
        SFComponentClanCreationForm$alignmentIcons sFComponentClanCreationForm$alignmentIcons = bl ? SFComponentClanCreationForm$alignmentIcons.Lawful : SFComponentClanCreationForm$alignmentIcons.Lawless;
        this.axxs = new kvp(this.anzq, "background sprite", new SFPoint((this.ovt() - 32) / 2, n3 += sFComponentText4.ovu()), null, new nkh(sFComponentClanCreationForm$alignmentIcons.ordinal() * 32, 0, 32, 32, "gui/clan_window/alignment_icons.dds"), sFComponentClanCreationForm$alignmentIcons.name(), this.anzq.axba);
        this.aal(this.axxs);
        this.aal(new SFComponentText(this.anzq, null, new SFPoint(n2, n3 += this.axxs.ovu() + 40), new SFSize(n, 30), kwz3, nfb.bswp.fjh()));
        this.axxt = new lfp(this.axfv, null, new SFPoint(this.ovt() - 130, this.ovu() - 45), new SFSize(100, 30), SFControlButton$Mode.Click, this.anzq.awyx, nfb.bqli.fjh());
        this.aal(this.axxt);
        this.axwu = new lfp((kbr)this.anzq, null, new SFPoint(this.axxt.ovn() - 115, this.axxt.ovo()), new SFSize(100, 30), SFControlButton$Mode.Click, this.anzq.awyx, nfb.bryt.fjh());
        this.aal(this.axwu);
        this.bfn(true);
    }

    public void bdb(String string) {
        kwz kwz2 = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(new Color(200, 0, 0)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.axxq = new SFComponentText(this.anzq, null, new SFPoint(30, 60), new SFSize(this.ovt() - 60, 40), kwz2, string);
        this.aal(this.axxq);
    }

    private void bfn(boolean bl) {
        if (this.axxt != null) {
            this.axxt.pti().aaa(bl, this.axya);
        }
        if (this.axwu != null) {
            this.axwu.pti().aaa(bl, this.axxz);
        }
    }
}

