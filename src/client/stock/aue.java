// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class aue
extends aws {
    public aue() {
        super(0);
        this.gyt = SFStateObjectConstants$StateObjectTypes.ANNOTATION_MANAGER;
    }

    @Override
    public void aaa(hec hec2, int n) {
        switch (hec2.kor()) {
            case 12052: {
                this.aaa((hdm)hec2, n);
                break;
            }
            default: {
                nhv.aav(5, "SFAnnotationManagerStateObject", "handleUpdateMessage() Invalid updatemessage provided: " + hec2.getClass().getName());
                return;
            }
        }
    }

    @Override
    public void alg(int n) {
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            nhv.aav(5, "SFAnnotationManagerStateObject", "notifyEventPropertyTimerTimedOut() EventProperty " + n + " was not found.");
            return;
        }
        this.aab(auw2);
        this.aaj(n);
    }

    private boolean aaa(int n, SFVector3 sFVector3, String string, int n2, boolean bl, int n3, int n4) {
        assert (n > 0);
        assert (sFVector3 != null);
        assert (string != null);
        assert (n2 > 0);
        aud aud2 = this.alh(n);
        if (aud2 != null) {
            aud2.Position = sFVector3;
            aud2.gnq = string;
            aud2.ResourceType = n2;
            aud2.gnr = bl;
            aud2.aigi = n3;
            aud2.abn(2, this.cco());
            this.aaa(aud2.cba(), (Integer)n4);
            if (this.dfl.aah(this.cci(), aud2.caz())) {
                this.dfl.aaa(this, aud2.caz());
            } else {
                nhv.aav(5, "SFAnnotationManagerStateObject", "createAnnotationProperty() Could not find eventpropertytimer for annotation " + aud2.ID);
                assert (false);
            }
            return true;
        }
        aud2 = new aud();
        aud2.aly(this.cdb());
        aud2.ID = n;
        aud2.Position = sFVector3;
        aud2.gnq = string;
        aud2.ResourceType = n2;
        aud2.gnr = bl;
        aud2.abn(1, this.cco());
        this.aaa(aud2);
        this.aaa(aud2.cba(), (Integer)n4);
        return true;
    }

    private aud alh(int n) {
        for (auw auw2 : this.hac.values()) {
            if (!(auw2 instanceof aud)) continue;
            aud aud2 = (aud)auw2;
            if (aud2.ID != n) continue;
            return aud2;
        }
        return null;
    }

    private boolean abj(int n, int n2) {
        assert (n > 0);
        aud aud2 = this.alh(n);
        if (aud2 == null) {
            nhv.aav(5, "SFAnnotationManagerStateObject", "removeAnnotationProperty() Annotationproperty for annotation " + n + " was not found.");
            return false;
        }
        aud2.abn(4, this.cco());
        this.aaa(aud2.cba(), (Integer)n2);
        this.dfl.aab(this, aud2.caz());
        return true;
    }

    private void aaa(hdm hdm2, int n) {
        boolean bl = false;
        if ((hdm2.goz & 1) != 0) {
            bl = this.aaa(hdm2.afrk, hdm2.Position, hdm2.gnq, hdm2.ResourceType, hdm2.gnr, hdm2.aigi, n);
        }
        if ((hdm2.goz & 4) != 0) {
            bl = this.abj(hdm2.afrk, n);
        }
        if (bl) {
            this.ccr();
        }
    }
}

