#version 150 core
uniform sampler2D atlas;
uniform vec3 ink,accent;
uniform vec4 fx;
uniform int kind;
in vec2 uv,local;
out vec4 fragColor;
void main(){
 if(kind==1){
   vec2 q=abs(local-.5)*vec2(fx.y,1.)-vec2(fx.y*.5-.24,.26);
   float d=length(max(q,0.))+min(max(q.x,q.y),0.)-.24;
   fragColor=vec4(ink,fx.x*(1.-smoothstep(-.018,.0,d)));return;
 }
 if(kind==2){float d=length(local-.5);fragColor=vec4(ink,fx.x*(1.-smoothstep(.05,.5,d)));return;}
 vec2 pixel=1./vec2(textureSize(atlas,0));
 float glyph=texture(atlas,uv).r;
 float rim=0.,halo=0.;
 for(int i=0;i<8;i++){
   float a=float(i)*.78539816;
   vec2 delta=vec2(cos(a),sin(a))*pixel;
   rim=max(rim,texture(atlas,uv+delta*fx.z).r);
   halo+=texture(atlas,uv+delta*5.).r+texture(atlas,uv+delta*10.).r*.45;
 }
 float edge=smoothstep(.12,.78,rim);
 float b=min(.85,halo*fx.y*.115);
 vec3 base=mix(ink,accent,1.-smoothstep(fx.w-.023,fx.w+.023,local.x));
 vec3 c=mix(accent,vec3(.039,.023,.074),edge);
 c=mix(c,base,glyph);
 fragColor=vec4(c,fx.x*max(glyph,max(edge*.87,b)));
}
