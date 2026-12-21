from pathlib import Path
import subprocess,sys,re,json
jdk,client,out=map(Path,sys.argv[1:])
ui=client/'ui-overrides'
out.mkdir(exist_ok=True,parents=True)
subprocess.run([jdk/'bin/javac.exe','-proc:none','-encoding','UTF-8','-cp',str(ui)+';'+str(client)+';'+str(client/'client-api.jar'),'-d',out,'src/server/chat/LocalChatStyle.java','src/server/chat/LocalCombatHud.java'],check=True)
