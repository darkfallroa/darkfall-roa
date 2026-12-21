from pathlib import Path
import subprocess,hashlib,zipfile,json,shutil,sys,time,tempfile,os
with tempfile.TemporaryDirectory(dir=sys.argv[1]) as temp:
 t=Path(temp)
 base=t/'web';web=base/'releases/latest/download';web.mkdir(parents=True)
 exe=t/Path(sys.argv[2]).name
 shutil.copyfile(sys.argv[2],exe)
 name='DarkfallRoa-Client-RC16.part01.bin'
 data=os.urandom(300000)
 with zipfile.ZipFile(web/name,'w') as z:
  z.writestr('sample',data)
  z.writestr('files.json',json.dumps({'sample':hashlib.sha256(data).hexdigest().upper()}))
 b=(web/name).read_bytes()
 part=dict(name=name,size=len(b),hash=hashlib.sha256(b).hexdigest())
 with (t/'Client.json').open('w') as f:json.dump(dict(role='Client',url='http://localhost:49689/',parts=[part]),f)
 def install():return subprocess.run([exe,'--parts-test',t/'install','http://localhost:49689/releases/'],timeout=60).returncode
 (t/name).write_bytes(b[:-12])
 assert install()!=0
 (t/name).unlink()
 (t/(name+'.partial')).write_bytes(b[:5000])
 (t/'Client.json').rename(web/'Client.json')
 server=subprocess.Popen([sys.executable,'-m','http.server','49689','--bind','localhost','--directory',base],stderr=subprocess.DEVNULL)
 try:
  time.sleep(1)
  assert server.poll() is None and install()==0 and (t/'install/sample').read_bytes()==data
 finally:server.terminate();server.wait()
 print('corrupt rejected, HTTP fallback verified')
 (web/'Client.json').rename(t/'Client.json')
 import http.server,threading
 shutil.rmtree(t/'install')
 (t/name).rename(t/(name+'.partial'))
 with (t/(name+'.partial')).open('rb+') as stream:stream.truncate(5000)
 seen=[]
 class Handler(http.server.BaseHTTPRequestHandler):
  def log_message(self,*args):pass
  def do_GET(self):
   seen.append(self.headers.get('Range'))
   self.send_response(206)
   self.send_header('Content-Range',f'bytes 5000-{len(b)-1}/{len(b)}')
   self.end_headers()
   self.wfile.write(b[5000:])
 with http.server.HTTPServer(('localhost',49689),Handler) as server:
  threading.Thread(target=server.serve_forever,daemon=True).start()
  try:assert install()==0 and seen==['bytes=5000-'] and (t/name).read_bytes()==b
  finally:server.shutdown()
 print('HTTP 206 resumed at 5000')
