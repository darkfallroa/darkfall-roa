// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class crf
extends dxl {
    public crf(gcu gcu2) {
        super(gcu2);
    }

    public final void aiT() {
    }

    @Override
    public final boolean isServerObject() {
        return false;
    }

    @Override
    protected final void e(dsy dsy2) {
        assert (dsy2.getDataType() != 2);
        if (this.isInitialized()) {
            this.b(2, dsy2);
            switch (dsy2.getType()) {
                case 10432: {
                    this.eJB.a((eme)dsy2);
                }
            }
        }
    }

    @Override
    protected final void b(exf exf2, boolean bl2) {
        assert (exf2.getDataType() == 0);
        if (this.isInitialized()) {
            this.b(2, exf2);
            switch (exf2.getType()) {
                case 1280: 
                case 1312: 
                case 1344: 
                case 1408: 
                case 5552: 
                case 10496: 
                case 10928: 
                case 10960: {
                    this.eJB.a(exf2, bl2);
                }
            }
        }
    }

    @Override
    protected final void d(efr efr2, float f2) {
        assert (efr2.getDataType() == 2);
        if (this.isInitialized()) {
            float f3;
            dll dll2;
            this.b(2, efr2);
            if (this.eJB instanceof dll && ((dll)this.eJB).eS() && nc.bn(efr2.getType()) && (dll2 = (dll)this.eJB).getMessageDelegator() != null && Math.abs((f3 = efr2.OX() - f2) * 10.0f) >= 1.0f) {
                DecimalFormat decimalFormat = new DecimalFormat("#.#");
                fsj fsj2 = new fsj(decimalFormat.format(efr2.OX()).replace(',', '.'));
                String string = efr2.getName();
                if (string == null) {
                    string = "Unknown";
                }
                fsj fsj3 = new fsj(string);
                if (f3 > 0.0f) {
                    this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ATTRIBUTE_UP, fsj3, fsj2);
                } else {
                    this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ATTRIBUTE_DOWN, fsj3, fsj2);
                }
            }
            if (nc.bq(efr2.getType())) {
                this.eJB.a(efr2, f2);
                return;
            }
            switch (efr2.getType()) {
                case 352: 
                case 768: 
                case 1504: 
                case 1506: {
                    this.eJB.a(efr2, f2);
                }
            }
        }
    }

    @Override
    protected final void c(biu biu2, int n2) {
        assert (biu2.getDataType() == 3);
        if (this.isInitialized()) {
            this.b(2, biu2);
            switch (biu2.getType()) {
                case 1136: 
                case 1296: 
                case 1424: 
                case 10400: 
                case 10544: 
                case 10560: 
                case 10576: 
                case 10912: {
                    this.eJB.b(biu2, n2);
                }
            }
        }
    }

    private final void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        SFGUID sFGUID = bvd.cXO;
        exv exv2 = this.eJB.getMessageDelegator();
        heu heu2 = (heu)exv2.a(2305, this.eJB.getGUID(), sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        exv2.w(heu2);
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23560: {
                this.b((gqo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void b(gqo gqo2) {
        kur kur2 = (kur)this.eJB.getMessageDelegator().a(23561, this.eJB.getGUID(), gqo2.cC());
        kur2.kLg = this.eJA == null || this.eJA.isEmpty() ? new lof[0] : this.eJA.toArray(new lof[this.eJA.size()]);
        this.eJB.getMessageDelegator().d(kur2);
    }

    public final void a(fpy fpy2) {
        assert (fpy2 != null);
        assert (fpy2.tj > 0);
        assert (fpy2.aGI > 0);
        if ((fpy2.aGI & 1) > 0) {
            this.b(fpy2);
        }
        if ((fpy2.aGI & 2) > 0 && !this.jr(fpy2.tj)) {
            this.b(fpy2);
        }
        if ((fpy2.aGI & 8) > 0) {
            this.d(fpy2);
        }
        if ((fpy2.aGI & 4) > 0) {
            this.c(fpy2);
        }
    }

    public final void a(hzs hzs2) {
        assert (hzs2 != null);
        assert (hzs2.tj > 0);
        assert (hzs2.aGI > 0);
        if ((hzs2.aGI & 1) > 0) {
            if ((hzs2.aGI & 4) > 0) {
                return;
            }
            this.a(hzs2.iHn);
        }
        if ((hzs2.aGI & 8) > 0) {
            dkh.c(5, "SFAttributeManagerClient", "handleModifierInfoPropertyUpdate() Update of modifierinfo objects not implemented.");
            assert (false);
        }
        if ((hzs2.aGI & 4) > 0) {
            this.b(hzs2.iHn);
        }
    }

    private void a(lof lof2) {
        assert (lof2 != null);
        if (this.eJA == null) {
            this.eJA = kvs.Il(2);
        } else if (this.eJA.contains(lof2)) {
            dkh.c(5, "SFAttributeManagerClient", "addModifierInfo() ModifierInfo already exists: " + lof2);
            return;
        }
        this.eJA.add(lof2);
        if (this.isInitialized()) {
            this.eJB.d(lof2);
        }
    }

    private void b(fpy fpy2) {
        switch (fpy2.ftF) {
            case 6: {
                exf exf2 = new exf();
                exf2.setType(fpy2.tj);
                exf2.hL(((hgw)fpy2).dYy);
                this.d(exf2);
                break;
            }
            case 15: {
                fyr fyr2 = (fyr)fpy2;
                bee bee2 = new bee();
                bee2.setType(fpy2.tj);
                bee2.hg(fyr2.EnchantmentType);
                bee2.cc(fyr2.Q);
                bee2.j(fyr2.IngredientResourceTypes);
                this.d(bee2);
                break;
            }
            case 17: {
                jph jph2 = (jph)fpy2;
                efr efr2 = new efr();
                efr2.setType(fpy2.tj);
                efr2.qi(jph2.fiI);
                efr2.cL(jph2.ake);
                this.d(efr2);
                break;
            }
            case 19: {
                jeh jeh2 = new jeh();
                jeh2.setType(fpy2.tj);
                jeh2.kF(((lzp)fpy2).jxj);
                this.d(jeh2);
                break;
            }
            case 22: {
                zj zj2 = (zj)fpy2;
                biu biu2 = new biu();
                biu2.setType(fpy2.tj);
                biu2.hT(zj2.Value);
                this.d(biu2);
                break;
            }
            case 29: {
                bkh bkh2 = new bkh();
                bkh2.setType(1488);
                this.d(bkh2);
                break;
            }
            case 35: {
                eme eme2 = new eme();
                eme2.setType(fpy2.tj);
                eme2.ib(((del)fpy2).Value);
                this.d(eme2);
                break;
            }
            case 38: {
                avv avv2 = new avv();
                avv2.setType(fpy2.tj);
                avv2.M(((fpv)fpy2).blw);
                this.d(avv2);
                break;
            }
            default: {
                dkh.c(5, "SFAttributeManagerClient", "createAttribute() Received unhandled propertyupdate: " + fpy2.getClass().getName());
                return;
            }
        }
    }

    private final void c(fpy fpy2) {
        this.removeAttribute(fpy2.tj);
    }

    private void b(lof lof2) {
        assert (lof2 != null);
        if (this.eJA == null || !this.eJA.contains(lof2)) {
            dkh.c(5, "SFAttributeManagerClient", "removeModifierInfo() ModifierInfo was not found: " + lof2);
            return;
        }
        this.eJA.remove(lof2);
        if (this.eJA.isEmpty()) {
            this.eJA = null;
        }
        if (this.isInitialized()) {
            this.eJB.e(lof2);
        }
    }

    private void d(fpy fpy2) {
        dsy dsy2 = this.js(fpy2.tj);
        if (dsy2 == null) {
            dkh.c(5, "SFAttributeManagerClient", "updateAttribute() Could not find attribute '" + nc.bg(fpy2.tj) + "'");
            return;
        }
        switch (fpy2.ftF) {
            case 6: {
                hgw hgw2 = (hgw)fpy2;
                exf exf2 = (exf)dsy2;
                exf2.hL(hgw2.dYy);
                break;
            }
            case 15: {
                fyr fyr2 = (fyr)fpy2;
                bee bee2 = (bee)dsy2;
                bee2.hg(fyr2.EnchantmentType);
                bee2.cc(fyr2.Q);
                bee2.j(fyr2.IngredientResourceTypes);
                break;
            }
            case 17: {
                jph jph2 = (jph)fpy2;
                efr efr2 = (efr)dsy2;
                efr2.qi(jph2.fiI);
                efr2.cL(jph2.ake);
                break;
            }
            case 19: {
                lzp lzp2 = (lzp)fpy2;
                jeh jeh2 = (jeh)dsy2;
                jeh2.kF(lzp2.jxj);
                break;
            }
            case 22: {
                zj zj2 = (zj)fpy2;
                biu biu2 = (biu)dsy2;
                biu2.hT(zj2.Value);
                break;
            }
            case 35: {
                del del2 = (del)fpy2;
                eme eme2 = (eme)dsy2;
                eme2.ib(del2.Value);
                break;
            }
            case 38: {
                fpv fpv2 = (fpv)fpy2;
                avv avv2 = (avv)dsy2;
                avv2.M(fpv2.blw);
                break;
            }
            default: {
                dkh.c(5, "SFAttributeManagerClient", "updateAttribute() Received unhandled propertyupdate: " + fpy2.getClass().getName());
                return;
            }
        }
    }
}

