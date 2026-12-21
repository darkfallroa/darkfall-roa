// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class cxk
extends cxj
implements cdu {
    private dgr sis = null;
    private boolean sit = false;
    private boolean siu = false;
    private boolean siv = false;
    private boolean siw = false;
    private boolean six = false;
    private cxm siy = null;
    private cxm siz = null;
    private cdx sja = null;
    private boolean sjb = false;
    private boolean sjc = false;
    private boolean sjd = false;

    public cxk() {
        this.setObjectType(108);
    }

    public void aaa(dgr dgr2) {
        this.sis = dgr2;
    }

    public boolean hoi() {
        return this.sit;
    }

    public void apn(boolean bl) {
        this.siu = bl;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hag().fgb().akt(true);
        if (this.siu) {
            assert (this.sis != null);
            this.siy = new cxm(this.sis.getGUID(), this.sis.ilb());
            this.siy.sji = false;
            this.siz = new cxm(this.sis.iky(), this.sis.ilc());
            this.siz.sji = false;
        }
    }

    public void hoj() {
        cef cef2 = (cef)this.hag().fgb();
        if (cef2.fmi().fqx()) {
            return;
        }
        assert (this.sis != null);
        this.sjb = true;
        ceo[] ceoArray = cef2.fqi();
        cdx cdx2 = (cdx)this.sis.iki().gpr().hag().fgb();
        int n = ceoArray.length;
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = ceoArray[i].orf.getGUID();
            SFGUID sFGUID2 = cdx2.ate(sFGUID);
            if (sFGUID2 == null) {
                sFGUID2 = cdx2.fmi().fri().frw().getGUID();
            } else if (!cdx2.arx(sFGUID2)) {
                sFGUID2 = cdx2.fmi().fri().frw().getGUID();
            }
            boolean bl = cdx2.aaa(ceoArray[i], sFGUID2, true);
            if (bl) continue;
        }
    }

    public void hok() {
        this.siv = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 18440: {
                this.aac((hde)sFMessageBase);
                break;
            }
            case 18442: {
                this.aaa((hdf)sFMessageBase);
                break;
            }
            case 18443: {
                this.aaa((hdg)sFMessageBase);
                break;
            }
            case 18444: {
                this.aaa((hcu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void hol() {
        if (!this.siy.sji) {
            return;
        }
        cej[] cejArray = new cej[this.siy.sjj.length];
        int n = cejArray.length;
        for (int i = 0; i < n; ++i) {
            cejArray[i] = this.siy.sjj[i].frr();
        }
        SFGUID sFGUID = this.siz.sjg;
        hde hde2 = (hde)this.MessageDelegator.aap(18440, sFGUID, this.GUID);
        hde2.sji = true;
        hde2.sjj = new cej[0];
        hde2.sjk = cejArray;
        this.receiveMessage(hde2);
    }

    @Override
    public void setScheduledForRemoval() {
        this.hoj();
        super.setScheduledForRemoval();
    }

    private void hom() {
        assert (this.sit);
        assert (this.siu);
        assert (this.siw);
        if (this.sis != null && !this.siv) {
            this.sis.ceg();
        }
        this.MessageDelegator.aoi(this.GUID);
    }

    private SFGUID asw(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n = -1;
        int n2 = sFGUID.getObjectSpaceGUID();
        n = n2 < 50000 || n2 >= 0x100000 ? net.dwi(n2) : net.dwk(n2);
        return net.acu(sFGUID, n);
    }

    private boolean aaa(cej[] cejArray, cej[] cejArray2) {
        if (cejArray.length != cejArray2.length) {
            return false;
        }
        int n = cejArray.length;
        for (int i = 0; i < n; ++i) {
            if (cejArray[i].equals(cejArray2[i])) continue;
            return false;
        }
        return true;
    }

    private boolean hon() {
        assert (this.siy.sjj != null);
        assert (this.siy.sjk != null);
        assert (this.siz.sjj != null);
        assert (this.siz.sjk != null);
        if (!this.aaa(this.siy.sjj, this.siz.sjk)) {
            return false;
        }
        return this.aaa(this.siy.sjk, this.siz.sjj);
    }

    private int aab(ceo[] ceoArray) {
        int n = 0;
        int n2 = ceoArray.length;
        for (int i = 0; i < n2; ++i) {
            n += ceoArray[i].fld();
        }
        return n;
    }

    private void aaa(hde hde2) {
        if (this.siv) {
            return;
        }
        if (this.siw) {
            return;
        }
        this.siy.sji = hde2.sji;
        if (this.siy.sji) {
            this.siy.sjj = hde2.sjj;
            this.siy.sjk = hde2.sjk;
            if (this.sis.ila()) {
                SFGUID sFGUID = net.aal(net.bpdb, this.siy.sjh, this.siy.sjg.getObjectSpaceGUID());
                this.ayc(sFGUID);
                this.siy.sji = false;
                this.abb(this.siy.sjg, this.siy.sji);
                this.aba(this.siz.sjg, this.siy.sji);
            } else if (this.siz.sji) {
                if (this.hon()) {
                    this.hoo();
                } else {
                    this.hop();
                }
            } else {
                this.aba(this.siz.sjg, this.siy.sji);
            }
        } else {
            this.siy.hos();
            this.aba(this.siz.sjg, this.siy.sji);
        }
    }

    private void aaa(fwl fwl2) {
        assert (this.siu);
        assert (fwl2.rjq == 1);
        if (this.six) {
            this.six = false;
            this.sjc = false;
            if (this.siv) {
                this.hom();
            } else {
                this.hop();
            }
            return;
        }
        assert (this.sit);
        assert (this.siw);
        if (SFDarkfallConfig.sah()) {
            this.siy.sjn = true;
            this.siz.sjn = true;
            this.hom();
            return;
        }
        if (fwl2.aej().equals(this.siy.sjm)) {
            assert (!this.siz.sjn);
            this.siz.sjn = true;
            if (this.siy.sjn) {
                this.hom();
            }
        } else if (fwl2.aej().equals(this.siz.sjm)) {
            assert (!this.siy.sjn);
            this.siy.sjn = true;
            if (this.siz.sjn) {
                this.hom();
            }
        }
    }

    private void aab(hde hde2) {
        if (this.siv) {
            return;
        }
        if (this.siw) {
            return;
        }
        this.siz.sji = hde2.sji;
        if (this.siz.sji) {
            this.siz.sjj = hde2.sjj;
            this.siz.sjk = hde2.sjk;
            if (this.sis.ila()) {
                SFGUID sFGUID = net.aal(net.bpdb, this.siz.sjh, this.siz.sjg.getObjectSpaceGUID());
                this.ayc(sFGUID);
                this.siz.sji = false;
                this.abb(this.siz.sjg, this.siz.sji);
                this.aba(this.siy.sjg, this.siz.sji);
            } else if (this.siy.sji) {
                if (this.hon()) {
                    this.hoo();
                } else {
                    this.hop();
                }
            } else {
                this.aba(this.siy.sjg, this.siz.sji);
            }
        } else {
            this.siz.hos();
            this.aba(this.siy.sjg, this.siz.sji);
        }
    }

    private void aaa(hcu hcu2) {
        assert (this.siu);
        if (this.siw) {
            return;
        }
        this.hor();
    }

    private void aac(hde hde2) {
        assert (this.siu);
        assert (this.siy != null);
        assert (this.siz != null);
        if (this.siw) {
            return;
        }
        if (hde2.sji) {
            int n;
            if (hde2.sjj == null) {
                return;
            }
            if (hde2.sjk == null) {
                return;
            }
            cej[] cejArray = hde2.sjj;
            int n2 = cejArray.length;
            for (n = 0; n < n2; ++n) {
                cejArray[n].GUID = net.abd(0, cejArray[n].GUID);
            }
            cejArray = hde2.sjk;
            n2 = cejArray.length;
            for (n = 0; n < n2; ++n) {
                cejArray[n].GUID = net.abd(0, cejArray[n].GUID);
            }
            Arrays.sort(hde2.sjj);
            Arrays.sort(hde2.sjk);
        }
        if (hde2.aej().equals(this.siy.sjg)) {
            this.aaa(hde2);
        } else if (hde2.aej().equals(this.siz.sjg)) {
            this.aab(hde2);
        } else {
            return;
        }
    }

    private void aaa(hdf hdf2) {
        Object[] objectArray;
        assert (!this.sit);
        assert (!this.siu);
        assert (!this.siw);
        cdx cdx2 = (cdx)this.sis.iki().gpr().hag().fgb();
        cef cef2 = (cef)this.hag().fgb();
        boolean bl = true;
        if (hdf2.oba == null) {
            bl = false;
        } else if (cef2.fmj().fol()) {
            bl = false;
        } else {
            objectArray = cef2.fmi().fqw();
            Arrays.sort(objectArray);
            if (!this.aaa((cej[])objectArray, hdf2.oba)) {
                bl = false;
            } else if (!cef2.fmj().ala(true)) {
                bl = false;
            }
        }
        objectArray = null;
        if (bl) {
            objectArray = cef2.fqi();
            int n = this.aab((ceo[])objectArray);
            if (n != hdf2.oba.length) {
                bl = false;
            }
            int n2 = objectArray.length;
            for (int i = 0; i < n2; ++i) {
                cdx2.ate(((ceo)objectArray[i]).orf.getGUID());
            }
        }
        cef2.fmj().fom();
        hdg hdg2 = (hdg)this.MessageDelegator.aap(18443, this.GUID, hdf2.aej());
        hdg2.akia = bl;
        hdg2.nvw = cdx2.getGUID();
        hdg2.akib = cef2.getGUID();
        hdg2.yzv = objectArray;
        this.MessageDelegator.abd(hdg2);
    }

    private void aaa(hdg hdg2) {
        Object object;
        int n;
        assert (this.sit);
        assert (this.siu);
        assert (this.siw);
        assert (this.sja != null);
        if (hdg2.akia) {
            if (hdg2.nvw == null) {
                return;
            }
            if (hdg2.akib == null) {
                return;
            }
            if (hdg2.yzv == null) {
                return;
            }
        } else {
            this.sit = false;
            this.sja = null;
            this.hag().fgb().fmj().fom();
            this.hop();
            return;
        }
        if (this.six) {
            this.aaa(hdg2.akib, hdg2.yzv);
            this.sit = false;
            this.sja = null;
            this.hag().fgb().fmj().fom();
            return;
        }
        this.siy.sjm = this.sja.getGUID();
        this.siz.sjm = hdg2.nvw;
        this.sjd = true;
        if (this.siy.sjj.length > 0) {
            int n2;
            ceo[] ceoArray = ((cef)this.hag().fgb()).fqi();
            n = this.aab(ceoArray);
            if (n != this.siy.sjj.length) {
                return;
            }
            object = (cdx)this.sis.iki().gpr().hag().fgb();
            int n3 = ceoArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                ((cec)object).ate(ceoArray[n2].orf.getGUID());
            }
            this.aaa(this.siz.sjm, ceoArray);
            n2 = this.siy.sjm.getObjectSpaceGUID();
            n3 = this.siz.sjm.getObjectSpaceGUID();
            String string = this.aad(ceoArray);
            this.aac(n2, n3, string);
        } else {
            this.siy.sjn = true;
        }
        if (hdg2.yzv.length > 0) {
            this.aaa(this.siy.sjm, hdg2.yzv);
            int n4 = this.siz.sjm.getObjectSpaceGUID();
            n = this.siy.sjm.getObjectSpaceGUID();
            object = this.aad(hdg2.yzv);
            this.aac(n4, n, (String)object);
        } else {
            this.siz.sjn = true;
        }
    }

    private void aac(int n, int n2, String string) {
        String string2 = "INSERT INTO trade_log(SenderCharacterID, ReceiverCharacterID, Items) values(" + n + ", " + n2 + ", " + ebq.aoj(string) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(861337);
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private String aad(ceo[] ceoArray) {
        StringBuilder stringBuilder = new StringBuilder();
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (ceo ceo2 : ceoArray) {
            cdi cdi2 = (cdi)ceo2.orf;
            if (cdi2.fnx()) {
                stringBuilder.append(cdi2.getResourceName() + "|" + cdi2.fnv() + ":" + cdi2.byd() + ",");
                if (!(ceo2 instanceof ccp)) continue;
                stringBuilder.append(this.aad(((ccp)ceo2).ogr));
                continue;
            }
            if (hashMap.containsKey(cdi2.getResourceName())) {
                hashMap.put(cdi2.getResourceName(), (Integer)hashMap.get(cdi2.getResourceName()) + cdi2.byd());
                continue;
            }
            hashMap.put(cdi2.getResourceName(), cdi2.byd());
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            stringBuilder.append((String)entry.getKey() + ":" + String.valueOf(entry.getValue()) + ",");
        }
        return stringBuilder.toString();
    }

    private void hoo() {
        assert (!this.siw);
        assert (this.siy.sjj != null);
        assert (this.siz.sjj != null);
        assert (this.sja == null);
        Object[] objectArray = this.hag().fgb().fmi().fqw();
        Arrays.sort(objectArray);
        if (!this.aaa((cej[])objectArray, this.siy.sjj)) {
            this.hop();
            return;
        }
        if (!this.hag().fgb().fmj().ala(true)) {
            this.hop();
            return;
        }
        this.sit = true;
        this.siw = true;
        this.siz.sjl = this.sis.ikt();
        this.sja = (cdx)this.sis.iki().gpr().hag().fgb();
        this.sjc = true;
        hdf hdf2 = (hdf)this.MessageDelegator.aap(18442, this.GUID, this.siz.sjl);
        hdf2.acom = true;
        hdf2.oba = this.siz.sjj;
        this.MessageDelegator.abd(hdf2);
    }

    private void hop() {
        assert (this.siu);
        assert (this.siy != null);
        assert (this.siz != null);
        this.siw = false;
        this.siy.hos();
        this.siz.hos();
        this.aaz(this.siy.sjg, false);
        this.aaz(this.siz.sjg, false);
    }

    private void ayc(SFGUID sFGUID) {
        assert (sFGUID != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_DISTANCE_TOO_FAR);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(SFGUID sFGUID, ceo[] ceoArray) {
        assert (sFGUID != null);
        assert (ceoArray != null);
        fwg fwg2 = (fwg)this.MessageDelegator.aap(7974, this.GUID, sFGUID);
        fwg2.gpb = sFGUID;
        fwg2.yzv = ceoArray;
        this.MessageDelegator.abd(fwg2);
    }

    private void hoq() {
        assert (!this.siu);
        assert (this.sis != null);
        SFGUID sFGUID = this.sis.ikt();
        hcu hcu2 = (hcu)this.MessageDelegator.aap(18444, this.GUID, sFGUID);
        this.MessageDelegator.abd(hcu2);
    }

    private void aaz(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        hct hct2 = (hct)this.MessageDelegator.aap(18441, this.GUID, sFGUID);
        hct2.afnn = 1;
        hct2.sji = bl;
        this.MessageDelegator.abd(hct2);
    }

    private void aba(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        hct hct2 = (hct)this.MessageDelegator.aap(18441, this.GUID, sFGUID);
        hct2.afnn = 2;
        hct2.sji = bl;
        this.MessageDelegator.abd(hct2);
    }

    private void abb(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        hct hct2 = (hct)this.MessageDelegator.aap(18441, this.GUID, sFGUID);
        hct2.afnn = 3;
        hct2.sji = bl;
        this.MessageDelegator.abd(hct2);
    }

    @Override
    public final void aaf(cej cej2) {
        this.hor();
    }

    @Override
    public final void aaa(cej cej2, int n) {
        this.hor();
    }

    @Override
    public final void aab(cej cej2, int n) {
        this.hor();
    }

    @Override
    public final void aag(cej cej2) {
        if (this.sjb) {
            return;
        }
        cdx cdx2 = (cdx)this.sis.iki().gpr().hag().fgb();
        cdx2.ate(cej2.GUID);
        this.hor();
    }

    private void hor() {
        if (this.siu) {
            if (this.sjd) {
                return;
            }
            if (this.siw) {
                this.six = true;
                this.sjc = true;
                return;
            }
            if (this.sjc) {
                return;
            }
            this.hop();
        } else {
            this.hoq();
        }
    }
}

