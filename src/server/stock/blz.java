// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentListOfStringContained$TypeOfSelection;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class blz
extends lei {
    public blz(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, fvi fvi2, dfv[] dfvArray, int[] nArray, gyr gyr2, SFComponentListOfStringContained$TypeOfSelection typeOfSelection) {
        this(hnf2, string, sFPoint, sFSize, fvi2, dfvArray, nArray, gyr2, blz.a(typeOfSelection, gyr2.a(SFDimension.VERTICAL)));
    }

    private blz(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, fvi fvi2, dfv[] dfvArray, int[] nArray, gyr gyr2, kfp kfp2) {
        super(hnf2, string, sFPoint, sFSize, fvi2, dfvArray, nArray, gyr2, kfp2);
    }

    @Override
    protected void A() {
        super.A();
        this.k(true);
    }

    @Override
    protected void B() {
        this.k(false);
        super.B();
    }

    private static kfp a(SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection, fxg fxg2) {
        switch (sFComponentListOfStringContained$TypeOfSelection) {
            case None: {
                return new bpc(fxg2);
            }
            case Single: {
                return new eni(fxg2);
            }
            case Range: {
                return new efl(fxg2);
            }
            case Multi: {
                return new asi(fxg2);
            }
        }
        assert (false);
        return null;
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

