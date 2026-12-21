




import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

public final class DfCommandLevels {
    public static final int SUPPORT = 1, GM = 15, ADMIN = 16;

    static final String DEFAULT = ""
        + "gm_teleport_to_player = Support\n"
        + "gm_teleport_to_position = Support\n"
        + "gm_teleport_to_coord = Support\n"
        + "gm_teleport_to_tile = Support\n"
        + "gm_teleport_to_city = Support\n"
        + "gm_quick_teleport_to_player = Support\n"
        + "gm_quick_teleport_to_position = Support\n"
        + "gm_quick_teleport_to_coord = Support\n"
        + "gm_quick_teleport_to_tile = Support\n"
        + "gm_quick_teleport_to_city = Support\n"
        + "gm_jump = Support\n"
        + "gm_list_players = Support\n"
        + "gm_player_bindstone = Support\n"
        + "gm_player_item_list = Support\n"
        + "gm_inventory_query_player = Support\n"
        + "gm_inventory_list_player = Support\n"
        + "gm_inventory_query_clan = Support\n"
        + "gm_inventory_list_clan = Support\n"
        + "gm_clan_info = Support\n"
        + "gm_clan_members = Support\n"
        + "gm_clan_relations = Support\n"
        + "gm_clan_holdings = Support\n"
        + "gm_clancity_owner = Support\n"
        + "gm_clancity_history = Support\n"
        + "gm_clancity_bindstone = Support\n"
        + "gm_seafortress_info = Support\n"
        + "action_revive = Support\n"
        + "spawn_monster = GM\n"
        + "spawn_monsters = GM\n"
        + "spawn_wildlife = GM\n"
        + "gm_godmode = GM\n"
        + "gm_invisibility = GM\n"
        + "spawn_resource = GM\n"
        + "spawn_resource_mesh = GM\n"
        + "spawn_corpse = GM\n"
        + "skill_add_all = GM\n"
        + "skill_set_level_for_all = GM\n"
        + "attribute_set_vitalstats = GM\n"
        + "attribute_set_vitalstats_max = GM\n"
        + "ai_die = GM\n"
        + "gm_area_message = GM\n"
        + "gm_ban = Admin\n"
        ;


    private static Map table;
    private static String source = "built-in";

    private DfCommandLevels() {
    }

    public static int tierLevel(String tier) {
        String t = tier == null ? "" : tier.trim().toLowerCase();
        if (t.equals("support")) return SUPPORT;
        if (t.equals("gm")) return GM;
        if (t.equals("admin")) return ADMIN;
        return -1;
    }

    static Map parse(BufferedReader r) throws java.io.IOException {
        Map m = new HashMap();
        String line;
        while ((line = r.readLine()) != null) {
            int h = line.indexOf('#');
            if (h >= 0) line = line.substring(0, h);
            int eq = line.indexOf('=');
            if (eq < 0) continue;
            int lv = tierLevel(line.substring(eq + 1));
            String name = line.substring(0, eq).trim().toLowerCase();
            if (lv > 0 && name.length() > 0) m.put(name, new Integer(lv));
        }
        return m;
    }

    private static synchronized Map table() {
        if (table != null) return table;
        Map m = null;
        String path = System.getProperty("dfhost.commandLevels", "command_levels.txt");
        File f = new File(path);
        if (f.isFile()) {
            try {
                BufferedReader r = new BufferedReader(new FileReader(f));
                try {
                    m = parse(r);
                    source = f.getPath();
                } finally {
                    r.close();
                }
            } catch (Exception e) {
                m = null;
            }
        }
        if (m == null) {
            try {
                m = parse(new BufferedReader(new StringReader(DEFAULT)));
            } catch (Exception e) {
                m = new HashMap();
            }
        }
        table = m;
        return m;
    }


    public static String source() {
        table();
        return source;
    }


    public static int override(String command) {
        if (command == null) return -1;
        Integer v = (Integer) table().get(command.toLowerCase());
        return v == null ? -1 : v.intValue();
    }


    public static int effective(String command, int stockLevel) {
        if (stockLevel <= 0) return stockLevel;
        int o = override(command);
        return o > 0 ? o : stockLevel;
    }

    public static int size() {
        return table().size();
    }
}
