// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bvt
extends bvj {
    private bvn ngs;
    private bvq ngt;
    private bvm ngu;
    private bvo ngv;
    private bvk ngw;
    private String lzo;
    private SFGUID ngx;
    private cvk nez;
    private SFVector3 ngy;
    private static final int ngz = 666;
    private static final int nha = 777;
    public static final double nhb = 14400.0;
    private String ngj;
    private SFGUID ngk;
    private int nhc = 1;
    private Map kzf = ner.rzk();
    private int nhd = 0;
    private float nhe = 0.0f;
    private long ngl = 0L;
    private long clmj = 0L;
    private static final long clmk = 60000L;
    private static final SimpleDateFormat nhf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public void fbz() {
        this.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_VULNERABLE_GLOBAL, new nmc(this.lzo));
    }

    public void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    public void aaa(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.ngk != null && this.nhd != 0) {
            this.apm(this.ngk);
        }
        this.ngj = string;
        this.ngk = sFGUID;
        this.chd(this.fcg());
        bvu bvu2 = (bvu)SFGamelogicInfo.seq().get(this.fcg().toLowerCase());
        assert (bvu2 != null);
        if (bvu2 == null) {
            return;
        }
        if (bvu2.fcq().size() > 0) {
            int n = niu.six().ajx(0, bvu2.fcq().size() - 1);
            this.nhd = (Integer)bvu2.fcq().get(n);
            this.nhe = ((Float)bvu2.fcr().get(n)).floatValue();
            this.ngl = this.MessageDelegator.kbz().getTimeInMillis();
        }
        this.ngu.aad(string, sFGUID);
        this.ngw.aad(string, sFGUID);
        this.nez.aos(this.ngj);
        if (this.ngk != null) {
            int n;
            List list = bvu2.fcm();
            if (list != null && !list.isEmpty()) {
                int[] nArray = new int[list.size()];
                int[] nArray2 = new int[list.size()];
                int n2 = 0;
                for (Object object : list) {
                    nArray[n2] = (Integer)((nhz)object).bszv;
                    nArray2[n2] = (Integer)((nhz)object).bszw;
                    ++n2;
                }
                for (int i = 0; i < nArray.length; ++i) {
                    Object object;
                    object = (fww)this.MessageDelegator.aap(7955, this.GUID, sFGUID2);
                    ((fww)object).ResourceTypes = new int[]{nArray[i]};
                    ((fww)object).ahtg = new int[]{nArray2[i]};
                    this.MessageDelegator.abd((SFMessageBase)object);
                }
                fmv fmv2 = (fmv)this.MessageDelegator.aap(24847, this.getGUID(), this.ngk);
                fmv2.ResourceTypes = nArray;
                fmv2.ahtg = nArray2;
                fmv2.flu = this.getGUID();
                if (bvu2.fcq().size() > 0 && bvu2.fcq().size() == bvu2.fcr().size()) {
                    fmv2.ahth = this.nhd;
                    fmv2.ahti = this.nhe;
                }
                this.MessageDelegator.abd(fmv2);
            }
            if ((n = bvu2.wvb()) > 0) {
                boolean bl = pzo.aab(this.MessageDelegator, this.getGUID(), this.ngk, n, this.fcg());
                nhv.aav(bl ? 3 : 5, "SFFortressSystemServer", "notifyOwnerChanged() " + this.fcg() + ": " + n + " maintenance points for clan " + this.ngj + " (" + String.valueOf(this.ngk) + ")" + (bl ? " sent" : " NOT sent"));
            }
        }
    }

    public final SFVector3 fca() {
        return this.ngs.fas().fam();
    }

    public final nir fcb() {
        return this.ngs.fas().fan();
    }

    public final void aaa(bvr bvr2, String string) {
        double d;
        this.ngk = bvr2.ngk;
        this.ngj = bvr2.ngj;
        double d2 = bvr2.ngb;
        this.ngl = bvr2.ngl;
        if (string.toLowerCase().equals("ubelenfau")) {
            if (d2 > 172800.0) {
                d2 = 172800.0;
            }
        } else if (d2 > 518400.0) {
            d2 = 518400.0;
        }
        if ((d2 += (d = this.aaa(d2, string, true))) < 3600.0) {
            d2 = 3600.0;
        }
        if (bvr2.ngm > 0 && d2 > 0.0) {
            boolean bl;
            bvu bvu2 = (bvu)SFGamelogicInfo.seq().get(string.toLowerCase());
            boolean bl2 = bl = bvu2 != null && bvu2.fcq().contains(bvr2.ngm);
            if (bl) {
                fmv fmv2 = (fmv)this.MessageDelegator.aap(24847, this.getGUID(), this.ngk);
                fmv2.flu = this.getGUID();
                fmv2.ResourceTypes = new int[0];
                fmv2.ahtg = new int[0];
                fmv2.ahth = bvr2.ngm;
                fmv2.ahti = bvr2.ngn;
                this.nhd = bvr2.ngm;
                this.nhe = bvr2.ngn;
                this.MessageDelegator.abd(fmv2);
            }
        }
        this.ngv.adq(d2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void fcc() {
        String string;
        String string2;
        String string3;
        String string4;
        if (this.ngv == null) {
            return;
        }
        if (this.ngs == null) {
            return;
        }
        String string5 = this.fcg();
        if (string5 == null) {
            return;
        }
        if (this.ngs.faz() == SFFortressSystemType.SEA_FORTRESS) {
            string4 = "sea";
        } else if (this.ngs.faz() == SFFortressSystemType.LAND_TOWER) {
            string4 = "land";
        } else {
            return;
        }
        double d = this.ngv.fbr();
        long l = System.currentTimeMillis();
        long l2 = l + (long)(d * 1000.0);
        Object object = nhf;
        synchronized (object) {
            string3 = nhf.format(new Date(l2));
            string2 = nhf.format(new Date(l));
            string = this.ngl <= 0L ? "NULL" : "'" + nhf.format(new Date(this.ngl)) + "'";
        }
        object = string5.replace("'", "''");
        String string6 = this.ngj == null ? "NULL" : "'" + this.ngj.replace("'", "''") + "'";
        String string7 = "INSERT INTO fortress_status (fortress_name, fortress_type, clan_owner_name, vulnerability_at, last_capture_at, updated_at) VALUES ('" + (String)object + "', '" + string4 + "', " + string6 + ", '" + string3 + "', " + string + ", '" + string2 + "') ON DUPLICATE KEY UPDATE fortress_type = VALUES(fortress_type), clan_owner_name = VALUES(clan_owner_name), vulnerability_at = VALUES(vulnerability_at), last_capture_at = VALUES(last_capture_at), updated_at = VALUES(updated_at)";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string7);
        this.MessageDelegator.aab(mam2);
    }

    private void apm(SFGUID sFGUID) {
        fmv fmv2 = (fmv)this.MessageDelegator.aap(24847, this.getGUID(), sFGUID);
        fmv2.flu = this.getGUID();
        fmv2.ResourceTypes = new int[0];
        fmv2.ahtg = new int[0];
        fmv2.ahth = -1;
        this.MessageDelegator.abd(fmv2);
    }

    private void chd(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        if (this.ngs != null && this.ngs.faz() != SFFortressSystemType.LAND_TOWER) {
            return;
        }
        if (net.cdvn == null) {
            return;
        }
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), net.cdvn);
        rdh.aaa(eon2, string, this.ngk, this.ngj);
        this.MessageDelegator.abd(eon2);
    }

    public double aaa(double d, String string, boolean bl) {
        if (string == null) {
            return 0.0;
        }
        bvu bvu2 = (bvu)SFGamelogicInfo.seq().get(string.toLowerCase());
        if (bvu2 != null && bvu2.fco() != null) {
            try {
                int n = -1;
                int n2 = -1;
                int n3 = -1;
                String[] stringArray = bvu2.fco().split(":");
                if (stringArray != null && stringArray.length > 0) {
                    n = Integer.parseInt(stringArray[0]);
                    if (stringArray.length > 1) {
                        n2 = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray.length > 2) {
                        n3 = Integer.parseInt(stringArray[2]);
                    }
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.add(13, (int)d);
                    if (bl && calendar2.get(9) == 0 && !string.toLowerCase().equals("ubelenfau")) {
                        calendar2.add(5, -1);
                    }
                    Calendar calendar3 = (Calendar)calendar2.clone();
                    calendar3.set(11, n);
                    if (string.toLowerCase().equals("ubelenfau")) {
                        Calendar calendar4 = Calendar.getInstance();
                        calendar4.setTimeInMillis(this.ngl);
                        if (calendar4.get(9) == 1) {
                            if (calendar2.get(7) != calendar.get(7)) {
                                return 0.0;
                            }
                            calendar3.add(10, 5);
                        }
                    }
                    if (calendar3.get(12) != n2) {
                        calendar3.set(12, n2);
                    }
                    if (calendar3.get(13) != n3) {
                        calendar3.set(13, n3);
                    }
                    return (double)(calendar3.getTimeInMillis() - calendar2.getTimeInMillis()) / 1000.0;
                }
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return 0.0;
    }

    public final void aaa(bvn bvn2) {
        this.ngs = bvn2;
        this.lzo = bvn2.faw();
        assert (bvn2.far());
        bvl bvl2 = bvn2.fas();
        assert (bvl2 != null);
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.col(bvl2.fal());
        fpa2.aha(bvl2.fam());
        fpa2.abw(bvl2.fan());
        fpa2.aww(true);
        fpa2.bhj(this.getGUID());
        fpa2.blt(666);
        this.MessageDelegator.abd(fpa2);
        if (this.ngk != null) {
            fmt fmt2 = (fmt)this.MessageDelegator.aap(24837, this.getGUID(), this.ngk);
            fmt2.ahlx = null;
            fmt2.lzm = this.getGUID();
            fmt2.lzo = this.fcg();
            fmt2.lzn = bvl2.fam();
            fmt2.agoz = 3;
            this.MessageDelegator.abd(fmt2);
        }
    }

    public final void aaa(bvr bvr2) {
        bvr2.ngk = this.ngk;
        bvr2.ngj = this.ngj;
        bvr2.ngb = this.ngv.fbr();
        bvr2.ngl = this.ngl;
        bvr2.FileName = this.ngs.fax();
        bvr2.fid = this.ngx;
        bvr2.ngm = this.nhd;
        bvr2.ngn = this.nhe;
    }

    private void aaa(fpb fpb2) {
        assert (fpb2.hqo() == 666);
        assert (fpb2.lck() != null);
        this.nez = fpb2.lck();
        this.MessageDelegator.aaa(this.nez);
        this.fcd();
        this.ngv.aab(this.nez);
        this.ngv.fbc();
        this.ngu.aaa(this.nez);
        if (this.ngs.faz() == SFFortressSystemType.SEA_FORTRESS) {
            this.ngw.faf();
            this.ngu.fap();
        } else {
            this.ngu.faq();
        }
    }

    private void fcd() {
        Map map2 = afl.acb(this.nez.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Kill 01");
        if (afk2 == null) {
            assert (false);
            return;
        }
        this.ngy = new SFVector3();
        nir nir2 = new nir();
        afk2.aaa(this.nez.gdz().gaw(), this.nez.gdz().gay(), this.ngy, nir2);
    }

    @Override
    public void initialize() {
        this.ngu = new bvm(this);
        this.ngu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ngu);
        this.ngv = new bvo(this);
        this.ngv.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ngv);
        this.ngw = new bvk(this);
        this.ngw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ngw);
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        long l = System.currentTimeMillis();
        if (l >= this.clmj) {
            this.clmj = l + 60000L;
            this.chd(this.fcg());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aaa((fpb)sFMessageBase);
                break;
            }
            case 24845: {
                this.aaa((fnc)sFMessageBase);
                break;
            }
            case 24848: {
                this.aaa((fmq)sFMessageBase);
                break;
            }
            case 7193: {
                this.aab((gja)sFMessageBase);
                break;
            }
            case 7192: {
                this.aab((gjh)sFMessageBase);
                break;
            }
            case 24851: {
                this.aaa((fmo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fnc fnc2) {
        fnd fnd2 = (fnd)this.MessageDelegator.aap(24846, this.getGUID(), fnc2.aej());
        this.MessageDelegator.aab(fnc2, fnd2);
        fnd2.ngk = this.ngk;
        fnd2.ngj = this.ngj;
        fnd2.lzo = this.lzo;
        fnd2.ahtu = this.ngv.fbr();
        this.MessageDelegator.abd(fnd2);
    }

    public final bvn fce() {
        return this.ngs;
    }

    public final void aab(bvn bvn2) {
        this.ngs = bvn2;
    }

    public final bvq fcf() {
        return this.ngt;
    }

    public final void aaa(bvq bvq2) {
        this.ngt = bvq2;
    }

    public final String fcg() {
        return this.lzo;
    }

    public final void akz(String string) {
        this.lzo = string;
    }

    public final SFGUID fch() {
        return this.ngx;
    }

    public final void apn(SFGUID sFGUID) {
        this.ngx = sFGUID;
    }

    public final String fci() {
        return this.ngj;
    }

    public final SFGUID fcj() {
        return this.ngk;
    }

    public final SFVector3 fck() {
        return this.ngy;
    }

    private void aaa(fmq fmq2) {
        if (this.ngk == null) {
            return;
        }
        if (!this.ngk.equals(fmq2.esz)) {
            return;
        }
        this.aaa("", null, null);
    }

    private void aab(gja gja2) {
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.nhn = this.nhc++;
        gjg2.aae(SFPersistenceStorableCategory.FORTRESS);
        gjg2.fox = this.ngx.getObjectSpaceGUID();
        gjg2.Sequence = 0;
        mbz mbz2 = new mbz();
        mbz2.fid = this.ngx;
        mbz2.bjcv = new bvr();
        this.aaa(mbz2.bjcv);
        gjg2.fus = mbz2;
        this.kzf.put(gjg2.nhn, gja2);
        this.MessageDelegator.abc(gjg2);
    }

    private void aab(gjh gjh2) {
        gja gja2 = (gja)this.kzf.remove(gjh2.nhn);
        if (gja2 == null) {
            nhv.aav(5, "SFFortressSystemServer", "handlePersistenceManagerStoreObjectResponseMessage(): No save request for tag " + gjh2.nhn);
            assert (false);
            return;
        }
        gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
        gjb2.nhn = gja2.nhn;
        gjb2.agf = gjh2.agf;
        this.MessageDelegator.abc(gjb2);
    }

    private void aaa(fmo fmo2) {
        if (this.ngv.ehz()) {
            fmp fmp2 = (fmp)this.MessageDelegator.aap(24852, this.GUID, fmo2.aej());
            this.MessageDelegator.aab(fmo2, fmp2);
            if (this.ngv.fbs()) {
                fmp2.cib(2);
            } else {
                fmp2.cib(1);
            }
        } else {
            this.ngv.adr((double)fmo2.lbq() * 3600.0);
            fmp fmp3 = (fmp)this.MessageDelegator.aap(24852, this.GUID, fmo2.aej());
            this.MessageDelegator.aab(fmo2, fmp3);
            fmp3.cib(2);
            fmp3.agu(this.ngv.fbr());
            this.MessageDelegator.abd(fmp3);
        }
    }

    static {
        nhf.setTimeZone(TimeZone.getTimeZone("UTC"));
    }
}

