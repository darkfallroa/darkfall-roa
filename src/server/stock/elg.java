// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class elg {
    dkh Ua = dkh.aqz();

    public ivj qD(int n2) {
        ivj ivj2 = null;
        switch (n2) {
            case 1537: {
                ivj2 = new fcw();
                break;
            }
            case 1538: {
                ivj2 = new hjw();
                break;
            }
            case 1539: {
                ivj2 = new cgj();
                break;
            }
            default: {
                dkh.c(5, "spenefett.gamelogic.message.light.SFLightMessageFactory", "createMessage() : Invalid messagetype provided [" + n2 + "]!");
            }
        }
        return ivj2;
    }
}

