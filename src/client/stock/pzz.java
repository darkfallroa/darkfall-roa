// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.nodevault.SFNodeVault;
import spenefett.gamelogic.framework.object.nodevault.SFNodeVault$VaultState;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class pzz
extends cgf
implements cgj {
    private static pzz ccnu;
    private static final Map ccnv;
    private static final Map ccnw;
    private static final double ccnx = 15.0;
    private static final double ccny = 3600.0;
    private static final int ccnz = 10;
    private static final double ccoa = 300.0;
    private List ccob;
    private boolean Initialized = false;
    private double ccoc = -1.7976931348623157E308;
    private final List ccod = ner.rzj();
    private boolean ccoe = false;
    private final Set ccof = ner.rzl();
    private final Map ccog = ner.rzk();
    private static final int ccoi = 304902;
    private static final int ccoj = 304903;
    private final Map ccok = ner.rzk();
    private boolean ccol = false;
    private boolean ccom = false;

    public pzz() {
        ccnu = this;
    }

    public static pzz uqs() {
        return ccnu;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (!this.Initialized) {
            this.uqv();
            this.Initialized = true;
        }
        if (!this.ccoe) {
            this.uqt();
            this.ccoe = true;
        }
        if (sFGameTime.TotalTime >= this.ccoc && this.uqw()) {
            this.uqx();
            this.ccoc = sFGameTime.TotalTime + 15.0;
        }
        this.uqu();
        for (SFNodeVault sFNodeVault : this.ccob) {
            this.aaa(sFNodeVault, sFGameTime);
        }
    }

    private void uqt() {
        if (!SFDarkfallConfig.sah()) {
            gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
            this.MessageDelegator.abd(gyb2);
        } else {
            int n = net.ccta.getNodeID();
            if (!this.ccod.contains(n)) {
                this.ccod.add(n);
            }
        }
    }

    private static void aae(List list, int n) {
        if (list == null) {
            return;
        }
        for (String string : list) {
            if (string == null || string.isEmpty()) continue;
            ccnw.put(string, n);
        }
    }

    private static void ahn(List list) {
        if (list == null) {
            return;
        }
        for (String string : list) {
            if (string == null || string.isEmpty()) continue;
            ccnw.remove(string);
        }
    }

    public static int bzb(String string) {
        if (string == null) {
            return -1;
        }
        Integer n = (Integer)ccnw.get(string);
        return n != null ? n : -1;
    }

    private static String aho(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        if (list != null) {
            for (String string : list) {
                if (string == null || string.isEmpty()) continue;
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(string);
            }
        }
        return stringBuilder.toString();
    }

    private static List bzc(String string) {
        ArrayList arrayList = ner.rzj();
        if (string == null) {
            return arrayList;
        }
        for (String string2 : string.split(",")) {
            String string3 = string2.trim();
            if (string3.isEmpty()) continue;
            arrayList.add(string3);
        }
        return arrayList;
    }

    private void uqu() {
        if (this.ccod.isEmpty() || this.ccof.isEmpty()) {
            return;
        }
        int n = net.ccta.getNodeID();
        for (SFNodeVault sFNodeVault : this.ccof) {
            String string = pzz.aho(sFNodeVault.ups());
            if (string.isEmpty()) continue;
            for (Integer n2 : this.ccod) {
                int n3 = n2;
                if (n3 == n) continue;
                qan qan2 = (qan)this.MessageDelegator.aap(6171, this.getGUID(), net.acu(net.ccta, n3));
                qan2.ccrn = "register";
                qan2.alhz = string;
                qan2.ccro = n;
                this.MessageDelegator.abc(qan2);
                nhv.aav(3, "SFNodeVaultManager", "flushPendingRegistrationBroadcasts() vault '" + sFNodeVault.upm().getName() + "' register tiles=" + string + " bindingNode=" + n + " -> target node " + n3);
            }
        }
        this.ccof.clear();
    }

    private void uqv() {
        this.ccob = ner.rzj();
        List list = SFGamelogicInfo.urq();
        if (list == null || list.isEmpty()) {
            return;
        }
        for (pzw pzw2 : list) {
            this.ccob.add(new SFNodeVault(pzw2));
        }
        this.uqx();
        this.urc();
        nhv.aav(3, "SFNodeVaultManager", "initialized " + this.ccob.size() + " vaults");
    }

    private boolean uqw() {
        if (this.ccob == null) {
            return false;
        }
        for (SFNodeVault sFNodeVault : this.ccob) {
            if (sFNodeVault.upp()) continue;
            return true;
        }
        return false;
    }

    private void uqx() {
        if (this.ccob == null) {
            return;
        }
        bmo bmo2 = this.uqy();
        if (bmo2 == null) {
            return;
        }
        for (SFNodeVault sFNodeVault : this.ccob) {
            if (sFNodeVault.upp()) continue;
            this.aaa(sFNodeVault, bmo2);
        }
    }

    private bmo uqy() {
        if (this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpcc);
        if (sFObject instanceof bmo) {
            return (bmo)sFObject;
        }
        return null;
    }

    private void aaa(SFNodeVault sFNodeVault, bmo bmo2) {
        SFGUID sFGUID;
        pzw pzw2 = sFNodeVault.upm();
        String string = pzw2.dxa();
        if (string == null || string.trim().isEmpty()) {
            return;
        }
        bmd bmd2 = bmo2.byz(string);
        if (!(bmd2 instanceof SFCityServer)) {
            return;
        }
        SFCityServer sFCityServer = (SFCityServer)bmd2;
        int n = pzw2.uqd() > 0 ? pzw2.uqd() : SFResourceConstants.uyo;
        bmi bmi2 = sFCityServer.efq(n);
        if (bmi2 == null) {
            nhv.aav(4, "SFNodeVaultManager", "tryBindVault() City '" + string + "' found but no Leenspar node element (resourceType=" + n + ") for vault '" + pzw2.getName() + "' -- leaving unbound");
            return;
        }
        SFVector3 sFVector3 = bmi2.dxr() != null ? bmi2.dxr().getPosition() : null;
        SFVector3 sFVector32 = sFCityServer.dxc();
        SFGUID sFGUID2 = sFGUID = bmi2.dyi() != null ? bmi2.dyi().getGUID() : null;
        if (sFGUID == null) {
            nhv.aav(4, "SFNodeVaultManager", "tryBindVault() City '" + string + "' node element for vault '" + pzw2.getName() + "' has no raised structure -- leaving unbound (will retry once built)");
            return;
        }
        sFNodeVault.bor(sFGUID);
        sFNodeVault.bos(sFCityServer.dxf());
        sFNodeVault.aeu(sFCityServer.dxh());
        sFNodeVault.alp(sFVector3);
        sFNodeVault.abs(sFVector32);
        List list = this.aav(sFVector3, sFVector32);
        sFNodeVault.ahk(list);
        this.aaf(sFNodeVault);
        sFNodeVault.btj(true);
        int n2 = net.ccta.getNodeID();
        pzz.aae(list, n2);
        this.ccof.add(sFNodeVault);
        nhv.aav(3, "SFNodeVaultManager", "bound vault '" + pzw2.getName() + "' -> city '" + string + "' structure=" + String.valueOf(sFGUID) + " ownerClan=" + (sFCityServer.dxh() != null ? sFCityServer.dxh() : "<none>") + " tiles=" + String.valueOf(list));
        this.aac(sFNodeVault);
    }

    private static int aaa(SFNodeVault sFNodeVault) {
        double d = sFNodeVault.upm().uqe();
        if (d <= 0.0) {
            return 0;
        }
        return (int)(sFNodeVault.upn() / d * 100.0);
    }

    private static double aab(SFNodeVault sFNodeVault) {
        double d = sFNodeVault.upm().uqe();
        return d > 0.0 ? sFNodeVault.upn() / d * 100.0 : sFNodeVault.upn();
    }

    private static List aaa(SFNodeVault sFNodeVault, boolean bl) {
        pzw pzw2 = sFNodeVault.upm();
        double d = pzz.aab(sFNodeVault);
        double d2 = bl ? Math.max(0.0, Math.min(d, 150.0)) : Math.max(100.0, Math.min(d, 150.0));
        ArrayList arrayList = ner.rzj();
        for (pzx pzx2 : pzw2.uqm()) {
            if (pzx2.roa() <= 0) continue;
            int n = d2 <= 100.0 ? (int)Math.round((double)pzx2.uqp() * (d2 / 100.0)) : (int)Math.round((double)pzx2.uqp() + (d2 - 100.0) / 50.0 * (double)(pzx2.uqq() - pzx2.uqp()));
            if (n < 0) {
                n = 0;
            }
            if (n == 0) continue;
            arrayList.add(new int[]{pzx2.roa(), n});
        }
        return arrayList;
    }

    private static int ahp(List list) {
        int n = 0;
        for (int[] nArray : list) {
            n += nArray[1];
        }
        return n;
    }

    private static String ahq(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int[] nArray : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" + ");
            }
            stringBuilder.append(nArray[1]).append("x type ").append(nArray[0]);
        }
        return stringBuilder.length() > 0 ? stringBuilder.toString() : "<nothing>";
    }

    private void aac(SFNodeVault sFNodeVault) {
        if (sFNodeVault == null || !sFNodeVault.upp() || sFNodeVault.upr() == null) {
            return;
        }
        SFGUID sFGUID = sFNodeVault.upq();
        if (sFGUID == null) {
            return;
        }
        int n = pzz.aaa(sFNodeVault);
        double d = 0.0;
        if (sFNodeVault.upo() == SFNodeVault$VaultState.OPENING) {
            double d2 = (this.MessageDelegator.fcs().TotalTime - sFNodeVault.upu()) / 1.0;
            d = Math.max(0.0, (double)sFNodeVault.upm().uqh() - d2);
        }
        boolean bl = false;
        if (sFNodeVault.upo() == SFNodeVault$VaultState.IDLE && sFNodeVault.uqb()) {
            d = Math.max(0.0, (sFNodeVault.uqa() - (double)System.currentTimeMillis()) / 1000.0);
            bl = true;
        }
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.ajwp = 0;
        gwk2.Position = sFNodeVault.upr();
        gwk2.Duration = d;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.pjv = sFGUID;
        gwk2.DisplayName = sFNodeVault.upm().getName();
        gwk2.ResourceType = SFResourceConstants.upf;
        int n2 = gwk2.qzf = bl ? -1 : n;
        if (!bl && (double)n < sFNodeVault.upm().uqo()) {
            String string = this.aad(sFNodeVault);
            if (string != null && !string.isEmpty()) {
                gwk2.dno = string;
            } else {
                gwk2.dno = null;
                gwk2.qzf = -1;
            }
        } else {
            gwk2.dno = null;
        }
        this.MessageDelegator.abd(gwk2);
        this.ccog.put(sFNodeVault, n);
    }

    private String aad(SFNodeVault sFNodeVault) {
        bmo bmo2 = this.uqy();
        if (bmo2 == null) {
            return null;
        }
        String string = sFNodeVault.upm().dxa();
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        bmd bmd2 = bmo2.byz(string);
        if (!(bmd2 instanceof SFCityServer)) {
            return null;
        }
        return ((SFCityServer)bmd2).dxh();
    }

    private void aae(SFNodeVault sFNodeVault) {
        if (sFNodeVault == null || !sFNodeVault.upp()) {
            return;
        }
        int n = pzz.aaa(sFNodeVault);
        Integer n2 = (Integer)this.ccog.get(sFNodeVault);
        if (n2 != null && n2 == n) {
            return;
        }
        this.aac(sFNodeVault);
    }

    private List aav(SFVector3 sFVector3, SFVector3 sFVector32) {
        Object object;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (sFVector32 != null && (object = SFDarkfallConfig.ajg(sFVector32)) != null) {
            for (int i = -1; i <= 1; ++i) {
                for (int j = -1; j <= 1; ++j) {
                    String string = SFDarkfallConfig.aag(new ngk(((ngk)object).qdc() + i, ((ngk)object).qdd() + j));
                    pzz.aaa(linkedHashSet, string);
                }
            }
        }
        pzz.aaa(linkedHashSet, SFDarkfallConfig.ajj(sFVector3));
        object = ner.rzj();
        object.addAll(linkedHashSet);
        return object;
    }

    private static void aaa(Set set2, String string) {
        if (string != null && !string.isEmpty() && !"out_of_bounds".equals(string)) {
            set2.add(string);
        }
    }

    private void aaf(SFNodeVault sFNodeVault) {
        for (String string : sFNodeVault.ups()) {
            List list = (List)ccnv.get(string);
            if (list == null) {
                list = ner.rzj();
                ccnv.put(string, list);
            }
            if (list.contains(sFNodeVault)) continue;
            list.add(sFNodeVault);
        }
    }

    public static List bzd(String string) {
        List list = (List)ccnv.get(string);
        return list != null ? list : Collections.emptyList();
    }

    private void aaa(SFNodeVault sFNodeVault, SFGameTime sFGameTime) {
        double d;
        boolean bl;
        pzw pzw2 = sFNodeVault.upm();
        double d2 = sFNodeVault.upn();
        boolean bl2 = bl = sFNodeVault.upx() < 0.0 || sFGameTime.TotalTime - sFNodeVault.upx() >= 300.0;
        if (sFNodeVault.upp() && d2 > pzw2.uqe() && bl) {
            d = d2 - pzw2.uqg() * sFGameTime.FrameTime;
            sFNodeVault.akf(Math.max(pzw2.uqe(), d));
            this.aae(sFNodeVault);
            this.aaj(sFNodeVault);
        }
        switch (sFNodeVault.upo()) {
            case OPENING: {
                d = (sFGameTime.TotalTime - sFNodeVault.upu()) / 1.0;
                if (!(d >= (double)pzw2.uqh())) break;
                this.aab(sFNodeVault, sFGameTime);
                break;
            }
            case LOOTABLE: {
                if (!(sFGameTime.TotalTime - sFNodeVault.upz() >= 3600.0)) break;
                nhv.aav(3, "SFNodeVaultManager", "tickVault() Vault '" + pzw2.getName() + "' loot pile never reported depleted -- fallback reset to IDLE (pile lives on independently)");
                this.aah(sFNodeVault);
                break;
            }
        }
    }

    public String bot(SFGUID sFGUID) {
        SFNodeVault sFNodeVault = this.bov(sFGUID);
        if (sFNodeVault == null) {
            return null;
        }
        String string = this.aag(sFNodeVault);
        nhv.aav(3, "SFNodeVaultManager", "requestOwnerOpen() structure=" + String.valueOf(sFGUID) + " -> " + string);
        return string;
    }

    public boolean bou(SFGUID sFGUID) {
        return this.bov(sFGUID) != null;
    }

    private String aag(SFNodeVault sFNodeVault) {
        if (sFNodeVault == null) {
            return "No such vault";
        }
        pzw pzw2 = sFNodeVault.upm();
        if (!sFNodeVault.upp()) {
            return "Vault '" + pzw2.getName() + "' is not bound to its city structure yet";
        }
        if (sFNodeVault.uqb()) {
            int n = (int)Math.ceil((sFNodeVault.uqa() - (double)System.currentTimeMillis()) / 1000.0);
            return "Vault '" + pzw2.getName() + "' is on cooldown for " + n + "s";
        }
        if (sFNodeVault.upn() < pzw2.uqe()) {
            int n = pzz.aaa(sFNodeVault);
            return "Vault '" + pzw2.getName() + "' not ready (" + n + "%) - needs 100% to open";
        }
        if (sFNodeVault.upo() != SFNodeVault$VaultState.OPENING && sFNodeVault.upo() != SFNodeVault$VaultState.LOOTABLE) {
            if (pzw2.uqk() <= 0 || pzw2.uqm().isEmpty()) {
                return "Vault '" + pzw2.getName() + "' has no loot spawn/payout resource configured";
            }
            List list = pzz.aaa(sFNodeVault, false);
            if (list.isEmpty()) {
                return "Vault '" + pzw2.getName() + "' has no resolvable payout resource configured";
            }
            sFNodeVault.ahl(list);
            sFNodeVault.efr(pzz.ahp(list));
            sFNodeVault.aaa(SFNodeVault$VaultState.OPENING);
            sFNodeVault.akg(this.MessageDelegator.fcs().TotalTime);
            this.aac(sFNodeVault);
            this.aai(sFNodeVault);
            nhv.aav(3, "SFNodeVaultManager", "openVault() Vault '" + pzw2.getName() + "' OPENING: " + pzz.ahq(list) + " in " + pzw2.uqh() + "s");
            return "Vault '" + pzw2.getName() + "' opening: " + pzz.ahq(list) + " lootable in " + pzw2.uqh() + "s";
        }
        return "Vault '" + pzw2.getName() + "' is already " + String.valueOf((Object)sFNodeVault.upo());
    }

    private void aab(SFNodeVault sFNodeVault, SFGameTime sFGameTime) {
        pzw pzw2 = sFNodeVault.upm();
        List list = sFNodeVault.upw();
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < list.size() && i < 2; ++i) {
            int n = ((int[])list.get(i))[0];
            int n2 = ((int[])list.get(i))[1];
            if (n <= 0 || n2 <= 0) continue;
            int n3 = Math.max(1, (int)Math.ceil((double)n2 / 10.0));
            arrayList.add(new int[]{n, n2, n3});
        }
        if (list.size() > 2) {
            nhv.aav(4, "SFNodeVaultManager", "beginLootableHarvest() Vault '" + pzw2.getName() + "' has " + list.size() + " payout rows but the mine yields at most 2 (primary+secondary) -- extra rows dropped");
        }
        if (arrayList.isEmpty()) {
            nhv.aav(5, "SFNodeVaultManager", "beginLootableHarvest() Vault '" + pzw2.getName() + "' has no resolvable payout to harvest -- resetting to cooldown");
            this.aah(sFNodeVault);
            return;
        }
        sFNodeVault.ahm(arrayList);
        sFNodeVault.aaa(SFNodeVault$VaultState.LOOTABLE);
        sFNodeVault.aki(sFGameTime.TotalTime);
        this.aac(sFNodeVault);
        this.aai(sFNodeVault);
        nhv.aav(3, "SFNodeVaultManager", "beginLootableHarvest() Vault '" + pzw2.getName() + "' LOOTABLE (harvest in place): " + pzz.ahq(list) + " loaded into the mine at " + String.valueOf(sFNodeVault.upr()));
    }

    public int[] aab(SFGUID sFGUID, float f, int n) {
        SFNodeVault sFNodeVault = this.bov(sFGUID);
        if (sFNodeVault == null || sFNodeVault.upo() != SFNodeVault$VaultState.LOOTABLE) {
            return null;
        }
        List list = sFNodeVault.upy();
        if (list.isEmpty()) {
            return null;
        }
        int n2 = Math.max(1, n);
        int[] nArray = new int[]{-1, 0, -1, 0};
        boolean bl = false;
        boolean bl2 = true;
        for (int i = 0; i < list.size() && i < 2; ++i) {
            int[] nArray2 = (int[])list.get(i);
            int n3 = nArray2[0];
            int n4 = nArray2[1];
            int n5 = nArray2[2];
            if (n4 <= 0) continue;
            int n6 = Math.min(n4, Math.min(Math.max(1, n5), n2));
            nArray2[1] = n4 - n6;
            nArray[i * 2] = n3;
            nArray[i * 2 + 1] = n6;
            bl = true;
            if (nArray2[1] <= 0) continue;
            bl2 = false;
        }
        if (!bl) {
            return null;
        }
        if (bl2) {
            nhv.aav(3, "SFNodeVaultManager", "takeVaultHarvestChunk() Vault '" + sFNodeVault.upm().getName() + "' fully harvested in place -- emptying to cooldown");
            this.aah(sFNodeVault);
        }
        return nArray;
    }

    private SFNodeVault bov(SFGUID sFGUID) {
        if (this.ccob == null || sFGUID == null) {
            return null;
        }
        for (SFNodeVault sFNodeVault : this.ccob) {
            if (!sFNodeVault.upp() || !sFGUID.equals(sFNodeVault.upq())) continue;
            return sFNodeVault;
        }
        return null;
    }

    private void aah(SFNodeVault sFNodeVault) {
        sFNodeVault.efr(0);
        sFNodeVault.upw().clear();
        sFNodeVault.upy().clear();
        sFNodeVault.akf(0.0);
        sFNodeVault.akg(-1.0);
        sFNodeVault.aki(-1.0);
        sFNodeVault.aaa(SFNodeVault$VaultState.IDLE);
        int n = sFNodeVault.upm().uqn();
        if (n > 0) {
            long l = System.currentTimeMillis() + (long)n * 1000L;
            sFNodeVault.akj(l);
            nhv.aav(3, "SFNodeVaultManager", "resetVault() Vault '" + sFNodeVault.upm().getName() + "' entering post-empty cooldown for " + n + "s (until epochMs=" + l + ")");
        }
        this.aac(sFNodeVault);
        this.aai(sFNodeVault);
    }

    public void aaa(SFNodeVault sFNodeVault, double d) {
        if (sFNodeVault == null) {
            return;
        }
        pzw pzw2 = sFNodeVault.upm();
        double d2 = sFNodeVault.upn() + d;
        double d3 = pzw2.uqf();
        if (d3 > 0.0 && d2 > d3) {
            d2 = d3;
        }
        if (d2 < 0.0) {
            d2 = 0.0;
        }
        sFNodeVault.akf(d2);
        if (d > 0.0) {
            sFNodeVault.akh(this.MessageDelegator.fcs().TotalTime);
        }
        this.aae(sFNodeVault);
        this.aaj(sFNodeVault);
    }

    public SFNodeVault bze(String string) {
        if (this.ccob == null || string == null) {
            return null;
        }
        SFNodeVault sFNodeVault = null;
        for (SFNodeVault sFNodeVault2 : this.ccob) {
            pzw pzw2 = sFNodeVault2.upm();
            if (!string.equalsIgnoreCase(pzw2.getName()) && !string.equalsIgnoreCase(pzw2.vej())) continue;
            if (sFNodeVault2.upp()) {
                return sFNodeVault2;
            }
            if (sFNodeVault != null) continue;
            sFNodeVault = sFNodeVault2;
        }
        return sFNodeVault;
    }

    public SFNodeVault cdt(String string) {
        if (this.ccob == null || string == null) {
            return null;
        }
        for (Object object : this.ccob) {
            if (!string.equalsIgnoreCase(((SFNodeVault)object).upm().vej())) continue;
            return object;
        }
        Object object = null;
        for (SFNodeVault sFNodeVault : this.ccob) {
            if (!string.equalsIgnoreCase(sFNodeVault.upm().getName())) continue;
            if (object != null) {
                return null;
            }
            object = sFNodeVault;
        }
        return object;
    }

    public String uqz() {
        if (this.ccob == null || this.ccob.isEmpty()) {
            return "No node vaults loaded";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (SFNodeVault sFNodeVault : this.ccob) {
            double d;
            pzw pzw2 = sFNodeVault.upm();
            double d2 = pzw2.uqe();
            double d3 = d = d2 > 0.0 ? sFNodeVault.upn() / d2 * 100.0 : 0.0;
            if (stringBuilder.length() > 0) {
                stringBuilder.append("; ");
            }
            stringBuilder.append(pzw2.getName()).append(": ").append(String.format("%.1f", d)).append("% (").append((Object)sFNodeVault.upo()).append(")");
            if (sFNodeVault.uqb()) {
                int n = (int)Math.ceil((sFNodeVault.uqa() - (double)System.currentTimeMillis()) / 1000.0);
                stringBuilder.append(" [COOLDOWN ").append(n).append("s]");
            }
            if (sFNodeVault.upp()) {
                stringBuilder.append(" [city=").append(pzw2.dxa()).append(" structure=").append(sFNodeVault.upq()).append(" owner=").append(sFNodeVault.upt() != null ? sFNodeVault.upt() : "<none>").append(" tiles=").append(sFNodeVault.ups()).append("]");
                continue;
            }
            stringBuilder.append(" [unbound city=").append(pzw2.dxa()).append("]");
        }
        return stringBuilder.toString();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6171: {
                this.aaa((qan)sFMessageBase);
                break;
            }
            case 6172: {
                this.aaa((qal)sFMessageBase);
                break;
            }
            case 11101: {
                this.aab((gyc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gyc gyc2) {
        if (gyc2.akco == null) {
            return;
        }
        for (SFNodeInfo sFNodeInfo : gyc2.akco) {
            Integer n;
            if (sFNodeInfo == null || !"GameLogic".equals(sFNodeInfo.getNodeType()) || this.ccod.contains(n = Integer.valueOf(sFNodeInfo.getNodeID()))) continue;
            this.ccod.add(n);
        }
    }

    private void aaa(qan qan2) {
        int n;
        Object object;
        boolean bl;
        if (this.ccob == null) {
            return;
        }
        String string = qan2.ccrn;
        boolean bl2 = bl = "open".equalsIgnoreCase(string) || "fill".equalsIgnoreCase(string) || "lootdepleted".equalsIgnoreCase(string) || "register".equalsIgnoreCase(string) || "unregister".equalsIgnoreCase(string);
        if (bl) {
            object = qan2.aej();
            int n2 = n = object != null && ((SFGUID)object).getNodeID() < 1024 ? 1 : 0;
            if (n == 0) {
                nhv.aav(4, "SFNodeVaultManager", "handleNodeVaultRequest() rejected privileged subcommand '" + string + "' from non-server sender " + String.valueOf(object));
                return;
            }
        }
        if ("fill".equalsIgnoreCase(qan2.ccrn)) {
            Object object2 = qan2.ccoz != null && !qan2.ccoz.trim().isEmpty() ? this.bze(qan2.ccoz) : (object = this.ccob.isEmpty() ? null : (SFNodeVault)this.ccob.get(0));
            if (object != null && !((SFNodeVault)object).upp()) {
                nhv.aav(3, "SFNodeVaultManager", "handleNodeVaultRequest() vault not bound on this node -- fill ignored (use the node hosting " + ((SFNodeVault)object).upm().dxa() + ")");
            } else {
                this.aaa((SFNodeVault)object, qan2.ccro);
                nhv.aav(3, "SFNodeVaultManager", "handleNodeVaultRequest() fill " + qan2.ccro + " -> " + (object != null ? ((SFNodeVault)object).upm().getName() : "<no vault>") + " : " + this.uqz());
            }
        } else if ("status".equalsIgnoreCase(qan2.ccrn)) {
            object = (qan)this.MessageDelegator.aap(6171, this.getGUID(), qan2.aej());
            ((qan)object).ahae = true;
            ((qan)object).ccrn = "status";
            ((qan)object).alhz = this.uqz();
            this.MessageDelegator.abc((SFMessageBase)object);
        } else if ("open".equalsIgnoreCase(qan2.ccrn)) {
            object = qan2.ccoz != null && !qan2.ccoz.trim().isEmpty() ? this.bze(qan2.ccoz) : (this.ccob.isEmpty() ? null : (SFNodeVault)this.ccob.get(0));
            String string2 = this.aag((SFNodeVault)object);
            nhv.aav(3, "SFNodeVaultManager", "handleNodeVaultRequest() open from=" + String.valueOf(qan2.aej()) + " -> " + string2);
            qan qan3 = (qan)this.MessageDelegator.aap(6171, this.getGUID(), qan2.aej());
            qan3.ahae = true;
            qan3.ccrn = "open";
            qan3.alhz = string2;
            this.MessageDelegator.abc(qan3);
        } else if ("lootdepleted".equalsIgnoreCase(qan2.ccrn)) {
            object = this.bze(qan2.ccoz);
            if (object != null && ((SFNodeVault)object).upo() == SFNodeVault$VaultState.LOOTABLE) {
                nhv.aav(3, "SFNodeVaultManager", "handleNodeVaultRequest() loot depleted -> resetting vault '" + ((SFNodeVault)object).upm().getName() + "' to IDLE");
                this.aah((SFNodeVault)object);
            }
        } else if ("register".equalsIgnoreCase(qan2.ccrn)) {
            object = pzz.bzc(qan2.alhz);
            n = (int)Math.round(qan2.ccro);
            pzz.aae((List)object, n);
            nhv.aav(3, "SFNodeVaultManager", "handleNodeVaultRequest() registered " + object.size() + " tiles -> binding node " + n + " (from " + String.valueOf(qan2.aej()) + ")");
        } else if ("unregister".equalsIgnoreCase(qan2.ccrn)) {
            object = pzz.bzc(qan2.alhz);
            pzz.ahn((List)object);
            nhv.aav(3, "SFNodeVaultManager", "handleNodeVaultRequest() unregistered " + object.size() + " tiles (from " + String.valueOf(qan2.aej()) + ")");
        }
    }

    private void aaa(qal qal2) {
        if (qal2.ccrg != 1 && qal2.ccrg != 2) {
            return;
        }
        String string = SFDarkfallConfig.ajj(qal2.Position);
        if (string == null) {
            return;
        }
        List list = pzz.bzd(string);
        if (list.isEmpty()) {
            int n = pzz.bzb(string);
            int n2 = net.ccta.getNodeID();
            if (n >= 0 && n != n2 && !pzz.aab(qal2)) {
                qal qal3 = (qal)this.MessageDelegator.aap(6172, this.getGUID(), net.acu(net.ccta, n));
                qal3.Position = qal2.Position;
                qal3.ResourceType = qal2.ResourceType;
                qal3.ccrg = qal2.ccrg;
                qal3.dqd = qal2.dqd;
                this.MessageDelegator.abc(qal3);
            }
            return;
        }
        boolean bl = qal2.ccrg == 2;
        String string2 = bl ? "mob-kill" : "harvest";
        for (SFNodeVault sFNodeVault : list) {
            double d;
            if (sFNodeVault.uqb()) continue;
            int n = -1;
            if (bl) {
                n = SFResourceConstants.bsg(qal2.ResourceType);
                d = sFNodeVault.upm().efx(n);
            } else {
                d = sFNodeVault.upm().efw(qal2.ResourceType);
            }
            if (d <= 0.0) continue;
            this.aaa(sFNodeVault, d);
        }
    }

    private static boolean aab(qal qal2) {
        SFGUID sFGUID = qal2.aej();
        return sFGUID != null && sFGUID.getObjectSpaceGUID() == net.ccta.getObjectSpaceGUID() && sFGUID.getObjectGUID() == net.ccta.getObjectGUID();
    }

    public List ura() {
        return this.ccob;
    }

    private void urc() {
        String string = "SELECT vault_name, fill, state FROM node_vaults";
        this.abt(string, 304903);
    }

    private void aai(SFNodeVault sFNodeVault) {
        if (sFNodeVault == null) {
            return;
        }
        if (!this.ccom || !sFNodeVault.upp()) {
            return;
        }
        pzw pzw2 = sFNodeVault.upm();
        if (pzw2.getName() == null || pzw2.getName().trim().isEmpty()) {
            return;
        }
        String string = sFNodeVault.upq() != null ? ebq.aoj(sFNodeVault.upq().toString()) : "NULL";
        String string2 = "INSERT INTO node_vaults (vault_name, structure_guid, fill, state) VALUES (" + ebq.aoj(pzw2.vej()) + ", " + string + ", " + sFNodeVault.upn() + ", " + ebq.aoj(sFNodeVault.upo().name()) + ") ON DUPLICATE KEY UPDATE structure_guid = VALUES(structure_guid), fill = VALUES(fill), state = VALUES(state)";
        this.abt(string2, 304902);
        this.ccok.put(sFNodeVault, pzz.aaa(sFNodeVault));
    }

    private void aaj(SFNodeVault sFNodeVault) {
        if (sFNodeVault == null) {
            return;
        }
        int n = pzz.aaa(sFNodeVault);
        Integer n2 = (Integer)this.ccok.get(sFNodeVault);
        if (n2 != null && n2 == n) {
            return;
        }
        this.aai(sFNodeVault);
    }

    private void abt(String string, int n) {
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
                    case 304903: {
                        this.abw(man2);
                        break;
                    }
                    case 304902: {
                        noo noo2 = man2.qrc();
                        if (noo2 == null || noo2.lrj() == 0) break block0;
                        nhv.aav(5, "SFNodeVaultManager", "receiveMiddlewareMessage() vault upsert failed, error code: " + noo2.lrj());
                        break;
                    }
                }
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void abw(man man2) {
        if (this.ccol) {
            return;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFNodeVaultManager", "handleRestoreNodeVaultsResult() restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- schema missing or DB down; vault persistence disabled this boot (all DB writes suppressed)");
            return;
        }
        this.ccom = true;
        this.ccol = true;
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(3, "SFNodeVaultManager", "handleRestoreNodeVaultsResult() no persisted vault rows -- fresh start");
            return;
        }
        int n = 0;
        for (nop nop2 : nopArray) {
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length < 3 || !(nojArray[0] instanceof noq)) continue;
            String string = ((noq)nojArray[0]).exk();
            double d = pzz.aah(nojArray[1]);
            String string2 = nojArray[2] instanceof noq ? ((noq)nojArray[2]).exk() : null;
            SFNodeVault sFNodeVault = this.cdt(string);
            if (sFNodeVault == null) {
                nhv.aav(4, "SFNodeVaultManager", "handleRestoreNodeVaultsResult() persisted vault '" + string + "' has no matching config -- skipping (row kept in DB)");
                continue;
            }
            if (sFNodeVault.upn() != 0.0 || sFNodeVault.upo() != SFNodeVault$VaultState.IDLE) {
                nhv.aav(3, "SFNodeVaultManager", "handleRestoreNodeVaultsResult() vault '" + string + "' already has live fill/state (fill=" + sFNodeVault.upn() + " state=" + String.valueOf((Object)sFNodeVault.upo()) + ") -- skipping restore for it (live activity wins)");
                continue;
            }
            double d2 = sFNodeVault.upm().uqf();
            double d3 = Math.max(0.0, d2 > 0.0 ? Math.min(d, d2) : d);
            sFNodeVault.akf(d3);
            sFNodeVault.aaa(SFNodeVault$VaultState.IDLE);
            this.ccok.put(sFNodeVault, pzz.aaa(sFNodeVault));
            ++n;
            if (string2 != null && !SFNodeVault$VaultState.IDLE.name().equals(string2)) {
                nhv.aav(3, "SFNodeVaultManager", "handleRestoreNodeVaultsResult() vault '" + string + "' was persisted as " + string2 + " -- restored fill only, state forced IDLE");
            }
            this.aae(sFNodeVault);
        }
        nhv.aav(3, "SFNodeVaultManager", "handleRestoreNodeVaultsResult() restored fill for " + n + " of " + nopArray.length + " persisted vault rows");
    }

    private static double aah(noj noj2) {
        if (noj2 instanceof noi) {
            return ((noi)noj2).lak();
        }
        if (noj2 instanceof nol) {
            return ((nol)noj2).cod();
        }
        if (noj2 instanceof non) {
            return ((non)noj2).sqj();
        }
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof noq) {
            try {
                return Double.parseDouble(((noq)noj2).exk());
            }
            catch (NumberFormatException numberFormatException) {
                return 0.0;
            }
        }
        return 0.0;
    }

    static {
        ccnv = ner.rzk();
        ccnw = ner.rzk();
    }
}

