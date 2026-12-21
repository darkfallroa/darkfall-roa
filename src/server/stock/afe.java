// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.jni.SFJNIUtils;

public class afe
extends alc {
    private final hcz aoM = new kkd(this);
    private SFColorRGBA aoN = new SFColorRGBA(SFColorRGBA.BRIGHT_WHITE);
    private final int aoO = 0;
    private final int aoP = 0;
    private final bcs aK;
    private final af aoQ;
    private final List Components = kvs.cgy();
    private final ecv aoR;
    private SFPoint aoS;
    private SFPoint aoT;
    private List aoU = null;
    private String aoV;
    private final boolean aoW;

    public afe(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ecv ecv2, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize);
        this.aK = bcs2;
        this.aoQ = this.aK.bAB.aoQ;
        this.aoR = ecv2;
        this.aoR.ffs.a(true, this.aoM);
        this.aoW = bl2;
        this.vc();
    }

    private void vb() {
        this.vc();
    }

    private void vc() {
        if (this.aoR.ffr == null) {
            return;
        }
        int n2 = 0;
        int n3 = this.aoR.ffr.size();
        int n4 = 0;
        block5: for (n2 = 0; n2 < n3; ++n2) {
            fzv fzv2 = (fzv)this.aoR.ffr.get(n2);
            eqi eqi2 = null;
            if (n4 < this.Components.size()) {
                eqi2 = (eqi)this.Components.get(n4);
            } else assert (n4 == this.Components.size());
            switch (fzv2.hby) {
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    SFVector2 sFVector2;
                    if (fzv2.hO == null) continue block5;
                    if (eqi2 != null && !(eqi2 instanceof att)) {
                        eqi2.remove();
                        this.Components.remove(n4);
                        eqi2 = null;
                    }
                    if (eqi2 == null) {
                        eqi2 = new att((hnf)this.aK, "icon " + n2, fzv2.hbB.getLocation(), fzv2.hbB.getSize(), fzv2.hO);
                        sFVector2 = new SFVector2((float)fzv2.hbB.W / (float)fzv2.hO.ang.W, (float)fzv2.hbB.H / (float)fzv2.hO.ang.H);
                        ((att)eqi2).a(sFVector2);
                        this.Components.add(n4, eqi2);
                        this.c(eqi2);
                    } else {
                        ((att)eqi2).b(fzv2.hO);
                        sFVector2 = new SFVector2((float)fzv2.hbB.W / (float)fzv2.hO.ang.W, (float)fzv2.hbB.H / (float)fzv2.hO.ang.H);
                        ((att)eqi2).a(sFVector2);
                        eqi2.j(fzv2.hbB);
                    }
                    ((ifs)eqi2).b(this.aoN);
                    ++n4;
                    continue block5;
                }
                case deItem: 
                case deSkill: 
                case deUnsafeItem: 
                case deUnsafeSkill: {
                    SFVector2 sFVector2;
                    if (eqi2 != null && !(eqi2 instanceof att)) {
                        eqi2.remove();
                        this.Components.remove(n4);
                        eqi2 = null;
                    }
                    if (eqi2 == null) {
                        eqi2 = new att((hnf)this.aK, "icon " + n2, fzv2.hbB.getLocation(), fzv2.hbB.getSize(), fzv2.hO);
                        sFVector2 = new SFVector2((float)fzv2.hbB.W / (float)fzv2.hO.ang.W, (float)fzv2.hbB.H / (float)fzv2.hO.ang.H);
                        ((att)eqi2).a(sFVector2);
                        this.Components.add(n4, eqi2);
                        this.c(eqi2);
                    } else {
                        eqi2.j(fzv2.hbB);
                        ((att)eqi2).b(fzv2.hO);
                        sFVector2 = new SFVector2((float)fzv2.hbB.W / (float)fzv2.hO.ang.W, (float)fzv2.hbB.H / (float)fzv2.hO.ang.H);
                        ((att)eqi2).a(sFVector2);
                    }
                    if (fzv2.hby == SFChatEntryDisplayElementType.deUnsafeItem || fzv2.hby == SFChatEntryDisplayElementType.deUnsafeSkill) {
                        ((att)eqi2).b(this.aoN.newShiftedBy(new SFColorRGBA(1.0f, 0.5f, 0.5f)));
                    } else {
                        ((ifs)eqi2).b(this.aoN);
                    }
                    ++n4;
                    continue block5;
                }
                case deText: 
                case deTextLink: {
                    if (eqi2 != null && !(eqi2 instanceof ics)) {
                        eqi2.remove();
                        this.Components.remove(n4);
                        eqi2 = null;
                    }
                    if (eqi2 == null) {
                        eqi2 = new ics(this.aK, "text " + n2, fzv2.hbB.getLocation(), fzv2.hbB.getSize(), (evp)new ilv(fzv2.axJ, fzv2.Color, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP), fzv2.getText(), fzv2.hby == SFChatEntryDisplayElementType.deTextLink);
                        this.Components.add(n4, eqi2);
                        this.c(eqi2);
                    } else {
                        eqi2.j(fzv2.hbB);
                        ((ics)eqi2).D(fzv2.getText());
                        ((ics)eqi2).a(new ilv(fzv2.axJ, fzv2.Color, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
                    }
                    ((ifs)eqi2).b(this.aoN);
                    ++n4;
                }
            }
        }
        while (n4 < this.Components.size()) {
            ((eqi)this.Components.get(n4)).remove();
            this.Components.remove(n4);
        }
    }

    public void c(SFColorRGBA sFColorRGBA) {
        this.aoN = sFColorRGBA;
        int n2 = this.yk().size();
        for (int i2 = 0; i2 < n2; ++i2) {
            eqi eqi2 = (eqi)this.yk().get(i2);
            if (!(eqi2 instanceof ifs)) continue;
            ((ifs)eqi2).b(this.aoN);
        }
    }

    @Override
    protected void B() {
        this.aoR.ffs.a(false, this.aoM);
        while (this.yk().size() > 0) {
            eqi eqi2 = (eqi)this.yk().get(0);
            eqi2.remove();
        }
        this.Components.clear();
        super.B();
    }

    @Override
    protected void G() {
        super.G();
        if (this.fvt.btn() || !this.aoW) {
            return;
        }
        this.aoS = this.aFW();
    }

    @Override
    protected void cJ() {
        super.cJ();
        if (!this.aoW) {
            return;
        }
        this.aoS = null;
        this.aoT = null;
        this.vd();
        this.cancelSelection();
    }

    private final void vd() {
        SFJNIUtils.lsb.clipboardWrite(this.aoV);
    }

    @Override
    protected void dj() {
        this.aoS = null;
        this.aoT = null;
        this.cancelSelection();
        super.dj();
    }

    @Override
    protected void cI() {
        super.cI();
        if (!this.aoW) {
            return;
        }
        if (this.aoS == null) {
            return;
        }
        if (this.aoT != null && this.aoT.equals(this.aFW())) {
            return;
        }
        this.aoT = this.aFW();
        SFPoint sFPoint = this.aoS;
        SFPoint sFPoint2 = this.aFW();
        fzv fzv2 = this.aoR.r(sFPoint);
        fzv fzv3 = this.aoR.r(sFPoint2);
        if (fzv2 == null || fzv3 == null) {
            this.cancelSelection();
            return;
        }
        if (fzv2.hbD > fzv3.hbD) {
            fzv fzv4 = fzv2;
            fzv2 = fzv3;
            fzv3 = fzv4;
            sFPoint = sFPoint2;
            sFPoint2 = this.aoS;
        }
        this.a(fzv2, sFPoint, fzv3, sFPoint2);
    }

    @Override
    protected void cL() {
        super.cL();
        if (this.aoW) {
            this.aoS = null;
            this.cancelSelection();
        }
    }

    @Override
    protected void ve() {
        super.ve();
        if (this.aoW) {
            this.aoS = null;
            this.cancelSelection();
        }
    }

    private final void cancelSelection() {
        if (this.aoU != null) {
            for (att att2 : this.aoU) {
                att2.remove();
            }
            this.aoU.clear();
        }
        this.aoV = null;
    }

    private final void a(fzv fzv2, SFPoint sFPoint, fzv fzv3, SFPoint sFPoint2) {
        this.cancelSelection();
        SFRectangle sFRectangle = this.a(fzv2, sFPoint);
        SFRectangle sFRectangle2 = this.a(fzv3, sFPoint2);
        int n2 = this.aoR.a(fzv2);
        int n3 = this.aoR.a(fzv3);
        assert (n2 <= n3);
        if (n2 == n3) {
            int n4 = Math.min(sFRectangle.Y, sFRectangle2.Y);
            int n5 = Math.max(sFRectangle.getY2(), sFRectangle2.getY2());
            int n6 = Math.min(sFRectangle.X, sFRectangle2.X);
            int n7 = Math.max(sFRectangle.getX2(), sFRectangle2.getX2());
            SFRectangle sFRectangle3 = new SFRectangle(n6, n4, n7 - n6, n5 - n4);
            this.c(sFRectangle3);
            this.aoV = this.a(fzv2, sFRectangle3.X - fzv2.hbC.X, sFRectangle3.getX2() - -fzv2.hbC.X);
            return;
        }
        SFRectangle sFRectangle4 = new SFRectangle(sFRectangle);
        sFRectangle4.W = ((fzv)this.aoR.ffr.get((int)n2)).hbC.getX2() - sFRectangle4.X;
        this.aoV = this.a((fzv)this.aoR.ffr.get(n2), sFRectangle4.X, sFRectangle4.getX2());
        for (int i2 = n2 + 1; i2 <= n3; ++i2) {
            SFRectangle sFRectangle5;
            int n8;
            int n9;
            if (i2 == n3) {
                n9 = Math.min(sFRectangle2.X, ((fzv)this.aoR.ffr.get((int)i2)).hbC.X);
                n8 = sFRectangle2.getX2();
                sFRectangle5 = new SFRectangle(n9, sFRectangle2.Y, n8 - n9, sFRectangle2.H);
            } else {
                sFRectangle5 = ((fzv)this.aoR.ffr.get((int)i2)).hbC;
            }
            this.aoV = this.aoV + this.a((fzv)this.aoR.ffr.get(i2), sFRectangle5.X, sFRectangle5.getX2());
            if (sFRectangle5.Y >= sFRectangle4.getY2()) {
                this.c(sFRectangle4);
                sFRectangle4 = new SFRectangle(sFRectangle5);
                continue;
            }
            n9 = sFRectangle5.getX2();
            n8 = Math.min(sFRectangle4.Y, sFRectangle5.Y);
            int n10 = Math.max(sFRectangle4.getY2(), sFRectangle5.getY2());
            sFRectangle4.W = n9 - sFRectangle4.X;
            sFRectangle4.H = n10 - n8;
            sFRectangle4.Y = n8;
        }
        this.c(sFRectangle4);
    }

    private final String a(fzv fzv2, int n2, int n3) {
        int n4;
        SFSize sFSize;
        int n5;
        SFSize sFSize2;
        switch (fzv2.hby) {
            case deItem: 
            case deSkill: 
            case deUnsafeItem: 
            case deUnsafeSkill: {
                return fzv2.aZQ();
            }
            case deAttributeReset: 
            case deColorChange: 
            case deFontItalicsChange: 
            case deFontWeightChange: {
                return "";
            }
        }
        String string = fzv2.getText();
        int n6 = 0;
        for (n5 = fzv2.hbC.X; n5 < n2 && n6 < string.length(); n5 += sFSize2.W, ++n6) {
            sFSize2 = this.aoQ.b(fzv2.axJ, string.charAt(n6));
        }
        for (n4 = n6; n5 < n3 && n4 < string.length(); n5 += sFSize.W, ++n4) {
            sFSize = this.aoQ.b(fzv2.axJ, string.charAt(n4));
        }
        return string.substring(n6, n4);
    }

    private final void c(SFRectangle sFRectangle) {
        att att2 = new att(this.fvt, null, sFRectangle.getLocation(), sFRectangle.getSize(), this.aK.kEe.cId);
        this.c(att2);
        att2.aGg();
        if (this.aoU == null) {
            this.aoU = kvs.cgy();
        }
        this.aoU.add(att2);
    }

    private final SFRectangle a(fzv fzv2, SFPoint sFPoint) {
        switch (fzv2.hby) {
            case deAttributeReset: 
            case deColorChange: 
            case deFontItalicsChange: 
            case deFontWeightChange: 
            case deItem: 
            case deSkill: 
            case deUnsafeItem: 
            case deUnsafeSkill: {
                return new SFRectangle(fzv2.hbB);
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
        String string = fzv2.getText();
        int n2 = fzv2.hbC.X;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            SFSize sFSize = this.aoQ.b(fzv2.axJ, string.charAt(i2));
            if (n2 + sFSize.W > sFPoint.X) {
                return new SFRectangle(n2, fzv2.hbC.Y, sFSize.W, fzv2.hbC.H);
            }
            n2 += sFSize.W;
        }
        return new SFRectangle(fzv2.hbC);
    }

    @Override
    protected void cK() {
        super.cK();
        SFPoint sFPoint = this.aFW();
        fzv fzv2 = this.aoR.r(sFPoint);
        if (fzv2 == null) {
            return;
        }
        if (fzv2.hby == SFChatEntryDisplayElementType.deItem || fzv2.hby == SFChatEntryDisplayElementType.deUnsafeItem) {
            LinkedList<az> linkedList = new LinkedList<az>();
            az az2 = null;
            if (fzv2.hby == SFChatEntryDisplayElementType.deUnsafeItem) {
                az2 = new az(this.aK.kEC, "Second-hand information:");
            }
            if (fzv2.bcs != null) {
                for (String string : fzv2.bcs) {
                    az az3 = az.a(string, this.aK);
                    if (az3 == null) continue;
                    linkedList.add(az3);
                }
            } else {
                this.aK.a(null, fzv2.hbA, linkedList);
            }
            this.aK.a(fzv2.hO, linkedList, az2);
        } else if (fzv2.hby == SFChatEntryDisplayElementType.deSkill || fzv2.hby == SFChatEntryDisplayElementType.deUnsafeSkill) {
            LinkedList<az> linkedList = new LinkedList<az>();
            az az4 = null;
            if (fzv2.hby == SFChatEntryDisplayElementType.deUnsafeSkill) {
                az4 = new az(this.aK.kEC, "Second-hand information:");
            }
            if (fzv2.bcs != null) {
                for (String string : fzv2.bcs) {
                    az az5 = az.a(string, this.aK);
                    if (az5 == null) continue;
                    linkedList.add(az5);
                }
            } else {
                this.aK.a(null, fzv2.hbA, linkedList);
            }
            this.aK.a(fzv2.hO, linkedList, az4);
        }
    }

    static /* synthetic */ void a(afe afe2) {
        afe2.vb();
    }
}

