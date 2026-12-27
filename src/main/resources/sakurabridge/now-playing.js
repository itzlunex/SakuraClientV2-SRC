ObjC.import('AppKit')
ObjC.import('Foundation')
var current='',last='',ids=['com.spotify.client','com.apple.Music']
function alive(id){return Number($.NSRunningApplication.runningApplicationsWithBundleIdentifier(id).count)>0}
function inspect(id){
 if(!alive(id))return null
 var a=Application(id),state=String(a.playerState()).toLowerCase()
 if(state!=='paused'&&state!=='playing')return null
 var t=a.currentTrack,album='',artist=''
 try{album=String(t.album()||'');artist=String(t.artist()||'')}catch(e){}
 var art='=same'
 if(last!==String(t.name())||current!==id)try{
 var data=null
 if(id===ids[0]){var url=String(t.artworkUrl());if(/^https:\/\/i\.scdn\.co\/image\/[a-zA-Z0-9]+$/.test(url))data=$.NSData.dataWithContentsOfURL($.NSURL.URLWithString(url))}
 else data=t.artworks[0].rawData()
 if(data&&Number(data.length)<2097152)art=ObjC.unwrap(data.base64EncodedStringWithOptions(0))
 }catch(err){}
 return {artwork:art,app:id,status:state,title:String(t.name()||''),artist:artist,album:album,pos:Number(a.playerPosition()),end:Number(t.duration())/(id===ids[0]?1000:1),sampledAt:Date.now()}
}
function poll(){
 var picked=null,blocked=false,failed=false
 for(var i=0;i<2;i++)try{
  var item=inspect(ids[i])
  if(item&&(!picked||item.status==='playing'&&picked.status!=='playing'||item.status===picked.status&&item.app===current))picked=item
 }catch(e){if(e.errorNumber===-1743||/not authorized|-1743/i.test(String(e)))blocked=true;else failed=true}
 if(picked){current=picked.app;last=picked.title;return picked}
 current='';last='';return {none:true,status:blocked?'denied':failed?'error':'closed'}
}
function run(){
 var input=$.NSFileHandle.fileHandleWithStandardInput,output=$.NSFileHandle.fileHandleWithStandardOutput
 while(true){
  var bytes=input.availableData
  if(Number(bytes.length)===0)break
  var cmd=ObjC.unwrap($.NSString.alloc.initWithDataEncoding(bytes,$.NSUTF8StringEncoding)).trim()
  try{
   if(cmd==='poll')output.writeData($(JSON.stringify(poll())+'\n').dataUsingEncoding($.NSUTF8StringEncoding))
   else if(current&&alive(current)){
    var a=Application(current)
    if(cmd==='next')a.nextTrack()
    else if(cmd==='previous')a.previousTrack()
    else if(cmd==='playpause')a.playpause()
    else if(/^seek [0-9]+$/.test(cmd)&&String(a.currentTrack.name())===last)a.playerPosition=Number(cmd.slice(5))/1000
   }
  }catch(e){if(cmd==='poll')output.writeData($('{"status":"error"}\n').dataUsingEncoding($.NSUTF8StringEncoding))}
 }
}
