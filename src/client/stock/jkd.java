// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkd
implements ndf {
    final /* synthetic */ SFManagerForCharacter aurr;

    public jkd(SFManagerForCharacter sFManagerForCharacter) {
        this.aurr = sFManagerForCharacter;
    }

    public void aab(SFCharacterToClientSQLResultMessage sFCharacterToClientSQLResultMessage) {
        if (sFCharacterToClientSQLResultMessage.afzd.lrj() != 0) {
            nhv.aav(5, "SFManagerForCharacter", "HandlerForSQLResults : Error Code: " + sFCharacterToClientSQLResultMessage.afzd.lrj());
            return;
        }
        this.aurr.aaa(sFCharacterToClientSQLResultMessage);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((SFCharacterToClientSQLResultMessage)object);
    }
}

