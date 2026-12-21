// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class cih
extends cgf
implements cgj {
    private static final int phe = 800;
    private static final int phf = 12;
    private static final int phg = 1;
    private static final boolean phh = false;
    private static final String phi = "Times New Roman";
    public static final String phj = "%TIMER%";
    private static final SFColorRGBA phk = SFColorRGBA.BRIGHT_WHITE;
    private static final SFColorRGBA phl = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private double[] phm = null;
    private String[] phn = null;
    private SFSpecialEffect2DTextAtom[] pho = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.pho != null) {
            int n = 0;
            while (n < this.pho.length) {
                if (this.phm == null) {
                    this.bdx(0);
                    break;
                }
                this.pho[n].setText(this.aaa(this.phm[n], this.phn[n]));
                this.pho[n].setColor(this.aea(this.phm[n]));
                int n2 = n++;
                this.phm[n2] = this.phm[n2] - sFGameTime.FrameTime;
            }
        }
    }

    public void aaa(double[] dArray, String[] stringArray) {
        this.phm = dArray == null ? new double[]{} : dArray;
        String[] stringArray2 = this.phn = stringArray == null ? new String[]{} : stringArray;
        assert (this.phm.length == this.phn.length);
        this.bdx(this.phm.length);
    }

    private String aaa(double d, String string) {
        String string2 = SFGameTime.getFormattedDateStringFromSeconds(d);
        return string.replace(phj, string2);
    }

    private SFColorRGBA aea(double d) {
        double d2 = d / 60.0;
        boolean bl = false;
        if (d2 >= 60.0 && (int)d2 % 60 == 0) {
            bl = true;
        } else if (d2 >= 30.0 && (int)d2 % 30 == 0) {
            bl = true;
        } else {
            switch ((int)Math.round(d2)) {
                case 1: 
                case 5: 
                case 10: 
                case 15: {
                    bl = Math.round(d) % 60L == 0L && d >= 59.5;
                    break;
                }
                case 0: {
                    boolean bl2 = bl = d <= 10.5;
                }
            }
        }
        if (bl) {
            double d3 = d - (double)Math.round(d);
            d3 = Math.abs(d3);
            d3 = Math.cos(d3 * Math.PI);
            return SFColorRGBA.newLerp(phk, phl, (float)d3);
        }
        return SFColorRGBA.BRIGHT_WHITE;
    }

    private void bdx(int n) {
        int n2;
        SFSpecialEffect2DTextAtom[] sFSpecialEffect2DTextAtomArray;
        if (this.pho != null && this.pho.length > n) {
            sFSpecialEffect2DTextAtomArray = new SFSpecialEffect2DTextAtom[n];
            for (n2 = 0; n2 < this.pho.length; ++n2) {
                if (n2 < n) {
                    sFSpecialEffect2DTextAtomArray[n2] = this.pho[n2];
                    continue;
                }
                this.aaa(this.pho[n2]);
            }
            this.pho = sFSpecialEffect2DTextAtomArray;
        }
        if (this.pho == null) {
            this.pho = new SFSpecialEffect2DTextAtom[0];
        }
        if (this.pho.length < n) {
            sFSpecialEffect2DTextAtomArray = new SFSpecialEffect2DTextAtom[n];
            for (n2 = 0; n2 < n; ++n2) {
                sFSpecialEffect2DTextAtomArray[n2] = n2 < this.pho.length ? this.pho[n2] : this.bdy(n2);
            }
            this.pho = sFSpecialEffect2DTextAtomArray;
        }
    }

    private SFSpecialEffect2DTextAtom bdy(int n) {
        SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        sFSpecialEffect2DTextAtom.setFontWeight(800);
        sFSpecialEffect2DTextAtom.setFontSize(12);
        sFSpecialEffect2DTextAtom.setFontPitch(1);
        sFSpecialEffect2DTextAtom.setTheFont(phi);
        sFSpecialEffect2DTextAtom.setItalic(false);
        sFSpecialEffect2DTextAtom.setZPos(2.0f);
        sFSpecialEffect2DTextAtom.setDisplayMethod(32);
        sFSpecialEffect2DTextAtom.setUsePostClippingRectangle(false);
        double d = this.MessageDelegator.fcs().TotalTime;
        sFSpecialEffect2DTextAtom.setText(" ");
        sFSpecialEffect2DTextAtom.setColor(SFColorRGBA.BRIGHT_WHITE);
        sFSpecialEffect2DTextAtom.setPosition(new SFVector2(0.0f, 18.0f * (float)n));
        sFSpecialEffect2DTextAtom.setRectStop(new SFVector2(SFDarkfallConfig.bpja, SFDarkfallConfig.bpjb));
        sFSpecialEffect2DTextAtom.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(sFSpecialEffect2DTextAtom);
        return sFSpecialEffect2DTextAtom;
    }

    private void aaa(SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom) {
        this.MessageDelegator.aoi(sFSpecialEffect2DTextAtom.getGUID());
        this.MessageDelegator.bel(sFSpecialEffect2DTextAtom.getGUID());
    }
}

