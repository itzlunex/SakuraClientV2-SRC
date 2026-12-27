# Fixed, local-only Windows system-media reader. No network, dynamic script or user commands.
$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = [System.Text.UTF8Encoding]::new($false)
$OutputEncoding = [System.Text.UTF8Encoding]::new($false)
Add-Type -AssemblyName System.Runtime.WindowsRuntime
$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
 $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'
})[0]
function AwaitOp($op,$resultType) {
 if ($null -eq $op -or $null -eq $asTaskGeneric) { return $null }
 try { $task=$asTaskGeneric.MakeGenericMethod($resultType).Invoke($null,@($op)); if (-not $task.Wait(5000)) { return $null }; return $task.Result } catch { return $null }
}
function Bounded($value) { $text=[string]$value; if ($text.Length -gt 512) { return $text.Substring(0,512) }; return $text }
$mgrType=[Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime]
$propsType=[Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties,Windows.Media.Control,ContentType=WindowsRuntime]
$manager=AwaitOp $mgrType::RequestAsync() $mgrType
if ($null -eq $manager) { exit 1 }
$last=''; $cover=''; $tries=0
while ($null -ne ($cmd=[Console]::ReadLine())) {
 try {
  if ($cmd -ne 'poll') {
   if ($session) {
    switch -Regex ($cmd) {
     '^next$' { $null=AwaitOp $session.TrySkipNextAsync() ([bool]) }
     '^previous$' { $null=AwaitOp $session.TrySkipPreviousAsync() ([bool]) }
     '^playpause$' { $null=AwaitOp $session.TryTogglePlayPauseAsync() ([bool]) }
     '^seek ([0-9]+)$' { $null=AwaitOp $session.TryChangePlaybackPositionAsync(([long]$Matches[1])*10000) ([bool]) }
    }
   }
   continue
  }
  $session=$null
  foreach ($candidate in @($manager.GetCurrentSession())+@($manager.GetSessions())) {
   if (!$candidate) {continue}
   if ((-not $false) -and $candidate.SourceAppUserModelId -notmatch 'spotify|applemusic|apple\.music|itunes'){continue}
   if (!$session){$session=$candidate}
   if ([string]$candidate.GetPlaybackInfo().PlaybackStatus -eq 'Playing'){$session=$candidate;break}
  }
  if (!$session){[Console]::WriteLine('{"none":1}');continue}
  $props=AwaitOp $session.TryGetMediaPropertiesAsync() $propsType
  $timeline=$session.GetTimelineProperties()
  $status=[string]$session.GetPlaybackInfo().PlaybackStatus
  $sampleTime=[DateTimeOffset]::UtcNow
  $pos=($timeline.Position-$timeline.StartTime).TotalSeconds
  if ($status -eq 'Playing' -and $timeline.LastUpdatedTime.Year -gt 2000){$pos+=[Math]::Max(0.0,($sampleTime-$timeline.LastUpdatedTime).TotalSeconds)}
  $id="$($props.Title)|$($props.Artist)|$($props.AlbumTitle)"
  if ($last -ne $id){$last=$id;$tries=0;$cover=''}
  $art=$cover
  if (!$cover -and $tries -lt 3 -and $props.Thumbnail){
   $tries++
   try{
    $stream=AwaitOp $props.Thumbnail.OpenReadAsync() ([Windows.Storage.Streams.IRandomAccessStreamWithContentType,Windows.Storage.Streams,ContentType=WindowsRuntime])
    if ($stream.Size -gt 0 -and $stream.Size -le 2097152){
     $reader=[Windows.Storage.Streams.DataReader,Windows.Storage.Streams,ContentType=WindowsRuntime]::new($stream)
     $length=AwaitOp $reader.LoadAsync([uint32]$stream.Size) ([uint32])
     if ($length -gt 0){$buf=New-Object byte[] $length;$reader.ReadBytes($buf);$art=[Convert]::ToBase64String($buf);$cover='=same'}
    }
   }catch{}finally{if($reader){$reader.Dispose();$reader=$null};if($stream){$stream.Dispose();$stream=$null}}
  }
  $data=@{app=Bounded $session.SourceAppUserModelId;title=Bounded $props.Title;artist=Bounded $props.Artist;album=Bounded $props.AlbumTitle;pos=$pos;end=($timeline.EndTime-$timeline.StartTime).TotalSeconds;status=$status;artwork=$art;sampledAt=$sampleTime.ToUnixTimeMilliseconds()}
  [Console]::WriteLine(($data|ConvertTo-Json -Compress))
 } catch {if($cmd -eq 'poll'){[Console]::WriteLine('{"status":"error"}')}}
}
