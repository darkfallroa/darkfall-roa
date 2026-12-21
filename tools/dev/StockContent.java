import java.nio.file.*;
import java.util.*;
import jdk.internal.org.objectweb.asm.*;

class StockContent extends ClassVisitor implements Opcodes {
    static final Set<String> retired = Set.of("DfBlackjack","DfPlinko","DfPoker","DfShipwright",
        "DfGuitarEmote","DfCoffinGank","DfGankSkins","DfMountSkins","DfMountAbilities",
        "DfQuestRuntime","DfQuestChest","dfhost/world/Plinko","dfhost/world/Blackjack","dfhost/world/Dice","dfhost/world/Hotfire","dfhost/world/Roulette");
    static boolean removed(String s) { return retired.contains(s.split("[$]")[0]); }
    boolean changed;
    StockContent(ClassWriter out) { super(ASM8,out); }

    public MethodVisitor visitMethod(int flags,String name,String desc,String signature,String[] exceptions) {
        return new MethodVisitor(ASM8,super.visitMethod(flags,name,desc,signature,exceptions)) {
            public void visitLdcInsn(Object value) {
                // Keep a common monitor across crafting and inventory transactions.
                if (value instanceof Type t && t.getDescriptor().equals("LDfBlackjack;")) {
                    value=Type.getObjectType("DfRoa64Wallet");
                    changed=true;
                }
                super.visitLdcInsn(value);
            }
            public void visitMethodInsn(int op,String owner,String method,String descriptor,boolean iface) {
                if (!removed(owner)) {
                    super.visitMethodInsn(op,owner,method,descriptor,iface);
                    return;
                }
                if(op!=INVOKESTATIC) throw new IllegalStateException(owner+"."+method);
                changed=true;
                Type[] args=Type.getArgumentTypes(descriptor);
                String ret=Type.getReturnType(descriptor).getDescriptor();
                if(ret.equals("F") && owner.equals("DfMountAbilities") && args.length==2) {
                    // Unmodified base speed or damage.
                    super.visitInsn(SWAP);
                    super.visitInsn(POP);
                    return;
                }
                int keep=method.equals("derivedVital") ? 1 : 0;
                for(int i=args.length-1;i>=keep;i--) super.visitInsn(args[i].getSize()==2?POP2:POP);
                switch(ret) {
                    case "V": super.visitInsn(NOP); break;
                    case "Z": super.visitInsn(ICONST_0); break;
                    case "F": if(keep==0) throw new IllegalStateException(method); break;
                    case "Ljava/lang/String;": super.visitLdcInsn(""); break;
                    case "Ljava/util/Map;":
                        super.visitMethodInsn(INVOKESTATIC,"java/util/Collections","emptyMap","()Ljava/util/Map;",false);
                        break;
                    default: throw new IllegalStateException(owner+"."+method+descriptor);
                }
            }
        };
    }

    public static void main(String[] args) throws Exception {
        Path input=Path.of(args[0]), output=Path.of(args[1]);
        if(Files.exists(output)) throw new IllegalArgumentException("Use a new output folder");
        try(var files=Files.walk(input)) {
            for(Path src:files.filter(Files::isRegularFile).toList()) {
                Path dest=output.resolve(input.relativize(src));
                Files.createDirectories(dest.getParent());
                if(src.toString().endsWith(".class")) {
                    ClassReader reader=new ClassReader(Files.readAllBytes(src));
                    if(removed(reader.getClassName())) continue;
                    ClassWriter out=new ClassWriter(0);
                    StockContent patch=new StockContent(out);
                    reader.accept(patch,0);
                    if(patch.changed) {
                        Files.write(dest,out.toByteArray());
                        System.out.println(reader.getClassName());
                        continue;
                    }
                }
                Files.copy(src,dest);
            }
        }
    }
}


