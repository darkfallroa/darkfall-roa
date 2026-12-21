// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bvg
extends bte {
    public static final String nem = "getplayerspawnposition";
    public static final SFExternalCommandManager$AccessLevel nen = SFExternalCommandManager$AccessLevel.Admin;
    private static final double cnbr = 5.0;
    private SFGUID dbz = null;
    private double nbm = 0.0;
    private boolean cmjw = false;

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("CharacterID");
        if (string == null) {
            this.akq("Required parameter CharacterID missing or invalid");
            return;
        }
        int n = 0;
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n <= 0) {
            this.akq("Required parameter CharacterID missing or invalid");
            return;
        }
        this.dbz = net.dwn(n);
        if (this.dbz == null) {
            this.akq("Invalid CharacterID - Couldn't create PSOGUID");
            return;
        }
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(net.aagg);
        if (sFObject instanceof ahn && !((ahn)sFObject).eml(n)) {
            this.cmjw = true;
            nhv.aav(3, "SFExternalCommandHandlerGetPlayerSpawnPosition", "initialize() character " + n + " has no resident PSO on this cluster - answering position unknown so the login server uses the global queue.");
            this.akq("Couldn't find spawn position");
            return;
        }
        gyv gyv2 = (gyv)this.MessageDelegator.aap(11087, this.getGUID(), this.dbz);
        this.MessageDelegator.abc(gyv2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cmjw || this.dbz == null) {
            return;
        }
        if (this.nbm < 1.0) {
            this.nbm = sFGameTime.TotalTime + 5.0;
        } else if (sFGameTime.TotalTime > this.nbm) {
            this.cmjw = true;
            nhv.aav(3, "SFExternalCommandHandlerGetPlayerSpawnPosition", "doTick() no answer from " + String.valueOf(this.dbz) + " within 5.0s (PSO not resident) - answering position unknown so the login server uses the global queue.");
            this.akq("Couldn't find spawn position");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11088: {
                this.aaa((gyw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.aab((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(gyw gyw2) {
        if (this.cmjw) {
            return;
        }
        this.cmjw = true;
        TreeMap treeMap = ner.rzt();
        if (gyw2.Position == null) {
            this.akq("Couldn't find spawn position");
        } else {
            treeMap.put("X", "" + gyw2.Position.x);
            treeMap.put("Y", "" + gyw2.Position.y);
            treeMap.put("Z", "" + gyw2.Position.z);
        }
        this.aal(treeMap);
        this.ezk();
    }

    private void aab(lzy lzy2) {
        if (this.cmjw) {
            return;
        }
        this.cmjw = true;
        if (lzy2.acon != null && lzy2.acon.equals(this.dbz)) {
            this.akq("Couldn't find spawn position");
        } else {
            this.akq("Couldn't find spawn position");
        }
    }
}

