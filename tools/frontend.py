"""Build the Java authentication overlay. The underlying runtime is supplied separately."""
import subprocess,sys
from pathlib import Path

def build(jdk,root,classes,output):
    output.mkdir(exist_ok=True,parents=True)
    source=Path(__file__).resolve().parents[1]/'src'/'server'/'patched'
    subprocess.run([jdk/'bin/javac.exe','-g:none','-encoding','UTF-8','-proc:none',
                    '-cp',str(output)+';'+str(classes)+';'+str(root/'test1048.jar'),'-d',output,
                    source/'DfDiscordChat.java',source/'TicketBridge.java',source/'frontend/GmCommand.java',source/'frontend/AccountStore.java',
                    source/'frontend/FrontendHost.java'],check=True)

if __name__=='__main__':
    jdk,root,classes=map(Path,sys.argv[1:4])
    build(jdk,root,classes,Path(sys.argv[4]) if len(sys.argv)>4 else root/'overlay')
