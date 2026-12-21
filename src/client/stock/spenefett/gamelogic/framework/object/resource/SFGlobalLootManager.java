// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFGlobalLootManager$DATABASE_ACTIONS;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class SFGlobalLootManager
extends cgf {
    private static final int tzh = 0;
    private static final int tzi = 1;
    private static final int tzj = 2;
    private static final int tzk = 100;
    private static final long tzv = 600000L;
    private static final String tzw = "INSERT INTO global_loot(GameID,WorldID,GroupID,LastDroppedTime,DroppedSoFar) VALUES ";
    private static final String xbl = " ON DUPLICATE KEY UPDATE LastDroppedTime=VALUES(LastDroppedTime),DroppedSoFar=VALUES(DroppedSoFar)";
    private long aslm;
    private int tzn;
    private int oei;
    private final Map tzo = ner.rzk();
    private final Map tzp = ner.rzk();
    private final Map tzq = ner.rzk();
    private SFGUID tzr;
    private final Map tzs = ner.rzk();
    private int tzt = 10000;
    private int tzu;
    private long auha;
    private boolean cdpl;

    @Override
    public void initialize() {
        super.initialize();
        this.auha = this.MessageDelegator.kbz().getTimeInMillis();
        this.ifr();
        this.ifq();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6160: {
                this.aaa((gnt)sFMessageBase);
                break;
            }
            case 6162: {
                this.aaa((gns)sFMessageBase);
                break;
            }
            case 7193: {
                this.aab((gja)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private List vzs() {
        ArrayList arrayList = ner.rzj();
        StringBuilder stringBuilder = null;
        int n = 0;
        for (Map.Entry entry : this.tzs.entrySet()) {
            Integer n2 = (Integer)entry.getKey();
            ddu ddu2 = (ddu)entry.getValue();
            if (n2 == null || ddu2 == null) continue;
            if (stringBuilder == null) {
                stringBuilder = new StringBuilder();
            } else {
                stringBuilder.append(",");
            }
            stringBuilder.append("(").append(SFDarkfallConfig.abkw).append(",").append(SFDarkfallConfig.abkx).append(",").append(n2).append(",'").append(new Timestamp(ddu2.uaa)).append("',").append(ddu2.tzz).append(")");
            if (++n < 100) continue;
            arrayList.add(tzw + String.valueOf(stringBuilder) + xbl);
            stringBuilder = null;
            n = 0;
        }
        if (stringBuilder != null) {
            arrayList.add(tzw + String.valueOf(stringBuilder) + xbl);
        }
        return arrayList;
    }

    private void vzt() {
        List list = this.vzs();
        this.oei = list.size();
        for (String string : list) {
            this.aad(string, SFGlobalLootManager$DATABASE_ACTIONS.SAVE_GLOBAL_LOOT_LIST.ordinal(), "Darkfall");
        }
        this.cdpl = false;
        this.aslm = this.MessageDelegator.kbz().getTimeInMillis();
    }

    private void adi(long l) {
        for (String string : this.vzs()) {
            this.aad(string, SFGlobalLootManager$DATABASE_ACTIONS.FLUSH_PERIODIC.ordinal(), "Darkfall");
        }
        this.cdpl = false;
        this.aslm = l;
    }

    private void ifq() {
        String string = "SELECT COUNT(*) FROM global_loot WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx;
        this.aad(string, SFGlobalLootManager$DATABASE_ACTIONS.ROWS_COUNT.ordinal(), "Darkfall_Read");
    }

    private void aaa(gns gns2) {
        float f = gns2.ajmb;
        this.tzn = (int)(f * 60000.0f);
        for (ddu ddu2 : this.tzs.values()) {
            ddu2.asmk = 0L;
        }
    }

    private void aaa(gnt gnt2) {
        long l;
        Iterator<Object> iterator;
        Object object;
        gnu gnu2 = (gnu)this.MessageDelegator.aap(6161, this.GUID, gnt2.aej());
        Set set2 = (Set)this.tzo.get(gnt2.ajmc);
        Object object2 = null;
        for (Map.Entry entry : this.tzq.entrySet()) {
            object = (String)entry.getKey();
            iterator = (Set)entry.getValue();
            int n = SFResourceConstants.aql((String)object);
            if (!SFGamelogicInfo.sby().adz(gnt2.ResourceType, n)) continue;
            object2 = iterator;
            break;
        }
        if (this.tzu <= 0) {
            Object object3;
            long l2 = gnt2.ajmd;
            object = ner.rzj();
            if (set2 != null) {
                for (ddv ddv2 : set2) {
                    if (ddv2.uac != null && !ddv2.uac.equals("")) {
                        object3 = (List)SFGamelogicInfo.sew().getRegionalTileMap().get(ddv2.uac);
                        if (object3 == null || object3.isEmpty()) {
                            nhv.aav(5, "SFGlobalLootManager", "handleCreateGlobalLootRequestMessage() region '" + ddv2.uac + "' is not in the region tile map.");
                            continue;
                        }
                        if (!object3.contains(gnt2.flz)) continue;
                    }
                    this.aaa(ddv2.uae, ddv2, l2, (List)object);
                }
            }
            if (object2 != null) {
                iterator = object2.iterator();
                while (iterator.hasNext()) {
                    ddv ddv3 = (ddv)iterator.next();
                    this.aaa(ddv3.uae, ddv3, l2, (List)object);
                }
            }
            for (Map.Entry entry : SFGamelogicInfo.sew().getRegionalTileMap().entrySet()) {
                Set set3;
                object3 = (String)entry.getKey();
                List list = (List)entry.getValue();
                if (!list.contains(gnt2.flz.toLowerCase()) || (set3 = (Set)this.tzp.get(object3)) == null) continue;
                for (ddv ddv4 : set3) {
                    this.aaa(this.tzt + ddv4.uae, ddv4, l2, (List)object);
                }
            }
            gnu2.ajme = object.toArray(new dea[0]);
        }
        if (this.cdpl && this.tzu <= 0 && !nju.cjmg && (l = gnt2.ajmd) - this.aslm >= 600000L) {
            this.adi(l);
        }
        this.MessageDelegator.abd(gnu2);
    }

    private boolean aaa(int n, ddv ddv2, long l, List list) {
        float f;
        long l2 = this.tzn > 0 ? (long)this.tzn : qzp.bcy(ddv2.uab);
        Integer n2 = n;
        ddu ddu2 = (ddu)this.tzs.get(n2);
        if (ddu2 == null) {
            ddu2 = new ddu(this);
            ddu2.uaa = qzp.aaa(l, l2, niu.six().siy());
            this.tzs.put(n2, ddu2);
            this.cdpl = true;
        }
        if (ddu2.asmk == 0L) {
            ddu2.asmk = qzp.aab(ddu2.uaa, l2, niu.six().siy());
        }
        if (l - this.auha < qzp.ado(l2)) {
            return false;
        }
        if (l < ddu2.asmk) {
            return false;
        }
        float f2 = f = ddv2.Probability > 0.0f ? ddv2.Probability : 0.01f;
        if (!niu.six().agu(f)) {
            return false;
        }
        list.add(ddv2.uad);
        ++ddu2.tzz;
        ddu2.uaa = l;
        ddu2.asmk = qzp.aab(l, l2, niu.six().siy());
        this.cdpl = true;
        return true;
    }

    private void aah(man man2) {
        int n = man2.qqw();
        if (n < 0) {
            assert (false);
            return;
        }
        switch (SFGlobalLootManager$DATABASE_ACTIONS.values()[n].ordinal()) {
            case 1: {
                nop[] nopArray;
                if (man2.qrc().lrj() != 0) {
                    nsf.sum().errorExit("SQLErrorCode: " + man2.qrc().lrj() + " Global Loot did not load correctly!");
                    break;
                }
                for (nop nop2 : nopArray = man2.qrc().sql()) {
                    ddu ddu2 = new ddu(this);
                    noj[] nojArray = nop2.sqn();
                    int n2 = Integer.parseInt(nojArray[0].toString());
                    ddu2.uaa = Timestamp.valueOf(nojArray[1].toString()).getTime();
                    ddu2.tzz = Integer.parseInt(nojArray[2].toString());
                    this.tzs.put(n2, ddu2);
                    --this.tzu;
                }
                break;
            }
            case 3: {
                if (man2.qrc().lrj() != 0) {
                    nhv.aav(5, "SFGlobalLootManager", "handleMiddlewareSQLResultMessage() global loot save failed, SQL error " + man2.qrc().lrj());
                    this.cdpl = true;
                    gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.GUID, this.tzr);
                    gjb2.agf = false;
                    this.MessageDelegator.abd(gjb2);
                    assert (false);
                    return;
                }
                if (--this.oei > 0) break;
                gjb gjb3 = (gjb)this.MessageDelegator.aap(7194, this.GUID, this.tzr);
                gjb3.agf = true;
                this.MessageDelegator.abd(gjb3);
                break;
            }
            case 2: {
                nop[] nopArray = man2.qrc().sql();
                if (nopArray == null) break;
                for (nop nop3 : nopArray) {
                    this.tzu = Integer.parseInt(nop3.sqn()[0].toString());
                }
                this.bqf(this.tzu);
                break;
            }
            case 0: {
                break;
            }
            case 4: {
                if (man2.qrc().lrj() == 0) break;
                nhv.aav(5, "SFGlobalLootManager", "handleMiddlewareSQLResultMessage() periodic global loot flush failed, SQL error " + man2.qrc().lrj());
                this.cdpl = true;
            }
        }
    }

    private void aab(gja gja2) {
        if (this.tzs.size() == 0 || nju.cjmg) {
            gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.GUID, gja2.aej());
            gjb2.agf = true;
            this.MessageDelegator.abd(gjb2);
            return;
        }
        this.tzr = gja2.aej();
        this.vzt();
    }

    private void bqf(int n) {
        for (int i = 0; i < n; i += 100) {
            String string = "SELECT GroupID,LastDroppedTime,DroppedSoFar FROM global_loot WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " LIMIT " + i + ",100";
            this.aad(string, SFGlobalLootManager$DATABASE_ACTIONS.LOAD_GLOBAL_LOOT_LIST.ordinal(), "Darkfall_Read");
        }
    }

    private void ifr() {
        Map map2;
        lxb lxb2 = new lxb();
        Map map3 = lxb2.qpu();
        if (map3 != null) {
            this.tzo.putAll(map3);
            map3 = lxb2.qpt();
            this.tzq.putAll(map3);
        }
        if ((map2 = lxb2.qps()) != null) {
            this.tzp.putAll(map2);
        }
    }

    private void aad(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blh(string);
        mam2.dmf(n);
        mam2.blg(string2);
        this.MessageDelegator.aab(mam2);
    }
}

