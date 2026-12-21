// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class bgn
extends cgf
implements bgd {
    private static final Integer jiy = new Integer(0);
    private final Set jiz = ner.rzl();
    public static final float cmjn = 1.2f;
    private SFVector3 Position;
    private final int jja;
    protected Integer jjb;
    protected Boolean jjc;
    protected Boolean clum;
    protected SFGUID esz;
    protected boolean jjd;
    protected final SFGUID jje;
    protected SFGUID jjf;
    protected final SFGUID jjg;
    protected SFGUID jih;
    protected boolean dvk;
    protected boolean izn;
    protected boolean jjh;
    protected SFDarkfallConstants$PvpFlag izq = SFDarkfallConstants$PvpFlag.blue;
    protected SFRaceAlliance fxw = SFRaceAlliance.UNKNOWN;
    private SFRaceAlliance clwv = SFRaceAlliance.UNKNOWN;

    public bgn(SFGUID sFGUID, SFGUID sFGUID2, int n, boolean bl) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n > 0);
        this.jje = sFGUID;
        this.jjg = sFGUID2;
        this.jja = n;
        this.izn = false;
        this.jjh = bl;
    }

    @Override
    public void aaa(bgf bgf2) {
        this.jiz.add(bgf2);
    }

    public SFGUID auz() {
        return this.esz;
    }

    public float aai(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (this.Position == null) {
            return -1.0f;
        }
        if (sFVector3 == null) {
            return -1.0f;
        }
        sFVector32.x = this.Position.x - sFVector3.x;
        sFVector32.y = this.Position.y - sFVector3.y;
        sFVector32.z = this.Position.z - sFVector3.z;
        return (float)Math.sqrt(sFVector32.x * sFVector32.x + sFVector32.y * sFVector32.y + sFVector32.z * sFVector32.z);
    }

    public SFGUID cwn() {
        return this.jje;
    }

    public SFVector3 fuw() {
        return this.Position;
    }

    public SFRaceAlliance bbc() {
        return this.fxw;
    }

    public SFGUID boo() {
        return this.jjg;
    }

    public SFGUID wow() {
        return this.jjf;
    }

    public int getResourceType() {
        return this.jja;
    }

    public boolean dqa() {
        return jiy.compareTo(this.jjb) <= 0;
    }

    public boolean ayv() {
        return this.jjc;
    }

    public boolean dqb() {
        return this.jjh;
    }

    public boolean isGM() {
        return this.izn;
    }

    @Override
    public void aab(bge bge2) {
        if (bge2 == null) {
            return;
        }
        if (!bge2.dkr()) {
            return;
        }
        for (bgf bgf2 : this.jiz) {
            bgf2.aaa(bge2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8195: {
                this.aab((hfq)sFMessageBase);
                break;
            }
            case 8196: {
                this.aab((hfr)sFMessageBase);
                break;
            }
            case 8197: {
                this.aaa((hfw)sFMessageBase);
                break;
            }
            case 5636: {
                this.aac((gdw)sFMessageBase);
                break;
            }
            case 12548: {
                this.aaa((fme)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aab(bgf bgf2) {
        this.jiz.remove(bgf2);
    }

    public void dqc() {
        if (this.jjf == null) {
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, this.jje);
            gdv2.cqr(1);
            gdv2.aiwr = true;
            this.MessageDelegator.abd(gdv2);
        } else {
            this.dqh();
        }
    }

    public void dqd() {
        if (this.jjd) {
            fmf fmf2 = (fmf)this.MessageDelegator.aap(12547, this.GUID, this.jjf);
            fmf2.ahsc = this.GUID;
            this.MessageDelegator.abd(fmf2);
            this.jjd = false;
        }
    }

    public void cww() {
        this.dqe();
        this.dqd();
        this.selfDestruct();
        this.MessageDelegator.bel(this.GUID);
    }

    @Override
    public String toString() {
        return null;
    }

    private void dqe() {
        if (this.dvk) {
            hfs hfs2 = (hfs)this.MessageDelegator.aap(8194, this.GUID, this.jjg);
            hfs2.jih = this.jih;
            this.MessageDelegator.abd(hfs2);
            this.dvk = false;
            this.MessageDelegator.bel(this.jih);
            this.jih = null;
        }
    }

    private void aac(int n, afm afm2) {
        assert (n > 0);
        if (n <= 0) {
            return;
        }
        if (afm2 == null) {
            nhv.aav(5, "SFAITowerTarget", "handleAttribute() attribute==null");
            assert (false);
            return;
        }
        block0 : switch (n) {
            case 1: {
                switch (afm2.getType()) {
                    case 1296: {
                        this.jjb = (Integer)afm2.anl();
                        if (this.jjb != null) {
                            this.dqf();
                        }
                        this.dqg();
                        break;
                    }
                    case 11104: {
                        this.izq = SFDarkfallConstants$PvpFlag.getFlag((Integer)afm2.anl());
                        this.dqf();
                        this.dqg();
                        break;
                    }
                    case 9840: {
                        this.esz = (SFGUID)afm2.anl();
                        this.dqg();
                        break;
                    }
                    case 1312: {
                        this.jjc = (Boolean)afm2.anl();
                        if (this.jjc != null) {
                            this.dqf();
                        }
                        this.dqg();
                        break;
                    }
                    case 11120: {
                        this.clum = (Boolean)afm2.anl();
                        break;
                    }
                    case 1488: {
                        if (afm2.anl() == null) break block0;
                        this.Position = new SFVector3(((age)afm2.anl()).Position);
                        this.Position.y += 1.2f;
                        break;
                    }
                    case 1136: {
                        if (afm2.anl() == null) break block0;
                        this.izn = ((afx)afm2).aop() > SFPlayerAccessLevelType.PLAYER.ordinal();
                        this.dqf();
                        this.dqg();
                        break;
                    }
                    case 11136: {
                        this.aan(afm2);
                        break;
                    }
                }
                break;
            }
            case 2: {
                switch (afm2.getType()) {
                    case 1296: {
                        this.jjb = (Integer)afm2.anl();
                        this.dqf();
                        this.dqg();
                        break;
                    }
                    case 11104: {
                        this.izq = SFDarkfallConstants$PvpFlag.getFlag((Integer)afm2.anl());
                        this.dqf();
                        this.dqg();
                        break;
                    }
                    case 1312: {
                        this.jjc = (Boolean)afm2.anl();
                        this.dqf();
                        this.dqg();
                        break;
                    }
                    case 11120: {
                        this.clum = (Boolean)afm2.anl();
                        break;
                    }
                    case 9840: {
                        this.esz = (SFGUID)afm2.anl();
                        this.dqg();
                        break;
                    }
                    case 1488: {
                        if (this.Position == null) {
                            this.Position = new SFVector3(((age)afm2.anl()).Position);
                        } else {
                            this.Position.copyFrom(((age)afm2.anl()).Position);
                        }
                        this.Position.y += 1.2f;
                        break;
                    }
                    case 1136: {
                        if (afm2.anl() == null) break block0;
                        this.izn = ((afx)afm2).aop() > SFPlayerAccessLevelType.PLAYER.ordinal();
                        break;
                    }
                    case 11136: {
                        this.aan(afm2);
                        break;
                    }
                }
                break;
            }
            default: {
                assert (false) : "Invalid EventType provided: " + n;
                break;
            }
        }
    }

    private void aan(afm afm2) {
        if (afm2.anl() == null) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(((afx)afm2).aop());
        this.fxw = sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance;
        this.wiq();
    }

    private void wiq() {
        boolean bl;
        if (this.clwv == SFRaceAlliance.UNKNOWN) {
            return;
        }
        if (this.fxw == SFRaceAlliance.UNKNOWN) {
            return;
        }
        boolean bl2 = bl = !this.clwv.isAlliedToRaceAlliance(this.fxw);
        if (bl == this.jjh) {
            return;
        }
        this.jjh = bl;
        this.dqf();
        this.dqg();
    }

    public void aal(SFRaceAlliance sFRaceAlliance) {
        this.clwv = sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance;
        this.wiq();
    }

    private void dqf() {
        this.aab(new bfq(this.jjb, this.jjc, this.jje, this.izn, this.jjh, this.izq));
    }

    private void dqg() {
        this.aab(new bfr(this.jjb, this.jjc, this.esz, this.jjg, this.jje, this.izn, this.izq));
    }

    private void aac(gdw gdw2) {
        if (gdw2.nla == null) {
            return;
        }
        this.jjf = gdw2.nla;
        this.dqh();
    }

    private void aaa(hfw hfw2) {
        if (hfw2.akmy == 1) {
            // empty if block
        }
    }

    private void dqh() {
        if (!this.jjd) {
            fmb fmb2 = (fmb)this.MessageDelegator.aap(12545, this.GUID, this.jjf);
            fmb2.ahsc = this.GUID;
            fmb2.msu = this.unj();
            this.MessageDelegator.abd(fmb2);
            this.jjd = true;
        }
    }

    protected void aab(hfq hfq2) {
        if (hfq2.goz <= 0) {
            return;
        }
        if (hfq2.gqd == null) {
            return;
        }
        if (!this.jih.equals(hfq2.aej())) {
            return;
        }
        this.aac(hfq2.goz, hfq2.gqd);
    }

    protected void aab(hfr hfr2) {
        afm[] afmArray;
        if (hfr2.caq == null) {
            return;
        }
        if (!this.jih.equals(hfr2.aej())) {
            return;
        }
        this.dvk = true;
        for (afm afm2 : afmArray = hfr2.caq) {
            this.aac(1, afm2);
        }
    }

    protected int[] unj() {
        return new int[]{5, 6, 7, 9};
    }

    protected abstract void aaa(fme var1);

    protected void dob() {
        throw new UnsupportedOperationException("Not supported! (Maybe you should overwrite this.)");
    }

    public SFDarkfallConstants$PvpFlag dks() {
        return this.izq;
    }

    public Integer dqi() {
        return this.jjb;
    }
}

