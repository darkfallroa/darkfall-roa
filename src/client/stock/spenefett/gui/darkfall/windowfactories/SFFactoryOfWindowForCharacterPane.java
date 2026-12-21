// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.windowfactories;

import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.windowfactories.SFFactoryOfWindowForCharacterPane$Kind;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFFactoryOfWindowForCharacterPane
extends hpd {
    private final SFGuiDarkfall avtv;
    private final SFFactoryOfWindowForCharacterPane$Kind avtw;
    private final nlg avtx;
    private final ndk avty = new jsj(this);

    public SFFactoryOfWindowForCharacterPane(SFGuiDarkfall sFGuiDarkfall, SFFactoryOfWindowForCharacterPane$Kind sFFactoryOfWindowForCharacterPane$Kind, String string, lml lml2, nlg nlg2) {
        super(sFGuiDarkfall, null, string, 278, lml2);
        this.avtv = sFGuiDarkfall;
        this.avtw = sFFactoryOfWindowForCharacterPane$Kind;
        this.avtx = nlg2;
    }

    @Override
    public hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(this.avtx), new kec(this.avty), new hvd(true), new hva(this.cxe(256)));
        SFSize sFSize = switch (this.avtw.ordinal()) {
            case 3 -> new SFSize(300, 240);
            case 2 -> new SFSize(320, 240);
            default -> new SFSize(540, 660);
        };
        SFComponent sFComponent = this.aaj(sFSize);
        hus2.aak(sFSize);
        SFSize sFSize2 = hus2.ovl().aav(hus2.pcy());
        SFSize sFSize3 = sFSize.aau(sFSize2);
        hus2.aak(sFSize3);
        hus2.aaz(sFComponent);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize3);
        hus2.abk(sFPoint);
        return hus2;
    }

    private SFComponent aaj(SFSize sFSize) {
        switch (this.avtw.ordinal()) {
            case 0: {
                this.avtv.mfz().aofz.dcd(esz.afzp);
                return new iwr(this.avtv, null, sFSize, this.avtv.mfz().aofz.aumu);
            }
            case 1: {
                return new lbi(this.avtv, null, SFPoint.ZERO, sFSize);
            }
            case 2: {
                return new klh(this.avtv, null, SFPoint.ZERO);
            }
        }
        return new lbf(this.avtv, null, SFPoint.ZERO, sFSize);
    }
}

