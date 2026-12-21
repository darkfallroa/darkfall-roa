// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class pzk
extends cgf
implements cgj {
    public static final long cckc = 3600L;
    public static final long cckd = 7200L;
    public static final String ccke = "church";
    public static final String cckf = "keep";
    public static final String cckg = "fightersguild";
    public static final String cckh = "magesguild";
    public static final String[] ccki = new String[]{"church", "keep", "fightersguild", "magesguild"};
    private static pzk cckj;
    private final Map cckk = new HashMap();
    private final Map cckl = new HashMap();
    private static final int cckn = 307902;
    private static final int ccko = 307903;
    private static final int cckp = 307904;
    private boolean Initialized = false;
    private boolean ccom = false;
    private final Map cckq = new HashMap();
    private double cckr = 0.0;
    private static final double ccks = 15.0;

    public pzk() {
        cckj = this;
    }

    public static pzk ulb() {
        return cckj;
    }

    private static String abd(SFGUID sFGUID, String string) {
        return sFGUID.toString() + "|" + string;
    }

    public static boolean bzj(String string) {
        for (int i = 0; i < ccki.length; ++i) {
            if (!ccki[i].equals(string)) continue;
            return true;
        }
        return false;
    }

    public static List aac(dqd dqd2, List list) {
        boolean bl;
        if (dqd2 == null || dqd2.gwy() == null) {
            return list;
        }
        String string = dqd2.gwy().uko();
        if (string == null) {
            return list;
        }
        pzk pzk2 = cckj;
        boolean bl2 = bl = pzk2 != null && dqd2.dxv() != null && pzk2.abe(dqd2.dxv().getGUID(), string);
        if (bl) {
            return list;
        }
        if (pzk2 == null) {
            nhv.aav(5, "SFCityBuffManager", "filterStructureBonuses() no manager instance on this JVM - gated buffs treated as inactive");
        }
        ArrayList<bbk> arrayList = new ArrayList<bbk>();
        for (int i = 0; i < list.size(); ++i) {
            bbk bbk2 = (bbk)list.get(i);
            if (!bbk2.coe() && !bbk2.cof()) continue;
            arrayList.add(bbk2);
        }
        return arrayList;
    }

    public boolean abe(SFGUID sFGUID, String string) {
        Long l = (Long)this.cckk.get(pzk.abd(sFGUID, string));
        return l != null && l > System.currentTimeMillis();
    }

    public long abf(SFGUID sFGUID, String string) {
        Long l = (Long)this.cckk.get(pzk.abd(sFGUID, string));
        if (l == null) {
            return 0L;
        }
        long l2 = l - System.currentTimeMillis();
        return l2 > 0L ? l2 / 1000L : 0L;
    }

    public boolean abg(SFGUID sFGUID, String string) {
        return this.abf(sFGUID, string) <= 3600L;
    }

    public boolean aaa(SFCityServer sFCityServer, String string) {
        long l;
        if (sFCityServer == null || !pzk.bzj(string)) {
            return false;
        }
        dqd dqd2 = sFCityServer.bzi(string);
        if (dqd2 == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        String string2 = pzk.abd(sFCityServer.getGUID(), string);
        Long l3 = (Long)this.cckk.get(string2);
        long l4 = l3 != null && l3 > l2 ? l3 : l2;
        long l5 = l4 + 3600000L;
        if (l5 > (l = l2 + 0x6DDD00L)) {
            l5 = l;
        }
        this.cckk.put(string2, l5);
        this.cckl.put(string2, sFCityServer);
        this.aaa(sFCityServer.getGUID(), string, l5);
        this.aaa(sFCityServer, dqd2);
        return true;
    }

    public void aab(SFCityServer sFCityServer, String string) {
        if (sFCityServer == null) {
            return;
        }
        String string2 = pzk.abd(sFCityServer.getGUID(), string);
        if (this.cckk.remove(string2) == null) {
            return;
        }
        this.cckl.remove(string2);
        this.abh(sFCityServer.getGUID(), string);
        dqd dqd2 = sFCityServer.bzi(string);
        if (dqd2 != null) {
            this.aaa(sFCityServer, dqd2);
        }
    }

    public void aaj(dqd dqd2) {
        if (dqd2 == null || dqd2.gwy() == null || dqd2.dxv() == null) {
            return;
        }
        String string = dqd2.gwy().uko();
        if (string == null) {
            return;
        }
        String string2 = pzk.abd(dqd2.dxv().getGUID(), string);
        if (this.cckk.remove(string2) != null) {
            this.cckl.remove(string2);
            this.abh(dqd2.dxv().getGUID(), string);
        }
    }

    public void aac(SFCityServer sFCityServer) {
        if (sFCityServer == null) {
            return;
        }
        for (int i = 0; i < ccki.length; ++i) {
            String string = pzk.abd(sFCityServer.getGUID(), ccki[i]);
            if (this.cckk.remove(string) == null) continue;
            this.cckl.remove(string);
            this.abh(sFCityServer.getGUID(), ccki[i]);
            dqd dqd2 = sFCityServer.bzi(ccki[i]);
            if (dqd2 == null) continue;
            this.aaa(sFCityServer, dqd2);
        }
    }

    private void aaa(SFCityServer sFCityServer, dqd dqd2) {
        if (!dqd2.isEnabled()) {
            return;
        }
        sFCityServer.aad(dqd2);
        dqd2.jjy();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (!this.Initialized) {
            this.Initialized = true;
            this.ule();
        }
        if (sFGameTime.TotalTime - this.cckr >= 15.0 && !this.cckq.isEmpty()) {
            this.ulc();
            this.cckr = sFGameTime.TotalTime;
        }
        long l = System.currentTimeMillis();
        Iterator iterator = this.cckk.entrySet().iterator();
        ArrayList<String> arrayList = null;
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if ((Long)entry.getValue() > l) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<String>();
            }
            arrayList.add((String)entry.getKey());
            iterator.remove();
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); ++i) {
                this.bzk((String)arrayList.get(i));
            }
        }
    }

    private void bzk(String string) {
        dqd dqd2;
        SFCityServer sFCityServer = (SFCityServer)this.cckl.remove(string);
        this.cckq.remove(string);
        int n = string.lastIndexOf(124);
        String string2 = string.substring(0, n);
        String string3 = string.substring(n + 1);
        this.ads(string2, string3);
        if (sFCityServer != null && (dqd2 = sFCityServer.bzi(string3)) != null) {
            this.aaa(sFCityServer, dqd2);
        }
    }

    private void ulc() {
        if (this.cckq.isEmpty()) {
            return;
        }
        Iterator iterator = this.cckq.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            String string = (String)entry.getKey();
            int n = string.lastIndexOf(124);
            String string2 = string.substring(0, n);
            String string3 = string.substring(n + 1);
            SFCityServer sFCityServer = this.bzl(string2);
            if (sFCityServer == null) continue;
            this.cckl.put(string, sFCityServer);
            dqd dqd2 = sFCityServer.bzi(string3);
            if (dqd2 != null) {
                this.aaa(sFCityServer, dqd2);
            }
            iterator.remove();
        }
    }

    private SFCityServer bzl(String string) {
        bmo bmo2 = this.uqy();
        if (bmo2 == null) {
            return null;
        }
        bmd bmd2 = bmo2.bzh(string);
        if (!(bmd2 instanceof SFCityServer)) {
            return null;
        }
        return (SFCityServer)bmd2;
    }

    private SFCityServer bzm(String string) {
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        bmo bmo2 = this.uqy();
        if (bmo2 == null) {
            return null;
        }
        bmd bmd2 = bmo2.byz(string);
        if (!(bmd2 instanceof SFCityServer)) {
            return null;
        }
        return (SFCityServer)bmd2;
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

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18763: {
                this.aaa((pzr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(pzr pzr2) {
        Object object;
        boolean bl;
        if (pzr2.ahae) {
            return;
        }
        boolean bl2 = bl = "activate".equals(pzr2.ccrn) || "expire".equals(pzr2.ccrn);
        if (bl) {
            boolean bl3;
            object = pzr2.aej();
            boolean bl4 = bl3 = object != null && ((SFGUID)object).getNodeID() < 1024;
            if (!bl3) {
                nhv.aav(4, "SFCityBuffManager", "handleGMRequest() rejected privileged subcommand '" + pzr2.ccrn + "' from non-server sender " + String.valueOf(object));
                return;
            }
        }
        if ("status".equals(pzr2.ccrn)) {
            object = this.uqz();
        } else {
            SFCityServer sFCityServer = this.bzm(pzr2.gql);
            if (sFCityServer == null) {
                object = "citybuff: unknown city '" + pzr2.gql + "'";
            } else if (!pzk.bzj(pzr2.ccql)) {
                object = "citybuff: unknown buff key '" + pzr2.ccql + "'";
            } else if ("activate".equals(pzr2.ccrn)) {
                object = this.aaa(sFCityServer, pzr2.ccql) ? "citybuff: activated " + pzr2.ccql + ", remaining " + this.abf(sFCityServer.getGUID(), pzr2.ccql) + "s" : "citybuff: no enabled structure with key " + pzr2.ccql;
            } else if ("expire".equals(pzr2.ccrn)) {
                this.aab(sFCityServer, pzr2.ccql);
                object = "citybuff: expired " + pzr2.ccql;
            } else {
                object = "citybuff: unknown subcommand '" + pzr2.ccrn + "'";
            }
        }
        pzr pzr3 = (pzr)this.MessageDelegator.aap(18763, this.getGUID(), pzr2.aej());
        pzr3.ahae = true;
        pzr3.alhz = object;
        this.MessageDelegator.abc(pzr3);
    }

    public String uqz() {
        if (this.cckk.isEmpty()) {
            return "No active city buffs";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : this.cckk.entrySet()) {
            long l;
            long l2 = (Long)entry.getValue() - System.currentTimeMillis();
            long l3 = l = l2 > 0L ? l2 / 1000L : 0L;
            if (stringBuilder.length() > 0) {
                stringBuilder.append("; ");
            }
            stringBuilder.append((String)entry.getKey()).append(": ").append(l).append("s remaining");
        }
        return stringBuilder.toString();
    }

    private void ule() {
        String string = "SELECT city_guid, buff_key, expiry_epoch_ms FROM city_buff_activations WHERE expiry_epoch_ms > " + System.currentTimeMillis();
        this.abu(string, 307903);
    }

    private void abu(String string, int n) {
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
                    case 307903: {
                        this.abx(man2);
                        break;
                    }
                    case 307902: 
                    case 307904: {
                        noo noo2 = man2.qrc();
                        if (noo2 == null || noo2.lrj() == 0) break block0;
                        nhv.aav(5, "SFCityBuffManager", "receiveMiddlewareMessage() city buff write failed, error code: " + noo2.lrj());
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

    private void abx(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFCityBuffManager", "handleRestoreCityBuffsResult() restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- schema missing or DB down; city buff persistence disabled this boot (all DB writes suppressed)");
            return;
        }
        this.ccom = true;
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(3, "SFCityBuffManager", "handleRestoreCityBuffsResult() no persisted city buff rows -- fresh start");
            return;
        }
        int n = 0;
        for (nop nop2 : nopArray) {
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length < 3 || !(nojArray[0] instanceof noq) || !(nojArray[1] instanceof noq)) continue;
            String string = ((noq)nojArray[0]).exk();
            String string2 = ((noq)nojArray[1]).exk();
            long l = pzk.aai(nojArray[2]);
            if (string == null || string.trim().isEmpty() || string2 == null || string2.trim().isEmpty()) continue;
            if (!pzk.bzj(string2)) {
                nhv.aav(3, "SFCityBuffManager", "handleRestoreCityBuffsResult() persisted row '" + string + "|" + string2 + "' has an unrecognized buff_key -- skipping (row kept in DB)");
                continue;
            }
            String string3 = string + "|" + string2;
            if (this.cckk.containsKey(string3)) {
                nhv.aav(3, "SFCityBuffManager", "handleRestoreCityBuffsResult() '" + string3 + "' already has a live in-memory charge -- skipping restore for it (live activity wins)");
                continue;
            }
            this.cckk.put(string3, l);
            this.cckq.put(string3, l);
            ++n;
        }
        nhv.aav(3, "SFCityBuffManager", "handleRestoreCityBuffsResult() restored " + n + " of " + nopArray.length + " persisted city buff rows");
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

    private void aaa(SFGUID sFGUID, String string, long l) {
        if (!this.ccom) {
            return;
        }
        String string2 = "INSERT INTO city_buff_activations (city_guid, buff_key, expiry_epoch_ms) VALUES (" + ebq.aoj(sFGUID.toString()) + ", " + ebq.aoj(string) + ", " + l + ") ON DUPLICATE KEY UPDATE expiry_epoch_ms = VALUES(expiry_epoch_ms)";
        this.abu(string2, 307902);
    }

    private void abh(SFGUID sFGUID, String string) {
        this.ads(sFGUID.toString(), string);
    }

    private void ads(String string, String string2) {
        if (!this.ccom) {
            return;
        }
        String string3 = "DELETE FROM city_buff_activations WHERE city_guid = " + ebq.aoj(string) + " AND buff_key = " + ebq.aoj(string2);
        this.abu(string3, 307904);
    }
}

