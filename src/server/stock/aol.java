// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class aol
extends esw {
    private Map aMh = kvs.cgz();
    private int aMi;

    public int[] AD() {
        return new int[]{0, 1, 85354};
    }

    public fio[] a(double d2, double d3, int n2) {
        Object v2 = null;
        String string = "SELECT * from game_forecast";
        dkh.c(0, this.getClass().getSimpleName(), "createCharacter() : SQLQueryString is: " + string);
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, bvd.cUx);
        bck2.dw("Environment");
        bck2.setContext(this.aMi);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
        this.aMh.put(new Integer(this.aMi), v2);
        ++this.aMi;
        return this.AE();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.g((ekn)sFMiddlewareMessage);
                break;
            }
            case 270: {
                dkh.c(5, this.getClass().getSimpleName(), "receiveMiddlewareMessage() : DeliveryError!");
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void g(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        dkh.c(0, this.getClass().getSimpleName(), "handleSQLResultMessage() : Context = " + ekn2.getContext() + ", ErrorCode= " + hsy2.getErrorCode() + ", Rows affected = " + hsy2.bxc());
        if (hsy2.getErrorCode() != 0) {
            String string = "Error: " + hsy2.getErrorCode();
            dkh.c(5, this.getClass().getSimpleName(), "handleSQLResultMessage() : --> " + string);
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (lpsArray == null || hiuArray == null) {
            String string = "Error: Columns = " + lpsArray + " Rows = " + hiuArray;
            dkh.c(5, this.getClass().getSimpleName(), "handleSQLResultMessage() : " + string);
            assert (false) : string;
            return;
        }
        for (int i2 = 0; i2 < lpsArray.length; ++i2) {
            lps lps2 = lpsArray[i2];
            for (int i3 = 0; i3 < hiuArray.length; ++i3) {
                hiu hiu2 = hiuArray[i3];
            }
        }
    }

    private fio[] AE() {
        ArrayList arrayList = kvs.cgy();
        return arrayList.toArray(new fio[arrayList.size()]);
    }
}

