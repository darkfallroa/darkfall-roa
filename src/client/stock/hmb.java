// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class hmb
extends kpb {
    private final lea aluw;
    private final ldh alux;
    private final lea aluy;
    private final lfb aluz;
    private final lfb alva;
    private final lfb crcp;
    private final lfb alvb;
    private final lfb alvc;
    private final lfb alvd;
    private final lfb alve;
    private final lea alvf;
    private final lea alvg;
    private final lfb crcq;
    private final lea alvh;
    private final lea alvi;
    private final lea alvj;
    private final lfb alvk;
    private final lfb alvl;
    private final lfb alvm;
    private final lfb alvo;
    private final lfb alvp;
    private final lfb alvq;
    private final lee alvr;
    private final lfb alvs;
    private final lfb alvt;
    private final lfb alvu;
    private final lfb alvw;
    private final lfb alvx;
    private final lfb cedq;
    private final lfb clqw;
    private final lfb clqx;
    final hoi alvy;
    private static final String[] crcr = new String[]{"se_telegraph_outline", "se_telegraph_fill"};
    private static final float crcs = 6.0f;
    private static final double crct = 3.0;
    String crcu = null;
    static long crcv = 0L;
    private final ndk crcw = new hmc(this);
    private final ndk alvz = new hmd(this);
    private final ndk alwa = new hme(this);
    private final ndk alwb = new hmf(this);
    private boolean Initialized;
    private static final int ciua = 0;
    private static final int ciub = 1;
    private static final int ciuc = 2;
    private static final int ciud = 3;
    private static final int ciuf = 4;
    private static final int ciym = 5;
    private static final int crcx = 6;
    private static final int ciyn = 7;
    private static final int ciyo = 5000;
    private final SFControlButton[] cjqr = new SFControlButton[7];
    private final List cjwv = ner.rzj();
    private final Map cjww = ner.rzk();
    private int ciah = 0;
    lez crcy;
    lez crcz;
    private final Map crda = new HashMap();
    private final Map crdb = new HashMap();
    private final Map crdc = new HashMap();
    private static int crdd = -1;
    private static hmb crde;

    static String aaa(hoi hoi2) {
        if (hoi2 == null) {
            return null;
        }
        return String.valueOf(hoi2.xsl().sss()) + "|" + String.valueOf(hoi2.xsm().sss()) + "|" + hoi2.xsn().ssl() + "|" + hoi2.xso().ssl();
    }

    public hmb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, hoi hoi2) {
        this(sFGuiDarkfall, string, sFPoint, n, sFGuiDarkfall.axau, hoi2);
    }

    private hmb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, kpe kpe2, hoi hoi2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, new SFSize(n, 1000), kpe2);
        int n2;
        int n3;
        int n32;
        int n4;
        int n5;
        this.alvy = hoi2;
        int n6 = kpe2.aznh.X;
        int n7 = kpe2.aznh.Y;
        int n8 = 31;
        int n9 = 10;
        int n10 = n8 + n9;
        int n11 = 140;
        int n12 = 1000;
        for (int i = 0; i < 7; ++i) {
            this.cjwv.add(ner.rzj());
        }
        String[] stringArray = new String[]{nfb.ckhp.fjh(), nfb.ckhq.fjh(), nfb.ckhr.fjh(), nfb.ckhs.fjh(), nfb.ckht.fjh(), nfb.ckhu.fjh(), nfb.cxlb.fjh()};
        int n13 = 16;
        int[] nArray = new int[7];
        int n14 = 0;
        for (n5 = 0; n5 < 7; ++n5) {
            nArray[n5] = this.axfv.aaa((kbp)sFGuiDarkfall.awyx.bbug.bapz, (String)stringArray[n5]).W + 16;
            n14 += nArray[n5];
        }
        n5 = n - kpe2.aznh.X * 2;
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        int n15 = 0;
        int n16 = 0;
        for (n4 = 0; n4 < 7; ++n4) {
            n32 = (n4 == n15 ? 0 : kpe2.azni.X) + nArray[n4];
            if (n4 > n15 && n16 + n32 > n5) {
                arrayList.add(new int[]{n15, n4 - n15});
                n15 = n4;
                n16 = nArray[n4];
                continue;
            }
            n16 += n32;
        }
        arrayList.add(new int[]{n15, 7 - n15});
        for (n15 = 0; n15 < arrayList.size(); ++n15) {
            int n17;
            int n18;
            int n19;
            n16 = ((int[])arrayList.get(n15))[0];
            n4 = ((int[])arrayList.get(n15))[1];
            n32 = 0;
            for (n19 = n16; n19 < n16 + n4; ++n19) {
                n32 += nArray[n19];
            }
            n19 = n5 - kpe2.azni.X * (n4 - 1) - n32;
            int n20 = 0;
            for (n18 = 0; n18 < n4; ++n18) {
                n17 = n19 * (n18 + 1) / n4 - n20;
                int n21 = n16 + n18;
                nArray[n21] = nArray[n21] + n17;
                n20 += n17;
            }
            n18 = kpe2.aznh.X;
            for (n17 = n16; n17 < n16 + n4; ++n17) {
                this.cjqr[n17] = this.aaa(sFGuiDarkfall, stringArray[n17], n18, n7, nArray[n17], n8, n17);
                n18 += nArray[n17] + kpe2.azni.X;
            }
            if (n15 >= arrayList.size() - 1) continue;
            n7 += n8 + kpe2.azni.Y;
        }
        n15 = n7 += n8 + n9;
        this.ciah = 2;
        this.aluw = new lea(this.axfv, null, new SFPoint(n6, n7), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mda(), false, 2, 100.0);
        this.abj(this.aluw);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqoh.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alux = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.mdd());
        this.abj(this.alux);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqoi.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.aluy = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdf(), false, 2, 0.1);
        this.abj(this.aluy);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqoj.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        lfa lfa2 = sFGuiDarkfall.awys;
        n32 = lfa2.bbse.btyc.W + lfa2.bbsf + n12;
        this.ciah = 4;
        this.alva = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdg(), nfb.bqok.fjh());
        this.abj(this.alva);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.aluz = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdi(), nfb.bqol.fjh());
        this.abj(this.aluz);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alvb = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n12 + 70, n8), lfa2, hoi2.mdh(), nfb.bqom.fjh());
        this.abj(this.alvb);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alvc = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdj(), nfb.bqon.fjh());
        this.abj(this.alvc);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alvd = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdk(), nfb.bqoo.fjh());
        this.abj(this.alvd);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alve = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdl(), nfb.bqop.fjh());
        this.abj(this.alve);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        this.alvf = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdm(), false, 2, 0.1);
        this.abj(this.alvf);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqor.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        this.alvg = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdn(), false, 2, 0.1);
        this.abj(this.alvg);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqos.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        this.crcq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xss(), nfb.cxky.fjh());
        this.abj(this.crcq);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alvh = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdo(), false, 2, 0.01);
        this.abj(this.alvh);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqot.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alvi = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdp(), false, 2, 0.01);
        this.abj(this.alvi);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqou.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alvj = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdq(), false, 2, 0.01);
        this.abj(this.alvj);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqov.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvk = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdr(), nfb.bqow.fjh());
        this.abj(this.alvk);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.crcp = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xst(), nfb.cxkx.fjh());
        this.abj(this.crcp);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.crcy = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, nfb.cxkz.fjh());
        this.crcy.bgn(sFGuiDarkfall.crhv.mfc());
        this.crcy.pti().aaa(true, new hmg(this, sFGuiDarkfall));
        this.abj(this.crcy);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvl = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mds(), nfb.bqox.fjh());
        this.abj(this.alvl);
        n6 = kpe2.aznh.X;
        this.ciah = 6;
        this.alvm = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdt(), nfb.bqoy.fjh());
        this.abj(this.alvm);
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xsu(), nfb.cxlc.fjh()));
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xsv(), nfb.cxld.fjh()));
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xsw(), nfb.cxle.fjh()));
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xsx(), nfb.cxlf.fjh()));
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xsy(), nfb.cxlg.fjh()));
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xsz(), nfb.cxlh.fjh()));
        this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xta(), nfb.cxly.fjh()));
        this.abj(new lee(this.axfv, null, new SFPoint(kpe2.aznh.X, n7 += n10), new SFSize(n11, n8), ((SFGuiDarkfall)this.axfv).axca, hoi2.xtc(), false));
        nra nra2 = hoi2.xtc();
        this.abj(new lca(this, this.axfv, null, new SFPoint(kpe2.aznh.X + n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, hmb.fky(nra2.sti()), nra2));
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvo = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - sFGuiDarkfall.awys.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), sFGuiDarkfall.awys, hoi2.mdb(), "Display FPS");
        this.abj(this.alvo);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvp = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - sFGuiDarkfall.awys.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), sFGuiDarkfall.awys, hoi2.mdc(), "Display Ping");
        this.abj(this.alvp);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvt = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdy(), nfb.bqpf.fjh());
        this.abj(this.alvt);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvu = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdz(), nfb.bqpg.fjh());
        this.abj(this.alvu);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        lfb lfb2 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mea(), "Show Durability in Inventory");
        this.abj(lfb2);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdv(), nfb.bqpc.fjh());
        this.abj(this.alvq);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.crcz = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, nfb.cxmo.fjh());
        this.crcz.bgn(sFGuiDarkfall.crii.xuw());
        this.crcz.pti().aaa(true, new lcb(this, sFGuiDarkfall));
        this.abj(this.crcz);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvs = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mdx(), nfb.bqpe.fjh());
        this.abj(this.alvs);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvr = new lee(this.axfv, null, new SFPoint(kpe2.aznh.X, n7 += n10), new SFSize(n11, n8), ((SFGuiDarkfall)this.axfv).axca, hoi2.mdw(), false);
        this.abj(this.alvr);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqpd.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvw = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mec(), nfb.bqpi.fjh());
        this.abj(this.alvw);
        n6 = kpe2.aznh.X;
        lfb lfb3 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.wex(), nfb.clim.fjh());
        this.abj(lfb3);
        n6 = kpe2.aznh.X;
        lfb lfb4 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xte(), nfb.cxmp.fjh());
        this.abj(lfb4);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        ldh ldh2 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsr());
        this.abj(ldh2);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxne.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        lfb lfb5 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xtf(), nfb.cxmq.fjh());
        this.abj(lfb5);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        ldh ldh3 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsl());
        this.abj(ldh3);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxmr.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        ldh ldh4 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsm());
        this.abj(ldh4);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxmt.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.abj(new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.xsn(), false, 2, 0.05));
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxms.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.abj(new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.xso(), false, 2, 0.05));
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxmv.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        lfb lfb6 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.uve(), "Display Damage and Healing Numbers");
        this.abj(lfb6);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        ldh ldh5 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsp());
        this.abj(ldh5);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxnc.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        ldh ldh6 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsq());
        this.abj(ldh6);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxnd.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        lfb lfb7 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mee(), "Display Party Waypoint HUD");
        this.abj(lfb7);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvx = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.mef(), nfb.bqpj.fjh());
        this.abj(this.alvx);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.cedq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.uvd(), nfb.cese.fjh());
        this.abj(this.cedq);
        n6 = kpe2.aznh.X;
        this.clqw = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.whi(), nfb.clsb.fjh());
        this.abj(this.clqw);
        n6 = kpe2.aznh.X;
        this.clqx = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.whj(), nfb.clsc.fjh());
        this.abj(this.clqx);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        lfb lfb8 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n32, n8), lfa2, hoi2.xtg(), nfb.cxla.fjh());
        this.abj(lfb8);
        n6 = kpe2.aznh.X;
        this.ciah = 5;
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(kpe2.aznh.X, n7 += n10), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bsor.fjh());
        this.abj(sFComponentText);
        n7 += n10;
        n6 = kpe2.aznh.X;
        SFGuiDarkfall sFGuiDarkfall2 = sFGuiDarkfall;
        for (SFTutorialTopics i : SFTutorialTopics.values()) {
            sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(kpe2.aznh.X, n7), new SFSize(n11, n8), sFGuiDarkfall.awvu, i.DisplayName.fjh());
            this.abj(sFComponentText);
            kwa kwa2 = new kwa(sFGuiDarkfall, null, 0, new SFPoint(kpe2.aznh.X + n11 + kpe2.azni.X, n7), new SFSize(n11, n8), sFGuiDarkfall.awvu, nfb.bsos.fjh());
            kwa2.ppt().aaa(true, new rtn(this, sFGuiDarkfall2, i));
            this.abj(kwa2);
            n7 += n10;
            n6 = kpe2.aznh.X;
        }
        kwa kwa2 = new kwa(sFGuiDarkfall, null, 0, new SFPoint(kpe2.aznh.X, n7), new SFSize(n11 * 2, n8), sFGuiDarkfall.awvu, nfb.bsot.fjh());
        kwa2.ppt().aaa(true, new rto(this));
        this.abj(kwa2);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.abj(new SFComponentText(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n12, n8), new kxa(sFGuiDarkfall.awtk.awin, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxlj.fjh()));
        n7 += n10;
        SFDocumentOptionsGui$HideBackgroundWindow[] objectArray = SFDocumentOptionsGui$HideBackgroundWindow.values();
        int nlgArray = objectArray.length;
        for (n3 = 0; n3 < nlgArray; ++n3) {
            SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow = objectArray[n3];
            if (sFDocumentOptionsGui$HideBackgroundWindow.isAlwaysHidden()) continue;
            this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n32, n8), lfa2, hoi2.aad(sFDocumentOptionsGui$HideBackgroundWindow), hmb.aaa(sFDocumentOptionsGui$HideBackgroundWindow)));
            n7 += n10;
        }
        qxr[] qxrArray = new qxr[]{sFGuiDarkfall.cjxj, sFGuiDarkfall.cjxh, sFGuiDarkfall.cjxi, sFGuiDarkfall.crig};
        nlg[] nlgArray2 = new nlg[]{nfb.cxlu, nfb.cxlv, nfb.cxlw, nfb.cxlx};
        for (n3 = 0; n3 < qxrArray.length; ++n3) {
            qxr qxr2 = qxrArray[n3];
            lez lez2 = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n32, n8), lfa2, nlgArray2[n3].fjh());
            lez2.bgn(!qxr2.vwh());
            lez2.pti().aaa(true, new rth(this, lez2, qxr2));
            this.crda.put(lez2, qxr2);
            this.abj(lez2);
            n7 += n10;
        }
        this.abj(new SFComponentText(this.axfv, null, new SFPoint(n6, n7), new SFSize(n12, n8), new kxa(sFGuiDarkfall.awtk.awin, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxlk.fjh()));
        n7 += n10;
        for (SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow : SFDocumentOptionsGui$HideBackgroundWindow.values()) {
            if (sFDocumentOptionsGui$HideBackgroundWindow.isAlwaysHidden()) continue;
            this.abj(new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n32, n8), lfa2, hoi2.aae(sFDocumentOptionsGui$HideBackgroundWindow), hmb.aaa(sFDocumentOptionsGui$HideBackgroundWindow)));
            n7 += n10;
        }
        for (n2 = 0; n2 < qxrArray.length; ++n2) {
            qxr qxr3 = qxrArray[n2];
            lez lez3 = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n32, n8), lfa2, nlgArray2[n2].fjh());
            lez3.bgn(qxr3.xvy());
            lez3.pti().aaa(true, new rti(this, lez3, qxr3));
            this.crdb.put(lez3, qxr3);
            this.abj(lez3);
            n7 += n10;
        }
        this.abj(new SFComponentText(this.axfv, null, new SFPoint(n6, n7), new SFSize(n12, n8), new kxa(sFGuiDarkfall.awtk.awin, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxll.fjh()));
        n7 += n10;
        for (n2 = 0; n2 < qxrArray.length; ++n2) {
            qxr qxr4 = qxrArray[n2];
            lez lez4 = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n32, n8), lfa2, nlgArray2[n2].fjh());
            lez4.bgn(qxr4.xvz());
            lez4.pti().aaa(true, new rtj(this, lez4, qxr4));
            this.crdc.put(lez4, qxr4);
            this.abj(lez4);
            n7 += n10;
        }
        n2 = this.ama(n15, n10);
        this.ekw(crdd >= 0 ? crdd : 0);
        crdd = -1;
        this.ahm(n, n2 + kpe2.aznh.Y);
    }

    static String fky(int n) {
        return nfb.cxli.aad(new nly(String.format("%,d", n))).fjh();
    }

    private static String aaa(SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow) {
        switch (sFDocumentOptionsGui$HideBackgroundWindow) {
            case Minimap: {
                return nfb.cxlm.fjh();
            }
            case StatusBar: {
                return nfb.cxln.fjh();
            }
            case WeaponBar: {
                return nfb.cxlp.fjh();
            }
            case PartyFrames: {
                return nfb.cxlo.fjh();
            }
            case Chat: {
                return nfb.cxlr.fjh();
            }
            case Description: {
                return nfb.cxls.fjh();
            }
            case MountStatusBar: {
                return nfb.cxlt.fjh();
            }
        }
        return nfb.cxlq.fjh();
    }

    private void abj(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.cjww.put(sFComponent, sFComponent.ovm());
        ((List)this.cjwv.get(this.ciah)).add(sFComponent);
    }

    private SFControlButton aaa(SFGuiDarkfall sFGuiDarkfall, String string, int n, int n2, int n3, int n4, int n5) {
        lfp lfp2 = new lfp(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyx, string);
        lfp2.pti().aaa(true, new rtk(this, n5));
        this.aal(lfp2);
        return lfp2;
    }

    private int ama(int n, int n2) {
        int n3 = n;
        for (int i = 0; i < 7; ++i) {
            Object object;
            ArrayList arrayList = ner.rzj();
            for (SFComponent sFComponent : (List)this.cjwv.get(i)) {
                object = ((SFPoint)this.cjww.get((Object)sFComponent)).Y;
                if (arrayList.contains(object)) continue;
                arrayList.add(object);
            }
            Collections.sort(arrayList);
            for (SFComponent sFComponent : (List)this.cjwv.get(i)) {
                object = (SFPoint)this.cjww.get(sFComponent);
                int n4 = arrayList.indexOf(((SFPoint)object).Y);
                SFPoint sFPoint = new SFPoint(((SFPoint)object).X, n + n4 * n2);
                this.cjww.put(sFComponent, sFPoint);
                sFComponent.ahl(sFPoint.X, sFPoint.Y);
                n3 = Math.max(n3, sFPoint.Y + n2);
            }
        }
        return n3;
    }

    void ekw(int n) {
        int n2;
        if (n < 0 || n >= 7) {
            return;
        }
        for (n2 = 0; n2 < 7; ++n2) {
            boolean bl = n2 == n;
            for (SFComponent sFComponent : (List)this.cjwv.get(n2)) {
                SFPoint sFPoint = (SFPoint)this.cjww.get(sFComponent);
                if (sFPoint == null) continue;
                sFComponent.ahl(bl ? sFPoint.X : sFPoint.X - 5000, sFPoint.Y);
            }
        }
        for (n2 = 0; n2 < 7; ++n2) {
            if (this.cjqr[n2] == null) continue;
            this.cjqr[n2].bgn(n2 == n);
        }
        this.psm();
    }

    public static void aan(SFGuiDarkfall sFGuiDarkfall) {
        hmb.aac(sFGuiDarkfall, 6);
    }

    public static void aao(SFGuiDarkfall sFGuiDarkfall) {
        hmb.aac(sFGuiDarkfall, 1);
    }

    private static void aac(SFGuiDarkfall sFGuiDarkfall, int n) {
        if (crde != null) {
            crde.ekw(n);
        } else {
            crdd = n;
        }
        if (!sFGuiDarkfall.ansp.mfm()) {
            sFGuiDarkfall.ansp.bay(true);
        }
        if (sFGuiDarkfall.ansp.mfm()) {
            sFGuiDarkfall.ansp.mfl().ovx();
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        crde = this;
        super.cnd();
        this.bal(true);
        this.map();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (crde == this) {
            crde = null;
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.map();
    }

    private void map() {
        for (Map.Entry entry : this.crda.entrySet()) {
            ((lez)entry.getKey()).bgn(!((qxr)entry.getValue()).vwh());
        }
        if (this.crcy != null) {
            this.crcy.bgn(((SFGuiDarkfall)this.axfv).crhv.mfc());
        }
        if (this.crcz != null) {
            this.crcz.bgn(((SFGuiDarkfall)this.axfv).crii.xuw());
        }
        for (Map.Entry entry : this.crdb.entrySet()) {
            ((lez)entry.getKey()).bgn(((qxr)entry.getValue()).xvy());
        }
        for (Map.Entry entry : this.crdc.entrySet()) {
            ((lez)entry.getKey()).bgn(((qxr)entry.getValue()).xvz());
        }
    }

    private void bal(boolean bl) {
        this.alvy.mdo().sqw().aaa(bl, this.alvz);
        this.alvy.mdp().sqw().aaa(bl, this.alwa);
        this.alvy.mdq().sqw().aaa(bl, this.alwb);
        hoi hoi2 = hmb.xsh();
        if (hoi2 != null) {
            if (bl) {
                this.crcu = hmb.aaa(hoi2);
            }
            hoi2.xsl().sqw().aaa(bl, this.crcw);
            hoi2.xsm().sqw().aaa(bl, this.crcw);
            hoi2.xsn().sqw().aaa(bl, this.crcw);
            hoi2.xso().sqw().aaa(bl, this.crcw);
        }
    }

    static hoi xsh() {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return null;
        }
        return SFGuiManagerDarkfall.aoff.mkz().anvb;
    }

    static boolean xsi() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return false;
        }
        SFVector3 sFVector3 = sFGuiManagerDarkfall.aofz.obb();
        if (sFVector3 == null) {
            return false;
        }
        boolean bl = false;
        for (String string : crcr) {
            int n = SFSpecialEffectConstants.ago(string);
            if (n <= 0) continue;
            gsk gsk2 = gsk.aaa(sFGuiManagerDarkfall.bcar.btqa, net.bpfw, n, net.bpgj, new SFVector3(sFVector3));
            gsk2.aal(sFGuiManagerDarkfall.bcan);
            gsk2.hjp = null;
            gsk2.SourceObjectGUID = null;
            gsk2.SourcePosition = new SFVector3(sFVector3);
            gsk2.SourceRotation = null;
            gsk2.Power = 1.0f;
            gsk2.PowerRadius = 6.0f;
            gsk2.Duration = 3.0;
            gsk2.ajtk = 58;
            sFGuiManagerDarkfall.bcar.btqb.aah(gsk2);
            bl = true;
        }
        return bl;
    }
}

