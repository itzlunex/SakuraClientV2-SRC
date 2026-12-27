#version 330
layout(std140) uniform MeshData { mat4 projection; mat4 modelView; };
in vec3 Position;
in vec2 UV0;
in vec4 Color;
out vec2 texCoord;
out vec4 vertexColor;
void main(){gl_Position=projection*modelView*vec4(Position,1.0);texCoord=UV0;vertexColor=Color;}
