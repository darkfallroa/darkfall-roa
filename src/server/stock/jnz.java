// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jnz
extends hjd {
    private au jMp;
    private jqg jMq;
    private kcu jMr;
    private ada jMs;
    private dqz jMt;
    private String dHB;
    private SFGUID jMu;
    private frf aip;
    private SFVector3 jMv;
    private static final int jMw = 666;
    private static final int jMx = 777;
    public static final double lFU = 14400.0;
    private String abW;
    private SFGUID abX;
    private int cmP = 1;
    private Map jMy = kvs.cgz();

    public void bSR() {
        this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_VULNERABLE_GLOBAL, new fsj(this.dHB));
    }

    public void b(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(sFChatConstants$ChatNotificationType);
        anq2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(anq2);
    }

    public void i(String string, SFGUID sFGUID) {
        this.abW = string;
        this.abX = sFGUID;
        this.jMr.b(string, sFGUID);
        this.jMt.b(string, sFGUID);
        this.aip.jw(this.abW);
        if (this.abX != null) {
            lhc lhc2 = (lhc)hsj.bwO().get(this.bAw().toLowerCase());
            assert (lhc2 != null);
            if (lhc2 == null) {
                return;
            }
            List list = lhc2.aOy();
            if (list != null && !list.isEmpty()) {
                int[] nArray = new int[list.size()];
                int[] nArray2 = new int[list.size()];
                int n2 = 0;
                for (gms gms2 : list) {
                    nArray[n2] = (Integer)gms2.fGI;
                    nArray2[n2] = (Integer)gms2.fGJ;
                    ++n2;
                }
                lie lie2 = (lie)this.MessageDelegator.a(24847, this.getGUID(), this.abX);
                lie2.bm = this.getGUID();
                lie2.ResourceTypes = nArray;
                lie2.aMt = nArray2;
                this.MessageDelegator.w(lie2);
            }
        }
    }

    public final SFVector3 bSS() {
        return this.jMp.T().Hl();
    }

    public final jei bST() {
        return this.jMp.T().Hm();
    }

    public final void a(aaf aaf2, String string) {
        lhc lhc2;
        Calendar calendar;
        this.abX = aaf2.abX;
        this.abW = aaf2.abW;
        double d2 = System.currentTimeMillis() / 1000L;
        double d3 = aaf2.abY;
        if (d3 < 8640000.0) {
            d3 = d2 + d3;
        }
        Calendar calendar2 = calendar = (lhc2 = (lhc)hsj.bwO().get(string.toLowerCase())) == null ? null : lhc2.cvU();
        if (calendar != null) {
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTimeInMillis((long)d3 * 1000L);
            calendar.set(calendar3.get(1), calendar3.get(2), calendar3.get(5));
            Calendar calendar4 = Calendar.getInstance();
            calendar4.setTime(calendar.getTime());
            calendar4.add(13, 14400);
            if (calendar3.before(calendar) || calendar3.after(calendar4)) {
                int n2 = new Random().nextInt(14400);
                calendar3.setTime(calendar.getTime());
                calendar3.add(13, n2);
            }
            d3 = calendar3.getTimeInMillis() / 1000L;
        }
        if (d3 < d2 + 3600.0) {
            d3 = d2 + 3600.0;
        }
        double d4 = d3 - d2;
        this.jMs.x(d4);
    }

    public final void a(au au2) {
        this.jMp = au2;
        this.dHB = au2.X();
        assert (au2.S());
        gyu gyu2 = au2.T();
        assert (gyu2 != null);
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.S(gyu2.br());
        lkj2.setPosition(gyu2.Hl());
        lkj2.setRotation(gyu2.Hm());
        lkj2.ep(true);
        lkj2.eu(this.getGUID());
        lkj2.j(666);
        this.MessageDelegator.w(lkj2);
        if (this.abX != null) {
            cki cki2 = (cki)this.MessageDelegator.a(24837, this.getGUID(), this.abX);
            cki2.dHC = null;
            cki2.adm = this.getGUID();
            cki2.dHB = this.bAw();
            cki2.dHD = gyu2.Hl();
            cki2.LZ = 3;
            this.MessageDelegator.w(cki2);
        }
    }

    public final void a(aaf aaf2) {
        aaf2.abX = this.abX;
        aaf2.abW = this.abW;
        aaf2.abY = this.jMs.tC() + (double)(System.currentTimeMillis() / 1000L);
        aaf2.FileName = this.jMp.Y();
        aaf2.jR = this.jMu;
    }

    private void b(dh dh2) {
        assert (dh2.ac() == 666);
        assert (dh2.bT() != null);
        this.aip = dh2.bT();
        this.MessageDelegator.a(this.aip);
        this.rd();
        this.jMs.b(this.aip);
        this.jMs.tm();
        this.jMr.b(this.aip);
        this.jMr.bXf();
        this.jMt.asS();
    }

    private void rd() {
        Map map2 = ezk.iG(this.aip.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_Structure Kill 01");
        if (dqc2 == null) {
            assert (false);
            return;
        }
        this.jMv = new SFVector3();
        jei jei2 = new jei();
        dqc2.a(this.aip.bu().Js(), this.aip.bu().Jt(), this.jMv, jei2);
    }

    @Override
    public void initialize() {
        this.jMr = new kcu(this);
        this.jMr.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jMr);
        this.jMs = new ada(this);
        this.jMs.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jMs);
        this.jMt = new dqz(this);
        this.jMt.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jMt);
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25346: {
                this.b((dh)sFMessageBase);
                break;
            }
            case 24845: {
                this.a((khs)sFMessageBase);
                break;
            }
            case 24848: {
                this.a((joh)sFMessageBase);
                break;
            }
            case 7193: {
                this.a((gpq)sFMessageBase);
                break;
            }
            case 7192: {
                this.a((inv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(khs khs2) {
        lix lix2 = (lix)this.MessageDelegator.a(24846, this.getGUID(), khs2.cC());
        this.MessageDelegator.a(khs2, lix2);
        lix2.abX = this.abX;
        lix2.abW = this.abW;
        lix2.dHB = this.dHB;
        lix2.lll = this.jMs.tC();
        this.MessageDelegator.w(lix2);
    }

    public final au bSU() {
        return this.jMp;
    }

    public final void b(au au2) {
        this.jMp = au2;
    }

    public final jqg bSV() {
        return this.jMq;
    }

    public final void a(jqg jqg2) {
        this.jMq = jqg2;
    }

    public final String bAw() {
        return this.dHB;
    }

    public final void no(String string) {
        this.dHB = string;
    }

    public final SFGUID bSW() {
        return this.jMu;
    }

    public final void ln(SFGUID sFGUID) {
        this.jMu = sFGUID;
    }

    public final String aRO() {
        return this.abW;
    }

    public final SFGUID aRN() {
        return this.abX;
    }

    public final SFVector3 bSX() {
        return this.jMv;
    }

    private void a(joh joh2) {
        if (this.abX == null) {
            return;
        }
        if (!this.abX.equals(joh2.L)) {
            return;
        }
        this.i("", null);
    }

    private void a(gpq gpq2) {
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.bu = this.cmP++;
        ab2.a(SFPersistenceStorableCategory.FORTRESS);
        ab2.aG = this.jMu.getObjectSpaceGUID();
        ab2.Sequence = 0;
        gbz gbz2 = new gbz();
        gbz2.jR = this.jMu;
        gbz2.hcY = new aaf();
        this.a(gbz2.hcY);
        ab2.aH = gbz2;
        this.jMy.put(ab2.bu, gpq2);
        this.MessageDelegator.d(ab2);
    }

    private void a(inv inv2) {
        gpq gpq2 = (gpq)this.jMy.remove(inv2.bu);
        if (gpq2 == null) {
            dkh.c(5, "SFFortressSystemServer", "handlePersistenceManagerStoreObjectResponseMessage(): No save request for tag " + inv2.bu);
            assert (false);
            return;
        }
        kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
        kzv2.bu = gpq2.bu;
        kzv2.fm = inv2.fm;
        this.MessageDelegator.d(kzv2);
    }
}

