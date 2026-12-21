// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFGlobalLootManager$DATABASE_ACTIONS;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bmb
extends esw {
    private static final int cDZ = 0;
    private static final int cEa = 1;
    private static final int cEb = 2;
    private static final int cEc = 100;
    private static final int cEd = 86400000;
    private static final boolean cEe = true;
    private int cEf;
    private int aIR;
    private final Map cEg = kvs.cgz();
    private SFGUID cEh;
    private final Map cEi = kvs.cgz();
    private int cEj;
    private long cEk;
    private int cEl;

    @Override
    public void initialize() {
        super.initialize();
        this.SB();
        this.SA();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6160: {
                this.a((awu)sFMessageBase);
                break;
            }
            case 6162: {
                this.a((akh)sFMessageBase);
                break;
            }
            case 7193: {
                this.a((gpq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.j((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void Sz() {
        StringBuffer stringBuffer = new StringBuffer("Values");
        this.aIR = 0;
        int n2 = 0;
        for (Map.Entry entry : this.cEi.entrySet()) {
            Integer n3 = (Integer)entry.getKey();
            gcn gcn2 = (gcn)entry.getValue();
            if (n3 == null || gcn2 == null) continue;
            int n4 = n3;
            stringBuffer.append("(" + hip.bba + "," + hip.bbb + "," + n4 + ",'" + new Timestamp(gcn2.hdx) + "'," + gcn2.hdw + ")");
            if (++n2 >= 100 || n2 >= this.cEi.size()) {
                String string = "INSERT INTO global_loot(GameID,WorldID,GroupID,LastDroppedTime,DroppedSoFar)" + stringBuffer;
                this.c(string, SFGlobalLootManager$DATABASE_ACTIONS.SAVE_GLOBAL_LOOT_LIST.ordinal(), "Darkfall");
                stringBuffer = new StringBuffer("Values");
                n2 = 0;
                ++this.aIR;
                continue;
            }
            stringBuffer.append(",");
        }
        if (stringBuffer.length() > "Values".length()) {
            String string = "INSERT INTO global_loot(GameID,WorldID,GroupID,LastDroppedTime,DroppedSoFar)" + stringBuffer;
            this.c(string, SFGlobalLootManager$DATABASE_ACTIONS.SAVE_GLOBAL_LOOT_LIST.ordinal(), "Darkfall");
            ++this.aIR;
        }
    }

    private void SA() {
        String string = "SELECT COUNT(*) FROM global_loot WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb;
        this.c(string, SFGlobalLootManager$DATABASE_ACTIONS.ROWS_COUNT.ordinal(), "Darkfall_Read");
    }

    private void a(akh akh2) {
        float f2 = akh2.aEB;
        this.cEf = (int)(f2 * 60000.0f);
    }

    private void a(awu awu2) {
        cfm cfm2 = (cfm)this.MessageDelegator.a(6161, this.GUID, awu2.cC());
        Set set = (Set)this.cEg.get(awu2.bnj);
        if (this.cEk == 0L && this.cEl++ > 50) {
            this.cEk = this.MessageDelegator.aKo().getTimeInMillis();
        }
        if (this.cEk != 0L && set != null && set.size() > 0 && this.cEj <= 0) {
            long l2 = awu2.bnk;
            ArrayList arrayList = kvs.cgy();
            for (qp qp2 : set) {
                long l3;
                long l4;
                long l5;
                gcn gcn2 = (gcn)this.cEi.get(qp2.LB);
                long l6 = l5 = this.cEf <= 0 ? (long)((int)(8.64E7f / qp2.Lz)) : (long)this.cEf;
                if (gcn2 == null) {
                    gcn2 = new gcn(this);
                    gcn2.hdx = (long)((double)l2 - (double)l5 * 0.99);
                    this.cEi.put(qp2.LB, gcn2);
                }
                if ((double)(l4 = l2 - this.cEk) < Math.min((double)l5 * 0.35, 2.592E7) || (l3 = l2 - gcn2.hdx) < l5) continue;
                arrayList.add(qp2.LA);
                ++gcn2.hdw;
                gcn2.hdx = l2;
            }
            cfm2.dCm = arrayList.toArray(new imr[arrayList.size()]);
        }
        this.MessageDelegator.w(cfm2);
    }

    private void j(ekn ekn2) {
        int n2 = ekn2.getContext();
        if (n2 < 0) {
            assert (false);
            return;
        }
        switch (SFGlobalLootManager$DATABASE_ACTIONS.values()[n2]) {
            case LOAD_GLOBAL_LOOT_LIST: {
                hiu[] hiuArray;
                if (ekn2.aDP().getErrorCode() != 0) {
                    cze.ams().errorExit("SQLErrorCode: " + ekn2.aDP().getErrorCode() + " Global Loot did not load correctly!");
                    break;
                }
                for (hiu hiu2 : hiuArray = ekn2.aDP().bxb()) {
                    gcn gcn2 = new gcn(this);
                    czn[] cznArray = hiu2.bqM();
                    int n3 = Integer.parseInt(cznArray[0].toString());
                    gcn2.hdx = Timestamp.valueOf(cznArray[1].toString()).getTime();
                    gcn2.hdw = Integer.parseInt(cznArray[2].toString());
                    this.cEi.put(n3, gcn2);
                    --this.cEj;
                }
                break;
            }
            case SAVE_GLOBAL_LOOT_LIST: {
                if (ekn2.aDP().getErrorCode() != 0) {
                    dkh.c(5, this.getClass().getName(), "handleMiddlewareSQLResultMessage: Can't save Global Loot table to database.");
                    kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.GUID, this.cEh);
                    kzv2.fm = false;
                    this.MessageDelegator.w(kzv2);
                    assert (false);
                    return;
                }
                if (--this.aIR > 0) break;
                kzv kzv3 = (kzv)this.MessageDelegator.a(7194, this.GUID, this.cEh);
                kzv3.fm = true;
                this.MessageDelegator.w(kzv3);
                break;
            }
            case ROWS_COUNT: {
                hiu[] hiuArray = ekn2.aDP().bxb();
                if (hiuArray == null) break;
                for (hiu hiu3 : hiuArray) {
                    this.cEj = Integer.parseInt(hiu3.bqM()[0].toString());
                }
                this.it(this.cEj);
                break;
            }
            case FLUSH_TO_DB: {
                if (ekn2.aDP().getErrorCode() != 0) {
                    dkh.c(5, this.getClass().getName(), "handleMiddlewareSQLResultMessage: Can't prepare to save Global Loot table to database.");
                    kzv kzv4 = (kzv)this.MessageDelegator.a(7194, this.GUID, this.cEh);
                    kzv4.fm = false;
                    this.MessageDelegator.w(kzv4);
                    assert (false);
                    return;
                }
                this.Sz();
            }
        }
    }

    private void a(gpq gpq2) {
        if (this.cEi.size() == 0) {
            kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.GUID, gpq2.cC());
            kzv2.fm = true;
            this.MessageDelegator.w(kzv2);
            return;
        }
        this.cEh = gpq2.cC();
        String string = "DELETE FROM global_loot WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb;
        this.c(string, SFGlobalLootManager$DATABASE_ACTIONS.FLUSH_TO_DB.ordinal(), "Darkfall");
    }

    private void it(int n2) {
        for (int i2 = 0; i2 < n2; i2 += 100) {
            String string = "SELECT GroupID,LastDroppedTime,DroppedSoFar FROM global_loot WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " LIMIT " + i2 + "," + 100;
            this.c(string, SFGlobalLootManager$DATABASE_ACTIONS.LOAD_GLOBAL_LOOT_LIST.ordinal(), "Darkfall_Read");
        }
    }

    private void SB() {
        eyk eyk2 = new eyk();
        Map map2 = eyk2.aKL();
        if (map2 != null) {
            this.cEg.putAll(map2);
        }
    }

    private void c(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, crh.dTO);
        bck2.dx(string);
        bck2.setContext(n2);
        bck2.dw(string2);
        this.MessageDelegator.b(bck2);
    }
}

