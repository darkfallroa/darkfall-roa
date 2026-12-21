// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFStartingTownConfig;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFCursor$TYPE;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hib
extends jzh {
    boolean abf = false;
    public final kwy akzm = new kwz(hii.aldo, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final kyt akzn;
    public final kwy akzo;
    public final kyt akzp;
    public final kyt akzq;
    public final kwy akzr;
    boolean Initialized;
    public static final int akzs = 40;
    public static final int akzt = 314;
    public static final int akzu = 36;
    public static final int akzv = SFDarkfallConfig.bpja;
    public static final int akzw = SFDarkfallConfig.bpjb;
    public static final int akzx = 6;
    public static final int akzy = 4;
    public static final int akzz = 20;
    private int alaa;
    private int alab;
    public static nkh alac = new nkh(128, 64, "gui/cc_button_3p_middle.dds");
    public static nkh alad = new nkh(128, 32, "gui/character_creator/chr_cr_button_select_middle.dds");
    public static nkh alae = new nkh(256, 45, "gui/char_textfield_middle_back.dds");
    public static nkh alaf = new nkh(51, 45, "gui/char_textfield_cap_left.dds");
    public static nkh alag = new nkh(51, 45, "gui/char_textfield_cap_right.dds");
    private lay alah;
    hhr alai;
    public final kyt alaj;
    public final kwy alak;
    public final kyn alal;
    public final kyn alam;
    public final lem alan;
    private SFRectangle alao;
    private SFRectangle alap;
    public final lfg alaq;
    public final lfg alar;
    public final lfq alas;
    public final lfq alat;
    public final kwy alau;
    public final kwy alav;
    public final kwy alaw;
    public final kwy alax;
    public final kwy alay;
    public final kyt alaz;
    public final kwy alba;
    public final kwy albb;
    public final kwy albc;
    public final kwy cqzm;
    kdw albd;
    hiq albe;
    lfp albf;
    lfp albg;
    private niv dcm;
    private final ndk albh;
    private final kkv albi;
    public static nkh albj = new nkh(76, 41, "gui/character_creator/chr_cr_rotate_background_left.dds");
    public static nkh albk = new nkh(292, 41, "gui/character_creator/chr_cr_rotate_background_middle.dds");
    public static nkh albl = new nkh(73, 41, "gui/character_creator/chr_cr_rotate_background_right.dds");
    public static SFColorRGBA albm = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    public static nkh albn = new nkh(17, 41, "gui/character_creator/chr_cr_rotate_handle.dds");
    public static SFSize albo = new SFSize(320, 320);
    public final ldx albp;
    public final jzd albq;
    private final ndk albr;
    private final ndk albs;
    private static final kuw albt = new kuw(nfb.bqlc);
    private final ndk albu;

    public hib(hij hij2, lid lid2, ndk ndk2, SFSize sFSize) {
        super(hij2, lid2, sFSize);
        this.akzn = new kyt(this.akzm, this.awtk.awmg);
        this.akzo = new kwz(hii.aldh, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.akzp = new kyt(this.akzm, alac);
        this.akzq = new kyt(this.akzo, alad);
        this.akzr = new kwz(hii.aldg, hii.aldf, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.alaa = 100;
        this.alab = 32;
        this.alai = null;
        this.alaj = new kyt(this.akzm, alae);
        this.alak = new kxa(hii.aldo, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        nkh nkh2 = this.awtk.awne;
        nkh nkh3 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.alal = new kyn(laz.bbdj, this.akzr, nkh2, nkh3, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh4 = this.awtk.awne;
        nkh nkh5 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.alam = new kyn(laz.bbdj, this.akzr, nkh4, nkh5, 2, 2, this.awtk.awhm, this.awtk.awnh);
        this.alan = new lem(this.awym, this.awyq, this.alam, this.awyr, this.awtk.awru, this.awtk.awrt);
        this.alao = null;
        this.alap = null;
        this.alaq = new lfg(this.awyr, hii.aldr, false);
        this.alar = new lfg(this.awyr, hii.aldq, false);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.alas = new lfq(this.alaq, this.awwd, 8 + 22, 8, 8, 8, this.awtk.awjo);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.alat = new lfq(this.alar, this.awwd, 8, 8, 8 + 22, 8, this.awtk.awjo);
        this.alau = new kxa(hii.aldo, hii.aldf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.alav = new kxa(hii.aldi, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.alaw = new kxa(hii.aldj, hii.aldf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.alax = new kxa(hii.aldm, hii.aldf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.alay = new kxa(hii.aldn, hii.aldf, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.alaz = new kyt(this.alak, this.awtk.awmg);
        this.alba = new kwz(hii.aldp, hii.aldf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.albb = new kxa(hii.aldm, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.albc = new kxa(hii.aldn, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.cqzm = new kwz(hii.cqzn, jze.awly, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.albd = null;
        this.albe = null;
        this.dcm = new niv();
        this.albi = new kkv(0, 0, 0, 0, 0, 440, 0, 0, new SFComponentBorder$Section$STYLE[]{new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, hih.alcj, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, hih.aldb, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_TOP, hih.alco, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, hih.aldd, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, hih.alck, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_RIGHT_UPPER, hih.alda, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, hih.alcn, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_RIGHT_LOWER, hih.alcy, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, hih.alci, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, hih.alcr, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, hih.alcl, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, hih.alcp, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, hih.alch, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_LEFT_LOWER, hih.alcu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_LEFT, hih.alcm, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.SHOULDER_LEFT_UPPER, hih.alcw, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.albp = new ldx(this.awym, SFDimension.HORIZONTAL, albj, albk, albl, albm, albn, albo);
        this.albr = new hic(this);
        this.albs = new hid(this);
        this.albu = new hie(this);
        this.albh = ndk2;
        this.Initialized = true;
        this.albq = new jzd(this, "desktop", false);
        this.axln.aal(this.albq);
        hij2.bhj(true);
        hij2.bhk(true);
    }

    void cwp(int n) {
        if (n == 2564) {
            this.albg.bga(true);
            this.albf.bga(true);
        }
        etk etk2 = (etk)this.bcbv.bcar.btqa.atl(14341);
        etk2.cjw(n);
        etk2.aab(null);
        etk2.bfa(net.bpgp);
        this.bcbv.bcar.btqb.aah(etk2);
    }

    public void ayh(String string) {
        this.albd = this.aaa(string, null, new kuw[]{albt}, null, albt, albt, this.albs);
    }

    public void aaa(etd etd2) {
        switch (etd2.kor()) {
            case 14337: {
                this.lxb();
                this.lxa();
                this.lwz();
                this.aaa(new Object[]{((etm)etd2).agas}, 0);
                this.lwy();
                break;
            }
            case 14339: {
                this.aaa((eti)etd2);
                break;
            }
            case 14342: {
                this.aaa((etl)etd2);
                break;
            }
            case 14345: {
                this.aaa((eth)etd2);
                break;
            }
            default: {
                assert (false) : "Invalid Message Received: " + etd2.getClass().getName();
                break;
            }
        }
    }

    private void lwy() {
        this.bcbv.bcar.btqb.aah(fpr.aaf(this.bcbv.bcar.btqa, net.bpgp));
    }

    private void aaa(eth eth2) {
        this.ayh(eth2.agac);
    }

    private void aaa(etl etl2) {
        switch (etl2.ksg()) {
            case 1: {
                if (this.alah == null || !(this.alah instanceof hjb)) break;
                int n = etl2.ksf();
                ((hjb)this.alah).aaa(etl2.ksj());
                break;
            }
            case 2: {
                if (this.alah == null || !(this.alah instanceof hiz)) break;
                ((hiz)this.alah).ayk(SFDarkfallConstants.aau(etl2.ksh()));
                int n = etl2.ksh();
                if (n == 2) {
                    ((hiz)this.alah).bap(false);
                    break;
                }
                ((hiz)this.alah).bap(true);
                break;
            }
            case 3: {
                if (this.abf) {
                    // empty if block
                }
                this.albh.observeEvent();
                break;
            }
            case 5: {
                this.aac(new SFCursor(SFCursor$TYPE.ARROW));
                if (this.alah != null && this.alah instanceof hjb) {
                    ((hjb)this.alah).bam(true);
                } else if (this.alah != null && this.alah instanceof hiz) {
                    ((hiz)this.alah).bam(true);
                }
                if (this.alai == null) break;
                this.alai.bam(true);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void lwz() {
        if (SFDarkfallConfig.bpkv) {
            SFSize sFSize = this.axln.ovl();
            hig hig2 = new hig(this, 257);
            SFRectangle sFRectangle = new SFRectangle(200, sFSize.H - 36, this.alaa, this.alab);
            lfp lfp2 = new lfp((kbr)this, "", sFRectangle.getLocation(), sFRectangle.getSize(), SFControlButton$Mode.Click, this.alat, "QuickStart");
            lfp2.pti().aaa(true, hig2);
            this.albq.aal(lfp2);
        }
    }

    private void lxa() {
        SFSize sFSize = this.axln.ovl();
        SFRectangle sFRectangle = new SFRectangle(100, sFSize.H - 36, this.alaa, this.alab);
        lfp lfp2 = new lfp((kbr)this, "", sFRectangle.getLocation(), sFRectangle.getSize(), SFControlButton$Mode.Click, this.alas, nfa.bqdl.fjh());
        lfp2.pti().aaa(true, this.albu);
        this.albq.aal(lfp2);
    }

    private void lxb() {
        SFPoint sFPoint = new SFPoint(0, 0);
        SFSize sFSize = this.axln.ovl();
        SFComponentBorder sFComponentBorder = new SFComponentBorder(this, "LOLBORDER!", sFPoint, sFSize, this.albi);
        this.albq.aal(sFComponentBorder);
    }

    public void aaa(eti eti2) {
        this.lxc();
        this.lxb();
        this.lxa();
        this.lwz();
        switch (eti2.ksb()) {
            case 1: {
                this.lxf();
                return;
            }
            case 2: {
                this.aaa(eti2.ksa(), eti2.ksc());
                return;
            }
            case 3: {
                this.ahg(eti2.ksa());
                return;
            }
            case 4: {
                this.aab(eti2.ksa(), eti2.ksc());
                return;
            }
            case 5: {
                this.ahh(eti2.ksa());
                return;
            }
            case 9: {
                this.ahi(eti2.ksa());
                return;
            }
        }
        assert (false);
    }

    private void lxc() {
        int n;
        int n2 = this.albq.oxp().size();
        SFComponent[] sFComponentArray = new SFComponent[n2];
        for (n = 0; n < n2; ++n) {
            sFComponentArray[n] = (SFComponent)this.albq.oxp().get(n);
        }
        for (n = 0; n < sFComponentArray.length; ++n) {
            sFComponentArray[n].ous();
        }
    }

    public void lxd() {
        hif hif2 = new hif(this, 1051);
        int n = 441;
        int n2 = this.axln.ovl().H - 43;
        int n3 = (this.axln.ovl().W - n) / 2;
        if (this.axln.ovl().W <= 800) {
            n3 = 50;
        }
        SFPoint sFPoint = new SFPoint(n3, n2);
        ldp ldp2 = new ldp(this, null, sFPoint, new SFSize(441, 41), this.albp, 0.0, 1.0, false, 0.5, 0.1f, hif2);
        this.albq.aal(ldp2);
        hif2.aaa(ldp2);
    }

    public SFSize lxe() {
        return this.axln.ovl();
    }

    public static int aaa(hib hib2, nkh nkh2) {
        int n = hib2.axln.ovl().H - 40;
        return Math.min(n, nkh2.btxx.H);
    }

    public hhr aay(int n, boolean bl) {
        int n2 = this.axln.ovl().H - 36;
        int n3 = this.axln.ovl().W - 314;
        SFPoint sFPoint = new SFPoint(n3, n2);
        this.alai = new hhr(this, sFPoint, n, bl);
        return this.alai;
    }

    public void aaa(int n, kay kay2, SFPoint sFPoint, boolean bl) {
        SFPoint sFPoint2 = null;
        SFPoint sFPoint3 = null;
        if (sFPoint != null) {
            if (!bl) {
                sFPoint2 = this.alao.getLocation().newAdded(sFPoint);
                sFPoint3 = this.alap.getLocation().newAdded(sFPoint);
            } else {
                sFPoint2 = sFPoint;
                sFPoint3 = new SFPoint(sFPoint.X + 122, sFPoint.Y);
            }
        } else {
            sFPoint2 = this.alao.getLocation();
            sFPoint3 = this.alap.getLocation();
        }
        hig hig2 = new hig(this, n | 4);
        lfp lfp2 = new lfp((kbr)this, "", sFPoint3, this.alap.getSize(), SFControlButton$Mode.Click, this.alat, nfa.bqbf.fjh());
        lfp2.pti().aaa(true, hig2);
        kay2.aal(lfp2);
        hig2 = new hig(this, n | 5);
        lfp2 = new lfp((kbr)this, "", sFPoint2, this.alao.getSize(), SFControlButton$Mode.Click, this.alas, nfa.bqbg.fjh());
        lfp2.pti().aaa(true, hig2);
        kay2.aal(lfp2);
    }

    public void lxf() {
        SFSize sFSize = this.axln.ovl();
        hig hig2 = new hig(this, 257);
        SFRectangle sFRectangle = new SFRectangle(sFSize.W - 6 - this.alaa, sFSize.H - 4 - this.alab, this.alaa, this.alab);
        lfp lfp2 = new lfp((kbr)this, "", sFRectangle.getLocation(), sFRectangle.getSize(), SFControlButton$Mode.Click, this.alat, nfa.bqdm.fjh());
        lfp2.pti().aaa(true, hig2);
        this.albq.aal(lfp2);
        String string = nfa.bqbj.fjh();
        SFRectangle sFRectangle2 = new SFRectangle(0, 20, 10, 10);
        hhx hhx2 = new hhx(this, sFRectangle2, string);
        this.albq.aal(hhx2);
    }

    public void aaa(Object[] objectArray, int n) {
        SFSize sFSize = this.axln.ovl();
        this.alao = new SFRectangle(258, 465, 100, 32);
        this.alap = new SFRectangle(380, 465, 100, 32);
        assert (objectArray[0] instanceof adq) : "Not SFCharacterCreatorRaceConfig. Class = " + objectArray[0].getClass().getSimpleName();
        adq adq2 = (adq)objectArray[0];
        SFPoint sFPoint = new SFPoint(sFSize.W - hii.aldz.btxx.W, 0);
        hjb hjb2 = new hjb(this, sFPoint);
        this.albq.aal(hjb2);
        if (n == 3) {
            hjb2.bam(false);
        }
        hjb2.aaa(adq2);
        this.alah = hjb2;
    }

    public void ahg(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        SFSize sFSize = this.axln.ovl();
        SFPoint sFPoint = new SFPoint(sFSize.W - hii.aldz.btxx.W, 0);
        hiz hiz2 = new hiz(this, sFPoint);
        this.albq.aal(hiz2);
        if (n == 2) {
            hiz2.bap(false);
        } else {
            hiz2.bap(true);
        }
        hiz2.ayk(SFDarkfallConstants.aau(n));
        hiz2.bam(false);
        this.alah = hiz2;
    }

    public void aab(Object[] objectArray, int n) {
        SFSize sFSize = this.axln.ovl();
        nkh nkh2 = null;
        if (objectArray.length <= 2) {
            nkh2 = hii.alef;
        } else if (objectArray.length == 3) {
            nkh2 = hii.aleg;
        } else if (objectArray.length == 4) {
            nkh2 = hii.aleh;
        } else if (objectArray.length == 5) {
            nkh2 = hii.alei;
        } else if (objectArray.length >= 6) {
            nkh2 = hii.alej;
        }
        assert (nkh2 != null);
        SFPoint sFPoint = new SFPoint(sFSize.W - nkh2.btxx.W, 0);
        him him2 = new him(this, "", sFPoint, objectArray, nkh2);
        if (n != 5) {
            him2.bao(false);
        }
        this.albq.aal(him2);
    }

    public void ahh(Object[] objectArray) {
        Object object;
        String string = null;
        String string2 = null;
        int n = 0;
        int n2 = 0;
        if (objectArray != null) {
            n = (Integer)objectArray[2];
            n2 = (Integer)objectArray[3];
            for (int i = 0; i < objectArray.length; ++i) {
                if (!(objectArray[i] instanceof adu)) continue;
                object = (adu)objectArray[i];
                assert (object != null);
                if (((adu)object).ahk().intValue() == SFCharacterCreatorStateConstants.ato.intValue()) {
                    string = (String)((adu)object).ahj();
                    continue;
                }
                if (((adu)object).ahk().intValue() != SFCharacterCreatorStateConstants.atp.intValue()) continue;
                string2 = (String)((adu)object).ahj();
            }
            assert (string != null && string2 != null);
        }
        SFSize sFSize = this.axln.ovl();
        object = new SFPoint(sFSize.W - hii.aldz.btxx.W, 0);
        this.albe = new hiq(this, (SFPoint)object);
        this.albq.aal(this.albe);
        if (string != null && string2 != null) {
            this.albe.ayi(string);
            this.albe.ayj(string2);
            this.albe.aaa(this.dcm);
            this.albe.cwr(n);
            this.albe.cws(n2);
        }
    }

    public void ahi(Object[] objectArray) {
        SFStartingTownConfig sFStartingTownConfig = (SFStartingTownConfig)objectArray[0];
        Integer n = (Integer)objectArray[1];
        hjd hjd2 = new hjd(this, sFStartingTownConfig, n);
        this.alah = hjd2;
        this.albq.aal(this.alah);
        this.alah.owt();
        hjd2.lxx();
    }

    public final kyt lxg() {
        assert (this.Initialized);
        return this.akzn;
    }

    @Override
    protected void lxh() {
        assert (this.Initialized);
        super.lxh();
        this.Initialized = false;
    }

    protected boolean lxi() {
        return true;
    }

    protected boolean lxj() {
        return true;
    }

    public ndk lxk() {
        return this.albr;
    }

    @Override
    protected void lxl() {
        this.otd();
    }

    @Override
    protected void lxm() {
        nsf.sum().shutdown();
    }

    public hig cwq(int n) {
        return new hig(this, n);
    }

    @Override
    protected koo lxn() {
        return this.albq;
    }
}

