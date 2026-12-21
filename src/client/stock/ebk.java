// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage$ResultTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class ebk
extends ebj {
    public ebk(fcr fcr2) {
        super(fcr2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        man man2 = (man)sFMiddlewareMessage;
        this.abn(man2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.abad.auz();
        SFGUID sFGUID2 = this.abad.kpy();
        if (sFGUID == null) {
            return;
        }
        if (sFGUID2 == null) {
            // empty if block
        }
        fch fch2 = (fch)this.MessageDelegator.aap(13843, this.GUID, sFGUID2);
    }

    @Override
    protected void ecm() {
        this.abad = null;
        this.MessageDelegator.aoi(this.getGUID());
    }

    private void abn(man man2) {
        SFCharacterToClientSQLResultMessage sFCharacterToClientSQLResultMessage = (SFCharacterToClientSQLResultMessage)this.MessageDelegator.aap(12844, this.getGUID(), this.abad.aej());
        sFCharacterToClientSQLResultMessage.afzd = man2.qrc();
        sFCharacterToClientSQLResultMessage.afze = SFCharacterToClientSQLResultMessage$ResultTypes.CLAN_RELATION.ordinal();
        this.MessageDelegator.abd(sFCharacterToClientSQLResultMessage);
        this.ecm();
    }
}

