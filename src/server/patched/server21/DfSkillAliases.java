
public final class DfSkillAliases {
    public static String resolve(String name,dux tree) {
        if(name==null)return null;
        String replacement;
        if(name.equalsIgnoreCase("s_Shrapnel"))replacement="s_Impulse";
        else if(name.equalsIgnoreCase("s_Shrapnel_1"))replacement="s_Impulse_1";
        else return name;
        return tree.contains(replacement)?replacement:name;
    }
    private DfSkillAliases() { }
}
