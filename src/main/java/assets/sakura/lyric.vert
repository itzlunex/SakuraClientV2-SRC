#version 150 core
uniform mat4 vp;
uniform vec3 center,axisX,axisY;
uniform vec4 rect,region;
uniform float angle;
out vec2 uv,local;
void main(){
 int k=gl_VertexID;
 local=vec2(k==1||k==2||k==4?1.:0.,k==2||k==4||k==5?1.:0.);
 uv=region.xy+local*region.zw;
 vec2 p=mat2(cos(angle),sin(angle),-sin(angle),cos(angle))*((local-.5)*rect.zw)+rect.xy;
 gl_Position=vp*vec4(center+axisX*p.x-axisY*p.y,1.);
}
