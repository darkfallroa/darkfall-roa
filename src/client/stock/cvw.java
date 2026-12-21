// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cvw
extends cgf {
    private cvu rym = null;
    public static final int ryn = 12;
    public static final long ryo = 432000000L;
    public static final long ryp = 3024000000L;
    public static final double ryq = 3600.0;
    public static final long ryr = 21600000L;
    public static final float rys = 1.15f;
    private double ryt = 0.0;
    private long ryu = 0L;
    private SFVector3 ryv = null;
    private nir ryw = null;
    private cru ryx = null;
    private cru ryy = null;
    private static final int ryz = 1;
    private static final int rza = 2;
    private boolean rzb = false;
    private boolean rzc = false;
    private frp rzd = null;
    private String rze = null;

    public cvw(cvu cvu2) {
        assert (cvu2 != null);
        this.rym = cvu2;
        this.ryu = System.currentTimeMillis();
        this.fcd();
        if (!this.rym.hjb()) {
            this.aov("Abandoned House");
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aku(1);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.ryx != null) {
            this.aaa(this.ryx);
            this.ryx = null;
        }
        if (this.ryy != null) {
            this.aaa(this.ryy);
            this.ryy = null;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aaa((eqk)sFMessageBase);
                break;
            }
            case 23825: {
                this.aaa((frn)sFMessageBase);
                break;
            }
            case 23823: {
                this.aaa((frp)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.rym.hjb() && !this.rzb) {
            this.hjs();
        }
    }

    public void hjq() {
    }

    private void aaa(String string, String string2, SFGUID sFGUID, int n) {
        this.ryt = this.MessageDelegator.fcs().TotalTime;
        this.ryu = System.currentTimeMillis();
        assert (this.ryy != null);
        if (this.ryy != null) {
            this.aaa(this.ryy);
            this.ryy = null;
        }
        assert (this.ryx == null);
        if (this.ryx == null) {
            this.aku(1);
        }
        this.rze = string + " " + string2;
        if (this.rym.hjp() == null) {
            return;
        }
        this.rym.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAX_PAID_BY_PLAYER, new nmc(this.rze), new nmc(Integer.toString(n)));
    }

    protected void hjr() {
        this.ryt = this.MessageDelegator.fcs().TotalTime;
        this.ryu = System.currentTimeMillis();
        this.rze = null;
        if (this.ryy != null) {
            this.aaa(this.ryy);
            this.ryy = null;
        }
        if (this.ryx == null) {
            this.aku(1);
        }
        this.rym.aoh("Taxes Paid");
    }

    private void hjs() {
        boolean bl;
        if (this.ryt + 3600.0 > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.ryt = this.MessageDelegator.fcs().TotalTime;
        long l = System.currentTimeMillis() - this.ryu;
        boolean bl2 = bl = l < 432000000L;
        if (bl) {
            if (this.ryy != null) {
                this.aaa(this.ryy);
                this.ryy = null;
                assert (this.ryx == null);
                this.aku(1);
            } else if (this.ryx == null) {
                // empty if block
            }
        } else {
            if (this.ryx != null) {
                this.aaa(this.ryx);
                this.ryx = null;
                assert (this.ryy == null);
                this.aku(2);
            } else if (this.ryy == null) {
                // empty if block
            }
            if (this.ryu + 3024000000L > System.currentTimeMillis()) {
                Object object = "";
                long l2 = this.ryu + 3024000000L - System.currentTimeMillis();
                nhv.aav(0, "SFHouseTaxManager", "Delta MS: " + l2);
                if (l2 <= 0L) {
                    l2 = 1L;
                }
                Long l3 = l2 /= 1000L;
                nhv.aav(0, "SFHouseTaxManager", "Delta Seconds: " + l2);
                if (l2 <= 0L) {
                    l2 = 1L;
                }
                nhv.aav(0, "SFHouseTaxManager", "Delta Minutes: " + (l2 /= 60L));
                Long l4 = l2;
                if (l2 <= 0L) {
                    l2 = 1L;
                }
                if ((l2 /= 60L) < 24L) {
                    if (l4 % 60L != 0L) {
                        ++l2;
                    }
                    object = l2 == 1L ? "The owner will lose this house in less then one hour!" : "The owner will lose this house in " + l2 + " hours!";
                }
                this.rym.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAX_REMINDER, new nmc(Integer.toString(this.hjt())));
                this.aov(this.hjt() + " Gold owed in taxes::st::" + (String)object);
            } else {
                this.hja();
            }
        }
    }

    private void aou(String string) {
        if (this.ryx == null) {
            return;
        }
        afm afm2 = this.ryx.gvz().acx(1328);
        if (afm2 instanceof agi) {
            agi agi2 = (agi)afm2;
            agi2.ach(string);
        }
    }

    private void aov(String string) {
        if (this.ryy == null) {
            return;
        }
        afm afm2 = this.ryy.gvz().acx(1328);
        if (afm2 instanceof agi) {
            agi agi2 = (agi)afm2;
            agi2.ach(string);
        }
    }

    private void hja() {
        this.rym.hja();
        this.hjr();
    }

    private boolean hiz() {
        if (this.ryx == null && this.ryy == null && !this.rzb) {
            return true;
        }
        return this.ryx != null;
    }

    private int hjt() {
        if (this.hiz()) {
            return 0;
        }
        long l = System.currentTimeMillis() - (this.ryu + 432000000L);
        if (l < 0L) {
            // empty if block
        }
        assert (l >= 0L);
        if (l <= 0L) {
            l = 1L;
        }
        long l2 = 432000000L;
        assert (l2 > 0L);
        if (l2 <= 0L) {
            l2 = 1L;
        }
        l /= 1000L;
        l2 /= 1000L;
        l /= 60L;
        l2 /= 60L;
        int n = (int)(l2 /= 60L) * 12;
        int n2 = (int)((float)((int)(l /= 60L) * 12) * 1.15f);
        if (n <= 0) {
            n = 1;
        }
        assert (n > 0);
        assert (n2 >= 0);
        int n3 = n + n2;
        if (n3 <= 0) {
            n3 = 1;
        }
        return n3;
    }

    private void fcd() {
        this.ryv = new SFVector3();
        this.ryw = new nir();
        assert (this.rym.gdz() != null);
        if (this.rym.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.rym.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint House Flag");
        if (afk2 == null) {
            assert (false);
        } else {
            this.ryv = new SFVector3(afk2.amy());
            this.ryw = new nir(afk2.getRotation());
        }
    }

    private void aku(int n) {
        this.rzb = true;
        SFVector3 sFVector3 = new SFVector3(this.rym.gdz().gaw());
        nir nir2 = new nir(this.rym.gdz().gay());
        sFVector3.add(nir2.akc(this.ryv));
        nir2.aco(this.ryw);
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.blt(n);
        if (n == 1) {
            eqj2.aai(SFResourceConstants.vee);
        } else {
            eqj2.aai(SFResourceConstants.vef);
        }
        eqj2.setPosition(sFVector3);
        eqj2.setRotation(nir2);
        eqj2.avn(true);
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    private void aaa(cru cru2) {
        assert (cru2 != null);
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.avq(true);
        eqp2.awm(cru2.getGUID());
        this.MessageDelegator.abd(eqp2);
        this.MessageDelegator.aoi(cru2.getGUID());
    }

    private void aaa(eqk eqk2) {
        this.rzb = false;
        if (eqk2.hqo() == 1) {
            if (this.ryy != null) {
                this.aaa(this.ryy);
                this.ryy = null;
            }
            if (this.ryx != null) {
                assert (false);
                this.aaa(this.ryx);
                this.ryx = null;
            }
            this.ryx = eqk2.kra();
            if (this.rze != null) {
                this.aou("Taxes paid by " + this.rze);
            }
            if (!this.rym.hjb()) {
                this.aou("Vacant");
                this.rym.aoh(this.rym.gwo() + " (Vacant)");
            }
        } else if (eqk2.hqo() == 2) {
            if (this.ryx != null) {
                this.aaa(this.ryx);
                this.ryx = null;
            }
            if (this.ryy != null) {
                assert (false);
                this.aaa(this.ryy);
                this.ryy = null;
            }
            this.ryy = eqk2.kra();
            if (this.rym.hjb()) {
                this.aov(this.hjt() + " Gold owed in taxes");
            }
        } else assert (false);
        this.MessageDelegator.aaa(eqk2.kra());
        eqk2.kra().gxe();
    }

    private void aaa(frn frn2) {
        fro fro2 = (fro)this.MessageDelegator.aap(23826, this.rym.getGUID(), frn2.aej());
        this.MessageDelegator.aab(frn2, fro2);
        if (!this.rym.hjb()) {
            fro2.aiad = 0;
        }
        fro2.aiad = this.rzc || this.hiz() ? 0 : this.hjt();
        this.MessageDelegator.abd(fro2);
    }

    private void aaa(frp frp2) {
        if (!this.rym.hjb()) {
            frq frq2 = (frq)this.MessageDelegator.aap(23824, this.rym.getGUID(), frp2.aej());
            this.MessageDelegator.aab(frp2, frq2);
            frq2.agn = 5;
            frq2.Amount = 0;
            this.MessageDelegator.abd(frq2);
            return;
        }
        if (this.rzc || this.hiz()) {
            frq frq3 = (frq)this.MessageDelegator.aap(23824, this.rym.getGUID(), frp2.aej());
            this.MessageDelegator.aab(frp2, frq3);
            frq3.agn = 1;
            frq3.Amount = 0;
            this.MessageDelegator.abd(frq3);
            return;
        }
        if (!SFPlayerAccessLevelType.getAccessLevelType(frp2.afxm).isExperiencedGM() && !this.rym.axj(frp2.mvx)) {
            frq frq4 = (frq)this.MessageDelegator.aap(23824, this.rym.getGUID(), frp2.aej());
            this.MessageDelegator.aab(frp2, frq4);
            frq4.agn = 6;
            frq4.Amount = 0;
            this.MessageDelegator.abd(frq4);
            return;
        }
        if (!this.rym.axj(frp2.mvx)) {
            frq frq5 = (frq)this.MessageDelegator.aap(23824, this.rym.getGUID(), frp2.aej());
            this.MessageDelegator.aab(frp2, frq5);
            frq5.agn = 6;
            frq5.Amount = 0;
            this.MessageDelegator.abd(frq5);
            return;
        }
        assert (this.hjt() > 0);
        this.rzd = frp2;
        this.rzc = true;
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), frp2.mvx);
        fwz2.acom = true;
        fwz2.ResourceType = SFResourceConstants.ukv;
        fwz2.gjm = this.hjt();
        this.MessageDelegator.abd(fwz2);
    }

    private void aaa(fxa fxa2) {
        assert (this.rzc);
        assert (this.rzd != null);
        frq frq2 = (frq)this.MessageDelegator.aap(23824, this.rym.getGUID(), this.rzd.aej());
        this.MessageDelegator.aab(fxa2, frq2);
        if (!fxa2.aikt) {
            frq2.agn = 2;
            frq2.Amount = this.hjt();
        } else {
            frq2.agn = 3;
            frq2.Amount = this.hjt();
            this.aaa(this.rzd.dqz, this.rzd.dra, this.rzd.mvx, frq2.Amount);
        }
        this.MessageDelegator.abd(frq2);
        this.rzc = false;
        this.rzd = null;
    }

    public final long hju() {
        return this.ryu;
    }

    public final void aba(long l) {
        this.ryu = l;
        long l2 = System.currentTimeMillis() - this.ryu;
        if (l2 <= 0L) {
            this.ryu = System.currentTimeMillis();
        } else {
            long l3 = 3024000000L - l2;
            if (l3 < 21600000L) {
                this.ryu += 21600000L - l3;
            }
        }
        this.ryt = -3600.0;
    }
}

