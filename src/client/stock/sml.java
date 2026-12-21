// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.mapper.Mapper;
import com.thoughtworks.xstream.mapper.MapperWrapper;
import java.util.LinkedHashSet;
import java.util.Set;

final class sml
extends MapperWrapper {
    final Set cxfp = new LinkedHashSet();

    sml(Mapper mapper) {
        super(mapper);
    }

    @Override
    public boolean shouldSerializeMember(Class clazz, String string) {
        if (clazz == Object.class) {
            this.cxfp.add(string);
            return false;
        }
        return super.shouldSerializeMember(clazz, string);
    }
}

