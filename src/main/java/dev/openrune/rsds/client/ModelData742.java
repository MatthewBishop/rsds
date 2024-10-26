package dev.openrune.rsds.client;


import com.displee.io.impl.InputBuffer;
import com.wycody.engine.media.mesh.FaceBillboard;
import com.wycody.engine.media.particle.*;


/**
 * Created at: Apr 11, 2017 1:04:42 AM
 * 
 * @author Walied-Yassen
 */
public class ModelData742 {


    /**
     * The default mesh version.
     */
    protected static final int DEFAULT_VERSION = 12;
    public boolean aBoolean_217 = false;


    /**
     * The model format version. (default is 12)
     */
    protected int version;


    /**
     * The amount of vertices stored within this mesh.
     */
    protected int numVertices;


    /**
     * The amount of faces stored within this mesh.
     */
    protected int numFaces;


    /**
     * The amount of textured faces stored within this mesh.
     */
    protected int numTextures;


    /**
     * The model itself priority.
     */
    protected byte priority;


    /**
     * The biggest face index.
     */
    protected int maxIndex;


    /**
     * The vertices x position.
     */
    protected int[] verticesX;


    /**
     * The vertices y position.
     */
    protected int[] verticesY;


    /**
     * The vertices z position.
     */
    protected int[] verticesZ;


    /**
     * The vertex skins.
     */
    protected int[] vertexSkins;


    /**
     * The face point A vertex indices.
     */
    protected int[] faceIndicesA;


    /**
     * The face point B vertex indices.
     */
    protected int[] faceIndicesB;


    /**
     * The face point C vertex indices.
     */
    protected int[] faceIndicesC;


    /**
     * The face types.
     */
    protected int[] faceTypes;


    /**
     * The face priorities.
     */
    protected int[] facePriorities;


    /**
     * The face alphas.
     */
    protected int[] faceAlphas;


    /**
     * The face texture indices.
     */
    protected byte[] faceTextures;


    /**
     * The face colors.
     */
    protected int[] faceColors;


    /**
     * The face materials.
     */
    protected int[] faceMaterials;


    /**
     * The face skins.
     */
    protected int[] faceSkins;


    /**
     * The face mappings.
     */
    protected byte[] faceMappings;


    /**
     * The face texture mapping P value.
     */
    protected int[] textureMappingP;


    /**
     * The face texture mapping M value.
     */
    protected int[] textureMappingM;


    /**
     * The face texture mapping N value.
     */
    protected int[] textureMappingN;


    /**
     * The face texture scale x.
     */
    protected int[] textureScaleX;


    /**
     * The face texture scale y.
     */
    protected int[] textureScaleY;


    /**
     * The face texture scale y.
     */
    protected int[] textureScaleZ;


    /**
     * The face texture rotation.
     */
    protected byte[] textureRotation;


    /**
     * The face texture direction.
     */
    protected byte[] textureDirection;


    /**
     * The face texture speed.
     */
    protected int[] textureSpeed;


    /**
     * The face texture x translations.
     */
    protected int[] textureTransV;


    /**
     * The face texture y translations.
     */
    protected int[] textureTransU;


    /**
     * The particle emitters.
     */
    protected EmissiveTriangle[] emitters;


    /**
     * The particle effectors.
     */
    protected EffectiveVertex[] effectors;


    /**
     * The billboards.
     */
    protected FaceBillboard[] billboards;


    public static ModelData742 loadModel(byte[] buffer) {
        return new ModelData742(buffer);
    }

    /**
     * Constructs a new {@link ModelData742} object instance.
     * 
     * @param data
     *            the raw mesh file data.
     */
    public ModelData742(byte[] data) {
        maxIndex = 0;
        numFaces = 0;
        priority = (byte) 0;
        numTextures = 0;
        decode(data);
    }


    /**
     * Constructs a new {@link ModelData742} object instance.
     * 
     * @param numVertices
     *            the amount of vertices within this mesh.
     * @param numFaces
     *            the amount of faces within this mesh.
     * @param numTexturedFaces
     *            the amount of textured faces within this mesh.
     */
    public ModelData742(int numVertices, int numFaces, int numTexturedFaces) {
        version = DEFAULT_VERSION;
        verticesX = new int[numVertices];
        verticesY = new int[numVertices];
        verticesZ = new int[numVertices];
        vertexSkins = new int[numVertices];
        faceIndicesA = new int[numFaces];
        faceIndicesB = new int[numFaces];
        faceIndicesC = new int[numFaces];
        faceTypes = new int[numFaces];
        facePriorities = new int[numFaces];
        faceAlphas = new int[numFaces];
        faceTextures = new byte[numFaces];
        faceColors = new int[numFaces];
        faceMaterials = new int[numFaces];
        faceSkins = new int[numFaces];
        if (numTexturedFaces > 0) {
            faceMappings = new byte[numTexturedFaces];
            textureMappingP = new int[numTexturedFaces];
            textureMappingM = new int[numTexturedFaces];
            textureMappingN = new int[numTexturedFaces];
            textureScaleX = new int[numTexturedFaces];
            textureScaleY = new int[numTexturedFaces];
            textureScaleZ = new int[numTexturedFaces];
            textureRotation = new byte[numTexturedFaces];
            textureDirection = new byte[numTexturedFaces];
            textureSpeed = new int[numTexturedFaces];
            textureTransU = new int[numTexturedFaces];
            textureTransV = new int[numTexturedFaces];
        }
    }


    /**
     * Deserializes this {@link ModelData742} instance from the specified {@code data}
     * buffer.
     * 
     * @param data
     *            the model data.
     */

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
            faceIndicesA = new int[numFaces];
            faceIndicesB = new int[numFaces];
            faceIndicesC = new int[numFaces];
            if (hasVertexSkins == 1) {
                vertexSkins = new int[numVertices];
            }
            if (hasFaceTypes) {
                faceTypes = new int[numFaces];
            }
            if (modelPriority == 255) {
                facePriorities = new int[numFaces];
            } else {
                priority = (byte) modelPriority;
            }
            if (hasFaceAlpha == 1) {
                faceAlphas = new int[numFaces];
            }
            if (hasFaceSkins == 1) {
                faceSkins = new int[numFaces];
            }
            if (hasFaceTextures == 1) {
                faceMaterials = new int[numFaces];
            }
            if (hasFaceTextures == 1 && numTextures > 0) {
                faceTextures = new byte[numFaces];
            }
            faceColors = new int[numFaces];
            if (numTextures > 0) {
                textureMappingP = new int[numTextures];
                textureMappingM = new int[numTextures];
                textureMappingN = new int[numTextures];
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
                    xOffset = second.readSmart();
                }
                int yOffset = 0;
                if ((pflag & 0x2) != 0) {
                    yOffset = third.readSmart();
                }
                int zOffset = 0;
                if ((pflag & 0x4) != 0) {
                    zOffset = fourth.readSmart();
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
//                        if (vertexSkins[vertex] == 255) {
//                            vertexSkins[vertex] = -1;
//                        }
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
//                        if (faceSkins[face] == 255) {
//                            faceSkins[face] = -1;
//                        }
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
                            pri = (byte) facePriorities[face];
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
            if (version == 15) {
                downscale(2);
            }
        } else {
            aBoolean_217 = false;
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
            faceIndicesA = new int[numFaces];
            faceIndicesB = new int[numFaces];
            faceIndicesC = new int[numFaces];
            if (numTextures > 0) {
                faceMappings = new byte[numTextures];
                textureMappingP = new int[numTextures];
                textureMappingM = new int[numTextures];
                textureMappingN = new int[numTextures];
            }
            if (hasVertexSkins == 1) {
                vertexSkins = new int[numVertices];
            }
            if (hasFaceTypes == 1) {
                faceTypes = new int[numFaces];
                faceTextures = new byte[numFaces];
                faceMaterials = new int[numFaces];
            }
            if (modelPriority == 255) {
                facePriorities = new int[numFaces];
            } else {
                priority = (byte) modelPriority;
            }
            if (hasFaceAlpha == 1) {
                faceAlphas = new int[numFaces];
            }
            if (hasFaceSkins == 1) {
                faceSkins = new int[numFaces];
            }
            faceColors = new int[numFaces];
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
                    xOffset = second.readSmart();
                }
                int yOffset = 0;
                if ((pflag & 0x2) != 0) {
                    yOffset = third.readSmart();
                }
                int zOffset = 0;
                if ((pflag & 0x4) != 0) {
                    zOffset = fourth.readSmart();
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
                    a = (short) (first.readSmart() + acc);
                    acc = a;
                    b = (short) (first.readSmart() + acc);
                    acc = b;
                    c = (short) (first.readSmart() + acc);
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
                    c = (short) (first.readSmart() + acc);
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
                    c = (short) (first.readSmart() + acc);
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
                    c = (short) (first.readSmart() + acc);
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
                a = (short) (indicesBuffer.readSmart() + acc);
                acc = a;
                b = (short) (indicesBuffer.readSmart() + acc);
                acc = b;
                c = (short) (indicesBuffer.readSmart() + acc);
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
                c = (short) (indicesBuffer.readSmart() + acc);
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
                c = (short) (indicesBuffer.readSmart() + acc);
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
                c = (short) (indicesBuffer.readSmart() + acc);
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

    public void downscale(int factor) {
        int i_420_;
        int i_419_ = i_420_ = 0;
        while (i_419_ < numVertices) {
            verticesX[i_420_] = verticesX[i_420_] >> factor;
            verticesY[i_420_] = verticesY[i_420_] >> factor;
            verticesZ[i_420_] = verticesZ[i_420_] >> factor;
            i_419_ = ++i_420_;
        }
    }
}