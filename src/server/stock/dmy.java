// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanCalendarType;
import spenefett.util.SFGUID;

public class dmy
extends ebt {
    private String QK;
    private int QL;
    static final /* synthetic */ boolean s;
    final /* synthetic */ agz ewy;

    dmy(agz agz2, int n2, String string) {
        this.ewy = agz2;
        super(agz2);
        this.QL = n2;
        this.QK = string;
        SFGUID sFGUID = bvd.jH(this.QL);
        this.aeO = "call CreateClanForums('" + string + "'" + "," + sFGUID.getGUID() + "," + n2 + ")";
    }

    @Override
    protected int a(hsy hsy2) {
        int n2;
        if (hsy2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError((Object)"Creation of Clan Forums Failed");
            }
            dkh.c(5, this.getClass().getSimpleName(), "Creation of Clan Forums Failed.");
            return hsy2.getErrorCode();
        }
        if (hsy2.bxb().length == 0) {
            dkh.c(5, this.getClass().getSimpleName(), "Creation Failed.");
            return 1;
        }
        if (hsy2.bxb().length != 1) {
            dkh.c(5, this.getClass().getSimpleName(), "Got " + hsy2.bxb().length + " rows when asking for Forum IDs, expected " + ebf.fcF + ". Aborting forum creation");
            return 1;
        }
        if (hsy2.bxb()[0].bqM().length != 4) {
            if (!s) {
                throw new AssertionError((Object)"Wrong number of returning parameters");
            }
            dkh.c(5, this.getClass().getSimpleName(), "Wrong number of returning parameters.");
            return 1;
        }
        int[] nArray = new int[3];
        for (n2 = 0; n2 < 1; ++n2) {
            hiu hiu2 = hsy2.bxb()[n2];
            cwa cwa2 = (cwa)hiu2.bqM()[1];
            cwa cwa3 = (cwa)hiu2.bqM()[2];
            cwa cwa4 = (cwa)hiu2.bqM()[3];
            nArray[0] = cwa2.getValue();
            nArray[1] = cwa3.getValue();
            nArray[2] = cwa4.getValue();
        }
        for (n2 = 0; n2 < ebf.fcF; ++n2) {
            if (nArray[n2] != 0) continue;
            dkh.c(5, this.getClass().getSimpleName(), SFClanCalendarType.values()[n2].name() + " forum ID not found, aborting forum creation");
            return 1;
        }
        this.ewy.fcH.iP((String)this.QK).eeX = nArray;
        return 0;
    }

    static {
        s = !agz.class.desiredAssertionStatus();
    }
}

