// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class qdh
extends bte {
    private boolean cdwa = false;
    private double nbm = 0.0;

    @Override
    public void initialize() {
        Object object;
        int n;
        SFGUID sFGUID;
        super.initialize();
        String string = (String)this.naq.get("character");
        if (string == null || string.trim().isEmpty()) {
            this.akq("Required parameter 'character'");
            return;
        }
        String string2 = (String)this.naq.get("reason");
        if (string2 == null) {
            string2 = "";
        }
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        String string3 = this.jqk.toLowerCase();
        if (string3.equals("gm_kick")) {
            sFGUID = net.aagg;
            n = 7;
        } else if (string3.equals("gm_ban")) {
            sFGUID = net.aagg;
            n = 7;
            bl = true;
            bl3 = true;
        } else if (string3.equals("gm_unban")) {
            sFGUID = net.aagg;
            n = 51;
        } else if (string3.equals("gm_mute")) {
            sFGUID = net.bozb;
            n = 50;
            bl3 = true;
            bl2 = "true".equalsIgnoreCase((String)this.naq.get("silent"));
        } else if (string3.equals("gm_unmute")) {
            sFGUID = net.bozb;
            n = 53;
        } else if (string3.equals("gm_voicemute")) {
            sFGUID = net.bozb;
            n = 64;
            bl3 = true;
            bl4 = true;
        } else if (string3.equals("gm_voiceunmute")) {
            sFGUID = net.bozb;
            n = 65;
        } else if (string3.equals("gm_newplayer_mute")) {
            sFGUID = net.bozb;
            n = 134;
        } else if (string3.equals("gm_newplayer_unmute")) {
            sFGUID = net.bozb;
            n = 135;
        } else {
            this.akq("Unknown GM command: " + this.jqk);
            return;
        }
        int n2 = 0;
        if (bl3) {
            object = (String)this.naq.get("duration");
            try {
                n2 = Integer.parseInt(object == null ? "" : ((String)object).trim());
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("'duration' must be a number of minutes");
                return;
            }
            if (n2 == 0 || !bl4 && n2 < 0) {
                this.akq(bl4 ? "'duration' must be non-zero (negative = permanent)" : "'duration' must be a positive number of minutes");
                return;
            }
        }
        object = (feg)this.MessageDelegator.aap(16645, this.getGUID(), sFGUID);
        ((feg)object).rjq = n;
        ((feg)object).dqb = string;
        ((feg)object).agzy = string2;
        ((feg)object).agzz = n2;
        ((feg)object).ahab = bl || bl2;
        this.MessageDelegator.abd((SFMessageBase)object);
        this.cdwa = true;
        this.Active = true;
    }

    private void aaf(euj euj2) {
        if (!this.cdwa) {
            return;
        }
        this.cdwa = false;
        boolean bl = euj2.ehp() == SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR;
        String string = "";
        if (euj2.agbe != null && euj2.agbe.length > 0 && euj2.agbe[0] != null) {
            string = euj2.agbe[0].fjh();
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("Result", bl ? "Error" : "OK");
        if (string != null && !string.isEmpty()) {
            treeMap.put("Message", string);
        }
        this.aal(treeMap);
        this.ezk();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2305: {
                this.aaf((euj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.cdwa) {
            return;
        }
        if (this.nbm < 1.0) {
            this.nbm = sFGameTime.TotalTime + 8.0;
        } else if (sFGameTime.TotalTime > this.nbm) {
            this.cdwa = false;
            TreeMap treeMap = ner.rzt();
            treeMap.put("Result", "Submitted");
            this.aal(treeMap);
            this.ezk();
        }
    }
}

