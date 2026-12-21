// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.jni.SFJNIUtils;

public class icc
extends kay {
    private final ndk apnq = new icd(this);
    private SFColorRGBA apnr = new SFColorRGBA(SFColorRGBA.BRIGHT_WHITE);
    private final int apns = 0;
    private final int apnt = 0;
    private final SFGuiDarkfall apnu;
    private final hjw apnv;
    private final List apnw = ner.rzj();
    private final hkc apnx;
    private SFPoint apny;
    private SFPoint apnz;
    private List apoa = null;
    private String apob;
    private final boolean apoc;

    public icc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hkc hkc2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.apnu = sFGuiDarkfall;
        this.apnv = this.apnu.anur.anyk;
        this.apnx = hkc2;
        this.apnx.almd.aaa(true, this.apnq);
        this.apoc = bl;
        this.mvw();
    }

    void mvv() {
        this.mvw();
    }

    private void mvw() {
        if (this.apnx.almc == null) {
            return;
        }
        int n = 0;
        int n2 = this.apnx.almc.size();
        int n3 = 0;
        block5: for (n = 0; n < n2; ++n) {
            hkb hkb2 = (hkb)this.apnx.almc.get(n);
            SFComponent sFComponent = null;
            if (n3 < this.apnw.size()) {
                sFComponent = (SFComponent)this.apnw.get(n3);
            } else assert (n3 == this.apnw.size());
            switch (hkb2.alkr) {
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    SFVector2 sFVector2;
                    if (hkb2.alku == null) continue block5;
                    if (sFComponent != null && !(sFComponent instanceof kvo)) {
                        sFComponent.ous();
                        this.apnw.remove(n3);
                        sFComponent = null;
                    }
                    if (sFComponent == null) {
                        sFComponent = new kvo((kbr)this.apnu, "icon " + n, hkb2.alkw.getLocation(), hkb2.alkw.getSize(), hkb2.alku);
                        sFVector2 = new SFVector2((float)hkb2.alkw.W / (float)hkb2.alku.btxx.W, (float)hkb2.alkw.H / (float)hkb2.alku.btxx.H);
                        ((kvo)sFComponent).aal(sFVector2);
                        this.apnw.add(n3, sFComponent);
                        this.aal(sFComponent);
                    } else {
                        ((kvo)sFComponent).aag(hkb2.alku);
                        sFVector2 = new SFVector2((float)hkb2.alkw.W / (float)hkb2.alku.btxx.W, (float)hkb2.alkw.H / (float)hkb2.alku.btxx.H);
                        ((kvo)sFComponent).aal(sFVector2);
                        sFComponent.aai(hkb2.alkw);
                    }
                    ((kuo)sFComponent).abw(this.apnr);
                    ++n3;
                    continue block5;
                }
                case deEmote: 
                case deItem: 
                case deSkill: 
                case deUnsafeItem: 
                case deUnsafeSkill: {
                    SFVector2 sFVector2;
                    if (sFComponent != null && !(sFComponent instanceof kvo)) {
                        sFComponent.ous();
                        this.apnw.remove(n3);
                        sFComponent = null;
                    }
                    if (sFComponent == null) {
                        sFComponent = new kvo((kbr)this.apnu, "icon " + n, hkb2.alkw.getLocation(), hkb2.alkw.getSize(), hkb2.alku);
                        sFVector2 = new SFVector2((float)hkb2.alkw.W / (float)hkb2.alku.btxx.W, (float)hkb2.alkw.H / (float)hkb2.alku.btxx.H);
                        ((kvo)sFComponent).aal(sFVector2);
                        this.apnw.add(n3, sFComponent);
                        this.aal(sFComponent);
                    } else {
                        sFComponent.aai(hkb2.alkw);
                        ((kvo)sFComponent).aag(hkb2.alku);
                        sFVector2 = new SFVector2((float)hkb2.alkw.W / (float)hkb2.alku.btxx.W, (float)hkb2.alkw.H / (float)hkb2.alku.btxx.H);
                        ((kvo)sFComponent).aal(sFVector2);
                    }
                    if (hkb2.alkr == SFChatEntryDisplayElementType.deUnsafeItem || hkb2.alkr == SFChatEntryDisplayElementType.deUnsafeSkill) {
                        ((kvo)sFComponent).abw(this.apnr.newShiftedBy(new SFColorRGBA(1.0f, 0.5f, 0.5f)));
                    } else {
                        ((kuo)sFComponent).abw(this.apnr);
                    }
                    ++n3;
                    continue block5;
                }
                case deText: 
                case deTextLink: {
                    if (sFComponent != null && !(sFComponent instanceof icg)) {
                        sFComponent.ous();
                        this.apnw.remove(n3);
                        sFComponent = null;
                    }
                    if (sFComponent == null) {
                        sFComponent = new icg(this.apnu, "text " + n, hkb2.alkw.getLocation(), hkb2.alkw.getSize(), (kwy)new kxa(hkb2.alky, hkb2.alkz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP), hkb2.getText(), hkb2.alkr == SFChatEntryDisplayElementType.deTextLink);
                        this.apnw.add(n3, sFComponent);
                        this.aal(sFComponent);
                    } else {
                        sFComponent.aai(hkb2.alkw);
                        ((icg)sFComponent).bdx(hkb2.getText());
                        ((icg)sFComponent).aab(new kxa(hkb2.alky, hkb2.alkz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
                    }
                    ((kuo)sFComponent).abw(this.apnr);
                    ++n3;
                }
            }
        }
        while (n3 < this.apnw.size()) {
            ((SFComponent)this.apnw.get(n3)).ous();
            this.apnw.remove(n3);
        }
    }

    public void abd(SFColorRGBA sFColorRGBA) {
        this.apnr = sFColorRGBA;
        int n = this.oxp().size();
        for (int i = 0; i < n; ++i) {
            SFComponent sFComponent = (SFComponent)this.oxp().get(i);
            if (!(sFComponent instanceof kuo)) continue;
            ((kuo)sFComponent).abw(this.apnr);
        }
    }

    @Override
    public void cne() {
        this.apnx.almd.aaa(false, this.apnq);
        while (this.oxp().size() > 0) {
            SFComponent sFComponent = (SFComponent)this.oxp().get(0);
            sFComponent.ous();
        }
        this.apnw.clear();
        super.cne();
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.axfv.paf() || !this.apoc) {
            return;
        }
        this.apny = this.ovk();
    }

    @Override
    public void lxz() {
        super.lxz();
        if (!this.apoc) {
            return;
        }
        this.apny = null;
        this.apnz = null;
        this.mvx();
        this.mvy();
    }

    private final void mvx() {
        SFJNIUtils.bvkt.clipboardWrite(this.apob);
    }

    @Override
    public void muh() {
        this.apny = null;
        this.apnz = null;
        this.mvy();
        super.muh();
    }

    @Override
    public void lxy() {
        super.lxy();
        if (!this.apoc) {
            return;
        }
        if (this.apny == null) {
            return;
        }
        if (this.apnz != null && this.apnz.equals(this.ovk())) {
            return;
        }
        this.apnz = this.ovk();
        SFPoint sFPoint = this.apny;
        SFPoint sFPoint2 = this.ovk();
        hkb hkb2 = this.apnx.aag(sFPoint);
        hkb hkb3 = this.apnx.aag(sFPoint2);
        if (hkb2 == null || hkb3 == null) {
            this.mvy();
            return;
        }
        if (hkb2.alla > hkb3.alla) {
            hkb hkb4 = hkb2;
            hkb2 = hkb3;
            hkb3 = hkb4;
            sFPoint = sFPoint2;
            sFPoint2 = this.apny;
        }
        this.aaa(hkb2, sFPoint, hkb3, sFPoint2);
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.apoc) {
            this.apny = null;
            this.mvy();
        }
    }

    @Override
    public void mpr() {
        super.mpr();
        if (this.apoc) {
            this.apny = null;
            this.mvy();
        }
    }

    private final void mvy() {
        if (this.apoa != null) {
            for (kvo kvo2 : this.apoa) {
                kvo2.ous();
            }
            this.apoa.clear();
        }
        this.apob = null;
    }

    private final void aaa(hkb hkb2, SFPoint sFPoint, hkb hkb3, SFPoint sFPoint2) {
        this.mvy();
        SFRectangle sFRectangle = this.aaa(hkb2, sFPoint);
        SFRectangle sFRectangle2 = this.aaa(hkb3, sFPoint2);
        int n = this.apnx.aaa(hkb2);
        int n2 = this.apnx.aaa(hkb3);
        assert (n <= n2);
        if (n == n2) {
            int n3 = Math.min(sFRectangle.Y, sFRectangle2.Y);
            int n4 = Math.max(sFRectangle.getY2(), sFRectangle2.getY2());
            int n5 = Math.min(sFRectangle.X, sFRectangle2.X);
            int n6 = Math.max(sFRectangle.getX2(), sFRectangle2.getX2());
            SFRectangle sFRectangle3 = new SFRectangle(n5, n3, n6 - n5, n4 - n3);
            this.aac(sFRectangle3);
            this.apob = this.aaa(hkb2, sFRectangle3.X - hkb2.alkx.X, sFRectangle3.getX2() - -hkb2.alkx.X);
            return;
        }
        SFRectangle sFRectangle4 = new SFRectangle(sFRectangle);
        sFRectangle4.W = ((hkb)this.apnx.almc.get((int)n)).alkx.getX2() - sFRectangle4.X;
        this.apob = this.aaa((hkb)this.apnx.almc.get(n), sFRectangle4.X, sFRectangle4.getX2());
        for (int i = n + 1; i <= n2; ++i) {
            SFRectangle sFRectangle5;
            int n7;
            int n8;
            if (i == n2) {
                n8 = Math.min(sFRectangle2.X, ((hkb)this.apnx.almc.get((int)i)).alkx.X);
                n7 = sFRectangle2.getX2();
                sFRectangle5 = new SFRectangle(n8, sFRectangle2.Y, n7 - n8, sFRectangle2.H);
            } else {
                sFRectangle5 = ((hkb)this.apnx.almc.get((int)i)).alkx;
            }
            this.apob = this.apob + this.aaa((hkb)this.apnx.almc.get(i), sFRectangle5.X, sFRectangle5.getX2());
            if (sFRectangle5.Y >= sFRectangle4.getY2()) {
                this.aac(sFRectangle4);
                sFRectangle4 = new SFRectangle(sFRectangle5);
                continue;
            }
            n8 = sFRectangle5.getX2();
            n7 = Math.min(sFRectangle4.Y, sFRectangle5.Y);
            int n9 = Math.max(sFRectangle4.getY2(), sFRectangle5.getY2());
            sFRectangle4.W = n8 - sFRectangle4.X;
            sFRectangle4.H = n9 - n7;
            sFRectangle4.Y = n7;
        }
        this.aac(sFRectangle4);
    }

    private final String aaa(hkb hkb2, int n, int n2) {
        int n3;
        float f;
        float f2;
        float f3;
        switch (hkb2.alkr) {
            case deEmote: 
            case deItem: 
            case deSkill: 
            case deUnsafeItem: 
            case deUnsafeSkill: {
                return hkb2.lzq();
            }
            case deAttributeReset: 
            case deColorChange: 
            case deFontItalicsChange: 
            case deFontWeightChange: {
                return "";
            }
        }
        String string = hkb2.getText();
        int n4 = 0;
        for (f2 = (float)hkb2.alkx.X; f2 < (float)n && n4 < string.length(); f2 += f3, ++n4) {
            f3 = this.apnv.aab(hkb2.alky, string.charAt(n4));
        }
        for (n3 = n4; f2 < (float)n2 && n3 < string.length(); f2 += f, ++n3) {
            f = this.apnv.aab(hkb2.alky, string.charAt(n3));
        }
        return string.substring(n4, n3);
    }

    private final void aac(SFRectangle sFRectangle) {
        kvo kvo2 = new kvo(this.axfv, null, sFRectangle.getLocation(), sFRectangle.getSize(), this.apnu.awzd.apnk);
        this.aal(kvo2);
        kvo2.ovy();
        if (this.apoa == null) {
            this.apoa = ner.rzj();
        }
        this.apoa.add(kvo2);
    }

    private final SFRectangle aaa(hkb hkb2, SFPoint sFPoint) {
        switch (hkb2.alkr) {
            case deAttributeReset: 
            case deColorChange: 
            case deFontItalicsChange: 
            case deFontWeightChange: 
            case deEmote: 
            case deItem: 
            case deSkill: 
            case deUnsafeItem: 
            case deUnsafeSkill: {
                return new SFRectangle(hkb2.alkw);
            }
            case deText: 
            case deTextLink: {
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        String string = hkb2.getText();
        float f = hkb2.alkx.X;
        for (int i = 0; i < string.length(); ++i) {
            float f2 = this.apnv.aab(hkb2.alky, string.charAt(i));
            if (f + f2 > (float)sFPoint.X) {
                return new SFRectangle((int)f, hkb2.alkx.Y, (int)f2, hkb2.alkx.H);
            }
            f += f2;
        }
        return new SFRectangle(hkb2.alkx);
    }

    @Override
    public void lzu() {
        super.lzu();
        SFPoint sFPoint = this.ovk();
        hkb hkb2 = this.apnx.aag(sFPoint);
        if (hkb2 == null) {
            return;
        }
        if (hkb2.alkr == SFChatEntryDisplayElementType.deItem || hkb2.alkr == SFChatEntryDisplayElementType.deUnsafeItem) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            kdu kdu2 = null;
            if (hkb2.alkr == SFChatEntryDisplayElementType.deUnsafeItem) {
                kdu2 = new kdu(this.apnu.axbn, "Second-hand information:");
            }
            if (hkb2.allb != null) {
                for (String string : hkb2.allb) {
                    kdu kdu3 = kdu.aaa(string, this.apnu);
                    if (kdu3 == null) continue;
                    linkedList.add(kdu3);
                }
            } else {
                this.apnu.aaa(null, hkb2.alkv, linkedList);
            }
            this.apnu.aaa(hkb2.alku, linkedList, kdu2);
        } else if (hkb2.alkr == SFChatEntryDisplayElementType.deSkill || hkb2.alkr == SFChatEntryDisplayElementType.deUnsafeSkill) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            kdu kdu4 = null;
            if (hkb2.alkr == SFChatEntryDisplayElementType.deUnsafeSkill) {
                kdu4 = new kdu(this.apnu.axbn, "Second-hand information:");
            }
            if (hkb2.allb != null) {
                for (String string : hkb2.allb) {
                    kdu kdu5 = kdu.aaa(string, this.apnu);
                    if (kdu5 == null) continue;
                    linkedList.add(kdu5);
                }
            } else {
                this.apnu.aaa(null, hkb2.alkv, linkedList);
            }
            this.apnu.aaa(hkb2.alku, linkedList, kdu4);
        }
    }
}

