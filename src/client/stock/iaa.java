// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iaa
extends isn {
    private static final kuw apic = new kuw(nfb.bqlc);
    private int apid = 0;
    private boolean apie = false;
    private double apif;
    private final ndk apig = new iab(this);
    kdw anwf;
    private final ndk apih = new iac(this);
    private int apii = 1;

    public iaa(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
    }

    @Override
    public void lyq() {
        if (this.arvg.ovz() && !this.apie) {
            ++this.apid;
            if (this.apid >= 5) {
                this.czn(1);
                LinkedList<kdu> linkedList = new LinkedList<kdu>();
                linkedList.add(new kdu(this.amkp.axba, Integer.toString(10 - this.apid)));
                this.amkp.aaa(null, linkedList);
            }
            if (this.apid >= 10) {
                this.bbr(true);
                this.apid = 0;
            }
        } else {
            super.lyq();
        }
    }

    void mub() {
        this.apif -= (double)this.apii++;
        if (this.apif < 0.0) {
            this.apif = 0.0;
        }
        this.arvh.bdx(SFMarketConstants.aab(new BigDecimal(Double.toString(this.apif))));
        if (this.apif <= 0.0) {
            this.bbr(false);
            this.apii = 1;
            this.anwf = this.amkp.aaa("Welcome to Rise of Agon!", null, new kuw[]{apic}, null, apic, apic, this.apih);
        }
    }

    private void bbr(boolean bl) {
        BigDecimal bigDecimal;
        this.apie = bl;
        try {
            bigDecimal = new BigDecimal(this.amkp.mfz().aofz.obh());
        }
        catch (NumberFormatException numberFormatException) {
            bigDecimal = new BigDecimal("0");
        }
        this.apif = bigDecimal.doubleValue();
        this.amkp.axkj.rym().aaa(bl, this.apig);
    }
}

