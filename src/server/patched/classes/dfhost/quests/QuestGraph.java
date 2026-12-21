// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.quests;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class QuestGraph {
    public final Map<String, Quest> quests;
    public final Map<String, Actor> actors;
    public final Map<String, ObjectDef> objects;
    public final Map<String, String> creatures;
    public final Map<String, String> creatureColors;

    private QuestGraph(Element element) {
        Object object;
        Object object2;
        if (!element.getTagName().equals("quests") || !"1".equals(element.getAttribute("version"))) {
            throw QuestGraph.bad("Unsupported quest catalog");
        }
        LinkedHashMap<String, Actor> linkedHashMap = new LinkedHashMap<String, Actor>();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        for (Element object3 : QuestGraph.children(element, null)) {
            if (object3.getTagName().equals("npc")) {
                object2 = new Actor(object3);
                if (linkedHashMap.put(((Actor)object2).id, (Actor)object2) == null) continue;
                throw QuestGraph.bad("Duplicate NPC");
            }
            if (object3.getTagName().equals("object") || object3.getTagName().equals("chest") || object3.getTagName().equals("static")) {
                object2 = new ObjectDef(object3);
                if (linkedHashMap2.put(((ObjectDef)object2).id, object2) == null) continue;
                throw QuestGraph.bad("Duplicate object");
            }
            if (object3.getTagName().equals("quest")) {
                object2 = new Quest(object3);
                if (linkedHashMap3.put(((Quest)object2).id, object2) == null) continue;
                throw QuestGraph.bad("Duplicate quest");
            }
            if (object3.getTagName().equals("creature")) {
                object2 = QuestGraph.required(object3, "resource");
                object = QuestGraph.required(object3, "template");
                if (!((String)object2).startsWith("r_Quest Monster ") || !((String)object).startsWith("r_") || ((String)object).startsWith("r_Quest Monster ") || linkedHashMap4.put(object2, (Iterator<Step>)object) != null) {
                    throw QuestGraph.bad("Invalid custom creature template");
                }
                String string = object3.getAttribute("nameColor");
                if (string.isEmpty()) continue;
                if (!string.matches("#[0-9a-fA-F]{6}")) {
                    throw QuestGraph.bad("Invalid creature name colour");
                }
                linkedHashMap5.put(object2, string);
                continue;
            }
            throw QuestGraph.bad("Unknown catalog element: " + object3.getTagName());
        }
        if (linkedHashMap3.size() > 128 || linkedHashMap.size() > 128 || linkedHashMap2.size() > 128 || linkedHashMap4.size() > 128) {
            throw QuestGraph.bad("Catalog exceeds 128 entries per kind");
        }
        for (Quest quest : linkedHashMap3.values()) {
            if (!linkedHashMap.containsKey(quest.giver) || !linkedHashMap.containsKey(quest.turnIn) || !quest.requires.isEmpty() && !linkedHashMap3.containsKey(quest.requires)) {
                throw QuestGraph.bad("Unknown quest NPC or prerequisite");
            }
            object2 = new HashSet<String>();
            object = quest;
            while (object != null && !((Quest)object).requires.isEmpty()) {
                if (!object2.add(((Quest)object).id)) {
                    throw QuestGraph.bad("Quest prerequisite cycle");
                }
                object = (Quest)linkedHashMap3.get(((Quest)object).requires);
            }
            for (Step step : quest.steps) {
                ObjectDef objectDef;
                if (step.kind.equals("talk") && !linkedHashMap.containsKey(step.target)) {
                    throw QuestGraph.bad("Unknown talk target");
                }
                if (!step.actor.isEmpty() && !linkedHashMap.containsKey(step.actor)) {
                    throw QuestGraph.bad("Unknown delivery NPC");
                }
                if (!step.kind.equals("use") && !step.kind.equals("chest") || (objectDef = (ObjectDef)linkedHashMap2.get(step.target)) != null && !objectDef.decorative && (!step.kind.equals("chest") || objectDef.chest)) continue;
                throw QuestGraph.bad("Unknown or non-interactive objective object");
            }
        }
        this.actors = Collections.unmodifiableMap(linkedHashMap);
        this.objects = Collections.unmodifiableMap(linkedHashMap2);
        this.quests = Collections.unmodifiableMap(linkedHashMap3);
        this.creatures = Collections.unmodifiableMap(linkedHashMap4);
        this.creatureColors = Collections.unmodifiableMap(linkedHashMap5);
    }

    public static QuestGraph read(Path path) throws Exception {
        if (Files.size(path) > 0x100000L) {
            throw QuestGraph.bad("Quest catalog exceeds 1 MiB");
        }
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
            QuestGraph questGraph = QuestGraph.read(inputStream);
            return questGraph;
        }
    }

    public Actor actor(String string, String string2, String string3) {
        for (String string4 : new String[]{"guid:" + string3, "resource:" + string2, "name:" + string}) {
            for (Actor actor : this.actors.values()) {
                if (!actor.match.equals(string4)) continue;
                return actor;
            }
        }
        return null;
    }

    public static QuestGraph read(InputStream inputStream) throws Exception {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        documentBuilderFactory.setXIncludeAware(false);
        documentBuilderFactory.setExpandEntityReferences(false);
        return new QuestGraph(documentBuilderFactory.newDocumentBuilder().parse(inputStream).getDocumentElement());
    }

    private static List<Action> actions(Element element) {
        ArrayList<Action> arrayList = new ArrayList<Action>();
        if (element != null) {
            for (Element element2 : QuestGraph.children(element, null)) {
                arrayList.add(new Action(element2));
            }
        }
        if (arrayList.size() > 64) {
            throw QuestGraph.bad("Too many actions");
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static List<Element> children(Element element, String string) {
        ArrayList<Element> arrayList = new ArrayList<Element>();
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || string != null && !((Element)node).getTagName().equals(string)) continue;
            arrayList.add((Element)node);
        }
        return arrayList;
    }

    private static Element child(Element element, String string) {
        List<Element> list = QuestGraph.children(element, string);
        if (list.size() > 1) {
            throw QuestGraph.bad("Duplicate " + string);
        }
        return list.isEmpty() ? null : list.get(0);
    }

    private static String required(Element element, String string) {
        String string2 = element.getAttribute(string).trim();
        if (string2.isEmpty() || string2.length() > 1000 || string2.indexOf(124) >= 0) {
            throw QuestGraph.bad("Invalid " + string);
        }
        return string2;
    }

    public static String id(String string) {
        if (string == null || !string.matches("[a-z][a-z0-9_]{0,31}")) {
            throw QuestGraph.bad("Invalid authored ID");
        }
        return string;
    }

    private static int integer(Element element, String string, int n, int n2, int n3) {
        int n4;
        int n5 = n4 = element.hasAttribute(string) ? Integer.parseInt(element.getAttribute(string)) : n;
        if (n4 < n2 || n4 > n3) {
            throw QuestGraph.bad("Invalid " + string);
        }
        return n4;
    }

    private static float coordinate(Element element, String string) {
        float f;
        float f2 = f = element.hasAttribute(string) ? Float.parseFloat(element.getAttribute(string)) : 0.0f;
        if (!Float.isFinite(f) || Math.abs(f) > 1000000.0f) {
            throw QuestGraph.bad("Invalid coordinate");
        }
        return f;
    }

    private static boolean bool(Element element, String string, boolean bl) {
        String string2 = element.getAttribute(string);
        if (string2.isEmpty()) {
            return bl;
        }
        if (!string2.equals("true") && !string2.equals("false")) {
            throw QuestGraph.bad("Invalid boolean");
        }
        return Boolean.parseBoolean(string2);
    }

    private static String audio(Element element, String string) {
        String string2 = element.getAttribute(string);
        if (!string2.isEmpty() && !string2.matches("[a-f0-9]{64}\\.wav")) {
            throw QuestGraph.bad("Invalid quest audio");
        }
        return string2;
    }

    private static IllegalArgumentException bad(String string) {
        return new IllegalArgumentException(string);
    }

    private QuestGraph() {
        throw new AssertionError();
    }

    public static final class Engine {
        public final QuestGraph graph;
        public final State state;
        private final Effects effects;
        private final Save save;

        public Engine(QuestGraph questGraph, State state, Effects effects, Save save) {
            this.graph = questGraph;
            this.state = state;
            this.effects = effects;
            this.save = save;
        }

        public String status(Quest quest) {
            Progress progress = this.state.records.get(quest.id);
            if (progress != null) {
                return progress.status;
            }
            Progress progress2 = this.state.records.get(quest.requires);
            return quest.requires.isEmpty() || progress2 != null && progress2.status.equals("claimed") ? "available" : "locked";
        }

        public boolean hasOffer(String string) {
            for (Quest quest : this.graph.quests.values()) {
                if (!quest.giver.equals(string) || !this.status(quest).equals("available")) continue;
                return true;
            }
            return false;
        }

        public void accept(Quest quest, String string) throws Exception {
            if (!quest.giver.equals(string) || !this.status(quest).equals("available")) {
                throw QuestGraph.bad("Quest is not available here");
            }
            ArrayList<Action> arrayList = new ArrayList<Action>();
            boolean bl = this.state.acceptedGrants.contains(quest.id);
            for (Action object : quest.onAccept) {
                int action;
                if (!bl || object.kind.equals("portal")) {
                    arrayList.add(object);
                    continue;
                }
                if (!object.kind.equals("item") || !object.target.startsWith("r_Quest Item ") || (action = object.amount - this.effects.count(object.target)) <= 0) continue;
                arrayList.add(new Action(object, action));
            }
            this.effects.preflight(arrayList);
            Progress progress = new Progress();
            progress.status = "pending";
            progress.pending = "accept";
            this.state.records.put(quest.id, progress);
            this.state.acceptedGrants.add(quest.id);
            this.save.write(this.state);
            for (Action action : arrayList) {
                this.effects.apply(action);
            }
            progress.status = "active";
            progress.pending = "";
            this.state.tracked = quest.id;
            this.save.write(this.state);
        }

        public void abandon(Quest quest) throws Exception {
            Progress progress = this.state.records.get(quest.id);
            if (progress == null || !progress.status.equals("active")) {
                throw QuestGraph.bad("Quest cannot be abandoned");
            }
            this.state.records.remove(quest.id);
            if (this.state.tracked.equals(quest.id)) {
                this.state.tracked = "";
            }
            this.save.write(this.state);
        }

        public boolean event(String string, String string2, String string3) throws Exception {
            if (string3 == null || string3.length() > 100 || string3.indexOf(44) >= 0) {
                throw QuestGraph.bad("Invalid event identity");
            }
            boolean bl = false;
            for (Quest quest : this.graph.quests.values()) {
                String string4;
                Progress progress = this.state.records.get(quest.id);
                if (progress == null || !progress.status.equals("active") || progress.step >= quest.steps.size()) continue;
                Step step = quest.steps.get(progress.step);
                if (!step.kind.equals(string) || !this.effects.matches(step.target, string2) || !progress.seen.add(string4 = progress.step + ":" + string3)) continue;
                if (progress.seen.size() > 128) {
                    progress.seen.remove(progress.seen.iterator().next());
                }
                ++progress.count;
                if (progress.count >= step.count) {
                    ++progress.step;
                    progress.count = 0;
                }
                bl = true;
            }
            if (bl) {
                this.save.write(this.state);
            }
            return bl;
        }

        public int count(Quest quest) {
            Progress progress = this.state.records.get(quest.id);
            if (progress == null) {
                return 0;
            }
            if (progress.step >= quest.steps.size()) {
                return 1;
            }
            Step step = quest.steps.get(progress.step);
            return step.kind.equals("deliver") || step.kind.equals("collect") || step.kind.equals("gather") ? Math.min(step.count, this.effects.count(step.target)) : progress.count;
        }

        public boolean observe(float f, float f2, float f3) throws Exception {
            if (!Float.isFinite(f + f2 + f3)) {
                return false;
            }
            boolean bl = false;
            block0: for (Quest quest : this.graph.quests.values()) {
                Progress progress = this.state.records.get(quest.id);
                if (progress == null || !progress.status.equals("active")) continue;
                while (progress.step < quest.steps.size()) {
                    boolean bl2;
                    Step step = quest.steps.get(progress.step);
                    boolean bl3 = step.kind.equals("location") && Math.pow(f - step.x, 2.0) + Math.pow(f2 - step.y, 2.0) + Math.pow(f3 - step.z, 2.0) <= (double)(step.radius * step.radius);
                    boolean bl4 = bl2 = (step.kind.equals("collect") || step.kind.equals("gather")) && this.effects.count(step.target) >= step.count;
                    if (!bl3 && !bl2) continue block0;
                    ++progress.step;
                    progress.count = 0;
                    bl = true;
                }
            }
            if (bl) {
                this.save.write(this.state);
            }
            return bl;
        }

        public void handIn(Quest quest, String string) throws Exception {
            Progress progress = this.state.records.get(quest.id);
            if (progress == null || !progress.status.equals("active")) {
                throw QuestGraph.bad("Quest is not active");
            }
            if (progress.step < quest.steps.size()) {
                String object;
                Step step = quest.steps.get(progress.step);
                String string2 = object = step.actor.isEmpty() ? quest.turnIn : step.actor;
                if (!object.equals(string) || !Arrays.asList("deliver", "collect", "gather").contains(step.kind) || this.effects.count(step.target) < step.count) {
                    throw QuestGraph.bad("Finish the current objective first");
                }
                if (progress.step == quest.steps.size() - 1 && quest.turnIn.equals(string)) {
                    this.effects.preflight(quest.rewards);
                }
                progress.status = "pending";
                progress.pending = "step:" + progress.step;
                this.save.write(this.state);
                if (step.consume) {
                    this.effects.take(step.target, step.count);
                }
                ++progress.step;
                progress.count = 0;
                progress.status = "active";
                progress.pending = "";
                this.save.write(this.state);
                if (progress.step < quest.steps.size()) {
                    return;
                }
            }
            if (!quest.turnIn.equals(string)) {
                return;
            }
            this.effects.preflight(quest.rewards);
            progress.status = "pending";
            progress.pending = "reward";
            this.save.write(this.state);
            for (Action action : quest.rewards) {
                this.effects.apply(action);
            }
            progress.status = "claimed";
            progress.pending = "";
            this.save.write(this.state);
        }

        public void unlock(ObjectDef objectDef, long l, ChestStock chestStock) throws Exception {
            if (!objectDef.chest || this.state.chestPending.contains(objectDef.id)) {
                throw QuestGraph.bad("Chest needs administrator recovery");
            }
            if (!objectDef.key.isEmpty() && this.effects.count(objectDef.key) < objectDef.keyCount) {
                throw QuestGraph.bad("This chest requires its key in your backpack.");
            }
            chestStock.prepare(objectDef.loot);
            this.state.chestPending.add(objectDef.id);
            this.save.write(this.state);
            if (objectDef.consumeKey && !objectDef.key.isEmpty()) {
                this.effects.take(objectDef.key, objectDef.keyCount);
            }
            this.state.chestPending.remove(objectDef.id);
            this.save.write(this.state);
            this.event("chest", objectDef.id, Long.toString(l));
        }
    }

    public static final class State {
        public String tracked = "";
        public final Set<String> acceptedGrants = new HashSet<String>();
        public final Set<Integer> attributes = new LinkedHashSet<Integer>();
        private final Map<Integer, Integer> vitalBonuses = new HashMap<Integer, Integer>();
        public final Map<String, Progress> records = new LinkedHashMap<String, Progress>();
        public final Map<String, Long> chestReady = new LinkedHashMap<String, Long>();
        public final Set<String> chestPending = new HashSet<String>();

        public int vitalBonus(int n) {
            return this.vitalBonuses.getOrDefault(n, 0);
        }

        public void addVitalBonus(int n, int n2) {
            if (n != 354 && n != 386 && n != 402 || n2 <= 0) {
                throw QuestGraph.bad("Invalid quest vital bonus");
            }
            this.vitalBonuses.put(n, Math.addExact(this.vitalBonus(n), n2));
        }

        public Properties encode() {
            Properties properties = new Properties();
            properties.setProperty("version", "1");
            properties.setProperty("tracked", this.tracked);
            for (String object : this.acceptedGrants) {
                properties.setProperty("accepted." + object, "true");
            }
            for (Integer n : this.attributes) {
                properties.setProperty("attribute." + n, "true");
            }
            for (Map.Entry entry : this.vitalBonuses.entrySet()) {
                properties.setProperty("vital." + entry.getKey(), ((Integer)entry.getValue()).toString());
            }
            for (Map.Entry entry : this.records.entrySet()) {
                String string = "q." + (String)entry.getKey() + ".";
                Progress progress = (Progress)entry.getValue();
                properties.setProperty(string + "status", progress.status);
                properties.setProperty(string + "pending", progress.pending);
                properties.setProperty(string + "step", "" + progress.step);
                properties.setProperty(string + "count", "" + progress.count);
                properties.setProperty(string + "seen", String.join((CharSequence)",", progress.seen));
            }
            for (Map.Entry entry : this.chestReady.entrySet()) {
                properties.setProperty("chest." + (String)entry.getKey(), "" + entry.getValue());
            }
            for (String string : this.chestPending) {
                properties.setProperty("pendingChest." + string, "true");
            }
            return properties;
        }

        public static State decode(Properties properties, QuestGraph questGraph) {
            if (!"1".equals(properties.getProperty("version"))) {
                throw QuestGraph.bad("Unsupported quest save");
            }
            State state = new State();
            state.tracked = properties.getProperty("tracked", "");
            if (!state.tracked.isEmpty() && !questGraph.quests.containsKey(state.tracked)) {
                state.tracked = "";
            }
            for (String object : properties.stringPropertyNames()) {
                if (!object.startsWith("accepted.")) continue;
                state.acceptedGrants.add(QuestGraph.id(object.substring(9)));
            }
            for (String string : properties.stringPropertyNames()) {
                if (!string.startsWith("attribute.")) continue;
                int n = Integer.parseInt(string.substring(10));
                if (!Arrays.asList(160, 176, 192, 208, 224, 240, 354, 402, 386, 1296).contains(n)) {
                    throw QuestGraph.bad("Invalid reward attribute");
                }
                state.attributes.add(n);
            }
            for (String string : properties.stringPropertyNames()) {
                if (!string.startsWith("vital.")) continue;
                state.addVitalBonus(Integer.parseInt(string.substring(6)), Integer.parseInt(properties.getProperty(string)));
            }
            for (Quest quest : questGraph.quests.values()) {
                String string = "q." + quest.id + ".";
                String string2 = properties.getProperty(string + "status");
                if (string2 == null) continue;
                if (!Arrays.asList("active", "claimed", "pending").contains(string2)) {
                    throw QuestGraph.bad("Invalid quest status");
                }
                Progress progress = new Progress();
                progress.status = string2;
                progress.pending = properties.getProperty(string + "pending", "");
                progress.step = Integer.parseInt(properties.getProperty(string + "step"));
                progress.count = Integer.parseInt(properties.getProperty(string + "count"));
                if (progress.step < 0 || progress.count < 0) {
                    throw QuestGraph.bad("Invalid saved progress");
                }
                progress.step = Math.min(progress.step, quest.steps.size());
                progress.count = progress.step < quest.steps.size() ? Math.min(progress.count, quest.steps.get((int)progress.step).count) : 0;
                String string3 = properties.getProperty(string + "seen", "");
                if (string3.length() > 16384) {
                    throw QuestGraph.bad("Oversize objective replay history");
                }
                if (!string3.isEmpty()) {
                    progress.seen.addAll(Arrays.asList(string3.split(",")));
                }
                if (progress.seen.size() > 128) {
                    throw QuestGraph.bad("Oversize objective history");
                }
                state.records.put(quest.id, progress);
            }
            for (String string : properties.stringPropertyNames()) {
                if (string.startsWith("chest.")) {
                    state.chestReady.put(QuestGraph.id(string.substring(6)), Long.parseLong(properties.getProperty(string)));
                    continue;
                }
                if (!string.startsWith("pendingChest.")) continue;
                state.chestPending.add(QuestGraph.id(string.substring(13)));
            }
            return state;
        }
    }

    public static final class Progress {
        public String status = "active";
        public String pending = "";
        public int step;
        public int count;
        public final LinkedHashSet<String> seen = new LinkedHashSet();
    }

    public static interface ChestStock {
        public void prepare(List<Action> var1) throws Exception;
    }

    public static interface Save {
        public void write(State var1) throws Exception;
    }

    public static interface Effects {
        public int count(String var1);

        public boolean matches(String var1, String var2);

        public void preflight(List<Action> var1) throws Exception;

        public void take(String var1, int var2) throws Exception;

        public void apply(Action var1) throws Exception;
    }

    public static final class Quest {
        public final String id;
        public final String title;
        public final String description;
        public final String giver;
        public final String turnIn;
        public final String requires;
        public final String offer;
        public final String progress;
        public final String complete;
        public final String offerAudio;
        public final String completeAudio;
        public final List<Step> steps;
        public final List<Action> onAccept;
        public final List<Action> rewards;

        Quest(Element element) {
            this.id = QuestGraph.id(element.getAttribute("id"));
            this.title = QuestGraph.required(element, "title");
            this.description = QuestGraph.required(element, "description");
            this.giver = QuestGraph.id(element.getAttribute("giver"));
            this.turnIn = element.hasAttribute("turnIn") ? QuestGraph.id(element.getAttribute("turnIn")) : this.giver;
            this.requires = element.getAttribute("requires");
            this.offer = element.getAttribute("offer");
            this.progress = element.getAttribute("progress");
            this.complete = element.getAttribute("complete");
            this.offerAudio = QuestGraph.audio(element, "offerAudio");
            this.completeAudio = QuestGraph.audio(element, "completeAudio");
            if (this.offer.length() > 1000 || this.progress.length() > 1000 || this.complete.length() > 1000) {
                throw QuestGraph.bad("Dialogue exceeds 1000 characters");
            }
            ArrayList<Step> arrayList = new ArrayList<Step>();
            for (Element element2 : QuestGraph.children(element, "step")) {
                arrayList.add(new Step(element2));
            }
            if (arrayList.isEmpty() || arrayList.size() > 32) {
                throw QuestGraph.bad("A quest requires 1-32 steps");
            }
            this.steps = Collections.unmodifiableList(arrayList);
            this.onAccept = QuestGraph.actions(QuestGraph.child(element, "onAccept"));
            this.rewards = QuestGraph.actions(QuestGraph.child(element, "rewards"));
        }
    }

    public static final class Step {
        public final String kind;
        public final String target;
        public final String actor;
        public final String caption;
        public final int count;
        public final boolean consume;
        public final float x;
        public final float y;
        public final float z;
        public final float radius;

        Step(Element element) {
            this.kind = QuestGraph.required(element, "kind");
            this.target = QuestGraph.required(element, "target");
            this.actor = element.getAttribute("actor");
            this.caption = QuestGraph.required(element, "caption");
            if (this.caption.length() > 300) {
                throw QuestGraph.bad("Objective caption exceeds 300 characters");
            }
            if (!Arrays.asList("kill", "deliver", "collect", "gather", "location", "talk", "use", "chest").contains(this.kind)) {
                throw QuestGraph.bad("Unsupported objective");
            }
            this.count = QuestGraph.integer(element, "count", 1, 1, 1000000);
            this.consume = QuestGraph.bool(element, "consume", this.kind.equals("deliver"));
            if (this.consume && !this.kind.equals("deliver")) {
                throw QuestGraph.bad("Only delivery steps consume objective items");
            }
            this.x = QuestGraph.coordinate(element, "x");
            this.y = QuestGraph.coordinate(element, "y");
            this.z = QuestGraph.coordinate(element, "z");
            float f = this.radius = element.hasAttribute("radius") ? Float.parseFloat(element.getAttribute("radius")) : 8.0f;
            if (!Float.isFinite(this.radius) || this.radius < 1.0f || this.radius > 200.0f) {
                throw QuestGraph.bad("Invalid location radius");
            }
        }
    }

    public static final class ObjectDef {
        public final String id;
        public final String name;
        public final String model;
        public final String key;
        public final String solidModel;
        public final int keyCount;
        public final int seconds;
        public final boolean consumeKey;
        public final boolean chest;
        public final boolean decorative;
        public final boolean animated;
        public final float x;
        public final float y;
        public final float z;
        public final float facing;
        public final List<Action> loot;
        public final List<float[]> furnaces;

        ObjectDef(Element element) {
            this.id = QuestGraph.id(element.getAttribute("id"));
            this.name = QuestGraph.required(element, "name");
            this.model = QuestGraph.required(element, "model");
            if (this.model.contains("..") || this.model.startsWith("/") || !this.model.endsWith(".xml")) {
                throw QuestGraph.bad("Invalid object model");
            }
            this.chest = element.getTagName().equals("chest");
            this.decorative = element.getTagName().equals("static");
            this.animated = QuestGraph.bool(element, "animated", false);
            if (this.animated && !this.decorative) {
                throw QuestGraph.bad("Animated models must be decorative props");
            }
            this.solidModel = element.getAttribute("solidModel");
            if (!(this.solidModel.isEmpty() || this.animated && this.solidModel.matches("xml/prop/imported/imported_model_[a-f0-9]{12}_solid\\.xml"))) {
                throw QuestGraph.bad("Invalid animated object's static collider");
            }
            this.key = element.getAttribute("key");
            this.keyCount = QuestGraph.integer(element, "keyCount", 1, 1, 1000000);
            this.consumeKey = QuestGraph.bool(element, "consumeKey", true);
            this.seconds = QuestGraph.integer(element, "respawn", 60, 1, 86400);
            this.x = QuestGraph.coordinate(element, "x");
            this.y = QuestGraph.coordinate(element, "y");
            this.z = QuestGraph.coordinate(element, "z");
            this.loot = QuestGraph.actions(QuestGraph.child(element, "loot"));
            float f = this.facing = element.hasAttribute("facing") ? QuestGraph.coordinate(element, "facing") : 0.0f;
            if (Math.abs(this.facing) > 360.0f) {
                throw QuestGraph.bad("Invalid object facing");
            }
            ArrayList<float[]> arrayList = new ArrayList<float[]>();
            NodeList nodeList = element.getElementsByTagName("furnace");
            if (nodeList.getLength() > 2 || nodeList.getLength() > 0 && !this.animated) {
                throw QuestGraph.bad("Invalid furnace attachment");
            }
            for (int i = 0; i < nodeList.getLength(); ++i) {
                float[] fArray;
                Element object = (Element)nodeList.item(i);
                for (float f2 : fArray = new float[]{QuestGraph.coordinate(object, "x"), QuestGraph.coordinate(object, "y"), QuestGraph.coordinate(object, "z")}) {
                    if (!(Math.abs(f2) > 16.0f)) continue;
                    throw QuestGraph.bad("Furnace attachment outside model bounds");
                }
                arrayList.add(fArray);
            }
            this.furnaces = Collections.unmodifiableList(arrayList);
            for (Action action : this.loot) {
                if (action.kind.equals("item")) continue;
                throw QuestGraph.bad("Chest loot must consist of items");
            }
            if (!(this.chest || this.key.isEmpty() && this.loot.isEmpty())) {
                throw QuestGraph.bad("Only chests have keys/loot");
            }
        }
    }

    public static final class Actor {
        public final String id;
        public final String name;
        public final String title;
        public final String nameColor;
        public final String match;
        public final String model;
        public final String idle;
        public final String idleAudio;
        public final int nameSize;
        public final float x;
        public final float y;
        public final float z;

        Actor(Element element) {
            this.id = QuestGraph.id(element.getAttribute("id"));
            this.name = QuestGraph.required(element, "name");
            this.title = element.getAttribute("title");
            this.match = QuestGraph.required(element, "match");
            this.model = element.getAttribute("model");
            this.idle = element.getAttribute("idle");
            this.idleAudio = QuestGraph.audio(element, "idleAudio");
            this.nameColor = element.getAttribute("nameColor");
            if (!this.nameColor.isEmpty() && !this.nameColor.matches("#[0-9a-fA-F]{6}")) {
                throw QuestGraph.bad("Invalid NPC name colour");
            }
            this.nameSize = QuestGraph.integer(element, "nameSize", 0, 0, 40);
            if (this.nameSize != 0 && this.nameSize < 10) {
                throw QuestGraph.bad("Invalid NPC name size");
            }
            if (this.name.length() > 64 || this.title.length() > 64 || this.title.indexOf(10) >= 0 || this.title.indexOf(13) >= 0 || this.match.length() > 256) {
                throw QuestGraph.bad("NPC name, title or binding is invalid");
            }
            this.x = QuestGraph.coordinate(element, "x");
            this.y = QuestGraph.coordinate(element, "y");
            this.z = QuestGraph.coordinate(element, "z");
        }
    }

    public static final class Action {
        public final String kind;
        public final String target;
        public final String label;
        public final int amount;
        public final int seconds;
        public final int returnSeconds;
        public final boolean twoWay;
        public final String side;
        public final float offset;
        public final float x;
        public final float y;
        public final float z;

        Action(Element element) {
            this.kind = element.getTagName();
            this.target = element.getAttribute("target");
            this.label = element.getAttribute("label");
            if (!Arrays.asList("item", "stat", "vital", "skill", "credits", "meditation", "alignment", "standing", "xp", "portal").contains(this.kind)) {
                throw QuestGraph.bad("Unknown action: " + this.kind);
            }
            this.amount = QuestGraph.integer(element, "amount", 1, this.kind.equals("alignment") ? -2000 : 1, 1000000);
            this.seconds = QuestGraph.integer(element, "seconds", 60, 1, 86400);
            this.x = QuestGraph.coordinate(element, "x");
            this.y = QuestGraph.coordinate(element, "y");
            this.z = QuestGraph.coordinate(element, "z");
            this.twoWay = QuestGraph.bool(element, "twoWay", false);
            this.returnSeconds = QuestGraph.integer(element, "returnSeconds", 600, 1, 86400);
            this.side = element.hasAttribute("side") ? element.getAttribute("side") : "auto";
            float f = this.offset = element.hasAttribute("offset") ? QuestGraph.coordinate(element, "offset") : 2.0f;
            if (!Arrays.asList("auto", "left", "right").contains(this.side) || this.offset < 2.0f || this.offset > 20.0f) {
                throw QuestGraph.bad("Choose a portal side and distance between 2 and 20 metres");
            }
            if (Arrays.asList("item", "stat", "vital", "skill").contains(this.kind) && this.target.isEmpty()) {
                throw QuestGraph.bad("Action target is required");
            }
            if (this.kind.equals("stat") && !Arrays.asList("strength", "vitality", "dexterity", "quickness", "intelligence", "wisdom").contains(this.target)) {
                throw QuestGraph.bad("Unknown base stat");
            }
            if (this.kind.equals("vital") && !Arrays.asList("health", "stamina", "mana").contains(this.target)) {
                throw QuestGraph.bad("Unknown base vital");
            }
            if (this.kind.equals("portal") && (this.label.isEmpty() || this.label.length() > 64 || this.label.indexOf(124) >= 0)) {
                throw QuestGraph.bad("A portal needs a valid label");
            }
        }

        private Action(Action action, int n) {
            this.kind = action.kind;
            this.target = action.target;
            this.label = action.label;
            this.amount = n;
            this.seconds = action.seconds;
            this.twoWay = action.twoWay;
            this.returnSeconds = action.returnSeconds;
            this.side = action.side;
            this.offset = action.offset;
            this.x = action.x;
            this.y = action.y;
            this.z = action.z;
        }

        public int attributeId() {
            if (this.kind.equals("alignment")) {
                return 1296;
            }
            if (this.kind.equals("stat") || this.kind.equals("vital")) {
                switch (this.target) {
                    case "strength": {
                        return 208;
                    }
                    case "vitality": {
                        return 224;
                    }
                    case "dexterity": {
                        return 160;
                    }
                    case "quickness": {
                        return 192;
                    }
                    case "intelligence": {
                        return 176;
                    }
                    case "wisdom": {
                        return 240;
                    }
                    case "health": {
                        return 354;
                    }
                    case "stamina": {
                        return 402;
                    }
                    case "mana": {
                        return 386;
                    }
                }
            }
            throw QuestGraph.bad("Action has no character attribute: " + this.kind);
        }
    }
}

