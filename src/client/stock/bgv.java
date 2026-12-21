// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class bgv
extends cgf {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23297: {
                this.aaa((ema)sFMessageBase);
                break;
            }
            case 23304: {
                this.aaa((emk)sFMessageBase);
                break;
            }
            case 23311: {
                this.aaa((ely)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ema ema2) {
        bgt bgt2 = new bgt();
        bgt2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(bgt2);
        this.aaa(ema2.afoe, ema2.afny, ema2.afnz, ema2.afoc, bgt2);
    }

    private void aaa(emk emk2) {
        bgr bgr2 = new bgr(emk2.aej());
        bgr2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(bgr2);
        this.aaa(emk2.afoo, emk2.afoy, emk2.afnz, SFAlignmentInteractionType.OWNED_OBJECT_HARMED.ordinal(), bgr2);
    }

    private void aaa(ely ely2) {
        bgr bgr2 = new bgr(ely2.aej());
        bgr2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(bgr2);
        this.aaa(ely2.afnx, ely2.afny, ely2.afnz, ely2.ana, bgr2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, bgq bgq2) {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = null;
        if (n > -1) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(n);
        }
        bgs bgs2 = new bgs();
        bgs2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(bgs2);
        bgs2.aaa(sFGUID, sFGUID2, n2, sFGamelogicInfo$TileRating, bgq2);
    }
}

