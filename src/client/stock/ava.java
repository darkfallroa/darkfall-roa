// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class ava
extends auh {
    private String gql = null;
    private int grq = 0;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;

    public ava() {
        super(7);
        this.gyt = SFStateObjectConstants$StateObjectTypes.FACTION_STONE;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public void aac(SFRaceAlliance sFRaceAlliance) {
        this.grq = sFRaceAlliance.ordinal();
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "CityName";
            }
            case 4: {
                return "CityOwnerName";
            }
            case 5: {
                return "CityPosition";
            }
            case 6: {
                return "CityRadius";
            }
        }
        return super.ald(n);
    }

    @Override
    public final void aaa(hec hec2, int n) {
        if (hec2.kor() != 12059) {
            super.aaa(hec2, n);
            return;
        }
        hdw hdw2 = (hdw)hec2;
        boolean bl = false;
        if ((hdw2.afnn & 1) > 0) {
            this.gql = hdw2.gql;
            this.abo(3, n);
            bl = true;
        }
        if ((hdw2.afnn & 2) > 0) {
            this.grq = hdw2.grq;
            this.abo(4, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.gql);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.gql;
                return asu2;
            }
            case 4: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.grq;
                return asn2;
            }
            case 5: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = new SFVector3(this.gqn);
                return asw2;
            }
            case 6: {
                ask ask2 = new ask();
                ask2.dhv = n;
                ask2.cxp = this.gqo;
                return ask2;
            }
        }
        return super.abi(n, n2);
    }
}

