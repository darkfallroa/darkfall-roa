// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jfc
extends jgg
implements jzv {
    final lev atoy;
    final laz atoz;
    private List apbk = ner.rzj();
    protected List atpa = ner.rzj();
    protected jeb atpb;
    protected jeb atpc;
    protected jeb atpd;
    protected jeb atpe;
    protected jeb atpf;
    protected jeb ckmn;
    protected jeb cvfw;
    protected jeb atpg;
    protected jeb atph;
    private jeb atpi;
    protected kyo atpj;
    private jfu clnt;
    private lfp clnu;
    private lfp clnv;
    private kyo clnw;
    private static final int atpk = 32;
    private static final int atpl = -1;
    private int atpm;
    private final int atpn;
    int atpo;
    int atpp;
    final int atpq;
    private boolean Initialized;
    private final ndk atpr = new jfd(this);
    private final ndk atps = new jfm(this);
    private static Comparator atom = new jfp();
    private static Comparator atpt = new jfq();
    private static Comparator atpu = new jfr();
    private static Comparator atpv = new jfs();
    private static Comparator ckmo = new jft();
    private static Comparator cvfx = new jfe();
    private static Comparator atpw = new jff();
    private static Comparator atpx = new jfg();
    private static Comparator atpy = new jfh();

    public jfc(SFGuiDarkfall sFGuiDarkfall, String string, int n, SFPoint sFPoint, SFSize sFSize, int n2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atpn = n;
        this.atpq = n2;
        String string2 = n2 == 0 ? nfb.brlw.fjh() : nfb.brlv.fjh();
        kyp kyp2 = new kyp(new kbp("Arial", 9, 800, false), jze.awkw, jze.awkw.newShiftedBy(this.amkp.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, this.amkp.awtk.awnk);
        kyo kyo2 = new kyo(sFGuiDarkfall, null, new SFPoint(10, 5), new SFSize(300, 30), kyp2, string2);
        this.aal(kyo2);
        int n3 = this.ovt() - 44;
        int n4 = n3 - 58;
        int n5 = n4 - 28;
        this.clnv = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n3, 4), new SFSize(24, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, ">");
        this.clnv.pti().aaa(true, new jfn(this));
        this.aal(this.clnv);
        this.clnu = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n5, 4), new SFSize(24, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "<");
        this.clnu.pti().aaa(true, new jfo(this));
        this.aal(this.clnu);
        this.clnw = new kyo(sFGuiDarkfall, null, new SFPoint(n4, 8), new SFSize(54, 24), kyp2, "");
        this.aal(this.clnw);
        this.amh(0, 1);
        this.atoy = new lev((kbr)sFGuiDarkfall, null, new SFPoint(8, 35), new SFSize(this.ovt() - 16, 280), sFGuiDarkfall.axaf);
        this.aal(this.atoy);
        lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.atoz = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(740, 0), lbb2);
        this.atoy.pvk().ouf().aaa(this.atoz);
        this.aac(sFGuiDarkfall);
        kyp kyp3 = new kyp(this.amkp.awtk.awja, jze.awkw, jze.awkw.newShiftedBy(this.amkp.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.amkp.awtk.awnk);
        this.atpj = new kyo(sFGuiDarkfall, null, new SFPoint(0, 150), new SFSize(this.ovt(), 30), kyp3, nfb.brlu.fjh());
        this.aal(this.atpj);
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
    }

    public void aaa(ipi ipi2, jfu jfu2, Float f, String string, long l, String string2, int n) {
        int n2 = 31;
        if (ipi2 != null && this.atoz != null) {
            jfw jfw2 = new jfw(this.nvk(), null, new SFPoint(0, this.apbk.size() * 31 + 20), new SFSize(this.atpm, 32), ipi2, jfu2, this.atpn, f.floatValue(), string, l, string2, n);
            this.atoz.aal(jfw2);
            this.apbk.add(jfw2);
            this.atoz.ahm(this.atoz.ovt(), this.apbk.size() * 31 + 20);
            if (this.atoz.oxp().size() > 1) {
                this.atoz.aab((SFComponent)jfw2, 1);
            }
            if (this.atpi != null) {
                this.aaa((jeb)null);
                this.nup();
            }
            this.atoz.ahl(this.atpo, this.atpp);
            this.atpj.bew(true);
        }
    }

    public void aaa(jfu jfu2) {
        this.clnt = jfu2;
    }

    void ete(int n) {
        if (this.clnt != null) {
            this.clnt.aak(this.atpq == 0, n);
        }
    }

    public void amh(int n, int n2) {
        boolean bl = n2 > 1;
        this.clnu.bew(!bl);
        this.clnv.bew(!bl);
        this.clnw.bew(!bl);
        if (!bl) {
            return;
        }
        this.clnw.bdy(n + 1 + "/" + n2);
        this.clnu.bga(n <= 0);
        this.clnv.bga(n >= n2 - 1);
    }

    public void wgp() {
        this.atpo = 0;
        this.atpp = 0;
        this.atoz.ahl(0, 0);
    }

    public void clear() {
        for (jfw jfw2 : this.apbk) {
            if (jfw2 == null) continue;
            jfw2.ous();
        }
        this.apbk.clear();
        this.atpj.bew(false);
    }

    protected void dbi(int n) {
        if (this.atoy.own()) {
            if (this.amkp.ozc()) {
                int n2 = Math.abs(n) * this.amkp.pac() * 16;
                int n3 = n2 * n;
                this.atoz.ddu(n3 + this.atoz.ovn());
            } else {
                int n4 = Math.abs(n) * this.amkp.pac() * 16;
                int n5 = n4 * n;
                this.atoz.ddv(this.atoz.ovo() + n5);
            }
        }
    }

    void nuo() {
        this.atpb.ddv(-this.atoz.ovo());
        this.atpc.ddv(-this.atoz.ovo());
        this.atpd.ddv(-this.atoz.ovo());
        if (this.atpe != null) {
            this.atpe.ddv(-this.atoz.ovo());
        }
        this.atpf.ddv(-this.atoz.ovo());
        this.ckmn.ddv(-this.atoz.ovo());
        this.cvfw.ddv(-this.atoz.ovo());
        this.atpg.ddv(-this.atoz.ovo());
        this.atph.ddv(-this.atoz.ovo());
    }

    private void aaa(jeb jeb2) {
        if (this.atpi != null) {
            this.atpi.atlq = false;
            this.atpi.nts();
        }
        this.atpi = jeb2;
    }

    void aab(jeb jeb2) {
        if (!jeb2.equals(this.atpi)) {
            jeb2.atlq = true;
            jeb2.ntt();
            this.aaa(jeb2);
        } else {
            jeb2.ntt();
        }
        if (jeb2 == this.atpb) {
            if (this.atpb.ntu() == 1) {
                Collections.sort(this.apbk, atom);
            } else if (this.atpb.ntu() == 2) {
                Collections.sort(this.apbk, atom);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.atpc) {
            if (this.atpc.ntu() == 1) {
                Collections.sort(this.apbk, atpt);
            } else if (this.atpc.ntu() == 2) {
                Collections.sort(this.apbk, atpt);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.atpd) {
            if (this.atpd.ntu() == 1) {
                Collections.sort(this.apbk, atpw);
            } else if (this.atpd.ntu() == 2) {
                Collections.sort(this.apbk, atpw);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.atpe) {
            if (this.atpe.ntu() == 1) {
                Collections.sort(this.apbk, atpx);
            } else if (this.atpe.ntu() == 2) {
                Collections.sort(this.apbk, atpx);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.atpf) {
            if (this.atpf.ntu() == 1) {
                Collections.sort(this.apbk, atpv);
            } else if (this.atpf.ntu() == 2) {
                Collections.sort(this.apbk, atpv);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.ckmn) {
            if (this.ckmn.ntu() == 1) {
                Collections.sort(this.apbk, ckmo);
            } else if (this.ckmn.ntu() == 2) {
                Collections.sort(this.apbk, ckmo);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.cvfw) {
            if (this.cvfw.ntu() == 1) {
                Collections.sort(this.apbk, cvfx);
            } else if (this.cvfw.ntu() == 2) {
                Collections.sort(this.apbk, cvfx);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.atpg) {
            if (this.atpg.ntu() == 1) {
                Collections.sort(this.apbk, atpy);
            } else if (this.atpg.ntu() == 2) {
                Collections.sort(this.apbk, atpy);
                Collections.reverse(this.apbk);
            }
        } else if (jeb2 == this.atph) {
            if (this.atph.ntu() == 1) {
                Collections.sort(this.apbk, atpu);
                this.mxv();
            } else if (this.atph.ntu() == 2) {
                Collections.sort(this.apbk, atpu);
                Collections.reverse(this.apbk);
            }
        } else {
            return;
        }
        this.mxv();
    }

    private void mxv() {
        int n = 20;
        for (jfw jfw2 : this.apbk) {
            jfw2.ddv(n);
            n += 31;
        }
    }

    private void nup() {
        this.atpb.nts();
        this.atpd.nts();
        this.atph.nts();
        this.atpc.nts();
        this.atpf.nts();
        this.ckmn.nts();
        this.cvfw.nts();
        this.atpg.nts();
    }

    private void aac(SFGuiDarkfall sFGuiDarkfall) {
        int n = 0;
        this.atpb = new jeb(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(200, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brmb.fjh());
        this.atoz.aal(this.atpb);
        this.atpa.add(this.atpb);
        this.atpb.pti().aaa(true, new jfi(this));
        this.atpc = new jeb(sFGuiDarkfall, null, new SFPoint(n += this.atpb.ovt(), 0), new SFSize(70, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brmc.fjh());
        this.atoz.aal(this.atpc);
        this.atpa.add(this.atpc);
        this.atpc.pti().aaa(true, new jfj(this));
        this.atpd = new jeb(sFGuiDarkfall, null, new SFPoint(n += this.atpc.ovt(), 0), new SFSize(145, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brma.fjh());
        this.atoz.aal(this.atpd);
        this.atpa.add(this.atpd);
        this.atpd.pti().aaa(true, new jfk(this));
        n += this.atpd.ovt();
        if (this.atpq != 1) {
            this.atpe = new jeb(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(145, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brlz.fjh());
            this.atoz.aal(this.atpe);
            this.atpa.add(this.atpe);
            this.atpe.pti().aaa(true, new jfl(this));
            n += this.atpe.ovt();
        }
        this.atpf = new jeb(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(154, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brmd.fjh());
        this.atoz.aal(this.atpf);
        this.atpa.add(this.atpf);
        this.atpf.pti().aaa(true, new qzv(this));
        this.ckmn = new jeb(sFGuiDarkfall, null, new SFPoint(n += this.atpf.ovt(), 0), new SFSize(110, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.ckmx.fjh());
        this.atoz.aal(this.ckmn);
        this.atpa.add(this.ckmn);
        this.ckmn.pti().aaa(true, new qzw(this));
        this.cvfw = new jeb(sFGuiDarkfall, null, new SFPoint(n += this.ckmn.ovt(), 0), new SFSize(60, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.cxta.fjh());
        this.atoz.aal(this.cvfw);
        this.atpa.add(this.cvfw);
        this.cvfw.pti().aaa(true, new rdk(this));
        this.atpg = new jeb(sFGuiDarkfall, null, new SFPoint(n += this.cvfw.ovt(), 0), new SFSize(160, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brmo.fjh());
        this.atoz.aal(this.atpg);
        this.atpa.add(this.atpg);
        this.atpg.pti().aaa(true, new rdl(this));
        this.atph = new jeb(sFGuiDarkfall, null, new SFPoint(n += this.atpg.ovt(), 0), new SFSize(340, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, nfb.brmp.fjh());
        this.atoz.aal(this.atph);
        this.atpa.add(this.atph);
        this.atph.pti().aaa(true, new sfp(this));
        this.atoz.ddx(20);
        this.atpm = n += this.atph.ovt();
        this.atoz.ddw(n);
        this.atoz.ouy().aaa(true, new sfq(this));
    }

    public boolean aaa(ipi ipi2, boolean bl) {
        if (!bl) {
            this.nvk().antn.aaa(this.nuq(), new SFSize(500, 300), this.atpq, ipi2);
            return false;
        }
        return true;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof ipi;
    }

    String nuq() {
        return this.atpq == 0 ? nfb.brly.fjh() : nfb.brlx.fjh();
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    private void bal(boolean bl) {
        this.atoz.ouy().aaa(bl, this.atpr);
    }
}

