// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bud
extends bte {
    @Override
    public void initialize() {
        String string = (String)this.naq.get("GUID");
        if (string != null) {
            SFGUID sFGUID = null;
            sFGUID = SFGUID.fromString(string);
            if (sFGUID == null) {
                try {
                    sFGUID = SFGUID.fromLong(Long.parseLong(string));
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Could Not Parse 'GUID' Parameter, '" + string + "'!!!... Parameter must be in either the string-format (E.g. '[NodeID,ObjectSpaceID,ObjectID]'), or the single integer long-format (E.g. '123456790987654321')!!!");
                    return;
                }
                if (!(SFGUID.isNodeIDFormatCorrect(sFGUID.getNodeID()) && SFGUID.isObjectSpaceIDFormatCorrect(sFGUID.getObjectSpaceGUID()) && SFGUID.isObjectIDFormatCorrect(sFGUID.getObjectGUID()))) {
                    sFGUID = null;
                }
            }
            if (sFGUID == null) {
                this.akq("Could Not Parse 'GUID' Parameter, '" + string + "'!!!... Parameter must be in either the string-format (E.g. '[NodeID,ObjectSpaceID,ObjectID]'), or the single integer long-format (E.g. '123456790987654321')!!!");
                return;
            }
            if (!this.apg(sFGUID)) {
                this.akq("GUID, '" + String.valueOf(sFGUID) + "', is Not from a Recognised Java Server-Node... Only Java Objects Can Respond to this Query!!!");
                return;
            }
            this.aph(sFGUID);
            return;
        }
        String string2 = (String)this.naq.get("NodeID");
        String string3 = (String)this.naq.get("ObjectSpaceID");
        String string4 = (String)this.naq.get("ObjectID");
        if (string2 != null && string3 != null && string4 != null) {
            int n = -1;
            int n2 = -1;
            int n3 = -1;
            try {
                n = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("Could Not Parse 'NodeID' Parameter, '" + string2 + "'!!!... Node ID must be a single integer value!!!");
                return;
            }
            try {
                n2 = Integer.parseInt(string3);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("Could Not Parse 'ObjectSpaceID' Parameter, '" + string3 + "'!!!... Object-Space ID must be a single integer value!!!");
                return;
            }
            try {
                n3 = Integer.parseInt(string4);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("Could Not Parse 'ObjectID' Parameter, '" + string4 + "'!!!... Object ID must be a single integer value!!!");
                return;
            }
            if (!SFGUID.isGUIDComponentsCorrect(n, n2, n3)) {
                if (!SFGUID.isNodeIDFormatCorrect(n)) {
                    this.akq("Node ID, '" + n + "', is invalid!!!");
                    return;
                }
                if (!SFGUID.isObjectSpaceIDFormatCorrect(n2)) {
                    this.akq("Object-Space ID, '" + n2 + "', is invalid!!!");
                    return;
                }
                if (!SFGUID.isObjectIDFormatCorrect(n3)) {
                    this.akq("Object ID, '" + n3 + ", is invalid!!!");
                    return;
                }
                this.akq("Component Parameters, [" + n + "," + n2 + "," + n3 + "], are Invalid!!!");
                return;
            }
            SFGUID sFGUID = new SFGUID(n, n2, n3);
            if (!this.apg(sFGUID)) {
                this.akq("GUID, '" + String.valueOf(sFGUID) + "', is Not from a Recognised Java Server-Node... Only Java Objects Can Respond to this Query!!!");
                return;
            }
            this.aph(sFGUID);
            return;
        }
        if (string2 != null || string3 != null || string4 != null) {
            Object object = "";
            if (string2 == null) {
                object = (String)object + "'NodeID'";
            }
            if (string3 == null) {
                object = (String)object + (((String)object).isEmpty() ? "" : " AND ") + "'ObjectSpaceID'";
            }
            if (string4 == null) {
                object = (String)object + (((String)object).isEmpty() ? "" : " AND ") + "'ObjectID'";
            }
            this.akq("Parameters Missing!!!... Command parameters must include " + (String)object);
            return;
        }
        this.akq("Parameters Missing!!!... Command must be issued with EITHER a single 'GUID' parameter (string or long format) OR 3 component-integer parameters 'NodeID', 'ObjectSpaceID' and 'ObjectID'!!!");
    }

    private boolean apg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (sFGUID.getNodeID() == net.bpgn.getNodeID()) {
            return true;
        }
        if (sFGUID.getNodeID() == net.bpgk.getNodeID()) {
            return true;
        }
        if (sFGUID.getNodeID() == net.aagg.getNodeID()) {
            return true;
        }
        if (sFGUID.getNodeID() >= 300 && sFGUID.getNodeID() <= 399) {
            return true;
        }
        return sFGUID.getNodeID() >= 1024 && sFGUID.getNodeID() <= 65500;
    }

    private void aph(SFGUID sFGUID) {
        ggv ggv2 = (ggv)this.MessageDelegator.aap(27905, this.GUID, sFGUID);
        ggv2.avf(true);
        this.MessageDelegator.abd(ggv2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 27906: {
                this.aaa((ggw)sFMessageBase);
                break;
            }
            case 11034: {
                this.aah((gxy)sFMessageBase);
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

    private void aaa(ggw ggw2) {
        Map map2 = ner.rzk();
        map2.put("Object", ggw2.aej().toString());
        map2.put("Class", ggw2.acj());
        map2.put("SFLogicObject", Boolean.toString(ggw2.lip()));
        map2.put("SFRunnableLogicObject", Boolean.toString(ggw2.liq()));
        map2.put("Object.toString()", ggw2.lio());
        this.aal(map2);
        this.ezk();
    }

    private void aah(gxy gxy2) {
        Map map2 = ner.rzk();
        map2.put("Result", "No SFObject With a GUID of " + String.valueOf(gxy2.lpe()) + " Exists!!!");
        this.aal(map2);
        this.ezk();
    }

    private void aab(lzy lzy2) {
        Map map2 = ner.rzk();
        map2.put("Result", "No SFObject With a GUID of " + String.valueOf(lzy2.acon) + " Exists!!!");
        this.aal(map2);
        this.ezk();
    }
}

