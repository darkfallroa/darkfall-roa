// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class csj
extends csg {
    private static final int rac = 0;
    private static final int rad = 1;
    private boolean rae = true;
    private bsm qxq = new bsm(this);
    private cgi qxr = null;
    private static final double raf = 1800.0;
    private static final double rag = 1800.0;
    private String rah = "";
    private SFVector3 rai = null;
    private int raj = 0;
    private int rak = 1;
    private boolean ral = false;
    private double ram = 0.0;
    private double ran = 0.0;
    private boolean rao = false;
    private static float rap = 0.1f;
    private static int raq = 50;
    private static int rar = 40;
    private static final SimpleDateFormat ras = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final long rat = 1800000L;
    private static final float rau = 10.0f;
    private double rav = 0.0;
    private double raw = 0.0;
    private SFGUID rax = null;
    private String gqh = "";
    private boolean dlx = false;
    private boolean ray = false;
    private boolean raz = false;
    private boolean rba = true;
    private boolean rbb = false;
    private boolean rbc = false;
    private boolean rbd = false;
    private boolean rbe = true;
    private SFGUID rbf = null;
    private boolean rbg = false;
    private List rbh;
    private dae rbi;
    private czn rbj;
    private List rbk = null;
    private czp rbl;
    private dai rbm;

    public csj() {
        super(true);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gwm();
        if (this.gzj()) {
            this.rbm = new dai(this, this.gzk().hvp().hxu(), this.gzk().hvp().hxv());
            this.rbm.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rbm);
            int n = this.rbm.hzc();
            this.rbl = new czp(this, n);
            this.rbl.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rbl);
        }
        this.gzf();
    }

    public void aaa(csi csi2) {
        assert (csi2 != null);
        this.rax = csi2.ngk;
        this.gzf();
        if (!this.gzj()) {
            this.gzi();
        } else {
            this.rbl.aac(csi2);
            if (this.rax != null) {
                fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), this.rax);
                fag2.acom = true;
                this.MessageDelegator.abd(fag2);
                this.aae(this.rax, 0, 2);
            }
        }
    }

    private void gyn() {
        if (this.rax != null) {
            fin fin2 = (fin)this.MessageDelegator.aap(24068, this.getGUID(), this.rax);
            fin2.acom = true;
            fin2.ahlx = this.rbf;
            fin2.lzc = this.getGUID();
            fin2.lzg = this.rbj.eqq();
            fin2.lze = this.rbj.hvv();
            fin2.lzf = this.rbj.hvu();
            fin2.lzd = this.gdz().gav();
            fin2.agoz = 3;
            this.MessageDelegator.abd(fin2);
            fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), this.rax);
            fag2.acom = true;
            this.MessageDelegator.abd(fag2);
        }
    }

    public boolean isLawless() {
        if (!this.rbd && this.gyr()) {
            this.gyv();
        }
        return this.rbd;
    }

    public void aab(csi csi2) {
        if (!this.gzj()) {
            if (this.dlx) {
                csi2.ngk = null;
                csi2.qzz = 0L;
            } else {
                csi2.ngk = this.rax;
                csi2.qzz = 0L;
            }
        } else {
            csi2.ngk = this.rbl.hwv();
            csi2.qzz = 0L;
            csi2.qzy = this.rbl.hwp();
            csi2.raa = this.rbl.hwr();
            csi2.rab = this.rbl.hws();
        }
        this.gzh();
    }

    public void aaa(dae dae2, SFGUID sFGUID, String string) {
        dad dad2;
        if (!this.dlx) {
            nhv.aav(5, "SFControlPointServer", "notifyVillageCaptured() village has reported being captured outside of vulnerable time frame.");
            return;
        }
        this.rbi = dae2;
        this.rbi.azr(sFGUID);
        this.rbf = sFGUID;
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        if (this.rbj != null && this.rbj.hvp() != null && (dad2 = (dad)this.rbj.hvp().taf.get(sFGUID)) != null && dad2.hyk()) {
            ery2.blt(dad2.axk());
        }
        this.MessageDelegator.abd(ery2);
        this.gyo();
        this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_PARTY, new nls(dae2.hyr().length), new nmc(this.rbj.eqq()), new nmc(string));
    }

    private void gyo() {
        if (!this.raz) {
            if (this.rak == 0) {
                this.raj = 1;
            } else if (this.rak == 1) {
                this.raj = 2;
            } else if (this.rak == 2) {
                this.raj = 0;
            } else {
                this.ral = false;
            }
            if (this.rak == this.rbh.size() - 1) {
                this.ral = true;
            }
            this.raz = true;
            this.gyu();
        }
        if (this.rbc) {
            this.rbc = false;
            this.gyu();
        }
        this.gyq();
        this.raw = this.MessageDelegator.fcs().TotalTime;
    }

    private void gyp() {
        if (this.raz) {
            this.raz = false;
            this.gyu();
        }
        if (!this.rbb) {
            this.rbb = true;
            this.gyu();
        }
        if (!this.rbc) {
            this.rbc = true;
            this.gyu();
        }
        this.gyv();
    }

    public boolean ehz() {
        return this.dlx;
    }

    public void gxo() {
        if (this.dlx) {
            return;
        }
        if (!this.ray) {
            this.ray = true;
        }
        this.dlx = true;
        this.rbb = false;
        this.rao = false;
        this.gzf();
        this.gyu();
        this.rbj.hvp().apu(this.dlx);
        if (this.rbl != null) {
            this.rbl.hwa();
        }
        this.gyx();
        this.aof(true);
    }

    public boolean gyq() {
        if (!this.dlx) {
            return false;
        }
        this.dlx = false;
        this.gzf();
        this.rbj.hvp().apu(this.dlx);
        this.gyu();
        if (this.rbl != null) {
            this.rbl.hwb();
        }
        this.gyx();
        this.aof(false);
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aof(boolean bl) {
        String string;
        String string2;
        if (this.rbj == null) {
            return;
        }
        SFPlayerVillageType sFPlayerVillageType = this.rbj.getVillageType();
        if (sFPlayerVillageType == null || sFPlayerVillageType == SFPlayerVillageType.UNKNOWN_VILLAGE) {
            return;
        }
        if (this.rah == null || this.rah.length() == 0) {
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = this.aaa(bl, l);
        Object object = ras;
        synchronized (object) {
            string2 = ras.format(new Date(l2));
            string = ras.format(new Date(l));
        }
        object = this.rah.replace("'", "''");
        String string3 = "INSERT INTO village_status (village_name, village_type, is_vulnerable, next_change_at, updated_at) VALUES ('" + (String)object + "', " + sFPlayerVillageType.ordinal() + ", " + (bl ? 1 : 0) + ", '" + string2 + "', '" + string + "') ON DUPLICATE KEY UPDATE village_type = VALUES(village_type), is_vulnerable = VALUES(is_vulnerable), next_change_at = VALUES(next_change_at), updated_at = VALUES(updated_at)";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string3);
        this.MessageDelegator.aab(mam2);
    }

    private long aaa(boolean bl, long l) {
        if (this.gzj()) {
            if (this.rbm == null) {
                return l;
            }
            double d = this.rbm.hza();
            if (d <= 0.0) {
                return l;
            }
            return l + (long)(d * 1000.0);
        }
        if (bl) {
            return l + 1800000L;
        }
        double d = this.dgx();
        if (d <= 0.0) {
            return l;
        }
        return l + (long)(d * 1000.0);
    }

    @Override
    public bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        double d;
        super.doTick(sFGameTime);
        if (this.qxq != null) {
            this.qxq.abe(sFGameTime);
        }
        if (!this.gzj()) {
            if (this.rbh == null) {
                return;
            }
            Iterator iterator = this.rbh.iterator();
            while (iterator.hasNext()) {
                double d2 = (Double)iterator.next();
                int n = this.aeo(d2);
                int n2 = this.aep(d2);
                this.rbg = false;
                if (this.gyz() == n && n2 >= 0 && n2 < 30 && this.gza() < 30) {
                    this.rbg = true;
                    break;
                }
                if (this.gyz() != n || n2 < 30 || this.gza() < 30) continue;
                this.rbg = true;
                break;
            }
            this.eeb();
            this.gys();
        }
        if (this.gdz() != null && this.rai == null) {
            this.rai = this.gdz().gav();
        }
        if ((d = this.dgx()) >= 0.0 && d < 1800.0 && !this.rao) {
            this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_VULNERABLE_SOON_GLOBAL, new nmc(this.rbj.eqq()), new nmc(Integer.toString(30)));
            this.rao = true;
        }
        if (this.rba) {
            this.rba = false;
            this.gyx();
        }
        if (this.rbe) {
            this.gzl();
        }
    }

    private boolean gyr() {
        this.ram = this.MessageDelegator.fcs().TotalTime;
        String string = SFDarkfallConfig.ajj(this.gdz().gav());
        return string == null || SFGamelogicInfo.seu().getLawLessTiles().contains(string.toLowerCase());
    }

    private void gys() {
        if (this.dlx) {
            this.gyt();
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        double d2 = d - this.raw;
        double d3 = this.dgx();
        if (d3 > 0.0 && d3 < 1800.0) {
            this.gyp();
            return;
        }
        if (this.rbg) {
            if (!this.raz) {
                this.gyv();
            } else if (d2 > 1800.0) {
                if (this.gyr()) {
                    this.gyv();
                } else {
                    this.gyw();
                }
                return;
            }
            return;
        }
        if (this.rbd && d2 > 1800.0) {
            if (this.gyr()) {
                this.gyv();
            } else {
                this.gyw();
            }
            return;
        }
    }

    private void gyt() {
        if (this.isLawless()) {
            this.gyv();
        } else {
            this.gyw();
        }
        if (this.raz) {
            this.raz = false;
            this.gyu();
        }
        if (this.rbb) {
            this.rbb = false;
            this.gyu();
        }
        if (!this.rbc) {
            this.rbc = true;
            this.gyu();
        }
    }

    private void gyu() {
        this.rbe = true;
    }

    private void gyv() {
        if (this.rbd) {
            return;
        }
        this.rbd = true;
        this.rbj.apv(this.rbd);
        this.gyu();
    }

    private void gyw() {
        if (!this.rbd) {
            return;
        }
        if (this.gyr()) {
            return;
        }
        this.rbd = false;
        this.rbj.apv(this.rbd);
        this.gyu();
    }

    private void eeb() {
        if (this.dlx) {
            if (this.rbg) {
                if (this.raz) {
                    this.gyo();
                    return;
                }
            } else if (!this.gyj()) {
                this.gyo();
                return;
            }
            return;
        }
        double d = this.dgx();
        if (this.rbg && d <= 0.0 && !this.raz) {
            this.gxo();
        }
    }

    public void gyx() {
        Object object = this.gzj() ? this.gyy() : (this.dlx ? this.rah + " is active::st::Control platforms are open for capture." : this.rah + " is inactive");
        this.aoh((String)object);
    }

    private String gyy() {
        String string = this.rah;
        Object object = "";
        Object object2 = "";
        int n = 0;
        if (this.rbl != null) {
            n = this.rbl.hwu();
        }
        object = n > 0 ? "::hdr::Shielded (" + SFGameTime.getFormattedTimeRemainingFromSeconds(n) + ")" : (this.ehz() ? (this.gzk().getVillageType() == SFPlayerVillageType.SEA_VILLAGE ? "::hdr::Vulnerable to ship cannon damage" : "::hdr::Vulnerable to siege damage") : "::hdr::Invulnerable");
        if (this.rbl != null) {
            String[] stringArray = this.rbl.hws();
            if (stringArray.length == 1) {
                object2 = "::st::Owned by " + stringArray[0];
            } else if (stringArray.length > 1) {
                object2 = String.format("::st::Owned by %s and %d others", stringArray[0], stringArray.length - 1);
            }
        }
        return String.format("%s%s%s", string, object2, object);
    }

    private boolean gyj() {
        if (this.rbj == null) {
            return false;
        }
        if (this.rbj.hvp() == null) {
            return false;
        }
        return this.rbj.hvp().gyj();
    }

    private double dgx() {
        double d;
        if (this.gzj()) {
            return this.rbm.ecv();
        }
        if (this.rbg && !this.raz) {
            return 0.0;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        if (this.rbh != null) {
            Collections.sort(this.rbh);
            int n = 0;
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;
            int n5 = 0;
            int n6 = 0;
            if (this.rbh.size() > 0) {
                d = (Double)this.rbh.get(0);
                n = this.aeo(d);
                n4 = this.aep(d);
            }
            if (this.rbh.size() > 1) {
                double d2 = (Double)this.rbh.get(1);
                n2 = this.aeo(d2);
                n5 = this.aep(d2);
            }
            if (this.rbh.size() > 2) {
                double d3 = (Double)this.rbh.get(2);
                n3 = this.aeo(d3);
                n6 = this.aep(d3);
            }
            calendar2.set(11, n);
            calendar2.set(12, n4);
            int n7 = 0;
            if (this.gyz() >= 0 && this.gyz() <= n && this.rbh.size() > 0) {
                calendar2.set(11, n);
                calendar2.set(12, n4);
                n7 = 0;
                this.ral = false;
                if (this.gyz() == n && this.gza() >= n4 + 30) {
                    calendar2.set(11, n2);
                    calendar2.set(12, n5);
                    n7 = 1;
                }
                if (this.raj == 1) {
                    calendar2.set(11, n2);
                    calendar2.set(12, n5);
                    n7 = 1;
                }
            } else if (this.gyz() >= n && this.gyz() <= n2 && this.rbh.size() > 1 && !this.ral) {
                calendar2.set(11, n2);
                calendar2.set(12, n5);
                n7 = 1;
                if (this.gyz() == n2 && this.gza() >= n5 + 30) {
                    calendar2.set(11, n3);
                    calendar2.set(12, n6);
                    n7 = 2;
                }
                if (this.raj == 2) {
                    calendar2.set(11, n3);
                    calendar2.set(12, n6);
                    n7 = 2;
                }
            } else if (this.gyz() >= n2 && this.gyz() <= n3 && this.rbh.size() > 2) {
                calendar2.set(11, n3);
                calendar2.set(12, n6);
                n7 = 2;
                if (this.gyz() == n3 && this.gza() >= n6 + 30) {
                    calendar2.add(5, 1);
                    calendar2.set(11, n);
                    calendar2.set(12, n4);
                    n7 = 0;
                } else if (this.ral) {
                    calendar2.add(5, 1);
                    calendar2.set(11, n);
                    calendar2.set(12, n4);
                    n7 = 0;
                }
            } else if ((this.gyz() > n3 || this.ral) && this.rbh.size() > 0) {
                calendar2.add(5, 1);
                calendar2.set(11, n);
                calendar2.set(12, n4);
                n7 = 0;
            }
            this.rak = n7;
        }
        if (calendar2 != null) {
            d = calendar2.getTimeInMillis() - calendar.getTimeInMillis();
            return d / 1000.0;
        }
        return Calendar.getInstance().getTimeInMillis() / 1000L;
    }

    private int aeo(double d) {
        String string = Double.toString(d);
        int n = string.indexOf(".");
        return Integer.parseInt(string.substring(0, n));
    }

    private int aep(double d) {
        String string = Double.toString(d);
        int n = string.indexOf(".");
        String string2 = string.substring(n + 1);
        int n2 = Integer.parseInt(string.substring(n + 1));
        if (string2.length() == 1) {
            n2 = Integer.parseInt(string2 + "0");
        }
        return n2;
    }

    private int gyz() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(11);
    }

    private int gza() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(12);
    }

    private void aas(SFGUID sFGUID, String string) {
        this.rax = sFGUID;
        this.gqh = string;
        this.gzf();
    }

    private double gzb() {
        if (this.gzj()) {
            return this.rbm.hza();
        }
        if (this.dlx) {
            return 1800.0;
        }
        return this.dgx();
    }

    private String gzc() {
        if (this.gqh != null && this.gqh.length() > 0) {
            return this.gqh;
        }
        return null;
    }

    private int gzd() {
        if (this.gzj()) {
            if (this.rbj != null && this.rbj.getVillageType() == SFPlayerVillageType.SEA_VILLAGE) {
                return SFResourceConstants.upa;
            }
            return SFResourceConstants.uoz;
        }
        return SFResourceConstants.uoy;
    }

    private int gze() {
        return this.dlx ? 0 : 1;
    }

    private void gzf() {
        double d = this.gzb();
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = this.gdz().gav();
        gwk2.Duration = d;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 0;
        gwk2.pjv = this.getGUID();
        gwk2.DisplayName = this.rbj.eqq();
        gwk2.dno = this.gzc();
        gwk2.ResourceType = this.gzd();
        gwk2.dnp = this.gze();
        gwk2.dnq = this.rbl != null ? this.rbl.hwq() : -1.0;
        this.MessageDelegator.abd(gwk2);
        nhv.aav(2, "SFControlPointServer", "updateMapMarkers() village='" + this.rah + "' displayName='" + gwk2.DisplayName + "' clan='" + gwk2.dno + "' resourceType=" + gwk2.ResourceType + " subState=" + gwk2.dnp + " ownershipExpiresInSecs=" + gwk2.dnq + " Duration=" + gwk2.Duration + " Timestamp=" + gwk2.dnr + " isVulnerable=" + this.dlx + " VillageLiveCount=" + this.raj + " currentHour=" + this.gyz() + " currentMinute=" + this.gza() + " ToGUID=" + String.valueOf(net.bpgu));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            switch (sFMessageBase.kor()) {
                case 12813: {
                    this.aaa((erz)sFMessageBase);
                    break;
                }
                case 13826: {
                    this.aab((fah)sFMessageBase);
                    break;
                }
                case 11034: {
                    this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                    break;
                }
                case 11107: {
                    this.aab((gwc)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    private void aab(gwc gwc2) {
        gzq gzq2 = (gzq)this.MessageDelegator.aap(11122, this.getGUID(), gwc2.aej());
        gzq2.akej = this.gzg();
        gzq2.rah = this.rbj.eqq();
        gzq2.Position = this.gdz().gav();
        this.MessageDelegator.abd(gzq2);
    }

    private boolean gzg() {
        if (this.rbl != null && !this.rbl.hwd()) {
            return false;
        }
        if (this.raz) {
            return false;
        }
        if (!this.rbc) {
            return false;
        }
        if (this.rbj == null) {
            return false;
        }
        if (this.rbj.hvp() == null) {
            return false;
        }
        Map map2 = this.rbj.hvp().hxy();
        for (Integer n : map2.values()) {
            if (n < 600) continue;
            return false;
        }
        return true;
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, this.getClass().getSimpleName(), "handleSystemMessageSendingErrorMessage() : Could Not Contact Owner Clan... Resetting Control-Point '" + this.rbj.eqq() + "' to Free State!!!");
        this.aas(null, "");
    }

    private void gzh() {
        long l = this.rbf != null ? this.rbf.getGUID() : 0L;
        String string = "Insert Into village_lastcapturer Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.rbj.hvw().getGUID() + "," + l + ") On duplicate Key Update LastCapturerPSOGUID=" + l;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private void gzi() {
        String string = "Select LastCapturerPSOGUID From village_lastcapturer  Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   ControlPointGUID=" + this.rbj.hvw().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            if (man2.qqw() == 1) {
                this.gyn();
            }
            nhv.aav(5, "SFControlPointServer", "handleSqlResultMessage() SQL Result NULL.");
            assert (false);
            return;
        }
        int n = man2.qqw();
        switch (n) {
            case 0: {
                if (noo2.lrj() == 0) break;
                nhv.aav(5, "SFControlPointServer", "handleSqlResultMessage() SQL error storing last capturer.");
                assert (false);
                break;
            }
            case 1: {
                noj[] nojArray;
                if (noo2.lrj() != 0) {
                    nhv.aav(5, "SFControlPointServer", "handleSqlResultMessage() SQL error fetching last capturer.");
                    assert (false);
                    break;
                }
                nop[] nopArray = noo2.sql();
                if (nopArray == null || nopArray.length != 1 || nopArray[0] == null || (nojArray = nopArray[0].sqn()) == null || nojArray.length != 1 || nojArray[0] == null) break;
                try {
                    long l = Long.parseLong(nojArray[0].toString());
                    SFGUID sFGUID = SFGUID.fromLong(l);
                    if (!net.dwj(sFGUID.getObjectSpaceGUID())) break;
                    this.rbf = sFGUID;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFControlPointServer", "handleSqlResultMessage() Number format exception for " + nojArray[0].toString());
                    assert (false);
                    break;
                }
            }
        }
        if (n == 1) {
            this.gyn();
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aab(fah fah2) {
        if (this.rax != null && this.rax.equals(fah2.auz())) {
            this.gqh = fah2.awc();
            this.gzf();
        }
    }

    public void abu(SFGUID sFGUID, int n) {
        SFGUID sFGUID2 = this.rax;
        this.rax = sFGUID;
        this.gqh = "";
        if (sFGUID != null) {
            fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), sFGUID);
            fag2.acom = true;
            this.MessageDelegator.abd(fag2);
        }
        if (sFGUID2 != null && !sFGUID2.equals(sFGUID)) {
            this.aae(sFGUID2, 1, n);
        }
        if (sFGUID != null && !sFGUID.equals(sFGUID2)) {
            this.aae(sFGUID, 0, n);
        }
    }

    private void aae(SFGUID sFGUID, int n, int n2) {
        if (sFGUID == null) {
            return;
        }
        glc glc2 = (glc)this.MessageDelegator.aap(24330, this.getGUID(), sFGUID);
        glc2.Type = n;
        glc2.ajgu = n2;
        Enum enum_ = this.rbj != null && this.rbj.getVillageType() != null ? this.rbj.getVillageType().toTerritoryResourceType() : null;
        glc2.dly = enum_ != null ? enum_.ordinal() : -1;
        glc2.ajgv = this.getGUID();
        glc2.rah = this.rbj != null ? this.rbj.eqq() : this.rah;
        glc2.rai = this.gdz() != null ? this.gdz().gav() : null;
        this.MessageDelegator.abd(glc2);
    }

    private void aaa(erz erz2) {
        if (this.rbi == null || erz2.azj() == null || !erz2.azj().equals(this.rbi.azj())) {
            nhv.aav(5, "SFControlPointServer", "handleCharacterNamedPropertiesResponseMessage() Member's party GUID does not match winning party GUID!!");
            return;
        }
        this.awp(this.rbi.hyt());
        if (this.rbi.evk()) {
            for (SFGUID sFGUID : this.rbi.hyr()) {
                this.awq(sFGUID);
            }
        }
    }

    private void awp(SFGUID sFGUID) {
        Object object;
        Object object2;
        Iterator iterator2;
        niu niu2 = niu.six();
        this.rbk = ner.rzj();
        for (Iterator iterator2 : this.rbj.hvx()) {
            if (!niu2.agu(((czo)((Object)iterator2)).Probability)) continue;
            this.aaa(this.rbk, ((czo)((Object)iterator2)).ResourceType, ((czo)((Object)iterator2)).byd());
        }
        Set set2 = this.rbj.hvy();
        if (set2 != null && !set2.isEmpty()) {
            iterator2 = set2.iterator();
            while (iterator2.hasNext()) {
                object2 = (nhz)iterator2.next();
                this.aaa(this.rbk, (int)((Integer)((nhz)object2).bszv), (Integer)((nhz)object2).bszw);
            }
        }
        if ((iterator2 = this.rbj.hvz()) != null && !iterator2.isEmpty()) {
            object2 = iterator2.iterator();
            while (object2.hasNext()) {
                object = (nhz)object2.next();
                this.aaa(this.rbk, (int)((Integer)((nhz)object).bszv), (Integer)((nhz)object).bszw);
            }
        }
        if (!this.rbk.isEmpty()) {
            Object object32;
            object2 = new int[this.rbk.size()];
            object = new int[this.rbk.size()];
            int n = 0;
            for (Object object32 : this.rbk) {
                object2[n] = (Integer)((nhz)object32).bszv;
                object[n++] = (Integer)((nhz)object32).bszw;
            }
            fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, sFGUID);
            fww2.ResourceTypes = (int[])object2;
            fww2.ahtg = (int[])object;
            this.MessageDelegator.abd(fww2);
            object32 = new StringBuilder();
            for (int i = 0; i < ((Object)object2).length; ++i) {
                Object object4 = object2[i];
                Object object5 = object[i];
                if (((StringBuilder)object32).length() == 0) {
                    ((StringBuilder)object32).append((int)object4).append(":").append((int)object5);
                    continue;
                }
                ((StringBuilder)object32).append(",").append((int)object4).append(":").append((int)object5);
            }
            String string = "INSERT INTO village_capture_log (`GameID`,`WorldID`,`PartyMembers`,`Village`,`RewardsTo`,`Rewards`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + SFStatsDatabaseObject.aoj(this.rbi.hyu()) + "," + SFStatsDatabaseObject.aoj(this.rbj.hvp().hyc()) + "," + sFGUID.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(((StringBuilder)object32).toString()) + ")";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            mam2.dmf(0);
            this.MessageDelegator.aab(mam2);
        }
    }

    private void awq(SFGUID sFGUID) {
        String string = this.rbj.eqq();
        nly nly2 = new nly(string);
        this.aad(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CAPTURE_PARTY, nly2);
        if (!this.rbk.isEmpty()) {
            int[] nArray = new int[this.rbk.size()];
            int[] nArray2 = new int[this.rbk.size()];
            int n = 0;
            for (nhz nhz2 : this.rbk) {
                nArray[n] = (Integer)nhz2.bszv;
                nArray2[n++] = (Integer)nhz2.bszw;
                String string2 = SFResourceConstants.brt((Integer)nhz2.bszv);
                this.aad(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CAPTURE_PARTY_REWARD, new nls((Integer)nhz2.bszw), new nly(string2));
            }
        }
    }

    private void aaa(List list, int n, int n2) {
        if (!SFResourceConstants.buv(n) && n2 > 1) {
            for (int i = 0; i < n2; ++i) {
                list.add(new nhz(n, 1));
            }
        } else {
            list.add(new nhz(n, n2));
        }
    }

    @Override
    public void gwm() {
        super.gwm();
    }

    public cgi gxd() {
        return this.qxr;
    }

    public void aaa(cgi cgi2) {
        this.qxr = cgi2;
    }

    public boolean gzj() {
        if (this.rbj == null) {
            return false;
        }
        return this.rbj.getVillageType().usesDamageBasedCapture();
    }

    public final czn gzk() {
        return this.rbj;
    }

    public final void aaa(czn czn2) {
        this.rbj = czn2;
        this.rah = this.rbj.hvp().hyc();
        this.rbh = this.rbj.hvp().hyd();
    }

    private void aad(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    public static void bif(int n) {
        raq = n > 0 ? n : raq;
    }

    private void gzl() {
        this.rbe = false;
        glf glf2 = (glf)this.MessageDelegator.aap(24327, this.GUID, net.aagg);
        glf2.fmt = this.getGUID();
        glf2.rah = this.rbj.eqq();
        glf2.rai = this.gdz().gav();
        glf2.dlx = this.gzg();
        glf2.afol = SFGamelogicInfo.ajq(this.gdz().gav()).ordinal();
        glf2.dly = this.rbj.getVillageType().ordinal();
        this.MessageDelegator.abd(glf2);
    }

    public String gzm() {
        return this.gzk().hvp().hyc();
    }

    public void gzn() {
        boolean bl;
        this.gyx();
        boolean bl2 = bl = this.rax != null && (this.gqh == null || this.gqh.length() == 0);
        if (!bl) {
            this.gzf();
        }
    }

    static {
        ras.setTimeZone(TimeZone.getTimeZone("UTC"));
    }
}

