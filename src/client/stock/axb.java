// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class axb
extends cgf
implements cgj {
    private final int hax = 1;
    private final double hay = 1800.0;
    private final aiq haz;
    private boolean hba = false;
    private double hbb = 0.0;

    public axb(aiq aiq2) {
        this.haz = aiq2;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                man man2 = (man)sFMiddlewareMessage;
                if (man2.qqw() != 1) break;
                this.aaw(man2);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hbb <= sFGameTime.TotalTime) {
            this.hbb = sFGameTime.TotalTime + 1800.0;
            this.cdh();
        }
        if (this.hba && this.cdk()) {
            this.cdi();
        }
    }

    public void cdg() {
        this.hba = true;
    }

    public void wmn() {
        this.hbb = 0.0;
    }

    private void cdh() {
        String string = "SELECT user.subend FROM Accounts.user WHERE Accounts.user.AccountID = " + this.haz.aei();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Accounts");
        mam2.blh(string);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aaw(man man2) {
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerTrialManager", "handleSubEndSQLResult() error code: " + noo2.lrj());
            return;
        }
        if (noo2.sql().length == 0) {
            nhv.aav(3, "SFPlayerTrialManager", "handleSubEndSQLResult() no Accounts.user row for AccountID " + this.haz.aei());
            this.haz.aai(0L);
            return;
        }
        noj noj2 = noo2.sql()[0].sqn()[0];
        if (noj2 == null || noj2.sqi()) {
            nhv.aav(3, "SFPlayerTrialManager", "handleSubEndSQLResult() subend NULL for AccountID " + this.haz.aei());
            this.haz.aai(0L);
            return;
        }
        String string = ((noq)noj2).exk();
        if (string == null || string.length() == 0) {
            nhv.aav(3, "SFPlayerTrialManager", "handleSubEndSQLResult() empty subend string for AccountID " + this.haz.aei());
            this.haz.aai(0L);
            return;
        }
        try {
            Timestamp timestamp = Timestamp.valueOf(string);
            long l = timestamp.getTime();
            this.haz.aai(l);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPlayerTrialManager", "handleSubEndSQLResult() failed to parse '" + string + "' for AccountID " + this.haz.aei() + ": " + exception.getMessage());
        }
    }

    private void cdi() {
        this.hba = false;
        SFGUID sFGUID = net.aal(net.bpct, this.haz.axt(), this.haz.getGUID().getObjectSpaceGUID());
        gzj gzj2 = (gzj)this.haz.getMessageDelegator().aap(11115, this.haz.getGUID(), sFGUID);
        gzj2.aze(this.haz.bas());
        gzj2.aai(this.haz.bat());
        this.MessageDelegator.abd(gzj2);
        this.cdj();
        if (this.haz.bas()) {
            this.haz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_WARNING);
        }
    }

    private void cdj() {
        feo feo2 = (feo)this.MessageDelegator.aap(16650, this.getGUID(), this.haz.axi().getGUID());
        feo2.pti = 2;
        feo2.afnf = this.haz.bas() ? 350.0f : 400.0f;
        this.MessageDelegator.abd(feo2);
    }

    private boolean cdk() {
        if (!this.haz.awu()) {
            return false;
        }
        if (this.haz.axt() <= 0) {
            return false;
        }
        if (this.haz.axi() == null) {
            return false;
        }
        if (this.haz.ayw() == null) {
            return false;
        }
        if (this.haz.axi().gdz() == null) {
            return false;
        }
        return this.haz.axi().gdz().gaw() != null;
    }
}

