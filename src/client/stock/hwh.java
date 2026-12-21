// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Objects;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFDocumentOptionsMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hwh
extends hwe
implements ndu {
    hrv aowb;
    private lft aowd;
    private lft aowe;
    private lft aowf;
    private lft aowg;
    private lft aowh;
    private sdf csfz;
    private int aowi;
    private static final int csga = 2;
    private static final int csgb = -2;
    private static final int csgc = 9;
    private static final String[] csgd = new String[]{"0000000000000000000000000000", "0000000000000000000000000000", "0000000001111111111000000000", "0000000111111111111100000000", "0000001111111111111111000000", "0000011111111111111111100000", "0000111111111111111111110000", "0001111111111111111111110000", "0001111111111111111111111000", "0001111111111111111111111000", "0011111111111111111111111100", "0011111111111111111111111100", "0011111111111111111111111100", "0011111111111111111111111100", "0011111111111111111111111100", "0011111111111111111111111100", "0011111111111111111111111100", "0011111111111111111111111100", "0001111111111111111111111000", "0001111111111111111111111000", "0000111111111111111111110000", "0000011111111111111111100000", "0000001111111111111111000000", "0000000111111111111110000000", "0000000011111111111100000000", "0000000000111111110000000000", "0000000000000000000000000000", "0000000000000000000000000000"};
    private rwa csge;
    private rwa csgf;
    private rwa csgg;
    private static final int csgh = 48;
    private static final int csgi = 14;
    kdw aowj = null;
    private final ndk aowk = new hwi(this);
    private final ndk aowl = new hwl(this);
    private static final kuw aowm = new kuw(nfb.bqla);
    private static final kuw aown = new kuw(nfb.bqlb);
    private static final kuw aowo = new kuw(nfb.bqlc);
    static final kuw clra = new kuw(nfb.cltb, false, true);
    private static final kuw clrb = new kuw(nfb.cltc);
    private final ndk aowp = new hwm(this);
    private final ndk aowq = new hwn(this);
    private final ndk aowr = new hwo(this);
    private final ndk aows = new hwp(this);
    private final ndk aowt = new hwq(this);
    private final ndk csgj = new hwr(this);
    private boolean Initialized;
    private final nki aowu = new nki(28, 28, "gui/border/minimap/ef_pvp_two.dds", "gui/border/minimap/ef_pvp_two.dds");
    private final nki aowv = new nki(28, 28, "gui/border/minimap/ef_pvp_one.dds", "gui/border/minimap/ef_pvp_one.dds");
    private final nki aoww = new nki(28, 28, "gui/border/minimap/ef_pvp_three.dds", "gui/border/minimap/ef_pvp_three.dds");
    private final nki aowx = new nki(28, 28, "gui/border/minimap/bindstone_recall_button.dds", "gui/border/minimap/bindstone_recall_button.dds");
    private final nki aowy = new nki(28, 28, "gui/border/minimap/capital_recall_button.dds", "gui/border/minimap/capital_recall_button.dds");
    private final nki aowz = new nki(28, 28, "gui/border/minimap/house_recall_button.dds", "gui/border/minimap/house_recall_button.dds");
    private final nki aoxa = new nki(28, 28, "gui/border/minimap/rune_book_button.dds", "gui/border/minimap/rune_book_button.dds");
    private nki aoxb;
    SFGuiDarkfall amkp;
    private static final int csgk = 40;
    private static final int csgl = 12;
    private static final nkh csgm = new nkh(128, 24, "gui/border/zone_plate.dds", true, true);
    private static final int csgn = 96;
    private static final int csgo = 22;
    private kay csgp;
    private SFComponentText csgq;
    nlg csgr;
    private sbs csgs;
    private int csgt;
    private boolean csgu;
    private boolean csgv;
    private boolean csgw;
    private final ndk csgx = new rvx(this);

    @Override
    public void lzj() {
        super.lzj();
        if (this.pcu() != null && this.pcu().own()) {
            return;
        }
        if (this.xyg() != null) {
            this.xyg().xrs();
        }
    }

    @Override
    protected void byk(boolean bl) {
        if (this.pcu() instanceof ire) {
            ((ire)this.pcu()).bzf(bl);
        }
        this.csgv = bl;
        if (this.csgs != null) {
            this.csgs.bzn(bl);
        }
    }

    private rds aaa(kwy kwy2, nlg nlg2) {
        return new rds(kwy2, nlg2.fjh());
    }

    private kdw whk() {
        SFGuiDarkfall sFGuiDarkfall = this.mqf();
        rds[] rdsArray = new rds[]{this.aaa(sFGuiDarkfall.clrf, nfb.clsn), this.aaa(sFGuiDarkfall.clrh, nfb.clso), this.aaa(sFGuiDarkfall.clri, nfb.clsp), this.aaa(sFGuiDarkfall.clrf, nfb.clsq), this.aaa(sFGuiDarkfall.clrg, nfb.clsr), this.aaa(sFGuiDarkfall.clrg, nfb.clss), this.aaa(sFGuiDarkfall.clri, nfb.clsp), this.aaa(sFGuiDarkfall.clri, nfb.clst), this.aaa(sFGuiDarkfall.clri, nfb.clsu), this.aaa(sFGuiDarkfall.clri, nfb.clsv), this.aaa(sFGuiDarkfall.clri, nfb.clsp), this.aaa(sFGuiDarkfall.clrf, nfb.clsw), this.aaa(sFGuiDarkfall.clri, nfb.clsx)};
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < rdsArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append("\n");
            }
            stringBuilder.append(rdsArray[i].clrz);
        }
        kuw[] kuwArray = new kuw[]{clra, clrb};
        return this.amkp.aaa(nfb.bswx.fjh(), stringBuilder.toString(), rdsArray, kuwArray, nfb.cltd.fjh(), false, null, clra, clrb, this.aowl, sFGuiDarkfall.clre);
    }

    final void cxy(int n) {
        if (this.mqf().mfz().aofz.obi()) {
            this.mqf().mfz().aaa(new nlg[]{nfb.bswv}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.amkp.aaa(nfb.bswv.fjh(), null, new kuw[]{aowo}, null, aowo, aowo, null);
            return;
        }
        int n2 = this.mqf().mfz().aofz.obz();
        if (n2 == n) {
            this.mqf().mfz().aaa(new nlg[]{nfb.bswu}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.amkp.aaa(nfb.bswu.fjh(), null, new kuw[]{aowo}, null, aowo, aowo, null);
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = this.mqf().mfz().aofz.oen();
        if (sFGamelogicInfo$TileRating == SFGamelogicInfo$TileRating.LAWFUL_VILLAGE || sFGamelogicInfo$TileRating == SFGamelogicInfo$TileRating.LAWLESS_VILLAGE) {
            this.mqf().mfz().aaa(new nlg[]{nfb.bsww}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.amkp.aaa(nfb.bsww.fjh(), null, new kuw[]{aowo}, null, aowo, aowo, null);
            return;
        }
        if (sFGamelogicInfo$TileRating == SFGamelogicInfo$TileRating.LAWFUL_PLAYER_CITY || sFGamelogicInfo$TileRating == SFGamelogicInfo$TileRating.LAWLESS_PLAYER_CITY) {
            this.mqf().mfz().aaa(new nlg[]{nfb.bsws}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.amkp.aaa(nfb.bsws.fjh(), null, new kuw[]{aowo}, null, aowo, aowo, null);
            return;
        }
        if (n2 == SFDarkfallConstants$PvpFlag.red.ordinal()) {
            this.mqf().mfz().aaa(new nlg[]{nfb.bswt}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.amkp.aaa(nfb.bswt.fjh(), null, new kuw[]{aowo}, null, aowo, aowo, null);
            return;
        }
        if (SFDarkfallConstants$PvpFlag.getFlag(n).isLawless()) {
            if (this.mqf().mfz().aofz.oen().equals((Object)SFGamelogicInfo$TileRating.CAPITAL_NPC) || this.mqf().mfz().aofz.oen().equals((Object)SFGamelogicInfo$TileRating.LAWFUL_NPC)) {
                this.mqf().mfz().aaa(new nlg[]{nfb.bsxa}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                this.amkp.aaa(nfb.bsxa.fjh(), null, new kuw[]{aowo}, null, aowo, aowo, null);
                return;
            }
            this.aowj = this.whk();
        } else {
            this.mqf().mfz().aad("pvp_attribute_set 0", null, "");
        }
    }

    public hwh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2, boolean bl, ndk ndk3, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anpg, new ked(sFGuiDarkfall.annr.amuh, sFGuiDarkfall.annr.amug), new hvc(nlg2), new kec(ndk2), new hvd(true), new hva(bl), new huz(ndk3));
        this.amkp = sFGuiDarkfall;
        this.aaf(SFDocumentOptionsGui$HideBackgroundWindow.Minimap);
        this.byi(true);
        this.aowd = new lft((kbr)this.amkp, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, this.aowu);
        this.aal(this.aowd);
        this.aowe = new lft((kbr)this.amkp, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, this.aowx);
        this.aal(this.aowe);
        this.csfz = new sdf(this.amkp, null, SFPoint.ZERO, new SFSize(this.aowe.ovt(), this.aowe.ovu()), 2, -2, 9);
        this.aal(this.csfz);
        this.aowf = new lft((kbr)this.amkp, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, this.aowy);
        this.aal(this.aowf);
        this.aowg = new lft((kbr)this.amkp, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, this.aowz);
        this.aal(this.aowg);
        this.aowg.bew(true);
        this.aowh = new lft((kbr)this.amkp, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, this.aoxa);
        this.aal(this.aowh);
        this.csge = new rwa(this, this.aowe, SFSkillConstants.vxt, csgd);
        this.csgf = new rwa(this, this.aowf, SFSkillConstants.vxu, csgd);
        this.csgg = new rwa(this, this.aowg, SFSkillConstants.vxy, null);
        this.aowb = this.amkp.mfz().aofz.aums.mmw();
        this.imx();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.imx();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.xyr();
        this.xyt();
        this.imx();
        this.mqi();
        this.xyq();
    }

    public void xyq() {
        if (this.csfz != null) {
            this.csfz.bzt(this.mqf().xui());
        }
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected hnc aaa(SFDocumentOptionsMap sFDocumentOptionsMap) {
        SFGuiDarkfall sFGuiDarkfall = this.mqf();
        Objects.requireNonNull(this.mqf().annr);
        return new hnd(sFGuiDarkfall, null, SFPoint.ZERO, 396, (hol)sFDocumentOptionsMap);
    }

    @Override
    protected nlg mqd() {
        return nfb.bqsh;
    }

    @Override
    protected SFDocumentOptionsMap mqe() {
        return this.mqf().anvb.mcw();
    }

    @Override
    public void lzu() {
        super.lzu();
        if (this.aowd != null && this.aowd.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            kdv kdv2 = this.mqf().cfuh;
            kdv kdv3 = this.mqf().cfun;
            kdv kdv4 = this.mqf().axbh;
            kdv kdv5 = this.mqf().axbt;
            if (this.aowi == SFDarkfallConstants$PvpFlag.blue.ordinal()) {
                kdv kdv6 = this.mqf().axbk;
                linkedList.add(new kdu(kdv6, nfb.cltk.fjh()));
                linkedList.add(new kdu(kdv6, nfb.cltl.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsh.fjh()));
                linkedList.add(new kdu(this.mqf().axbi, nfb.clte.fjh()));
                linkedList.add(new kdu(this.mqf().axbg, nfb.cltf.fjh()));
                linkedList.add(new kdu(kdv4, nfb.cltg.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsi.fjh()));
                linkedList.add(new kdu(this.mqf().axbi, nfb.cltn.fjh()));
                linkedList.add(new kdu(this.mqf().axbg, nfb.clto.fjh()));
                linkedList.add(new kdu(kdv4, nfb.cltp.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsj.fjh()));
                linkedList.add(new kdu(kdv3, nfb.cltq.fjh()));
                linkedList.add(new kdu(kdv3, nfb.clth.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsy.fjh()));
                linkedList.add(new kdu(kdv3, nfb.clsz.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsk.fjh()));
                linkedList.add(new kdu(kdv3, nfb.clti.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsl.fjh()));
                linkedList.add(new kdu(kdv3, nfb.cltr.fjh()));
            } else {
                kdv kdv7 = this.mqf().axbm;
                linkedList.add(new kdu(kdv7, nfb.clts.fjh()));
                linkedList.add(new kdu(kdv7, nfb.cltt.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsh.fjh()));
                linkedList.add(new kdu(kdv4, nfb.cltu.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsi.fjh()));
                linkedList.add(new kdu(kdv4, nfb.cltv.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsj.fjh()));
                linkedList.add(new kdu(kdv3, nfb.cltw.fjh()));
                linkedList.add(new kdu(kdv3, nfb.cltx.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsy.fjh()));
                linkedList.add(new kdu(kdv4, nfb.clta.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsk.fjh()));
                linkedList.add(new kdu(kdv3, nfb.clty.fjh()));
                linkedList.add(new kdu(kdv3, nfb.cltj.fjh()));
                linkedList.add(new kdu(kdv5, " "));
                linkedList.add(new kdu(kdv2, nfb.clsm.fjh()));
                linkedList.add(new kdu(kdv3, nfb.cltz.fjh()));
            }
            this.amkp.aaa(null, linkedList);
            return;
        }
        if (this.aowe != null && this.aowe.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.mqf().axba, new nmc("s_Bindstone Recall").fjh()));
            this.amkp.aaa(null, linkedList);
            return;
        }
        if (this.aowf != null && this.aowf.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.mqf().axba, new nmc("s_Capital Recall").fjh()));
            this.amkp.aaa(null, linkedList);
            return;
        }
        if (this.aowg != null && this.aowg.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.mqf().axba, new nmc("s_House Recall").fjh()));
            this.amkp.aaa(null, linkedList);
            return;
        }
        if (this.aowh != null && this.aowh.own()) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.mqf().axba, nfb.bsxb.fjh()));
            this.amkp.aaa(null, linkedList);
            return;
        }
    }

    void imx() {
        int n = 12;
        int n2 = this.ovu() - 40 + (38 - this.aowe.ovu()) / 2;
        this.aowe.ahl(n, n2);
        this.csfz.acx(new SFPoint(n, n2));
        this.aowf.ahl(n += this.aowe.ovt() + 5, n2);
        n += this.aowf.ovt() + 5;
        hsa hsa2 = hsa.cxo(SFSkillConstants.vxy);
        hsf hsf2 = this.amkp.mfz().aofz.aag(hsa2);
        if (hsf2 != null) {
            this.aowg.ahl(n, n2);
            n += this.aowg.ovt() + 5;
            this.aowg.bew(false);
        } else {
            this.aowg.bew(true);
        }
        if (this.aowb != null) {
            this.aowh.ahl(n, n2);
            n += this.aowh.ovt() + 5;
            this.aowh.bew(false);
        } else {
            this.aowh.bew(true);
        }
        this.aowd.ahl(this.ovt() - 12 - this.aowd.ovt(), n2);
        if (this.csgp != null) {
            int n3 = n;
            int n4 = this.ovt() - 12 - this.aowd.ovt() - 5;
            int n5 = Math.max(n3, (this.ovt() - 96) / 2);
            if (n5 + 96 > n4) {
                n5 = Math.max(n3, n4 - 96);
            }
            this.csgp.ahl(n5, n2 + (this.aowd.ovu() - 22) / 2);
        }
        for (rwa rwa2 : new rwa[]{this.csge, this.csgf, this.csgg}) {
            if (rwa2 == null) continue;
            rwa2.xyy();
            rwa2.xyz();
        }
    }

    private void xyr() {
        SFGuiDarkfall sFGuiDarkfall = this.mqf();
        this.csgp = new hws(this, sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(96, 22), sFGuiDarkfall);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(96, 22), csgm);
        kvo2.abi(0.75f, 0.9166667f);
        this.csgp.aal(kvo2);
        this.csgq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, 1), new SFSize(96, 21), new kxa(sFGuiDarkfall.awtk.cwee, sjj.cwda, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), "");
        this.csgp.aal(this.csgq);
        this.aal(this.csgp);
        this.xys();
    }

    void xys() {
        nmc nmc2;
        SFColorRGBA sFColorRGBA;
        if (this.csgq == null) {
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = this.mqf().mfz().aofz.oen();
        if (sFGamelogicInfo$TileRating == null) {
            sFColorRGBA = sjj.cwce;
            nmc2 = nfb.cxsn;
            this.csgr = null;
        } else if (sFGamelogicInfo$TileRating.isLawless()) {
            sFColorRGBA = sjj.cwdb;
            nmc2 = nfb.cxsp;
            this.csgr = nfb.cxsq;
        } else if (sFGamelogicInfo$TileRating.isBlueZone()) {
            sFColorRGBA = sjj.cwcz;
            nmc2 = nfb.cxsl;
            this.csgr = nfb.cxsk;
        } else if (sFGamelogicInfo$TileRating.isLawful()) {
            sFColorRGBA = sjj.cwda;
            nmc2 = nfb.cxsl;
            this.csgr = nfb.cxsm;
        } else {
            sFColorRGBA = sjj.cwda;
            nmc2 = nfb.cxsn;
            this.csgr = nfb.cxso;
        }
        this.csgq.aab(new kxa(this.mqf().awtk.cwee, sFColorRGBA, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE));
        this.csgq.bdx(((nlg)nmc2).fjh());
    }

    private void xyt() {
        this.csgs = new sbs(this.mqf(), new rvw(this));
        this.csgs.bzm(this.csgw);
        this.aal(this.csgs);
        this.csgs.bzn(this.csgv);
        this.xyu();
    }

    void xyu() {
        if (this.csgs == null) {
            return;
        }
        int n = this.csgs.yhb();
        int n2 = n - this.csgt;
        this.csgt = n;
        if (n2 == 0 || !this.ahm(this.ovt(), this.ovu() + n2)) {
            this.xyv();
        }
    }

    private void xyv() {
        if (this.csgs == null || this.pcu() == null) {
            return;
        }
        SFRectangle sFRectangle = this.pcu().ovv();
        SFRectangle sFRectangle2 = this.getClientRect();
        int n = Math.max(0, sFRectangle2.H - this.csgt);
        this.pcu().aai(new SFRectangle(sFRectangle.X, sFRectangle.Y, sFRectangle.W, n));
        this.csgs.bew(this.csgt == 0);
        this.csgs.aav(new SFRectangle(sFRectangle.X, sFRectangle.Y + n, sFRectangle.W, Math.max(1, this.csgt)));
    }

    @Override
    protected void mpi() {
        this.csgu = true;
        try {
            super.mpi();
            if (this.csgt > 0 || this.csgs != null) {
                this.xyv();
            }
        }
        finally {
            this.csgu = false;
        }
    }

    @Override
    public void mox() {
        if (this.csgu || this.axts > 0) {
            return;
        }
        ++this.axts;
        SFSize sFSize = this.pcu().ovl().aau(this.pcz().axud.piq());
        this.ahm(sFSize.W, sFSize.H + this.csgt);
        --this.axts;
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        SFSize sFSize2 = super.aad(new SFSize(sFSize.W, sFSize.H - this.csgt));
        return new SFSize(sFSize2.W, sFSize2.H + this.csgt);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        int n = sFPersistence.persist("TerritoryStripHeight", this.csgt);
        boolean bl = sFPersistence.persist("TerritoryStripExpanded", this.csgs != null ? this.csgs.yha() : this.csgw);
        if (sFPersistence.isReading()) {
            int n2;
            int n3;
            int n4 = this.csgt;
            this.csgw = bl;
            if (this.csgs != null) {
                this.csgs.bzm(bl);
            }
            if ((n3 = (n2 = this.ovu() - this.csgt) + n4 - n) != n2) {
                this.ahm(this.ovt(), n3 + this.csgt);
            }
        }
        return true;
    }

    void mqi() {
        this.aowi = this.mqf().mfz().aofz.obz();
        nki nki2 = this.aowi == SFDarkfallConstants$PvpFlag.blue.ordinal() ? this.aowv : (this.aowi == SFDarkfallConstants$PvpFlag.red.ordinal() ? this.aoww : this.aowu);
        this.aowd.aaa(nki2);
    }

    void mqj() {
        if (this.aowb != null && SFGamelogicInfo.sby().adz(this.aowb.aobs.Type, SFResourceConstants.urt)) {
            this.amkp.mfz().aofz.aav(this.aowb);
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
        this.amkp.mfz().aofz.oeb().aaa(bl, this.csgx);
        this.amkp.mfz().aofz.aums.mmc().aaa(bl, new rvy(this));
        this.amkp.mfz().aofz.aumq.mma().aaa(bl, new rvz(this));
        this.mqf().mfz().aofz.oaz().aaa(bl, this.aowt);
        this.aowd.pti().aaa(bl, this.aowk);
        this.aowe.pti().aaa(bl, this.aowp);
        this.aowf.pti().aaa(bl, this.aowq);
        this.aowg.pti().aaa(bl, this.aowr);
        this.aowh.pti().aaa(bl, this.aows);
        this.amkp.mfz().aofz.aumq.mma().aaa(bl, this.csgj);
        if (bl) {
            this.xyw();
        } else {
            this.xyx();
        }
    }

    void xyw() {
        this.csge.xza();
        this.csgf.xza();
        this.csgg.xza();
    }

    private void xyx() {
        this.csge.abg();
        this.csgf.abg();
        this.csgg.abg();
    }
}

