package dev.openrune.rsds.client;

import com.displee.io.impl.InputBuffer;

/**
 * Created by Advo on 9/14/2024
 */
public class ModelData {
    public int[] triangleVertex1;
    public int[] triangleVertex2;
    public int[] triangleVertex3;
    public int[] vertexPositionsX;
    public int[] vertexPositionsY;
    public int[] vertexPositionsZ;
    int[] vertexSkins;
    public boolean aBoolean_217;//unused?

    int[] textureTriangleVertex1;

    int[] textureTriangleVertex2;
    int[] textureTriangleVertex3;
    int[] triangleAlphas;
    public int[] triangleRenderTypes;

    public int vertexCount;
    public int triangleCount;
    int textureTriangleCount;
    int[] triangleSkins;
    public int[] modelColors;
    public int[] triangleRenderPriorities;
    int anInt_213;
    private boolean hasExtendedVertexSkins;
    private boolean hasExtendedTriangleSkins;

    public void decode2v12(byte[] data, int i) {
        InputBuffer buf1 = new InputBuffer(data);
        InputBuffer buf2 = new InputBuffer(data);
        InputBuffer buf3 = new InputBuffer(data);
        InputBuffer buf4 = new InputBuffer(data);
        InputBuffer buf5 = new InputBuffer(data);
        InputBuffer buf6 = new InputBuffer(data);
        InputBuffer buf7 = new InputBuffer(data);
        buf1.setOffset(data.length - 23);
        this.vertexCount = buf1.readUnsignedShort();
        this.triangleCount = buf1.readUnsignedShort();
        int textureTriangleCount = buf1.readUnsignedByte();
        int footerFlags = buf1.readUnsignedByte();
        boolean hasFaceTypes = (footerFlags & 0x1) == 1;
        int modelPriority = buf1.readUnsignedByte();
        int hasFaceAlphas = buf1.readUnsignedByte();
        int hasFaceSkins = buf1.readUnsignedByte();
        int hasTextures = buf1.readUnsignedByte();
        int hasVertexSkins = buf1.readUnsignedByte();
        int modelVerticesX = buf1.readUnsignedShort();
        int modelVerticesY = buf1.readUnsignedShort();
        int modelVerticesZ = buf1.readUnsignedShort();
        int faceIndices = buf1.readUnsignedShort();
        int textureIndices = buf1.readUnsignedShort();
        int simpleTextureFaceCount = 0;
        int complexTextureFaceCount = 0;
        int cubeTextureFaceCount = 0;
        byte[] textureCoordinates = null;
        byte[] textureRenderTypes = null;
        byte[] textureTransV = null;
        byte[] textureDirection = null;
        byte[] textureTransU = null;
        byte[] textureRotation = null;
        byte[] textureScaleY = null;
        int[] textureScaleZ = null;
        int[] textureScaleX = null;
        int[] textureSpeed = null;
        short[] triangleTextures = null;
        modelColors = new int[triangleCount];
        if (textureTriangleCount > 0) {
            textureRenderTypes = new byte[textureTriangleCount];
            buf1.setOffset(0);
            int index;
            int carat = index = 0;
            while (carat < textureTriangleCount) {
                int type;
                if ((type = textureRenderTypes[index] = buf1.readByte()) == 0) {
                    simpleTextureFaceCount++;
                }
                if (type >= 1 && type <= 3) {
                    complexTextureFaceCount++;
                }
                if (type == 2) {
                    cubeTextureFaceCount++;
                }
                carat = ++index;
            }
        }
        int offset;
        int vertexFlagsOffset = offset = textureTriangleCount;
        int faceTypesOffset = offset += vertexCount;
        if (footerFlags == 1) {
            offset += triangleCount;
        }
        int faceCompressTypeOffset = offset;
        int facePrioritiesOffset = offset += triangleCount;
        if (modelPriority == 255) {
            offset += triangleCount;
        }
        int faceSkinsOffset = offset;
        if (hasFaceSkins == 1) {
            offset += triangleCount;
        }
        int vertexSkinsOffset = offset;
        if (hasVertexSkins == 1) {
            offset += vertexCount;
        }
        int faceAlphasOffset = offset;
        if (hasFaceAlphas == 1) {
            offset += triangleCount;
        }
        int faceIndicesOffset = offset;
        int faceMaterialsOffset = offset += faceIndices;
        if (hasTextures == 1) {
            offset += triangleCount * 2;
        }
        int faceTextureIndicesOffset = offset;
        int faceColorsOffset = offset += textureIndices;
        int vertexXOffsetOffset = offset += triangleCount * 2;
        int vertexYOffsetOffset = offset += modelVerticesX;
        int vertexZOffsetOffset = offset += modelVerticesY;
        int simpleTexturesOffset = offset += modelVerticesZ;
        int complexTexturesOffset = offset += simpleTextureFaceCount * 6;
        int texturesScaleOffset = offset += complexTextureFaceCount * 6;
        int texturesRotationOffset = offset += complexTextureFaceCount * 6;
        int texturesDirectionOffset = offset += complexTextureFaceCount;
        int texturesTranslationOffset = offset += complexTextureFaceCount;
        offset += complexTextureFaceCount + cubeTextureFaceCount * 2;
        vertexPositionsX = new int[vertexCount];
        vertexPositionsY = new int[vertexCount];
        vertexPositionsZ = new int[vertexCount];
        triangleVertex1 = new int[triangleCount];
        triangleVertex2 = new int[triangleCount];
        triangleVertex3 = new int[triangleCount];
        vertexSkins = new int[vertexCount];
        triangleRenderTypes = new int[triangleCount];
        triangleRenderPriorities = new int[triangleCount];
        triangleAlphas = new int[triangleCount];
        triangleSkins = new int[triangleCount];
        if (hasVertexSkins == 1) {
            vertexSkins = new int[vertexCount];
        }
        if (hasFaceTypes) {
            triangleRenderTypes = new int[triangleCount];
        }
        if (modelPriority == 255) {
            triangleRenderPriorities = new int[triangleCount];
        } else {
        }
        if (hasFaceAlphas == 1) {
            triangleAlphas = new int[triangleCount];
        }
        if (hasFaceSkins == 1) {
            triangleSkins = new int[triangleCount];
        }
        if (hasTextures == 1) {
            triangleTextures = new short[triangleCount];
        }
        if (hasTextures == 1 && textureTriangleCount > 0) {
            textureCoordinates = new byte[triangleCount];
        }
        modelColors = new int[triangleCount];
        this.textureTriangleVertex1 = null;
        this.textureTriangleVertex2 = null;
        this.textureTriangleVertex3 = null;
        if (textureTriangleCount > 0) {
            textureTriangleVertex1 = new int[textureTriangleCount];
            textureTriangleVertex2 = new int[textureTriangleCount];
            textureTriangleVertex3 = new int[textureTriangleCount];
            if (complexTextureFaceCount > 0) {
                textureScaleZ = new int[complexTextureFaceCount];
                textureSpeed = new int[complexTextureFaceCount];
                textureScaleX = new int[complexTextureFaceCount];
                textureRotation = new byte[complexTextureFaceCount];
                textureScaleY = new byte[complexTextureFaceCount];
                textureDirection = new byte[complexTextureFaceCount];
            }
            if (cubeTextureFaceCount > 0) {
                textureTransU = new byte[cubeTextureFaceCount];
                textureTransV = new byte[cubeTextureFaceCount];
            }
        }
        buf1.setOffset(vertexFlagsOffset);
        buf2.setOffset(vertexXOffsetOffset);
        buf3.setOffset(vertexYOffsetOffset);
        buf4.setOffset(vertexZOffsetOffset);
        buf5.setOffset(vertexSkinsOffset);
        readVertexPositions(buf1, buf2, buf3, buf4, buf5);
        buf1.setOffset(faceColorsOffset);
        buf2.setOffset(faceTypesOffset);
        buf3.setOffset(facePrioritiesOffset);
        buf4.setOffset(faceAlphasOffset);
        buf5.setOffset(faceSkinsOffset);
        buf6.setOffset(faceMaterialsOffset);
        buf7.setOffset(faceTextureIndicesOffset);
        readVersionedTriangleInfo(hasTextures, modelPriority, hasFaceAlphas, hasFaceSkins, footerFlags, buf1, buf2, buf3, buf4, buf5, buf6, buf7, textureCoordinates, triangleTextures);
        buf1.setOffset(faceIndicesOffset);
        buf2.setOffset(faceCompressTypeOffset);
        readTriangleVertices(buf1, buf2);
        buf1.setOffset(simpleTexturesOffset);
        buf2.setOffset(complexTexturesOffset);
        buf3.setOffset(texturesScaleOffset);
        buf4.setOffset(texturesRotationOffset);
        buf5.setOffset(texturesDirectionOffset);
        buf6.setOffset(texturesTranslationOffset);
        readVersionedTextures(buf1, buf2, buf3, buf4, buf5, buf6, textureTriangleCount, 12, textureRenderTypes, textureTransV, textureDirection, textureTransU, textureRotation, textureScaleY, textureScaleZ, textureScaleX, textureSpeed);
        if (modelPriority != 255) {
            int index;
            int carat = index = 0;
            while (carat < triangleCount) {
                triangleRenderPriorities[index] = modelPriority;
                carat = ++index;
            }
        }
    }


    public static ModelData loadModel(byte[] buffer) {
        ModelData model = new ModelData();
        if (buffer[buffer.length - 1] == -1 && buffer[buffer.length - 2] == -1) {
            model.decode2(buffer);
        } else {
            model.decode1(buffer);
        }
        return model;
    }

    @SuppressWarnings("InverseElseComparator")
    private void decode2(byte[] is) {
        InputBuffer buf1 = new InputBuffer(is);
        InputBuffer buf2 = new InputBuffer(is);
        InputBuffer buf3 = new InputBuffer(is);
        InputBuffer buf4 = new InputBuffer(is);
        InputBuffer buf5 = new InputBuffer(is);
        InputBuffer buf6 = new InputBuffer(is);
        InputBuffer buf7 = new InputBuffer(is);
        buf1.setOffset(is.length - 23);
        this.vertexCount = buf1.readUnsignedShort();
        this.triangleCount = buf1.readUnsignedShort();
        int textureTriangleCount = buf1.readUnsignedByte();
        int footerFlags = buf1.readUnsignedByte();
        boolean hasFaceTypes = (footerFlags & 0x1) == 1;//FACE_TYPES_FLAG
        boolean hasParticleEffects = (footerFlags & 0x2) == 2;
        boolean hasBillboards = (footerFlags & 0x4) == 4;
        boolean hasVersion = (footerFlags & 0x8) == 8;//VERSION_FLAG
        hasExtendedVertexSkins = (footerFlags & 0x10) == 16;
        hasExtendedTriangleSkins = (footerFlags & 0x20) == 32;
        boolean hasExtendedBillboards = (footerFlags & 0x40) == 64;
        if (!hasVersion) {
            decode2v12(is, 0); // version 12. default.
        } else {
            int version = 0;
            if (hasVersion) {
                buf1.setOffset(buf1.getOffset() - 7);
                version = buf1.readUnsignedByte();
                buf1.setOffset(buf1.getOffset() + 6);
            }
            int modelPriority = buf1.readUnsignedByte();
            int hasFaceAlphas = buf1.readUnsignedByte();
            int hasFaceSkins = buf1.readUnsignedByte();
            int hasTextures = buf1.readUnsignedByte();
            int hasVertexSkins = buf1.readUnsignedByte();
            int modelVerticesX = buf1.readUnsignedShort();
            int modelVerticesY = buf1.readUnsignedShort();
            int modelVerticesZ = buf1.readUnsignedShort();
            int faceIndices = buf1.readUnsignedShort();
            int textureIndices = buf1.readUnsignedShort();

            int numVertexSkins;
            if (hasExtendedVertexSkins) {
                numVertexSkins = buf1.readUnsignedShort();
            } else if (hasVertexSkins == 1) {
                numVertexSkins = vertexCount;
            } else {
                numVertexSkins = 0;
            }
            int numFaceSkins;
            if (hasExtendedTriangleSkins) {
                numFaceSkins = buf1.readUnsignedShort();
            } else if (hasFaceSkins == 1) {
                numFaceSkins = triangleCount;
            } else {
                numFaceSkins = 0;
            }

            int simpleTextureFaceCount = 0;
            int complexTextureFaceCount = 0;
            int cubeTextureFaceCount = 0;
            byte[] textureCoordinates = null;
            byte[] textureRenderTypes = null;
            byte[] textureTransV = null;
            byte[] textureDirection = null;
            byte[] textureTransU = null;
            byte[] textureRotation = null;
            byte[] textureScaleY = null;
            int[] textureScaleZ = null;
            int[] textureScaleX = null;
            int[] textureSpeed = null;
            short[] triangleTextures = null;
            this.modelColors = new int[triangleCount];
            if (textureTriangleCount > 0) {
                textureRenderTypes = new byte[textureTriangleCount];
                buf1.setOffset(0);
                int index;
                int carat = index = 0;
                while (carat < textureTriangleCount) {
                    int type;
                    if ((type = textureRenderTypes[index] = buf1.readByte()) == 0) {
                        simpleTextureFaceCount++;
                    }
                    if (type >= 1 && type <= 3) {
                        complexTextureFaceCount++;
                    }
                    if (type == 2) {
                        cubeTextureFaceCount++;
                    }
                    carat = ++index;
                }
            }
            int offset;
            int vertexFlagsOffset = offset = textureTriangleCount;
            int faceTypesOffset = offset += vertexCount;
            if (hasFaceTypes) {
                offset += triangleCount;
            }
            if (footerFlags == 1) {
                offset += triangleCount;
            }
            int faceCompressTypeOffset = offset;
            int facePrioritiesOffset = offset += triangleCount;
            if (modelPriority == 255) {
                offset += triangleCount;
            }
            int faceSkinsOffset = offset;
            if (hasFaceSkins == 1) {
                offset += numFaceSkins;
            }
            int vertexSkinsOffset = offset;
            if (hasVertexSkins == 1) {
                offset += numVertexSkins;
            }
            int faceAlphasOffset = offset;
            if (hasFaceAlphas == 1) {
                offset += triangleCount;
            }
            int faceIndicesOffset = offset;
            int faceMaterialsOffset = offset += faceIndices;
            if (hasTextures == 1) {
                offset += triangleCount * 2;
            }
            int faceTextureIndicesOffset = offset;
            int faceColorsOffset = offset += textureIndices;
            int vertexXOffsetOffset = offset += triangleCount * 2;
            int vertexYOffsetOffset = offset += modelVerticesX;
            int vertexZOffsetOffset = offset += modelVerticesY;
            int simpleTexturesOffset = offset += modelVerticesZ;
            int complexTexturesOffset = offset += simpleTextureFaceCount * 6;
            offset += complexTextureFaceCount * 6;
            int textureBytes = 6;
            if (version != 14) {
                if (version >= 15) {
                    textureBytes = 9;
                }
            } else {
                textureBytes = 7;
            }
            int texturesScaleOffset = offset;
            int texturesRotationOffset = offset += textureBytes * complexTextureFaceCount;
            int texturesDirectionOffset = offset += complexTextureFaceCount;
            int texturesTranslationOffset = offset += complexTextureFaceCount;
            offset += complexTextureFaceCount + cubeTextureFaceCount * 2;
            this.vertexPositionsX = new int[vertexCount];
            this.vertexPositionsY = new int[vertexCount];
            this.vertexPositionsZ = new int[vertexCount];
            triangleVertex1 = new int[triangleCount];
            triangleVertex2 = new int[triangleCount];
            triangleVertex3 = new int[triangleCount];
            vertexSkins = new int[vertexCount];
            triangleRenderTypes = new int[triangleCount];
            triangleRenderPriorities = new int[triangleCount];
            triangleAlphas = new int[triangleCount];
            triangleSkins = new int[triangleCount];
            if (hasVertexSkins == 1) {
                vertexSkins = new int[vertexCount];
            }
            if (hasFaceTypes) {
                triangleRenderTypes = new int[triangleCount];
            }
            if (modelPriority == 255) {
                triangleRenderPriorities = new int[triangleCount];
            } else {
            }
            if (hasFaceAlphas == 1) {
                triangleAlphas = new int[triangleCount];
            }
            if (hasFaceSkins == 1) {
                triangleSkins = new int[triangleCount];
            }
            if (hasTextures == 1) {
                triangleTextures = new short[triangleCount];
            }
            if (hasTextures == 1 && textureTriangleCount > 0) {
                textureCoordinates = new byte[triangleCount];
            }
            this.textureTriangleVertex1 = null;
            this.textureTriangleVertex2 = null;
            this.textureTriangleVertex3 = null;
            if (textureTriangleCount > 0) {
                textureTriangleVertex1 = new int[textureTriangleCount];
                textureTriangleVertex2 = new int[textureTriangleCount];
                textureTriangleVertex3 = new int[textureTriangleCount];
                if (complexTextureFaceCount > 0) {
                    textureScaleZ = new int[complexTextureFaceCount];
                    textureSpeed = new int[complexTextureFaceCount];
                    textureScaleX = new int[complexTextureFaceCount];
                    textureRotation = new byte[complexTextureFaceCount];
                    textureScaleY = new byte[complexTextureFaceCount];
                    textureDirection = new byte[complexTextureFaceCount];
                }
                if (cubeTextureFaceCount > 0) {
                    textureTransU = new byte[cubeTextureFaceCount];
                    textureTransV = new byte[cubeTextureFaceCount];
                }
            }
            buf1.setOffset(vertexFlagsOffset);
            buf2.setOffset(vertexXOffsetOffset);
            buf3.setOffset(vertexYOffsetOffset);
            buf4.setOffset(vertexZOffsetOffset);
            buf5.setOffset(vertexSkinsOffset);
            readVertexPositions(buf1, buf2, buf3, buf4, buf5);
            buf1.setOffset(faceColorsOffset);
            buf2.setOffset(faceTypesOffset);
            buf3.setOffset(facePrioritiesOffset);
            buf4.setOffset(faceAlphasOffset);
            buf5.setOffset(faceSkinsOffset);
            buf6.setOffset(faceMaterialsOffset);
            buf7.setOffset(faceTextureIndicesOffset);
            readVersionedTriangleInfo(hasTextures, modelPriority, hasFaceAlphas, hasFaceSkins, footerFlags, buf1, buf2, buf3, buf4, buf5, buf6, buf7, textureCoordinates, triangleTextures);
            buf1.setOffset(faceIndicesOffset);
            buf2.setOffset(faceCompressTypeOffset);
            readTriangleVertices(buf1, buf2);
            buf1.setOffset(simpleTexturesOffset);
            buf2.setOffset(complexTexturesOffset);
            buf3.setOffset(texturesScaleOffset);
            buf4.setOffset(texturesRotationOffset);
            buf5.setOffset(texturesDirectionOffset);
            buf6.setOffset(texturesTranslationOffset);
            readVersionedTextures(buf1, buf2, buf3, buf4, buf5, buf6, textureTriangleCount, version, textureRenderTypes, textureTransV, textureDirection, textureTransU, textureRotation, textureScaleY, textureScaleZ, textureScaleX, textureSpeed);
            if (modelPriority != 255) {
                int index ;
                int carat = index = 0;
                while (carat < triangleCount) {
                    triangleRenderPriorities[index] = modelPriority;
                    carat = ++index;
                }
            }
            if (triangleRenderPriorities != null) {
                int index ;
                int carat = index = 0;
                while (carat < triangleRenderPriorities.length) {
                    triangleRenderPriorities[index] = 10;
                    carat = ++index;
                }
            }
            if (this.vertexCount > 4096) {
                System.out.println("Too many vertices for this poor 317 rendering engine.");
            }
            if (version == 15) {
                downscale(2);
            }
        }
    }

    private void decode1(byte[] is) {
        InputBuffer buf1 = new InputBuffer(is);
        InputBuffer buf2 = new InputBuffer(is);
        InputBuffer buf3 = new InputBuffer(is);
        InputBuffer buf4 = new InputBuffer(is);
        InputBuffer buf5 = new InputBuffer(is);
        buf1.setOffset(is.length - 18);
        this.vertexCount = buf1.readUnsignedShort();
        this.triangleCount = buf1.readUnsignedShort();
        this.textureTriangleCount = buf1.readUnsignedByte();
        int hasTextures = buf1.readUnsignedByte();
        int modelPriority = buf1.readUnsignedByte();
        int hasFaceAlphas = buf1.readUnsignedByte();
        int hasFaceSkins = buf1.readUnsignedByte();
        int hasVertexSkins = buf1.readUnsignedByte();
        int vertexXBufIndex = buf1.readUnsignedShort();
        int vertexYBufIndex = buf1.readUnsignedShort();
        int vertexZBufIndex = buf1.readUnsignedShort();
        int triangleIndicesBufIndex = buf1.readUnsignedShort();
        int position = 0;
        int vertexFlagsOffset = position;
        position += this.vertexCount;
        int facesCompressTypeOffset = position;
        position += this.triangleCount;
        int facePrioritiesOffset = position;
        if (modelPriority == 255) {
            position += this.triangleCount;
        } else {
            facePrioritiesOffset = -modelPriority - 1;
        }
        int faceSkinsOffset = position;
        if (hasFaceSkins == 1) {
            position += this.triangleCount;
        } else {
            faceSkinsOffset = -1;
        }
        int faceTypesOffset = position;
        if (hasTextures == 1) {
            position += this.triangleCount;
        } else {
            faceTypesOffset = -1;
        }
        int vertexSkinsOffset = position;
        if (hasVertexSkins == 1) {
            position += this.vertexCount;
        } else {
            vertexSkinsOffset = -1;
        }
        int faceAlphasOffset = position;
        if (hasFaceAlphas == 1) {
            position += this.triangleCount;
        } else {
            faceAlphasOffset = -1;
        }
        int faceIndicesOffset = position;
        position += triangleIndicesBufIndex;
        int faceColorsOffset = position;
        position += this.triangleCount * 2;
        int faceMappingsOffset = position;
        position += this.textureTriangleCount * 6;
        int vertexXOffsetOffset = position;
        position += vertexXBufIndex;
        int vertexYOffsetOffset = position;
        position += vertexYBufIndex;
        int vertexZOffsetOffset = position;
        position += vertexZBufIndex;

        aBoolean_217 = false;
        vertexPositionsX = new int[vertexCount];
        vertexPositionsY = new int[vertexCount];
        vertexPositionsZ = new int[vertexCount];
        triangleVertex1 = new int[triangleCount];
        triangleVertex2 = new int[triangleCount];
        triangleVertex3 = new int[triangleCount];
        textureTriangleVertex1 = new int[textureTriangleCount];
        textureTriangleVertex2 = new int[textureTriangleCount];
        textureTriangleVertex3 = new int[textureTriangleCount];
        if (vertexSkinsOffset >= 0) {
            vertexSkins = new int[vertexCount];
        }
        if (faceTypesOffset >= 0) {
            triangleRenderTypes = new int[triangleCount];
        }
        if (facePrioritiesOffset >= 0) {
            triangleRenderPriorities = new int[triangleCount];
        } else {
            anInt_213 = -facePrioritiesOffset - 1;
        }
        if (faceAlphasOffset >= 0) {
            triangleAlphas = new int[triangleCount];
        }
        if (faceSkinsOffset >= 0) {
            triangleSkins = new int[triangleCount];
        }
        modelColors = new int[triangleCount];
        buf1.setOffset(vertexFlagsOffset);
        buf2.setOffset(vertexXOffsetOffset);
        buf3.setOffset(vertexYOffsetOffset);
        buf4.setOffset(vertexZOffsetOffset);
        buf5.setOffset(vertexSkinsOffset);
        readVertexPositions(buf1, buf2, buf3, buf4, buf5);
        buf1.setOffset(faceColorsOffset);
        buf2.setOffset(faceTypesOffset);
        buf3.setOffset(facePrioritiesOffset);
        buf4.setOffset(faceAlphasOffset);
        buf5.setOffset(faceSkinsOffset);
        readUnversionedTriangleInfo(buf1, buf2, buf3, buf4, buf5);
        buf1.setOffset(faceIndicesOffset);
        buf2.setOffset(facesCompressTypeOffset);
        readTriangleVertices(buf1, buf2);
        buf1.setOffset(faceMappingsOffset);
        readUnversionedTextureVertices(buf1);
    }

    private void readUnversionedTriangleInfo(InputBuffer buf1, InputBuffer buf2, InputBuffer buf3, InputBuffer buf4, InputBuffer buf5) {
        int i_557_;
        int i_562_ = i_557_ = 0;
        while (i_562_ < triangleCount) {
            modelColors[i_557_] = buf1.readUnsignedShort();
            if (triangleRenderTypes != null) {
                triangleRenderTypes[i_557_] = buf2.readUnsignedByte();
            }
            if (triangleRenderPriorities != null) {
                triangleRenderPriorities[i_557_] = buf3.readUnsignedByte();
            }
            if (triangleAlphas != null) {
                triangleAlphas[i_557_] = buf4.readUnsignedByte();
            }
            if (triangleSkins != null) {
                triangleSkins[i_557_] = buf5.readUnsignedByte();
            }
            i_562_ = ++i_557_;
        }
    }

    private void readUnversionedTextureVertices(InputBuffer buf1) {
        int i_567_;
        int i_570_ = i_567_ = 0;
        while (i_570_ < textureTriangleCount) {
            textureTriangleVertex1[i_567_] = buf1.readUnsignedShort();
            textureTriangleVertex2[i_567_] = buf1.readUnsignedShort();
            textureTriangleVertex3[i_567_] = buf1.readUnsignedShort();
            i_570_ = ++i_567_;
        }
    }

    private void readVersionedTriangleInfo(int hasTextures, int modelPriority, int hasFaceAlphas, int hasFaceSkins, int footerFlags, InputBuffer buf1, InputBuffer buf2, InputBuffer buf3, InputBuffer buf4, InputBuffer buf5, InputBuffer buf6, InputBuffer buf7, byte[] textureCoordinates, short[] triangleTextures) {
        int index;
        int carat = index = 0;
        while (carat < triangleCount) {
            modelColors[index] = buf1.readUnsignedShort();
            if (footerFlags == 1) {
                triangleRenderTypes[index] = buf2.readByte();
                if (triangleRenderTypes[index] == 2) {
                    modelColors[index] = 65535;
                }
                triangleRenderTypes[index] = 0;
            }
            if (modelPriority == 255) {
                triangleRenderPriorities[index] = buf3.readByte();
            }
            if (hasFaceAlphas == 1) {
                triangleAlphas[index] = buf4.readByte();
                if (triangleAlphas[index] < 0) {
                    triangleAlphas[index] = triangleAlphas[index] + 256;
                }
            }
            if (hasFaceSkins == 1) {
                if (hasExtendedTriangleSkins) {
                    triangleSkins[index] = buf5.readUnsignedSmart() -1;//TODO readSmartNS
                } else {
                    triangleSkins[index] = buf5.readUnsignedByte();
                    if (triangleSkins[index] == 255) {
                        triangleSkins[index] = -1;
                    }
                }
            }
            if (hasTextures == 1) {
                triangleTextures[index] = (short) (buf6.readUnsignedShort() - 1);
            }
            if (textureCoordinates != null) {
                if (triangleTextures[index] != -1) {
                    textureCoordinates[index] = (byte) (buf7.readUnsignedByte() - 1);
                } else {
                    textureCoordinates[index] = (byte) -1;
                }
            }
            carat = ++index;
        }
    }



    private void readVertexPositions(InputBuffer buf1, InputBuffer buf2, InputBuffer buf3, InputBuffer buf4, InputBuffer buf5) {
        int lastXOffset = 0;
        int lastYOffset = 0;
        int lastZOffset = 0;
        int index;
        int carat = index = 0;
        while (carat < vertexCount) {
            int pflag = buf1.readUnsignedByte();
            int xOffset = 0;
            if ((pflag & 0x1) != 0) {
                xOffset = buf2.readSmart();
            }
            int yOffset = 0;
            if ((pflag & 0x2) != 0) {
                yOffset = buf3.readSmart();
            }
            int zOffset = 0;
            if ((pflag & 0x4) != 0) {
                zOffset = buf4.readSmart();
            }
            vertexPositionsX[index] = lastXOffset + xOffset;
            vertexPositionsY[index] = lastYOffset + yOffset;
            vertexPositionsZ[index] = lastZOffset + zOffset;
            lastXOffset = vertexPositionsX[index];
            lastYOffset = vertexPositionsY[index];
            lastZOffset = vertexPositionsZ[index];
            if (vertexSkins != null) {
                if (hasExtendedVertexSkins) {
                    vertexSkins[index] = buf5.readUnsignedSmart() -1;//TODO readSmartNS
                } else {
                    vertexSkins[index] = buf5.readUnsignedByte();
                    if (vertexSkins[index] == 255) {
                        vertexSkins[index] = -1;
                    }
                }
            }
            carat = ++index;
        }
    }

    private void readTriangleVertices(InputBuffer buf1, InputBuffer buf2) {
        int vertex1 = 0;
        int vertex2 = 0;
        int vertex3 = 0;
        int offset = 0;
        int carat;
        int index = carat = 0;
        while (index < triangleCount) {
            int type = buf2.readUnsignedByte();
            if (type == 1) {
                offset = vertex1 = buf1.readSmart() + offset;
                offset = vertex2 = buf1.readSmart() + offset;
                offset = vertex3 = buf1.readSmart() + offset;
                triangleVertex1[carat] = vertex1;
                triangleVertex2[carat] = vertex2;
                triangleVertex3[carat] = vertex3;
            }
            if (type == 2) {
                vertex2 = vertex3;
                offset = vertex3 = buf1.readSmart() + offset;
                triangleVertex1[carat] = vertex1;
                triangleVertex2[carat] = vertex2;
                triangleVertex3[carat] = vertex3;
            }
            if (type == 3) {
                vertex1 = vertex3;
                offset = vertex3 = buf1.readSmart() + offset;
                triangleVertex1[carat] = vertex1;
                triangleVertex2[carat] = vertex2;
                triangleVertex3[carat] = vertex3;
            }
            if (type == 4) {
                int pos1 = vertex1;
                vertex1 = vertex2;
                vertex2 = pos1;
                offset = vertex3 = buf1.readSmart() + offset;
                triangleVertex1[carat] = vertex1;
                triangleVertex2[carat] = vertex2;
                triangleVertex3[carat] = vertex3;
            }
            index = ++carat;
        }
    }

    private void readVersionedTextures(InputBuffer buf1, InputBuffer buf2, InputBuffer buf3, InputBuffer buf4, InputBuffer buf5, InputBuffer buf6, int textureTriangleCount, int version, byte[] textureRenderTypes, byte[] textureTransV, byte[] textureDirection, byte[] textureTransU, byte[] textureRotation, byte[] textureScaleY, int[] textureScaleZ, int[] textureScaleX, int[] textureSpeed) {
        int index;
        int carat = index = 0;
        while (carat < textureTriangleCount) {
            int textureRenderType = textureRenderTypes[index] & 0xff;
            if (textureRenderType == 0) {
                textureTriangleVertex1[index] = buf1.readUnsignedShort();
                textureTriangleVertex2[index] = buf1.readUnsignedShort();
                textureTriangleVertex3[index] = buf1.readUnsignedShort();
            }
            if (textureRenderType == 1) {
                textureTriangleVertex1[index] = buf2.readUnsignedShort();
                textureTriangleVertex2[index] = buf2.readUnsignedShort();
                textureTriangleVertex3[index] = buf2.readUnsignedShort();
                if (version < 15) {
                    textureScaleZ[index] = buf3.readUnsignedShort();
                    if (version < 14) {
                        textureSpeed[index] = buf3.readUnsignedShort();
                    } else {
                        textureSpeed[index] = buf3.read24BitInt();
                    }
                    textureScaleX[index] = buf3.readUnsignedShort();
                } else {
                    textureScaleZ[index] = buf3.read24BitInt();
                    textureSpeed[index] = buf3.read24BitInt();
                    textureScaleX[index] = buf3.read24BitInt();
                }
                textureRotation[index] = buf4.readByte();
                textureScaleY[index] = buf5.readByte();
                textureDirection[index] = buf6.readByte();
            }
            if (textureRenderType == 2) {
                textureTriangleVertex1[index] = buf2.readUnsignedShort();
                textureTriangleVertex2[index] = buf2.readUnsignedShort();
                textureTriangleVertex3[index] = buf2.readUnsignedShort();
                if (version >= 15) {
                    textureScaleZ[index] = buf3.read24BitInt();
                    textureSpeed[index] = buf3.read24BitInt();
                    textureScaleX[index] = buf3.read24BitInt();
                } else {
                    textureScaleZ[index] = buf3.readUnsignedShort();
                    if (version < 14) {
                        textureSpeed[index] = buf3.readUnsignedShort();
                    } else {
                        textureSpeed[index] = buf3.read24BitInt();
                    }
                    textureScaleX[index] = buf3.readUnsignedShort();
                }
                textureRotation[index] = buf4.readByte();
                textureScaleY[index] = buf5.readByte();
                textureDirection[index] = buf6.readByte();
                textureTransU[index] = buf6.readByte();
                textureTransV[index] = buf6.readByte();
            }
            if (textureRenderType == 3) {
                textureTriangleVertex1[index] = buf2.readUnsignedShort();
                textureTriangleVertex2[index] = buf2.readUnsignedShort();
                textureTriangleVertex3[index] = buf2.readUnsignedShort();
                if (version < 15) {
                    textureScaleZ[index] = buf3.readUnsignedShort();
                    if (version < 14) {
                        textureSpeed[index] = buf3.readUnsignedShort();
                    } else {
                        textureSpeed[index] = buf3.read24BitInt();
                    }
                    textureScaleX[index] = buf3.readUnsignedShort();
                } else {
                    textureScaleZ[index] = buf3.read24BitInt();
                    textureSpeed[index] = buf3.read24BitInt();
                    textureScaleX[index] = buf3.read24BitInt();
                }
                textureRotation[index] = buf4.readByte();
                textureScaleY[index] = buf5.readByte();
                textureDirection[index] = buf6.readByte();
            }
            carat = ++index;
        }
    }


    public void downscale(int factor) {
        int i_420_;
        int i_419_ = i_420_ = 0;
        while (i_419_ < vertexCount) {
            vertexPositionsX[i_420_] = vertexPositionsX[i_420_] >> factor;
            vertexPositionsY[i_420_] = vertexPositionsY[i_420_] >> factor;
            vertexPositionsZ[i_420_] = vertexPositionsZ[i_420_] >> factor;
            i_419_ = ++i_420_;
        }
    }
}
