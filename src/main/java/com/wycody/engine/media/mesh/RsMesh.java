package com.wycody.engine.media.mesh;


import com.displee.io.impl.InputBuffer;
import com.wycody.core.bytepacking.*;
import com.wycody.engine.media.particle.*;


/**
 * Created at: Apr 15, 2017 5:43:53 PM
 * 
 * @author Walied-Yassen
 */
public class RsMesh extends Mesh {


    /**
     * Constructs a new {@link RsMesh} object instance.
     * 
     * @param data
     *            the raw mesh file data.
     */
    public RsMesh(byte[] data) {
        super(data);
    }


    /**
     * Constructs a new {@link RsMesh} object instance.
     * 
     * @param numVertices
     *            the amount of vertices within this mesh.
     * @param numFaces
     *            the amount of faces within this mesh.
     * @param numTextures
     *            the amount of textures within this mesh.
     */
    public RsMesh(int numVertices, int numFaces, int numTextures) {
        super(numVertices, numFaces, numTextures);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.wycody.engine.media.model.Mesh#load(byte[])
     */
    @Override
    public void decode(byte[] data) {
        if (data[data.length - 1] == -1 && data[data.length - 2] == -1) {
            InputBuffer first = new InputBuffer(data);
            InputBuffer second = new InputBuffer(data);
            InputBuffer third = new InputBuffer(data);
            InputBuffer fourth = new InputBuffer(data);
            InputBuffer fifth = new InputBuffer(data);
            InputBuffer sixth = new InputBuffer(data);
            InputBuffer seventh = new InputBuffer(data);
            first.setOffset(data.length - 23);
            numVertices = first.readUnsignedShort();
            numFaces = first.readUnsignedShort();
            numTextures = first.readUnsignedByte();
            int footerFlags = first.readUnsignedByte();
            boolean hasFaceTypes = (footerFlags & 0x1) == 1;
            boolean hasParticleEffects = (footerFlags & 0x2) == 2;
            boolean hasBillboards = (footerFlags & 0x4) == 4;
            boolean hasVersion = (footerFlags & 0x8) == 8;
            boolean hasExtendedVertexSkins = (footerFlags & 0x10) == 16;
            boolean hasExtendedTriangleSkins = (footerFlags & 0x20) == 32;
            boolean hasExtendedBillboards = (footerFlags & 0x40) == 64;
            if (hasVersion) {
                first.setOffset(first.getOffset() - 7);
                version = first.readUnsignedByte();
                first.setOffset(first.getOffset() + 6);
            }
            int modelPriority = first.readUnsignedByte();
            int hasFaceAlpha = first.readUnsignedByte();
            int hasFaceSkins = first.readUnsignedByte();
            int hasFaceTextures = first.readUnsignedByte();
            int hasVertexSkins = first.readUnsignedByte();
            int modelVerticesX = first.readUnsignedShort();
            int modelVerticesY = first.readUnsignedShort();
            int modelVerticesZ = first.readUnsignedShort();
            int faceIndices = first.readUnsignedShort();
            int textureIndices = first.readUnsignedShort();
            int numVertexSkins;
            if (hasExtendedVertexSkins) {
                numVertexSkins = first.readUnsignedShort();
            } else if (hasVertexSkins == 1) {
                numVertexSkins = numVertices;
            } else {
                numVertexSkins = 0;
            }
            int numFaceSkins;
            if (hasExtendedTriangleSkins) {
                numFaceSkins = first.readUnsignedShort();
            } else if (hasFaceSkins == 1) {
                numFaceSkins = numFaces;
            } else {
                numFaceSkins = 0;
            }
            int simpleTextureFaceCount = 0;
            int complexTextureFaceCount = 0;
            int cubeTextureFaceCount = 0;
            if (numTextures > 0) {
                faceMappings = new byte[numTextures];
                first.setOffset(0);
                for (int tri = 0; tri < numTextures; tri++) {
                    byte type = faceMappings[tri] = (byte) first.readByte();
                    if (type == 0) {
                        simpleTextureFaceCount++;
                    }
                    if (type >= 1 && type <= 3) {
                        complexTextureFaceCount++;
                    }
                    if (type == 2) {
                        cubeTextureFaceCount++;
                    }
                }
            }
            int offset = numTextures;
            int vertexFlagsOffset = offset;
            offset += numVertices;
            int faceTypesOffset = offset;
            if (hasFaceTypes) {
                offset += numFaces;
            }
            int facesCompressTypeOffset = offset;
            offset += numFaces;
            int facePrioritiesOffset = offset;
            if (modelPriority == 255) {
                offset += numFaces;
            }
            int faceSkinsOffset = offset;
            offset += numFaceSkins;
            int vertexSkinsOffset = offset;
            offset += numVertexSkins;
            int faceAlphasOffset = offset;
            if (hasFaceAlpha == 1) {
                offset += numFaces;
            }
            int faceIndicesOffset = offset;
            offset += faceIndices;
            int faceMaterialsOffset = offset;
            if (hasFaceTextures == 1) {
                offset += numFaces * 2;
            }
            int faceTextureIndicesOffset = offset;
            offset += textureIndices;
            int faceColorsOffset = offset;
            offset += numFaces * 2;
            int vertexXOffsetOffset = offset;
            offset += modelVerticesX;
            int vertexYOffsetOffset = offset;
            offset += modelVerticesY;
            int vertexZOffsetOffset = offset;
            offset += modelVerticesZ;
            int simpleTexturesOffset = offset;
            offset += simpleTextureFaceCount * 6;
            int complexTexturesOffset = offset;
            offset += complexTextureFaceCount * 6;
            int textureBytes = 6;
            if (version == 14) {
                textureBytes = 7;
            } else if (version >= 15) {
                textureBytes = 9;
            }
            int texturesScaleOffset = offset;
            offset += complexTextureFaceCount * textureBytes;
            int texturesRotationOffset = offset;
            offset += complexTextureFaceCount;
            int texturesDirectionOffset = offset;
            offset += complexTextureFaceCount;
            int texturesTranslationOffset = offset;
            offset += complexTextureFaceCount + cubeTextureFaceCount * 2;
            int particleEffectsOffset = offset;
            verticesX = new int[numVertices];
            verticesY = new int[numVertices];
            verticesZ = new int[numVertices];
            faceIndicesA = new short[numFaces];
            faceIndicesB = new short[numFaces];
            faceIndicesC = new short[numFaces];
            if (hasVertexSkins == 1) {
                vertexSkins = new int[numVertices];
            }
            if (hasFaceTypes) {
                faceTypes = new byte[numFaces];
            }
            if (modelPriority == 255) {
                facePriorities = new byte[numFaces];
            } else {
                priority = (byte) modelPriority;
            }
            if (hasFaceAlpha == 1) {
                faceAlphas = new byte[numFaces];
            }
            if (hasFaceSkins == 1) {
                faceSkins = new int[numFaces];
            }
            if (hasFaceTextures == 1) {
                faceMaterials = new short[numFaces];
            }
            if (hasFaceTextures == 1 && numTextures > 0) {
                faceTextures = new byte[numFaces];
            }
            faceColors = new short[numFaces];
            if (numTextures > 0) {
                textureMappingP = new short[numTextures];
                textureMappingM = new short[numTextures];
                textureMappingN = new short[numTextures];
                if (complexTextureFaceCount > 0) {
                    textureScaleX = new int[complexTextureFaceCount];
                    textureScaleY = new int[complexTextureFaceCount];
                    textureScaleZ = new int[complexTextureFaceCount];
                    textureRotation = new byte[complexTextureFaceCount];
                    textureDirection = new byte[complexTextureFaceCount];
                    textureSpeed = new int[complexTextureFaceCount];
                }
                if (cubeTextureFaceCount > 0) {
                    textureTransU = new int[cubeTextureFaceCount];
                    textureTransV = new int[cubeTextureFaceCount];
                }
            }
            first.setOffset(vertexFlagsOffset);
            second.setOffset(vertexXOffsetOffset);
            third.setOffset(vertexYOffsetOffset);
            fourth.setOffset(vertexZOffsetOffset);
            fifth.setOffset(vertexSkinsOffset);
            int baseX = 0;
            int baseY = 0;
            int baseZ = 0;
            for (int vertex = 0; vertex < numVertices; vertex++) {
                int pflag = first.readUnsignedByte();
                int xOffset = 0;
                if ((pflag & 0x1) != 0) {
                    xOffset = second.readUnsignedSmart();
                }
                int yOffset = 0;
                if ((pflag & 0x2) != 0) {
                    yOffset = third.readUnsignedSmart();
                }
                int zOffset = 0;
                if ((pflag & 0x4) != 0) {
                    zOffset = fourth.readUnsignedSmart();
                }
                verticesX[vertex] = baseX + xOffset;
                verticesY[vertex] = baseY + yOffset;
                verticesZ[vertex] = baseZ + zOffset;
                baseX = verticesX[vertex];
                baseY = verticesY[vertex];
                baseZ = verticesZ[vertex];
                if (hasVertexSkins == 1) {
                    if (hasExtendedVertexSkins) {
                        vertexSkins[vertex] = fifth.readUnsignedSmart() -1;//TODO readSmartNS
                    } else {
                        vertexSkins[vertex] = fifth.readUnsignedByte();
                        if (vertexSkins[vertex] == 255) {
                            vertexSkins[vertex] = -1;
                        }
                    }
                }
            }
            first.setOffset(faceColorsOffset);
            second.setOffset(faceTypesOffset);
            third.setOffset(facePrioritiesOffset);
            fourth.setOffset(faceAlphasOffset);
            fifth.setOffset(faceSkinsOffset);
            sixth.setOffset(faceMaterialsOffset);
            seventh.setOffset(faceTextureIndicesOffset);
            for (int face = 0; face < numFaces; face++) {
                faceColors[face] = (short) first.readUnsignedShort();
                if (hasFaceTypes) {
                    faceTypes[face] = (byte) second.readByte();
                }
                if (modelPriority == 255) {
                    facePriorities[face] = (byte) third.readByte();
                }
                if (hasFaceAlpha == 1) {
                    faceAlphas[face] = (byte) fourth.readByte();
                }
                if (hasFaceSkins == 1) {
                    if (hasExtendedTriangleSkins) {
                        faceSkins[face] = fifth.readUnsignedSmart() -1;//TODO readSmartNS
                    } else {
                        faceSkins[face] = fifth.readUnsignedByte();
                        if (faceSkins[face] == 255) {
                            faceSkins[face] = -1;
                        }
                    }
                }
                if (hasFaceTextures == 1) {
                    faceMaterials[face] = (short) (sixth.readUnsignedShort() - 1);
                }
                if (faceTextures != null) {
                    if (faceMaterials[face] != -1) {
                        faceTextures[face] = (byte) (seventh.readUnsignedByte() - 1);
                    } else {
                        faceTextures[face] = (byte) -1;
                    }
                }
            }
            maxIndex = -1;
            first.setOffset(faceIndicesOffset);
            second.setOffset(facesCompressTypeOffset);
            decodeIndices(first, second);
            first.setOffset(simpleTexturesOffset);
            second.setOffset(complexTexturesOffset);
            third.setOffset(texturesScaleOffset);
            fourth.setOffset(texturesRotationOffset);
            fifth.setOffset(texturesDirectionOffset);
            sixth.setOffset(texturesTranslationOffset);
            decodeMapping(first, second, third, fourth, fifth, sixth);
            first.setOffset(particleEffectsOffset);
            if (hasParticleEffects) {
                int numEmitters = first.readUnsignedByte();
                if (numEmitters > 0) {
                    emitters = new EmissiveTriangle[numEmitters];
                    for (int index = 0; index < numEmitters; index++) {
                        int emitter = first.readUnsignedShort();
                        int face = first.readUnsignedShort();
                        byte pri;
                        if (modelPriority == 255) {
                            pri = facePriorities[face];
                        } else {
                            pri = (byte) modelPriority;
                        }
                        emitters[index] = new EmissiveTriangle(emitter, face, faceIndicesA[face], faceIndicesB[face], faceIndicesC[face], pri);
                    }
                }
                int numEffectors = first.readUnsignedByte();
                if (numEffectors > 0) {
                    effectors = new EffectiveVertex[numEffectors];
                    for (int index = 0; index < numEffectors; index++) {
                        int effector = first.readUnsignedShort();
                        int vertex = first.readUnsignedShort();
                        effectors[index] = new EffectiveVertex(effector, vertex);
                    }
                }
            }
            if (hasBillboards) {
                int numBillboards = first.readUnsignedByte();
                if (numBillboards > 0) {
                    billboards = new FaceBillboard[numBillboards];
                    for (int index = 0; index < numBillboards; index++) {
                        int id = first.readUnsignedShort();
                        int face = first.readUnsignedShort();
                        int skin;
                        if (hasExtendedBillboards) {
                            skin = first.readUnsignedSmart() -1;//TODO readSmartNS
                        } else {
                            skin = first.readUnsignedByte();
                            if (skin == 255) {
                                skin = -1;
                            }
                        }
                        byte distance = (byte) first.readByte();
                        billboards[index] = new FaceBillboard(id, face, skin, distance);
                    }
                }
            }
        } else {
            boolean usesFaceTypes = false;
            boolean usesMaterials = false;
            InputBuffer first = new InputBuffer(data);
            InputBuffer second = new InputBuffer(data);
            InputBuffer third = new InputBuffer(data);
            InputBuffer fourth = new InputBuffer(data);
            InputBuffer fifth = new InputBuffer(data);
            first.setOffset(data.length - 18);
            numVertices = first.readUnsignedShort();
            numFaces = first.readUnsignedShort();
            numTextures = first.readUnsignedByte();
            int hasFaceTypes = first.readUnsignedByte();
            int modelPriority = first.readUnsignedByte();
            int hasFaceAlpha = first.readUnsignedByte();
            int hasFaceSkins = first.readUnsignedByte();
            int hasVertexSkins = first.readUnsignedByte();
            int modelVerticesX = first.readUnsignedShort();
            int modelVerticesY = first.readUnsignedShort();
            int modelVerticesZ = first.readUnsignedShort();
            int faceIndices = first.readUnsignedShort();
            int offset = 0;
            int vertexFlagsOffset = offset;
            offset += numVertices;
            int facesCompressTypeOffset = offset;
            offset += numFaces;
            int facePrioritiesOffset = offset;
            if (modelPriority == 255) {
                offset += numFaces;
            }
            int faceSkinsOffset = offset;
            if (hasFaceSkins == 1) {
                offset += numFaces;
            }
            int faceTypesOffset = offset;
            if (hasFaceTypes == 1) {
                offset += numFaces;
            }
            int vertexSkinsOffset = offset;
            if (hasVertexSkins == 1) {
                offset += numVertices;
            }
            int faceAlphasOffset = offset;
            if (hasFaceAlpha == 1) {
                offset += numFaces;
            }
            int faceIndicesOffset = offset;
            offset += faceIndices;
            int faceColorsOffset = offset;
            offset += numFaces * 2;
            int faceMappingsOffset = offset;
            offset += numTextures * 6;
            int vertexXOffsetOffset = offset;
            offset += modelVerticesX;
            int vertexYOffsetOffset = offset;
            offset += modelVerticesY;
            int vertexZOffsetOffset = offset;
            offset += modelVerticesZ;
            verticesX = new int[numVertices];
            verticesY = new int[numVertices];
            verticesZ = new int[numVertices];
            faceIndicesA = new short[numFaces];
            faceIndicesB = new short[numFaces];
            faceIndicesC = new short[numFaces];
            if (numTextures > 0) {
                faceMappings = new byte[numTextures];
                textureMappingP = new short[numTextures];
                textureMappingM = new short[numTextures];
                textureMappingN = new short[numTextures];
            }
            if (hasVertexSkins == 1) {
                vertexSkins = new int[numVertices];
            }
            if (hasFaceTypes == 1) {
                faceTypes = new byte[numFaces];
                faceTextures = new byte[numFaces];
                faceMaterials = new short[numFaces];
            }
            if (modelPriority == 255) {
                facePriorities = new byte[numFaces];
            } else {
                priority = (byte) modelPriority;
            }
            if (hasFaceAlpha == 1) {
                faceAlphas = new byte[numFaces];
            }
            if (hasFaceSkins == 1) {
                faceSkins = new int[numFaces];
            }
            faceColors = new short[numFaces];
            first.setOffset(vertexFlagsOffset);
            second.setOffset(vertexXOffsetOffset);
            third.setOffset(vertexYOffsetOffset);
            fourth.setOffset(vertexZOffsetOffset);
            fifth.setOffset(vertexSkinsOffset);
            int baseX = 0;
            int baseY = 0;
            int baseZ = 0;
            for (int vertex = 0; vertex < numVertices; vertex++) {
                int pflag = first.readUnsignedByte();
                int xOffset = 0;
                if ((pflag & 0x1) != 0) {
                    xOffset = second.readUnsignedSmart();
                }
                int yOffset = 0;
                if ((pflag & 0x2) != 0) {
                    yOffset = third.readUnsignedSmart();
                }
                int zOffset = 0;
                if ((pflag & 0x4) != 0) {
                    zOffset = fourth.readUnsignedSmart();
                }
                verticesX[vertex] = baseX + xOffset;
                verticesY[vertex] = baseY + yOffset;
                verticesZ[vertex] = baseZ + zOffset;
                baseX = verticesX[vertex];
                baseY = verticesY[vertex];
                baseZ = verticesZ[vertex];
                if (hasVertexSkins == 1) {
                    vertexSkins[vertex] = fifth.readUnsignedByte();
                }
            }
            first.setOffset(faceColorsOffset);
            second.setOffset(faceTypesOffset);
            third.setOffset(facePrioritiesOffset);
            fourth.setOffset(faceAlphasOffset);
            fifth.setOffset(faceSkinsOffset);
            for (int face = 0; face < numFaces; face++) {
                faceColors[face] = (short) first.readUnsignedShort();
                if (hasFaceTypes == 1) {
                    int flag = second.readUnsignedByte();
                    if ((flag & 0x1) == 1) {
                        faceTypes[face] = (byte) 1;
                        usesFaceTypes = true;
                    } else {
                        faceTypes[face] = (byte) 0;
                    }
                    if ((flag & 0x2) == 2) {
                        faceTextures[face] = (byte) (flag >> 2);
                        faceMaterials[face] = faceColors[face];
                        faceColors[face] = (short) 127;
                        if (faceMaterials[face] != -1) {
                            usesMaterials = true;
                        }
                    } else {
                        faceTextures[face] = (byte) -1;
                        faceMaterials[face] = (short) -1;
                    }
                }
                if (modelPriority == 255) {
                    facePriorities[face] = (byte) third.readByte();
                }
                if (hasFaceAlpha == 1) {
                    faceAlphas[face] = (byte) fourth.readByte();
                }
                if (hasFaceSkins == 1) {
                    faceSkins[face] = fifth.readUnsignedByte();
                }
            }
            maxIndex = -1;
            first.setOffset(faceIndicesOffset);
            second.setOffset(facesCompressTypeOffset);
            short a = 0;
            short b = 0;
            short c = 0;
            int acc = 0;
            for (int face = 0; face < numFaces; face++) {
                int type = second.readUnsignedByte();
                if (type == 1) {
                    a = (short) (first.readUnsignedSmart() + acc);
                    acc = a;
                    b = (short) (first.readUnsignedSmart() + acc);
                    acc = b;
                    c = (short) (first.readUnsignedSmart() + acc);
                    acc = c;
                    faceIndicesA[face] = a;
                    faceIndicesB[face] = b;
                    faceIndicesC[face] = c;
                    if (a > maxIndex) {
                        maxIndex = a;
                    }
                    if (b > maxIndex) {
                        maxIndex = b;
                    }
                    if (c > maxIndex) {
                        maxIndex = c;
                    }
                }
                if (type == 2) {
                    b = c;
                    c = (short) (first.readUnsignedSmart() + acc);
                    acc = c;
                    faceIndicesA[face] = a;
                    faceIndicesB[face] = b;
                    faceIndicesC[face] = c;
                    if (c > maxIndex) {
                        maxIndex = c;
                    }
                }
                if (type == 3) {
                    a = c;
                    c = (short) (first.readUnsignedSmart() + acc);
                    acc = c;
                    faceIndicesA[face] = a;
                    faceIndicesB[face] = b;
                    faceIndicesC[face] = c;
                    if (c > maxIndex) {
                        maxIndex = c;
                    }
                }
                if (type == 4) {
                    short i_149_ = a;
                    a = b;
                    b = i_149_;
                    c = (short) (first.readUnsignedSmart() + acc);
                    acc = c;
                    faceIndicesA[face] = a;
                    faceIndicesB[face] = b;
                    faceIndicesC[face] = c;
                    if (c > maxIndex) {
                        maxIndex = c;
                    }
                }
            }
            maxIndex++;
            first.setOffset(faceMappingsOffset);
            for (int i_150_ = 0; i_150_ < numTextures; i_150_++) {
                faceMappings[i_150_] = (byte) 0;
                textureMappingP[i_150_] = (short) first.readUnsignedShort();
                textureMappingM[i_150_] = (short) first.readUnsignedShort();
                textureMappingN[i_150_] = (short) first.readUnsignedShort();
            }
            if (faceTextures != null) {
                boolean usesMapping = false;
                for (int face = 0; face < numFaces; face++) {
                    int texture = faceTextures[face] & 0xff;
                    if (texture != 255) {
                        if ((textureMappingP[texture] & 0xffff) == faceIndicesA[face] && (textureMappingM[texture] & 0xffff) == faceIndicesB[face] && (textureMappingN[texture] & 0xffff) == faceIndicesC[face]) {
                            faceTextures[face] = (byte) -1;
                        } else {
                            usesMapping = true;
                        }
                    }
                }
                if (!usesMapping) {
                    faceTextures = null;
                }
            }
            if (!usesMaterials) {
                faceMaterials = null;
            }
            if (!usesFaceTypes) {
                faceTypes = null;
            }
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.wycody.engine.media.mesh.Mesh#encode()
     */
    @Override
    public byte[] encode() {
        /* create the master buffer */
        DynamicBuffer master = new DynamicBuffer(16 * 1024);
        /* create the temporary buffers */
        Buffer face_mappings_buffer = new DynamicBuffer(0);
        Buffer vertex_flags_buffer = new DynamicBuffer(0);
        Buffer face_types_buffer = new DynamicBuffer(0);
        Buffer face_index_types_buffer = new DynamicBuffer(0);
        Buffer face_priorities_buffer = new DynamicBuffer(0);
        Buffer face_skins_buffer = new DynamicBuffer(0);
        Buffer vertex_skins_buffer = new DynamicBuffer(0);
        Buffer face_alphas_buffer = new DynamicBuffer(0);
        Buffer face_indices_buffer = new DynamicBuffer(0);
        Buffer face_materials_buffer = new DynamicBuffer(0);
        Buffer face_textures_buffer = new DynamicBuffer(0);
        Buffer face_colors_buffer = new DynamicBuffer(0);
        Buffer vertex_x_buffer = new DynamicBuffer(0);
        Buffer vertex_y_buffer = new DynamicBuffer(0);
        Buffer vertex_z_buffer = new DynamicBuffer(0);
        Buffer simple_textures_buffer = new DynamicBuffer(0);
        Buffer complex_textures_buffer = new DynamicBuffer(0);
        Buffer texture_scale_buffer = new DynamicBuffer(0);
        Buffer texture_rotation_buffer = new DynamicBuffer(0);
        Buffer texture_direction_buffer = new DynamicBuffer(0);
        Buffer texture_translation_buffer = new DynamicBuffer(0);
        Buffer particle_effects_buffer = new DynamicBuffer(0);
        Buffer footer_buffer = new DynamicBuffer(0);
        Buffer[] buffers = new Buffer[] { face_mappings_buffer, vertex_flags_buffer, face_types_buffer, face_index_types_buffer, face_priorities_buffer, face_skins_buffer, vertex_skins_buffer, face_alphas_buffer, face_indices_buffer, face_materials_buffer, face_textures_buffer, face_colors_buffer, vertex_x_buffer, vertex_y_buffer, vertex_z_buffer, simple_textures_buffer, complex_textures_buffer, texture_scale_buffer, texture_rotation_buffer,
                texture_direction_buffer, texture_translation_buffer, particle_effects_buffer, footer_buffer };
        /* serialize the face mapping types */
        if (numTextures > 0) {
            for (int face = 0; face < numTextures; face++) {
                face_mappings_buffer.writeByte(faceMappings[face]);
            }
        }


        /* create the vertices variables */
        boolean hasVertexSkins = vertexSkins != null;
        boolean hasExtendedVertexSkins = false;
        /* serialize the vertices */
        int baseX = 0, baseY = 0, baseZ = 0;
        for (int vertex = 0; vertex < numVertices; vertex++) {
            int x = verticesX[vertex];
            int y = verticesY[vertex];
            int z = verticesZ[vertex];
            int xoff = x - baseX;
            int yoff = y - baseY;
            int zoff = z - baseZ;
            int flag = 0;
            if (xoff != 0) {
                vertex_x_buffer.writeUnsignedSmart(xoff);
                flag |= 0x1;
            }
            if (yoff != 0) {
                vertex_y_buffer.writeUnsignedSmart(yoff);
                flag |= 0x2;
            }
            if (zoff != 0) {
                vertex_z_buffer.writeUnsignedSmart(zoff);
                flag |= 0x4;
            }
            vertex_flags_buffer.writeByte(flag);
            verticesX[vertex] = baseX + xoff;
            verticesY[vertex] = baseY + yoff;
            verticesZ[vertex] = baseZ + zoff;
            baseX = verticesX[vertex];
            baseY = verticesY[vertex];
            baseZ = verticesZ[vertex];
            if (hasVertexSkins) {
                int weight = vertexSkins[vertex];
                if (weight >= -1 && weight <= 254) {
                    vertex_skins_buffer.writeByte(weight);
                } else {
                    vertex_skins_buffer.writeSmart(weight + 1);
                    hasExtendedVertexSkins = true;
                }
            }
        }
        /* create the faces variables */
        boolean hasFaceTypes = faceTypes != null;
        boolean hasFacePriorities = facePriorities != null;
        boolean hasFaceAlpha = faceAlphas != null;
        boolean hasFaceSkins = faceSkins != null;
        boolean hasExtendedFaceSkins = false;
        boolean hasFaceTextures = faceMaterials != null;
        /* serialize the faces */
        for (int face = 0; face < numFaces; face++) {
            face_colors_buffer.writeShort(faceColors[face]);
            if (hasFaceTypes) {
                face_types_buffer.writeByte(faceTypes[face]);
            }
            if (hasFacePriorities) {
                face_priorities_buffer.writeByte(facePriorities[face]);
            }
            if (hasFaceAlpha) {
                face_alphas_buffer.writeByte(faceAlphas[face]);
            }
            if (hasFaceSkins) {
                int weight = faceSkins[face];
                if (weight >= -1 && weight <= 254) {
                    face_skins_buffer.writeByte(weight);
                } else {
                    face_skins_buffer.writeSmart(weight + 1);
                    hasExtendedFaceSkins = true;
                }
            }
            if (hasFaceTextures) {
                face_materials_buffer.writeShort(faceMaterials[face] + 1);
            }
            if (faceTextures != null) {
                if (faceMaterials[face] != -1) {
                    face_textures_buffer.writeByte(faceTextures[face] + 1);
                }
            }
        }
        /* serialize the face indices */
        emcodeIndices(face_indices_buffer, face_index_types_buffer);
        /* serialize the texture mapping */
        encodeMapping(simple_textures_buffer, complex_textures_buffer, texture_scale_buffer, texture_rotation_buffer, texture_direction_buffer, texture_translation_buffer);
        /* create the particle effects variables */
        boolean hasParticleEffects = emitters != null || effectors != null;
        /* serialize the particle effects */
        if (hasParticleEffects) {
            int numEmitters = emitters != null ? emitters.length : 0;
            if (numEmitters > 0) {
                for (int index = 0; index < numEmitters; index++) {
                    EmissiveTriangle triangle = emitters[index];
                    particle_effects_buffer.writeShort(triangle.getEmitter());
                    particle_effects_buffer.writeShort(triangle.getFace());
                }
            }
            int numEffectors = effectors != null ? effectors.length : 0;
            if (numEffectors > 0) {
                for (int index = 0; index < numEffectors; index++) {
                    EffectiveVertex vertex = effectors[index];
                    particle_effects_buffer.writeShort(vertex.getEffector());
                    particle_effects_buffer.writeShort(vertex.getVertex());
                }
            }
        }
        /* create the billboards variables */
        boolean hasBillboards = billboards != null;
        boolean hasExtendedBillboards = false;
        /* serialize the billboards */
        if (hasBillboards) {
            particle_effects_buffer.writeByte(billboards.length);
            for (int index = 0; index < billboards.length; index++) {
                FaceBillboard billboard = billboards[index];
                particle_effects_buffer.writeShort(billboard.getId());
                particle_effects_buffer.writeShort(billboard.getFace());
                int depth = billboard.getDepth();
                if (depth >= -1 && depth <= 254) { // 0 - 255
                    particle_effects_buffer.writeByte(depth);
                } else {
                    particle_effects_buffer.writeSmart(depth + 1);
                    hasExtendedBillboards = true;
                }
                particle_effects_buffer.writeByte(billboard.getDistance());
            }
        }
        /* create the footer data */
        boolean hasVersion = version != DEFAULT_VERSION;
        if (hasVersion) {
            footer_buffer.writeByte(version);
        }
        footer_buffer.writeShort(numVertices);
        footer_buffer.writeShort(numFaces);
        footer_buffer.writeByte(numTextures);
        int flags = 0;
        if (hasFaceTypes) {
            flags |= 0x1;
        }
        if (hasParticleEffects) {
            flags |= 0x2;
        }
        if (hasBillboards) {
            flags |= 0x4;
        }
        if (hasVersion) {
            flags |= 0x8;
        }
        if (hasExtendedVertexSkins) {
            flags |= 0x10;
        }
        if (hasExtendedFaceSkins) {
            flags |= 0x20;
        }
        if (hasExtendedBillboards) {
            flags |= 0x40;
        }
        footer_buffer.writeByte(flags);
        footer_buffer.writeByte(hasFacePriorities ? -1 : priority);
        footer_buffer.writeBoolean(hasFaceAlpha);
        footer_buffer.writeBoolean(hasFaceSkins);
        footer_buffer.writeBoolean(hasFaceTextures);
        footer_buffer.writeBoolean(hasVertexSkins);
        footer_buffer.writeShort(vertex_x_buffer.size());
        footer_buffer.writeShort(vertex_y_buffer.size());
        footer_buffer.writeShort(vertex_z_buffer.size());
        footer_buffer.writeShort(face_indices_buffer.size());
        footer_buffer.writeShort(face_textures_buffer.size());
        if (hasExtendedVertexSkins) {
            footer_buffer.writeShort(vertex_skins_buffer.size());
        }
        if (hasExtendedFaceSkins) {
            footer_buffer.writeShort(face_skins_buffer.size());
        }
        for (int i = 0; i < buffers.length; i++) {
            Buffer buffer = buffers[i];
            master.write(buffer.getDataTrimmed());
        }
        master.writeByte(255);
        master.writeByte(255);
        return master.getDataTrimmed();
    }


    /**
     * Decodes the face indices from the given buffers.
     * 
     * @param indicesBuffer
     *            the face index buffer.
     * @param typesBuffer
     *            the face type buffer.
     */
    private void decodeIndices(InputBuffer indicesBuffer, InputBuffer typesBuffer) {
        short a = 0;
        short b = 0;
        short c = 0;
        int acc = 0;
        for (int face = 0; face < numFaces; face++) {
            int type = typesBuffer.readUnsignedByte();
            if (type == 1) {
                a = (short) (indicesBuffer.readUnsignedSmart() + acc);
                acc = a;
                b = (short) (indicesBuffer.readUnsignedSmart() + acc);
                acc = b;
                c = (short) (indicesBuffer.readUnsignedSmart() + acc);
                acc = c;
                faceIndicesA[face] = a;
                faceIndicesB[face] = b;
                faceIndicesC[face] = c;
                if (a > maxIndex) {
                    maxIndex = a;
                }
                if (b > maxIndex) {
                    maxIndex = b;
                }
                if (c > maxIndex) {
                    maxIndex = c;
                }
            }
            if (type == 2) {
                b = c;
                c = (short) (indicesBuffer.readUnsignedSmart() + acc);
                acc = c;
                faceIndicesA[face] = a;
                faceIndicesB[face] = b;
                faceIndicesC[face] = c;
                if (c > maxIndex) {
                    maxIndex = c;
                }
            }
            if (type == 3) {
                a = c;
                c = (short) (indicesBuffer.readUnsignedSmart() + acc);
                acc = c;
                faceIndicesA[face] = a;
                faceIndicesB[face] = b;
                faceIndicesC[face] = c;
                if (c > maxIndex) {
                    maxIndex = c;
                }
            }
            if (type == 4) {
                short bk = a;
                a = b;
                b = bk;
                c = (short) (indicesBuffer.readUnsignedSmart() + acc);
                acc = c;
                faceIndicesA[face] = a;
                faceIndicesB[face] = b;
                faceIndicesC[face] = c;
                if (c > maxIndex) {
                    maxIndex = c;
                }
            }
        }
        maxIndex++;
    }


    /**
     * Decodes the texture mapping from the given buffers.
     * 
     * @param simpleBuffer
     *            the simple texture mappings buffer.
     * @param complexBuffer
     *            the complex texture mappings buffer.
     * @param scaleBuffer
     *            the textures scale buffer.
     * @param rotationBuffer
     *            the textures rotation buffer.
     * @param directionBuffer
     *            the textures direction buffer.
     * @param translationBuffer
     *            the textures translation buffer.
     */
    private void decodeMapping(InputBuffer simpleBuffer, InputBuffer complexBuffer, InputBuffer scaleBuffer, InputBuffer rotationBuffer, InputBuffer directionBuffer, InputBuffer translationBuffer) {
        for (int index = 0; index < numTextures; index++) {
            int type = faceMappings[index] & 0xff;
            if (type == 0) {
                textureMappingP[index] = (short) simpleBuffer.readUnsignedShort();
                textureMappingM[index] = (short) simpleBuffer.readUnsignedShort();
                textureMappingN[index] = (short) simpleBuffer.readUnsignedShort();
            }
            if (type == 1) {
                textureMappingP[index] = (short) complexBuffer.readUnsignedShort();
                textureMappingM[index] = (short) complexBuffer.readUnsignedShort();
                textureMappingN[index] = (short) complexBuffer.readUnsignedShort();
                if (version < 15) {
                    textureScaleX[index] = scaleBuffer.readUnsignedShort();
                    if (version < 14) {
                        textureScaleY[index] = scaleBuffer.readUnsignedShort();
                    } else {
                        textureScaleY[index] = scaleBuffer.read24BitInt();
                    }
                    textureScaleZ[index] = scaleBuffer.readUnsignedShort();
                } else {
                    textureScaleX[index] = scaleBuffer.read24BitInt();
                    textureScaleY[index] = scaleBuffer.read24BitInt();
                    textureScaleZ[index] = scaleBuffer.read24BitInt();
                }
                textureRotation[index] = (byte) rotationBuffer.readByte();
                textureDirection[index] = (byte) directionBuffer.readByte();
                textureSpeed[index] = translationBuffer.readByte();
            }
            if (type == 2) {
                textureMappingP[index] = (short) complexBuffer.readUnsignedShort();
                textureMappingM[index] = (short) complexBuffer.readUnsignedShort();
                textureMappingN[index] = (short) complexBuffer.readUnsignedShort();
                if (version < 15) {
                    textureScaleX[index] = scaleBuffer.readUnsignedShort();
                    if (version < 14) {
                        textureScaleY[index] = scaleBuffer.readUnsignedShort();
                    } else {
                        textureScaleY[index] = scaleBuffer.read24BitInt();
                    }
                    textureScaleZ[index] = scaleBuffer.readUnsignedShort();
                } else {
                    textureScaleX[index] = scaleBuffer.read24BitInt();
                    textureScaleY[index] = scaleBuffer.read24BitInt();
                    textureScaleZ[index] = scaleBuffer.read24BitInt();
                }
                textureRotation[index] = (byte) rotationBuffer.readByte();
                textureDirection[index] = (byte) directionBuffer.readByte();
                textureSpeed[index] = translationBuffer.readByte();
                textureTransU[index] = translationBuffer.readByte();
                textureTransV[index] = translationBuffer.readByte();
            }
            if (type == 3) {
                textureMappingP[index] = (short) complexBuffer.readUnsignedShort();
                textureMappingM[index] = (short) complexBuffer.readUnsignedShort();
                textureMappingN[index] = (short) complexBuffer.readUnsignedShort();
                if (version < 15) {
                    textureScaleX[index] = scaleBuffer.readUnsignedShort();
                    if (version < 14) {
                        textureScaleY[index] = scaleBuffer.readUnsignedShort();
                    } else {
                        textureScaleY[index] = scaleBuffer.read24BitInt();
                    }
                    textureScaleZ[index] = scaleBuffer.readUnsignedShort();
                } else {
                    textureScaleX[index] = scaleBuffer.read24BitInt();
                    textureScaleY[index] = scaleBuffer.read24BitInt();
                    textureScaleZ[index] = scaleBuffer.read24BitInt();
                }
                textureRotation[index] = (byte) rotationBuffer.readByte();
                textureDirection[index] = (byte) directionBuffer.readByte();
                textureSpeed[index] = translationBuffer.readByte();
            }
        }
    }


    /**
     * Encodes the texture mappings.
     * 
     * @param simple
     *            the simple mapping buffer.
     * @param complex
     *            the complex mapping buffer.
     * @param scale
     *            the scale buffer.
     * @param rotation
     *            the rotation buffer.
     * @param direction
     *            the direction buffer.
     * @param translation
     *            the translation buffer.
     */
    private void encodeMapping(Buffer simple, Buffer complex, Buffer scale, Buffer rotation, Buffer direction, Buffer translation) {
        for (int face = 0; face < numTextures; face++) {
            int type = faceMappings[face] & 0xff;
            if (type == 0) {
                simple.writeShort(textureMappingP[face]);
                simple.writeShort(textureMappingM[face]);
                simple.writeShort(textureMappingN[face]);
            } else {
                int scaleX = textureScaleX[face];
                int scaleY = textureScaleY[face];
                int scaleZ = textureScaleZ[face];
                if (type == 1) {
                    complex.writeShort(textureMappingP[face]);
                    complex.writeShort(textureMappingM[face]);
                    complex.writeShort(textureMappingN[face]);
                    if (version >= 15 || scaleX > 0xffff || scaleZ > 0xffff) {
                        if (version < 15) {
                            version = 15;
                        }
                        scale.writeTriByte(scaleX);
                        scale.writeTriByte(scaleY);
                        scale.writeTriByte(scaleZ);
                    } else {
                        scale.writeShort(scaleX);
                        if (version < 14 && scaleY > 0xffff) {
                            version = 14;
                        }
                        if (version < 14) {
                            scale.writeShort(scaleY);
                        } else {
                            scale.writeTriByte(scaleY);
                        }
                        scale.writeShort(scaleZ);
                    }
                    rotation.writeByte(textureRotation[face]);
                    direction.writeByte(textureDirection[face]);
                    translation.writeByte(textureSpeed[face]);
                } else if (type == 2) {
                    complex.writeShort(textureMappingP[face]);
                    complex.writeShort(textureMappingM[face]);
                    complex.writeShort(textureMappingN[face]);
                    if (version >= 15 || scaleX > 0xffff || scaleZ > 0xffff) {
                        if (version < 15) {
                            version = 15;
                        }
                        scale.writeTriByte(scaleX);
                        scale.writeTriByte(scaleY);
                        scale.writeTriByte(scaleZ);
                    } else {
                        scale.writeShort(scaleX);
                        if (version < 14 && scaleY > 0xffff) {
                            version = 14;
                        }
                        if (version < 14) {
                            scale.writeShort(scaleY);
                        } else {
                            scale.writeTriByte(scaleY);
                        }
                        scale.writeShort(scaleZ);
                    }
                    rotation.writeByte(textureRotation[face]);
                    direction.writeByte(textureDirection[face]);
                    translation.writeByte(textureSpeed[face]);
                    translation.writeByte(textureTransU[face]);
                    translation.writeByte(textureTransV[face]);
                } else if (type == 3) {
                    complex.writeShort(textureMappingP[face]);
                    complex.writeShort(textureMappingM[face]);
                    complex.writeShort(textureMappingN[face]);


                    if (version >= 15 || scaleX > 0xffff || scaleZ > 0xffff) {
                        if (version < 15) {
                            version = 15;
                        }
                        scale.writeTriByte(scaleX);
                        scale.writeTriByte(scaleY);
                        scale.writeTriByte(scaleZ);
                    } else {
                        scale.writeShort(scaleX);
                        if (version < 14 && scaleY > 0xffff) {
                            version = 14;
                        }
                        if (version < 14) {
                            scale.writeShort(scaleY);
                        } else {
                            scale.writeTriByte(scaleY);
                        }
                        scale.writeShort(scaleZ);
                    }
                    rotation.writeByte(textureRotation[face]);
                    direction.writeByte(textureDirection[face]);
                    translation.writeByte(textureSpeed[face]);
                }
            }
        }
    }


    /**
     * Encodes the indices list.
     * 
     * @param ibuffer
     *            the indices buffer.
     * @param tbuffer
     *            the indices compression type buffer.
     */
    private void emcodeIndices(Buffer ibuffer, Buffer tbuffer) {
        short lasta = 0;
        short lastb = 0;
        short lastc = 0;
        int pacc = 0;
        for (int fndex = 0; fndex < numFaces; fndex++) {
            short cura = faceIndicesA[fndex];
            short curb = faceIndicesB[fndex];
            short curc = faceIndicesC[fndex];
            if (cura == lastb && curb == lasta && curc != lastc) {
                tbuffer.writeByte(4);
                ibuffer.writeUnsignedSmart(curc - pacc);
                short back = lasta;
                lasta = lastb;
                lastb = back;
                pacc = lastc = curc;
            } else if (cura == lastc && curb == lastb && curc != lastc) {
                tbuffer.writeByte(3);
                ibuffer.writeUnsignedSmart(curc - pacc);
                lasta = lastc;
                pacc = lastc = curc;
            } else if (cura == lasta && curb == lastc && curc != lastc) {
                tbuffer.writeByte(2);
                ibuffer.writeUnsignedSmart(curc - pacc);
                lastb = lastc;
                pacc = lastc = curc;
            } else {
                tbuffer.writeByte(1);
                ibuffer.writeUnsignedSmart(cura - pacc);
                ibuffer.writeUnsignedSmart(curb - cura);
                ibuffer.writeUnsignedSmart(curc - curb);
                lasta = cura;
                lastb = curb;
                pacc = lastc = curc;
            }


        }
    }


}