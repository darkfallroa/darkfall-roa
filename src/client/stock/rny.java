// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class rny {
    private final aiq coyd;
    private List coye = new ArrayList();
    private long coyf = 0L;
    private float[] coyg = null;
    private int coyh = -1;
    public static final String coyi = "s_Slayer";
    private static final long coyj = 3000L;
    private static final int coyk = 16;
    private long coyl = 0L;
    private boolean coym = false;
    private int coyn = 0;
    private static final Set coyo = ConcurrentHashMap.newKeySet();
    private final rnb coyp = new rnb();
    public static final String[] coyq = new String[0];
    public static final int[] coyr = new int[0];
    static final String coys = "board";
    static final String coyt = "command";
    static final String coyu = "stage";
    static final String coyv = "gm";
    public static final String coyw = "r_Slayer Talisman Unidentified ";
    private static final int coyx = 20;
    private long coyy = 0L;
    private long coyz = 0L;
    private static final long coza = 60000L;
    private long cozb = 0L;
    private static final int cozc = 1369899008;
    private int cozd = 0;
    private final Map coze = new HashMap();
    private static final int cozf = 2;

    public rny(aiq aiq2) {
        this.coyd = aiq2;
    }

    public void vjl() {
        this.emq(4115);
        this.emq(4116);
        this.emq(4117);
        this.emq(4118);
        this.emq(4120);
        this.emq(4127);
        this.emq(4833);
        this.emq(4839);
        this.emq(4840);
        this.emq(4841);
        this.emq(4834);
        this.emq(4835);
        this.fct(4832);
        this.fct(4838);
    }

    public void vjp() {
        this.ely(4115);
        this.ely(4116);
        this.ely(4117);
        this.ely(4118);
        this.ely(4120);
        this.ely(4127);
        this.ely(4833);
        this.ely(4839);
        this.ely(4840);
        this.ely(4841);
        this.ely(4834);
        this.ely(4835);
        this.fcu(4832);
        this.fcu(4838);
        this.xil();
    }

    public boolean xhe() {
        cux cux2 = this.coyd.axi();
        if (cux2 == null || cux2.had() == null) {
            return false;
        }
        int n = SFGamelogicInfo.sbz().arm(coyi);
        return n > 0 && cux2.had().bzh(n);
    }

    public void xhf() {
        cux cux2 = this.coyd.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        int n = SFGamelogicInfo.sbz().arm(coyi);
        if (n <= 0 || !cux2.had().bzh(n)) {
            return;
        }
        dhf dhf2 = cux2.had().bzj(n);
        if (dhf2 == null) {
            return;
        }
        float f = this.xhg();
        if (dhf2.cce() == f) {
            return;
        }
        dhf2.bft(f);
    }

    public float xhg() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            return 0.0f;
        }
        return sFSlayerConfig.getDisplayLevelForXp(this.emp(4115));
    }

    public int xhh() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            return 0;
        }
        return sFSlayerConfig.getLevelForXp(this.emp(4115));
    }

    public int xhi() {
        return rnv.aaa(this.emp(4833), SFGamelogicInfo.yrl());
    }

    public List xhj() {
        ArrayList<roa> arrayList = new ArrayList<roa>(3);
        if (this.coyd.axp() == null) {
            return arrayList;
        }
        String string = this.fcs(4832);
        if (string == null || string.length() == 0) {
            int n = this.emp(4116);
            if (n != 0) {
                arrayList.add(new roa(n, this.emp(4117), this.emp(4127)));
            }
            return arrayList;
        }
        return rny.cmi(string);
    }

    public static List cmi(String string) {
        ArrayList<roa> arrayList = new ArrayList<roa>(3);
        String[] stringArray = string.split("\\|");
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].length() == 0) continue;
            String[] stringArray2 = stringArray[i].split(":");
            if (stringArray2.length != 3 && stringArray2.length != 4) {
                nhv.aav(5, "SFSlayerManager", "getAssignments() bad row: " + stringArray[i]);
                continue;
            }
            try {
                int n = stringArray2.length == 4 ? rnv.cme(stringArray2[3]) : 0;
                arrayList.add(new roa(Integer.parseInt(stringArray2[0].trim()), Integer.parseInt(stringArray2[1].trim()), Integer.parseInt(stringArray2[2].trim()), rnv.ffg(n), rnv.ffh(n), rnv.ffi(n), rnv.ffl(n), rnv.ffk(n)));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFSlayerManager", "getAssignments() bad row: " + stringArray[i]);
            }
        }
        return arrayList;
    }

    public boolean ffn(int n) {
        List list = this.xhj();
        for (int i = 0; i < list.size(); ++i) {
            if (((roa)list.get((int)i)).cozg != n) continue;
            return true;
        }
        return false;
    }

    private void aiq(List list) {
        this.acz(4832, rny.air(list));
        if (list.isEmpty()) {
            this.als(4116, 0);
            this.als(4117, 0);
            this.als(4127, 0);
        } else {
            roa roa2 = (roa)list.get(0);
            this.als(4116, roa2.cozg);
            this.als(4117, roa2.cozh);
            this.als(4127, roa2.cozi);
        }
    }

    public static String air(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            roa roa2 = (roa)list.get(i);
            if (stringBuilder.length() > 0) {
                stringBuilder.append('|');
            }
            stringBuilder.append(roa2.cozg).append(':').append(roa2.cozh).append(':').append(roa2.cozi);
            int n = rnv.aap(roa2.cozj, roa2.cozk);
            if (roa2.cozm) {
                n |= 0x40000000;
            }
            if (roa2.cozl) {
                n |= 8;
            }
            if ((n |= rnv.ffj(roa2.cozn)) == 0) continue;
            stringBuilder.append(':').append(n);
        }
        return stringBuilder.toString();
    }

    public void xhk() {
        int n;
        if (!this.cmj("/slayer_talisman")) {
            return;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            this.coyd.aaa("[Slayer] No slayer config is loaded.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        this.cozb = 0L;
        this.coyg = null;
        this.xif();
        int n2 = this.xhh();
        if (this.coye.isEmpty()) {
            this.coyd.aaa("[Slayer] No talisman worn - they go in the Talisman slot.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        for (n = 0; n < this.coye.size(); ++n) {
            cdi cdi2 = (cdi)this.coye.get(n);
            String string = SFGamelogicInfo.sby().dww(cdi2.getResourceType());
            int n3 = 0;
            for (int i = 0; i < 63; ++i) {
                if (!(cdi2.acx(rnv.covt[i]) instanceof afu)) continue;
                ++n3;
            }
            this.coyd.aaa("[Slayer] Worn in slot " + (cdi2.cbj() + 1) + ": " + (string == null ? "a talisman" : string) + " - " + n3 + " of 63 stats rolled.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        this.coyd.aaa("  " + this.xhn() + " of 3 talisman slots open.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        this.coyd.aaa("  stat              level  talisman   total", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        n = 0;
        int n4 = 0;
        for (int i = 0; i < 63; ++i) {
            float f = sFSlayerConfig.getLevelBonusTotal(i, n2);
            float f2 = this.fgl(i);
            float f3 = f2 - f;
            if (rny.bfz(f).equals("+0.0") && rny.bfz(f3).equals("+0.0")) continue;
            if (n >= 16) {
                ++n4;
                continue;
            }
            ++n;
            this.coyd.aaa("  " + rny.acz(rnv.cowh[i], 16) + rny.acz(rny.bfz(f), 7) + rny.acz(rny.bfz(f3), 10) + rny.bfz(f2), SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        if (n == 0) {
            this.coyd.aaa("  (no stat gives anything yet)", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        } else if (n4 > 0) {
            this.coyd.aaa("  ...and " + n4 + " more - the Modifiers tab lists them all.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
    }

    private boolean cmj(String string) {
        long l = System.currentTimeMillis();
        long l2 = l - this.coyl;
        if (this.coyl != 0L && l2 >= 0L && l2 < 3000L) {
            if (this.coym) {
                ++this.coyn;
                return false;
            }
            this.coym = true;
            long l3 = (3000L - l2 + 999L) / 1000L;
            nhv.aav(3, "SFSlayerManager", string + " refused for " + this.coyd.awb() + ": asked again " + l2 + " ms after the last read-out");
            this.coyd.aaa("[Slayer] One read-out at a time - ask again in " + l3 + "s.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (this.coyn > 0) {
            nhv.aav(3, "SFSlayerManager", string + " for " + this.coyd.awb() + ": " + this.coyn + " more read-out(s) were refused unanswered since the last");
        }
        this.coyl = l;
        this.coym = false;
        this.coyn = 0;
        return true;
    }

    private static int xhl() {
        return (int)(System.currentTimeMillis() / 60000L);
    }

    private static String bfz(float f) {
        return (f >= 0.0f ? "+" : "") + (float)Math.round(f * 10.0f) / 10.0f;
    }

    private static String acz(String string, int n) {
        StringBuilder stringBuilder = new StringBuilder(string);
        while (stringBuilder.length() < n) {
            stringBuilder.append(' ');
        }
        return stringBuilder.toString();
    }

    public boolean ffo(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            return false;
        }
        ddr ddr2 = rny.fgd(n = Math.min(Math.max(n, 1), 5));
        if (ddr2 == null) {
            this.coyd.aaa("[Slayer] DEV: tier " + n + " talisman could not be rolled - is its resource in the data?", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        arrayList.add(ddr2);
        this.ais(arrayList);
        this.coyd.aaa("[Slayer] DEV: granted a SEALED " + rnv.cosx[n] + " talisman. Right-click to identify, wear it, then /slayer_talisman.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public boolean ffp(int n) {
        if (this.coyd.axp() == null) {
            return false;
        }
        return (this.emp(4835) & n) != 0;
    }

    public boolean aam(int n, int n2, String string) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryBuyCosmetic")) {
            return false;
        }
        if (!this.xhe()) {
            return this.cmk("tryBuyCosmetic");
        }
        if (this.ffp(n)) {
            this.coyd.aaa("[Slayer] You already have " + string + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n3 = this.emp(4120);
        if (n3 < n2) {
            this.coyd.aaa("[Slayer] " + string + " costs " + n2 + " slayer points - you have " + n3 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        this.als(4120, n3 - n2);
        this.als(4835, this.emp(4835) | n);
        this.coyd.aaa("[Slayer] " + string + " is yours (-" + n2 + " points).", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public boolean xhm() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryBuySlot")) {
            return false;
        }
        if (!this.xhe()) {
            return this.cmk("tryBuySlot");
        }
        int n = this.xhi();
        int n2 = sFSlayerConfig.getSlotPointCost(n);
        if (n2 <= 0 || n >= Math.min(3, sFSlayerConfig.getMaxSlots())) {
            this.coyd.aaa("[Slayer] You already hold as many contracts at once as anyone can.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n3 = this.emp(4120);
        if (n3 < n2) {
            this.coyd.aaa("[Slayer] Another contract slot costs " + n2 + " slayer points - you have " + n3 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        this.als(4120, n3 - n2);
        this.als(4833, this.emp(4833) + 1);
        this.coyd.aaa("[Slayer] Contract slot bought for " + n2 + " points. You may now hold " + this.xhi() + " contracts at once.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public int xhn() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (this.coyd.axp() == null) {
            return 1;
        }
        int n = Math.max(0, this.emp(4839));
        int n2 = sFSlayerConfig == null ? 0 : sFSlayerConfig.getBuyableTalismanSlots();
        return 1 + Math.min(n, n2);
    }

    public boolean xho() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryBuyTalismanSlot")) {
            return false;
        }
        if (!this.xhe()) {
            return this.cmk("tryBuyTalismanSlot");
        }
        int n = Math.max(0, this.emp(4839));
        int n2 = sFSlayerConfig.getTalismanSlotPointCost(n);
        if (n2 <= 0) {
            this.coyd.aaa("[Slayer] You already wear as many talismans as anyone can.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n3 = sFSlayerConfig.getTalismanSlotLevel(n);
        int n4 = this.xhh();
        if (n4 < n3) {
            this.coyd.aaa("[Slayer] Your next talisman slot needs Slayer level " + n3 + " - you are level " + n4 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n5 = this.emp(4120);
        if (n5 < n2) {
            this.coyd.aaa("[Slayer] Another talisman slot costs " + n2 + " slayer points - you have " + n5 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        this.als(4120, n5 - n2);
        this.als(4839, n + 1);
        this.xie();
        this.coyg = null;
        this.coyd.aaa("[Slayer] Talisman slot bought for " + n2 + " points. You can now wear " + this.xhn() + " talismans at once.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public void aac(int n, boolean bl, int n2) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled() || this.coyd.axp() == null) {
            return;
        }
        if (!this.xhe()) {
            return;
        }
        int n3 = this.aaa(n, bl, n2, sFSlayerConfig);
        if (n3 > 0 && !this.aac(n3, sFSlayerConfig)) {
            this.aab(n3, sFSlayerConfig);
        }
    }

    private void aab(int n, SFSlayerConfig sFSlayerConfig) {
        int n2 = this.emp(4115);
        int n3 = sFSlayerConfig.getLevelForXp(n2);
        int[] nArray = sFSlayerConfig.getXpTable();
        String string = n3 >= 100 || nArray == null || n3 - 1 >= nArray.length ? n2 + " XP, max level" : n2 + " / " + nArray[n3 - 1] + " XP";
        this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY_PROGRESS, new nmd("NOTIFICATION_SLAYER_KILL_PROGRESS", new nlg[]{new nly(String.valueOf(n)), new nly(String.valueOf(n3)), new nly(string)}));
    }

    public void aoy(int n, int n2) {
        int n3;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled() || this.coyd.axp() == null) {
            return;
        }
        if (!qzy.amc(n2, 0)) {
            return;
        }
        List list = this.xhj();
        if (list.isEmpty()) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return;
        }
        int[] nArray = new int[list.size()];
        boolean[] blArray = new boolean[list.size()];
        rof[] rofArray = new rof[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            roa roa2 = (roa)list.get(i);
            rof rof2 = sFSlayerConfig.getTaskById(roa2.cozg);
            if (rof2 == null || !rof2.aaa(n, sFListItemTree) || roa2.cozh == 0) continue;
            rofArray[i] = rof2;
            nArray[i] = SFSlayerConfig.getContractBand(rof2);
            blArray[i] = true;
        }
        boolean[] blArray2 = SFSlayerConfig.pickCreditedContracts(SFSlayerConfig.getSlayerBandForHealth(SFResourceConstants.bry(n)), nArray, blArray);
        boolean bl = false;
        float f = -1.0f;
        ArrayList<roa> arrayList = new ArrayList<roa>();
        ArrayList<rof> arrayList2 = new ArrayList<rof>();
        for (n3 = 0; n3 < list.size(); ++n3) {
            if (!blArray2[n3]) continue;
            roa roa3 = (roa)list.get(n3);
            rof rof3 = rofArray[n3];
            roa3.cozh = Math.max(0, roa3.cozh - 1);
            if (f < 0.0f) {
                f = rny.ffv(n);
            }
            roa3.bgc(f);
            bl = true;
            if (roa3.cozh == 0) {
                arrayList.add(roa3);
                arrayList2.add(rof3);
                continue;
            }
            if (roa3.cozl) {
                this.aaa(roa3, rof3, sFSlayerConfig);
                continue;
            }
            if (roa3.cozh % 5 != 0 && roa3.cozh > 3) continue;
            if (roa3.cozk != 0) {
                this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER, new nmd("NOTIFICATION_SLAYER_RARITY_PROGRESS", new nlg[]{rny.fga(roa3.cozk), new nly(rof3.DisplayName), new nly(String.valueOf(roa3.cozh))}));
                continue;
            }
            this.coyd.aaa("[Slayer] " + rof3.DisplayName + ": " + roa3.cozh + " remaining.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        if (!bl) {
            return;
        }
        this.aiq(list);
        for (n3 = 0; n3 < arrayList.size(); ++n3) {
            if (((roa)arrayList.get((int)n3)).cozk != 0) {
                this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER, new nmd("NOTIFICATION_SLAYER_RARITY_READY", new nlg[]{rny.fga(((roa)arrayList.get((int)n3)).cozk), new nly(((rof)arrayList2.get((int)n3)).DisplayName)}));
            } else {
                this.coyd.aaa("[Slayer] " + ((rof)arrayList2.get((int)n3)).DisplayName + " contract complete. Return to a Slayer Master or any contract board to claim your reward.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            }
            if (((rof)arrayList2.get((int)n3)).jrv != sFSlayerConfig.getGuideTaskId() || this.aab(sFSlayerConfig) != 3) continue;
            this.aad(4, sFSlayerConfig);
        }
    }

    private void aaa(roa roa2, rof rof2, SFSlayerConfig sFSlayerConfig) {
        int n;
        int[] nArray = sFSlayerConfig.getStageThresholds(rof2.jrv, roa2.cozi);
        int n2 = SFSlayerConfig.stageAt(nArray, n = Math.max(0, roa2.cozi - roa2.cozh));
        if (n2 >= nArray.length) {
            return;
        }
        int n3 = nArray[n2];
        if (n2 > 0 && nArray[n2 - 1] == n) {
            nlg[] nlgArray = new nlg[]{new nly(rof2.DisplayName), new nly(String.valueOf(n2)), new nly(String.valueOf(n)), new nly(String.valueOf(n3))};
            if (roa2.cozk != 0) {
                this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER, new nmd("NOTIFICATION_SLAYER_RARITY_STAGE_REACHED", new nlg[]{rny.fga(roa2.cozk), nlgArray[0], nlgArray[1], nlgArray[2], nlgArray[3]}));
            } else {
                this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER, new nmd("NOTIFICATION_SLAYER_STAGE_REACHED", nlgArray));
            }
            return;
        }
        int n4 = n3 - n;
        if (n4 % 5 != 0 && n4 > 3) {
            return;
        }
        if (roa2.cozk != 0) {
            this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER, new nmd("NOTIFICATION_SLAYER_RARITY_PROGRESS", new nlg[]{rny.fga(roa2.cozk), new nly(rof2.DisplayName), new nly(String.valueOf(n4))}));
        } else {
            this.coyd.aaa("[Slayer] " + rof2.DisplayName + ": " + n4 + " remaining.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
    }

    public boolean xhp() {
        return this.bxp(true);
    }

    public boolean bxp(boolean bl) {
        int n;
        String string = bl ? coyt : coys;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!(bl || sFSlayerConfig != null && sFSlayerConfig.isSystemEnabled())) {
            return false;
        }
        if (!this.aaa(sFSlayerConfig, "turnInReadyTasks")) {
            return false;
        }
        List list = this.xhj();
        ArrayList<roa> arrayList = new ArrayList<roa>();
        ArrayList<rof> arrayList2 = new ArrayList<rof>();
        for (n = 0; n < list.size(); ++n) {
            roa roa2 = (roa)list.get(n);
            if (roa2.cozh > 0) continue;
            rof rof2 = sFSlayerConfig.getTaskById(roa2.cozg);
            if (rof2 == null) {
                nhv.aav(5, "SFSlayerManager", "turnInReadyTasks() held contract " + roa2.cozg + " is not in the config any more");
                continue;
            }
            arrayList.add(roa2);
            arrayList2.add(rof2);
        }
        if (arrayList.isEmpty()) {
            if (bl) {
                this.coyd.aaa("[Slayer] You have nothing finished to hand in.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            }
            return false;
        }
        for (n = 0; n < arrayList.size(); ++n) {
            list.remove(arrayList.get(n));
        }
        this.aiq(list);
        for (n = 0; n < arrayList.size(); ++n) {
            this.aaa((roa)arrayList.get(n), (rof)arrayList2.get(n), sFSlayerConfig, string);
        }
        nhv.aav(3, "SFSlayerManager", "turnInReadyTasks() claimed " + arrayList.size() + " contract(s)");
        return true;
    }

    public int xhq() {
        List list = this.xhj();
        int n = 0;
        for (int i = 0; i < list.size(); ++i) {
            if (((roa)list.get((int)i)).cozh > 0) continue;
            ++n;
        }
        return n;
    }

    public boolean ffq(int n) {
        int n2;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryHandInStage")) {
            return false;
        }
        List list = this.xhj();
        roa roa2 = null;
        for (int i = 0; i < list.size() && roa2 == null; ++i) {
            if (((roa)list.get((int)i)).cozg != n) continue;
            roa2 = (roa)list.get(i);
        }
        if (roa2 == null) {
            this.coyd.aaa("[Slayer] You are not holding that contract.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        rof rof2 = sFSlayerConfig.getTaskById(n);
        if (rof2 == null) {
            nhv.aav(5, "SFSlayerManager", "tryHandInStage() held contract " + n + " is not in the config any more");
            this.coyd.aaa("[Slayer] That contract is no longer offered (" + n + ").", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (!roa2.cozl) {
            this.coyd.aaa("[Slayer] " + rof2.DisplayName + " hands in once, when it is done.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int[] nArray = sFSlayerConfig.getStageThresholds(rof2.jrv, roa2.cozi);
        if (SFSlayerConfig.stageAt(nArray, n2 = Math.max(0, roa2.cozi - roa2.cozh)) < 1) {
            this.coyd.aaa("[Slayer] " + rof2.DisplayName + ": stage 1 is " + nArray[0] + " slain - you have " + n2 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        list.remove(roa2);
        this.aiq(list);
        this.aaa(roa2, rof2, sFSlayerConfig, coyu);
        nhv.aav(3, "SFSlayerManager", "tryHandInStage() " + this.coyd.awb() + " handed in " + rof2.DisplayName + " (" + rof2.jrv + ") at stage " + sFSlayerConfig.getStageReached(rof2.jrv, roa2.cozi, roa2.cozh) + ", " + n2 + " of " + roa2.cozi + " slain");
        return true;
    }

    private int aaa(rof rof2, int n) {
        int n2 = rof2.cpaq + niu.six().ajx(0, Math.max(0, rof2.cpar - rof2.cpaq));
        float f = this.fgl(5);
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        return sFSlayerConfig != null ? sFSlayerConfig.contractKills(rof2, n2, n, f) : SFSlayerConfig.applySwift(n2, f);
    }

    private boolean aaa(SFSlayerConfig sFSlayerConfig, String string) {
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled()) {
            nhv.aav(5, "SFSlayerManager", string + " refused: slayer config " + (sFSlayerConfig == null ? "is missing" : "has SystemEnabled=false"));
            this.coyd.aaa("[Slayer] The slayer system is not in service.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (this.coyd.axp() == null) {
            nhv.aav(5, "SFSlayerManager", string + " refused: no attribute manager on the session object");
            this.coyd.aaa("[Slayer] Your slayer record could not be read - try relogging.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        return true;
    }

    private boolean cmk(String string) {
        nhv.aav(3, "SFSlayerManager", string + " refused for " + this.coyd.awb() + ": not an enrolled Slayer (no s_Slayer)");
        this.coyd.aaa("[Slayer] Only enrolled Slayers may buy that. A Slayer Master will sign you up.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return false;
    }

    private int aab(long l, String string) {
        int n = this.emp(4120);
        int n2 = rnv.aai(n, l);
        this.als(4120, n2);
        if ((long)n2 != (long)n + l) {
            nhv.aav(3, "SFSlayerManager", "addPoints() " + this.coyd.awb() + " " + string + ": " + n + " + " + l + " clamped to " + n2);
        }
        return (int)Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, (long)n2 - (long)n));
    }

    public boolean aoz(int n, int n2) {
        String string;
        boolean bl;
        boolean bl2;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryAcceptTask")) {
            return false;
        }
        nhv.aav(3, "SFSlayerManager", "tryAcceptTask(" + n + ") level=" + this.xhh() + " enrolled=" + this.xhe() + " held=" + this.xhj().size() + "/" + this.xhi());
        if (!this.xhe()) {
            this.coyd.aaa("[Slayer] Only enrolled Slayers may take contracts. A Slayer Master will sign you up.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n3 = this.aab(sFSlayerConfig);
        boolean bl3 = bl2 = n3 == 2 && n == sFSlayerConfig.getGuideTaskId();
        if (n3 == 1) {
            this.coyd.aaa("[Slayer] Choose your path first - speak to a Slayer Master.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (rnv.fev(n3) && n3 <= 4 && !bl2) {
            rof rof2 = sFSlayerConfig.getTaskById(sFSlayerConfig.getGuideTaskId());
            this.coyd.aaa("[Slayer] Your first contract comes first: " + (rof2 == null ? "the one the Slayer Master gave you" : rof2.DisplayName) + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        rof rof3 = sFSlayerConfig.getTaskById(n);
        if (rof3 == null) {
            nhv.aav(5, "SFSlayerManager", "tryAcceptTask() no task with id " + n + " in a config of " + sFSlayerConfig.getTasks().length + " task(s)");
            this.coyd.aaa("[Slayer] That task is no longer offered (" + n + ").", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (this.ffn(rof3.jrv)) {
            if (bl2) {
                this.aad(3, sFSlayerConfig);
                return true;
            }
            this.coyd.aaa("[Slayer] You are already hunting " + rof3.DisplayName + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        List list = this.xhj();
        if (list.size() >= this.xhi()) {
            this.coyd.aaa("[Slayer] You are holding " + list.size() + " of " + this.xhi() + " contracts - finish or abandon one, or buy another slot.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (rof3.cpau == 0) {
            this.coyd.aaa("[Slayer] " + rof3.DisplayName + " is contract-only quarry - you need a Slayer Contract.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (!bl2 && !rnv.aox(this.xhh(), rof3.cpau)) {
            this.coyd.aaa("[Slayer] " + rnv.ffb(rof3.cpau) + " contracts open at Slayer level " + rnv.fez(rof3.cpau) + " - you are level " + this.xhh() + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n4 = bl2 ? 0 : (n2 >= 0 ? rnv.ffe(n2) : this.aab(sFSlayerConfig, rof3));
        boolean bl4 = bl = !bl2 && sFSlayerConfig.isStagedContract(rof3);
        int n5 = bl2 ? sFSlayerConfig.getGuideKills() : (bl ? sFSlayerConfig.getStagedContractKills(rof3.jrv, this.fgl(5)) : this.aaa(rof3, n4));
        boolean bl5 = !bl2 && this.aaa(sFSlayerConfig, rof3);
        boolean bl6 = bl && n5 < sFSlayerConfig.getStagedContractKills(rof3.jrv, 0.0f);
        list.add(new roa(rof3.jrv, n5, n5, bl5, n4, bl, bl6));
        this.aiq(list);
        if (n4 != 0) {
            nhv.aav(3, "SFSlayerManager", "tryAcceptTask() " + this.coyd.awb() + " took a " + rnv.fff(n4) + " " + rof3.DisplayName + " (" + rof3.jrv + "), " + n5 + " kills" + (bl ? " in stages" : "") + (n2 >= 0 ? " - rarity forced by /slayer_take" : ""));
        }
        String string2 = rof3.cpat + (String)(bl5 ? " Anywhere contract: +" + Math.round(sFSlayerConfig.getAnywherePointsBonus() * 100.0f) + "% Slayer points." : "");
        String string3 = string = bl ? rny.aeg(sFSlayerConfig.getStageThresholds(rof3.jrv, n5)) : String.valueOf(n5);
        if (bl) {
            string2 = string2 + " Hand in at any stage.";
        }
        if (n4 != 0) {
            this.coyd.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER, new nmd("NOTIFICATION_SLAYER_RARITY_TAKEN", new nlg[]{new nly(string), rny.fga(n4), new nly(rof3.DisplayName), new nly(rnv.ffb(rof3.cpau)), new nly(string2)}));
        } else {
            this.coyd.aaa("[Slayer] TASK ACCEPTED: Slay " + string + " " + rof3.DisplayName + " (" + rnv.ffb(rof3.cpau) + "). " + string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        if (bl2) {
            this.aad(3, sFSlayerConfig);
        }
        return true;
    }

    private static String aeg(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length; ++i) {
            stringBuilder.append(i == 0 ? "" : "/").append(nArray[i]);
        }
        return stringBuilder.toString();
    }

    public boolean ffr(int n) {
        if (this.ffs(n)) {
            return false;
        }
        return this.aoz(n, -1);
    }

    private boolean ffs(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            return false;
        }
        if (this.aab(sFSlayerConfig) == 2 && n == sFSlayerConfig.getGuideTaskId()) {
            return false;
        }
        String string = rny.aaa(rnw.cmg(this.fcs(4838)), n, System.currentTimeMillis());
        if (string == null) {
            return false;
        }
        nhv.aav(3, "SFSlayerManager", "tryAcceptTask(" + n + ") " + this.coyd.awb() + " refused: handed in this deal period");
        this.coyd.aaa(string, SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public static String aaa(rnw rnw2, int n, long l) {
        int n2;
        if (rnw2 == null || !rnw2.aak(n, l)) {
            return null;
        }
        return "[Slayer] You handed that contract in - it returns in " + n2 + ((n2 = rnw.afe(l)) == 1 ? " minute." : " minutes.");
    }

    public boolean fft(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryAcceptContract")) {
            return false;
        }
        if (!this.xhe()) {
            this.coyd.aaa("[Slayer] Only enrolled Slayers may take contracts. A Slayer Master will sign you up.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (!rnv.ffc(n)) {
            this.coyd.aaa("[Slayer] Invalid tier '" + n + "' - contracts run from tier 1 to 5.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        List list = this.xhj();
        if (list.size() >= this.xhi()) {
            this.coyd.aaa("[Slayer] You are holding " + list.size() + " of " + this.xhi() + " contracts - finish or abandon one, or buy another slot.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (!rnv.aox(this.xhh(), n)) {
            this.coyd.aaa("[Slayer] " + rnv.ffb(n) + " contracts open at Slayer level " + rnv.fez(n) + " - you are level " + this.xhh() + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        rof[] rofArray = sFSlayerConfig.getTasks();
        ArrayList<rof> arrayList = new ArrayList<rof>();
        for (int i = 0; i < rofArray.length; ++i) {
            if (rofArray[i].cpam != n || this.ffn(rofArray[i].jrv) || !sFSlayerConfig.hasLiveQuarry(rofArray[i].jrv)) continue;
            arrayList.add(rofArray[i]);
        }
        if (arrayList.isEmpty()) {
            this.coyd.aaa("[Slayer] No tier " + n + " tasks are available.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        rof rof2 = (rof)arrayList.get(niu.six().ajx(0, arrayList.size() - 1));
        int n2 = this.aaa(rof2, 0);
        list.add(new roa(rof2.jrv, n2, n2));
        this.aiq(list);
        this.coyd.aaa("[Slayer] TASK ACCEPTED: Slay " + n2 + " " + rof2.DisplayName + " (tier " + rof2.cpam + "). " + rof2.cpat, SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public boolean ffu(int n) {
        int n2;
        int n3;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            return false;
        }
        List list = this.xhj();
        if (list.isEmpty()) {
            this.coyd.aaa("[Slayer] You are not holding a contract.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n4 = 0;
        if (n != 0) {
            n4 = -1;
            for (n3 = 0; n3 < list.size(); ++n3) {
                if (((roa)list.get((int)n3)).cozg != n) continue;
                n4 = n3;
                break;
            }
            if (n4 < 0) {
                this.coyd.aaa("[Slayer] You are not holding that contract.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
                return false;
            }
        }
        if ((n3 = rny.xhl()) < (n2 = this.emp(4834))) {
            this.coyd.aaa("[Slayer] You can abandon again in ~" + (n2 - n3) + "m.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (sFSlayerConfig.getCancelGoldFee() > 0) {
            if (this.coyd.azy() == null || !this.coyd.azy().bcz(sFSlayerConfig.getCancelGoldFee())) {
                this.coyd.aaa("[Slayer] Canceling costs " + sFSlayerConfig.getCancelGoldFee() + " gold.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
                return false;
            }
            this.coyd.azy().bda(sFSlayerConfig.getCancelGoldFee());
        }
        this.als(4834, n3 + Math.max(0, Math.round(sFSlayerConfig.getCancelCooldownMinutes())));
        roa roa2 = (roa)list.remove(n4);
        this.aiq(list);
        SFSlayerConfig sFSlayerConfig2 = SFGamelogicInfo.yrl();
        rof rof2 = sFSlayerConfig2 == null ? null : sFSlayerConfig2.getTaskById(roa2.cozg);
        this.coyd.aaa("[Slayer] Abandoned " + (String)(rof2 == null ? "that contract" : rny.ffz(roa2.cozk) + rof2.DisplayName) + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        int n5 = this.aab(sFSlayerConfig);
        if (roa2.cozg == sFSlayerConfig.getGuideTaskId() && (n5 == 3 || n5 == 4)) {
            this.aad(2, sFSlayerConfig);
        }
        return true;
    }

    private int aaa(int n, boolean bl, int n2, SFSlayerConfig sFSlayerConfig) {
        if (!SFResourceConstants.emt(n)) {
            return 0;
        }
        float f = SFResourceConstants.bry(n);
        if (f <= 0.0f) {
            if (coyo.add(n)) {
                nhv.aav(5, "SFSlayerManager", "killXp() monster rt=" + n + " has no initial health - its kills pay no Slayer XP (logged once per type)");
            }
            return 0;
        }
        double d = 1.0 + (double)(this.fgl(0) + (float)this.xhr()) / 100.0;
        if (d < 0.0) {
            d = 0.0;
        }
        double d2 = (double)f * (double)sFSlayerConfig.getSlayerXpPerHp() * d;
        if (n2 > 1) {
            d2 *= (double)rmw.fcx(n2);
        } else if (bl) {
            d2 *= (double)Math.max(0.0f, sFSlayerConfig.getAssistKillCredit());
        }
        return this.coyp.ams(d2);
    }

    private static float ffv(int n) {
        if (!SFResourceConstants.emt(n)) {
            return 0.0f;
        }
        return Math.max(0.0f, SFResourceConstants.bry(n));
    }

    private int xhr() {
        return rnb.bfr(this.coyd.egb(0));
    }

    public void xhs() {
        if (this.coyd == null) {
            return;
        }
        cux cux2 = this.coyd.axi();
        if (cux2 == null || !(cux2.had() instanceof djf)) {
            return;
        }
        int n = this.xhh();
        for (int i = 0; i < coyq.length; ++i) {
            int n2 = SFGamelogicInfo.sbz().arm(coyq[i]);
            if (n2 <= 0 || n < coyr[i]) continue;
            ((djf)cux2.had()).fek(n2);
        }
    }

    private boolean aac(int n, SFSlayerConfig sFSlayerConfig) {
        if (n <= 0 || sFSlayerConfig == null || this.coyd == null || this.coyd.axp() == null) {
            return false;
        }
        int n2 = this.emp(4115);
        int n3 = sFSlayerConfig.getLevelForXp(n2);
        int n4 = n2 > Integer.MAX_VALUE - n ? Integer.MAX_VALUE : n2 + n;
        this.als(4115, n4);
        int n5 = sFSlayerConfig.getLevelForXp(n4);
        this.xhf();
        if (n5 <= n3) {
            return false;
        }
        this.xik();
        this.xil();
        this.xhs();
        int n6 = rnv.fey(n5);
        this.coyd.aaa("[Slayer] SLAYER LEVEL " + n5 + "!" + (String)(n6 > rnv.fey(n3) ? " " + rnv.ffb(n6) + " contracts unlocked!" : ""), SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER_MILESTONE);
        return true;
    }

    private void aaa(roa roa2, rof rof2, SFSlayerConfig sFSlayerConfig, String string) {
        boolean bl;
        int n;
        boolean bl2;
        int n2 = roa2.cozl ? Math.max(1, sFSlayerConfig.getStageReached(rof2.jrv, roa2.cozi, roa2.cozh)) : 0;
        int n3 = sFSlayerConfig.getCommonKills(rof2, roa2.cozi, roa2.cozk);
        int n4 = this.aab(sFSlayerConfig);
        boolean bl3 = rof2.jrv == sFSlayerConfig.getGuideTaskId() && (n4 == 3 || n4 == 4);
        boolean bl4 = bl2 = bl3 || sFSlayerConfig.isContractStageFullReward(rof2.jrv, roa2.cozi, n2);
        if (bl2) {
            this.als(4118, this.emp(4118) + 1);
        }
        int n5 = n2 > 0 ? sFSlayerConfig.getStagedHandInXp(rof2, sFSlayerConfig.getStageThresholds(rof2.jrv, roa2.cozi), n2, roa2.cozk, roa2.xip(), roa2.cozn) : sFSlayerConfig.getContractHandInXp(rof2, roa2.cozi, 0, roa2.cozk, roa2.xip(), roa2.cozn);
        float f = sFSlayerConfig.getTargetPricingHealth(rof2.cpap);
        float f2 = this.fgl(1);
        int n6 = n = n2 > 0 ? sFSlayerConfig.getContractStagePoints(f, rof2, roa2.cozi, n2, f2, roa2.xip(), roa2.cozn, roa2.cozm) : sFSlayerConfig.getContractSinglePoints(f, rof2, n3, f2, roa2.xip(), roa2.cozn);
        if (roa2.cozj) {
            n = Math.round((float)n * (1.0f + sFSlayerConfig.getAnywherePointsBonus()));
        }
        int n7 = n = n2 > 0 ? sFSlayerConfig.applyContractRarityToStagedPay(n, roa2.cozk) : sFSlayerConfig.applyContractRarityToPoints(n, roa2.cozk);
        if (n > 0) {
            n = this.aab((long)n, "contract " + rof2.jrv + " handed in");
        }
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        String string2 = sFSlayerConfig.getCacheResourceForTier(rof2.cpam);
        if (bl2 && string2 != null && string2.length() > 0) {
            this.aab(arrayList, string2, 1);
        }
        ddr ddr2 = bl3 ? rny.fgd(sFSlayerConfig.getGuideTalismanTier()) : this.aaa(sFSlayerConfig, rof2, roa2, n2);
        boolean bl5 = ddr2 != null;
        boolean bl6 = bl = bl3 && bl5;
        if (bl5 && !bl) {
            arrayList.add(ddr2);
        }
        if (!arrayList.isEmpty()) {
            this.ais(arrayList);
        }
        if (bl) {
            this.aaa(ddr2, 1);
        }
        this.coyd.abd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_GENERIC_COMPLEX_QUEST_COMPLETED, n2 > 0 ? rny.aaa(roa2, rof2, n2) : (roa2.cozk != 0 ? new nmd("NOTIFICATION_SLAYER_RARITY_HANDIN", new nlg[]{rny.fga(roa2.cozk), new nly(rof2.DisplayName)}) : new nly("Slayer contract: " + rof2.DisplayName)));
        if (n5 > 0) {
            this.coyd.abd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, new nly("Slayer XP"), new nls(n5));
        }
        if (n > 0) {
            this.coyd.abd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, new nly("Slayer Points"), new nls(n));
        }
        if (bl5 && !bl) {
            this.coyd.abd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, new nly(SFResourceConstants.brt(ddr2.ResourceType)), new nls(1));
        }
        this.aac(n5, sFSlayerConfig);
        this.aaa(roa2, rof2, n2, n, n5, arrayList, bl ? ddr2 : null, string);
        if (bl5 && !bl) {
            this.coyd.aaa("[Slayer] Double-click the sealed talisman to identify it.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER_REWARD);
        }
        this.ffw(rof2.jrv);
        if (bl2) {
            this.xhv();
        }
        if (bl3) {
            this.aad(bl5 ? 5 : 100, sFSlayerConfig);
        }
    }

    private static nlg aaa(roa roa2, rof rof2, int n) {
        nly nly2 = new nly(rof2.DisplayName);
        nly nly3 = new nly(String.valueOf(n));
        if (roa2.cozk != 0) {
            return new nmd("NOTIFICATION_SLAYER_RARITY_STAGE_HANDIN", new nlg[]{rny.fga(roa2.cozk), nly2, nly3});
        }
        return new nmd("NOTIFICATION_SLAYER_STAGE_HANDIN", new nlg[]{nly2, nly3});
    }

    private void aaa(roa roa2, rof rof2, int n, int n2, int n3, List list, ddr ddr2, String string) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            ArrayList<ddr> arrayList = new ArrayList<ddr>(list);
            if (ddr2 != null) {
                arrayList.add(ddr2);
            }
            for (int i = 0; i < arrayList.size(); ++i) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(((ddr)arrayList.get((int)i)).ResourceType).append(":").append(((ddr)arrayList.get((int)i)).gjm);
            }
            long l = Integer.toUnsignedLong(this.coyd.aei());
            cux cux2 = this.coyd.axi();
            long l2 = cux2 == null || cux2.getGUID() == null ? 0L : Integer.toUnsignedLong(cux2.getGUID().getObjectSpaceGUID());
            SFVector3 sFVector3 = null;
            if (cux2 != null && cux2.gdz() != null) {
                sFVector3 = cux2.gdz().gaw();
            }
            String string2 = sFVector3 == null ? "[0,0,0]" : sFVector3.toString();
            String string3 = rof2.DisplayName != null ? rof2.DisplayName : rof2.cpap;
            int n4 = Math.max(0, roa2.cozi - roa2.cozh);
            int n5 = Math.max(0, n2);
            int n6 = Math.max(0, n3);
            int n7 = rny.aaa(rof2);
            nhv.aav(3, "SFSlayerManager", "contract hand-in " + this.coyd.awb() + " account " + l + " character " + l2 + " at " + string2 + ": " + string3 + " (" + rof2.jrv + ") band " + n7 + " " + rnv.fff(roa2.cozk) + (String)(n > 0 ? " stage " + n : " single") + ", " + n4 + " slain" + (roa2.cozj ? ", Anywhere" : "") + " -> " + n5 + " points, " + n6 + " XP, rewards [" + String.valueOf(stringBuilder) + "] via " + string);
            if (this.coyd.getMessageDelegator() == null) {
                return;
            }
            String string4 = "INSERT INTO slayer_contract_log (`AccountID`,`CharacterID`,`Position`,`ContractID`,`ContractName`,`Ledger`,`Rarity`,`Stage`,`Kills`,`Anywhere`,`Points`,`Xp`,`Rewards`,`Route`) Values(" + l + "," + l2 + "," + rny.ada(string2, 40) + "," + Math.max(0, rof2.jrv) + "," + rny.ada(string3, 64) + "," + Math.max(0, Math.min(255, n7)) + "," + rnv.ffe(roa2.cozk) + "," + Math.max(0, Math.min(255, n)) + "," + n4 + "," + (roa2.cozj ? 1 : 0) + "," + n5 + "," + n6 + "," + rny.ada(stringBuilder.toString(), 65535) + "," + rny.ada(string, 16) + ")";
            mam mam2 = (mam)this.coyd.getMessageDelegator().aaq(259, this.coyd.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string4);
            this.coyd.getMessageDelegator().aab(mam2);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFSlayerManager", "logContractHandIn() contract " + (rof2 == null ? -1 : rof2.jrv) + " was paid but not logged: " + String.valueOf(throwable));
        }
    }

    public static int aaa(rof rof2) {
        return SFSlayerConfig.getContractBand(rof2);
    }

    private static String ada(String string, int n) {
        if (string == null || string.trim().isEmpty()) {
            return "''";
        }
        String string2 = string.trim();
        return SFStatsDatabaseObject.aoj(string2.length() > n ? string2.substring(0, n) : string2);
    }

    private rnw xht() {
        rnw rnw2 = rnw.cmg(this.fcs(4838));
        int n = rnw.aff(System.currentTimeMillis());
        rnw rnw3 = rnw2;
        if (rnw2 == null) {
            rnw3 = new rnw(new Random().nextLong() & 0x7FFFFFFFFFFFL, n, 0, 0);
        } else if (rnw2.coxs != n) {
            rnw3 = new rnw(rnw2.coxr, n, 0, rnw2.coxu, rnw2.coxv).aaa(rnw2);
        }
        if (rnw3 != rnw2) {
            this.acz(4838, rnw3.xhb());
        }
        return rnw3;
    }

    public void xhu() {
        String string;
        if (this.coyd.axp() == null) {
            return;
        }
        rnw rnw2 = this.xht();
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        String string2 = string = sFSlayerConfig == null ? null : this.aaa(sFSlayerConfig);
        if (string == null) {
            nhv.aav(3, "SFSlayerManager", "refreshDeal() " + this.coyd.awb() + " - no Slayer camp found near the player, Nearby stays at '" + rnw2.coxv + "'");
            return;
        }
        if (!string.equals(rnw2.coxv)) {
            this.acz(4838, rnw2.cmf(string).xhb());
        }
    }

    private void xhv() {
        if (this.coyd.axp() == null) {
            return;
        }
        rnw rnw2 = this.xht();
        this.acz(4838, new rnw(rnw2.coxr, rnw2.coxs, 0, rnw2.coxu + 1, rnw2.coxv).aaa(rnw2).xhb());
    }

    private void ffw(int n) {
        if (this.coyd.axp() == null) {
            return;
        }
        rnw rnw2 = rnw.cmg(this.fcs(4838));
        if (rnw2 == null) {
            rnw2 = this.xht();
        }
        this.acz(4838, rnw2.aaj(n, System.currentTimeMillis()).xhb());
    }

    public boolean ffx(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryRedeal")) {
            return false;
        }
        if (!this.xhe()) {
            this.coyd.aaa("[Slayer] Only enrolled Slayers are dealt contracts.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (this.xhj().size() >= this.xhi()) {
            this.coyd.aaa("[Slayer] Your contract slots are full - finish or abandon a contract first.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            nhv.aav(3, "SFSlayerManager", "tryRedeal() " + this.coyd.awb() + " refused: slots full (" + this.xhj().size() + "/" + this.xhi() + ")");
            return false;
        }
        rnw rnw2 = this.xht();
        int n2 = rnw2.xhd();
        if (n2 != n) {
            this.coyd.aaa("[Slayer] The price of new postings changed to " + n2 + " points - press again to pay it.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            nhv.aav(3, "SFSlayerManager", "tryRedeal() " + this.coyd.awb() + " quoted " + n + ", price is " + n2 + " - refused, nothing charged");
            return false;
        }
        int n3 = this.emp(4120);
        if (n2 > n3) {
            this.coyd.aaa("[Slayer] New postings cost " + n2 + " points - you have " + n3 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (n2 > 0) {
            this.als(4120, n3 - n2);
        }
        rnw rnw3 = new rnw(rnw2.coxr, rnw2.coxs, rnw2.coxt + 1, rnw2.coxu + 1, rnw2.coxv).aaa(rnw2);
        this.acz(4838, rnw3.xhb());
        nhv.aav(3, "SFSlayerManager", "tryRedeal() " + this.coyd.awb() + " paid " + n2 + " - redeal " + rnw3.coxt + " this period, next costs " + rnw3.xhd());
        this.coyd.aaa("[Slayer] New contracts posted" + (String)(n2 > 0 ? " for " + n2 + " points." : ".") + " The next postings cost " + rnw3.xhd() + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public boolean ffy(int n) {
        rof rof2;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof3 = rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n);
        if (rof2 == null) {
            return true;
        }
        if (this.aab(sFSlayerConfig) == 2 && n == sFSlayerConfig.getGuideTaskId()) {
            return true;
        }
        rnw rnw2 = rnw.cmg(this.fcs(4838));
        if (rnw2 == null) {
            rnw2 = this.xht();
        }
        return rnw2.aaa(sFSlayerConfig, rof2.cpau, n);
    }

    private boolean aaa(SFSlayerConfig sFSlayerConfig, rof rof2) {
        rnw rnw2 = rnw.cmg(this.fcs(4838));
        return rnw2 != null && rnw2.aab(sFSlayerConfig, rof2.cpau, rof2.jrv);
    }

    private int aab(SFSlayerConfig sFSlayerConfig, rof rof2) {
        rnw rnw2 = rnw.cmg(this.fcs(4838));
        if (rnw2 == null || !rnw2.aaa(sFSlayerConfig, rof2.cpau, rof2.jrv)) {
            return 0;
        }
        return rnw2.aac(sFSlayerConfig, rof2.jrv, this.xhh());
    }

    private static String ffz(int n) {
        return n == 0 ? "" : rnv.fff(n) + " ";
    }

    private static nlg fga(int n) {
        return new nmc("slayer_rarity_" + rnv.ffe(n));
    }

    private String aaa(SFSlayerConfig sFSlayerConfig) {
        cux cux2 = this.coyd.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return null;
        }
        SFVector3 sFVector3 = cux2.gdz().gav();
        return sFVector3 == null ? null : sFSlayerConfig.nearestDealPoint(sFVector3.x, sFVector3.z);
    }

    public boolean xhw() {
        int n;
        cux cux2 = this.coyd.axi();
        if (cux2 == null || cux2.hag() == null || cux2.hag().fgb() == null) {
            nhv.aav(5, "SFSlayerManager", "purgeTalismans() no character inventory on this node");
            this.coyd.aaa("[Slayer] Your inventory could not be read - try relogging.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        cec cec2 = (cec)cux2.hag().fgb();
        ArrayList<cdi> arrayList = new ArrayList<cdi>();
        List list = cec2.fqg();
        for (n = 0; list != null && n < list.size(); ++n) {
            int n2;
            cdi cdi2 = (cdi)list.get(n);
            if (cdi2 == null || !rnv.fes(n2 = cdi2.getResourceType()) && !rny.fge(n2)) continue;
            arrayList.add(cdi2);
        }
        n = 0;
        for (int i = 0; i < arrayList.size(); ++i) {
            cdi cdi3 = (cdi)arrayList.get(i);
            ngg ngg2 = cec2.fmj().ass(cdi3.getGUID());
            if (ngg2 == null) {
                nhv.aav(5, "SFSlayerManager", "purgeTalismans() could not lock " + String.valueOf(cdi3.getGUID()) + " - left in place");
                continue;
            }
            fws fws2 = (fws)this.coyd.getMessageDelegator().aap(7940, this.coyd.getGUID(), cec2.getGUID());
            fws2.ili = cdi3.getGUID();
            fws2.ord = ngg2;
            fws2.aikh = true;
            fws2.aikj = false;
            fws2.aiki = false;
            this.coyd.getMessageDelegator().abd(fws2);
            ++n;
        }
        nhv.aav(3, "SFSlayerManager", "purgeTalismans() destroyed " + n + " talisman(s) of " + arrayList.size() + " found");
        this.coyd.aaa("[Slayer] DEV: destroyed " + n + " talisman(s). Roll a fresh one - anything from before tonight can never show its stats.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public static String fgb(int n) {
        return coyw + rnv.cosx[rny.fgc(n)];
    }

    private static int fgc(int n) {
        return Math.min(Math.max(n, 1), rnv.cosx.length - 1);
    }

    public static ddr fgd(int n) {
        String string = rny.fgb(n);
        int n2 = SFGamelogicInfo.sby().arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSlayerManager", "makeUnidentifiedTalisman() Missing resource " + string);
            return null;
        }
        ddr ddr2 = new ddr();
        ddr2.ResourceType = n2;
        ddr2.gjm = 1;
        return ddr2;
    }

    public static boolean fge(int n) {
        return rny.fgf(n) > 0;
    }

    public static int fgf(int n) {
        if (n <= 0) {
            return 0;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null || !string.startsWith(coyw)) {
            return 0;
        }
        String string2 = string.substring(coyw.length()).trim();
        for (int i = 1; i < rnv.cosx.length; ++i) {
            if (!rnv.cosx[i].equals(string2)) continue;
            return i;
        }
        return 0;
    }

    public boolean adf(cdi cdi2) {
        if (cdi2 == null) {
            return false;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "identifyTalisman")) {
            return false;
        }
        int n = rny.fgf(cdi2.getResourceType());
        if (n <= 0) {
            nhv.aav(5, "SFSlayerManager", "identifyTalisman() refused: resource " + cdi2.getResourceType() + " is not a sealed talisman");
            return false;
        }
        boolean bl = this.aab(sFSlayerConfig) == 5;
        ddr ddr2 = rny.aad(sFSlayerConfig, n, bl ? rnv.fep(this.emp(4841)) : -1);
        if (ddr2 == null) {
            nhv.aav(5, "SFSlayerManager", "identifyTalisman() could not roll a tier " + n + " talisman");
            this.coyd.aaa("[Slayer] The seal will not break. Report this.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        arrayList.add(ddr2);
        this.ais(arrayList);
        this.coyd.aaa("[Slayer] The seal breaks: a " + rnv.cosx[n] + " talisman.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        if (bl) {
            this.aad(6, sFSlayerConfig);
        }
        return true;
    }

    public boolean fgg(int n) {
        int n2;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled() || this.coyd.axp() == null) {
            return false;
        }
        int n3 = Math.min(5, Math.max(1, n));
        String[] stringArray = sFSlayerConfig.getRewardRows("t" + n3);
        if (stringArray.length == 0) {
            this.coyd.aaa("[Slayer] This cache seems empty (no reward table).", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n4 = sFSlayerConfig.getCacheRollsForTier(n3);
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        int n5 = 0;
        int[] nArray = new int[stringArray.length];
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            String[] stringArray2 = stringArray[n2].split("\\|");
            nArray[n2] = stringArray2.length >= 5 ? rny.abz(stringArray2[4], 1) : 1;
            n5 += nArray[n2];
        }
        block1: for (n2 = 0; n2 < n4 && n5 > 0; ++n2) {
            int n6 = niu.six().ajx(1, n5);
            for (int i = 0; i < stringArray.length; ++i) {
                if ((n6 -= nArray[i]) > 0) continue;
                String[] stringArray3 = stringArray[i].split("\\|");
                if (stringArray3.length < 5) continue block1;
                int n7 = rny.abz(stringArray3[2], 1);
                int n8 = rny.abz(stringArray3[3], n7);
                this.aab(arrayList, stringArray3[1].trim(), n7 + niu.six().ajx(0, Math.max(0, n8 - n7)));
                continue block1;
            }
        }
        ddr ddr2 = this.aac(sFSlayerConfig, n3);
        if (ddr2 != null) {
            arrayList.add(ddr2);
        }
        if (arrayList.isEmpty()) {
            this.coyd.aaa("[Slayer] The cache was empty. Unlucky.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return true;
        }
        this.ais(arrayList);
        this.coyd.aaa("[Slayer] Cache opened - " + arrayList.size() + " reward(s) added to your pack." + (ddr2 != null ? " A SLAYER TALISMAN gleams among them!" : ""), SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    private ddr aac(SFSlayerConfig sFSlayerConfig, int n) {
        int n2;
        String[] stringArray = sFSlayerConfig.getTalismanOddsByTier().split(";");
        if (n < 1 || n > stringArray.length) {
            return null;
        }
        String[] stringArray2 = stringArray[n - 1].split(":");
        if (stringArray2.length != 2) {
            return null;
        }
        float f = rny.aal(stringArray2[0], 0.0f);
        if (!niu.six().agu(f)) {
            return null;
        }
        String[] stringArray3 = stringArray2[1].split(",");
        int n3 = 0;
        int[] nArray = new int[stringArray3.length];
        for (n2 = 0; n2 < stringArray3.length; ++n2) {
            nArray[n2] = rny.abz(stringArray3[n2], 0);
            n3 += nArray[n2];
        }
        if (n3 <= 0) {
            return null;
        }
        n2 = niu.six().ajx(1, n3);
        int n4 = 1;
        for (int i = 0; i < nArray.length; ++i) {
            if ((n2 -= nArray[i]) > 0) continue;
            n4 = i + 1;
            break;
        }
        return rny.fgd(n4);
    }

    public boolean xhx() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryBuyCacheKey")) {
            return false;
        }
        if (!this.xhe()) {
            return this.cmk("tryBuyCacheKey");
        }
        int n = sFSlayerConfig.getCacheKeyPointCost();
        if (n <= 0) {
            this.coyd.aaa("[Slayer] Keys are not for sale.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n2 = this.emp(4120);
        if (n2 < n) {
            this.coyd.aaa("[Slayer] A Slayer Cache Key costs " + n + " Slayer Points. You have " + n2 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        this.aab(arrayList, "r_Slayer Cache Key", 1);
        if (arrayList.isEmpty()) {
            this.coyd.aaa("[Slayer] The keysmith has nothing to sell - nothing was charged.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        this.als(4120, n2 - n);
        this.ais(arrayList);
        this.coyd.aaa("[Slayer] A Slayer Cache Key, bought for " + n + " Slayer Points. " + (n2 - n) + " remain. Find a Slayer Cache.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    public void apa(int n, int n2) {
        int n3 = Math.max(1, Math.min(20, n2));
        switch (n) {
            case 3: {
                this.xhm();
                return;
            }
            case 5: {
                this.xho();
                return;
            }
            case 4: {
                this.aam(1, 750, "the slow recall");
                return;
            }
            case 0: 
            case 1: 
            case 2: {
                for (int i = 0; i < n3; ++i) {
                    boolean bl;
                    boolean bl2 = n == 0 ? this.xhx() : (bl = this.bxq(n == 2));
                    if (bl) continue;
                    return;
                }
                return;
            }
        }
        nhv.aav(5, "SFSlayerManager", "tryBuy() unknown purchase kind " + n + " - nothing sold.");
        this.coyd.aaa("[Slayer] The Slayer Master does not sell that.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    public boolean bxq(boolean bl) {
        int n;
        String string;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "tryBuyOrb")) {
            return false;
        }
        String string2 = string = bl ? "An Ancient Orb" : "A Mastery Orb";
        if (!this.xhe()) {
            return this.cmk("tryBuyOrb");
        }
        int n2 = n = bl ? sFSlayerConfig.getAncientOrbPointCost() : sFSlayerConfig.getMasteryOrbPointCost();
        if (n <= 0) {
            this.coyd.aaa("[Slayer] " + string + " is not for sale.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        int n3 = this.emp(4120);
        if (n3 < n) {
            this.coyd.aaa("[Slayer] " + string + " costs " + n + " Slayer Points. You have " + n3 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        this.aab(arrayList, bl ? "r_Ancient Orb" : "r_Mastery Orb", 1);
        if (arrayList.isEmpty()) {
            nhv.aav(5, "SFSlayerManager", "tryBuyOrb() " + (bl ? "r_Ancient Orb" : "r_Mastery Orb") + " did not resolve - nothing sold, nothing charged.");
            this.coyd.aaa("[Slayer] The Slayer Master has no orbs to sell - nothing was charged.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        this.als(4120, n3 - n);
        this.ais(arrayList);
        this.coyd.aaa("[Slayer] " + string + ", bought for " + n + " Slayer Points. " + (n3 - n) + " remain.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    private ddr aad(SFSlayerConfig sFSlayerConfig, int n) {
        int n2 = this.aae(sFSlayerConfig, n);
        return n2 <= 0 ? null : rny.fgd(n2);
    }

    private ddr aaa(SFSlayerConfig sFSlayerConfig, rof rof2, roa roa2, int n) {
        int n2 = rof2.cpam;
        int n3 = roa2.cozk;
        float f = this.fgl(4);
        boolean bl = f > 0.0f && niu.six().agu(Math.min(1.0f, f / 100.0f));
        int n4 = sFSlayerConfig.rollHandInTalismanTier(n2, n3, bl, rof2.jrv, roa2.cozi, n, roa2.cozm, new rnz(this));
        if (n3 != 0 || n > 0) {
            nhv.aav(3, "SFSlayerManager", "rollSealedTalismanForContract() " + this.coyd.awb() + " band " + n2 + " " + rnv.fff(n3) + (String)(n > 0 ? " stage " + n + " kills x" + sFSlayerConfig.getContractTalismanKillFactor(rof2.jrv, roa2.cozi, n, roa2.cozm) : "") + (bl ? " (luck)" : "") + " -> talisman tier " + n4);
        }
        return n4 <= 0 ? null : rny.fgd(n4);
    }

    private int aae(SFSlayerConfig sFSlayerConfig, int n) {
        float f;
        int n2;
        String[] stringArray = sFSlayerConfig.getTalismanOddsByTier().split(";");
        if (n < 1 || n > stringArray.length) {
            return 0;
        }
        String[] stringArray2 = stringArray[n - 1].split(":");
        if (stringArray2.length != 2) {
            return 0;
        }
        String[] stringArray3 = stringArray2[1].split(",");
        int n3 = 0;
        int[] nArray = new int[stringArray3.length];
        for (n2 = 0; n2 < stringArray3.length; ++n2) {
            nArray[n2] = rny.abz(stringArray3[n2], 0);
            n3 += nArray[n2];
        }
        if (n3 <= 0) {
            return 0;
        }
        n2 = niu.six().ajx(1, n3);
        int n4 = 1;
        for (int i = 0; i < nArray.length; ++i) {
            if ((n2 -= nArray[i]) > 0) continue;
            n4 = i + 1;
            break;
        }
        if ((f = this.fgl(4)) > 0.0f && niu.six().agu(Math.min(1.0f, f / 100.0f))) {
            int n5 = 1;
            int n6 = niu.six().ajx(1, n3);
            for (int i = 0; i < nArray.length; ++i) {
                if ((n6 -= nArray[i]) > 0) continue;
                n5 = i + 1;
                break;
            }
            if (n5 > n4) {
                n4 = n5;
            }
        }
        return n4;
    }

    public static ddr aab(SFSlayerConfig sFSlayerConfig, String string) {
        int n;
        if (sFSlayerConfig == null || string == null || string.trim().length() == 0) {
            return null;
        }
        String[] stringArray = string.trim().split(":");
        if (stringArray.length != 2) {
            return null;
        }
        if (!niu.six().agu(rny.aal(stringArray[0], 0.0f))) {
            return null;
        }
        String[] stringArray2 = stringArray[1].split(",");
        int n2 = 0;
        int[] nArray = new int[stringArray2.length];
        for (n = 0; n < stringArray2.length; ++n) {
            nArray[n] = rny.abz(stringArray2[n], 0);
            n2 += nArray[n];
        }
        if (n2 <= 0) {
            return null;
        }
        n = niu.six().ajx(1, n2);
        int n3 = 1;
        for (int i = 0; i < nArray.length; ++i) {
            if ((n -= nArray[i]) > 0) continue;
            n3 = i + 1;
            break;
        }
        return rny.fgd(n3);
    }

    private static float fgh(int n) {
        return rnv.feq(n) ? 1.0f : 0.1f;
    }

    private static float abz(int n, float f) {
        return rnv.feq(n) ? (float)Math.round(f) : (float)Math.round(f * 10.0f) / 10.0f;
    }

    public static ddr aaf(SFSlayerConfig sFSlayerConfig, int n) {
        return rny.aad(sFSlayerConfig, n, -1);
    }

    public static List aaa(SFSlayerConfig sFSlayerConfig, int n, int n2, int n3) {
        int n4;
        int n5;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        for (int i = 0; i < rnv.covs.length; ++i) {
            float[] fArray;
            n5 = rnv.covs[i];
            if (n < sFSlayerConfig.getStatMinTier(n5) || (fArray = sFSlayerConfig.getTalismanBand(n5, n))[1] <= 0.0f || rny.fgh(n5) > rny.abz(n5, fArray[1]) || (n4 = sFSlayerConfig.getStatWeight(n5)) <= 0) continue;
            arrayList.add(n5);
            arrayList2.add(n4);
        }
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>(n3);
        for (n5 = 0; n5 < n3 && !arrayList.isEmpty(); ++n5) {
            int n6;
            int n7 = n6 = n5 == 0 && n2 >= 0 ? arrayList.indexOf(n2) : -1;
            if (n6 >= 0) {
                n4 = n6;
            } else {
                int n8;
                int n9 = 0;
                for (n8 = 0; n8 < arrayList2.size(); ++n8) {
                    n9 += ((Integer)arrayList2.get(n8)).intValue();
                }
                if (n9 <= 0) break;
                n8 = niu.six().ajx(1, n9);
                n4 = arrayList2.size() - 1;
                for (int i = 0; i < arrayList2.size(); ++i) {
                    if ((n8 -= ((Integer)arrayList2.get(i)).intValue()) > 0) continue;
                    n4 = i;
                    break;
                }
            }
            arrayList3.add((Integer)arrayList.remove(n4));
            arrayList2.remove(n4);
        }
        return arrayList3;
    }

    public static ddr aad(SFSlayerConfig sFSlayerConfig, int n, int n2) {
        Object object;
        int n3;
        String string = "r_Slayer Talisman " + rnv.cosx[Math.min(Math.max(n, 1), 5)];
        int n4 = SFGamelogicInfo.sby().arm(string);
        if (n4 <= 0) {
            nhv.aav(5, "SFSlayerManager", "rollTalisman() Missing resource " + string);
            return null;
        }
        ddr ddr2 = new ddr();
        ddr2.ResourceType = n4;
        ddr2.gjm = 1;
        int n5 = rnv.cotd[Math.min(Math.max(n, 1), 5)];
        List list = rny.aaa(sFSlayerConfig, n, n2, n5);
        ArrayList<afu> arrayList = new ArrayList<afu>();
        for (int i = 0; i < list.size(); ++i) {
            n3 = (Integer)list.get(i);
            object = sFSlayerConfig.getTalismanBand(n3, n);
            float f = niu.six().abx(object[0], object[1]);
            int n6 = sFSlayerConfig.getStatRollBias(n3);
            for (int j = 1; j < n6; ++j) {
                float f2 = niu.six().abx((float)object[0], (float)object[1]);
                if (!(f2 < f)) continue;
                f = f2;
            }
            if ((f = rny.abz(n3, f)) < rny.fgh(n3)) {
                f = rny.fgh(n3);
            }
            afu afu2 = new afu();
            afu2.setType(rnv.covt[n3]);
            afu2.aak(f);
            arrayList.add(afu2);
        }
        ddr2.caq = arrayList.toArray(new afm[arrayList.size()]);
        StringBuilder stringBuilder = new StringBuilder();
        for (n3 = 0; n3 < arrayList.size(); ++n3) {
            object = (afu)arrayList.get(n3);
            if (n3 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(SFAttributeTypes.adx(((afm)object).getType())).append('=').append(((afu)object).aom());
        }
        if (arrayList.size() < n5) {
            nhv.aav(5, "SFSlayerManager", "rollTalisman() tier " + n + " could only fill " + arrayList.size() + " of " + n5 + " roll(s) - TalismanBands has too few usable stats at this tier");
        }
        nhv.aav(3, "SFSlayerManager", "rollTalisman() tier " + n + " (" + rnv.cosx[Math.min(Math.max(n, 1), 5)] + ") rolled " + arrayList.size() + " of " + n5 + " stat(s): " + (arrayList.isEmpty() ? "NOTHING" : stringBuilder.toString()));
        return ddr2;
    }

    public int aab(SFSlayerConfig sFSlayerConfig) {
        if (sFSlayerConfig == null || !sFSlayerConfig.isGuideEnabled() || this.coyd.axp() == null) {
            return 100;
        }
        return this.emp(4840);
    }

    private void aad(int n, SFSlayerConfig sFSlayerConfig) {
        int n2 = this.emp(4840);
        if (n2 == n) {
            return;
        }
        this.als(4840, n);
        this.coyf = System.currentTimeMillis();
        nhv.aav(3, "SFSlayerManager", "setGuideStep() " + this.coyd.awb() + " " + n2 + " -> " + n);
        String string = this.aae(n, sFSlayerConfig);
        if (string != null) {
            this.coyd.aaa("[Slayer] " + string, SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER_MILESTONE);
        }
        if (n == 100 && sFSlayerConfig != null && sFSlayerConfig.getGuideRewardPoints() > 0) {
            int n3 = this.aab((long)sFSlayerConfig.getGuideRewardPoints(), "the guide's reward");
            this.coyd.abd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, new nly("Slayer Points"), new nls(n3));
        }
    }

    private String aae(int n, SFSlayerConfig sFSlayerConfig) {
        rof rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(sFSlayerConfig.getGuideTaskId());
        String string = rof2 == null ? "your first quarry" : rof2.DisplayName;
        switch (n) {
            case 1: {
                return "Every Slayer walks a path. Choose yours.";
            }
            case 2: {
                return "Your first contract: " + sFSlayerConfig.getGuideKills() + " " + string + ". Take it at the contract board beside the Slayer Master.";
            }
            case 3: {
                return "Hunt " + string + ". Your progress shows on the contract.";
            }
            case 4: {
                return "Contract complete. Return to a Slayer Master or any contract board for your reward.";
            }
            case 5: {
                return "Double-click the sealed talisman in your backpack to identify it.";
            }
            case 6: {
                return "Wear it: drag the talisman into the Talisman slot of your paperdoll.";
            }
            case 7: {
                return "Before you go: read the Slayer's rule.";
            }
            case 100: {
                return "You are a Slayer. The Modifiers tab shows what your talisman gives. Take your next contract at the board.";
            }
        }
        return null;
    }

    public void xhy() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled()) {
            return;
        }
        if (!sFSlayerConfig.isGuideEnabled()) {
            if (!this.xhe() && !this.xhz()) {
                this.cml("the guide is off, signed up at the visit");
            }
            return;
        }
        int n = this.aab(sFSlayerConfig);
        if (n == 0) {
            this.aad(1, sFSlayerConfig);
        } else if (!this.xhe()) {
            this.fgi(n);
        } else {
            this.aag(sFSlayerConfig, n);
        }
        this.cmm("a Slayer Master visit");
    }

    private boolean xhz() {
        return System.currentTimeMillis() - this.coyy <= 60000L;
    }

    private void fgi(int n) {
        if (n == 1) {
            return;
        }
        if (this.xhz()) {
            nhv.aav(3, "SFSlayerManager", "repairLostEnrolment() " + this.coyd.awb() + " on step " + n + " - the enrolment grant is still on its way");
            return;
        }
        nhv.aav(3, "SFSlayerManager", "repairLostEnrolment() " + this.coyd.awb() + " chose a path (step " + n + ") but holds no s_Slayer");
        this.cml("the enrolment grant was lost, sent again");
    }

    private boolean cml(String string) {
        int n = SFGamelogicInfo.sbz() == null ? 0 : SFGamelogicInfo.sbz().arm(coyi);
        cux cux2 = this.coyd.axi();
        if (n <= 0 || cux2 == null || cux2.getGUID() == null || this.coyd.getMessageDelegator() == null) {
            nhv.aav(5, "SFSlayerManager", "enrolFree() " + this.coyd.awb() + " (" + string + ") refused: " + (n <= 0 ? "no s_Slayer in the skill tree" : "no character object or message delegator"));
            this.coyd.aaa("[Slayer] The Slayer Master could not sign you up. Try again.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        dni dni2 = new dni();
        dni2.SkillType = n;
        dni2.SkillLevel = bzt.azr(n);
        fok fok2 = (fok)this.coyd.getMessageDelegator().aap(9235, this.coyd.getGUID(), cux2.getGUID().getOSGUID());
        fok2.hig = SFFunctionConstants.nip;
        fok2.SourceObjectGUID = cux2.getGUID();
        fok2.TargetObjectGUID = cux2.getGUID();
        fok2.nsh = new dni[]{dni2};
        fok2.ahwh = false;
        this.coyd.getMessageDelegator().abd(fok2);
        this.coyy = System.currentTimeMillis();
        nhv.aav(3, "SFSlayerManager", "enrolFree() " + this.coyd.awb() + " - " + string + ": s_Slayer granted, no gold taken");
        this.coyd.aaa("[Slayer] You are now a Slayer.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        return true;
    }

    private static String fgj(int n) {
        try {
            SFTrainingRule sFTrainingRule;
            int n2 = SFSkillConstants.aqr(qsz.fbg(n));
            SFTrainingRule sFTrainingRule2 = sFTrainingRule = n2 > 0 ? dho.byx(n2) : null;
            if (sFTrainingRule != null && sFTrainingRule.TrainingCost > 0.0f) {
                return String.format(Locale.US, "%,d", Math.round(sFTrainingRule.TrainingCost));
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        return "10";
    }

    private boolean xia() {
        return System.currentTimeMillis() - this.coyz <= 60000L;
    }

    public void cmm(String string) {
        if (this.coyd.axp() == null) {
            return;
        }
        int n = this.emp(4841);
        qta qta2 = this.coyd.vin();
        if (!qsz.elf(n) || qta2 == null || qta2.xdk()) {
            return;
        }
        String string2 = qsz.eli(n);
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || !sFPveMasteryConfig.isMasteryAvailable(n)) {
            nhv.aav(3, "SFSlayerManager", "repairOwedPathMastery() " + this.coyd.awb() + " (" + string + ") walks the " + string2 + " path, which is not available - nothing granted");
            return;
        }
        if (this.xia()) {
            nhv.aav(3, "SFSlayerManager", "repairOwedPathMastery() " + this.coyd.awb() + " (" + string + ") - the free " + string2 + " mastery is still on its way");
            return;
        }
        nhv.aav(3, "SFSlayerManager", "repairOwedPathMastery() " + this.coyd.awb() + " (" + string + ") walks the " + string2 + " path but knows no mastery - granting it");
        this.adb(n, string + " repair");
    }

    private boolean adb(int n, String string) {
        String string2;
        qta qta2 = this.coyd.vin();
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        boolean bl = qsz.elf(n);
        String string3 = string2 = bl ? qsz.eli(n) : "that";
        if (!(qta2 != null && sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled() && bl && sFPveMasteryConfig.isMasteryAvailable(n))) {
            nhv.aav(5, "SFSlayerManager", "grantPathMastery(" + n + ") " + this.coyd.awb() + " (" + string + ") refused: the mastery system is off or the mastery is not available");
            this.coyd.aaa("[Slayer] The Slayer Master could not teach you " + string2 + ". Speak to him again.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (qta2.fbt(n)) {
            nhv.aav(3, "SFSlayerManager", "grantPathMastery() " + this.coyd.awb() + " (" + string + ") already knows " + string2 + " - nothing to grant");
            return false;
        }
        boolean bl2 = qta2.xdk();
        qta2.acy(bl2 ? 0 : n, string);
        if (bl2) {
            nhv.aav(3, "SFSlayerManager", "grantPathMastery() " + this.coyd.awb() + " (" + string + ") already knows a mastery - the free one is spent, " + string2 + " not granted");
            this.coyd.aaa("[Slayer] Only your first mastery is free. " + string2 + " costs " + rny.fgj(n) + " gold at a Slayer Master.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        if (this.xia()) {
            nhv.aav(3, "SFSlayerManager", "grantPathMastery() " + this.coyd.awb() + " (" + string + ") - a free mastery is already on its way, " + string2 + " not granted");
            this.coyd.aaa("[Slayer] Your free mastery is already on its way.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        String string4 = qsz.fbg(n);
        if (qta2.fbv(n)) {
            nhv.aav(3, "SFSlayerManager", "grantPathMastery() " + this.coyd.awb() + " (" + string + ") holds " + string4 + " unlearned - learning it as the free mastery");
            return qta2.fbu(n);
        }
        int n2 = SFGamelogicInfo.sbz() == null ? 0 : SFGamelogicInfo.sbz().arm(string4);
        cux cux2 = this.coyd.axi();
        if (n2 <= 0 || cux2 == null || cux2.getGUID() == null || this.coyd.getMessageDelegator() == null) {
            nhv.aav(5, "SFSlayerManager", "grantPathMastery() " + this.coyd.awb() + " (" + string + ") refused: " + (String)(n2 <= 0 ? "no " + string4 + " in the skill tree" : "no character object or message delegator"));
            this.coyd.aaa("[Slayer] The Slayer Master could not teach you " + string2 + ". Speak to him again.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return false;
        }
        dni dni2 = new dni();
        dni2.SkillType = n2;
        dni2.SkillLevel = bzt.azr(n2);
        fok fok2 = (fok)this.coyd.getMessageDelegator().aap(9235, this.coyd.getGUID(), cux2.getGUID().getOSGUID());
        fok2.hig = SFFunctionConstants.nip;
        fok2.SourceObjectGUID = cux2.getGUID();
        fok2.TargetObjectGUID = cux2.getGUID();
        fok2.nsh = new dni[]{dni2};
        fok2.ahwh = false;
        this.coyd.getMessageDelegator().abd(fok2);
        this.coyz = System.currentTimeMillis();
        nhv.aav(3, "SFSlayerManager", "grantPathMastery() " + this.coyd.awb() + " - " + string + ": " + string4 + " granted, no gold taken");
        return true;
    }

    private void aag(SFSlayerConfig sFSlayerConfig, int n) {
        if (!this.coze.isEmpty()) {
            return;
        }
        if (!(n != 3 && n != 4 || this.ffn(sFSlayerConfig.getGuideTaskId()))) {
            nhv.aav(3, "SFSlayerManager", "reconcileGuide() " + this.coyd.awb() + " lost the guided contract on step " + n);
            this.aad(2, sFSlayerConfig);
            return;
        }
        if (n == 6) {
            this.xif();
            if (!this.coye.isEmpty()) {
                this.aad(7, sFSlayerConfig);
                return;
            }
        }
        if (!(n != 5 && n != 6 || System.currentTimeMillis() - this.coyf <= 60000L || this.xib())) {
            nhv.aav(3, "SFSlayerManager", "reconcileGuide() " + this.coyd.awb() + " carries no talisman on step " + n + " - on to the lesson");
            this.coyd.aaa("[Slayer] Your first talisman is gone. Hear the Slayer's rule all the same.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            this.aad(7, sFSlayerConfig);
        }
    }

    private boolean xib() {
        cux cux2 = this.coyd.axi();
        if (cux2 == null || cux2.hag() == null || cux2.hag().fgb() == null) {
            return true;
        }
        if (!(cux2.hag().fgb() instanceof cec)) {
            return true;
        }
        List list = ((cec)cux2.hag().fgb()).fqg();
        for (int i = 0; list != null && i < list.size(); ++i) {
            cdi cdi2 = (cdi)list.get(i);
            if (cdi2 == null || !rnv.fes(cdi2.getResourceType()) && !rny.fge(cdi2.getResourceType())) continue;
            return true;
        }
        return false;
    }

    public void fgk(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (this.aab(sFSlayerConfig) != 1) {
            nhv.aav(3, "SFSlayerManager", "chooseGuidePath(" + n + ") " + this.coyd.awb() + " is on guide step " + this.aab(sFSlayerConfig) + " - nothing to choose");
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (!qsz.elf(n) || sFPveMasteryConfig != null && !sFPveMasteryConfig.isMasteryAvailable(n)) {
            nhv.aav(5, "SFSlayerManager", "chooseGuidePath(" + n + ") " + this.coyd.awb() + " - not a live mastery, refused");
            this.coyd.aaa("[Slayer] That path is not open. Choose another.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        this.aaf(n, sFSlayerConfig);
    }

    public void xic() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (this.aab(sFSlayerConfig) != 7) {
            nhv.aav(3, "SFSlayerManager", "completeGuideLesson() " + this.coyd.awb() + " is on guide step " + this.aab(sFSlayerConfig) + " - no lesson open");
            return;
        }
        this.aad(100, sFSlayerConfig);
    }

    private void aaf(int n, SFSlayerConfig sFSlayerConfig) {
        if (!this.xhe() && !this.cml("walks the " + n + " path")) {
            return;
        }
        this.als(4841, n);
        if (n > 0) {
            this.coyd.aaa("[Slayer] You walk the " + qsz.eli(n) + " path.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        this.adb(n, "walks the " + n + " path");
        this.aad(this.ffn(sFSlayerConfig.getGuideTaskId()) ? 3 : 2, sFSlayerConfig);
    }

    public void xid() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        this.xie();
        this.xif();
        if (this.aab(sFSlayerConfig) == 6 && !this.coye.isEmpty()) {
            this.aad(7, sFSlayerConfig);
        }
    }

    public void xie() {
        this.cozb = 0L;
    }

    private void xif() {
        int n;
        cdi cdi2;
        long l = System.currentTimeMillis();
        if (l - this.cozb < 5000L) {
            return;
        }
        this.cozb = l;
        cdi[] cdiArray = new cdi[3];
        int n2 = this.xhn();
        try {
            if (this.coyd.axi() != null && this.coyd.axi().hag() != null && this.coyd.axi().hag().fgb() != null) {
                for (cem cem2 : this.coyd.axi().hag().fgb().fmi().fqr().values()) {
                    int n3;
                    if (!(cem2.frw() instanceof cdi) || !(cdi2 = (cdi)cem2.frw()).dpb() || !rnv.fes(cdi2.getResourceType()) || (n3 = cdi2.cbj()) < 0 || n3 >= n2 || n3 >= cdiArray.length) continue;
                    cdiArray[n3] = cdi2;
                }
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFSlayerManager", "scanEquippedTalisman() " + String.valueOf(exception));
        }
        ArrayList<cdi> arrayList = new ArrayList<cdi>(cdiArray.length);
        for (n = 0; n < cdiArray.length; ++n) {
            if (cdiArray[n] == null) continue;
            arrayList.add(cdiArray[n]);
        }
        if (!arrayList.equals(this.coye)) {
            this.coye = arrayList;
            this.coyg = null;
            this.xil();
            if (arrayList.isEmpty()) {
                nhv.aav(3, "SFSlayerManager", "scanEquippedTalisman() no talisman worn");
            }
            for (n = 0; n < arrayList.size(); ++n) {
                cdi2 = (cdi)arrayList.get(n);
                StringBuilder stringBuilder = new StringBuilder();
                int n4 = 0;
                for (int i = 0; i < 63; ++i) {
                    afm afm2 = cdi2.acx(rnv.covt[i]);
                    if (!(afm2 instanceof afu)) continue;
                    if (n4 > 0) {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(rnv.feu(i)).append('=').append(((afu)afm2).aom());
                    ++n4;
                }
                nhv.aav(3, "SFSlayerManager", "scanEquippedTalisman() slot " + cdi2.cbj() + " of " + n2 + " open: " + SFGamelogicInfo.sby().dww(cdi2.getResourceType()) + " - the SERVER sees " + n4 + " rolled stat(s)" + (String)(n4 == 0 ? " (it will grant NOTHING)" : ": " + String.valueOf(stringBuilder)));
            }
        }
    }

    private float[] xig() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        int n = this.xhh();
        if (this.coyg != null && this.coyh == n) {
            return this.coyg;
        }
        float[] fArray = new float[63];
        if (sFSlayerConfig != null && sFSlayerConfig.isSystemEnabled()) {
            int n2;
            for (n2 = 0; n2 < 63; ++n2) {
                fArray[n2] = sFSlayerConfig.getLevelBonusTotal(n2, n);
            }
            n2 = this.coye.size();
            for (int i = 0; i < 63 && n2 > 0; ++i) {
                float[] fArray2 = new float[n2];
                for (int j = 0; j < n2; ++j) {
                    afm afm2 = ((cdi)this.coye.get(j)).acx(rnv.covt[i]);
                    if (!(afm2 instanceof afu)) continue;
                    fArray2[j] = ((afu)afm2).aom();
                }
                int n3 = i;
                fArray[n3] = fArray[n3] + sFSlayerConfig.stackTalismanStat(i, fArray2);
            }
        }
        this.coyg = fArray;
        this.coyh = n;
        return fArray;
    }

    public void xih() {
        int n;
        rof rof2;
        if (!this.cmj("/slayer_board")) {
            return;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled()) {
            this.coyd.aaa("[Slayer] The Slayer system is disabled.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        if (this.coyd.axp() == null) {
            nhv.aav(5, "SFSlayerManager", "printBoard() refused for " + this.coyd.awb() + ": no attribute manager on the session object");
            this.coyd.aaa("[Slayer] Your slayer record could not be read - try relogging.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        List list = this.xhj();
        rof rof3 = rof2 = this.aab(sFSlayerConfig) == 2 ? sFSlayerConfig.getTaskById(sFSlayerConfig.getGuideTaskId()) : null;
        if (rof2 != null) {
            this.coyd.aaa("[Slayer] Your first contract is posted on every contract board: " + rof2.DisplayName + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        rnw rnw2 = rnw.cmg(this.fcs(4838));
        if (rnw2 == null) {
            rnw2 = this.xht();
        }
        this.coyd.aaa("[Slayer] Level " + this.xhh() + " - the postings on your contract board:", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        String string = " (+" + Math.round(sFSlayerConfig.getAnywherePointsBonus() * 100.0f) + "% points)";
        int n2 = 0;
        for (n = 1; n <= 5; ++n) {
            if (!rnv.aox(this.xhh(), n)) {
                this.coyd.aaa("  " + rnv.ffb(n) + ": opens at Slayer level " + rnv.fez(n), SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
                continue;
            }
            String string2 = this.aaa(sFSlayerConfig, rnw2, rnw2.aaa(sFSlayerConfig, n));
            String string3 = this.aaa(sFSlayerConfig, rnw2, rnw2.aab(sFSlayerConfig, n));
            if (string2.length() > 0) {
                ++n2;
                this.coyd.aaa("  " + rnv.ffb(n) + ", near here: " + string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            }
            if (string3.length() <= 0) continue;
            ++n2;
            this.coyd.aaa("  " + rnv.ffb(n) + ", anywhere" + string + ": " + string3, SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        if (n2 == 0) {
            this.coyd.aaa("  (nothing is posted)", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        this.coyd.aaa("  Holding " + list.size() + " of " + this.xhi() + " - take contracts at a Slayer contract board.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        n = sFSlayerConfig.getSlotPointCost(this.xhi());
        if (n > 0) {
            this.coyd.aaa("  Another slot costs " + n + " slayer points at a Slayer Master.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
    }

    private String aaa(SFSlayerConfig sFSlayerConfig, rnw rnw2, int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = this.xhh();
        long l = System.currentTimeMillis();
        for (int i = 0; i < nArray.length; ++i) {
            rof rof2 = sFSlayerConfig.getTaskById(nArray[i]);
            if (rof2 == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(rny.ffz(rnw2.aac(sFSlayerConfig, rof2.jrv, n))).append(rof2.DisplayName).append(this.ffn(rof2.jrv) ? " (held)" : (rnw2.aak(rof2.jrv, l) ? " (handed in)" : ""));
        }
        return stringBuilder.toString();
    }

    public void blh() {
        if (!this.cmj("/slayer_status")) {
            return;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null) {
            this.coyd.aaa("[Slayer] No slayer config is loaded.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        int n = this.xhh();
        int n2 = this.emp(4115);
        this.coyd.aaa("[Slayer] Level " + n + " - " + n2 + " xp - " + this.emp(4120) + " points - " + this.emp(4118) + " completed.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        List list = this.xhj();
        if (list.isEmpty()) {
            this.coyd.aaa("  No contract. /slayer_board lists what you can take.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            roa roa2 = (roa)list.get(i);
            rof rof2 = sFSlayerConfig.getTaskById(roa2.cozg);
            this.coyd.aaa("  Contract: " + (rof2 == null ? "#" + roa2.cozg : rny.ffz(roa2.cozk) + rof2.DisplayName) + " - " + roa2.cozh + " of " + roa2.cozi + " remaining.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
        }
        this.coyd.aaa("  Holding " + list.size() + " of " + this.xhi() + " contract slots.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    public float fgl(int n) {
        this.xif();
        float[] fArray = this.xig();
        if (this.xii() && n >= 0 && n < 63) {
            SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
            return sFSlayerConfig != null && sFSlayerConfig.isSystemEnabled() ? sFSlayerConfig.getLevelBonusTotal(n, this.xhh()) : 0.0f;
        }
        if (fArray == null || n < 0 || n >= fArray.length) {
            return 0.0f;
        }
        return fArray[n];
    }

    public void bga(float f) {
        if (!this.xhe()) {
            return;
        }
        this.coyd.aaa("[Slayer] PvP combat: your talisman and mastery bonuses are OFF for " + rny.bgb(f) + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER_MILESTONE);
    }

    static String bgb(float f) {
        int n;
        int n2 = Math.max(1, Math.round(f));
        if (n2 < 90) {
            return n2 + (n2 == 1 ? " second" : " seconds");
        }
        return n + ((n = Math.round((float)n2 / 60.0f)) == 1 ? " minute" : " minutes");
    }

    public boolean xii() {
        return this.coyd.vin() != null && this.coyd.vin().wiz();
    }

    public float fgm(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
        if (sFListItemTree == null || n <= 0) {
            return 0.0f;
        }
        float f = 0.0f;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        ngx ngx2 = sFListItemTree.dxj(n);
        while (ngx2 instanceof nfl) {
            ngx ngx3;
            int n2 = rnv.cmb(((nfl)ngx2).sax());
            if (n2 >= 0 && hashSet.add(n2)) {
                f += Math.max(0.0f, this.fgl(n2));
            }
            if ((ngx3 = sFListItemTree.aai(ngx2)) == null || ngx3.equals(sFListItemTree.sgl())) break;
            ngx2 = ngx3;
        }
        return f;
    }

    public float xij() {
        if (this.coyd.vin() != null && this.coyd.vin().wiz()) {
            return 0.0f;
        }
        return Math.max(0.0f, this.fgl(59)) / 100.0f;
    }

    public void xik() {
        this.coyg = null;
    }

    public void xil() {
    }

    public void fgn(int n) {
        if (n < 0) {
            this.afg(-((long)n));
            return;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (n <= 0 || sFSlayerConfig == null || this.coyd.axp() == null) {
            this.coyd.aaa("[Slayer] GM: no Slayer XP granted (amount " + n + (sFSlayerConfig == null ? ", no slayer config" : "") + ").", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        this.aac(n, sFSlayerConfig);
        int n2 = this.emp(4115);
        int n3 = sFSlayerConfig.getLevelForXp(n2);
        int[] nArray = sFSlayerConfig.getXpTable();
        String string = n3 < 100 && n3 - 1 < nArray.length ? " - level " + (n3 + 1) + " at " + nArray[n3 - 1] + " xp" : " - max level";
        this.coyd.aaa("[Slayer] GM: +" + n + " xp. Level " + n3 + " (" + n2 + " xp)" + string + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    private void afg(long l) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            this.coyd.aaa("[Slayer] GM: no Slayer XP removed" + (sFSlayerConfig == null ? " - no slayer config" : "") + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        int n = this.emp(4115);
        int n2 = (int)Math.max(0L, (long)n - l);
        this.als(4115, n2);
        this.xik();
        this.xil();
        this.xhf();
        this.coyd.aaa("[Slayer] GM: -" + (n - n2) + " xp. Level " + sFSlayerConfig.getLevelForXp(n2) + " (" + n2 + " xp)" + (n2 == 0 ? " - at 0 xp, nothing below." : "."), SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    public void xim() {
        if (this.coyd.axp() == null) {
            return;
        }
        int n = this.emp(4840);
        this.als(4840, 0);
        this.als(4841, 0);
        nhv.aav(3, "SFSlayerManager", "devRestartGuide() " + this.coyd.awb() + " " + n + " -> 0");
        this.coyd.aaa("[Slayer] GM: the Slayer guide starts again at the next Slayer Master.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    public void fgo(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || this.coyd.axp() == null) {
            this.coyd.aaa("[Slayer] GM: Slayer level not set" + (sFSlayerConfig == null ? " - no slayer config" : "") + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        int n2 = Math.min(Math.max(n, 1), 100);
        int[] nArray = sFSlayerConfig.getXpTable();
        if (n2 > 1 && nArray.length < n2 - 1) {
            this.coyd.aaa("[Slayer] DEV: XP table only has " + nArray.length + " entries - cannot set level " + n2 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        int n3 = n2 <= 1 ? 0 : nArray[n2 - 2];
        this.als(4115, n3);
        this.xik();
        this.xil();
        this.xhf();
        this.xhs();
        this.coyd.aaa("[Slayer] DEV: level set to " + n2 + " (" + n3 + " xp).", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    public void xin() {
        if (this.coyd.axp() == null) {
            return;
        }
        List list = this.xhj();
        if (list.isEmpty()) {
            this.coyd.aaa("[Slayer] DEV: no active task.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        int n = list.size();
        this.aiq(new ArrayList());
        this.coyd.aaa("[Slayer] DEV: " + n + " contract(s) cleared.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    public void xio() {
        rof rof2;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.aaa(sFSlayerConfig, "devCompleteTask")) {
            return;
        }
        List list = this.xhj();
        rof rof3 = rof2 = list.isEmpty() ? null : sFSlayerConfig.getTaskById(((roa)list.get((int)0)).cozg);
        if (rof2 == null) {
            this.coyd.aaa("[Slayer] DEV: no active task.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
            return;
        }
        roa roa2 = (roa)list.remove(0);
        this.aiq(list);
        if (roa2.cozl) {
            roa2.cozh = 0;
        }
        this.aaa(roa2, rof2, sFSlayerConfig, coyv);
    }

    public void fgp(int n) {
        if (this.coyd.axp() == null) {
            return;
        }
        this.aab((long)n, "GM grant");
        this.coyd.aaa("[Slayer] DEV: points now " + this.emp(4120) + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    private void aab(List list, String string, int n) {
        if (string == null || n <= 0) {
            return;
        }
        int n2 = SFGamelogicInfo.sby().arm(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFSlayerManager", "addResourceItem() Unknown resource " + string);
            return;
        }
        ddr ddr2 = new ddr();
        ddr2.ResourceType = n2;
        ddr2.gjm = n;
        list.add(ddr2);
    }

    private int fgq(int n) {
        cux cux2 = this.coyd.axi();
        if (cux2 == null || cux2.hag() == null || !(cux2.hag().fgb() instanceof cec)) {
            return -1;
        }
        List list = ((cec)cux2.hag().fgb()).fqg();
        int n2 = 0;
        for (int i = 0; list != null && i < list.size(); ++i) {
            if (list.get(i) == null || ((cdi)list.get(i)).getResourceType() != n) continue;
            ++n2;
        }
        return n2;
    }

    private void aaa(ddr ddr2, int n) {
        int n2 = 1369899008 + (this.cozd++ & 0xFFFF);
        this.coze.put(n2, new rob(ddr2, n, this.fgq(ddr2.ResourceType)));
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        arrayList.add(ddr2);
        this.aal(arrayList, n2);
    }

    public void aac(fwx fwx2) {
        boolean bl;
        if (fwx2 == null) {
            return;
        }
        rob rob2 = (rob)this.coze.remove(fwx2.hqo());
        if (rob2 == null) {
            return;
        }
        int n = this.fgq(rob2.cozo.ResourceType);
        boolean bl2 = bl = fwx2.aikq && (n < 0 || n > rob2.cozq);
        if (bl) {
            this.coyd.abd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, new nly(SFResourceConstants.brt(rob2.cozo.ResourceType)), new nls(1));
            this.coyd.aaa("[Slayer] Double-click the sealed talisman to identify it.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER_REWARD);
            return;
        }
        nhv.aav(5, "SFSlayerManager", "handleItemsCreated() " + this.coyd.awb() + "'s guided sealed talisman (rt=" + rob2.cozo.ResourceType + ") did not arrive on attempt " + rob2.cozp + ": created=" + fwx2.aikq + " carried " + rob2.cozq + " -> " + n);
        if (rob2.cozp < 2) {
            this.aaa(rob2.cozo, rob2.cozp + 1);
            return;
        }
        this.coyd.aaa("[Slayer] Your sealed talisman could not be delivered. Please report this - staff can grant it, and the guide continues when you identify it.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
    }

    private void ais(List list) {
        this.aal(list, -1);
    }

    private void aal(List list, int n) {
        int n2;
        if (list.isEmpty() || this.coyd.getMessageDelegator() == null) {
            return;
        }
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        for (n2 = 0; n2 < list.size(); ++n2) {
            ddr ddr2 = (ddr)list.get(n2);
            if (ddr2 == null || ddr2.ResourceType <= 0) continue;
            arrayList.add(ddr2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        n2 = this.coyd.axi() != null ? 1 : 0;
        int n3 = n2 != 0 ? 1 : arrayList.size();
        int n4 = n2 != 0 ? arrayList.size() : 1;
        for (int i = 0; i < n3; ++i) {
            int[] nArray = new int[n4];
            int[] nArray2 = new int[n4];
            afn[] afnArray = new afn[n4];
            boolean bl = false;
            for (int j = 0; j < n4; ++j) {
                ddr ddr3 = (ddr)arrayList.get(n2 != 0 ? j : i);
                nArray[j] = ddr3.ResourceType;
                nArray2[j] = Math.max(1, ddr3.gjm);
                afnArray[j] = new afn(ddr3.caq);
                if (ddr3.caq == null || ddr3.caq.length <= 0) continue;
                bl = true;
            }
            fww fww2 = (fww)this.coyd.getMessageDelegator().aap(7955, this.coyd.getGUID(), this.coyd.getGUID());
            fww2.ResourceTypes = nArray;
            fww2.ahtg = nArray2;
            if (bl) {
                fww2.aiko = afnArray;
            }
            fww2.acom = true;
            if (n != -1) {
                fww2.blt(n);
            }
            this.coyd.receiveMessage(fww2);
        }
    }

    private static int abz(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n;
        }
    }

    private static float aal(String string, float f) {
        try {
            return Float.parseFloat(string.trim());
        }
        catch (Exception exception) {
            return f;
        }
    }

    private int emp(int n) {
        afx afx2 = this.coyd.axp().adi(n);
        return afx2 == null ? 0 : afx2.aop();
    }

    private void als(int n, int n2) {
        afx afx2 = this.emq(n);
        if (afx2 != null) {
            afx2.aet(n2);
        }
        this.ely(n);
    }

    private String fcs(int n) {
        agi agi2 = this.coyd.axp().adl(n);
        return agi2 == null ? null : agi2.aqc();
    }

    private void acz(int n, String string) {
        agi agi2 = this.fct(n);
        if (agi2 == null) {
            return;
        }
        agi2.ach(string);
        this.fcu(n);
    }

    private agi fct(int n) {
        afq afq2 = this.coyd.axp();
        if (afq2 == null) {
            return null;
        }
        agi agi2 = afq2.adl(n);
        if (agi2 == null) {
            agi2 = new agi();
            agi2.setType(n);
            afq2.aab(agi2);
        }
        return agi2;
    }

    private void fcu(int n) {
        String string;
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return;
        }
        agi agi2 = afo2.adl(n);
        if (agi2 == null) {
            agi2 = new agi();
            agi2.setType(n);
            afo2.aab(agi2);
        }
        agi2.ach((string = this.fcs(n)) == null ? "" : string);
    }

    private afx emq(int n) {
        afq afq2 = this.coyd.axp();
        if (afq2 == null) {
            return null;
        }
        afx afx2 = afq2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afq2.aab(afx2);
        }
        return afx2;
    }

    private afo vjq() {
        if (this.coyd.axi() == null) {
            return null;
        }
        return this.coyd.axi().gvx();
    }

    private void ely(int n) {
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return;
        }
        afx afx2 = afo2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afo2.aab(afx2);
        }
        afx2.aet(this.emp(n));
    }

    private void aca(int n, float f) {
        Object object;
        afq afq2 = this.coyd.axp();
        if (afq2 != null) {
            object = afq2.adb(n);
            if (object == null) {
                object = new afu();
                ((afm)object).setType(n);
                afq2.aab((afm)object);
            }
            ((afu)object).aak(f);
        }
        if ((object = this.vjq()) != null) {
            afu afu2 = ((afo)object).adb(n);
            if (afu2 == null) {
                afu2 = new afu();
                afu2.setType(n);
                ((afo)object).aab(afu2);
            }
            afu2.aak(f);
        }
    }
}

