// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class cff
extends cfd {
    private aiq aop;
    private Map osp = new HashMap();

    public cff(cdb cdb2) {
        super(cdb2);
    }

    public void aaa(aiq aiq2) {
        this.aop = aiq2;
    }

    public void aaa(BigDecimal bigDecimal, aiq aiq2) {
        super.aae(bigDecimal);
        this.aop = aiq2;
    }

    public boolean aac(ngg ngg2) {
        BigDecimal bigDecimal = (BigDecimal)this.osp.remove(ngg2.sfk());
        if (bigDecimal != null) {
            this.oso = this.oso.add(bigDecimal);
            return this.aah(bigDecimal);
        }
        nhv.aav(5, "SFWalletManagerServer", "spendingLockedGold() FAILED with lockID= " + ngg2.sfk());
        return false;
    }

    public boolean bda(int n) {
        return this.aah(new BigDecimal(n));
    }

    public boolean ama(String string) {
        BigDecimal bigDecimal = this.alz(string);
        if (bigDecimal == null) {
            nhv.aav(5, "SFWalletManagerServer", "spendMoney(String) invalid string");
            return false;
        }
        return this.aah(bigDecimal);
    }

    public boolean aah(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() < 0) {
            nhv.aav(5, "SFWalletManagerServer", "spendMoney(BigDecimal) rejected negative/null amount " + String.valueOf(bigDecimal));
            return false;
        }
        if (this.oso.compareTo(bigDecimal) >= 0) {
            this.aag(this.oso.subtract(bigDecimal));
            return true;
        }
        return false;
    }

    public boolean aan(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() < 0) {
            return false;
        }
        if (this.aaf(bigDecimal)) {
            return true;
        }
        int n = this.aaq(bigDecimal);
        return n > 0 && this.osn instanceof cdx && ((cdx)this.osn).wwc() >= n;
    }

    public boolean ckr(String string) {
        BigDecimal bigDecimal = this.alz(string);
        if (bigDecimal == null) {
            nhv.aav(5, "SFWalletManagerServer", "spendMoneyWalletFirst(String) invalid string");
            return false;
        }
        return this.aao(bigDecimal);
    }

    public boolean eyv(int n) {
        return this.aao(new BigDecimal(n));
    }

    public boolean aao(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() < 0) {
            return this.aah(bigDecimal);
        }
        if (this.aah(bigDecimal)) {
            return true;
        }
        this.aap(bigDecimal);
        return this.aah(bigDecimal);
    }

    private void aap(BigDecimal bigDecimal) {
        int n;
        if (bigDecimal == null) {
            return;
        }
        int n2 = this.aaq(bigDecimal);
        if (n2 > 0 && this.osn instanceof cdx && (n = ((cdx)this.osn).eyp(n2)) > 0) {
            this.aag(this.oso.add(new BigDecimal(n)));
            if (n < n2) {
                nhv.aav(5, "SFWalletManagerServer", "convertBackpackGoldIfCovered() only removed " + n + " of " + n2 + " backpack gold; the removed gold was deposited into the wallet.");
            }
        }
    }

    public void eyw(int n) {
        if (n > 0) {
            this.aap(new BigDecimal(n));
        }
    }

    @Override
    protected boolean eyu(int n) {
        return this.aan(new BigDecimal(n));
    }

    private int aaq(BigDecimal bigDecimal) {
        BigDecimal bigDecimal2 = bigDecimal.setScale(0, RoundingMode.CEILING);
        if (bigDecimal2.compareTo(new BigDecimal(Integer.MAX_VALUE)) > 0) {
            return 0;
        }
        return bigDecimal2.intValue();
    }

    ngg bdb(int n) {
        BigDecimal bigDecimal = new BigDecimal(n);
        return this.aai(bigDecimal);
    }

    private ngg aai(BigDecimal bigDecimal) {
        if (!this.aaf(bigDecimal)) {
            this.aap(bigDecimal);
        }
        ngg ngg2 = null;
        if (this.aaf(bigDecimal)) {
            ngg2 = this.fts();
        }
        if (ngg2 != null) {
            this.oso = this.oso.subtract(bigDecimal);
            this.osp.put(ngg2.sfk(), bigDecimal);
        }
        return ngg2;
    }

    private ngg fts() {
        cev cev2 = new cev(this.osn.getGUID());
        return cev2.osf;
    }

    boolean aad(ngg ngg2) {
        BigDecimal bigDecimal = (BigDecimal)this.osp.remove(ngg2.sfk());
        if (bigDecimal != null) {
            this.aag(this.oso.add(bigDecimal));
            return true;
        }
        return false;
    }

    void bdc(int n) {
        this.amb(Integer.toString(n));
    }

    private void amb(String string) {
        BigDecimal bigDecimal = this.alz(string);
        if (bigDecimal == null) {
            return;
        }
        this.aaj(bigDecimal);
    }

    public void aaj(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() < 0) {
            nhv.aav(5, "SFWalletManagerServer", "addToGlobalCurrency() rejected negative/null amount " + String.valueOf(bigDecimal));
            return;
        }
        this.aag(this.oso.add(bigDecimal));
        if (this.aop != null) {
            this.aop.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_WALLET_ADD, new nly(SFMarketConstants.aab(bigDecimal)));
        }
    }

    public void aar(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() <= 0 || this.aop == null || this.aop.axi() == null) {
            this.aaj(bigDecimal);
            return;
        }
        BigDecimal bigDecimal2 = bigDecimal.setScale(0, RoundingMode.FLOOR);
        if (bigDecimal2.signum() <= 0 || bigDecimal2.compareTo(new BigDecimal(Integer.MAX_VALUE)) > 0) {
            this.aaj(bigDecimal);
            return;
        }
        fww fww2 = (fww)this.aop.getMessageDelegator().aap(7955, this.aop.getGUID(), this.aop.getGUID());
        fww2.ResourceTypes = new int[]{SFResourceConstants.ukv};
        fww2.ahtg = new int[]{bigDecimal2.intValue()};
        fww2.aikp = false;
        fww2.aiko = null;
        this.aop.aaa(fww2);
        BigDecimal bigDecimal3 = bigDecimal.subtract(bigDecimal2);
        if (bigDecimal3.signum() > 0) {
            this.aag(this.oso.add(bigDecimal3));
        }
    }

    @Override
    protected void aag(BigDecimal bigDecimal) {
        super.aag(bigDecimal);
        if (this.aop != null && this.aop.axp() != null) {
            this.aop.axp().aaa(4096, this.oso.toString());
        }
    }

    public String ftq() {
        return this.oso.toString();
    }

    public BigDecimal ftr() {
        return this.oso;
    }
}

