// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ikv
extends laz
implements bbb,
isz,
itq {
    private final SFGUID aqry;
    private final boolean aqrz;
    private bbc aqac;
    private final SFGuiDarkfall aqsa;
    private ist aqsb;
    private itk aqsc;
    private lfp aqsd;
    private lfp aqse;
    private lfp aqsf;
    private SFComponentText aqsg;
    private cdw aqsh;
    private due ocu;
    private nkq aqsi;
    private Map aqsj;
    private Map aqsk;
    private Map aqsl = ner.rzt();
    private Map aqsm = ner.rzt();
    private ndk aqsn = new ikw(this);
    private ndk aqso = new ikx(this);
    private ndk aqsp = new iky(this);
    private ndk aqsq = new ikz(this);
    public static final int aqsr = 40;
    public static final int aqss = 10;

    public ikv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.aqsa = sFGuiDarkfall;
        this.aqry = sFGUID;
        this.aqrz = bl;
        this.aqac = new bbc(this);
        SFRectangle sFRectangle = this.nbs();
        this.aqsb = new ist(this.aqsa, sFRectangle.getLocation(), sFRectangle.getSize(), this.aqrz, this);
        this.aal(this.aqsb);
        sFRectangle = this.nbt();
        this.aqsc = new itk(this.aqsa, sFRectangle.getLocation(), sFRectangle.getSize(), this.aqrz, this);
        this.aal(this.aqsc);
        if (!this.aqrz) {
            this.aqsd = new lfp((kbr)this.aqsa, "Button Buy", SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Click, this.aqsa.awyx, "Buy");
            this.aal(this.aqsd);
            this.aqse = new lfp((kbr)this.aqsa, "Button Cancel", SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Click, this.aqsa.awyx, "Buy from bank");
            this.aal(this.aqse);
            this.aqsd.pti().aaa(true, this.aqsn);
            this.aqse.pti().aaa(true, this.aqso);
        } else {
            this.aqsf = new lfp((kbr)this.aqsa, "Button Withdraw Gold", SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Click, this.aqsa.awyx, "Withdraw gold");
            this.aal(this.aqsf);
            this.aqsf.pti().aaa(true, this.aqsp);
        }
        this.aqsg = new SFComponentText(sFGuiDarkfall, "Summary", SFPoint.ZERO, SFSize.btwg, this.aqsa.awus, "");
        this.aal(this.aqsg);
        this.nbx();
        if (this.aqrz) {
            this.aqsi = new nkq(this.aqsa.axkk, true);
            this.aqsi.slb().aaa(true, this.aqsq);
            this.aqsi.aiw(0.5);
            this.aqsj = ner.rzk();
            this.aqsk = ner.rzk();
        }
    }

    private SFRectangle nbs() {
        SFSize sFSize = ist.arxa.btxx;
        return new SFRectangle(0, 0, sFSize.W + this.aqsa.awzw.bbnh.btyc.W, sFSize.H);
    }

    private SFRectangle nbt() {
        SFSize sFSize = itk.arzq.btxx;
        SFRectangle sFRectangle = this.nbs();
        return new SFRectangle(0, sFRectangle.getY2(), sFRectangle.W, sFSize.H);
    }

    private SFRectangle nbu() {
        SFRectangle sFRectangle = this.nbt();
        return new SFRectangle(0, sFRectangle.getY2(), sFRectangle.W, this.ovu() - sFRectangle.getY2());
    }

    private SFRectangle nbv() {
        SFRectangle sFRectangle = this.nbu();
        int n = 5;
        int n2 = 120;
        int n3 = sFRectangle.H - 2 * n;
        int n4 = this.ovt() - n2 - 5;
        return new SFRectangle(n4, sFRectangle.Y + n, n2, n3);
    }

    private SFRectangle nbw() {
        SFRectangle sFRectangle = this.nbv();
        int n = sFRectangle.Y;
        int n2 = 100;
        int n3 = sFRectangle.H;
        int n4 = sFRectangle.X - n2 - 5;
        return new SFRectangle(n4, n, n2, n3);
    }

    private void nbx() {
        this.aqsb.aai(this.nbs());
        this.aqsc.aai(this.nbt());
        if (this.aqse != null) {
            this.aqse.aai(this.nbv());
        }
        if (this.aqsd != null) {
            this.aqsd.aai(this.nbw());
        }
        if (this.aqsf != null) {
            this.aqsf.aai(this.nbv());
        }
        if (this.aqrz) {
            SFRectangle sFRectangle = this.nbu();
            SFRectangle sFRectangle2 = this.nbv();
            sFRectangle.W = sFRectangle2.X - sFRectangle.X;
            this.aqsg.aaj(sFRectangle.X + 5, sFRectangle.Y + 2, sFRectangle.W - 10, sFRectangle.H - 4);
        } else {
            SFRectangle sFRectangle = this.nbu();
            SFRectangle sFRectangle3 = this.nbw();
            sFRectangle.W = sFRectangle3.X - sFRectangle.X;
            this.aqsg.aaj(sFRectangle.X + 5, sFRectangle.Y + 2, sFRectangle.W - 10, sFRectangle.H - 4);
        }
    }

    @Override
    public boolean cww(int n) {
        SFRectangle sFRectangle;
        if (super.cww(n)) {
            return true;
        }
        SFPoint sFPoint = this.axfv.pah();
        SFRectangle sFRectangle2 = this.aqsb.aah(new SFRectangle(SFPoint.ZERO, this.aqsb.ovl()));
        if (sFRectangle2.contains(sFPoint)) {
            this.aqsb.cww(n);
            return true;
        }
        if (this.aqsc != null && (sFRectangle = this.aqsc.aah(new SFRectangle(SFPoint.ZERO, this.aqsc.ovl()))).contains(sFPoint)) {
            this.aqsc.cww(n);
            return true;
        }
        return false;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.nbx();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aqac.ckr();
        ftr ftr2 = (fua)this.aqac.getMessageDelegator().aap(11798, this.aqac.getGUID(), this.aqry);
        ftr2.ahhx = true;
        this.aqac.getMessageDelegator().abd(ftr2);
        ftr2 = (fty)this.aqac.getMessageDelegator().aap(11796, this.aqac.getGUID(), this.aqry);
        ((fty)ftr2).aifl = 5;
        if (this.aqrz) {
            ((fty)ftr2).aifl |= 0xA;
        }
        this.aqac.getMessageDelegator().abd(ftr2);
    }

    @Override
    public void cne() {
        if (this.aqrz) {
            this.aqsi.slc();
            this.aqsi.slb().aaa(false, this.aqsq);
            this.aqsi = null;
            this.ncd();
        }
        if (this.aqsd != null) {
            this.aqsd.pti().aaa(false, this.aqsn);
        }
        if (this.aqse != null) {
            this.aqse.pti().aaa(false, this.aqso);
        }
        fua fua2 = (fua)this.aqac.getMessageDelegator().aap(11798, this.aqac.getGUID(), this.aqry);
        fua2.ahhx = false;
        this.aqac.getMessageDelegator().abd(fua2);
        this.aqac.cks();
        super.cne();
    }

    private ceh bkd(SFGUID sFGUID) {
        ceh ceh2;
        if (sFGUID == null) {
            return null;
        }
        if (this.aqsh != null && (ceh2 = this.aqsh.ary(sFGUID)) != null) {
            return ceh2;
        }
        return null;
    }

    private void nby() {
        if (this.aqrz) {
            if (this.aqsf == null) {
                return;
            }
            this.aqsf.bga(this.ocu.joi() == 0);
        } else {
            if (this.aqsd == null && this.aqse == null) {
                return;
            }
            boolean bl = false;
            for (int i = 0; i < 20; ++i) {
                if (!this.aqsc.czv(i)) continue;
                bl = true;
            }
            this.aqsd.bga(!bl);
            this.aqse.bga(!bl);
        }
    }

    private long abo(long l) {
        long l2 = l / 10L;
        if (l % 10L != 0L) {
            ++l2;
        }
        return l2;
    }

    private void nbz() {
        if (this.aqrz) {
            Object object;
            long l = 0L;
            long l2 = 0L;
            for (int i = 0; i < 10; ++i) {
                for (int j = 0; j < 20; ++j) {
                    duf duf2 = this.ocu.aab(new dug(i, j));
                    if (duf2 == null) continue;
                    int n = Math.max(0, duf2.jol());
                    if (duf2.fnz()) {
                        l += (long)duf2.byd();
                        l2 += (long)(n * duf2.byd());
                        continue;
                    }
                    ++l;
                    l2 += (long)n;
                }
            }
            if (l == 0L) {
                object = "No items for sale.";
            } else {
                object = "Items for sale: " + l + "\n";
                object = "Total price: " + this.abo(l2);
            }
            if (this.ocu.joi() > 0) {
                object = (String)object + "\nThere's " + this.ocu.joi() + " gold for you to withdraw";
            }
            this.aqsg.bdx((String)object);
        } else {
            Object object;
            int n = this.aqsb.nlf();
            long l = 0L;
            long l3 = 0L;
            if (n >= 0) {
                for (int i = 0; i < 20; ++i) {
                    duf duf3;
                    if (!this.aqsc.czv(i) || (duf3 = this.ocu.aab(new dug(n, i))) == null) continue;
                    l += (long)this.aqsc.czw(i);
                    l3 += (long)(this.aqsc.czw(i) * duf3.jol());
                }
            }
            if (l == 0L) {
                object = "No items selected";
            } else {
                long l4 = this.abo(l3);
                long l5 = dui.abc(l4);
                object = "Items selected: " + l + "\n";
                object = (String)object + "Total price: " + l4 + "\n";
                object = (String)object + "Buy from bank price: " + (l4 + l5);
            }
            this.aqsg.bdx((String)object);
        }
    }

    private void bbz(boolean bl) {
        int n = this.aqsb.nlf();
        int n2 = 0;
        if (n >= 0) {
            for (int i = 0; i < 20; ++i) {
                if (!this.aqsc.czv(i) || this.aqsc.czw(i) <= 0) continue;
                ++n2;
            }
        }
        if (n2 == 0) {
            this.nby();
            this.nbz();
            return;
        }
        ftt ftt2 = (ftt)this.aqac.getMessageDelegator().aap(11799, this.aqac.getGUID(), this.aqry);
        ftt2.aifd = bl;
        ftt2.aife = new dug[n2];
        ftt2.aiff = new int[n2];
        ftt2.ahtg = new int[n2];
        ftt2.ResourceTypes = new int[n2];
        int n3 = 0;
        for (int i = 0; i < 20; ++i) {
            if (!this.aqsc.czv(i) || this.aqsc.czw(i) <= 0) continue;
            dug dug2 = new dug(n, i);
            duf duf2 = this.ocu.aab(dug2);
            if (duf2 == null) {
                this.nby();
                this.nbz();
                return;
            }
            ftt2.aife[n3] = dug2;
            ftt2.aiff[n3] = duf2.jol();
            ftt2.ahtg[n3] = this.aqsc.czw(i);
            ftt2.ResourceTypes[n3] = duf2.getResourceType();
            ++n3;
        }
        if (n3 != n2) {
            return;
        }
        this.aqac.getMessageDelegator().abc(ftt2);
    }

    void nca() {
        this.bbz(false);
    }

    void ncb() {
        this.bbz(true);
    }

    void ncc() {
        fuf fuf2 = (fuf)this.aqac.getMessageDelegator().aap(11801, this.aqac.getGUID(), this.aqry);
        this.aqac.getMessageDelegator().abd(fuf2);
    }

    private void aat(int n, String string) {
        if (!this.aqrz) {
            assert (false);
            return;
        }
        this.aqsj.put(n, string);
    }

    private void aac(dug dug2, int n) {
        if (!this.aqrz) {
            assert (false);
            return;
        }
        this.aqsk.put(dug2, n);
    }

    private void ncd() {
        Integer n;
        fud fud2;
        if (!this.aqrz) {
            assert (false);
            return;
        }
        if (!this.aqsk.isEmpty()) {
            for (Comparable comparable : this.aqsk.keySet()) {
                fud2 = (fud)this.aqac.getMessageDelegator().aap(11792, this.aqac.getGUID(), this.aqry);
                fud2.afnn = 5;
                fud2.zhg = comparable;
                fud2.aifw = (Integer)this.aqsk.get(comparable);
                this.aqac.getMessageDelegator().abd(fud2);
                n = (Integer)this.aqsl.get(comparable);
                if (n == null) {
                    n = 0;
                }
                this.aqsl.put(comparable, n + 1);
            }
            this.aqsk.clear();
        }
        if (!this.aqsj.isEmpty()) {
            for (Comparable comparable : this.aqsj.keySet()) {
                fud2 = (fud)this.aqac.getMessageDelegator().aap(11792, this.aqac.getGUID(), this.aqry);
                fud2.afnn = 1;
                fud2.aift = (Integer)comparable;
                fud2.aifu = (String)this.aqsj.get(comparable);
                this.aqac.getMessageDelegator().abd(fud2);
                n = (Integer)this.aqsm.get(fud2.aift);
                if (n == null) {
                    n = 0;
                }
                this.aqsm.put(fud2.aift, n + 1);
            }
            this.aqsj.clear();
        }
    }

    void nce() {
        this.ncd();
    }

    private void ncf() {
        this.aqsc.czr(0);
        this.aqsb.czr(10);
        for (int i = 0; i < 10; ++i) {
            this.aqsb.aaw(i, this.ocu.cdv(i));
            this.aqsb.abc(i, this.aqrz || this.ocu.cdu(i));
        }
        this.ncg();
    }

    private void ncg() {
        int n = this.aqsb.nlf();
        this.aqsc.czp(0);
        if (n < 0) {
            this.aqsc.czr(0);
        } else {
            this.aqsc.czr(20);
            for (int i = 0; i < 20; ++i) {
                duf duf2 = this.ocu.aab(new dug(n, i));
                if (duf2 == null) {
                    this.aqsc.czu(i);
                } else {
                    this.aqsc.aah(duf2);
                }
                this.aqsc.abd(i, false);
            }
        }
        this.nby();
        this.nbx();
        this.nbz();
    }

    private void aau(int n, String string) {
        this.ocu.aaq(n, string);
        if (!this.aqsm.containsKey(n)) {
            this.aqsb.aaw(n, string);
        }
    }

    private void aat(String string, int n) {
        this.ocu.aao(string, n);
    }

    private void aaa(dug dug2, int n, afm[] afmArray, int n2, int n3) {
        this.aaf(dug2);
        duf duf2 = new duf(n, afmArray, n2, dug2, n3);
        this.ocu.aad(duf2);
        this.aqsc.aah(duf2);
        this.nbz();
    }

    private void aaf(dug dug2) {
        this.ocu.aac(dug2);
        if (this.aqrz) {
            this.aqsl.remove(dug2);
            this.aqsk.remove(dug2);
        }
        if (dug2.zhi == this.aqsb.nlf()) {
            this.aqsc.czu(dug2.zhj);
        }
        this.nbz();
    }

    private void aab(dug dug2, int n, int n2) {
        this.ocu.aaa(dug2, n, n2);
        if (dug2.zhi == this.aqsb.nlf()) {
            this.aqsc.ags(dug2.zhj, n);
        }
        if (!this.aqsl.containsKey(dug2)) {
            this.aqsc.agr(dug2.zhj, n2);
        }
        this.nbz();
    }

    private void aaa(ftz ftz2) {
        this.ocu = new due();
        this.ocu.aab(ftz2);
        SFObject sFObject = this.aqac.getMessageDelegator().kbw().kbs().aad(ftz2.nvw);
        if (sFObject != null && sFObject instanceof cdw) {
            this.aqsh = (cdw)sFObject;
        }
        this.ncf();
    }

    private void aaa(fuc fuc2) {
        switch (fuc2.afnn) {
            case 1: {
                this.aau(fuc2.aift, fuc2.aifu);
                break;
            }
            case 2: {
                this.aat(fuc2.ResourceName, fuc2.aifv);
                break;
            }
            case 3: {
                this.aaa(fuc2.zhg, fuc2.ResourceType, fuc2.caq, fuc2.gjm, fuc2.aifw);
                break;
            }
            case 4: {
                this.aaf(fuc2.zhg);
                break;
            }
            case 5: {
                this.aab(fuc2.zhg, fuc2.gjm, fuc2.aifw);
            }
        }
    }

    private void aaa(fug fug2) {
        if (fug2.lej() == SFOwnedVendorError.OK) {
            this.ocu.cdw(0);
            this.nby();
            this.nbz();
        }
    }

    private void aaa(fue fue2) {
        if (fue2.afnn == 1) {
            Integer n = (Integer)this.aqsm.get(fue2.aift);
            if (n == null) {
                nhv.aav(5, "SFComponentInteractionOwnedVendor", "handleInteractionOwnedVendorUpdateResponseMessage(): Unexpected response for category " + fue2.aift);
                return;
            }
            if (n > 1) {
                this.aqsm.put(fue2.aift, n - 1);
                return;
            }
            this.aqsm.remove(fue2.aift);
            if (!this.ocu.cdv(fue2.aift).equals(fue2.aifu)) {
                nhv.aav(5, "SFComponentInteractionOwnedVendor", "handleInteractionOwnedVendorUpdateResponseMessage(): OVI CatName=" + this.ocu.cdv(fue2.aift) + " Message.CatName=" + fue2.aifu);
            }
            this.aqsb.aaw(fue2.aift, this.ocu.cdv(fue2.aift));
        } else if (fue2.afnn != 2 && fue2.afnn != 3 && fue2.afnn != 4 && fue2.afnn == 5) {
            Integer n = (Integer)this.aqsl.get(fue2.zhg);
            if (n == null) {
                nhv.aav(5, "SFComponentInteractionOwnedVendor", "handleInteractionOwnedVendorUpdateResponseMessage(): Unexpected response for location " + String.valueOf(fue2.zhg));
                return;
            }
            if (n > 1) {
                this.aqsl.put(fue2.zhg, n - 1);
                return;
            }
            this.aqsl.remove(fue2.zhg);
        }
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11797: {
                this.aaa((ftz)sFMessageBase);
                return true;
            }
            case 11794: {
                this.aaa((fuc)sFMessageBase);
                return true;
            }
            case 11793: {
                this.aaa((fue)sFMessageBase);
                return true;
            }
            case 11802: {
                this.aaa((fug)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }

    @Override
    public void aav(int n, String string) {
        if (string.equals(this.ocu.cdv(n))) {
            return;
        }
        this.aat(n, string);
    }

    @Override
    public void cyx(int n) {
        this.ncg();
    }

    @Override
    public void aaa(duf duf2, int n) {
        this.nbz();
        this.nby();
    }

    @Override
    public void aaa(duf duf2, boolean bl) {
        this.nbz();
        this.nby();
    }

    @Override
    public void aab(duf duf2, int n) {
        fud fud2 = (fud)this.aqac.getMessageDelegator().aap(11792, this.aqac.getGUID(), this.aqry);
        fud2.afnn = 2;
        fud2.ResourceName = duf2.getResourceName();
        fud2.aifv = n;
        this.aqac.getMessageDelegator().abd(fud2);
        this.aat(duf2.getResourceName(), n);
    }

    @Override
    public void aae(duf duf2) {
        fud fud2 = (fud)this.aqac.getMessageDelegator().aap(11792, this.aqac.getGUID(), this.aqry);
        fud2.afnn = 4;
        fud2.zhg = duf2.jok();
        this.aqac.getMessageDelegator().abd(fud2);
    }

    @Override
    public void abb(int n, SFGUID sFGUID) {
        fud fud2 = (fud)this.aqac.getMessageDelegator().aap(11792, this.aqac.getGUID(), this.aqry);
        fud2.afnn = 3;
        fud2.zhg = new dug(this.aqsb.nlf(), n);
        fud2.ili = sFGUID;
        ceh ceh2 = this.bkd(sFGUID);
        if (ceh2 != null && ceh2 instanceof cdi) {
            String string = ((cdi)ceh2).getResourceName();
            fud2.aifw = this.ocu.arw(string);
        } else {
            fud2.aifw = 0;
        }
        this.aqac.getMessageDelegator().abd(fud2);
    }

    @Override
    public void aac(duf duf2, int n) {
        this.aac(duf2.jok(), n);
    }

    @Override
    public void aaf(duf duf2) {
    }
}

