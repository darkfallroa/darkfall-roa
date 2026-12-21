// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import java.util.List;
import spenefett.util.SFGUID;

public class SFNodeInfo {
    public static final String ENGINE = "Engine";
    public static final String FRONTEND = "Frontend";
    public static final String GAMELOGIC = "GameLogic";
    public static final String AIGAMELOGIC = "AIGameLogic";
    public static final String ENGINEDISTRIBUTOR = "EngineDistributor";
    public static final String GAMELOGICDISTRIBUTOR = "GameLogicDistributor";
    public static final String PERSISTENCE = "Persistence";
    public static final String XMLGATE = "XMLGate";
    public static final String DBGATE = "DBGate";
    public static final int STATE_BOOT = 0;
    public static final int STATE_INITIALIZE = 1;
    public static final int STATE_LOAD = 2;
    public static final int STATE_READY = 3;
    public static final int STATE_RUN = 4;
    public static final int STATE_SHUTDOWN = 5;
    public int NodeID = 0;
    public String NodeType = null;
    public int NodeState = 0;
    private SFGUID dob = null;
    private SFGUID dlr = null;
    private SFGUID doc = null;
    private List dod;

    public int getNodeID() {
        return this.NodeID;
    }

    public void setNodeID(int n) {
        this.NodeID = n;
    }

    public String getNodeType() {
        return this.NodeType;
    }

    public void setNodeType(String string) {
        this.NodeType = string;
    }

    public int getNodeState() {
        return this.NodeState;
    }

    public void setNodeState(int n) {
        this.NodeState = n;
    }

    public SFGUID getServerDataManagerGUID() {
        return this.dob;
    }

    public void setServerDataManagerGUID(SFGUID sFGUID) {
        this.dob = sFGUID;
    }

    public String getNodeStateName() {
        switch (this.NodeState) {
            case 0: {
                return "Boot";
            }
            case 1: {
                return "Initialize";
            }
            case 2: {
                return "Load";
            }
            case 3: {
                return "Ready";
            }
            case 4: {
                return "Run";
            }
            case 5: {
                return "Shutdown";
            }
        }
        return "Unknown state: " + this.NodeState;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFNodeInfo: NodeID=");
        stringBuilder.append(this.NodeID);
        stringBuilder.append(" NodeType='");
        stringBuilder.append(this.NodeType);
        stringBuilder.append("' NodeState='");
        stringBuilder.append(this.getNodeStateName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public SFGUID getLoginManagerGUID() {
        return this.dlr;
    }

    public void setLoginManagerGUID(SFGUID sFGUID) {
        this.dlr = sFGUID;
    }

    public SFGUID getLevelManagerGUID() {
        return this.doc;
    }

    public void setLevelManagerGUID(SFGUID sFGUID) {
        this.doc = sFGUID;
    }

    public List getFreeList() {
        return this.dod;
    }

    public void setFreeList(List list) {
        this.dod = list;
    }
}

