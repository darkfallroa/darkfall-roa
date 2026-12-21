// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class rrn
extends cgf {
    private static final String cqig = "SFRunePlayerTracker";
    static final int[] cqih = new int[]{9840, 11120, 1312, 1136, 1344, 12320, 10944, 9844};
    static final int[] cqii = new int[]{5, 17, 6, 7, 9};
    public static final double cqij = 5.0;
    private final SFGUID cqik;
    private final rrk cqil = new rrk();
    private rro cqim;
    private SFGUID jih;
    private SFGUID jjf;
    private boolean jjd;
    private double cqin = Double.NaN;

    public rrn(SFGUID sFGUID, rro rro2) {
        this.cqik = sFGUID;
        this.cqim = rro2;
    }

    public SFGUID boo() {
        return this.cqik;
    }

    public rrk xpz() {
        return this.cqil;
    }

    public boolean xqa() {
        return this.jjd;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.cqik == null) {
            nhv.aav(5, cqig, "initialize() no PSO GUID");
            return;
        }
        this.jih = this.MessageDelegator.kbu();
        dun dun2 = new dun();
        dun2.setGUID(this.jih);
        dun2.bdd(this.GUID);
        dun2.abi(cqih);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, this.cqik);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
        this.xqb();
    }

    private void xqb() {
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, this.cqik);
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
    }

    public void aof(double d) {
        if (this.jjd || this.MessageDelegator == null || this.cqik == null) {
            return;
        }
        if (Double.isNaN(this.cqin)) {
            this.cqin = d + 5.0;
            return;
        }
        if (d < this.cqin) {
            return;
        }
        this.cqin = d + 5.0;
        this.xqb();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8196: {
                this.aac((hfr)sFMessageBase);
                break;
            }
            case 8195: {
                this.aac((hfq)sFMessageBase);
                break;
            }
            case 8197: {
                this.aac((hfw)sFMessageBase);
                break;
            }
            case 5636: {
                this.aae((gdw)sFMessageBase);
                break;
            }
            case 12548: {
                this.aac((fme)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aco(SFMessageBase sFMessageBase) {
        return this.jih != null && this.jih.equals(sFMessageBase.aej());
    }

    private void aac(hfr hfr2) {
        if (!this.aco(hfr2)) {
            return;
        }
        if (hfr2.caq != null) {
            for (afm afm2 : hfr2.caq) {
                if (afm2 == null) continue;
                this.cqil.aal(afm2.getType(), afm2.anl());
            }
        }
        this.cqil.cqhy = true;
        this.xqc();
    }

    private void aac(hfq hfq2) {
        if (!this.aco(hfq2) || hfq2.gqd == null) {
            return;
        }
        if (hfq2.goz != 2 && hfq2.goz != 1) {
            return;
        }
        this.cqil.aal(hfq2.gqd.getType(), hfq2.gqd.anl());
        this.xqc();
    }

    private void aac(hfw hfw2) {
        if (hfw2.akmy == 1) {
            nhv.aav(4, cqig, "PSO " + String.valueOf(this.cqik) + " has no attribute " + SFAttributeTypes.adx(hfw2.AttributeType) + "; it keeps its default");
        }
    }

    private void aae(gdw gdw2) {
        if (this.jjd) {
            return;
        }
        if (gdw2.nla == null) {
            nhv.acv(cqig, "PSO " + String.valueOf(this.cqik) + " answered no character object yet; retrying from the tick");
            return;
        }
        this.jjf = gdw2.nla;
        fmb fmb2 = (fmb)this.MessageDelegator.aap(12545, this.GUID, this.jjf);
        fmb2.ahsc = this.GUID;
        fmb2.msu = cqii;
        this.MessageDelegator.abd(fmb2);
        this.jjd = true;
    }

    private void aac(fme fme2) {
        if (fme2.ahsd == null) {
            return;
        }
        this.cqil.fkd(fme2.ahsd.Type);
        this.xqc();
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.acv(cqig, "PSO " + String.valueOf(this.cqik) + " did not receive a message: " + String.valueOf(gxy2));
    }

    private void xqc() {
        rro rro2 = this.cqim;
        if (rro2 != null) {
            rro2.aaa(this);
        }
    }

    @Override
    public void cleanUp() {
        this.cqim = null;
        if (this.MessageDelegator != null) {
            SFMessageBase sFMessageBase;
            if (this.jih != null) {
                sFMessageBase = (hfs)this.MessageDelegator.aap(8194, this.GUID, this.cqik);
                sFMessageBase.jih = this.jih;
                this.MessageDelegator.abd(sFMessageBase);
                this.MessageDelegator.bel(this.jih);
            }
            if (this.jjd && this.jjf != null) {
                sFMessageBase = (fmf)this.MessageDelegator.aap(12547, this.GUID, this.jjf);
                ((fmf)sFMessageBase).ahsc = this.GUID;
                this.MessageDelegator.abd(sFMessageBase);
            }
        }
        this.jih = null;
        this.jjd = false;
        super.cleanUp();
    }

    @Override
    public String toString() {
        return "SFRunePlayerTracker[" + String.valueOf(this.cqik) + " listening=" + this.jjd + " " + String.valueOf(this.cqil) + "]";
    }
}

