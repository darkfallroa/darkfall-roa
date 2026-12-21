package dfhost.frontend;

import java.util.concurrent.CountDownLatch;

import dfhost.net.ServerSideHandshake;


public final class ClientSession {
    public enum State {

        WAIT_GLD,

        SETUP_SENT,

        CONNECTED,
        CLOSED
    }

    public final ServerSideHandshake conn;
    public final int nodeId;
    public volatile AccountStore.Account account;

    public final int lobbyCharacterId;
    public volatile int accessLevel;
    public final long createdAt = System.currentTimeMillis();

    public volatile int characterId;
    public volatile int serverNode = -1;
    public volatile State state = State.WAIT_GLD;
    public volatile boolean cmqConnectSent;
    public volatile boolean cmqDisconnectSent;
    public volatile boolean bnaSeen;
    volatile boolean nativeExistingEntry;
    volatile AccountStore.Account nativeLobbyAccount;
    volatile boolean nativeLobbyLeaving, nativeLobbyParked;
    public volatile long recordsIn, recordsOut;

    public volatile long logoutAskedAt;
    public volatile boolean logoutAnswered;

    public volatile long createSentAt;
    public volatile boolean createAnswered;

    volatile int ingressRefused;
    volatile MovementClock movementClock = new MovementClock();
    volatile Roa64CooldownClock recallCooldownClock = new Roa64CooldownClock();
    volatile BuffClock buffClock = new BuffClock();
    volatile dfhost.proxy.Roa64PositionQueries positionQueries = new dfhost.proxy.Roa64PositionQueries();
    volatile long spawnMarkersReadyAt;
    volatile int spawnMarkerCursor;
    volatile long worldMarkerEpoch;
    final dfhost.proxy.Roa64SkinFeed skinFeed=new dfhost.proxy.Roa64SkinFeed();
    int movementTraceCount, recallTraceCount, appearanceTraceCount;
    int playerPlaybackTraceCount;
    long movementTraceObject;

    volatile CountDownLatch gldAnswer = new CountDownLatch(1);
    volatile int answeredServerNode = -1;
    volatile long gldAnsweredAt;

    ClientSession(ServerSideHandshake conn, int nodeId, AccountStore.Account account, int characterId, int accessLevel) {
        this.conn = conn;
        this.nodeId = nodeId;
        this.account = account;
        this.lobbyCharacterId = characterId;
        this.characterId = characterId;
        this.accessLevel = accessLevel;
    }


    public long systemOsGuid() {
        return Guid.make(nodeId, 50 + Guid.osOffset(serverNode), 0);
    }

    public String toString() {
        return "client node" + nodeId + " ('" + account.name + "' gP=" + account.accountId + " M=" + characterId + " S="
                + serverNode + " " + state + ")";
    }
}
