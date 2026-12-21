"""Build x64 offline service placeholders and validate the middleware import contract."""
import subprocess,sys,pefile
from pathlib import Path
compiler,middleware,out=map(lambda v:Path(v).resolve(),sys.argv[1:])
out.mkdir(parents=True,exist_ok=True)
for entry in pefile.PE(str(middleware)).DIRECTORY_ENTRY_IMPORT:
    dll=entry.dll.decode().lower()
    if dll not in ('eossdk-win64-shipping.dll','discord_game_sdk.dll'):continue
    imports={f.name.decode() for f in entry.imports}
    code=[]
    for name in sorted(imports):
        if not name.isidentifier() or not name.isascii():raise ValueError()
        value='1'
        if name.startswith(('EOS_Platform_', 'EOS_ProductUserId_From','EOS_Connect_AddNotify','EOS_AntiCheatClient_AddNotify')):value='0'
        if name in ('EOS_GetVersion','EOS_EResult_ToString'):value='(__int64)"Unavailable"'
        if name=='DiscordCreate':
            code.append('__declspec(dllexport) int DiscordCreate(int v,void *p,void **core){if(core)*core=0;return 4;}')
        elif name.startswith('EOS_'):
            code.append('__declspec(dllexport) __int64 '+name+'(void){return '+value+';}')
        else:raise ValueError()
    src=out/(dll+'.c')
    src.write_text('\n'.join(code))
    subprocess.run([compiler,'/nologo','/O1','/GS-','/LD',src.name,'/link','/NOENTRY','/NODEFAULTLIB','/Brepro','/OUT:'+dll],cwd=out,check=True)
    pe=pefile.PE(str(out/dll))
    if hasattr(pe,'DIRECTORY_ENTRY_IMPORT') or {s.name.decode() for s in pe.DIRECTORY_ENTRY_EXPORT.symbols}!=imports:raise ValueError()
    print(dll,len(imports))
