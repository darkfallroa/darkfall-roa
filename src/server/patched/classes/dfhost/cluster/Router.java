// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.cluster;

import dfhost.HostBridge;
import dfhost.Roa64HarvestRelay;
import dfhost.Roa64JournalRelay;
import dfhost.Roa64PetRelay;
import dfhost.Roa64PetWorldRelay;
import dfhost.Roa64StoreRelay;
import dfhost.cluster.AirControlFrame;
import dfhost.cluster.ArrowViewTiming;
import dfhost.cluster.NodeLink;
import dfhost.cluster.PosData;
import dfhost.cluster.RayContact;
import dfhost.cluster.RayViewTiming;
import dfhost.frontend.Guid;
import dfhost.net.ServerSideHandshake;
import dfhost.pets.PetWorldFrame;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import dfhost.proxy.Roa64PetCollection;
import dfhost.proxy.Roa64PlayerObjects;
import dfhost.proxy.Roa64Quests;
import dfhost.services.ArrowReplay;
import dfhost.services.CastMotion;
import dfhost.services.PirateDecks;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public final class Router
implements NodeLink.Listener {
    private static Router instance;
    private final int ownNode = Integer.getInteger("dfhost.nodeId", 300);
    private final Map<Integer, NodeLink> linksByNode = new ConcurrentHashMap<Integer, NodeLink>();
    private final Map<NodeLink, Integer> nodeByLink = new ConcurrentHashMap<NodeLink, Integer>();
    private NodeLink inbound;
    private final List<NodeLink> inboundLinks = new ArrayList<NodeLink>();
    private ProxyCodec codec;
    private final boolean roa64Client = ServerSideHandshake.configuredAppVersion() == 41;
    private final Map<String, Integer> dropped = new HashMap<String, Integer>();
    public volatile long routedLocal = 0L;
    public volatile long routedRemote = 0L;
    public volatile long received = 0L;
    public volatile long decodeErrors = 0L;
    public volatile long encodeErrors = 0L;
    private final int frontendNode = Integer.getInteger("dfhost.frontendNode", 1);
    private final Set<Integer> helloNodes = new HashSet<Integer>();
    private boolean helloAll = false;
    private final Map<String, Long> sentByNodeProxy = new TreeMap<String, Long>();
    private final Map<String, Long> recvByNodeProxy = new TreeMap<String, Long>();
    private final Set<String> firstSeen = new HashSet<String>();
    private long hellosOut = 0L;
    private long hellosIn = 0L;
    private long snapSent = 0L;
    private long snapRecv = 0L;

    public static synchronized Router get() {
        if (instance == null) {
            instance = new Router();
        }
        return instance;
    }

    public static boolean isFrontendServed(int n) {
        return n >= 1024 && n <= 65500 || n >= 65529 && n <= 65534;
    }

    private Router() {
        try {
            this.codec = new ProxyCodec(ProxyTable.loadDefault());
            HostBridge.hostLog("router: proxy codec loaded");
        }
        catch (Throwable throwable) {
            HostBridge.hostLog("router: proxy codec unavailable (" + throwable + ") - remote routing disabled");
        }
        String string = System.getProperty("dfhost.listenPort", "");
        for (String string2 : string.split(",")) {
            if ((string2 = string2.trim()).length() == 0) continue;
            int n = Integer.parseInt(string2);
            NodeLink object = NodeLink.listen("in:" + n, n, this);
            if (this.inbound == null) {
                this.inbound = object;
            }
            this.inboundLinks.add(object);
        }
        String string3 = System.getProperty("dfhost.linkHello", "").trim();
        if (string3.equalsIgnoreCase("all")) {
            this.helloAll = true;
        } else {
            for (String string4 : string3.split(",")) {
                if ((string4 = string4.trim()).length() <= 0) continue;
                this.helloNodes.add(Integer.parseInt(string4));
            }
        }
        String string5 = System.getProperty("dfhost.peers", "");
        for (String string2 : string5.split(",")) {
            String string4 = string2.trim();
            if (string4.length() == 0) continue;
            String[] stringArray = string4.split("=");
            String[] stringArray2 = stringArray[1].split(":");
            int n = Integer.parseInt(stringArray[0].trim());
            NodeLink nodeLink = NodeLink.connect("node" + n, stringArray2[0].trim(), Integer.parseInt(stringArray2[1].trim()), this);
            this.linksByNode.put(n, nodeLink);
            this.nodeByLink.put(nodeLink, n);
        }
        if (this.helloAll || !this.helloNodes.isEmpty()) {
            HostBridge.hostLog("router: link hello enabled for " + (this.helloAll ? "all peers" : this.helloNodes.toString()));
        }
    }

    private static long guid(int n, int n2, int n3) {
        return new SFGUID(n, n2, n3).getGUID();
    }

    private synchronized void count(Map<String, Long> map2, String string) {
        Long l = map2.get(string);
        map2.put(string, l == null ? 1L : l + 1L);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void noteFirst(String string, String string2) {
        boolean bl;
        Router router = this;
        synchronized (router) {
            bl = this.firstSeen.add(string);
        }
        if (bl) {
            HostBridge.hostLog("router: first " + string + " " + string2);
        }
    }

    public synchronized String snapshot() {
        long l = this.routedRemote - this.snapSent;
        long l2 = this.received - this.snapRecv;
        this.snapSent = this.routedRemote;
        this.snapRecv = this.received;
        return "link frames out +" + l + " in +" + l2 + " (total out=" + this.routedRemote + " in=" + this.received + ")";
    }

    public boolean hasRemotes() {
        return this.inbound != null || !this.linksByNode.isEmpty();
    }

    public boolean route(Object object) {
        block18: {
            SFGUID sFGUID = null;
            if (object instanceof SFMessageBase) {
                sFGUID = ((SFMessageBase)object).alC();
            } else if (object instanceof SFMiddlewareMessage) {
                sFGUID = ((SFMiddlewareMessage)object).alC();
            }
            if (sFGUID == null) {
                return false;
            }
            int n = sFGUID.getNodeID();
            if (n == this.ownNode && sFGUID.getObjectSpaceGUID() == 1800 && sFGUID.getObjectGUID() == 6 && this.linksByNode.containsKey(this.frontendNode)) {
                n = this.frontendNode;
            }
            if (n == this.ownNode || n == 0) {
                return false;
            }
            if (this.roa64Client && AirControlFrame.handles(object)) {
                try {
                    long l = ((SFMessageBase)object).cC().getGUID();
                    long l2 = sFGUID.getGUID();
                    if (!AirControlFrame.permitted(this.ownNode, l, l2, n)) {
                        throw new IllegalArgumentException("Refuse non-server air control");
                    }
                    this.sendFrame(32519, l, l2, AirControlFrame.encode(object));
                    return true;
                }
                catch (Exception exception) {
                    ++this.encodeErrors;
                    if (this.encodeErrors <= 10L) {
                        HostBridge.hostLog("router: air-control refused: " + exception);
                    }
                    return true;
                }
            }
            NodeLink nodeLink = this.linksByNode.get(n);
            if (nodeLink == null && this.inbound != null && this.nodeByLink.containsKey(this.inbound) && this.nodeByLink.get(this.inbound) == n) {
                nodeLink = this.inbound;
            }
            if (nodeLink == null && Router.isFrontendServed(n)) {
                nodeLink = this.linksByNode.get(this.frontendNode);
            }
            if (nodeLink == null || this.codec == null) {
                this.drop("node" + n + " <- " + object.getClass().getName());
                return true;
            }
            try {
                ProxyCodec.Encoded encoded = this.codec.encode(object);
                byte[] byArray = encoded.payload;
                if (encoded.proxyId == 480 && n >= 1024 && n <= 65500 && this.roa64Client) {
                    byArray = Roa64Quests.reply(this.codec, byArray, encoded.src(), encoded.dst());
                }
                if ((encoded.proxyId == 50 || encoded.proxyId == 368) && n >= 1024 && n <= 65500 && this.roa64Client) {
                    byArray = encoded.proxyId == 50 ? Roa64PlayerObjects.translate(this.codec, byArray, encoded.src(), encoded.dst()) : Roa64PlayerObjects.snapshot(this.codec, byArray, encoded.src(), encoded.dst());
                }
                nodeLink.send(new NodeLink.Frame(encoded.proxyId, 0, encoded.src(), encoded.dst(), byArray));
                ++this.routedRemote;
                String string = "node" + n + " <- " + encoded.proxyId + " " + object.getClass().getName();
                this.count(this.sentByNodeProxy, string);
                this.noteFirst(string, "sent " + new SFGUID(encoded.src()) + " -> " + sFGUID);
            }
            catch (Throwable throwable) {
                ++this.encodeErrors;
                if (this.encodeErrors > 10L) break block18;
                HostBridge.hostLog("router: encode failed for " + object.getClass().getName() + ": " + throwable);
            }
        }
        return true;
    }

    public boolean sendFrame(int n, long l, long l2, byte[] byArray) {
        int n2 = new SFGUID(l2).getNodeID();
        if (n2 == this.ownNode || n2 == 0) {
            this.drop("node" + n2 + " <- type " + n + " (own node, no local receiver)");
            return false;
        }
        NodeLink nodeLink = this.linksByNode.get(n2);
        if (nodeLink == null && this.inbound != null && this.nodeByLink.containsKey(this.inbound) && this.nodeByLink.get(this.inbound) == n2) {
            nodeLink = this.inbound;
        }
        if (nodeLink == null && Router.isFrontendServed(n2)) {
            nodeLink = this.linksByNode.get(this.frontendNode);
        }
        if (nodeLink == null) {
            this.drop("node" + n2 + " <- type " + n);
            return false;
        }
        nodeLink.send(new NodeLink.Frame(n, 0, l, l2, byArray));
        ++this.routedRemote;
        String string = "node" + n2 + " <- " + n + (n == 1 ? " PosData" : (n == 32513 ? " ObjectMove" : (n == 32515 ? " PirateDeck" : " frame")));
        this.count(this.sentByNodeProxy, string);
        this.noteFirst(string, "sent " + new SFGUID(l) + " -> " + new SFGUID(l2));
        return true;
    }

    public synchronized List<Integer> feedNodes() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        if (this.ownNode < 300 || this.ownNode >= 500) {
            return arrayList;
        }
        String string = System.getProperty("dfhost.moveFeedNodes");
        if (string != null) {
            for (String string2 : string.split(",")) {
                if ((string2 = string2.trim()).length() == 0) continue;
                Integer n = Integer.parseInt(string2);
                NodeLink nodeLink = this.linksByNode.get(n);
                if (n == this.ownNode || nodeLink == null || !nodeLink.isConnected()) continue;
                arrayList.add(n);
            }
            return arrayList;
        }
        for (Integer n : this.linksByNode.keySet()) {
            int n2 = n;
            if (n2 == this.ownNode || n2 < 300 || n2 > 499 || !this.linksByNode.get(n).isConnected()) continue;
            arrayList.add(n);
        }
        return arrayList;
    }

    private synchronized void drop(String string) {
        Integer n = this.dropped.get(string);
        this.dropped.put(string, n == null ? 1 : n + 1);
        if (n == null) {
            HostBridge.hostLog("router: no link for " + string + " (dropping; further drops counted)");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onFrame(NodeLink nodeLink, NodeLink.Frame frame) {
        block43: {
            if (frame.proxyId == 0) {
                Router router = this;
                synchronized (router) {
                    ++this.hellosIn;
                }
                int n = new SFGUID(frame.src).getNodeID();
                if (!this.nodeByLink.containsKey(nodeLink)) {
                    this.nodeByLink.put(nodeLink, n);
                    this.linksByNode.put(n, nodeLink);
                    HostBridge.hostLog("router: inbound link identified as node" + n + " (hello frame)");
                } else if (this.nodeByLink.get(nodeLink) != n) {
                    HostBridge.hostLog("router: hello from node" + n + " on a link already identified as node" + this.nodeByLink.get(nodeLink) + " (ignored)");
                }
                return;
            }
            ++this.received;
            if (!this.nodeByLink.containsKey(nodeLink)) {
                int n = new SFGUID(frame.src).getNodeID();
                if (Router.isFrontendServed(n)) {
                    n = this.frontendNode;
                }
                this.nodeByLink.put(nodeLink, n);
                this.linksByNode.put(n, nodeLink);
                HostBridge.hostLog("router: inbound link identified as node" + n);
            }
            if (frame.proxyId == 32514) {
                try {
                    HostBridge.deliverRemoteState(frame.src, frame.payload);
                }
                catch (RuntimeException runtimeException) {
                    HostBridge.hostLog("router: invalid ObjectState: " + runtimeException);
                }
                return;
            }
            if (frame.proxyId == 32513) {
                Integer n = this.nodeByLink.get(nodeLink);
                this.count(this.recvByNodeProxy, "node" + n + " -> " + frame.proxyId + " ObjectMove");
                HostBridge.deliverRemoteMove(frame.src, frame.payload);
                return;
            }
            if (frame.proxyId == 32515) {
                Integer n = this.nodeByLink.get(nodeLink);
                this.count(this.recvByNodeProxy, "node" + n + " -> " + frame.proxyId + " PirateDeck");
                try {
                    PirateDecks.onFrame(frame.payload);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return;
            }
            if (this.codec == null) {
                return;
            }
            if (frame.proxyId == 32545) {
                Integer n = this.nodeByLink.get(nodeLink);
                if (this.roa64Client && n != null && n == this.frontendNode && Guid.node(frame.dst) == this.ownNode && Guid.node(frame.src) >= 1024) {
                    Roa64HarvestRelay.offer(frame);
                }
                return;
            }
            if (frame.proxyId == 32522) {
                try {
                    Integer n = this.nodeByLink.get(nodeLink);
                    PetWorldFrame petWorldFrame = PetWorldFrame.decode(frame.payload);
                    if (this.roa64Client && n != null && PetWorldFrame.permitted(n, this.ownNode, frame.src, frame.dst, petWorldFrame)) {
                        Roa64PetWorldRelay.offer(frame);
                    }
                }
                catch (Exception exception) {
                    HostBridge.hostLog("pets: invalid private world control: " + exception);
                }
                return;
            }
            if (frame.proxyId == 32521) {
                Integer n = this.nodeByLink.get(nodeLink);
                if (this.roa64Client && n != null && Roa64PetCollection.acceptsInternal(n, this.frontendNode, this.ownNode, frame.src, frame.dst)) {
                    Roa64PetRelay.offer(frame);
                }
                return;
            }
            if (frame.proxyId == 32520) {
                Integer n = this.nodeByLink.get(nodeLink);
                if (this.roa64Client && n != null && n == this.frontendNode && Guid.node(frame.dst) == this.ownNode && Guid.node(frame.src) >= 1024 && Guid.os(frame.dst) >= 50000) {
                    Roa64StoreRelay.offer(frame);
                }
                return;
            }
            if (frame.proxyId == 32519) {
                block42: {
                    try {
                        Integer n = this.nodeByLink.get(nodeLink);
                        if (!this.roa64Client || n == null) {
                            throw new IllegalArgumentException("Air control requires an identified RoA server link");
                        }
                        SFMessageBase sFMessageBase = AirControlFrame.decode(frame.payload, frame.src, frame.dst, n, this.ownNode);
                        this.count(this.recvByNodeProxy, "node" + n + " -> AirControl " + sFMessageBase.caC());
                        HostBridge.deliverFromRemote(sFMessageBase);
                    }
                    catch (Exception exception) {
                        ++this.decodeErrors;
                        if (this.decodeErrors > 10L) break block42;
                        HostBridge.hostLog("router: invalid air-control frame: " + exception);
                    }
                }
                return;
            }
            if (frame.proxyId == 32516) {
                Integer n = this.nodeByLink.get(nodeLink);
                if (this.roa64Client && n != null && n == this.frontendNode) {
                    Roa64JournalRelay.offer(frame);
                }
                return;
            }
            try {
                Object object;
                RayContact rayContact = null;
                int n = 0;
                if (frame.proxyId == 32546) {
                    object = this.nodeByLink.get(nodeLink);
                    if (!(RayContact.ENABLED && this.roa64Client && object != null && (Integer)object == this.frontendNode && RayViewTiming.belongsTo(frame.src, frame.dst, Guid.node(frame.src), Guid.os(frame.src), this.ownNode))) {
                        return;
                    }
                    rayContact = RayContact.read(frame.payload);
                    frame = new NodeLink.Frame(474, frame.flags, frame.src, frame.dst, Arrays.copyOfRange(frame.payload, 16, frame.payload.length));
                } else if (frame.proxyId == 32547) {
                    object = this.nodeByLink.get(nodeLink);
                    if (!ArrowReplay.ENABLED || !this.roa64Client || object == null) {
                        return;
                    }
                    n = ArrowViewTiming.delay(frame, (Integer)object, this.frontendNode, this.ownNode);
                    if (n == 0) {
                        return;
                    }
                    frame = ArrowViewTiming.cast(frame);
                }
                object = frame.proxyId == 1 ? PosData.toJwu(this.codec, frame.payload, frame.src, frame.dst) : this.codec.decode(frame.proxyId, frame.payload, 0, frame.payload.length, frame.src, frame.dst);
                Integer n2 = this.nodeByLink.get(nodeLink);
                String string = "node" + n2 + " -> " + frame.proxyId + " " + object.getClass().getName();
                this.count(this.recvByNodeProxy, string);
                this.noteFirst(string, "received " + new SFGUID(frame.src) + " -> " + new SFGUID(frame.dst));
                RayViewTiming.annotate(object, this.roa64Client, frame, n2, this.frontendNode, this.ownNode, n);
                if (rayContact != null) {
                    CastMotion.noteContact(object, rayContact);
                }
                HostBridge.deliverFromRemote(object);
            }
            catch (Throwable throwable) {
                ++this.decodeErrors;
                if (this.decodeErrors > 10L) break block43;
                HostBridge.hostLog("router: decode failed for proxy " + frame.proxyId + ": " + throwable);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onState(NodeLink nodeLink, String string) {
        HostBridge.hostLog("router: link " + nodeLink.name() + " " + string);
        Integer n = this.nodeByLink.get(nodeLink);
        if (string.startsWith("connected") && n != null && (this.helloAll || this.helloNodes.contains(n))) {
            nodeLink.send(new NodeLink.Frame(0, 1, Router.guid(this.ownNode, 0, 0), Router.guid(n, 0, 0), new byte[0]));
            Router router = this;
            synchronized (router) {
                ++this.hellosOut;
            }
            HostBridge.hostLog("router: sent hello (proxy 0) to node" + n + " as node" + this.ownNode);
        }
    }

    public synchronized String report() {
        StringBuilder stringBuilder = new StringBuilder("router: local=" + this.routedLocal + " remote=" + this.routedRemote + " received=" + this.received + " encodeErr=" + this.encodeErrors + " decodeErr=" + this.decodeErrors + " hellosOut=" + this.hellosOut + " hellosIn=" + this.hellosIn + " links=" + this.linksByNode.keySet());
        for (Map.Entry<String, Integer> entry : this.dropped.entrySet()) {
            stringBuilder.append("\n   dropped ").append(entry.getValue()).append("  ").append(entry.getKey());
        }
        stringBuilder.append("\n   frames sent by destination node and proxy id (" + this.sentByNodeProxy.size() + " distinct):");
        for (Map.Entry<String, Number> entry : this.sentByNodeProxy.entrySet()) {
            stringBuilder.append("\n      ").append(entry.getValue()).append("  ").append(entry.getKey());
        }
        stringBuilder.append("\n   frames received by source node and proxy id (" + this.recvByNodeProxy.size() + " distinct):");
        for (Map.Entry<String, Number> entry : this.recvByNodeProxy.entrySet()) {
            stringBuilder.append("\n      ").append(entry.getValue()).append("  ").append(entry.getKey());
        }
        return stringBuilder.toString();
    }
}

