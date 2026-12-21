// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ioy
extends kay
implements bbb,
ndu {
    private ndk arir = new ioz(this);
    private ndk aris = new ipa(this);
    public static final SFSize arit = new SFSize(32, 32);
    public final SFGuiDarkfall ariu;
    private final boolean ariv;
    private int aqib;
    private kvo aloe;
    private ipb[] ariw;
    private bbc aqac;
    private SFGUID odg;
    private SFGUID arix;
    private Map ariy = ner.rzt();
    private Map ariz = ner.rzt();

    public ioy(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.ariv = bl;
        this.ariu = sFGuiDarkfall;
        this.aqib = sFGuiDarkfall.anvb.mdw().sti();
        this.aloe = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.amtz);
        this.aal(this.aloe);
        this.ariw = new ipb[this.aqib];
        for (int i = 0; i < this.aqib; ++i) {
            int n;
            int n2;
            if (this.ariv) {
                n2 = i * ioy.arit.W;
                n = 0;
            } else {
                n2 = 0;
                n = i * ioy.arit.H;
            }
            ipb ipb2 = new ipb(this.ariu, null, new SFPoint(n2, n), arit, this);
            this.aal(ipb2);
            this.ariw[i] = ipb2;
        }
        this.aqac = new bbc(this);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ariu.anvb.mdw().sqw().aaa(true, this.arir);
        this.aqac.ckr();
        gwg gwg2 = (gwg)this.aqac.getMessageDelegator().aap(11011, this.aqac.getGUID(), net.bowd);
        this.aqac.getMessageDelegator().abc(gwg2);
        this.ariu.axkj.aag(this.aris);
    }

    @Override
    public void cne() {
        super.cne();
        this.ariu.anvb.mdw().sqw().aaa(false, this.arir);
        if (this.aqac != null) {
            if (this.odg != null) {
                geu geu2 = (geu)this.aqac.getMessageDelegator().aap(12290, this.aqac.getGUID(), this.odg);
                geu2.aiph = 1;
                this.aqac.getMessageDelegator().abc(geu2);
                this.odg = null;
            }
            this.aqac.cks();
            this.aqac = null;
        }
    }

    void nfv() {
        int n = this.ariu.anvb.mdw().sti();
        if (n == this.aqib) {
            return;
        }
        ipb[] ipbArray = new ipb[n];
        if (n < this.aqib) {
            int n2;
            for (n2 = 0; n2 < n; ++n2) {
                ipbArray[n2] = this.ariw[n2];
            }
            for (n2 = n; n2 < this.aqib; ++n2) {
                this.ariw[n2].ous();
            }
        } else {
            int n3;
            for (n3 = 0; n3 < this.aqib; ++n3) {
                ipbArray[n3] = this.ariw[n3];
            }
            for (n3 = this.aqib; n3 < n; ++n3) {
                int n4 = this.ariv ? n3 * ioy.arit.W : 0;
                int n5 = this.ariv ? 0 : n3 * ioy.arit.H;
                ipb ipb2 = new ipb(this.ariu, null, new SFPoint(n4, n5), arit, this);
                this.aal(ipb2);
                ipbArray[n3] = ipb2;
            }
        }
        this.ariw = ipbArray;
        this.aqib = n;
        this.nfw();
    }

    void nfw() {
        SFSize sFSize = hvz.aaa(this.ariu, this.ariv);
        this.ovj().aak(sFSize);
        this.ovj().ovj().aaa((SFComponent)this.ovj(), 3000.0f);
        SFSize sFSize2 = this.ariv ? new SFSize(ioy.arit.W * this.aqib, ioy.arit.H) : new SFSize(ioy.arit.W, ioy.arit.H * this.aqib);
        this.aloe.aak(sFSize2);
    }

    private void aaa(gwh gwh2) {
        if (this.aqac == null) {
            return;
        }
        if (gwh2.jto == null || gwh2.jto.aaea == null || gwh2.jto.aaef == null) {
            gwg gwg2 = (gwg)this.aqac.getMessageDelegator().aap(11011, this.aqac.getGUID(), net.bowd);
            this.aqac.getMessageDelegator().abc(gwg2);
            return;
        }
        this.odg = gwh2.jto.aaea;
        this.arix = gwh2.jto.aaef;
        SFMessageBase sFMessageBase = (geo)this.aqac.getMessageDelegator().aap(12289, this.aqac.getGUID(), this.odg);
        sFMessageBase.aiph = 1;
        sFMessageBase.pnz = 1;
        this.aqac.getMessageDelegator().abc(sFMessageBase);
        sFMessageBase = (fvm)this.aqac.getMessageDelegator().aap(7944, this.aqac.getGUID(), this.odg);
        this.aqac.getMessageDelegator().abc(sFMessageBase);
    }

    private void aac(ges ges2) {
        if (this.aqac == null) {
            return;
        }
        if (ges2.pnz == 1 && this.odg != null) {
            fvm fvm2 = (fvm)this.aqac.getMessageDelegator().aap(7944, this.aqac.getGUID(), this.odg);
            this.aqac.getMessageDelegator().abc(fvm2);
        }
    }

    private void aaa(fvn fvn2) {
        if (this.odg != null && fvn2.aej().equals(this.odg)) {
            this.ariz.clear();
            this.ariy.clear();
            for (cfh cfh2 : fvn2.aihl.values()) {
                if (cfh2 == null || !(cfh2 instanceof cfj)) continue;
                cfj cfj2 = (cfj)cfh2;
                int n = cfj2.byd() != 0 ? cfj2.byd() : 1;
                boolean bl = this.arix != null && cfj2.cbp().equals(this.arix);
                Map map2 = bl ? this.ariz : this.ariy;
                Integer n2 = (Integer)map2.get(cfj2.getResourceType());
                n2 = n2 == null ? Integer.valueOf(n) : Integer.valueOf(n2 + n);
                map2.put(cfj2.getResourceType(), n2);
            }
            for (int i = 0; i < this.ariw.length; ++i) {
                this.ariw[i].nfy();
            }
        }
    }

    int czi(int n) {
        Integer n2 = (Integer)this.ariy.get(n);
        if (n2 == null) {
            return 0;
        }
        return n2;
    }

    int czj(int n) {
        Integer n2 = (Integer)this.ariz.get(n);
        if (n2 == null) {
            return 0;
        }
        return n2;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        int n;
        if (sFPersistence.isReading()) {
            for (n = 0; n < this.aqib; ++n) {
                this.ariw[n].aai(sFPersistence.persist("Item" + n, -1));
            }
        }
        if (sFPersistence.isWriting()) {
            for (n = 0; n < this.aqib; ++n) {
                sFPersistence.persist("Item" + n, this.ariw[n].getResourceType());
            }
        }
        return true;
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11012: {
                this.aaa((gwh)sFMessageBase);
                return true;
            }
            case 12291: {
                this.aac((ges)sFMessageBase);
                return true;
            }
            case 7945: {
                this.aaa((fvn)sFMessageBase);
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
}

