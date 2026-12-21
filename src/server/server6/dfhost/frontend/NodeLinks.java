package dfhost.frontend;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

import dfhost.cluster.NodeLink;















public final class NodeLinks implements NodeLink.Listener {

    public interface Sink {
        void onNodeFrame(int fromNode, NodeLink link, NodeLink.Frame f);

        void log(String msg);
    }

    private final int ownNode;
    private final Sink sink;
    private final Map<Integer, NodeLink> byNode = new ConcurrentHashMap<Integer, NodeLink>();
    private final Map<NodeLink, Integer> nodeOf = new ConcurrentHashMap<NodeLink, Integer>();
    private final List<NodeLink> all = new ArrayList<NodeLink>();

    public NodeLinks(int ownNode, String peers, String listen, Sink sink) {
        this.ownNode = ownNode;
        this.sink = sink;
        if (peers != null) {
            for (String p : peers.split(",")) {
                p = p.trim();
                if (p.length() == 0) {
                    continue;
                }
                String[] kv = p.split("=");
                String[] hp = kv[1].split(":");
                int node = Integer.parseInt(kv[0].trim());
                NodeLink l = NodeLink.connect("node" + node, hp[0].trim(), Integer.parseInt(hp[1].trim()), this);
                register(node, l);
            }
        }
        if (listen != null) {
            for (String p : listen.split(",")) {
                p = p.trim();
                if (p.length() == 0) {
                    continue;
                }
                int at = p.indexOf('@');
                int port = Integer.parseInt(at < 0 ? p : p.substring(at + 1).trim());
                NodeLink l = NodeLink.listen("in:" + port, port, this);
                synchronized (all) {
                    all.add(l);
                }
                if (at > 0) {
                    register(Integer.parseInt(p.substring(0, at).trim()), l);
                }
            }
        }
    }

    private void register(int node, NodeLink l) {
        byNode.put(node, l);
        nodeOf.put(l, node);
        synchronized (all) {
            if (!all.contains(l)) {
                all.add(l);
            }
        }
    }

    public boolean hasLink(int node) {
        return byNode.containsKey(node);
    }

    public boolean isConnected(int node) {
        NodeLink l = byNode.get(node);
        return l != null && l.isConnected();
    }


    public boolean send(int node, NodeLink.Frame f) {
        NodeLink l = byNode.get(node);
        if (l == null) {
            return false;
        }
        l.send(f);
        return true;
    }

    public Integer nodeOf(NodeLink l) {
        return nodeOf.get(l);
    }


    public NodeLink link(int node) {
        return byNode.get(node);
    }


    public List<Integer> connectedNodes() {
        List<Integer> l = new ArrayList<Integer>();
        for (Map.Entry<Integer, NodeLink> e : new TreeMap<Integer, NodeLink>(byNode).entrySet()) {
            if (e.getValue().isConnected()) {
                l.add(e.getKey());
            }
        }
        return l;
    }


    public boolean awaitConnected(int node, long timeoutMs) throws InterruptedException {
        long end = System.currentTimeMillis() + timeoutMs;
        while (!isConnected(node)) {
            if (System.currentTimeMillis() >= end) {
                return false;
            }
            Thread.sleep(20);
        }
        return true;
    }

    public void close() {
        synchronized (all) {
            for (NodeLink l : all) {
                l.close();
            }
        }
    }

    public String report() {
        StringBuilder sb = new StringBuilder();
        Map<Integer, NodeLink> sorted = new TreeMap<Integer, NodeLink>(byNode);
        for (Map.Entry<Integer, NodeLink> e : sorted.entrySet()) {
            NodeLink l = e.getValue();
            sb.append(sb.length() == 0 ? "" : ", ").append("node").append(e.getKey()).append(l.isConnected() ? " up" : " down")
                    .append(" in=").append(l.framesIn).append(" out=").append(l.framesOut);
        }
        return sb.length() == 0 ? "no node links" : sb.toString();
    }



    public void onFrame(NodeLink link, NodeLink.Frame f) {
        Integer from = nodeOf.get(link);
        if (from == null) {
            int src = Guid.node(f.src);

            if (src != 0 && src != ownNode && !Guid.isClientNode(src) && !Guid.isPseudoNode(src)) {
                register(src, link);
                from = src;
                sink.log("node link " + link.name() + " identified as node" + src);
            }
        }
        sink.onNodeFrame(from == null ? -1 : from, link, f);
    }

    private final Map<NodeLink, String> lastState = new ConcurrentHashMap<NodeLink, String>();

    public void onState(NodeLink link, String state) {

        String prev = lastState.get(link);
        if (state.equals(prev) || (prev != null && prev.startsWith("link down") && state.startsWith("connecting"))) {
            return;
        }
        lastState.put(link, state);
        Integer n = nodeOf.get(link);
        sink.log("node link " + link.name() + (n == null ? "" : " (node" + n + ")") + ": " + state);
    }
}
