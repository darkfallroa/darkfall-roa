package dfhost.services;

import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;





final class DataFiles {
    final File root;
    private final File authored;
    private final Map<String, File> cache = new HashMap<String, File>();
    private Map<String, TreeEntry> tree;

    static final class TreeEntry {
        final String name; final int type; final String mesh; final boolean hasResourceFile;
        TreeEntry(String name, int type, String mesh, boolean hasResourceFile) {
            this.name = name; this.type = type; this.mesh = mesh; this.hasResourceFile = hasResourceFile;
        }
    }

    DataFiles(String root) {
        this.root = new File(root);
        String overlay = System.getProperty("dfhost.dataOverlay", "").trim();
        try { authored = overlay.isEmpty() ? null : new File(overlay).getCanonicalFile(); }
        catch (java.io.IOException error) { throw new IllegalArgumentException("Cannot resolve authored data overlay", error); }
    }

    static String norm(String name) {
        if (name == null) return null;
        String n = name.trim().replace('\\', '/');
        while (n.contains("//")) n = n.replace("//", "/");
        while (n.startsWith("./")) n = n.substring(2);
        if (n.toLowerCase(Locale.ROOT).startsWith("dfdata/")) n = n.substring(7);
        while (n.startsWith("/")) n = n.substring(1);
        return n;
    }


    synchronized File find(String relative) {
        String n = norm(relative);
        if (n == null || n.length() == 0) return null;
        String key = n.toLowerCase(Locale.ROOT);
        if (cache.containsKey(key)) return cache.get(key);
        if (authored != null) {
            try {
                File replacement = new File(authored, n).getCanonicalFile();
                if (!replacement.getPath().startsWith(authored.getPath() + File.separator))
                    throw new IllegalArgumentException("Asset path escapes authored data overlay");
                if (replacement.isFile()) { cache.put(key, replacement); return replacement; }
            } catch (java.io.IOException error) { throw new IllegalArgumentException("Cannot resolve authored asset", error); }
        }
        File f = new File(root, n);
        File hit = f.isFile() ? f : null;
        cache.put(key, hit);
        return hit;
    }


    File navMesh(String fileName) {
        if (fileName == null || fileName.length() == 0) return null;
        String n = norm(fileName);
        if(n.matches("worldedit_[0-9a-f]{24}")){
            String state=System.getProperty("dfhost.worldEdit.file");
            if(state==null)return null;
            File file=new File(new File(new File(state).getAbsoluteFile().getParentFile(),"world_edit_navigation"),n);
            return file.isFile()?file:null;
        }


        if (n.toLowerCase(Locale.ROOT).startsWith("pathgraphs/")) {
            File f = find(n);
            return f != null ? f : generated(n.substring("pathgraphs/".length()));
        }
        File f = find("pathgraphs/" + n);
        return f != null ? f : generated(n);
    }





    static final File NAVMESH_OVERLAY = navmeshOverlay();
    private static File navmeshOverlay() {
        String v = System.getProperty("dfhost.navmeshOverlay", "").trim();
        if (v.length() == 0 || v.equalsIgnoreCase("off") || v.equalsIgnoreCase("none") || v.equalsIgnoreCase("false")) return null;
        File f = new File(v);
        return f.isDirectory() ? f : null;
    }
    private final Map<String, File> overlayCache = new HashMap<String, File>();
    private synchronized File generated(String name) {
        if (NAVMESH_OVERLAY != null && name.indexOf('/') < 0 && name.indexOf("..") < 0) {
            String key = name.toLowerCase(Locale.ROOT);
            File hit;
            if (overlayCache.containsKey(key)) hit = overlayCache.get(key);
            else { File f = new File(NAVMESH_OVERLAY, name); hit = f.isFile() ? f : null; overlayCache.put(key, hit); }
            if (hit != null) return hit;
        }
        return find("pathgraphs_generated/" + name);
    }






    File resource(String name) {
        String n = norm(name);
        if (n == null || n.length() == 0) return null;
        String[] candidates = {
            "xml/" + n,
            n,
            "xml-files/" + n,
            "xml-files/object/" + n,
            "xml-files/server/resource/" + n,
            "xml-files/client/resource/" + n,
            "xml-files/server/resource/" + n + ".xml",
            "xml-files/client/resource/" + n + ".xml",
            "xml-files/object/" + n + ".xml",
        };
        for (String c : candidates) {
            File f = find(c);
            if (f != null) return f;
        }
        return null;
    }


    File level(String name) {
        String n = norm(name);
        if (n == null || n.length() == 0) return null;
        File f = find(n);
        if (f == null) f = find("level/" + n);
        return f;
    }


    synchronized TreeEntry treeEntry(String resourceName) {
        if (resourceName == null) return null;
        if (tree == null) tree = loadTree();
        return tree.get(resourceName.trim().toLowerCase(Locale.ROOT));
    }

    synchronized int treeSize() { if (tree == null) tree = loadTree(); return tree.size(); }


    private final Map<Integer, Integer> parents = new HashMap<Integer, Integer>();


    synchronized boolean treeDescends(int type, int ancestor) {
        if (tree == null) tree = loadTree();
        Integer t = type;
        for (int i = 0; t != null && i < 64; i++) { if (t.intValue() == ancestor) return true; t = parents.get(t); }
        return false;
    }

    private Map<String, TreeEntry> loadTree() {
        final Map<String, TreeEntry> m = new HashMap<String, TreeEntry>();
        File f = find("xml-files/gamelogicinfo/resourcetree.xml");
        if (f == null) return m;
        try {
            SAXParser p = SAXParserFactory.newInstance().newSAXParser();
            p.parse(f, new DefaultHandler() {


                final java.util.ArrayDeque<String[]> stack = new java.util.ArrayDeque<String[]>();
                String field;
                @Override public void startElement(String uri, String ln, String q, Attributes a) {
                    if ("SFListItem".equals(q)) { flushTop(); stack.push(new String[4]); field = null; return; }
                    if ("SFName".equals(q) || "SFValue".equals(q) || "SFMeshFileName".equals(q) || "SFHasResourceFile".equals(q)) { field = q; return; }
                    String v = a.getValue("Value");
                    if (field != null && v != null && !stack.isEmpty()) {
                        String[] cur = stack.peek();
                        if ("SFName".equals(field) && cur[0] == null) cur[0] = v;
                        else if ("SFValue".equals(field) && cur[1] == null) cur[1] = v;
                        else if ("SFMeshFileName".equals(field) && cur[2] == null) cur[2] = v;
                        else if ("SFHasResourceFile".equals(field) && cur[3] == null) cur[3] = v;
                    }
                }
                @Override public void endElement(String uri, String ln, String q) {
                    if ("SFListItem".equals(q)) { flushTop(); if (!stack.isEmpty()) stack.pop(); }
                    else if (q.equals(field)) field = null;
                }
                private void flushTop() {
                    if (stack.isEmpty()) return;
                    String[] cur = stack.peek();
                    if (cur[0] == null || cur[1] == null) return;
                    String key = cur[0].toLowerCase(Locale.ROOT);
                    if (!m.containsKey(key)) {
                        int type;
                        try { type = Integer.parseInt(cur[1].trim()); } catch (NumberFormatException e) { type = -1; }
                        m.put(key, new TreeEntry(cur[0], type, cur[2], "true".equalsIgnoreCase(cur[3])));

                        java.util.Iterator<String[]> it = stack.iterator(); it.next();
                        if (type >= 0 && it.hasNext()) { String[] par = it.next();
                            try { if (par[1] != null) parents.put(type, Integer.parseInt(par[1].trim())); } catch (NumberFormatException ignored) { } }
                    }
                }
            });
        } catch (Throwable e) {
            dfhost.HostBridge.hostLog("services: resourcetree parse failed: " + e);
        }
        return m;
    }
}
