// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.traderoutesystem.SFTradeRouteSystemType;
import spenefett.util.SFGUID;

public class dvv {
    private String eHW;
    private SFGUID ewQ;
    private String eHX;
    private SFTradeRouteSystemType eHY = SFTradeRouteSystemType.NO_TYPE;
    private List eHZ = kvs.cgy();

    public hqd awu() {
        for (hqd hqd2 : this.eHZ) {
            if (!hqd2.isStartElement()) continue;
            return hqd2;
        }
        return null;
    }

    public hqd awv() {
        for (hqd hqd2 : this.eHZ) {
            if (!hqd2.isEndElement()) continue;
            return hqd2;
        }
        return null;
    }

    public boolean aww() {
        return this.awu() != null;
    }

    public boolean awx() {
        return this.awv() != null;
    }

    public final SFTradeRouteSystemType awy() {
        return this.eHY;
    }

    public final void a(SFTradeRouteSystemType sFTradeRouteSystemType) {
        this.eHY = sFTradeRouteSystemType;
    }

    public final List awz() {
        return this.eHZ;
    }

    public final void ab(List list) {
        this.eHZ = list;
    }

    public final void a(hqd hqd2) {
        this.eHZ.add(hqd2);
    }

    public final String awA() {
        return this.eHW;
    }

    public final void hy(String string) {
        this.eHW = string;
    }

    public final SFGUID awB() {
        return this.ewQ;
    }

    public final void fF(SFGUID sFGUID) {
        this.ewQ = sFGUID;
    }

    public final String awC() {
        return this.eHX;
    }

    public final void hz(String string) {
        this.eHX = string;
    }
}

