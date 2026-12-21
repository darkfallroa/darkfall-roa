// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class bry
extends cgf {
    private Map mox = ner.rzk();
    private int dsh;

    public int[] exl() {
        return new int[]{0, 1, 85354};
    }

    public brs[] aaa(double d, double d2, int n) {
        Object v = null;
        String string = "SELECT * from game_forecast";
        nhv.aav(0, this.getClass().getSimpleName(), "createCharacter() : SQLQueryString is: " + string);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
        mam2.blg("Environment");
        mam2.dmf(this.dsh);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        this.mox.put(new Integer(this.dsh), v);
        ++this.dsh;
        return this.exm();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aaa((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMiddlewareMessage() : DeliveryError!");
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(man man2) {
        noo noo2 = man2.qrc();
        nhv.aav(0, this.getClass().getSimpleName(), "handleSQLResultMessage() : Context = " + man2.qqw() + ", ErrorCode= " + noo2.lrj() + ", Rows affected = " + noo2.sqm());
        if (noo2.lrj() != 0) {
            String string = "Error: " + noo2.lrj();
            nhv.aav(5, this.getClass().getSimpleName(), "handleSQLResultMessage() : --> " + string);
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nohArray == null || nopArray == null) {
            String string = "Error: Columns = " + String.valueOf(nohArray) + " Rows = " + String.valueOf(nopArray);
            nhv.aav(5, this.getClass().getSimpleName(), "handleSQLResultMessage() : " + string);
            assert (false) : string;
            return;
        }
        for (int i = 0; i < nohArray.length; ++i) {
            noh noh2 = nohArray[i];
            for (int j = 0; j < nopArray.length; ++j) {
                nop nop2 = nopArray[j];
            }
        }
    }

    private brs[] exm() {
        ArrayList arrayList = ner.rzj();
        return arrayList.toArray(new brs[arrayList.size()]);
    }
}

