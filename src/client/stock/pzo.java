// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clantask.SFClanCapitalRules;
import spenefett.gamelogic.framework.object.clantask.SFClanCapitalRules$Change;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class pzo
extends cgf
implements cgj {
    private static pzo ccls;
    private static final long cclt = 86400000L;
    private static final long cclu = 604800000L;
    private static final int cclv = 7;
    private static final int cjod = 5;
    private static final int cjoe = 6;
    private final Map cclw = new HashMap();
    private final Map cclx = new HashMap();
    private final Map ccly = new HashMap();
    private long cclz = 0L;
    private long ccma = 0L;
    private List ccmb;
    private boolean ccmc = false;
    private rih cmyq;
    private boolean cmyr = false;
    private rib cmys;
    private final Random ccmd = new Random();
    private final rhy cmyt = new rhy(2000L);
    private final Map cmyu = new HashMap();
    private final Map cmyv = new HashMap();
    private boolean cmyw = false;
    private static final int ccmh = 308904;
    private static final int ccmi = 308905;
    private static final int ccmj = 308906;
    private static final int ccmk = 308908;
    private static final int ccml = 308909;
    private static final int ccmm = 308910;
    private static final int cmyx = 308911;
    private static final int cmyy = 308912;
    private static final int cmyz = 308913;
    private static final String ccmn = "__daily_reset";
    private static final String ccmo = "__weekly_reset";
    private boolean Initialized = false;
    private boolean ccom = false;
    private boolean ccop = false;
    private final Map clmg = new LinkedHashMap();
    private final Map clmh = new HashMap();
    private static final int clmi = 512;
    private final Map cmza = new LinkedHashMap();
    private final Map cmzb = new HashMap();
    private long ccoq = 0L;
    private long ccor = 0L;
    private boolean ccos = false;
    private final Set ccot = new HashSet();
    private final Set ccou = new HashSet();

    public pzo() {
        ccls = this;
    }

    public static pzo uln() {
        return ccls;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 34561: {
                qak qak2 = (qak)sFMessageBase;
                if (qak2.esz == null || !this.ada(qak2.esz, qak2.anq)) break;
                this.add(qak2.esz, sFMessageBase.aej());
                break;
            }
            case 34569: {
                this.aaa((qaj)sFMessageBase);
                break;
            }
            case 34566: {
                this.aab((qag)sFMessageBase);
                break;
            }
            case 34562: {
                this.aab((qai)sFMessageBase);
                break;
            }
            case 34564: {
                this.aaa((qaf)sFMessageBase);
                break;
            }
            case 34567: {
                this.aab((qad)sFMessageBase);
                break;
            }
            case 34570: {
                this.aab((rsk)sFMessageBase);
                break;
            }
            case 18749: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(qag qag2) {
        long l;
        boolean bl;
        bof bof2;
        boolean bl2;
        SFGUID sFGUID = qag2.aej();
        if (sFGUID == null || sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, "SFClanTaskManager", "handleMaintPayRequest() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (qag2.lms == null) {
            return;
        }
        boolean bl3 = bl2 = qag2.dbz == null;
        if (!this.ccop) {
            nhv.aav(3, "SFClanTaskManager", "handleMaintPayRequest() restore still in progress -- dropping " + (bl2 ? "auto-pay attempt" : "manual pay") + " for city " + String.valueOf(qag2.lms));
            if (!bl2) {
                this.aad(sFGUID, qag2.dbz, false);
            }
            return;
        }
        bnl bnl2 = this.bog(qag2.lms);
        bof bof3 = bof2 = bnl2 != null ? bnl2.eey().alz(qag2.lms) : null;
        if (bnl2 == null || bof2 == null) {
            nhv.aav(5, "SFClanTaskManager", "handleMaintPayRequest() no local clan owns city " + String.valueOf(qag2.lms));
            this.aad(sFGUID, qag2.dbz, false);
            return;
        }
        if (bl2 && !this.boo(qag2.lms)) {
            return;
        }
        if (!bl2 && !bnl2.bof(qag2.dbz)) {
            this.aad(sFGUID, qag2.dbz, false);
            return;
        }
        if (bof2.ehz()) {
            this.aad(sFGUID, qag2.dbz, false);
            return;
        }
        pzm pzm2 = SFGamelogicInfo.umq();
        boolean bl4 = bl = bof2.dxi() == SFCityType.ClanHamlet;
        long l2 = pzm2 != null ? (long)(bl ? pzm2.ulh() : pzm2.ulg()) : (l = Long.MAX_VALUE);
        if (!this.aae(bnl2.getGUID(), l)) {
            this.aam(bnl2.getGUID(), bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_MAINTENANCE_AUTOPAY_FAILED : SFChatConstants$ChatNotificationType.NOTIFICATION_MAINTENANCE_NOT_ENOUGH_POINTS, new nlg[]{new nly(bof2.dxa())});
            this.aad(sFGUID, qag2.dbz, false);
            return;
        }
        this.aad(sFGUID, qag2.dbz, true);
    }

    private void aad(SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        boolean bl2;
        if (sFGUID == null) {
            return;
        }
        boolean bl3 = bl2 = sFGUID2 == null;
        if (bl2 && !bl) {
            return;
        }
        exn exn2 = (exn)this.MessageDelegator.aap(18748, this.getGUID(), sFGUID);
        if (bl2) {
            exn2.bgp(this.getGUID());
            exn2.ckn(-3);
        } else {
            exn2.bgp(sFGUID2);
            exn2.ckn(bl ? -1 : -2);
        }
        this.MessageDelegator.abc(exn2);
    }

    private void aab(qai qai2) {
        SFGUID sFGUID = qai2.aej();
        if (sFGUID == null || sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, "SFClanTaskManager", "handleBoardRequest() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (qai2.esz == null || qai2.dbz == null) {
            return;
        }
        this.add(qai2.esz, qai2.dbz);
    }

    private void add(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        if (!this.ccop) {
            nhv.aav(3, "SFClanTaskManager", "sendBoardToPSO() restore still in progress -- dropping board send for clan " + String.valueOf(sFGUID) + " PSO " + String.valueOf(sFGUID2));
            return;
        }
        bnl bnl2 = this.boh(sFGUID);
        if (bnl2 == null) {
            nhv.aav(5, "SFClanTaskManager", "sendBoardToPSO() no local clan " + String.valueOf(sFGUID) + " -- board send for " + String.valueOf(sFGUID2));
            return;
        }
        this.bok(sFGUID);
        List list = this.bon(sFGUID);
        pzm pzm2 = SFGamelogicInfo.umq();
        qah qah2 = (qah)this.MessageDelegator.aap(34563, this.getGUID(), sFGUID2);
        qah2.dbz = sFGUID2;
        qah2.ccra = this.bom(sFGUID);
        qah2.ccrw = this.cclz;
        qah2.ccrx = this.ccma;
        qah2.ccrr = new int[7];
        qah2.ccrs = new int[7];
        qah2.ccrt = new String[7];
        qah2.ofp = new int[7];
        qah2.ccru = new int[7];
        qah2.ccrv = new boolean[7];
        qah2.cclj = new int[7];
        qah2.cclk = new int[7];
        for (int i = 0; i < 7; ++i) {
            qah2.ccrr[i] = pzo.efb(i);
            qah2.ccrs[i] = -1;
            qah2.ccrt[i] = "";
        }
        for (pzl pzl2 : list) {
            if (pzl2.cckv < 0 || pzl2.cckv >= 7) continue;
            int n = pzl2.cckv;
            qah2.ccrr[n] = pzl2.ziw;
            qah2.ccrs[n] = pzl2.cckw;
            qah2.ccrt[n] = pzo.aaa(pzl2);
            qah2.ofp[n] = pzl2.cckx;
            qah2.ccru[n] = pzl2.ccky;
            qah2.ccrv[n] = pzl2.fft;
            qah2.cclj[n] = pzm2 != null ? pzm2.eet(pzl2.ziw) : 0;
            qah2.cclk[n] = pzm2 != null ? pzm2.eeu(pzl2.ziw) : 0;
        }
        rhu rhu2 = this.buz(sFGUID);
        boolean bl = rhw.aaa(pzm2, this.cmyw);
        String string = pzo.aaa(bnl2, rhu2);
        qah2.cqrm = rhw.aaa(bl, rhu2, string);
        qah2.cqrn = rhw.aaa(bl, rhu2, string, this.aai(sFGUID, System.currentTimeMillis()));
        this.MessageDelegator.abc(qah2);
    }

    private void aaa(qaf qaf2) {
        SFGUID sFGUID = qaf2.aej();
        if (sFGUID == null || sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, "SFClanTaskManager", "handleMaintPanelRequest() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (qaf2.esz == null || qaf2.dbz == null) {
            return;
        }
        if (!this.ccop) {
            nhv.aav(3, "SFClanTaskManager", "handleMaintPanelRequest() restore still in progress -- dropping panel request for clan " + String.valueOf(qaf2.esz) + " PSO " + String.valueOf(qaf2.dbz));
            return;
        }
        bnl bnl2 = this.boh(qaf2.esz);
        if (bnl2 == null) {
            nhv.aav(5, "SFClanTaskManager", "handleMaintPanelRequest() no local clan " + String.valueOf(qaf2.esz) + " -- panel request from " + String.valueOf(qaf2.dbz));
            return;
        }
        this.aaa(bnl2, qaf2.dbz);
    }

    private void aaa(bnl bnl2, SFGUID sFGUID) {
        boolean bl;
        bog bog2 = bnl2.eey();
        Collection<Object> collection = bog2 != null ? bog2.eif() : Collections.emptyList();
        pzm pzm2 = SFGamelogicInfo.umq();
        qae qae2 = (qae)this.MessageDelegator.aap(34565, this.getGUID(), sFGUID);
        qae2.dbz = sFGUID;
        qae2.ccra = this.bom(bnl2.getGUID());
        qae2.ccrb = bnl2.bof(sFGUID);
        int n = collection.size();
        qae2.rif = new SFGUID[n];
        qae2.lur = new String[n];
        qae2.aghl = new int[n];
        qae2.ccrc = new int[n];
        qae2.ccrp = new double[n];
        qae2.ccrq = new boolean[n];
        int n2 = 0;
        for (bof bof2 : collection) {
            bl = bof2.dxi() == SFCityType.ClanHamlet;
            qae2.rif[n2] = bof2.bod();
            qae2.lur[n2] = bof2.dxa() != null ? bof2.dxa() : "";
            qae2.aghl[n2] = bof2.dxi().ordinal();
            qae2.ccrc[n2] = pzm2 != null ? (bl ? pzm2.ulh() : pzm2.ulg()) : 0;
            qae2.ccrp[n2] = bof2.dzw();
            qae2.ccrq[n2] = this.boo(bof2.bod());
            ++n2;
        }
        rhu rhu2 = this.buz(bnl2.getGUID());
        boolean bl2 = rhw.aaa(pzm2, this.cmyw);
        bl = rhu2 != null && rhu2.cmxl != null && bog2 != null && bog2.akw(rhu2.cmxl);
        qae2.cqrj = bl2;
        qae2.cqrk = rhw.aaa(bl2, rhu2);
        qae2.cqrl = rhw.aaa(bl2, rhu2, bl, pzm2 != null ? pzm2.wte() : 0);
        this.MessageDelegator.abc(qae2);
    }

    private void aab(rsk rsk2) {
        SFGUID sFGUID = rsk2.aej();
        if (sFGUID == null || sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, "SFClanTaskManager", "handleSetCapitalRequest() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (rsk2.dbz == null || rsk2.esz == null) {
            return;
        }
        if (!this.ccop) {
            nhv.aav(3, "SFClanTaskManager", "handleSetCapitalRequest() restore still in progress -- dropping Capital request for clan " + String.valueOf(rsk2.esz));
            return;
        }
        bnl bnl2 = this.boh(rsk2.esz);
        if (bnl2 == null) {
            nhv.aav(5, "SFClanTaskManager", "handleSetCapitalRequest() no local clan " + String.valueOf(rsk2.esz) + " -- Capital request from " + String.valueOf(rsk2.dbz));
            return;
        }
        SFClanCapitalRules$Change sFClanCapitalRules$Change = this.aaa(bnl2.getGUID(), pzo.aad(bnl2), rsk2.lms, bnl2.bof(rsk2.dbz), false, System.currentTimeMillis());
        if (sFClanCapitalRules$Change == SFClanCapitalRules$Change.OK) {
            this.brx(bnl2.getGUID());
        } else {
            nhv.aav(3, "SFClanTaskManager", "handleSetCapitalRequest() clan " + String.valueOf(bnl2.getGUID()) + " PSO " + String.valueOf(rsk2.dbz) + " Capital " + (String)(rsk2.lms == null ? "clear" : "-> " + String.valueOf(rsk2.lms)) + " refused: " + String.valueOf((Object)sFClanCapitalRules$Change));
        }
        this.aaa(bnl2, rsk2.dbz);
    }

    private void aab(qad qad2) {
        SFGUID sFGUID = qad2.aej();
        if (sFGUID == null || sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, "SFClanTaskManager", "handleMaintAutoPayToggle() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (qad2.dbz == null || qad2.lms == null) {
            return;
        }
        if (!this.ccop) {
            nhv.aav(3, "SFClanTaskManager", "handleMaintAutoPayToggle() restore still in progress -- dropping toggle for city " + String.valueOf(qad2.lms));
            return;
        }
        bnl bnl2 = this.bog(qad2.lms);
        if (bnl2 == null) {
            nhv.aav(5, "SFClanTaskManager", "handleMaintAutoPayToggle() no local clan owns city " + String.valueOf(qad2.lms));
            return;
        }
        if (!bnl2.bof(qad2.dbz)) {
            this.aaa(bnl2, qad2.dbz);
            return;
        }
        this.abp(qad2.lms, qad2.Enabled);
        this.aaa(bnl2, qad2.dbz);
    }

    private static int efb(int n) {
        if (n == 5) {
            return 5;
        }
        if (n == 6) {
            return 6;
        }
        return n < 3 ? n : n - 3 + 3;
    }

    private bnl bog(SFGUID sFGUID) {
        bnu bnu2 = this.eev();
        if (bnu2 == null || sFGUID == null) {
            return null;
        }
        for (bnl bnl2 : bnu2.ulf()) {
            if (bnl2.eey() == null || !bnl2.eey().akw(sFGUID)) continue;
            return bnl2;
        }
        return null;
    }

    private void aam(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (!this.Initialized) {
            this.Initialized = true;
            this.uly();
        }
        if (!this.ccmc) {
            this.ulo();
            this.ccmc = true;
        }
        if (!this.cmyr) {
            this.cmyr = true;
            pzm pzm2 = SFGamelogicInfo.umq();
            if (pzm2 != null && pzm2.wta()) {
                this.wti();
            }
        }
        long l = System.currentTimeMillis();
        if (this.cclz == 0L) {
            this.cclz = pzo.acn(l);
        }
        if (this.ccma == 0L) {
            this.ccma = pzo.aco(l);
        }
        if (this.ccop) {
            if (l >= this.cclz) {
                this.ulp();
            }
            if (l >= this.ccma) {
                this.ulq();
            }
            for (SFGUID sFGUID : this.cmyt.aef(l)) {
                this.brx(sFGUID);
            }
        }
    }

    private void ulo() {
        Object object;
        int n;
        int n2;
        Object object22;
        List list;
        this.ccmb = new ArrayList(7);
        for (int i = 0; i < 7; ++i) {
            this.ccmb.add(new ArrayList());
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            nhv.aav(5, "SFClanTaskManager", "buildTierPools() SFGamelogicInfo.getResourceTree() returned null -- tier pools not built");
            return;
        }
        ngx ngx2 = sFListItemTree.dxj(SFResourceConstants.ucn);
        List list2 = list = ngx2 != null ? sFListItemTree.aaa(ngx2, true) : null;
        if (list == null || list.isEmpty()) {
            nhv.aav(5, "SFClanTaskManager", "buildTierPools() No monster leaf nodes found under RT_MONSTERS -- all tier pools empty");
            return;
        }
        pzm pzm2 = SFGamelogicInfo.umq();
        ArrayList<ria> arrayList = new ArrayList<ria>();
        for (Object object22 : list) {
            n2 = ((ngx)object22).getType();
            if (!rhz.aaa(n2, ((ngx)object22).getName(), sFListItemTree, pzm2)) continue;
            n = pzo.efc(SFResourceConstants.bsg(n2));
            int n3 = object = pzm2 != null ? pzm2.cgj(((ngx)object22).getName()) : -1;
            if (object >= 0) {
                n = object;
            } else if (SFResourceConstants.bsw(n2)) {
                n = 4;
            } else if (SFResourceConstants.bsf(n2)) {
                n = 3;
            }
            if (n < 0) continue;
            arrayList.add(new ria(n2, n));
        }
        for (Object object22 : rhz.aaa(sFListItemTree, pzm2)) {
            nhv.aav(4, "SFClanTaskManager", "buildTierPools() <MobFamilies> name '" + (String)object22 + "' not found in the resource tree -- ignored");
        }
        Object object3 = rhz.aaa(this.ccmb, arrayList, sFListItemTree, pzm2);
        object22 = new int[]{5, 6};
        n2 = ((Object)object22).length;
        for (n = 0; n < n2; ++n) {
            object = object22[n];
            if (pzm2 == null) break;
            for (String string : pzm2.epd((int)object)) {
                int n4 = sFListItemTree.arm(string);
                if (n4 <= 0) {
                    nhv.aav(5, "SFClanTaskManager", "buildTierPools() GatherResource '" + string + "' (tier '" + pzm.cclh[object] + "') not found in the resource tree -- skipping");
                    continue;
                }
                ((List)this.ccmb.get((int)object)).add(n4);
            }
        }
        for (int i = 0; i < 7; ++i) {
            n2 = ((List)this.ccmb.get(i)).size();
            if (n2 == 0) {
                nhv.aav(5, "SFClanTaskManager", "buildTierPools() Tier '" + pzm.cclh[i] + "' has an empty monster pool -- rolls for this tier will be skipped");
                continue;
            }
            nhv.aav(3, "SFClanTaskManager", "buildTierPools() Tier '" + pzm.cclh[i] + "' pool size=" + n2 + (String)(i < ((Object)object3).length && object3[i] > 0 ? " (families=" + (int)object3[i] + ")" : ""));
        }
    }

    private static String erp(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return sFListItemTree != null ? sFListItemTree.dww(n) : null;
    }

    public static String aaa(pzl pzl2) {
        String string = pzl2.ccla != null ? pzl2.ccla : "";
        pzm pzm2 = SFGamelogicInfo.umq();
        if (pzm2 == null || !pzm2.wsx() || pzm.epc(pzl2.ziw)) {
            return string;
        }
        return rhx.aaa(string, rhz.aab(pzl2.cckw, SFGamelogicInfo.sby(), pzm2));
    }

    public static boolean exj(int n) {
        pzm pzm2 = SFGamelogicInfo.umq();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (pzm2 == null || sFListItemTree == null || n <= 0) {
            return false;
        }
        for (int n2 : new int[]{5, 6}) {
            for (String string : pzm2.epd(n2)) {
                int n3 = sFListItemTree.arm(string);
                if (n3 <= 0 || !sFListItemTree.adz(n, n3)) continue;
                return true;
            }
        }
        return false;
    }

    private static int efc(int n) {
        if (n == SFResourceConstants.uph || n == SFResourceConstants.upi) {
            return 0;
        }
        if (n == SFResourceConstants.upj) {
            return 1;
        }
        if (n == SFResourceConstants.upk || n == SFResourceConstants.upl) {
            return 2;
        }
        if (n == SFResourceConstants.upm) {
            return 3;
        }
        if (n == SFResourceConstants.upo) {
            return 4;
        }
        return -1;
    }

    private static long acn(long l) {
        pzm pzm2 = SFGamelogicInfo.umq();
        int n = pzm2 != null ? pzm2.uli() : 5;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(l);
        calendar.set(11, n);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= l) {
            calendar.add(5, 1);
        }
        return calendar.getTimeInMillis();
    }

    private static long aco(long l) {
        pzm pzm2 = SFGamelogicInfo.umq();
        int n = pzm2 != null ? pzm2.ulk() : 5;
        int n2 = pzm2 != null ? pzm2.ulj() : 1;
        int n3 = n2 % 7 + 1;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(l);
        calendar.set(11, n);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.set(7, n3);
        if (calendar.getTimeInMillis() <= l) {
            calendar.add(5, 7);
        }
        return calendar.getTimeInMillis();
    }

    private static long adr(long l) {
        return pzo.acn(l) - 86400000L;
    }

    private static long ads(long l) {
        return pzo.aco(l) - 604800000L;
    }

    private static boolean esj(int n) {
        return n < 3 || n == 5;
    }

    private static boolean aaa(List list, boolean bl, long l) {
        for (pzl pzl2 : list) {
            if (pzo.esj(pzl2.cckv) == bl || pzl2.cckz <= 0L || pzl2.cckz >= l) continue;
            return true;
        }
        return false;
    }

    private void ulp() {
        bnu bnu2 = this.eev();
        if (bnu2 != null) {
            for (bnl bnl2 : bnu2.ulf()) {
                if (!pzo.aac(bnl2)) continue;
                this.boi(bnl2.getGUID());
            }
        } else {
            nhv.aav(3, "SFClanTaskManager", "runDailyResetForAllClans() no local SFClanManager on this JVM -- nothing to roll here");
        }
        this.cclz += 86400000L;
        this.umd();
        nhv.aav(3, "SFClanTaskManager", "runDailyResetForAllClans() daily clan task reset applied, next=" + this.cclz);
    }

    private void ulq() {
        bnu bnu2 = this.eev();
        if (bnu2 != null) {
            for (bnl bnl2 : bnu2.ulf()) {
                if (!pzo.aac(bnl2)) continue;
                this.boj(bnl2.getGUID());
            }
        } else {
            nhv.aav(3, "SFClanTaskManager", "runWeeklyResetForAllClans() no local SFClanManager on this JVM -- nothing to roll here");
        }
        this.ccma += 604800000L;
        this.umd();
        nhv.aav(3, "SFClanTaskManager", "runWeeklyResetForAllClans() weekly clan task reset applied, next=" + this.ccma);
    }

    private static boolean aac(bnl bnl2) {
        return bnl2 != null;
    }

    private bnu eev() {
        if (this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpfz);
        if (sFObject instanceof bnu) {
            return (bnu)sFObject;
        }
        return null;
    }

    private bnl boh(SFGUID sFGUID) {
        if (this.MessageDelegator == null || this.MessageDelegator.kbw() == null || sFGUID == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        return sFObject instanceof bnl ? (bnl)sFObject : null;
    }

    public void boi(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        List list = this.bol(sFGUID);
        long l = pzo.adr(System.currentTimeMillis());
        SFVector3 sFVector3 = this.bva(sFGUID);
        rig[] rigArray = sFVector3 != null ? this.aco(sFVector3.getX(), sFVector3.getZ()) : null;
        for (int i = 0; i < 3; ++i) {
            List list2 = rigArray != null && rigArray[i].cmyn ? rigArray[i].cmym : null;
            pzl pzl2 = this.aaa(i, i, l, pzo.aak(list, i), list2);
            pzo.aaa(list, i, pzl2);
        }
        if (rigArray != null) {
            nhv.aav(3, "SFClanTaskManager", "rollDailyTasks() clan=" + String.valueOf(sFGUID) + " Capital pools: " + rhv.aaa(rigArray));
        }
        this.cmyv.put(sFGUID.toString(), System.currentTimeMillis());
        pzo.aaa(list, 5, this.aaa(5, 5, l, pzo.aak(list, 5)));
        this.bop(sFGUID);
        nhv.aav(3, "SFClanTaskManager", "rollDailyTasks() clan=" + String.valueOf(sFGUID) + " rolled daily slots 0-2,5");
        this.brx(sFGUID);
    }

    public void boj(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        List list = this.bol(sFGUID);
        long l = pzo.ads(System.currentTimeMillis());
        for (int i = 3; i < 5; ++i) {
            int n = i - 3 + 3;
            pzl pzl2 = this.aaa(i, n, l, pzo.aak(list, i));
            pzo.aaa(list, i, pzl2);
        }
        pzo.aaa(list, 6, this.aaa(6, 6, l, pzo.aak(list, 6)));
        this.bop(sFGUID);
        nhv.aav(3, "SFClanTaskManager", "rollWeeklyTasks() clan=" + String.valueOf(sFGUID) + " rolled weekly slots 3-4,6");
        this.brx(sFGUID);
    }

    public boolean bok(SFGUID sFGUID) {
        if (sFGUID == null || !this.ccop) {
            return false;
        }
        bnl bnl2 = this.boh(sFGUID);
        if (!pzo.aac(bnl2)) {
            return false;
        }
        List list = (List)this.cclx.get(sFGUID.toString());
        if (list == null || list.isEmpty()) {
            this.boi(sFGUID);
            this.boj(sFGUID);
            return true;
        }
        long l = System.currentTimeMillis();
        boolean bl = false;
        if (pzo.aaa(list, false, pzo.adr(l))) {
            nhv.aav(3, "SFClanTaskManager", "ensureTasksRolled() clan=" + String.valueOf(sFGUID) + " daily board missed its reset -- re-rolling slots 0-2,5 for the current cycle");
            this.boi(sFGUID);
            bl = true;
        }
        if (pzo.aaa(list, true, pzo.ads(l))) {
            nhv.aav(3, "SFClanTaskManager", "ensureTasksRolled() clan=" + String.valueOf(sFGUID) + " weekly board missed its reset -- re-rolling slots 3-4,6 for the current cycle");
            this.boj(sFGUID);
            bl = true;
        }
        return bl;
    }

    private pzl aaa(int n, int n2, long l, int n3) {
        return this.aaa(n, n2, l, n3, null);
    }

    private pzl aaa(int n, int n2, long l, int n3, List arrayList) {
        ArrayList arrayList2;
        pzm pzm2 = SFGamelogicInfo.umq();
        if (pzm2 == null) {
            nhv.aav(5, "SFClanTaskManager", "rollTask() no SFClanTaskConfig -- cannot roll slot " + n);
            return null;
        }
        List list = arrayList != null ? arrayList : (arrayList2 = this.ccmb != null && n2 >= 0 && n2 < this.ccmb.size() ? (List)this.ccmb.get(n2) : null);
        if (arrayList2 == null || arrayList2.isEmpty()) {
            nhv.aav(5, "SFClanTaskManager", "rollTask() empty/missing monster pool for tier " + n2 + " -- skipping slot " + n);
            return null;
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList2.size() >= 2 && arrayList2.contains(n3)) {
            arrayList3 = new ArrayList(arrayList2);
            arrayList3.removeAll(Collections.singleton(n3));
            if (arrayList3.isEmpty()) {
                arrayList3 = arrayList2;
            }
        }
        int n4 = (Integer)arrayList3.get(this.ccmd.nextInt(arrayList3.size()));
        pzl pzl2 = new pzl();
        pzl2.cckv = n;
        pzl2.ziw = n2;
        pzl2.cckw = n4;
        String string = pzo.erp(n4);
        pzl2.cckx = pzm.epc(n2) ? pzm2.ack(n2, string) : pzm2.act(n2, string);
        pzl2.ccky = 0;
        pzl2.fft = false;
        pzl2.cckz = l;
        pzl2.ccla = SFResourceConstants.brt(n4);
        return pzl2;
    }

    private List bol(SFGUID sFGUID) {
        String string = sFGUID.toString();
        ArrayList arrayList = (ArrayList)this.cclx.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.cclx.put(string, arrayList);
        }
        return arrayList;
    }

    private static int aak(List list, int n) {
        for (pzl pzl2 : list) {
            if (pzl2.cckv != n) continue;
            return pzl2.cckw;
        }
        return -1;
    }

    private static void aaa(List list, int n, pzl pzl2) {
        for (int i = list.size() - 1; i >= 0; --i) {
            if (((pzl)list.get((int)i)).cckv != n) continue;
            list.remove(i);
        }
        if (pzl2 != null) {
            list.add(pzl2);
        }
    }

    public rhu buz(SFGUID sFGUID) {
        return sFGUID != null ? (rhu)this.cmyu.get(sFGUID.toString()) : null;
    }

    public boolean wth() {
        return this.cmyw;
    }

    public SFClanCapitalRules$Change aaa(SFGUID sFGUID, Set set2, SFGUID sFGUID2, boolean bl, boolean bl2, long l) {
        int n;
        boolean bl3;
        boolean bl4;
        String string;
        rhu rhu2;
        pzm pzm2 = SFGamelogicInfo.umq();
        boolean bl5 = pzm2 != null && pzm2.wta();
        SFClanCapitalRules$Change sFClanCapitalRules$Change = SFClanCapitalRules.aaa(bl5, this.cmyw, bl2 || bl, rhu2 = (rhu)this.cmyu.get(string = sFGUID.toString()), bl4 = rhu2 != null && rhu2.cmxl != null && set2.contains(rhu2.cmxl), sFGUID2, bl3 = sFGUID2 != null && set2.contains(sFGUID2), l, n = bl2 || pzm2 == null ? 0 : pzm2.wte());
        if (sFClanCapitalRules$Change != SFClanCapitalRules$Change.OK) {
            return sFClanCapitalRules$Change;
        }
        rhu rhu3 = new rhu(sFGUID2, l);
        this.cmyu.put(string, rhu3);
        this.aaa(string, rhu3);
        nhv.aav(3, "SFClanTaskManager", "changeCapital() clan " + string + " Capital " + (String)(sFGUID2 == null ? "cleared" : "set to " + String.valueOf(sFGUID2)) + (bl2 ? " (GM)" : "") + " -- applies from the next daily roll");
        return sFClanCapitalRules$Change;
    }

    public void adq(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        String string = sFGUID.toString();
        rhu rhu2 = (rhu)this.cmyu.get(string);
        if (rhu2 == null || !sFGUID2.equals(rhu2.cmxl)) {
            return;
        }
        this.cmyu.remove(string);
        this.cjy(string);
        nhv.aav(3, "SFClanTaskManager", "onCityLost() clan " + string + " lost its Capital " + String.valueOf(sFGUID2) + " -- Capital and cooldown cleared, daily kills roll world-wide from the next roll");
        this.brx(sFGUID);
    }

    private long aai(SFGUID sFGUID, long l) {
        Long l2 = sFGUID != null ? (Long)this.cmyv.get(sFGUID.toString()) : null;
        return l2 != null ? l2 : pzo.adr(l);
    }

    private static String aaa(bnl bnl2, rhu rhu2) {
        if (bnl2 == null || rhu2 == null || rhu2.cmxl == null || bnl2.eey() == null) {
            return null;
        }
        bof bof2 = bnl2.eey().alz(rhu2.cmxl);
        if (bof2 == null) {
            return null;
        }
        return bof2.dxa() != null ? bof2.dxa() : "";
    }

    protected SFVector3 bva(SFGUID sFGUID) {
        bof bof2;
        pzm pzm2 = SFGamelogicInfo.umq();
        if (pzm2 == null || !pzm2.wta() || sFGUID == null) {
            return null;
        }
        rhu rhu2 = (rhu)this.cmyu.get(sFGUID.toString());
        if (rhu2 == null || rhu2.cmxl == null) {
            return null;
        }
        bnl bnl2 = this.boh(sFGUID);
        bof bof3 = bof2 = bnl2 != null && bnl2.eey() != null ? bnl2.eey().alz(rhu2.cmxl) : null;
        if (bof2 == null || bof2.dxc() == null) {
            nhv.aav(3, "SFClanTaskManager", "resolveCapitalPosition() clan " + String.valueOf(sFGUID) + " Capital " + String.valueOf(rhu2.cmxl) + " is not in its holding list -- daily kills roll world-wide this time");
            return null;
        }
        return bof2.dxc();
    }

    private rih wti() {
        if (this.cmyq == null) {
            this.cmyq = rih.wts();
            if (this.cmyq == null) {
                this.cmyq = rih.wtt();
            }
            List list = rid.aaa(this.cmyq, SFGamelogicInfo.sby());
            nhv.aav(3, "SFClanTaskManager", "ensureSpawnAtlas() " + list.size() + " of " + this.cmyq.wtq().size() + " spawn atlas mob names are not monsters in the resource tree (never local)" + (String)(list.isEmpty() ? "" : ": " + String.valueOf(list.subList(0, Math.min(10, list.size()))) + (list.size() > 10 ? " ..." : "")));
        }
        return this.cmyq;
    }

    private rig[] aco(float f, float f2) {
        pzm pzm2 = SFGamelogicInfo.umq();
        rif rif2 = rid.aaa(this.cmyq, f, f2, pzm2, SFGamelogicInfo.sby());
        rig[] rigArray = new rig[3];
        for (int i = 0; i <= 2; ++i) {
            List list = this.ccmb != null && i < this.ccmb.size() ? (List)this.ccmb.get(i) : null;
            rigArray[i] = rid.aaa(list, rif2, pzm2);
        }
        return rigArray;
    }

    public boolean bvb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        String string = sFGUID.toString();
        rhu rhu2 = (rhu)this.cmyu.get(string);
        if (rhu2 == null) {
            return false;
        }
        rhu rhu3 = new rhu(rhu2.cmxl, 0L);
        this.cmyu.put(string, rhu3);
        this.aaa(string, rhu3);
        return true;
    }

    public long bom(SFGUID sFGUID) {
        if (sFGUID == null) {
            return 0L;
        }
        Long l = (Long)this.cclw.get(sFGUID.toString());
        return l != null ? l : 0L;
    }

    public void aad(SFGUID sFGUID, long l) {
        if (sFGUID == null || l == 0L) {
            return;
        }
        long l2 = this.bom(sFGUID) + l;
        this.cclw.put(sFGUID.toString(), l2);
        this.aaf(sFGUID, l2);
    }

    public boolean aae(SFGUID sFGUID, long l) {
        if (sFGUID == null || l < 0L) {
            return false;
        }
        long l2 = this.bom(sFGUID);
        if (l2 < l) {
            return false;
        }
        long l3 = l2 - l;
        this.cclw.put(sFGUID.toString(), l3);
        this.aaf(sFGUID, l3);
        return true;
    }

    public boolean aaj(SFGUID sFGUID, long l) {
        if (!this.ccop || sFGUID == null) {
            return false;
        }
        if (l <= 0L) {
            return true;
        }
        return this.aae(sFGUID, l);
    }

    public List bon(SFGUID sFGUID) {
        if (sFGUID == null) {
            return Collections.emptyList();
        }
        List list = (List)this.cclx.get(sFGUID.toString());
        return list != null ? list : Collections.emptyList();
    }

    public boolean ada(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return false;
        }
        boolean bl = this.bok(sFGUID);
        List list = (List)this.cclx.get(sFGUID.toString());
        if (list == null || list.isEmpty()) {
            return false;
        }
        String string = SFResourceConstants.brt(n);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (SFResourceConstants.egh(n)) {
            return bl;
        }
        int n2 = 0;
        for (pzl pzl2 : list) {
            boolean bl2;
            if (pzl2.fft) continue;
            boolean bl3 = pzl2.cckw == n;
            boolean bl4 = !bl3 && string != null && pzl2.ccla != null && string.equalsIgnoreCase(pzl2.ccla);
            boolean bl5 = !bl3 && !bl4 && pzm.epc(pzl2.ziw) && sFListItemTree != null && sFListItemTree.adz(n, pzl2.cckw);
            boolean bl6 = bl2 = !bl3 && !bl4 && !bl5 && !pzm.epc(pzl2.ziw) && rhz.aaa(n, pzl2.cckw, sFListItemTree) && rhz.aaa(n, sFListItemTree.dww(n), sFListItemTree, SFGamelogicInfo.umq());
            if (!bl3 && !bl4 && !bl5 && !bl2) continue;
            ++pzl2.ccky;
            ++n2;
            this.cmyt.bux(sFGUID);
            this.aaa(sFGUID, pzl2);
        }
        return n2 > 0 || bl;
    }

    private void aaa(SFGUID sFGUID, pzl pzl2) {
        if (!pzl2.fft && pzl2.ccky >= pzl2.cckx) {
            pzl2.fft = true;
            this.aab(sFGUID, pzl2);
            this.brx(sFGUID);
        }
        this.aac(sFGUID, pzl2);
    }

    private void brx(SFGUID sFGUID) {
        this.cmyt.aga(sFGUID);
        List list = (List)this.cclx.get(sFGUID.toString());
        if (list == null || list.isEmpty()) {
            return;
        }
        bnl bnl2 = this.boh(sFGUID);
        if (bnl2 == null) {
            return;
        }
        for (bnv bnv2 : bnl2.efb().values()) {
            if (bnv2 == null || !bnv2.bla()) continue;
            this.add(sFGUID, bnv2.ego());
        }
    }

    private void aab(SFGUID sFGUID, pzl pzl2) {
        pzm pzm2 = SFGamelogicInfo.umq();
        long l = pzm2 != null ? (long)pzm2.eet(pzl2.ziw) : 0L;
        int n = pzm2 != null ? pzm2.eeu(pzl2.ziw) : 0;
        this.aad(sFGUID, l);
        qaq qaq2 = (qaq)this.MessageDelegator.aap(34568, this.getGUID(), sFGUID);
        qaq2.ccsf = n;
        this.MessageDelegator.abd(qaq2);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLANTASK_COMPLETED);
        euj2.agbe = new nlg[]{new nly(pzl2.ccla)};
        this.MessageDelegator.abd(euj2);
        nhv.aav(3, "SFClanTaskManager", "payout() clan=" + String.valueOf(sFGUID) + " tier=" + pzl2.ziw + " mob=" + pzl2.ccla + " creditedPoints=" + l + " creditedPlatinum=" + n);
        this.aaa(sFGUID, pzl2, l, n);
    }

    private void aaa(SFGUID sFGUID, pzl pzl2, long l, int n) {
        String string;
        bnl bnl2 = this.boh(sFGUID);
        String string2 = bnl2 != null ? bnl2.awc() : null;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        String string3 = string = sFListItemTree != null ? sFListItemTree.dww(pzl2.cckw) : null;
        if (string == null) {
            string = pzl2.ccla;
        }
        String string4 = pzm.epc(pzl2.ziw) ? "harvest" : "kill";
        String string5 = "INSERT INTO clan_task_log (clan_guid, clan_name, task_id, tier, task_type, target, rewards) VALUES (" + ebq.aoj(sFGUID.toString()) + ", " + ebq.aoj(string2 == null ? "" : string2) + ", " + ebq.aoj(pzl2.cckz + "-" + pzl2.cckv) + ", " + pzl2.ziw + ", " + ebq.aoj(string4) + ", " + ebq.aoj(string == null ? "" : string) + ", " + ebq.aoj("points:" + l + ",platinum:" + n) + ")";
        this.abv(string5, 308911);
    }

    public long ulr() {
        return this.cclz;
    }

    public long uls() {
        return this.ccma;
    }

    public boolean ult() {
        return this.ccop;
    }

    public boolean boo(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        Boolean bl = (Boolean)this.ccly.get(sFGUID.toString());
        return bl != null && bl != false;
    }

    public void abp(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return;
        }
        nhv.aav(3, "SFClanTaskManager", "setAutoPay() city " + String.valueOf(sFGUID) + " -> " + bl);
        this.ccly.put(sFGUID.toString(), bl);
        this.abq(sFGUID, bl);
    }

    private void aaa(qaj qaj2) {
        Object object;
        Object object2;
        boolean bl;
        SFGUID sFGUID;
        boolean bl2;
        if (qaj2.ahae) {
            return;
        }
        boolean bl3 = bl2 = "roll".equals(qaj2.ccrn) || "credit".equals(qaj2.ccrn) || "complete".equals(qaj2.ccrn) || "autopay".equals(qaj2.ccrn) || "territory_credit".equals(qaj2.ccrn) || "fortress_credit".equals(qaj2.ccrn) || "capital".equals(qaj2.ccrn);
        if (bl2) {
            sFGUID = qaj2.aej();
            boolean bl4 = bl = sFGUID != null && sFGUID.getNodeID() < 1024;
            if (!bl) {
                nhv.aav(4, "SFClanTaskManager", "handleGMRequest() rejected privileged subcommand '" + qaj2.ccrn + "' from non-server sender " + String.valueOf(sFGUID));
                return;
            }
        }
        if (rdg.aae(qaj2)) {
            this.aad(qaj2);
            return;
        }
        if (rdg.aag(qaj2)) {
            this.aaf(qaj2);
            return;
        }
        sFGUID = qaj2.aej();
        boolean bl5 = bl = sFGUID != null && this.getGUID() != null && sFGUID.getNodeID() != this.getGUID().getNodeID();
        if ("status".equals(qaj2.ccrn)) {
            if (bl && !this.vdf()) {
                return;
            }
            object2 = this.ulu();
        } else if ("capitalpreview".equals(qaj2.ccrn) || "capitalsweep".equals(qaj2.ccrn)) {
            if (bl) {
                return;
            }
            object2 = "capitalpreview".equals(qaj2.ccrn) ? this.afh(qaj2.fjk, qaj2.ccsd) : this.wtj();
        } else {
            object = this.bzp(qaj2.fjk);
            if (object == null) {
                if (bl) {
                    return;
                }
                object2 = "clantasks: unknown clan '" + qaj2.fjk + "'";
            } else {
                object2 = !this.ccop ? "clantasks: restore still in progress, try again shortly" : ("roll".equals(qaj2.ccrn) ? this.aaa((bnl)object, qaj2.ccsd) : ("credit".equals(qaj2.ccrn) ? this.aab((bnl)object, qaj2.ccsd) : ("complete".equals(qaj2.ccrn) ? this.aac((bnl)object, qaj2.ccsd) : ("autopay".equals(qaj2.ccrn) ? this.aad((bnl)object, qaj2.ccsd) : ("capital".equals(qaj2.ccrn) ? this.aae((bnl)object, qaj2.ccsd) : "clantasks: unknown subcommand '" + qaj2.ccrn + "'")))));
            }
        }
        object = (qaj)this.MessageDelegator.aap(34569, this.getGUID(), qaj2.aej());
        ((qaj)object).ahae = true;
        ((qaj)object).alhz = object2;
        this.MessageDelegator.abc((SFMessageBase)object);
    }

    private String aaa(bnl bnl2, String string) {
        if ("daily".equalsIgnoreCase(string)) {
            this.boi(bnl2.getGUID());
            return "clantasks: rolled daily tasks for '" + bnl2.awc() + "'";
        }
        if ("weekly".equalsIgnoreCase(string)) {
            this.boj(bnl2.getGUID());
            return "clantasks: rolled weekly tasks for '" + bnl2.awc() + "'";
        }
        return "clantasks: roll requires an argument of 'daily' or 'weekly', got '" + string + "'";
    }

    private String aab(bnl bnl2, String string) {
        long l;
        try {
            l = Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            return "clantasks: credit requires a numeric points amount, got '" + string + "'";
        }
        this.aad(bnl2.getGUID(), l);
        return "clantasks: credited " + l + " points to '" + bnl2.awc() + "' (new total " + this.bom(bnl2.getGUID()) + ")";
    }

    private String aae(bnl bnl2, String string) {
        Object object;
        String string2;
        long l = System.currentTimeMillis();
        String string3 = bnl2.awc();
        String string4 = string2 = string != null ? string.trim() : "";
        if (string2.isEmpty() || "status".equalsIgnoreCase(string2)) {
            return this.aaa(bnl2, l);
        }
        if ("resetcd".equalsIgnoreCase(string2)) {
            return this.bvb(bnl2.getGUID()) ? "clantasks: '" + string3 + "' Capital cooldown reset" : "clantasks: '" + string3 + "' has no Capital to reset";
        }
        SFGUID sFGUID = null;
        String string5 = null;
        if (!"clear".equalsIgnoreCase(string2)) {
            object = pzo.aaf(bnl2, string2);
            if (object == null) {
                return "clantasks: '" + string3 + "' owns no holding named '" + string2 + "'";
            }
            sFGUID = object.bod();
            string5 = object.dxa();
        }
        if ((object = this.aaa(bnl2.getGUID(), pzo.aad(bnl2), sFGUID, true, true, l)) != SFClanCapitalRules$Change.OK) {
            return "clantasks: '" + string3 + "' Capital not changed: " + String.valueOf(object);
        }
        this.brx(bnl2.getGUID());
        return "clantasks: '" + string3 + "' Capital " + (String)(sFGUID == null ? "cleared" : "set to '" + string5 + "'") + "; daily kills follow it from the next daily roll ('roll <clan> daily' applies it now)";
    }

    private String aaa(bnl bnl2, long l) {
        pzm pzm2 = SFGamelogicInfo.umq();
        rhu rhu2 = this.buz(bnl2.getGUID());
        bof bof2 = rhu2 != null && rhu2.cmxl != null && bnl2.eey() != null ? bnl2.eey().alz(rhu2.cmxl) : null;
        long l2 = this.aai(bnl2.getGUID(), l);
        SFVector3 sFVector3 = bof2 != null ? bof2.dxc() : null;
        return rhv.aaa(bnl2.awc(), pzm2 != null && pzm2.wta(), this.cmyw, rhu2, bof2 != null ? bof2.dxa() : null, SFClanCapitalRules.aaa(rhu2, bof2 != null, pzm2 != null ? pzm2.wte() : 0), SFClanCapitalRules.aaa(rhu2, l2), sFVector3 != null ? this.aco(sFVector3.getX(), sFVector3.getZ()) : null, l);
    }

    private String afh(String string, String string2) {
        Object object;
        this.wti();
        String string3 = ((string != null ? string : "") + (String)(string2 != null && !string2.trim().isEmpty() ? " " + string2.trim() : "")).trim();
        float[] fArray = rhv.cjr(string3);
        String string4 = string3;
        if (fArray == null) {
            object = this.wtk().cjx(string3);
            if (object == null) {
                return "clantasks: capitalpreview: no holding named '" + string3 + "' (or give x,z)";
            }
            fArray = new float[]{((ric)object).aisz, ((ric)object).Z};
            string4 = ((ric)object).cmyh;
        }
        object = SFGamelogicInfo.umq();
        return rhv.aaa(string4, fArray[0], fArray[1], object != null ? ((pzm)object).wtb() : 0.0f, this.aco(fArray[0], fArray[1]));
    }

    private String wtj() {
        this.wti();
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
        int n = 0;
        for (ric ric2 : this.wtk().wtf()) {
            ++n;
            rig[] rigArray = this.aco(ric2.aisz, ric2.Z);
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < rigArray.length; ++i) {
                if (rigArray[i].cmyn) continue;
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(pzm.cclh[i]).append(": ").append(rigArray[i].cmyo);
            }
            if (stringBuilder.length() <= 0) continue;
            arrayList.add((CallSite)((Object)(ric2.cmyh + " (" + String.valueOf(stringBuilder) + ")")));
        }
        return rhv.aal(n, arrayList);
    }

    private rib wtk() {
        if (this.cmys == null) {
            this.cmys = rib.wtg();
        }
        return this.cmys;
    }

    private static bof aaf(bnl bnl2, String string) {
        bog bog2 = bnl2.eey();
        if (bog2 == null) {
            return null;
        }
        String string2 = rib.buz(string);
        for (bof bof2 : bog2.eif()) {
            if (!string2.equals(rib.buz(bof2.dxa()))) continue;
            return bof2;
        }
        return null;
    }

    private static Set aad(bnl bnl2) {
        bog bog2 = bnl2.eey();
        return bog2 != null ? new HashSet(bog2.eie()) : new HashSet();
    }

    public static boolean aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, long l) {
        return pzo.aaa(ekm2, sFGUID, sFGUID2, l, null);
    }

    public static boolean aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, long l, String string) {
        if (ekm2 == null || sFGUID == null) {
            return false;
        }
        if (!rdg.aag(sFGUID2, l)) {
            nhv.aav(4, "SFClanTaskManager", "routeTerritoryCredit() refused: clan " + String.valueOf(sFGUID2) + ", points " + l);
            return false;
        }
        if (net.cday == null) {
            nhv.aav(5, "SFClanTaskManager", "routeTerritoryCredit() ClanTaskManagerServerGUID is not initialised on this node -- credit for clan " + String.valueOf(sFGUID2) + " not sent");
            return false;
        }
        SFGUID sFGUID3 = net.acu(net.cday, sFGUID2.getNodeID());
        qaj qaj2 = (qaj)ekm2.aap(34569, sFGUID, sFGUID3);
        if (qaj2 == null) {
            return false;
        }
        rdg.aaa(qaj2, sFGUID2, l, string);
        ekm2.abd(qaj2);
        return true;
    }

    private void aad(qaj qaj2) {
        SFGUID sFGUID = qaj2.aej();
        if (!rdg.adk(sFGUID, net.cdvn)) {
            nhv.aav(4, "SFClanTaskManager", "handleTerritoryCredit() rejected sender " + String.valueOf(sFGUID) + " -- only the territory manager " + String.valueOf(net.cdvn) + " may credit");
            return;
        }
        SFGUID sFGUID2 = rdg.chb(qaj2.fjk);
        long l = rdg.chc(qaj2.ccsd);
        String string = qaj2.alhz;
        if (!rdg.aag(sFGUID2, l)) {
            nhv.aav(5, "SFClanTaskManager", "handleTerritoryCredit() malformed credit: clan '" + qaj2.fjk + "', points '" + qaj2.ccsd + "' -- dropped");
            return;
        }
        if (this.getGUID() == null || sFGUID2.getNodeID() != this.getGUID().getNodeID()) {
            nhv.aav(5, "SFClanTaskManager", "handleTerritoryCredit() clan " + String.valueOf(sFGUID2) + " is not homed on this node (" + String.valueOf(this.getGUID()) + ") -- " + l + " points dropped");
            return;
        }
        if (!this.ccop) {
            String string2 = rdg.bti(sFGUID2);
            Long l2 = (Long)this.clmg.get(string2);
            if (l2 == null && this.clmg.size() >= 512) {
                nhv.aav(5, "SFClanTaskManager", "handleTerritoryCredit() pre-restore queue is full -- " + l + " points for clan " + String.valueOf(sFGUID2) + " dropped");
                return;
            }
            this.clmg.put(string2, (l2 == null ? 0L : l2) + l);
            if (string != null) {
                this.clmh.put(string2, string);
            }
            nhv.aav(3, "SFClanTaskManager", "handleTerritoryCredit() restore still in progress -- parked " + l + " points for clan " + String.valueOf(sFGUID2));
            return;
        }
        this.aaa(sFGUID2, l, string);
    }

    private boolean aaa(SFGUID sFGUID, long l, String string) {
        bnl bnl2 = this.boh(sFGUID);
        if (bnl2 == null) {
            nhv.aav(4, "SFClanTaskManager", "applyTerritoryCredit() no clan " + String.valueOf(sFGUID) + " on this node -- " + l + " territory points dropped (a glyph still naming a disbanded clan?)");
            return false;
        }
        if (!rdg.aer(string, bnl2.awc())) {
            nhv.aav(4, "SFClanTaskManager", "applyTerritoryCredit() clan " + String.valueOf(sFGUID) + " is '" + bnl2.awc() + "' but a glyph names '" + string + "' -- paying anyway; either the clan was renamed (glyph names are stamped at capture) or a glyph still carries a disbanded clan's reissued GUID and needs the one-time repair");
        }
        this.aad(sFGUID, l);
        nhv.aav(3, "SFClanTaskManager", "applyTerritoryCredit() clan=" + String.valueOf(sFGUID) + " '" + bnl2.awc() + "' territory maintenance credit " + l + " (new total " + this.bom(sFGUID) + ")");
        this.brx(sFGUID);
        return true;
    }

    private void wgg() {
        this.wtl();
        if (this.clmg.isEmpty()) {
            return;
        }
        int n = this.clmg.size();
        int n2 = 0;
        for (Map.Entry entry : this.clmg.entrySet()) {
            long l;
            SFGUID sFGUID = rdg.chb((String)entry.getKey());
            long l2 = l = entry.getValue() != null ? (Long)entry.getValue() : 0L;
            if (sFGUID == null || l <= 0L || !this.aaa(sFGUID, l, (String)this.clmh.get(entry.getKey()))) continue;
            ++n2;
        }
        nhv.aav(3, "SFClanTaskManager", "applyPendingTerritoryCredits() paid " + n2 + " of " + n + " parked territory credit(s)");
        this.clmg.clear();
        this.clmh.clear();
    }

    public static boolean aab(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, long l, String string) {
        if (ekm2 == null || sFGUID == null) {
            return false;
        }
        if (!rdg.aag(sFGUID2, l)) {
            return false;
        }
        if (net.cday == null) {
            nhv.aav(5, "SFClanTaskManager", "routeFortressCredit() ClanTaskManagerServerGUID is not initialised on this node -- credit for clan " + String.valueOf(sFGUID2) + " not sent");
            return false;
        }
        SFGUID sFGUID3 = net.acu(net.cday, sFGUID2.getNodeID());
        qaj qaj2 = (qaj)ekm2.aap(34569, sFGUID, sFGUID3);
        if (qaj2 == null) {
            return false;
        }
        rdg.aab(qaj2, sFGUID2, l, string);
        ekm2.abd(qaj2);
        return true;
    }

    private void aaf(qaj qaj2) {
        SFGUID sFGUID = rdg.chb(qaj2.fjk);
        long l = rdg.chc(qaj2.ccsd);
        String string = qaj2.alhz;
        if (!rdg.aag(sFGUID, l)) {
            nhv.aav(5, "SFClanTaskManager", "handleFortressCredit() malformed credit: clan '" + qaj2.fjk + "', points '" + qaj2.ccsd + "' from " + String.valueOf(qaj2.aej()) + " -- dropped");
            return;
        }
        if (this.getGUID() == null || sFGUID.getNodeID() != this.getGUID().getNodeID()) {
            nhv.aav(5, "SFClanTaskManager", "handleFortressCredit() clan " + String.valueOf(sFGUID) + " is not homed on this node (" + String.valueOf(this.getGUID()) + ") -- " + l + " points dropped");
            return;
        }
        if (!this.ccop) {
            String string2 = rdg.bti(sFGUID);
            Long l2 = (Long)this.cmza.get(string2);
            if (l2 == null && this.cmza.size() >= 512) {
                nhv.aav(5, "SFClanTaskManager", "handleFortressCredit() pre-restore queue is full -- " + l + " points for clan " + String.valueOf(sFGUID) + " dropped");
                return;
            }
            this.cmza.put(string2, (l2 == null ? 0L : l2) + l);
            if (string != null) {
                this.cmzb.put(string2, string);
            }
            nhv.aav(3, "SFClanTaskManager", "handleFortressCredit() restore still in progress -- parked " + l + " points for clan " + String.valueOf(sFGUID) + " (fortress '" + string + "')");
            return;
        }
        this.aac(sFGUID, l, string);
    }

    private boolean aac(SFGUID sFGUID, long l, String string) {
        bnl bnl2 = this.boh(sFGUID);
        if (bnl2 == null) {
            nhv.aav(4, "SFClanTaskManager", "applyFortressCredit() no clan " + String.valueOf(sFGUID) + " on this node -- " + l + " points for capturing '" + string + "' dropped");
            return false;
        }
        this.aad(sFGUID, l);
        nhv.aav(3, "SFClanTaskManager", "applyFortressCredit() clan=" + String.valueOf(sFGUID) + " '" + bnl2.awc() + "' fortress '" + string + "' capture credit " + l + " (new total " + this.bom(sFGUID) + ")");
        bnl2.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_REWARD, new nmc(string != null ? string : "Unknown"), new nmc(bnl2.awc()), new nmc(Long.toString(l)), new nmc("Maintenance Points"));
        this.brx(sFGUID);
        return true;
    }

    private void wtl() {
        if (this.cmza.isEmpty()) {
            return;
        }
        int n = this.cmza.size();
        int n2 = 0;
        for (Map.Entry entry : this.cmza.entrySet()) {
            long l;
            SFGUID sFGUID = rdg.chb((String)entry.getKey());
            long l2 = l = entry.getValue() != null ? (Long)entry.getValue() : 0L;
            if (sFGUID == null || l <= 0L || !this.aac(sFGUID, l, (String)this.cmzb.get(entry.getKey()))) continue;
            ++n2;
        }
        nhv.aav(3, "SFClanTaskManager", "applyPendingFortressCredits() paid " + n2 + " of " + n + " parked fortress credit(s)");
        this.cmza.clear();
        this.cmzb.clear();
    }

    private String aac(bnl bnl2, String string) {
        int n;
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return "clantasks: complete requires a numeric slot index, got '" + string + "'";
        }
        pzl pzl2 = this.adb(bnl2.getGUID(), n);
        if (pzl2 == null) {
            return "clantasks: no task at slot " + n + " for '" + bnl2.awc() + "'";
        }
        if (pzl2.fft) {
            return "clantasks: task at slot " + n + " for '" + bnl2.awc() + "' is already completed";
        }
        pzl2.ccky = pzl2.cckx;
        this.aaa(bnl2.getGUID(), pzl2);
        return "clantasks: completed slot " + n + " (" + pzl2.ccla + ") for '" + bnl2.awc() + "'";
    }

    private String aad(bnl bnl2, String string) {
        boolean bl;
        if ("on".equalsIgnoreCase(string)) {
            bl = true;
        } else if ("off".equalsIgnoreCase(string)) {
            bl = false;
        } else {
            return "clantasks: autopay requires an argument of 'on' or 'off', got '" + string + "'";
        }
        if (bnl2.eey() == null || !bnl2.eey().eex()) {
            return "clantasks: clan '" + bnl2.awc() + "' owns no holdings";
        }
        int n = 0;
        for (SFGUID sFGUID : bnl2.eey().eie()) {
            this.abp(sFGUID, bl);
            ++n;
        }
        return "clantasks: auto-pay " + (bl ? "enabled" : "disabled") + " for " + n + " holding(s) of '" + bnl2.awc() + "'";
    }

    private bnl bzp(String string) {
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        bnu bnu2 = this.eev();
        if (bnu2 == null) {
            return null;
        }
        for (bnl bnl2 : bnu2.ulf()) {
            if (!string.equalsIgnoreCase(bnl2.awc())) continue;
            return bnl2;
        }
        return null;
    }

    private pzl adb(SFGUID sFGUID, int n) {
        List list = (List)this.cclx.get(sFGUID.toString());
        if (list == null) {
            return null;
        }
        for (pzl pzl2 : list) {
            if (pzl2.cckv != n) continue;
            return pzl2;
        }
        return null;
    }

    private boolean vdf() {
        bnu bnu2 = this.eev();
        if (bnu2 == null) {
            return false;
        }
        for (bnl bnl2 : bnu2.ulf()) {
            List list = (List)this.cclx.get(bnl2.getGUID().toString());
            if ((list == null || list.isEmpty()) && this.bom(bnl2.getGUID()) == 0L) continue;
            return true;
        }
        return false;
    }

    private String ulu() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("node ").append(this.getGUID().getNodeID()).append(": ");
        stringBuilder.append("restoreComplete=").append(this.ccop);
        stringBuilder.append("; nextDaily=").append(pzo.acp(this.cclz));
        stringBuilder.append("; nextWeekly=").append(pzo.acp(this.ccma));
        bnu bnu2 = this.eev();
        if (bnu2 == null) {
            stringBuilder.append("; no local SFClanManager on this JVM -- per-clan summary unavailable");
            return stringBuilder.toString();
        }
        boolean bl = false;
        for (bnl bnl2 : bnu2.ulf()) {
            List list = (List)this.cclx.get(bnl2.getGUID().toString());
            long l = this.bom(bnl2.getGUID());
            if ((list == null || list.isEmpty()) && l == 0L) continue;
            bl = true;
            stringBuilder.append("; ").append(bnl2.awc()).append(": points=").append(l);
            if (list == null || list.isEmpty()) {
                stringBuilder.append(" no tasks rolled");
                continue;
            }
            stringBuilder.append(" tasks=[");
            for (int i = 0; i < list.size(); ++i) {
                pzl pzl2 = (pzl)list.get(i);
                if (i > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append("slot").append(pzl2.cckv).append(':').append(pzl2.ccla).append(' ').append(pzl2.ccky).append('/').append(pzl2.cckx);
                if (!pzl2.fft) continue;
                stringBuilder.append(" DONE");
            }
            stringBuilder.append(']');
        }
        if (!bl) {
            stringBuilder.append("; no clans with points or a rolled board yet");
        }
        return stringBuilder.toString();
    }

    static String acp(long l) {
        if (l <= 0L) {
            return "unset";
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(l);
        return String.format("%04d-%02d-%02d %02d:%02d:%02d UTC", calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13));
    }

    private void uly() {
        String string = "SELECT clan_guid, points FROM clan_maintenance_points";
        this.abv(string, 308904);
    }

    private void ulz() {
        String string = "SELECT clan_guid, slot, tier, mob_resource_name, target, progress, completed, cycle_id FROM clan_tasks";
        this.abv(string, 308905);
    }

    private void uma() {
        String string = "SELECT city_guid, enabled FROM clan_maintenance_autopay";
        this.abv(string, 308906);
    }

    private void wtm() {
        String string = "SELECT clan_guid, city_guid, set_at_ms FROM clan_capital";
        this.abv(string, 308912);
    }

    private void abv(String string, int n) {
        if (this.MessageDelegator == null) {
            return;
        }
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        block0 : switch (sFMiddlewareMessage.log()) {
            case 260: {
                man man2 = (man)sFMiddlewareMessage;
                switch (man2.qqw()) {
                    case 308904: {
                        if (this.aby(man2)) {
                            this.ulz();
                            break block0;
                        }
                        this.umb();
                        break block0;
                    }
                    case 308905: {
                        this.abz(man2);
                        this.uma();
                        break block0;
                    }
                    case 308906: {
                        this.aca(man2);
                        this.wtm();
                        break block0;
                    }
                    case 308912: {
                        this.ack(man2);
                        this.umc();
                        break block0;
                    }
                    case 308908: {
                        this.aac(man2, "clan_maintenance_points");
                        break block0;
                    }
                    case 308909: {
                        this.aac(man2, "clan_tasks");
                        break block0;
                    }
                    case 308910: {
                        this.aac(man2, "clan_maintenance_autopay");
                        break block0;
                    }
                    case 308911: {
                        this.aac(man2, "clan_task_log");
                        break block0;
                    }
                    case 308913: {
                        this.aac(man2, "clan_capital");
                        break block0;
                    }
                }
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void umb() {
        this.ccop = true;
        nhv.aav(5, "SFClanTaskManager", "forceRestoreCompleteOnPersistenceFailure() persistence unavailable this boot -- clan task rolling proceeds in-memory-only (nothing will survive a restart until the DB recovers)");
        this.wgg();
    }

    private void aac(man man2, String string) {
        noo noo2 = man2.qrc();
        if (noo2 != null && noo2.lrj() != 0) {
            nhv.aav(5, "SFClanTaskManager", "receiveMiddlewareMessage() " + string + " write failed, error code: " + noo2.lrj());
        }
    }

    private boolean aby(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFClanTaskManager", "handleRestorePointsResult() restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- schema missing or DB down; PersistenceHealthy=false, all DB writes suspended pending reboot");
            return false;
        }
        this.ccom = true;
        bnu bnu2 = this.eev();
        this.ccos = bnu2 != null;
        this.ccot.clear();
        this.ccou.clear();
        if (bnu2 != null) {
            for (bnl bnl2 : bnu2.ulf()) {
                this.ccot.add(bnl2.getGUID().toString());
            }
        } else {
            nhv.aav(5, "SFClanTaskManager", "handleRestorePointsResult() no local SFClanManager on this JVM -- clan-liveness pruning skipped this boot, all persisted rows restored unpruned");
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(3, "SFClanTaskManager", "handleRestorePointsResult() no persisted clan points/scheduler rows -- fresh start");
            return true;
        }
        int n = 0;
        int n2 = 0;
        for (nop nop2 : nopArray) {
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length < 2 || !(nojArray[0] instanceof noq)) continue;
            String string = ((noq)nojArray[0]).exk();
            long l = pzo.aai(nojArray[1]);
            if (string == null || string.trim().isEmpty()) continue;
            if (string.startsWith(ccmn)) {
                if (!this.weq().equals(string)) continue;
                this.ccoq = l;
                continue;
            }
            if (string.startsWith(ccmo)) {
                if (!this.wer().equals(string)) continue;
                this.ccor = l;
                continue;
            }
            if (!this.bzq(string)) continue;
            if (this.ccos && !this.ccot.contains(string)) {
                this.bzr(string);
                ++n2;
                continue;
            }
            if (!this.cclw.containsKey(string)) {
                this.cclw.put(string, l);
            }
            ++n;
        }
        nhv.aav(3, "SFClanTaskManager", "handleRestorePointsResult() restored " + n + " clan points row(s), pruned " + n2 + " unknown-clan row(s), of " + nopArray.length + " total");
        return true;
    }

    private void abz(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            this.ccom = false;
            nhv.aav(5, "SFClanTaskManager", "handleRestoreTasksResult() restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- PersistenceHealthy=false, all DB writes suspended pending reboot");
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(3, "SFClanTaskManager", "handleRestoreTasksResult() no persisted clan task rows -- fresh start");
            return;
        }
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        for (nop nop2 : nopArray) {
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length < 8 || !(nojArray[0] instanceof noq) || !(nojArray[3] instanceof noq)) continue;
            String string = ((noq)nojArray[0]).exk();
            int n4 = (int)pzo.aai(nojArray[1]);
            int n5 = (int)pzo.aai(nojArray[2]);
            String string2 = ((noq)nojArray[3]).exk();
            int n6 = (int)pzo.aai(nojArray[4]);
            int n7 = (int)pzo.aai(nojArray[5]);
            boolean bl = pzo.aai(nojArray[6]) != 0L;
            long l = pzo.aai(nojArray[7]);
            if (string == null || string.trim().isEmpty() || !this.bzq(string)) continue;
            if (this.ccos && !this.ccot.contains(string)) {
                this.bzr(string);
                ++n3;
                continue;
            }
            int n8 = SFResourceConstants.apv(string2);
            if (n8 <= 0) {
                nhv.aav(5, "SFClanTaskManager", "handleRestoreTasksResult() clan " + string + " slot " + n4 + " persisted mob_resource_name '" + string2 + "' does not resolve to a live resource type -- dropping this task row (row kept in DB)");
                ++n2;
                continue;
            }
            List list = this.bol(SFGUID.fromString(string));
            if (pzo.aaf(list, n4)) continue;
            pzl pzl2 = new pzl();
            pzl2.cckv = n4;
            pzl2.ziw = n5;
            pzl2.cckw = n8;
            pzl2.cckx = n6;
            pzl2.ccky = n7;
            pzl2.fft = bl;
            pzl2.cckz = l;
            pzl2.ccla = SFResourceConstants.brt(n8);
            list.add(pzl2);
            ++n;
        }
        nhv.aav(3, "SFClanTaskManager", "handleRestoreTasksResult() restored " + n + " clan task row(s), dropped " + n2 + " (unknown mob name), pruned " + n3 + " (unknown clan), of " + nopArray.length + " total");
    }

    private void aca(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            this.ccom = false;
            nhv.aav(5, "SFClanTaskManager", "handleRestoreAutoPayResult() restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- PersistenceHealthy=false, all DB writes suspended pending reboot");
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(3, "SFClanTaskManager", "handleRestoreAutoPayResult() no persisted clan maintenance autopay rows -- fresh start");
            return;
        }
        int n = 0;
        for (nop nop2 : nopArray) {
            boolean bl;
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length < 2 || !(nojArray[0] instanceof noq)) continue;
            String string = ((noq)nojArray[0]).exk();
            boolean bl2 = bl = pzo.aai(nojArray[1]) != 0L;
            if (string == null || string.trim().isEmpty()) continue;
            if (!this.ccly.containsKey(string)) {
                this.ccly.put(string, bl);
            }
            ++n;
        }
        nhv.aav(3, "SFClanTaskManager", "handleRestoreAutoPayResult() restored " + n + " of " + nopArray.length + " persisted clan maintenance autopay rows");
    }

    private void ack(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            this.cmyw = false;
            nhv.aav(5, "SFClanTaskManager", "handleRestoreCapitalResult() clan_capital restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- table not provisioned (run the #840 DDL) or DB down; Clan Capital unavailable this boot, daily kills roll world-wide");
            return;
        }
        this.cmyw = true;
        int n = 0;
        int n2 = 0;
        nop[] nopArray = noo2.sql();
        if (nopArray != null) {
            for (nop nop2 : nopArray) {
                noj[] nojArray = nop2.sqn();
                if (nojArray == null || nojArray.length < 3 || !(nojArray[0] instanceof noq)) continue;
                String string = ((noq)nojArray[0]).exk();
                String string2 = nojArray[1] instanceof noq ? ((noq)nojArray[1]).exk() : null;
                long l = pzo.aai(nojArray[2]);
                if (string == null || !this.bzq(string)) continue;
                if (this.ccos && !this.ccot.contains(string)) {
                    this.cjy(string);
                    ++n2;
                    continue;
                }
                if (!this.cmyu.containsKey(string)) {
                    this.cmyu.put(string, rhu.aah(string2, l));
                }
                ++n;
            }
        }
        nhv.aav(3, "SFClanTaskManager", "handleRestoreCapitalResult() restored " + n + " clan Capital row(s), pruned " + n2 + " unknown-clan row(s)");
    }

    private void umc() {
        boolean bl;
        long l = System.currentTimeMillis();
        if (this.ccoq != 0L) {
            this.cclz = this.ccoq;
        }
        if (this.ccor != 0L) {
            this.ccma = this.ccor;
        }
        if (this.cclz != 0L && this.cclz <= l) {
            bl = l - this.cclz > 86400000L;
            this.ulp();
            if (bl) {
                this.cclz = pzo.acn(l);
                this.umd();
                nhv.aav(3, "SFClanTaskManager", "applyRestoredScheduleCatchUp() daily schedule was multiple cycles behind -- rolled once and re-anchored to " + this.cclz);
            }
        }
        if (this.ccma != 0L && this.ccma <= l) {
            bl = l - this.ccma > 604800000L;
            this.ulq();
            if (bl) {
                this.ccma = pzo.aco(l);
                this.umd();
                nhv.aav(3, "SFClanTaskManager", "applyRestoredScheduleCatchUp() weekly schedule was multiple cycles behind -- rolled once and re-anchored to " + this.ccma);
            }
        }
        this.ccop = true;
        nhv.aav(3, "SFClanTaskManager", "applyRestoredScheduleCatchUp() restore complete -- scheduled rolls and first-touch board rolls are now enabled");
        this.wgg();
    }

    private boolean bzq(String string) {
        if (string == null || string.length() < 3 || string.charAt(0) != '[') {
            return false;
        }
        int n = string.indexOf(44);
        if (n <= 1) {
            return false;
        }
        try {
            return Integer.parseInt(string.substring(1, n)) == this.getGUID().getNodeID();
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    private void bzr(String string) {
        if (!this.ccou.add(string)) {
            return;
        }
        nhv.aav(3, "SFClanTaskManager", "pruneUnknownClan() clan " + string + " is not known to SFClanManager on this JVM -- deleting its persisted rows");
        if (!this.ccom) {
            return;
        }
        this.abv("DELETE FROM clan_maintenance_points WHERE clan_guid = " + ebq.aoj(string), 308908);
        this.abv("DELETE FROM clan_tasks WHERE clan_guid = " + ebq.aoj(string), 308909);
    }

    public void boq(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        String string = sFGUID.toString();
        this.cclw.remove(string);
        this.cclx.remove(string);
        this.cmyu.remove(string);
        this.cmyv.remove(string);
        this.cjy(string);
        nhv.aav(3, "SFClanTaskManager", "purgeDeletedClan() clan " + string + " deleted -- clearing its maintenance points and task board");
        if (!this.ccom) {
            return;
        }
        this.abv("DELETE FROM clan_maintenance_points WHERE clan_guid = " + ebq.aoj(string), 308908);
        this.abv("DELETE FROM clan_tasks WHERE clan_guid = " + ebq.aoj(string), 308909);
    }

    private static boolean aaf(List list, int n) {
        for (pzl pzl2 : list) {
            if (pzl2.cckv != n) continue;
            return true;
        }
        return false;
    }

    private static long aai(noj noj2) {
        if (noj2 instanceof non) {
            return ((non)noj2).sqj();
        }
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof noi) {
            return (long)((noi)noj2).lak();
        }
        if (noj2 instanceof nol) {
            return (long)((nol)noj2).cod();
        }
        if (noj2 instanceof noq) {
            try {
                return Long.parseLong(((noq)noj2).exk());
            }
            catch (NumberFormatException numberFormatException) {
                return 0L;
            }
        }
        return 0L;
    }

    private void aaf(SFGUID sFGUID, long l) {
        if (!this.ccom || sFGUID == null) {
            return;
        }
        String string = "INSERT INTO clan_maintenance_points (clan_guid, points) VALUES (" + ebq.aoj(sFGUID.toString()) + ", " + l + ") ON DUPLICATE KEY UPDATE points = VALUES(points)";
        this.abv(string, 308908);
    }

    private void bop(SFGUID sFGUID) {
        if (!this.ccom || sFGUID == null) {
            return;
        }
        String string = sFGUID.toString();
        this.abv("DELETE FROM clan_tasks WHERE clan_guid = " + ebq.aoj(string), 308909);
        List list = (List)this.cclx.get(string);
        if (list != null) {
            for (pzl pzl2 : list) {
                this.aaa(string, pzl2);
            }
        }
    }

    private void aac(SFGUID sFGUID, pzl pzl2) {
        if (!this.ccom || sFGUID == null || pzl2 == null) {
            return;
        }
        if (!pzl2.fft && pzl2.ccky % 10 != 0) {
            return;
        }
        this.aaa(sFGUID.toString(), pzl2);
    }

    private void aaa(String string, pzl pzl2) {
        String string2;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        String string3 = string2 = sFListItemTree != null ? sFListItemTree.dww(pzl2.cckw) : null;
        if (string2 == null) {
            nhv.aav(5, "SFClanTaskManager", "upsertTaskRow() clan=" + string + " slot=" + pzl2.cckv + " mobResourceType=" + pzl2.cckw + " has no resolvable resource name -- write skipped");
            return;
        }
        String string4 = "INSERT INTO clan_tasks (clan_guid, slot, tier, mob_resource_name, target, progress, completed, cycle_id) VALUES (" + ebq.aoj(string) + ", " + pzl2.cckv + ", " + pzl2.ziw + ", " + ebq.aoj(string2) + ", " + pzl2.cckx + ", " + pzl2.ccky + ", " + (pzl2.fft ? 1 : 0) + ", " + pzl2.cckz + ") ON DUPLICATE KEY UPDATE tier = VALUES(tier), mob_resource_name = VALUES(mob_resource_name), target = VALUES(target), progress = VALUES(progress), completed = VALUES(completed), cycle_id = VALUES(cycle_id)";
        this.abv(string4, 308909);
    }

    private void abq(SFGUID sFGUID, boolean bl) {
        if (!this.ccom || sFGUID == null) {
            return;
        }
        String string = "INSERT INTO clan_maintenance_autopay (city_guid, enabled) VALUES (" + ebq.aoj(sFGUID.toString()) + ", " + (bl ? 1 : 0) + ") ON DUPLICATE KEY UPDATE enabled = VALUES(enabled)";
        this.abv(string, 308910);
    }

    private void aaa(String string, rhu rhu2) {
        if (!this.cmyw || string == null || rhu2 == null) {
            return;
        }
        String string2 = "INSERT INTO clan_capital (clan_guid, city_guid, set_at_ms) VALUES (" + ebq.aoj(string) + ", " + ebq.aoj(rhu2.wsu()) + ", " + rhu2.cmxm + ") ON DUPLICATE KEY UPDATE city_guid = VALUES(city_guid), set_at_ms = VALUES(set_at_ms)";
        this.abv(string2, 308913);
    }

    private void cjy(String string) {
        if (!this.cmyw || string == null) {
            return;
        }
        this.abv("DELETE FROM clan_capital WHERE clan_guid = " + ebq.aoj(string), 308913);
    }

    private String weq() {
        return "__daily_reset_" + this.getGUID().getNodeID();
    }

    private String wer() {
        return "__weekly_reset_" + this.getGUID().getNodeID();
    }

    private void umd() {
        if (!this.ccom) {
            return;
        }
        this.aac(this.weq(), this.cclz);
        this.aac(this.wer(), this.ccma);
    }

    private void aac(String string, long l) {
        String string2 = "INSERT INTO clan_maintenance_points (clan_guid, points) VALUES (" + ebq.aoj(string) + ", " + l + ") ON DUPLICATE KEY UPDATE points = VALUES(points)";
        this.abv(string2, 308908);
    }
}

