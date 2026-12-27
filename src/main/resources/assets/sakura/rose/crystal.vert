uniform mat4 VP,model;
out vec3 localPos,relative;
void main(){
    int face=gl_VertexID/6;
    int i=gl_VertexID%6;
    float x=(i==0||i==3||i==5)?-1.:1.;
    float y=(i==0||i==1||i==3)?-1.:1.;
    float z=(face%2==0)?-1.:1.;
    localPos=face<2?vec3(x,y,z):face<4?vec3(x,z,y):vec3(z,x,y);
    relative=(model*vec4(localPos,1.)).xyz;
    gl_Position=VP*vec4(relative,1.);
}
