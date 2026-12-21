// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class hcp
extends awl {
    public static final String qq = "getplayerspawnposition";
    public static final SFExternalCommandManager$AccessLevel qp = SFExternalCommandManager$AccessLevel.Admin;
    private SFGUID kT = null;

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.bmO.get("CharacterID");
        if (string == null) {
            this.cU("Required parameter CharacterID missing or invalid");
            return;
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n2 <= 0) {
            this.cU("Required parameter CharacterID missing or invalid");
            return;
        }
        this.kT = bvd.jH(n2);
        if (this.kT == null) {
            this.cU("Invalid CharacterID - Couldn't create PSOGUID");
            return;
        }
        iut iut2 = (iut)this.MessageDelegator.a(11087, this.getGUID(), this.kT);
        this.MessageDelegator.d(iut2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11088: {
                this.a((lxt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.a((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(lxt lxt2) {
        TreeMap treeMap = kvs.cgJ();
        if (lxt2.Position == null) {
            this.cU("Couldn't find spawn position");
        } else {
            treeMap.put("X", "" + lxt2.Position.x);
            treeMap.put("Y", "" + lxt2.Position.y);
            treeMap.put("Z", "" + lxt2.Position.z);
        }
        this.c(treeMap);
        this.FS();
    }

    private void a(dky dky2) {
        if (dky2.euc != null && dky2.euc.equals(this.kT)) {
            this.cU("Couldn't find spawn position");
        } else {
            this.cU("Couldn't find spawn position");
        }
    }
}

