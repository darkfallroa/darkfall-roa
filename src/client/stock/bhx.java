// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanCalendarType;
import spenefett.util.SFGUID;

public class bhx
extends bhs {
    private String jon;
    private int joo;
    static final /* synthetic */ boolean jpd;
    final /* synthetic */ bhw jpe;

    bhx(bhw bhw2, int n, String string) {
        this.jpe = bhw2;
        super(bhw2);
        this.joo = n;
        this.jon = string;
        SFGUID sFGUID = net.dwn(this.joo);
        this.fws = "call CreateClanForums('" + string + "'," + sFGUID.getGUID() + "," + n + ")";
    }

    @Override
    protected int aah(noo noo2) {
        int n;
        if (noo2.lrj() != 0) {
            if (!jpd) {
                throw new AssertionError((Object)"Creation of Clan Forums Failed");
            }
            nhv.aav(5, this.getClass().getSimpleName(), "Creation of Clan Forums Failed.");
            return noo2.lrj();
        }
        if (noo2.sql().length == 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "Creation Failed.");
            return 1;
        }
        if (noo2.sql().length != 1) {
            nhv.aav(5, this.getClass().getSimpleName(), "Got " + noo2.sql().length + " rows when asking for Forum IDs, expected " + bhr.jnx + ". Aborting forum creation");
            return 1;
        }
        if (noo2.sql()[0].sqn().length != 4) {
            if (!jpd) {
                throw new AssertionError((Object)"Wrong number of returning parameters");
            }
            nhv.aav(5, this.getClass().getSimpleName(), "Wrong number of returning parameters.");
            return 1;
        }
        int[] nArray = new int[3];
        for (n = 0; n < 1; ++n) {
            nop nop2 = noo2.sql()[n];
            nom nom2 = (nom)nop2.sqn()[1];
            nom nom3 = (nom)nop2.sqn()[2];
            nom nom4 = (nom)nop2.sqn()[3];
            nArray[0] = nom2.getValue();
            nArray[1] = nom3.getValue();
            nArray[2] = nom4.getValue();
        }
        for (n = 0; n < bhr.jnx; ++n) {
            if (nArray[n] != 0) continue;
            nhv.aav(5, this.getClass().getSimpleName(), SFClanCalendarType.values()[n].name() + " forum ID not found, aborting forum creation");
            return 1;
        }
        this.jpe.jnz.ahq((String)this.jon).jni = nArray;
        return 0;
    }

    static {
        jpd = !bhw.class.desiredAssertionStatus();
    }
}

