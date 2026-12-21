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
import spenefett.gui.darkfall.SFDocumentOptionsGui;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFGUID;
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
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, new SFSize(n, 1000), kpe2);
        int n2;
        int n3;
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
            n3 = (n4 == n15 ? 0 : kpe2.azni.X) + nArray[n4];
            if (n4 > n15 && n16 + n3 > n5) {
                arrayList.add(new int[]{n15, n4 - n15});
                n15 = n4;
                n16 = nArray[n4];
                continue;
            }
            n16 += n3;
        }
        arrayList.add(new int[]{n15, 7 - n15});
        for (n15 = 0; n15 < arrayList.size(); ++n15) {
            int n17;
            int n18;
            int n19;
            n16 = ((int[])arrayList.get(n15))[0];
            n4 = ((int[])arrayList.get(n15))[1];
            n3 = 0;
            for (n19 = n16; n19 < n16 + n4; ++n19) {
                n3 += nArray[n19];
            }
            n19 = n5 - kpe2.azni.X * (n4 - 1) - n3;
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
        this.abj((SFComponent)this.aluw);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqoh.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alux = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.mdd());
        this.abj((SFComponent)this.alux);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqoi.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.aluy = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdf(), false, 2, 0.1);
        this.abj((SFComponent)this.aluy);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqoj.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        lfa lfa2 = sFGuiDarkfall.awys;
        n3 = lfa2.bbse.btyc.W + lfa2.bbsf + n12;
        this.ciah = 4;
        this.alva = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdg(), nfb.bqok.fjh());
        this.abj((SFComponent)this.alva);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.aluz = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdi(), nfb.bqol.fjh());
        this.abj((SFComponent)this.aluz);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alvb = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n12 + 70, n8), lfa2, hoi2.mdh(), nfb.bqom.fjh());
        this.abj((SFComponent)this.alvb);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alvc = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdj(), nfb.bqon.fjh());
        this.abj((SFComponent)this.alvc);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alvd = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdk(), nfb.bqoo.fjh());
        this.abj((SFComponent)this.alvd);
        n6 = kpe2.aznh.X;
        this.ciah = 4;
        this.alve = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdl(), nfb.bqop.fjh());
        this.abj((SFComponent)this.alve);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        this.alvf = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdm(), false, 2, 0.1);
        this.abj((SFComponent)this.alvf);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqor.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        this.alvg = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdn(), false, 2, 0.1);
        this.abj((SFComponent)this.alvg);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqos.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        this.crcq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xss(), nfb.cxky.fjh());
        this.abj((SFComponent)this.crcq);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alvh = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdo(), false, 2, 0.01);
        this.abj((SFComponent)this.alvh);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqot.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alvi = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdp(), false, 2, 0.01);
        this.abj((SFComponent)this.alvi);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqou.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.alvj = new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.mdq(), false, 2, 0.01);
        this.abj((SFComponent)this.alvj);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqov.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvk = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdr(), nfb.bqow.fjh());
        this.abj((SFComponent)this.alvk);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.crcp = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xst(), nfb.cxkx.fjh());
        this.abj((SFComponent)this.crcp);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.crcy = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, nfb.cxkz.fjh());
        this.crcy.bgn(sFGuiDarkfall.crhv.mfc());
        this.crcy.pti().aaa(true, (ndm)new hmg(this, sFGuiDarkfall));
        this.abj((SFComponent)this.crcy);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvl = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mds(), nfb.bqox.fjh());
        this.abj((SFComponent)this.alvl);
        n6 = kpe2.aznh.X;
        this.ciah = 6;
        this.alvm = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdt(), nfb.bqoy.fjh());
        this.abj((SFComponent)this.alvm);
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xsu(), nfb.cxlc.fjh()));
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xsv(), nfb.cxld.fjh()));
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xsw(), nfb.cxle.fjh()));
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xsx(), nfb.cxlf.fjh()));
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xsy(), nfb.cxlg.fjh()));
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xsz(), nfb.cxlh.fjh()));
        this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xta(), nfb.cxly.fjh()));
        this.abj((SFComponent)new lee(this.axfv, null, new SFPoint(kpe2.aznh.X, n7 += n10), new SFSize(n11, n8), ((SFGuiDarkfall)((Object)this.axfv)).axca, hoi2.xtc(), false));
        nra nra2 = hoi2.xtc();
        this.abj((SFComponent)new lca(this, this.axfv, null, new SFPoint(kpe2.aznh.X + n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, hmb.fky(nra2.sti()), nra2));
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvo = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - sFGuiDarkfall.awys.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), sFGuiDarkfall.awys, hoi2.mdb(), "Display FPS");
        this.abj((SFComponent)this.alvo);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvp = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - sFGuiDarkfall.awys.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), sFGuiDarkfall.awys, hoi2.mdc(), "Display Ping");
        this.abj((SFComponent)this.alvp);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvt = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdy(), nfb.bqpf.fjh());
        this.abj((SFComponent)this.alvt);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvu = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdz(), nfb.bqpg.fjh());
        this.abj((SFComponent)this.alvu);
        n6 = kpe2.aznh.X;
        this.ciah = 3;
        lfb lfb2 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mea(), "Show Durability in Inventory");
        this.abj((SFComponent)lfb2);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdv(), nfb.bqpc.fjh());
        this.abj((SFComponent)this.alvq);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.crcz = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, nfb.cxmo.fjh());
        this.crcz.bgn(sFGuiDarkfall.crii.xuw());
        this.crcz.pti().aaa(true, (ndm)new lcb(this, sFGuiDarkfall));
        this.abj((SFComponent)this.crcz);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvs = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mdx(), nfb.bqpe.fjh());
        this.abj((SFComponent)this.alvs);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvr = new lee(this.axfv, null, new SFPoint(kpe2.aznh.X, n7 += n10), new SFSize(n11, n8), ((SFGuiDarkfall)((Object)this.axfv)).axca, hoi2.mdw(), false);
        this.abj((SFComponent)this.alvr);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bqpd.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.alvw = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mec(), nfb.bqpi.fjh());
        this.abj((SFComponent)this.alvw);
        n6 = kpe2.aznh.X;
        lfb lfb3 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.wex(), nfb.clim.fjh());
        this.abj((SFComponent)lfb3);
        n6 = kpe2.aznh.X;
        lfb lfb4 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xte(), nfb.cxmp.fjh());
        this.abj((SFComponent)lfb4);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        ldh ldh2 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsr());
        this.abj((SFComponent)ldh2);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxne.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        lfb lfb5 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xtf(), nfb.cxmq.fjh());
        this.abj((SFComponent)lfb5);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        ldh ldh3 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsl());
        this.abj((SFComponent)ldh3);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxmr.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        ldh ldh4 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsm());
        this.abj((SFComponent)ldh4);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxmt.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.abj((SFComponent)new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.xsn(), false, 2, 0.05));
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxms.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 1;
        this.abj((SFComponent)new lea(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axca, hoi2.xso(), false, 2, 0.05));
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxmv.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        lfb lfb6 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.uve(), "Display Damage and Healing Numbers");
        this.abj((SFComponent)lfb6);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        ldh ldh5 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsp());
        this.abj((SFComponent)ldh5);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxnc.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        ldh ldh6 = new ldh(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n11, n8), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, hoi2.xsq());
        this.abj((SFComponent)ldh6);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n11 + kpe2.azni.X, n7), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.cxnd.fjh());
        this.abj(sFComponentText);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        lfb lfb7 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mee(), "Display Party Waypoint HUD");
        this.abj((SFComponent)lfb7);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.alvx = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.mef(), nfb.bqpj.fjh());
        this.abj((SFComponent)this.alvx);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        this.cedq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.uvd(), nfb.cese.fjh());
        this.abj((SFComponent)this.cedq);
        n6 = kpe2.aznh.X;
        this.clqw = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.whi(), nfb.clsb.fjh());
        this.abj((SFComponent)this.clqw);
        n6 = kpe2.aznh.X;
        this.clqx = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.whj(), nfb.clsc.fjh());
        this.abj((SFComponent)this.clqx);
        n6 = kpe2.aznh.X;
        this.ciah = 0;
        lfb lfb8 = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7 += n10), new SFSize(n3, n8), lfa2, hoi2.xtg(), nfb.cxla.fjh());
        this.abj((SFComponent)lfb8);
        n6 = kpe2.aznh.X;
        this.ciah = 5;
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(kpe2.aznh.X, n7 += n10), new SFSize(n12, n8), sFGuiDarkfall.awvu, nfb.bsor.fjh());
        this.abj(sFComponentText);
        n7 += n10;
        n6 = kpe2.aznh.X;
        SFGuiDarkfall sFGuiDarkfall2 = sFGuiDarkfall;
        for (SFTutorialTopics sFTutorialTopics : SFTutorialTopics.values()) {
            sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(kpe2.aznh.X, n7), new SFSize(n11, n8), sFGuiDarkfall.awvu, sFTutorialTopics.DisplayName.fjh());
            this.abj(sFComponentText);
            kwa kwa22 = new kwa(sFGuiDarkfall, null, 0, new SFPoint(kpe2.aznh.X + n11 + kpe2.azni.X, n7), new SFSize(n11, n8), sFGuiDarkfall.awvu, nfb.bsos.fjh());
            kwa22.ppt().aaa(true, (ndm)new rtn(this, sFGuiDarkfall2, sFTutorialTopics));
            this.abj((SFComponent)kwa22);
            n7 += n10;
            n6 = kpe2.aznh.X;
        }
        kwa kwa3 = new kwa(sFGuiDarkfall, null, 0, new SFPoint(kpe2.aznh.X, n7), new SFSize(n11 * 2, n8), sFGuiDarkfall.awvu, nfb.bsot.fjh());
        kwa3.ppt().aaa(true, (ndm)new rto(this));
        this.abj((SFComponent)kwa3);
        n6 = kpe2.aznh.X;
        this.ciah = 2;
        this.abj(new SFComponentText(this.axfv, null, new SFPoint(n6, n7 += n10), new SFSize(n12, n8), (kwy)new kxa(sFGuiDarkfall.awtk.awin, sjj.cwby, SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.MIDDLE), nfb.cxlj.fjh()));
        n7 += n10;
        for (SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow : SFDocumentOptionsGui.HideBackgroundWindow.values()) {
            if (hideBackgroundWindow.isAlwaysHidden()) continue;
            this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n3, n8), lfa2, hoi2.aad(hideBackgroundWindow), hmb.aaa(hideBackgroundWindow)));
            n7 += n10;
        }
        SFDocumentOptionsGui.HideBackgroundWindow[] hideBackgroundWindowArray = new qxr[]{sFGuiDarkfall.cjxj, sFGuiDarkfall.cjxh, sFGuiDarkfall.cjxi, sFGuiDarkfall.crig};
        nlg[] nlgArray = new nlg[]{nfb.cxlu, nfb.cxlv, nfb.cxlw, nfb.cxlx};
        for (int i = 0; i < hideBackgroundWindowArray.length; ++i) {
            SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow = hideBackgroundWindowArray[i];
            lez lez2 = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n3, n8), lfa2, nlgArray[i].fjh());
            lez2.bgn(!hideBackgroundWindow.vwh());
            lez2.pti().aaa(true, (ndm)new rth(this, lez2, (qxr)hideBackgroundWindow));
            this.crda.put(lez2, hideBackgroundWindow);
            this.abj((SFComponent)lez2);
            n7 += n10;
        }
        this.abj(new SFComponentText(this.axfv, null, new SFPoint(n6, n7), new SFSize(n12, n8), (kwy)new kxa(sFGuiDarkfall.awtk.awin, sjj.cwby, SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.MIDDLE), nfb.cxlk.fjh()));
        n7 += n10;
        for (SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow : SFDocumentOptionsGui.HideBackgroundWindow.values()) {
            if (hideBackgroundWindow.isAlwaysHidden()) continue;
            this.abj((SFComponent)new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n3, n8), lfa2, hoi2.aae(hideBackgroundWindow), hmb.aaa(hideBackgroundWindow)));
            n7 += n10;
        }
        for (n2 = 0; n2 < hideBackgroundWindowArray.length; ++n2) {
            SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow = hideBackgroundWindowArray[n2];
            lez lez3 = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n3, n8), lfa2, nlgArray[n2].fjh());
            lez3.bgn(hideBackgroundWindow.xvy());
            lez3.pti().aaa(true, (ndm)new rti(this, lez3, (qxr)hideBackgroundWindow));
            this.crdb.put(lez3, hideBackgroundWindow);
            this.abj((SFComponent)lez3);
            n7 += n10;
        }
        this.abj(new SFComponentText(this.axfv, null, new SFPoint(n6, n7), new SFSize(n12, n8), (kwy)new kxa(sFGuiDarkfall.awtk.awin, sjj.cwby, SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.MIDDLE), nfb.cxll.fjh()));
        n7 += n10;
        for (n2 = 0; n2 < hideBackgroundWindowArray.length; ++n2) {
            SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow = hideBackgroundWindowArray[n2];
            lez lez4 = new lez(this.axfv, null, new SFPoint(kpe2.aznh.X + n11 - lfa2.bbse.btyc.W, n7), new SFSize(n3, n8), lfa2, nlgArray[n2].fjh());
            lez4.bgn(hideBackgroundWindow.xvz());
            lez4.pti().aaa(true, (ndm)new rtj(this, lez4, (qxr)hideBackgroundWindow));
            this.crdc.put(lez4, hideBackgroundWindow);
            this.abj((SFComponent)lez4);
            n7 += n10;
        }
        this.ciah = 0;
        this.abj(LocalChatStyle.option((SFGuiDarkfall)((Object)this.axfv), this.alvy));
        this.ciah = 0;
        this.abj(LocalChatStyle.option((SFGuiDarkfall)((Object)this.axfv), this.alvy));
        this.ciah = 0;
        this.abj(LocalChatStyle.option((SFGuiDarkfall)((Object)this.axfv), this.alvy));
        this.abj(LocalChatStyle.combatHudOption((SFGuiDarkfall)((Object)this.axfv), this.alvy));
        n2 = this.ama(n15, n10);
        this.ekw(crdd >= 0 ? crdd : 0);
        crdd = -1;
        this.ahm(n, n2 + kpe2.aznh.Y);
    }

    static String fky(int n) {
        return nfb.cxli.aad(new nlg[]{new nly(String.format("%,d", n))}).fjh();
    }

    private static String aaa(SFDocumentOptionsGui.HideBackgroundWindow hideBackgroundWindow) {
        switch (rtl.crdn[hideBackgroundWindow.ordinal()]) {
            case 1: {
                return nfb.cxlm.fjh();
            }
            case 2: {
                return nfb.cxln.fjh();
            }
            case 3: {
                return nfb.cxlp.fjh();
            }
            case 4: {
                return nfb.cxlo.fjh();
            }
            case 5: {
                return nfb.cxlr.fjh();
            }
            case 6: {
                return nfb.cxls.fjh();
            }
            case 7: {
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
        lfp lfp2 = new lfp(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), SFControlButton.Mode.Toggle, sFGuiDarkfall.awyx, string);
        lfp2.pti().aaa(true, (ndm)new rtk(this, n5));
        this.aal((SFComponent)lfp2);
        return lfp2;
    }

    private int ama(int n, int n2) {
        int n3 = n;
        for (int i = 0; i < 7; ++i) {
            Integer n4;
            ArrayList arrayList = ner.rzj();
            for (SFComponent sFComponent : (List)this.cjwv.get(i)) {
                n4 = ((SFPoint)this.cjww.get((Object)sFComponent)).Y;
                if (arrayList.contains(n4)) continue;
                arrayList.add(n4);
            }
            Collections.sort(arrayList);
            for (SFComponent sFComponent : (List)this.cjwv.get(i)) {
                n4 = (SFPoint)this.cjww.get(sFComponent);
                int n5 = arrayList.indexOf(((SFPoint)n4).Y);
                SFPoint sFPoint = new SFPoint(((SFPoint)n4).X, n + n5 * n2);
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

    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        crde = this;
        super.cnd();
        this.bal(true);
        this.map();
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (crde == this) {
            crde = null;
        }
        super.cne();
        this.Initialized = false;
    }

    protected void lzv() {
        super.lzv();
        this.map();
    }

    private void map() {
        for (Map.Entry entry : this.crda.entrySet()) {
            ((lez)entry.getKey()).bgn(!((qxr)entry.getValue()).vwh());
        }
        if (this.crcy != null) {
            this.crcy.bgn(((SFGuiDarkfall)((Object)this.axfv)).crhv.mfc());
        }
        if (this.crcz != null) {
            this.crcz.bgn(((SFGuiDarkfall)((Object)this.axfv)).crii.xuw());
        }
        for (Map.Entry entry : this.crdb.entrySet()) {
            ((lez)entry.getKey()).bgn(((qxr)entry.getValue()).xvy());
        }
        for (Map.Entry entry : this.crdc.entrySet()) {
            ((lez)entry.getKey()).bgn(((qxr)entry.getValue()).xvz());
        }
    }

    private void bal(boolean bl) {
        this.alvy.mdo().sqw().aaa(bl, (ndm)this.alvz);
        this.alvy.mdp().sqw().aaa(bl, (ndm)this.alwa);
        this.alvy.mdq().sqw().aaa(bl, (ndm)this.alwb);
        hoi hoi2 = hmb.xsh();
        if (hoi2 != null) {
            if (bl) {
                this.crcu = hmb.aaa(hoi2);
            }
            hoi2.xsl().sqw().aaa(bl, (ndm)this.crcw);
            hoi2.xsm().sqw().aaa(bl, (ndm)this.crcw);
            hoi2.xsn().sqw().aaa(bl, (ndm)this.crcw);
            hoi2.xso().sqw().aaa(bl, (ndm)this.crcw);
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
            int n = SFSpecialEffectConstants.ago((String)string);
            if (n <= 0) continue;
            gsk gsk2 = gsk.aaa((ndj)sFGuiManagerDarkfall.bcar.btqa, (SFGUID)net.bpfw, (int)n, (SFGUID)net.bpgj, (SFVector3)new SFVector3(sFVector3));
            gsk2.aal(sFGuiManagerDarkfall.bcan);
            gsk2.hjp = null;
            gsk2.SourceObjectGUID = null;
            gsk2.SourcePosition = new SFVector3(sFVector3);
            gsk2.SourceRotation = null;
            gsk2.Power = 1.0f;
            gsk2.PowerRadius = 6.0f;
            gsk2.Duration = 3.0;
            gsk2.ajtk = 58;
            sFGuiManagerDarkfall.bcar.btqb.aah((Object)gsk2);
            bl = true;
        }
        return bl;
    }
}

