// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jjw
extends lbg {
    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.kTM != null) {
            this.MessageDelegator.bv(this.kTM.getGUID());
        }
    }

    @Override
    protected void aMX() {
        assert (this.Initialized);
        assert (!this.kmC);
        assert (this.kmz != null);
        this.kmC = true;
        String string = lft.Jv(this.ajt());
        this.kTN = ezk.iG(string);
        if (this.kTN == null) {
            dkh.c(5, "SFPaperdollManagerPlayer", "initializePaperdollManager() No attachpointmap found for meshobject '" + string + "'");
            dkh.c(5, "SFPaperdollManagerPlayer", "initializePaperdollManager() ResourceType='" + this.aju() + "'");
            assert (false);
            return;
        }
        this.kTM = new kul();
        this.kTM.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.kTM);
        if (lft.Kz(this.ajt()) && !this.kTX) {
            this.cjY();
        }
        this.cjU();
    }

    @Override
    protected final void Ew(int n2) {
        assert (n2 > 0);
        assert (this.kmz == null);
        assert (this.kmA == null);
        assert (!this.kmC);
        if (lft.Kz(n2)) {
            this.kmA = hsj.AL(n2);
            if (this.kmA == null) {
                dkh.c(5, "SFPaperdollManagerPlayer", "selectPaperdollItemMap() PaperdollItemMap is null.");
                return;
            }
        } else if (!hsj.bvJ().isDescendant(n2, lft.kYa)) {
            dkh.c(5, "SFPaperdollManagerPlayer", "selectPaperdollItemMap() Unknown resource provided: '" + hsj.bvJ().getName(n2) + "'");
            assert (false);
        }
    }
}

