package dev.openrune.rsds.client;

import com.displee.io.impl.InputBuffer;
import dev.openrune.rsds.fs.def.Animation;
import dev.openrune.rsds.fs.def.Skins;

public final class Model extends Renderable {

    private static int[][] anIntArrayArray_177;
    private static int[][] anIntArrayArray_194;
    private static boolean[] aBooleanArray_152;
    private static boolean[] aBooleanArray_198;
    private static int[] anIntArray_148;
    public static int[] anIntArray_150;
    static int[] anIntArray_151;
    static int[] anIntArray_154;
    private static int[] anIntArray_158;
    private static int[] anIntArray_160;
    private static int[] anIntArray_161;
    public static int[] anIntArray_164;
    private static int[] anIntArray_169;
    private static int[] anIntArray_175;
    private static int[] anIntArray_179;
    private static final int[] anIntArray_180;
    private static final int[] anIntArray_187;
    private static int[] anIntArray_188;
    private static int[] anIntArray_193 = new int[2000];
    private static int[] anIntArray_195;
    private static int[] anIntArray_199;
    private static int[] anIntArray_200;
    private static int[] anIntArray_202 = new int[2000];
    private static int[] anIntArray_203;
    public static final int[] anIntArray_206;
    private static int[] anIntArray_207;
    private static final int[] anIntArray_214;
    public static boolean aBoolean_212;
    private static int anInt_157;
    public static int anInt_162;
    private static int anInt_167;
    public static int anInt_176;
    public static int anInt_184;
    private static int anInt_192;
    public static final Model model = new Model();

    static {
        anIntArray_169 = new int[2000];
        anIntArray_161 = new int[2000];
        aBooleanArray_152 = new boolean[4096];
        aBooleanArray_198 = new boolean[4096];
        anIntArray_148 = new int[4096];
        anIntArray_199 = new int[4096];
        anIntArray_207 = new int[4096];
        anIntArray_188 = new int[4096];
        anIntArray_160 = new int[4096];
        anIntArray_195 = new int[4096];
        anIntArray_200 = new int[1500];
        anIntArrayArray_177 = new int[1500][512];
        anIntArray_158 = new int[12];
        anIntArrayArray_194 = new int[12][2000];
        anIntArray_203 = new int[2000];
        anIntArray_179 = new int[2000];
        anIntArray_175 = new int[12];
        anIntArray_214 = new int[10];
        anIntArray_180 = new int[10];
        anIntArray_187 = new int[10];
        anIntArray_206 = new int[1000];
        anIntArray_150 = Rasterizer3D.anIntArray_137;
        anIntArray_164 = Rasterizer3D.anIntArray_121;
        anIntArray_154 = Rasterizer3D.anIntArray_129;
        anIntArray_151 = Rasterizer3D.anIntArray_133;
    }

    private static int int_method85(int i, int i_547_, int i_548_) {
        if ((i_548_ & 0x2) == 2) {
            if (i_547_ < 0) {
                i_547_ = 0;
            } else if (i_547_ > 127) {
                i_547_ = 127;
            }
            return i_547_ = 127 - i_547_;
        }
        if ((i_547_ = i_547_ * (i & 0x7f) >> 7) < 2) {
            i_547_ = 2;
        } else if (i_547_ > 126) {
            i_547_ = 126;
        }
        return (i & 0xff80) + i_547_;
    }

    public static Model createModel(byte[] is) {
        return new Model(is);
    }

    public static Model decode1(byte[] is) {
        int i = 0;//lmfao
        return new Model(is, i);
    }

    public int[][] anIntArrayArray_173;
    public int[][] anIntArrayArray_209;
    public int[] triangleVertex2;
    private int[] triangleSkins;
    private int[] textureTriangleVertex2;
    private int[] anIntArray_156;
    private int[] textureTriangleVertex1;
    public int[] triangleRenderPriorities;
    public int[] modelColors;
    public int[] triangleRenderTypes;
    private int[] anIntArray_171;
    private int[] vertexSkins;
    private int[] anIntArray_182;
    private int[] triangleAlphas;
    public int[] anIntArray_189;
    public int[] triangleVertex3;
    public int[] anIntArray_191;
    public int[] triangleVertex1;
    public int[] anIntArray_205;
    private int[] textureTriangleVertex3;
    VertexNormal[] aVertexNormaArray;
    public boolean aBoolean_211 = false;
    public boolean aBoolean_217;
    public int vertexCount;
    public int anInt_149;
    public int anInt_159;
    public int anInt_170;
    private int anInt_172;
    public int anInt_181;
    private int textureTriangleCount;
    private int anInt_196;
    public int triangleCount;
    public int anInt_201;
    public int anInt_210;
    private int anInt_213;
    public int anInt_216;

    private Model() {
        aBoolean_217 = false;
    }

    public Model(Model[] models) {
        int i = 2;
        aBoolean_217 = false;
        boolean bool = false;
        boolean bool_349_ = false;
        boolean bool_350_ = false;
        boolean bool_351_ = false;
        vertexCount = 0;
        triangleCount = 0;
        textureTriangleCount = 0;
        anInt_213 = -1;
        int i_353_;
        int i_352_ = i_353_ = 0;
        while (i_352_ < i) {
            Model var_a_sub_46_354_;
            if ((var_a_sub_46_354_ = models[i_353_]) != null) {
                vertexCount += var_a_sub_46_354_.vertexCount;
                triangleCount += var_a_sub_46_354_.triangleCount;
                textureTriangleCount += var_a_sub_46_354_.textureTriangleCount;
                bool = bool | var_a_sub_46_354_.triangleRenderTypes != null;
                if (var_a_sub_46_354_.triangleRenderPriorities != null) {
                    bool_349_ = true;
                } else {
                    if (anInt_213 == -1) {
                        anInt_213 = var_a_sub_46_354_.anInt_213;
                    }
                    if (anInt_213 != var_a_sub_46_354_.anInt_213) {
                        bool_349_ = true;
                    }
                }
                bool_350_ = bool_350_
                        | var_a_sub_46_354_.triangleAlphas != null;
                bool_351_ = bool_351_ | var_a_sub_46_354_.modelColors != null;
            }
            i_352_ = ++i_353_;
        }
        anIntArray_205 = new int[vertexCount];
        anIntArray_191 = new int[vertexCount];
        anIntArray_189 = new int[vertexCount];
        triangleVertex1 = new int[triangleCount];
        triangleVertex2 = new int[triangleCount];
        triangleVertex3 = new int[triangleCount];
        anIntArray_182 = new int[triangleCount];
        anIntArray_156 = new int[triangleCount];
        anIntArray_171 = new int[triangleCount];
        textureTriangleVertex1 = new int[textureTriangleCount];
        textureTriangleVertex2 = new int[textureTriangleCount];
        textureTriangleVertex3 = new int[textureTriangleCount];
        if (bool) {
            triangleRenderTypes = new int[triangleCount];
        }
        if (bool_349_) {
            triangleRenderPriorities = new int[triangleCount];
        }
        if (bool_350_) {
            triangleAlphas = new int[triangleCount];
        }
        if (bool_351_) {
            modelColors = new int[triangleCount];
        }
        vertexCount = 0;
        triangleCount = 0;
        textureTriangleCount = 0;
        i_353_ = 0;
        int i_356_;
        int i_355_ = i_356_ = 0;
        while (i_355_ < i) {
            Model var_a_sub_46_357_;
            if ((var_a_sub_46_357_ = models[i_356_]) != null) {
                int i_358_ = vertexCount;
                int i_360_;
                int i_359_ = i_360_ = 0;
                while (i_359_ < var_a_sub_46_357_.vertexCount) {
                    anIntArray_205[vertexCount] = var_a_sub_46_357_.anIntArray_205[i_360_];
                    anIntArray_191[vertexCount] = var_a_sub_46_357_.anIntArray_191[i_360_];
                    anIntArray_189[vertexCount] = var_a_sub_46_357_.anIntArray_189[i_360_];
                    vertexCount++;
                    i_359_ = ++i_360_;
                }
                int i_361_ = i_360_ = 0;
                while (i_361_ < var_a_sub_46_357_.triangleCount) {
                    triangleVertex1[triangleCount] = var_a_sub_46_357_.triangleVertex1[i_360_]
                            + i_358_;
                    triangleVertex2[triangleCount] = var_a_sub_46_357_.triangleVertex2[i_360_]
                            + i_358_;
                    triangleVertex3[triangleCount] = var_a_sub_46_357_.triangleVertex3[i_360_]
                            + i_358_;
                    anIntArray_182[triangleCount] = var_a_sub_46_357_.anIntArray_182[i_360_];
                    anIntArray_156[triangleCount] = var_a_sub_46_357_.anIntArray_156[i_360_];
                    anIntArray_171[triangleCount] = var_a_sub_46_357_.anIntArray_171[i_360_];
                    if (bool) {
                        if (var_a_sub_46_357_.triangleRenderTypes == null) {
                            triangleRenderTypes[triangleCount] = 0;
                        } else {
                            int i_362_;
                            if (((i_362_ = var_a_sub_46_357_.triangleRenderTypes[i_360_]) & 0x2) == 2) {
                                i_362_ += i_353_ << 2;
                            }
                            triangleRenderTypes[triangleCount] = i_362_;
                        }
                    }
                    if (bool_349_) {
                        if (var_a_sub_46_357_.triangleRenderPriorities == null) {
                            triangleRenderPriorities[triangleCount] = var_a_sub_46_357_.anInt_213;
                        } else {
                            triangleRenderPriorities[triangleCount] = var_a_sub_46_357_.triangleRenderPriorities[i_360_];
                        }
                    }
                    if (bool_350_) {
                        if (var_a_sub_46_357_.triangleAlphas == null) {
                            triangleAlphas[triangleCount] = 0;
                        } else {
                            triangleAlphas[triangleCount] = var_a_sub_46_357_.triangleAlphas[i_360_];
                        }
                    }
                    if (bool_351_ && var_a_sub_46_357_.modelColors != null) {
                        modelColors[triangleCount] = var_a_sub_46_357_.modelColors[i_360_];
                    }
                    triangleCount++;
                    i_361_ = ++i_360_;
                }
                int i_363_ = i_360_ = 0;
                while (i_363_ < var_a_sub_46_357_.textureTriangleCount) {
                    textureTriangleVertex1[textureTriangleCount] = var_a_sub_46_357_.textureTriangleVertex1[i_360_]
                            + i_358_;
                    textureTriangleVertex2[textureTriangleCount] = var_a_sub_46_357_.textureTriangleVertex2[i_360_]
                            + i_358_;
                    textureTriangleVertex3[textureTriangleCount] = var_a_sub_46_357_.textureTriangleVertex3[i_360_]
                            + i_358_;
                    textureTriangleCount++;
                    i_363_ = ++i_360_;
                }
                i_353_ += var_a_sub_46_357_.textureTriangleCount;
            }
            i_355_ = ++i_356_;
        }
        void_method38();
    }

    public Model(boolean bool, boolean bool_142_, Model var_a_sub_46_143_) {
        aBoolean_217 = false;
        vertexCount = var_a_sub_46_143_.vertexCount;
        triangleCount = var_a_sub_46_143_.triangleCount;
        textureTriangleCount = var_a_sub_46_143_.textureTriangleCount;
        if (bool) {
            anIntArray_191 = new int[vertexCount];
            System.arraycopy(var_a_sub_46_143_.anIntArray_191, 0,
                    anIntArray_191, 0, vertexCount);
        } else {
            anIntArray_191 = var_a_sub_46_143_.anIntArray_191;
        }
        if (bool_142_) {
            anIntArray_182 = new int[triangleCount];
            anIntArray_156 = new int[triangleCount];
            anIntArray_171 = new int[triangleCount];
            int i_144_;
            int i = i_144_ = 0;
            while (i < triangleCount) {
                anIntArray_182[i_144_] = var_a_sub_46_143_.anIntArray_182[i_144_];
                anIntArray_156[i_144_] = var_a_sub_46_143_.anIntArray_156[i_144_];
                anIntArray_171[i_144_] = var_a_sub_46_143_.anIntArray_171[i_144_];
                i = ++i_144_;
            }
            triangleRenderTypes = new int[triangleCount];
            if (var_a_sub_46_143_.triangleRenderTypes == null) {
                int i_145_ = i_144_ = 0;
                while (i_145_ < triangleCount) {
                    triangleRenderTypes[i_144_] = 0;
                    i_145_ = ++i_144_;
                }
            } else {
                System.arraycopy(var_a_sub_46_143_.triangleRenderTypes, 0,
                        triangleRenderTypes, 0, triangleCount);
            }
            vertexNormals = new VertexNormal[vertexCount];
            int i_146_ = i_144_ = 0;
            while (i_146_ < vertexCount) {
                VertexNormal class_w = vertexNormals[i_144_] = new VertexNormal();
                VertexNormal class_w_147_ = var_a_sub_46_143_.aVertexNormaArray[i_144_];
                class_w.an_int_116 = class_w_147_.an_int_116;
                class_w.an_int_118 = class_w_147_.an_int_118;
                class_w.an_int_115 = class_w_147_.an_int_115;
                class_w.an_int_117 = class_w_147_.an_int_117;
                i_146_ = ++i_144_;
            }
            aVertexNormaArray = var_a_sub_46_143_.aVertexNormaArray;
        } else {
            anIntArray_182 = var_a_sub_46_143_.anIntArray_182;
            anIntArray_156 = var_a_sub_46_143_.anIntArray_156;
            anIntArray_171 = var_a_sub_46_143_.anIntArray_171;
            triangleRenderTypes = var_a_sub_46_143_.triangleRenderTypes;
        }
        anIntArray_205 = var_a_sub_46_143_.anIntArray_205;
        anIntArray_189 = var_a_sub_46_143_.anIntArray_189;
        modelColors = var_a_sub_46_143_.modelColors;
        triangleAlphas = var_a_sub_46_143_.triangleAlphas;
        triangleRenderPriorities = var_a_sub_46_143_.triangleRenderPriorities;
        anInt_213 = var_a_sub_46_143_.anInt_213;
        triangleVertex1 = var_a_sub_46_143_.triangleVertex1;
        triangleVertex2 = var_a_sub_46_143_.triangleVertex2;
        triangleVertex3 = var_a_sub_46_143_.triangleVertex3;
        textureTriangleVertex1 = var_a_sub_46_143_.textureTriangleVertex1;
        textureTriangleVertex2 = var_a_sub_46_143_.textureTriangleVertex2;
        textureTriangleVertex3 = var_a_sub_46_143_.textureTriangleVertex3;
        modelHeight = var_a_sub_46_143_.modelHeight;
        anInt_181 = var_a_sub_46_143_.anInt_181;
        anInt_170 = var_a_sub_46_143_.anInt_170;
        anInt_172 = var_a_sub_46_143_.anInt_172;
        anInt_196 = var_a_sub_46_143_.anInt_196;
        anInt_201 = var_a_sub_46_143_.anInt_201;
        anInt_210 = var_a_sub_46_143_.anInt_210;
        anInt_149 = var_a_sub_46_143_.anInt_149;
        anInt_159 = var_a_sub_46_143_.anInt_159;
    }

    public Model(boolean bool, boolean bool_327_, boolean bool_328_,
                 Model var_a_sub_46_329_) {
        aBoolean_217 = false;
        vertexCount = var_a_sub_46_329_.vertexCount;
        triangleCount = var_a_sub_46_329_.triangleCount;
        textureTriangleCount = var_a_sub_46_329_.textureTriangleCount;
        if (bool_328_) {
            anIntArray_205 = var_a_sub_46_329_.anIntArray_205;
            anIntArray_191 = var_a_sub_46_329_.anIntArray_191;
            anIntArray_189 = var_a_sub_46_329_.anIntArray_189;
        } else {
            anIntArray_205 = new int[vertexCount];
            anIntArray_191 = new int[vertexCount];
            anIntArray_189 = new int[vertexCount];
            int i_330_;
            int i = i_330_ = 0;
            while (i < vertexCount) {
                anIntArray_205[i_330_] = var_a_sub_46_329_.anIntArray_205[i_330_];
                anIntArray_191[i_330_] = var_a_sub_46_329_.anIntArray_191[i_330_];
                anIntArray_189[i_330_] = var_a_sub_46_329_.anIntArray_189[i_330_];
                i = ++i_330_;
            }
        }
        if (bool) {
            modelColors = var_a_sub_46_329_.modelColors;
        } else {
            modelColors = new int[triangleCount];
            System.arraycopy(var_a_sub_46_329_.modelColors, 0, modelColors, 0,
                    triangleCount);
        }
        if (bool_327_) {
            triangleAlphas = var_a_sub_46_329_.triangleAlphas;
        } else {
            triangleAlphas = new int[triangleCount];
            if (var_a_sub_46_329_.triangleAlphas == null) {
                int i_331_;
                int i = i_331_ = 0;
                while (i < triangleCount) {
                    triangleAlphas[i_331_] = 0;
                    i = ++i_331_;
                }
            } else {
                System.arraycopy(var_a_sub_46_329_.triangleAlphas, 0,
                        triangleAlphas, 0, triangleCount);
            }
        }
        vertexSkins = var_a_sub_46_329_.vertexSkins;
        triangleSkins = var_a_sub_46_329_.triangleSkins;
        triangleRenderTypes = var_a_sub_46_329_.triangleRenderTypes;
        triangleVertex1 = var_a_sub_46_329_.triangleVertex1;
        triangleVertex2 = var_a_sub_46_329_.triangleVertex2;
        triangleVertex3 = var_a_sub_46_329_.triangleVertex3;
        triangleRenderPriorities = var_a_sub_46_329_.triangleRenderPriorities;
        anInt_213 = var_a_sub_46_329_.anInt_213;
        textureTriangleVertex1 = var_a_sub_46_329_.textureTriangleVertex1;
        textureTriangleVertex2 = var_a_sub_46_329_.textureTriangleVertex2;
        textureTriangleVertex3 = var_a_sub_46_329_.textureTriangleVertex3;
    }

    @SuppressWarnings("InverseElseComparator")
    public Model(byte[] is) {
        InputBuffer buf1 = new InputBuffer(is);
        InputBuffer buf2 = new InputBuffer(is);
        InputBuffer buf3 = new InputBuffer(is);
        InputBuffer buf4 = new InputBuffer(is);
        InputBuffer buf5 = new InputBuffer(is);
        InputBuffer buf6 = new InputBuffer(is);
        InputBuffer buf7 = new InputBuffer(is);
        buf1.setOffset(is.length - 23);
        int vertexCount = buf1.readUnsignedShort();
        int triangleCount = buf1.readUnsignedShort();
        int textureTriangleCount = buf1.readUnsignedByte();
        int footerFlags = buf1.readUnsignedByte();
        boolean hasFaceTypes = (footerFlags & 0x1) == 1;//FACE_TYPES_FLAG
        boolean hasVersion = (footerFlags & 0x8) == 8;//VERSION_FLAG
        if (!hasVersion) {
            idkDecode(is, 0);
        } else {
            int version = 0;
            if (hasVersion) {
                buf1.setOffset(buf1.getOffset() - 7);
                version = buf1.readUnsignedByte();
                buf1.setOffset(buf1.getOffset() + 6);
            }
            if (version == 15) {
                aBoolean_211 = true;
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
            int i_190_ = 0;
            int complexTextureFaceCount = 0;
            int cubeTextureFaceCount = 0;
            byte[] textureCoordinates = null;
            byte[] is_198_ = null;
            byte[] is_199_ = null;
            byte[] is_200_ = null;
            byte[] is_201_ = null;
            byte[] is_202_ = null;
            byte[] is_203_ = null;
            int[] is_204_ = null;
            int[] is_205_ = null;
            int[] is_206_ = null;
            short[] triangleTextures = null;
            int[] is_208_ = new int[triangleCount];
            if (textureTriangleCount > 0) {
                is_198_ = new byte[textureTriangleCount];
                buf1.setOffset(0);
                int i_210_;
                int i_209_ = i_210_ = 0;
                while (i_209_ < textureTriangleCount) {
                    int i_211_;
                    if ((i_211_ = is_198_[i_210_] = buf1.readByte()) == 0) {
                        i_190_++;
                    }
                    if (i_211_ >= 1 && i_211_ <= 3) {
                        complexTextureFaceCount++;
                    }
                    if (i_211_ == 2) {
                        cubeTextureFaceCount++;
                    }
                    i_209_ = ++i_210_;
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
            int complexTexturesOffset = offset += i_190_ * 6;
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
            int[] vertexPositionsX = new int[vertexCount];
            int[] vertexPositionsY = new int[vertexCount];
            int[] vertexPositionsZ = new int[vertexCount];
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
            is_208_ = new int[triangleCount];
            int[] is_245_ = null;
            int[] is_246_ = null;
            int[] is_247_ = null;
            if (textureTriangleCount > 0) {
                is_245_ = new int[textureTriangleCount];
                is_246_ = new int[textureTriangleCount];
                is_247_ = new int[textureTriangleCount];
                if (complexTextureFaceCount > 0) {
                    is_204_ = new int[complexTextureFaceCount];
                    is_206_ = new int[complexTextureFaceCount];
                    is_205_ = new int[complexTextureFaceCount];
                    is_202_ = new byte[complexTextureFaceCount];
                    is_203_ = new byte[complexTextureFaceCount];
                    is_200_ = new byte[complexTextureFaceCount];
                }
                if (cubeTextureFaceCount > 0) {
                    is_201_ = new byte[cubeTextureFaceCount];
                    is_199_ = new byte[cubeTextureFaceCount];
                }
            }
            buf1.setOffset(vertexFlagsOffset);
            buf2.setOffset(vertexXOffsetOffset);
            buf3.setOffset(vertexYOffsetOffset);
            buf4.setOffset(vertexZOffsetOffset);
            buf5.setOffset(vertexSkinsOffset);
            int lastXOffset = 0;
            int lastYOffset = 0;
            int lastZOffset = 0;
            int index;
            int i_251_ = index = 0;
            while (i_251_ < vertexCount) {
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
                    vertexSkins[index] = buf5.readUnsignedByte();
                }
                i_251_ = ++index;
            }
            buf1.setOffset(faceColorsOffset);
            buf2.setOffset(faceTypesOffset);
            buf3.setOffset(facePrioritiesOffset);
            buf4.setOffset(faceAlphasOffset);
            buf5.setOffset(faceSkinsOffset);
            buf6.setOffset(faceMaterialsOffset);
            buf7.setOffset(faceTextureIndicesOffset);
            int i_257_ = index = 0;
            while (i_257_ < triangleCount) {
                is_208_[index] = buf1.readUnsignedShort();
                if (footerFlags == 1) {
                    triangleRenderTypes[index] = buf2.readByte();
                    if (triangleRenderTypes[index] == 2) {
                        is_208_[index] = 65535;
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
                    triangleSkins[index] = buf5.readUnsignedByte();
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
                i_257_ = ++index;
            }
            buf1.setOffset(faceIndicesOffset);
            buf2.setOffset(faceCompressTypeOffset);
            readTriangleVerticesIdk2(
                    buf1,
                    buf2
            );
            buf1.setOffset(simpleTexturesOffset);
            buf2.setOffset(complexTexturesOffset);
            buf3.setOffset(texturesScaleOffset);
            buf4.setOffset(texturesRotationOffset);
            buf5.setOffset(texturesDirectionOffset);
            buf6.setOffset(texturesTranslationOffset);
            int i_262_;
            int i_265_ = i_262_ = 0;
            while (i_265_ < textureTriangleCount) {
                int i_266_;
                if ((i_266_ = is_198_[i_262_] & 0xff) == 0) {
                    is_245_[i_262_] = buf1.readUnsignedShort();
                    is_246_[i_262_] = buf1.readUnsignedShort();
                    is_247_[i_262_] = buf1.readUnsignedShort();
                }
                if (i_266_ == 1) {
                    is_245_[i_262_] = buf2.readUnsignedShort();
                    is_246_[i_262_] = buf2.readUnsignedShort();
                    is_247_[i_262_] = buf2.readUnsignedShort();
                    if (version < 15) {
                        is_204_[i_262_] = buf3.readUnsignedShort();
                        if (version >= 14) {
                            is_206_[i_262_] = buf3.read24BitInt();
                        } else {
                            is_206_[i_262_] = buf3.readUnsignedShort();
                        }
                        is_205_[i_262_] = buf3.readUnsignedShort();
                    } else {
                        is_204_[i_262_] = buf3.read24BitInt();
                        is_206_[i_262_] = buf3.read24BitInt();
                        is_205_[i_262_] = buf3.read24BitInt();
                    }
                    is_202_[i_262_] = buf4.readByte();
                    is_203_[i_262_] = buf5.readByte();
                    is_200_[i_262_] = buf6.readByte();
                }
                if (i_266_ == 2) {
                    is_245_[i_262_] = buf2.readUnsignedShort();
                    is_246_[i_262_] = buf2.readUnsignedShort();
                    is_247_[i_262_] = buf2.readUnsignedShort();
                    if (version >= 15) {
                        is_204_[i_262_] = buf3.read24BitInt();
                        is_206_[i_262_] = buf3.read24BitInt();
                        is_205_[i_262_] = buf3.read24BitInt();
                    } else {
                        is_204_[i_262_] = buf3.readUnsignedShort();
                        if (version < 14) {
                            is_206_[i_262_] = buf3.readUnsignedShort();
                        } else {
                            is_206_[i_262_] = buf3.read24BitInt();
                        }
                        is_205_[i_262_] = buf3.readUnsignedShort();
                    }
                    is_202_[i_262_] = buf4.readByte();
                    is_203_[i_262_] = buf5.readByte();
                    is_200_[i_262_] = buf6.readByte();
                    is_201_[i_262_] = buf6.readByte();
                    is_199_[i_262_] = buf6.readByte();
                }
                if (i_266_ == 3) {
                    is_245_[i_262_] = buf2.readUnsignedShort();
                    is_246_[i_262_] = buf2.readUnsignedShort();
                    is_247_[i_262_] = buf2.readUnsignedShort();
                    if (version < 15) {
                        is_204_[i_262_] = buf3.readUnsignedShort();
                        if (version < 14) {
                            is_206_[i_262_] = buf3.readUnsignedShort();
                        } else {
                            is_206_[i_262_] = buf3.read24BitInt();
                        }
                        is_205_[i_262_] = buf3.readUnsignedShort();
                    } else {
                        is_204_[i_262_] = buf3.read24BitInt();
                        is_206_[i_262_] = buf3.read24BitInt();
                        is_205_[i_262_] = buf3.read24BitInt();
                    }
                    is_202_[i_262_] = buf4.readByte();
                    is_203_[i_262_] = buf5.readByte();
                    is_200_[i_262_] = buf6.readByte();
                }
                i_265_ = ++i_262_;
            }
            if (modelPriority != 255) {
                int i_267_ = i_262_ = 0;
                while (i_267_ < triangleCount) {
                    triangleRenderPriorities[i_262_] = modelPriority;
                    i_267_ = ++i_262_;
                }
            }
            modelColors = is_208_;
            this.vertexCount = vertexCount;
            this.triangleCount = triangleCount;
            anIntArray_205 = vertexPositionsX;
            anIntArray_191 = vertexPositionsY;
            anIntArray_189 = vertexPositionsZ;
            if (triangleRenderPriorities != null) {
                int i_268_ = i_262_ = 0;
                while (i_268_ < triangleRenderPriorities.length) {
                    triangleRenderPriorities[i_262_] = 10;
                    i_268_ = ++i_262_;
                }
            }
            if (this.vertexCount > 4096) {
                System.out
                        .println("Too many vertices for this poor 317 rendering engine.");
            }
        }
    }

    private Model(byte[] is, int junk) {
        ModelHeader class_i = new ModelHeader();
        if (is == null) {
            class_i.vertexCount = 0;
            class_i.triangleCount = 0;
            class_i.textureTriangleCount = 0;
        } else {
            InputBuffer buf1 = new InputBuffer(is);
            buf1.setOffset(is.length - 18);
            class_i.aByteArray_442 = is;
            class_i.vertexCount = buf1.readUnsignedShort();
            class_i.triangleCount = buf1.readUnsignedShort();
            class_i.textureTriangleCount = buf1.readUnsignedByte();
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
            class_i.vertexFlagsOffset = position;
            position += class_i.vertexCount;
            class_i.facesCompressTypeOffset = position;
            position += class_i.triangleCount;
            class_i.facePrioritiesOffset = position;
            if (modelPriority == 255) {
                position += class_i.triangleCount;
            } else {
                class_i.facePrioritiesOffset = -modelPriority - 1;
            }
            class_i.faceSkinsOffset = position;
            if (hasFaceSkins == 1) {
                position += class_i.triangleCount;
            } else {
                class_i.faceSkinsOffset = -1;
            }
            class_i.faceTypesOffset = position;
            if (hasTextures == 1) {
                position += class_i.triangleCount;
            } else {
                class_i.faceTypesOffset = -1;
            }
            class_i.vertexSkinsOffset = position;
            if (hasVertexSkins == 1) {
                position += class_i.vertexCount;
            } else {
                class_i.vertexSkinsOffset = -1;
            }
            class_i.faceAlphasOffset = position;
            if (hasFaceAlphas == 1) {
                position += class_i.triangleCount;
            } else {
                class_i.faceAlphasOffset = -1;
            }
            class_i.faceIndicesOffset = position;
            position += triangleIndicesBufIndex;
            class_i.faceColorsOffset = position;
            position += class_i.triangleCount * 2;
            class_i.faceMappingsOffset = position;
            position += class_i.textureTriangleCount * 6;
            class_i.vertexXOffsetOffset = position;
            position += vertexXBufIndex;
            class_i.vertexYOffsetOffset = position;
            position += vertexYBufIndex;
            class_i.vertexZOffsetOffset = position;
            position += vertexZBufIndex;
        }

        aBoolean_217 = false;
        vertexCount = class_i.vertexCount;
        triangleCount = class_i.triangleCount;
        textureTriangleCount = class_i.textureTriangleCount;
        anIntArray_205 = new int[vertexCount];
        anIntArray_191 = new int[vertexCount];
        anIntArray_189 = new int[vertexCount];
        triangleVertex1 = new int[triangleCount];
        triangleVertex2 = new int[triangleCount];
        triangleVertex3 = new int[triangleCount];
        textureTriangleVertex1 = new int[textureTriangleCount];
        textureTriangleVertex2 = new int[textureTriangleCount];
        textureTriangleVertex3 = new int[textureTriangleCount];
        if (class_i.vertexSkinsOffset >= 0) {
            vertexSkins = new int[vertexCount];
        }
        if (class_i.faceTypesOffset >= 0) {
            triangleRenderTypes = new int[triangleCount];
        }
        if (class_i.facePrioritiesOffset >= 0) {
            triangleRenderPriorities = new int[triangleCount];
        } else {
            anInt_213 = -class_i.facePrioritiesOffset - 1;
        }
        if (class_i.faceAlphasOffset >= 0) {
            triangleAlphas = new int[triangleCount];
        }
        if (class_i.faceSkinsOffset >= 0) {
            triangleSkins = new int[triangleCount];
        }
        modelColors = new int[triangleCount];
        InputBuffer buf1 = new InputBuffer(class_i.aByteArray_442);
        buf1.setOffset(class_i.vertexFlagsOffset);
        InputBuffer buf2 = new InputBuffer(class_i.aByteArray_442);
        buf2.setOffset(class_i.vertexXOffsetOffset);
        InputBuffer buf3 = new InputBuffer(class_i.aByteArray_442);
        buf3.setOffset(class_i.vertexYOffsetOffset);
        InputBuffer buf4 = new InputBuffer(class_i.aByteArray_442);
        buf4.setOffset(class_i.vertexZOffsetOffset);
        InputBuffer buf5 = new InputBuffer(class_i.aByteArray_442);
        buf5.setOffset(class_i.vertexSkinsOffset);
        readVertexPositions(buf1, buf2, buf3, buf4, buf5);
        buf1.setOffset(class_i.faceColorsOffset);
        buf2.setOffset(class_i.faceTypesOffset);
        buf3.setOffset(class_i.facePrioritiesOffset);
        buf4.setOffset(class_i.faceAlphasOffset);
        buf5.setOffset(class_i.faceSkinsOffset);
        readUnversionedTriangleInfo(buf1, buf2, buf3, buf4, buf5);
        buf1.setOffset(class_i.faceIndicesOffset);
        buf2.setOffset(class_i.facesCompressTypeOffset);
        readTriangleVertices(buf1, buf2);
        buf1.setOffset(class_i.faceMappingsOffset);
        readUnversionedTextureVertices(buf1);
    }

    private void readVertexPositions(InputBuffer buf1, InputBuffer buf2, InputBuffer buf3, InputBuffer buf4, InputBuffer buf5) {
        int i_553_ = 0;
        int i_554_ = 0;
        int i_555_ = 0;
        int i_557_;
        int i_556_ = i_557_ = 0;
        while (i_556_ < vertexCount) {
            int i_558_ = buf1.readUnsignedByte();
            int i_559_ = 0;
            if ((i_558_ & 0x1) != 0) {
                i_559_ = buf2.readSmart();
            }
            int i_560_ = 0;
            if ((i_558_ & 0x2) != 0) {
                i_560_ = buf3.readSmart();
            }
            int i_561_ = 0;
            if ((i_558_ & 0x4) != 0) {
                i_561_ = buf4.readSmart();
            }
            anIntArray_205[i_557_] = i_553_ + i_559_;
            anIntArray_191[i_557_] = i_554_ + i_560_;
            anIntArray_189[i_557_] = i_555_ + i_561_;
            i_553_ = anIntArray_205[i_557_];
            i_554_ = anIntArray_191[i_557_];
            i_555_ = anIntArray_189[i_557_];
            if (vertexSkins != null) {
                vertexSkins[i_557_] = buf5.readUnsignedByte();
            }
            i_556_ = ++i_557_;
        }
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

    public Model(int i, Model[] var_a_sub_46s) {
        aBoolean_217 = false;
        boolean bool = false;
        boolean bool_148_ = false;
        boolean bool_149_ = false;
        boolean bool_150_ = false;
        vertexCount = 0;
        triangleCount = 0;
        textureTriangleCount = 0;
        anInt_213 = -1;
        int i_152_;
        int i_151_ = i_152_ = 0;
        while (i_151_ < i) {
            Model var_a_sub_46_153_;
            if ((var_a_sub_46_153_ = var_a_sub_46s[i_152_]) != null) {
                vertexCount += var_a_sub_46_153_.vertexCount;
                triangleCount += var_a_sub_46_153_.triangleCount;
                textureTriangleCount += var_a_sub_46_153_.textureTriangleCount;
                bool = bool | var_a_sub_46_153_.triangleRenderTypes != null;
                if (var_a_sub_46_153_.triangleRenderPriorities != null) {
                    bool_148_ = true;
                } else {
                    if (anInt_213 == -1) {
                        anInt_213 = var_a_sub_46_153_.anInt_213;
                    }
                    if (anInt_213 != var_a_sub_46_153_.anInt_213) {
                        bool_148_ = true;
                    }
                }
                bool_149_ = bool_149_
                        | var_a_sub_46_153_.triangleAlphas != null;
                bool_150_ = bool_150_
                        | var_a_sub_46_153_.triangleSkins != null;
            }
            i_151_ = ++i_152_;
        }
        anIntArray_205 = new int[vertexCount];
        anIntArray_191 = new int[vertexCount];
        anIntArray_189 = new int[vertexCount];
        vertexSkins = new int[vertexCount];
        triangleVertex1 = new int[triangleCount];
        triangleVertex2 = new int[triangleCount];
        triangleVertex3 = new int[triangleCount];
        textureTriangleVertex1 = new int[textureTriangleCount];
        textureTriangleVertex2 = new int[textureTriangleCount];
        textureTriangleVertex3 = new int[textureTriangleCount];
        if (bool) {
            triangleRenderTypes = new int[triangleCount];
        }
        if (bool_148_) {
            triangleRenderPriorities = new int[triangleCount];
        }
        if (bool_149_) {
            triangleAlphas = new int[triangleCount];
        }
        if (bool_150_) {
            triangleSkins = new int[triangleCount];
        }
        modelColors = new int[triangleCount];
        vertexCount = 0;
        triangleCount = 0;
        textureTriangleCount = 0;
        i_152_ = 0;
        int i_155_;
        int i_154_ = i_155_ = 0;
        while (i_154_ < i) {
            Model var_a_sub_46_156_;
            if ((var_a_sub_46_156_ = var_a_sub_46s[i_155_]) != null) {
                int i_158_;
                int i_157_ = i_158_ = 0;
                while (i_157_ < var_a_sub_46_156_.triangleCount) {
                    if (bool) {
                        if (var_a_sub_46_156_.triangleRenderTypes == null) {
                            triangleRenderTypes[triangleCount] = 0;
                        } else {
                            int i_159_;
                            if (((i_159_ = var_a_sub_46_156_.triangleRenderTypes[i_158_]) & 0x2) == 2) {
                                i_159_ += i_152_ << 2;
                            }
                            triangleRenderTypes[triangleCount] = i_159_;
                        }
                    }
                    if (bool_148_) {
                        if (var_a_sub_46_156_.triangleRenderPriorities == null) {
                            triangleRenderPriorities[triangleCount] = var_a_sub_46_156_.anInt_213;
                        } else {
                            triangleRenderPriorities[triangleCount] = var_a_sub_46_156_.triangleRenderPriorities[i_158_];
                        }
                    }
                    if (bool_149_) {
                        if (var_a_sub_46_156_.triangleAlphas == null) {
                            triangleAlphas[triangleCount] = 0;
                        } else {
                            triangleAlphas[triangleCount] = var_a_sub_46_156_.triangleAlphas[i_158_];
                        }
                    }
                    if (bool_150_ && var_a_sub_46_156_.triangleSkins != null) {
                        triangleSkins[triangleCount] = var_a_sub_46_156_.triangleSkins[i_158_];
                    }
                    modelColors[triangleCount] = var_a_sub_46_156_.modelColors[i_158_];
                    triangleVertex1[triangleCount] = int_method72(
                            var_a_sub_46_156_,
                            var_a_sub_46_156_.triangleVertex1[i_158_]);
                    triangleVertex2[triangleCount] = int_method72(
                            var_a_sub_46_156_,
                            var_a_sub_46_156_.triangleVertex2[i_158_]);
                    triangleVertex3[triangleCount] = int_method72(
                            var_a_sub_46_156_,
                            var_a_sub_46_156_.triangleVertex3[i_158_]);
                    triangleCount++;
                    i_157_ = ++i_158_;
                }
                int i_160_ = i_158_ = 0;
                while (i_160_ < var_a_sub_46_156_.textureTriangleCount) {
                    textureTriangleVertex1[textureTriangleCount] = int_method72(var_a_sub_46_156_,
                            var_a_sub_46_156_.textureTriangleVertex1[i_158_]);
                    textureTriangleVertex2[textureTriangleCount] = int_method72(var_a_sub_46_156_,
                            var_a_sub_46_156_.textureTriangleVertex2[i_158_]);
                    textureTriangleVertex3[textureTriangleCount] = int_method72(var_a_sub_46_156_,
                            var_a_sub_46_156_.textureTriangleVertex3[i_158_]);
                    textureTriangleCount++;
                    i_160_ = ++i_158_;
                }
                i_152_ += var_a_sub_46_156_.textureTriangleCount;
            }
            i_154_ = ++i_155_;
        }
    }

    private boolean boolean_method76(int i, int i_364_, int i_365_, int i_366_,
                                     int i_367_, int i_368_, int i_369_, int i_370_) {
        if (i_364_ < i_365_ && i_364_ < i_366_ && i_364_ < i_367_) {
            return false;
        }
        if (i_364_ > i_365_ && i_364_ > i_366_ && i_364_ > i_367_) {
            return false;
        }
        return (i >= i_368_ || i >= i_369_ || i >= i_370_)
                && (i <= i_368_ || i <= i_369_ || i <= i_370_);
    }

    private int int_method72(Model var_a_sub_46_272_, int i) {
        int i_273_ = -1;
        int i_274_ = var_a_sub_46_272_.anIntArray_205[i];
        int i_275_ = var_a_sub_46_272_.anIntArray_191[i];
        int i_276_ = var_a_sub_46_272_.anIntArray_189[i];
        for (int i_277_ = 0; i_277_ < vertexCount; i_277_++) {
            if (i_274_ == anIntArray_205[i_277_]
                    && i_275_ == anIntArray_191[i_277_]
                    && i_276_ == anIntArray_189[i_277_]) {
                i_273_ = i_277_;
                break;
            }
        }
        if (i_273_ == -1) {
            anIntArray_205[vertexCount] = i_274_;
            anIntArray_191[vertexCount] = i_275_;
            anIntArray_189[vertexCount] = i_276_;
            if (var_a_sub_46_272_.vertexSkins != null) {
                vertexSkins[vertexCount] = var_a_sub_46_272_.vertexSkins[i];
            }
            i_273_ = vertexCount++;
        }
        return i_273_;
    }

    public void void_method38() {
        modelHeight = 0;
        anInt_170 = 0;
        anInt_181 = 0;
        int i_593_;
        int i = i_593_ = 0;
        while (i < vertexCount) {
            int i_594_ = anIntArray_205[i_593_];
            int i_595_ = anIntArray_191[i_593_];
            int i_596_ = anIntArray_189[i_593_];
            if (-i_595_ > modelHeight) {
                modelHeight = -i_595_;
            }
            if (i_595_ > anInt_181) {
                anInt_181 = i_595_;
            }
            int i_597_;
            if ((i_597_ = i_594_ * i_594_ + i_596_ * i_596_) > anInt_170) {
                anInt_170 = i_597_;
            }
            i = ++i_593_;
        }
        anInt_170 = (int) (Math.sqrt((double) anInt_170) + 0.99);
        anInt_172 = (int) (Math
                .sqrt((double) (anInt_170 * anInt_170 + modelHeight
                        * modelHeight)) + 0.99);
        anInt_196 = anInt_172
                + (int) (Math.sqrt((double) (anInt_170 * anInt_170 + anInt_181
                * anInt_181)) + 0.99);
    }

    public void recolor(int oldColor, int newColor) {
        int color;
        int i_162_ = color = 0;
        while (i_162_ < triangleCount) {
            if (modelColors[color] == oldColor) {
                modelColors[color] = newColor;
            }
            i_162_ = ++color;
        }
    }

    public void render(int i, int i_371_, int i_372_, int i_373_, int i_374_,
                       int i_375_, int i_376_, int i_377_, int i_378_) {
        int i_379_ = i_377_ * i_374_ - i_375_ * i_373_ >> 16;
        int i_380_ = i_376_ * i_371_ + i_379_ * i_372_ >> 16;
        int i_381_ = anInt_170 * i_372_ >> 16;
        int i_382_;
        int i_383_;
        int i_384_;
        int i_385_;
        if ((i_382_ = i_380_ + i_381_) > 50
                && i_380_ < 3500
                && (i_383_ = (i_384_ = i_377_ * i_373_ + i_375_ * i_374_ >> 16)
                - anInt_170 << 9)
                / i_382_ < Rasterizer.anInt_430
                && (i_385_ = i_384_ + anInt_170 << 9) / i_382_ > -Rasterizer.anInt_430) {
            int i_386_ = i_376_ * i_372_ - i_379_ * i_371_ >> 16;
            int i_387_ = anInt_170 * i_371_ >> 16;
            int i_388_;
            if ((i_388_ = i_386_ + i_387_ << 9) / i_382_ > -Rasterizer.anInt_432) {
                int i_389_ = i_387_ + (modelHeight * i_372_ >> 16);
                int i_390_;
                if ((i_390_ = i_386_ - i_389_ << 9) / i_382_ < Rasterizer.anInt_432) {
                    int i_391_ = i_381_ + (modelHeight * i_371_ >> 16);
                    boolean bool = false;
                    if (i_380_ - i_391_ <= 50) {
                        bool = true;
                    }
                    boolean bool_392_ = false;
                    if (i_378_ > 0 && aBoolean_212) {
                        int i_393_;
                        if ((i_393_ = i_380_ - i_381_) <= 50) {
                            i_393_ = 50;
                        }
                        if (i_384_ > 0) {
                            i_383_ /= i_382_;
                            i_385_ /= i_393_;
                        } else {
                            i_385_ /= i_382_;
                            i_383_ /= i_393_;
                        }
                        if (i_386_ > 0) {
                            i_390_ /= i_382_;
                            i_388_ /= i_393_;
                        } else {
                            i_388_ /= i_382_;
                            i_390_ /= i_393_;
                        }
                        int i_394_ = anInt_162 - Rasterizer3D.anInt_132;
                        int i_395_ = anInt_176 - Rasterizer3D.anInt_135;
                        if (i_394_ > i_383_ && i_394_ < i_385_
                                && i_395_ > i_390_ && i_395_ < i_388_) {
                            if (aBoolean_217) {
                                anIntArray_206[anInt_184++] = i_378_;
                            } else {
                                bool_392_ = true;
                            }
                        }
                    }
                    int i_396_ = Rasterizer3D.anInt_132;
                    int i_397_ = Rasterizer3D.anInt_135;
                    int i_398_ = 0;
                    int i_399_ = 0;
                    if (i != 0) {
                        i_398_ = anIntArray_150[i];
                        i_399_ = anIntArray_164[i];
                    }
                    int i_401_;
                    int i_400_ = i_401_ = 0;
                    while (i_400_ < vertexCount) {
                        int i_402_ = anIntArray_205[i_401_];
                        int i_403_ = anIntArray_191[i_401_];
                        int i_404_ = anIntArray_189[i_401_];
                        if (i != 0) {
                            int i_405_ = i_404_ * i_398_ + i_402_ * i_399_ >> 16;
                            i_404_ = i_404_ * i_399_ - i_402_ * i_398_ >> 16;
                            i_402_ = i_405_;
                        }
                        i_402_ += i_375_;
                        i_403_ += i_376_;
                        int i_406_ = (i_404_ += i_377_) * i_373_ + i_402_
                                * i_374_ >> 16;
                        i_404_ = i_404_ * i_374_ - i_402_ * i_373_ >> 16;
                        i_402_ = i_406_;
                        i_406_ = i_403_ * i_372_ - i_404_ * i_371_ >> 16;
                        i_404_ = i_403_ * i_371_ + i_404_ * i_372_ >> 16;
                        i_403_ = i_406_;
                        anIntArray_207[i_401_] = i_404_ - i_380_;
                        if (i_404_ >= 50) {
                            anIntArray_148[i_401_] = i_396_ + (i_402_ << 9)
                                    / i_404_;
                            anIntArray_199[i_401_] = i_397_ + (i_403_ << 9)
                                    / i_404_;
                        } else {
                            anIntArray_148[i_401_] = -5000;
                            bool = true;
                        }
                        if (bool || textureTriangleCount > 0) {
                            anIntArray_188[i_401_] = i_402_;
                            anIntArray_160[i_401_] = i_403_;
                            anIntArray_195[i_401_] = i_404_;
                        }
                        i_400_ = ++i_401_;
                    }
                    try {
                        method68(bool, bool_392_, i_378_);
                    } catch (Exception exception) {
                        /* empty */
                    }
                }
            }
        }
    }

    public void method60(int i, int i_452_, int i_453_, int i_454_, int i_455_,
                         int i_456_, int i_457_) {
        int i_458_ = Rasterizer3D.anInt_132;
        int i_459_ = Rasterizer3D.anInt_135;
        int i_460_ = anIntArray_150[i];
        int i_461_ = anIntArray_164[i];
        int i_462_ = anIntArray_150[i_452_];
        int i_463_ = anIntArray_164[i_452_];
        int i_464_ = anIntArray_150[i_453_];
        int i_465_ = anIntArray_164[i_453_];
        int i_466_ = anIntArray_150[i_454_];
        int i_467_ = anIntArray_164[i_454_];
        int i_468_ = i_456_ * i_466_ + i_457_ * i_467_ >> 16;
        int i_469_ = vertexCount > 4096 ? 4096 : vertexCount;
        int i_471_;
        int i_470_ = i_471_ = 0;
        while (i_470_ < i_469_) {
            int i_472_ = anIntArray_205[i_471_];
            int i_473_ = anIntArray_191[i_471_];
            int i_474_ = anIntArray_189[i_471_];
            if (i_453_ != 0) {
                int i_475_ = i_473_ * i_464_ + i_472_ * i_465_ >> 16;
                i_473_ = i_473_ * i_465_ - i_472_ * i_464_ >> 16;
                i_472_ = i_475_;
            }
            if (i != 0) {
                int i_476_ = i_473_ * i_461_ - i_474_ * i_460_ >> 16;
                i_474_ = i_473_ * i_460_ + i_474_ * i_461_ >> 16;
                i_473_ = i_476_;
            }
            if (i_452_ != 0) {
                int i_477_ = i_474_ * i_462_ + i_472_ * i_463_ >> 16;
                i_474_ = i_474_ * i_463_ - i_472_ * i_462_ >> 16;
                i_472_ = i_477_;
            }
            i_472_ += i_455_;
            i_473_ += i_456_;
            i_474_ += i_457_;
            int i_478_ = i_473_ * i_467_ - i_474_ * i_466_ >> 16;
            i_474_ = i_473_ * i_466_ + i_474_ * i_467_ >> 16;
            i_473_ = i_478_;
            anIntArray_207[i_471_] = i_474_ - i_468_;
            anIntArray_148[i_471_] = i_458_ + (i_472_ << 9) / i_474_;
            anIntArray_199[i_471_] = i_459_ + (i_473_ << 9) / i_474_;
            if (textureTriangleCount > 0) {
                anIntArray_188[i_471_] = i_472_;
                anIntArray_160[i_471_] = i_473_;
                anIntArray_195[i_471_] = i_474_;
            }
            i_470_ = ++i_471_;
        }
        try {
            method68(false, false, 0);
        } catch (Exception exception) {
            /* empty */
        }
    }

    public void createBones() {
        if (vertexSkins != null) {
            int[] is = new int[256];
            int i = 0;
            int i_333_;
            int i_332_ = i_333_ = 0;
            while (i_332_ < vertexCount) {
                int i_334_ = vertexSkins[i_333_];
                is[i_334_]++;
                if (i_334_ > i) {
                    i = i_334_;
                }
                i_332_ = ++i_333_;
            }
            anIntArrayArray_209 = new int[i + 1][];
            int i_335_ = i_333_ = 0;
            while (i_335_ <= i) {
                anIntArrayArray_209[i_333_] = new int[is[i_333_]];
                is[i_333_] = 0;
                i_335_ = ++i_333_;
            }
            int i_336_ = i_333_ = 0;
            while (i_336_ < vertexCount) {
                int i_337_ = vertexSkins[i_333_];
                anIntArrayArray_209[i_337_][is[i_337_]++] = i_333_;
                i_336_ = ++i_333_;
            }
            vertexSkins = null;
        }
        if (triangleSkins != null) {
            int[] is = new int[256];
            int i = 0;
            int i_339_;
            int i_338_ = i_339_ = 0;
            while (i_338_ < triangleCount) {
                int i_340_ = triangleSkins[i_339_];
                is[i_340_]++;
                if (i_340_ > i) {
                    i = i_340_;
                }
                i_338_ = ++i_339_;
            }
            anIntArrayArray_173 = new int[i + 1][];
            int i_341_ = i_339_ = 0;
            while (i_341_ <= i) {
                anIntArrayArray_173[i_339_] = new int[is[i_339_]];
                is[i_339_] = 0;
                i_341_ = ++i_339_;
            }
            int i_342_ = i_339_ = 0;
            while (i_342_ < triangleCount) {
                int i_343_ = triangleSkins[i_339_];
                anIntArrayArray_173[i_343_][is[i_343_]++] = i_339_;
                i_342_ = ++i_339_;
            }
            triangleSkins = null;
        }
    }

    private void void_method64() {
        modelHeight = 0;
        anInt_170 = 0;
        anInt_181 = 0;
        anInt_201 = 999999;
        anInt_159 = -999999;
        anInt_210 = -99999;
        anInt_149 = 99999;
        int i_479_;
        int i = i_479_ = 0;
        while (i < vertexCount) {
            int i_480_ = anIntArray_205[i_479_];
            int i_481_ = anIntArray_191[i_479_];
            int i_482_ = anIntArray_189[i_479_];
            if (i_480_ < anInt_201) {
                anInt_201 = i_480_;
            }
            if (i_480_ > anInt_159) {
                anInt_159 = i_480_;
            }
            if (i_482_ < anInt_149) {
                anInt_149 = i_482_;
            }
            if (i_482_ > anInt_210) {
                anInt_210 = i_482_;
            }
            if (-i_481_ > modelHeight) {
                modelHeight = -i_481_;
            }
            if (i_481_ > anInt_181) {
                anInt_181 = i_481_;
            }
            int i_483_;
            if ((i_483_ = i_480_ * i_480_ + i_482_ * i_482_) > anInt_170) {
                anInt_170 = i_483_;
            }
            i = ++i_479_;
        }
        anInt_170 = (int) Math.sqrt((double) anInt_170);
        anInt_172 = (int) Math
                .sqrt((double) (anInt_170 * anInt_170 + modelHeight
                        * modelHeight));
        anInt_196 = anInt_172
                + (int) Math.sqrt((double) (anInt_170 * anInt_170 + anInt_181
                * anInt_181));
    }

    public void rotate90Degrees() {
        int i_545_;
        int i = i_545_ = 0;
        while (i < vertexCount) {
            int i_546_ = anIntArray_205[i_545_];
            anIntArray_205[i_545_] = anIntArray_189[i_545_];
            anIntArray_189[i_545_] = -i_546_;
            i = ++i_545_;
        }
    }

    public void idkDecode(byte[] data, int i) {
        InputBuffer buf1 = new InputBuffer(data);
        InputBuffer buf2 = new InputBuffer(data);
        InputBuffer buffer_2 = new InputBuffer(data);
        InputBuffer buffer_3 = new InputBuffer(data);
        InputBuffer buffer_4 = new InputBuffer(data);
        InputBuffer buffer_5 = new InputBuffer(data);
        InputBuffer buffer_6 = new InputBuffer(data);
        buf1.setOffset(data.length - 23);
        int vertexCount = buf1.readUnsignedShort();
        int triangleCount = buf1.readUnsignedShort();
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
        byte[] is_28_ = null;
        byte[] textureRenderTypes = null;
        byte[] is_30_ = null;
        byte[] is_31_ = null;
        byte[] is_32_ = null;
        byte[] is_33_ = null;
        byte[] is_34_ = null;
        int[] is_35_ = null;
        int[] is_36_ = null;
        int[] is_37_ = null;
        short[] is_38_ = null;
        int[] is_39_ = new int[triangleCount];
        if (textureTriangleCount > 0) {
            textureRenderTypes = new byte[textureTriangleCount];
            buf1.setOffset(0);
            int i_41_;
            int i_40_ = i_41_ = 0;
            while (i_40_ < textureTriangleCount) {
                int type;
                if ((type = textureRenderTypes[i_41_] = buf1.readByte()) == 0) {
                    simpleTextureFaceCount++;
                }
                if (type >= 1 && type <= 3) {
                    complexTextureFaceCount++;
                }
                if (type == 2) {
                    cubeTextureFaceCount++;
                }
                i_40_ = ++i_41_;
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
        int[] is_67_ = new int[vertexCount];
        int[] is_68_ = new int[vertexCount];
        int[] is_69_ = new int[vertexCount];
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
            is_38_ = new short[triangleCount];
        }
        if (hasTextures == 1 && textureTriangleCount > 0) {
            is_28_ = new byte[triangleCount];
        }
        is_39_ = new int[triangleCount];
        int[] is_75_ = null;
        int[] is_76_ = null;
        int[] is_77_ = null;
        if (textureTriangleCount > 0) {
            is_75_ = new int[textureTriangleCount];
            is_76_ = new int[textureTriangleCount];
            is_77_ = new int[textureTriangleCount];
            if (complexTextureFaceCount > 0) {
                is_35_ = new int[complexTextureFaceCount];
                is_37_ = new int[complexTextureFaceCount];
                is_36_ = new int[complexTextureFaceCount];
                is_33_ = new byte[complexTextureFaceCount];
                is_34_ = new byte[complexTextureFaceCount];
                is_31_ = new byte[complexTextureFaceCount];
            }
            if (cubeTextureFaceCount > 0) {
                is_32_ = new byte[cubeTextureFaceCount];
                is_30_ = new byte[cubeTextureFaceCount];
            }
        }
        buf1.setOffset(vertexFlagsOffset);
        buf2.setOffset(vertexXOffsetOffset);
        buffer_2.setOffset(vertexYOffsetOffset);
        buffer_3.setOffset(vertexZOffsetOffset);
        buffer_4.setOffset(vertexSkinsOffset);
        int i_78_ = 0;
        int i_79_ = 0;
        int i_80_ = 0;
        int i_82_;
        int i_81_ = i_82_ = 0;
        while (i_81_ < vertexCount) {
            int i_83_ = buf1.readUnsignedByte();
            int i_84_ = 0;
            if ((i_83_ & 0x1) != 0) {
                i_84_ = buf2.readSmart();
            }
            int i_85_ = 0;
            if ((i_83_ & 0x2) != 0) {
                i_85_ = buffer_2.readSmart();
            }
            int i_86_ = 0;
            if ((i_83_ & 0x4) != 0) {
                i_86_ = buffer_3.readSmart();
            }
            is_67_[i_82_] = i_78_ + i_84_;
            is_68_[i_82_] = i_79_ + i_85_;
            is_69_[i_82_] = i_80_ + i_86_;
            i_78_ = is_67_[i_82_];
            i_79_ = is_68_[i_82_];
            i_80_ = is_69_[i_82_];
            if (vertexSkins != null) {
                vertexSkins[i_82_] = buffer_4.readUnsignedByte();
            }
            i_81_ = ++i_82_;
        }
        buf1.setOffset(faceColorsOffset);
        buf2.setOffset(faceTypesOffset);
        buffer_2.setOffset(facePrioritiesOffset);
        buffer_3.setOffset(faceAlphasOffset);
        buffer_4.setOffset(faceSkinsOffset);
        buffer_5.setOffset(faceMaterialsOffset);
        buffer_6.setOffset(faceTextureIndicesOffset);
        int i_87_ = i_82_ = 0;
        while (i_87_ < triangleCount) {
            is_39_[i_82_] = buf1.readUnsignedShort();
            if (footerFlags == 1) {
                triangleRenderTypes[i_82_] = buf2.readByte();
                if (triangleRenderTypes[i_82_] == 2) {
                    is_39_[i_82_] = 65535;
                }
                triangleRenderTypes[i_82_] = 0;
            }
            if (modelPriority == 255) {
                triangleRenderPriorities[i_82_] = buffer_2.readByte();
            }
            if (hasFaceAlphas == 1) {
                triangleAlphas[i_82_] = buffer_3.readByte();
                if (triangleAlphas[i_82_] < 0) {
                    triangleAlphas[i_82_] = triangleAlphas[i_82_] + 256;
                }
            }
            if (hasFaceSkins == 1) {
                triangleSkins[i_82_] = buffer_4.readUnsignedByte();
            }
            if (hasTextures == 1) {
                is_38_[i_82_] = (short) (buffer_5.readUnsignedShort() - 1);
            }
            if (is_28_ != null) {
                if (is_38_[i_82_] != -1) {
                    is_28_[i_82_] = (byte) (buffer_6.readUnsignedByte() - 1);
                } else {
                    is_28_[i_82_] = (byte) -1;
                }
            }
            i_87_ = ++i_82_;
        }
        buf1.setOffset(faceIndicesOffset);
        buf2.setOffset(faceCompressTypeOffset);
        readTriangleVerticesIdk(buf1, buf2);
        buf1.setOffset(simpleTexturesOffset);
        buf2.setOffset(complexTexturesOffset);
        buffer_2.setOffset(texturesScaleOffset);
        buffer_3.setOffset(texturesRotationOffset);
        buffer_4.setOffset(texturesDirectionOffset);
        buffer_5.setOffset(texturesTranslationOffset);
        int i_92_;
        int i_95_ = i_92_ = 0;
        while (i_95_ < textureTriangleCount) {
            int i_96_;
            if ((i_96_ = textureRenderTypes[i_92_] & 0xff) == 0) {
                is_75_[i_92_] = buf1.readUnsignedShort();
                is_76_[i_92_] = buf1.readUnsignedShort();
                is_77_[i_92_] = buf1.readUnsignedShort();
            }
            if (i_96_ == 1) {
                is_75_[i_92_] = buf2.readUnsignedShort();
                is_76_[i_92_] = buf2.readUnsignedShort();
                is_77_[i_92_] = buf2.readUnsignedShort();
                is_35_[i_92_] = buffer_2.readUnsignedShort();
                is_37_[i_92_] = buffer_2.readUnsignedShort();
                is_36_[i_92_] = buffer_2.readUnsignedShort();
                is_33_[i_92_] = buffer_3.readByte();
                is_34_[i_92_] = buffer_4.readByte();
                is_31_[i_92_] = buffer_5.readByte();
            }
            if (i_96_ == 2) {
                is_75_[i_92_] = buf2.readUnsignedShort();
                is_76_[i_92_] = buf2.readUnsignedShort();
                is_77_[i_92_] = buf2.readUnsignedShort();
                is_35_[i_92_] = buffer_2.readUnsignedShort();
                is_37_[i_92_] = buffer_2.readUnsignedShort();
                is_36_[i_92_] = buffer_2.readUnsignedShort();
                is_33_[i_92_] = buffer_3.readByte();
                is_34_[i_92_] = buffer_4.readByte();
                is_31_[i_92_] = buffer_5.readByte();
                is_32_[i_92_] = buffer_5.readByte();
                is_30_[i_92_] = buffer_5.readByte();
            }
            if (i_96_ == 3) {
                is_75_[i_92_] = buf2.readUnsignedShort();
                is_76_[i_92_] = buf2.readUnsignedShort();
                is_77_[i_92_] = buf2.readUnsignedShort();
                is_35_[i_92_] = buffer_2.readUnsignedShort();
                is_37_[i_92_] = buffer_2.readUnsignedShort();
                is_36_[i_92_] = buffer_2.readUnsignedShort();
                is_33_[i_92_] = buffer_3.readByte();
                is_34_[i_92_] = buffer_4.readByte();
                is_31_[i_92_] = buffer_5.readByte();
            }
            i_95_ = ++i_92_;
        }
        if (modelPriority != 255) {
            int i_97_ = i_92_ = 0;
            while (i_97_ < triangleCount) {
                triangleRenderPriorities[i_92_] = modelPriority;
                i_97_ = ++i_92_;
            }
        }
        modelColors = is_39_;
        this.vertexCount = vertexCount;
        this.triangleCount = triangleCount;
        anIntArray_205 = is_67_;
        anIntArray_191 = is_68_;
        anIntArray_189 = is_69_;
    }

    public void void_method67() {
        modelHeight = 0;
        anInt_181 = 0;
        int i_98_;
        int i = i_98_ = 0;
        while (i < vertexCount) {
            int i_99_;
            if (-(i_99_ = anIntArray_191[i_98_]) > modelHeight) {
                modelHeight = -i_99_;
            }
            if (i_99_ > anInt_181) {
                anInt_181 = i_99_;
            }
            i = ++i_98_;
        }
        anInt_172 = (int) (Math
                .sqrt((double) (anInt_170 * anInt_170 + modelHeight
                        * modelHeight)) + 0.99);
        anInt_196 = anInt_172
                + (int) (Math.sqrt((double) (anInt_170 * anInt_170 + anInt_181
                * anInt_181)) + 0.99);
    }

    private void method68(boolean bool, boolean bool_100_, int i) {
        int i_102_;
        int i_101_ = i_102_ = 0;
        while (i_101_ < anInt_196) {
            anIntArray_200[i_102_] = 0;
            i_101_ = ++i_102_;
        }
        int i_103_ = i_102_ = 0;
        while (i_103_ < triangleCount) {
            if (triangleRenderTypes == null || triangleRenderTypes[i_102_] != -1) {
                int i_104_ = triangleVertex1[i_102_];
                int i_105_ = triangleVertex2[i_102_];
                int i_106_ = triangleVertex3[i_102_];
                int i_107_ = anIntArray_148[i_104_];
                int i_108_ = anIntArray_148[i_105_];
                int i_109_ = anIntArray_148[i_106_];
                if (bool
                        && (i_107_ == -5000 || i_108_ == -5000 || i_109_ == -5000)) {
                    aBooleanArray_198[i_102_] = true;
                    int i_110_ = (anIntArray_207[i_104_]
                            + anIntArray_207[i_105_] + anIntArray_207[i_106_])
                            / 3 + anInt_172;
                    anIntArrayArray_177[i_110_][anIntArray_200[i_110_]++] = i_102_;
                } else {
                    if (bool_100_
                            && boolean_method76(anInt_162, anInt_176,
                            anIntArray_199[i_104_],
                            anIntArray_199[i_105_],
                            anIntArray_199[i_106_], i_107_, i_108_,
                            i_109_)) {
                        anIntArray_206[anInt_184++] = i;
                        bool_100_ = false;
                    }
                    if ((i_107_ - i_108_)
                            * (anIntArray_199[i_106_] - anIntArray_199[i_105_])
                            - (anIntArray_199[i_104_] - anIntArray_199[i_105_])
                            * (i_109_ - i_108_) > 0) {
                        aBooleanArray_198[i_102_] = false;
                        aBooleanArray_152[i_102_] = i_107_ < 0 || i_108_ < 0
                                || i_109_ < 0 || i_107_ > Rasterizer.anInt_434
                                || i_108_ > Rasterizer.anInt_434
                                || i_109_ > Rasterizer.anInt_434;
                        int i_111_ = (anIntArray_207[i_104_]
                                + anIntArray_207[i_105_] + anIntArray_207[i_106_])
                                / 3 + anInt_172;
                        anIntArrayArray_177[i_111_][anIntArray_200[i_111_]++] = i_102_;
                    }
                }
            }
            i_103_ = ++i_102_;
        }
        if (triangleRenderPriorities == null) {
            int i_112_ = i_102_ = anInt_196 - 1;
            while (i_112_ >= 0) {
                int i_113_;
                if ((i_113_ = anIntArray_200[i_102_]) > 0) {
                    int[] is = anIntArrayArray_177[i_102_];
                    int i_115_;
                    int i_114_ = i_115_ = 0;
                    while (i_114_ < i_113_) {
                        void_method78(is[i_115_]);
                        i_114_ = ++i_115_;
                    }
                }
                i_112_ = --i_102_;
            }
        } else {
            int i_116_ = i_102_ = 0;
            while (i_116_ < 12) {
                anIntArray_158[i_102_] = 0;
                anIntArray_175[i_102_] = 0;
                i_116_ = ++i_102_;
            }
            int i_117_ = i_102_ = anInt_196 - 1;
            while (i_117_ >= 0) {
                int i_118_;
                if ((i_118_ = anIntArray_200[i_102_]) > 0) {
                    int[] is = anIntArrayArray_177[i_102_];
                    int i_120_;
                    int i_119_ = i_120_ = 0;
                    while (i_119_ < i_118_) {
                        int i_121_ = is[i_120_];
                        int i_122_ = triangleRenderPriorities[i_121_];
                        int i_123_ = anIntArray_158[i_122_]++;
                        anIntArrayArray_194[i_122_][i_123_] = i_121_;
                        if (i_122_ < 10) {
                            anIntArray_175[i_122_] += i_102_;
                        } else if (i_122_ == 10) {
                            anIntArray_203[i_123_] = i_102_;
                        } else {
                            anIntArray_179[i_123_] = i_102_;
                        }
                        i_119_ = ++i_120_;
                    }
                }
                i_117_ = --i_102_;
            }
            i_102_ = 0;
            if (anIntArray_158[1] > 0 || anIntArray_158[2] > 0) {
                i_102_ = (anIntArray_175[1] + anIntArray_175[2])
                        / (anIntArray_158[1] + anIntArray_158[2]);
            }
            int i_124_ = 0;
            if (anIntArray_158[3] > 0 || anIntArray_158[4] > 0) {
                i_124_ = (anIntArray_175[3] + anIntArray_175[4])
                        / (anIntArray_158[3] + anIntArray_158[4]);
            }
            int i_125_ = 0;
            if (anIntArray_158[6] > 0 || anIntArray_158[8] > 0) {
                i_125_ = (anIntArray_175[6] + anIntArray_175[8])
                        / (anIntArray_158[6] + anIntArray_158[8]);
            }
            int i_126_ = 0;
            int i_127_ = anIntArray_158[10];
            int[] is = anIntArrayArray_194[10];
            int[] is_128_ = anIntArray_203;
            if (i_126_ == i_127_) {
                i_126_ = 0;
                i_127_ = anIntArray_158[11];
                is = anIntArrayArray_194[11];
                is_128_ = anIntArray_179;
            }
            int i_129_;
            if (i_126_ < i_127_) {
                i_129_ = is_128_[i_126_];
            } else {
                i_129_ = -1000;
            }
            int i_131_;
            int i_130_ = i_131_ = 0;
            while (i_130_ < 10) {
                int i_132_ = i_131_;
                while (i_132_ == 0 && i_129_ > i_102_) {
                    void_method78(is[i_126_++]);
                    if (i_126_ == i_127_ && is != anIntArrayArray_194[11]) {
                        i_126_ = 0;
                        i_127_ = anIntArray_158[11];
                        is = anIntArrayArray_194[11];
                        is_128_ = anIntArray_179;
                    }
                    if (i_126_ < i_127_) {
                        i_129_ = is_128_[i_126_];
                        i_132_ = i_131_;
                    } else {
                        i_129_ = -1000;
                        i_132_ = i_131_;
                    }
                }
                int i_133_ = i_131_;
                while_0_:
                for (; ; ) {
                    int i_134_ = 3;
                    for (; ; ) {
                        if (i_133_ != i_134_ || i_129_ <= i_124_) {
                            break while_0_;
                        }
                        void_method78(is[i_126_++]);
                        if (i_126_ == i_127_ && is != anIntArrayArray_194[11]) {
                            i_126_ = 0;
                            i_127_ = anIntArray_158[11];
                            is = anIntArrayArray_194[11];
                            is_128_ = anIntArray_179;
                        }
                        if (i_126_ < i_127_) {
                            i_129_ = is_128_[i_126_];
                            i_133_ = i_131_;
                            break;
                        }
                        i_129_ = -1000;
                        i_133_ = i_131_;
                        i_134_ = 3;
                    }
                }
                int i_135_ = i_131_;
                while_1_:
                for (; ; ) {
                    int i_136_ = 5;
                    for (; ; ) {
                        if (i_135_ != i_136_ || i_129_ <= i_125_) {
                            break while_1_;
                        }
                        void_method78(is[i_126_++]);
                        if (i_126_ == i_127_ && is != anIntArrayArray_194[11]) {
                            i_126_ = 0;
                            i_127_ = anIntArray_158[11];
                            is = anIntArrayArray_194[11];
                            is_128_ = anIntArray_179;
                        }
                        if (i_126_ < i_127_) {
                            i_129_ = is_128_[i_126_];
                            i_135_ = i_131_;
                            break;
                        }
                        i_129_ = -1000;
                        i_135_ = i_131_;
                        i_136_ = 5;
                    }
                }
                int i_137_ = anIntArray_158[i_131_];
                int[] is_138_ = anIntArrayArray_194[i_131_];
                int i_140_;
                int i_139_ = i_140_ = 0;
                while (i_139_ < i_137_) {
                    void_method78(is_138_[i_140_]);
                    i_139_ = ++i_140_;
                }
                i_130_ = ++i_131_;
            }
            int i_141_ = i_129_;
            while (i_141_ != -1000) {
                void_method78(is[i_126_++]);
                if (i_126_ == i_127_ && is != anIntArrayArray_194[11]) {
                    i_126_ = 0;
                    is = anIntArrayArray_194[11];
                    i_127_ = anIntArray_158[11];
                    is_128_ = anIntArray_179;
                }
                i_141_ = i_126_ < i_127_ ? i_129_ = is_128_[i_126_]
                        : (i_129_ = -1000);
            }
        }
    }

    public void void_method69(Model var_a_sub_46_164_, boolean bool) {
        vertexCount = var_a_sub_46_164_.vertexCount;
        triangleCount = var_a_sub_46_164_.triangleCount;
        textureTriangleCount = var_a_sub_46_164_.textureTriangleCount;
        if (anIntArray_193.length < vertexCount) {
            anIntArray_193 = new int[vertexCount + 100];
            anIntArray_202 = new int[vertexCount + 100];
            anIntArray_169 = new int[vertexCount + 100];
        }
        anIntArray_205 = anIntArray_193;
        anIntArray_191 = anIntArray_202;
        anIntArray_189 = anIntArray_169;
        int i_165_;
        int i = i_165_ = 0;
        while (i < vertexCount) {
            anIntArray_205[i_165_] = var_a_sub_46_164_.anIntArray_205[i_165_];
            anIntArray_191[i_165_] = var_a_sub_46_164_.anIntArray_191[i_165_];
            anIntArray_189[i_165_] = var_a_sub_46_164_.anIntArray_189[i_165_];
            i = ++i_165_;
        }
        if (bool) {
            triangleAlphas = var_a_sub_46_164_.triangleAlphas;
        } else {
            if (anIntArray_161.length < triangleCount) {
                anIntArray_161 = new int[triangleCount + 100];
            }
            triangleAlphas = anIntArray_161;
            if (var_a_sub_46_164_.triangleAlphas == null) {
                int i_166_ = i_165_ = 0;
                while (i_166_ < triangleCount) {
                    triangleAlphas[i_165_] = 0;
                    i_166_ = ++i_165_;
                }
            } else {
                System.arraycopy(var_a_sub_46_164_.triangleAlphas, 0,
                        triangleAlphas, 0, triangleCount);
            }
        }
        triangleRenderTypes = var_a_sub_46_164_.triangleRenderTypes;
        modelColors = var_a_sub_46_164_.modelColors;
        triangleRenderPriorities = var_a_sub_46_164_.triangleRenderPriorities;
        anInt_213 = var_a_sub_46_164_.anInt_213;
        anIntArrayArray_173 = var_a_sub_46_164_.anIntArrayArray_173;
        anIntArrayArray_209 = var_a_sub_46_164_.anIntArrayArray_209;
        triangleVertex1 = var_a_sub_46_164_.triangleVertex1;
        triangleVertex2 = var_a_sub_46_164_.triangleVertex2;
        triangleVertex3 = var_a_sub_46_164_.triangleVertex3;
        anIntArray_182 = var_a_sub_46_164_.anIntArray_182;
        anIntArray_156 = var_a_sub_46_164_.anIntArray_156;
        anIntArray_171 = var_a_sub_46_164_.anIntArray_171;
        textureTriangleVertex1 = var_a_sub_46_164_.textureTriangleVertex1;
        textureTriangleVertex2 = var_a_sub_46_164_.textureTriangleVertex2;
        textureTriangleVertex3 = var_a_sub_46_164_.textureTriangleVertex3;
    }

    public void void_method71() {
        int i_269_;
        int i = i_269_ = 0;
        while (i < vertexCount) {
            anIntArray_189[i_269_] = -anIntArray_189[i_269_];
            i = ++i_269_;
        }
        int i_270_ = i_269_ = 0;
        while (i_270_ < triangleCount) {
            int i_271_ = triangleVertex1[i_269_];
            triangleVertex1[i_269_] = triangleVertex3[i_269_];
            triangleVertex3[i_269_] = i_271_;
            i_270_ = ++i_269_;
        }
    }

    private void void_method73(int i) {
        int i_278_ = Rasterizer3D.anInt_132;
        int i_279_ = Rasterizer3D.anInt_135;
        int i_280_ = 0;
        int i_281_ = triangleVertex1[i];
        int i_282_ = triangleVertex2[i];
        int i_283_ = triangleVertex3[i];
        int i_284_ = anIntArray_195[i_281_];
        int i_285_ = anIntArray_195[i_282_];
        int i_286_ = anIntArray_195[i_283_];
        if (i_284_ >= 50) {
            anIntArray_214[i_280_] = anIntArray_148[i_281_];
            anIntArray_180[i_280_] = anIntArray_199[i_281_];
            anIntArray_187[i_280_++] = anIntArray_182[i];
        } else {
            int i_287_ = anIntArray_188[i_281_];
            int i_288_ = anIntArray_160[i_281_];
            int i_289_ = anIntArray_182[i];
            if (i_286_ >= 50) {
                int i_290_ = (50 - i_284_) * anIntArray_151[i_286_ - i_284_];
                anIntArray_214[i_280_] = i_278_
                        + (i_287_
                        + ((anIntArray_188[i_283_] - i_287_) * i_290_ >> 16) << 9)
                        / 50;
                anIntArray_180[i_280_] = i_279_
                        + (i_288_
                        + ((anIntArray_160[i_283_] - i_288_) * i_290_ >> 16) << 9)
                        / 50;
                anIntArray_187[i_280_++] = i_289_
                        + ((anIntArray_171[i] - i_289_) * i_290_ >> 16);
            }
            if (i_285_ >= 50) {
                int i_291_ = (50 - i_284_) * anIntArray_151[i_285_ - i_284_];
                anIntArray_214[i_280_] = i_278_
                        + (i_287_
                        + ((anIntArray_188[i_282_] - i_287_) * i_291_ >> 16) << 9)
                        / 50;
                anIntArray_180[i_280_] = i_279_
                        + (i_288_
                        + ((anIntArray_160[i_282_] - i_288_) * i_291_ >> 16) << 9)
                        / 50;
                anIntArray_187[i_280_++] = i_289_
                        + ((anIntArray_156[i] - i_289_) * i_291_ >> 16);
            }
        }
        if (i_285_ >= 50) {
            anIntArray_214[i_280_] = anIntArray_148[i_282_];
            anIntArray_180[i_280_] = anIntArray_199[i_282_];
            anIntArray_187[i_280_++] = anIntArray_156[i];
        } else {
            int i_292_ = anIntArray_188[i_282_];
            int i_293_ = anIntArray_160[i_282_];
            int i_294_ = anIntArray_156[i];
            if (i_284_ >= 50) {
                int i_295_ = (50 - i_285_) * anIntArray_151[i_284_ - i_285_];
                anIntArray_214[i_280_] = i_278_
                        + (i_292_
                        + ((anIntArray_188[i_281_] - i_292_) * i_295_ >> 16) << 9)
                        / 50;
                anIntArray_180[i_280_] = i_279_
                        + (i_293_
                        + ((anIntArray_160[i_281_] - i_293_) * i_295_ >> 16) << 9)
                        / 50;
                anIntArray_187[i_280_++] = i_294_
                        + ((anIntArray_182[i] - i_294_) * i_295_ >> 16);
            }
            if (i_286_ >= 50) {
                int i_296_ = (50 - i_285_) * anIntArray_151[i_286_ - i_285_];
                anIntArray_214[i_280_] = i_278_
                        + (i_292_
                        + ((anIntArray_188[i_283_] - i_292_) * i_296_ >> 16) << 9)
                        / 50;
                anIntArray_180[i_280_] = i_279_
                        + (i_293_
                        + ((anIntArray_160[i_283_] - i_293_) * i_296_ >> 16) << 9)
                        / 50;
                anIntArray_187[i_280_++] = i_294_
                        + ((anIntArray_171[i] - i_294_) * i_296_ >> 16);
            }
        }
        if (i_286_ >= 50) {
            anIntArray_214[i_280_] = anIntArray_148[i_283_];
            anIntArray_180[i_280_] = anIntArray_199[i_283_];
            anIntArray_187[i_280_++] = anIntArray_171[i];
        } else {
            int i_297_ = anIntArray_188[i_283_];
            int i_298_ = anIntArray_160[i_283_];
            int i_299_ = anIntArray_171[i];
            if (i_285_ >= 50) {
                int i_300_ = (50 - i_286_) * anIntArray_151[i_285_ - i_286_];
                anIntArray_214[i_280_] = i_278_
                        + (i_297_
                        + ((anIntArray_188[i_282_] - i_297_) * i_300_ >> 16) << 9)
                        / 50;
                anIntArray_180[i_280_] = i_279_
                        + (i_298_
                        + ((anIntArray_160[i_282_] - i_298_) * i_300_ >> 16) << 9)
                        / 50;
                anIntArray_187[i_280_++] = i_299_
                        + ((anIntArray_156[i] - i_299_) * i_300_ >> 16);
            }
            if (i_284_ >= 50) {
                int i_301_ = (50 - i_286_) * anIntArray_151[i_284_ - i_286_];
                anIntArray_214[i_280_] = i_278_
                        + (i_297_
                        + ((anIntArray_188[i_281_] - i_297_) * i_301_ >> 16) << 9)
                        / 50;
                anIntArray_180[i_280_] = i_279_
                        + (i_298_
                        + ((anIntArray_160[i_281_] - i_298_) * i_301_ >> 16) << 9)
                        / 50;
                anIntArray_187[i_280_++] = i_299_
                        + ((anIntArray_182[i] - i_299_) * i_301_ >> 16);
            }
        }
        int i_302_ = anIntArray_214[0];
        int i_303_ = anIntArray_214[1];
        int i_304_ = anIntArray_214[2];
        int i_305_ = anIntArray_180[0];
        int i_306_ = anIntArray_180[1];
        int i_307_ = anIntArray_180[2];
        if ((i_302_ - i_303_) * (i_307_ - i_306_) - (i_305_ - i_306_)
                * (i_304_ - i_303_) > 0) {
            Rasterizer3D.aBoolean_128 = false;
            if (i_280_ == 3) {
                if (i_302_ < 0 || i_303_ < 0 || i_304_ < 0
                        || i_302_ > Rasterizer.anInt_434
                        || i_303_ > Rasterizer.anInt_434
                        || i_304_ > Rasterizer.anInt_434) {
                    Rasterizer3D.aBoolean_128 = true;
                }
                int i_308_;
                if (triangleRenderTypes == null) {
                    i_308_ = 0;
                } else {
                    i_308_ = triangleRenderTypes[i] & 0x3;
                }
                if (i_308_ == 0) {
                    Rasterizer3D.void_method58(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_187[0],
                            anIntArray_187[1], anIntArray_187[2]);
                } else if (i_308_ == 1) {
                    Rasterizer3D.method60(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_154[anIntArray_182[i]]);
                } else if (i_308_ == 2) {
                    int i_309_ = triangleRenderTypes[i] >> 2;
                    int i_310_ = textureTriangleVertex1[i_309_];
                    int i_311_ = textureTriangleVertex2[i_309_];
                    int i_312_ = textureTriangleVertex3[i_309_];
                    Rasterizer3D.void_method59(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_187[0],
                            anIntArray_187[1], anIntArray_187[2],
                            anIntArray_188[i_310_], anIntArray_188[i_311_],
                            anIntArray_188[i_312_], anIntArray_160[i_310_],
                            anIntArray_160[i_311_], anIntArray_160[i_312_],
                            anIntArray_195[i_310_], anIntArray_195[i_311_],
                            anIntArray_195[i_312_], modelColors[i]);
                } else if (i_308_ == 3) {
                    int i_313_ = triangleRenderTypes[i] >> 2;
                    int i_314_ = textureTriangleVertex1[i_313_];
                    int i_315_ = textureTriangleVertex2[i_313_];
                    int i_316_ = textureTriangleVertex3[i_313_];
                    Rasterizer3D.void_method59(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_182[i],
                            anIntArray_182[i], anIntArray_182[i],
                            anIntArray_188[i_314_], anIntArray_188[i_315_],
                            anIntArray_188[i_316_], anIntArray_160[i_314_],
                            anIntArray_160[i_315_], anIntArray_160[i_316_],
                            anIntArray_195[i_314_], anIntArray_195[i_315_],
                            anIntArray_195[i_316_], modelColors[i]);
                }
            }
            if (i_280_ == 4) {
                if (i_302_ < 0 || i_303_ < 0 || i_304_ < 0
                        || i_302_ > Rasterizer.anInt_434
                        || i_303_ > Rasterizer.anInt_434
                        || i_304_ > Rasterizer.anInt_434
                        || anIntArray_214[3] < 0
                        || anIntArray_214[3] > Rasterizer.anInt_434) {
                    Rasterizer3D.aBoolean_128 = true;
                }
                int i_317_;
                if (triangleRenderTypes == null) {
                    i_317_ = 0;
                } else {
                    i_317_ = triangleRenderTypes[i] & 0x3;
                }
                if (i_317_ == 0) {
                    Rasterizer3D.void_method58(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_187[0],
                            anIntArray_187[1], anIntArray_187[2]);
                    Rasterizer3D.void_method58(i_305_, i_307_,
                            anIntArray_180[3], i_302_, i_304_,
                            anIntArray_214[3], anIntArray_187[0],
                            anIntArray_187[2], anIntArray_187[3]);
                } else if (i_317_ == 1) {
                    int i_318_ = anIntArray_154[anIntArray_182[i]];
                    Rasterizer3D.method60(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, i_318_);
                    Rasterizer3D.method60(i_305_, i_307_, anIntArray_180[3],
                            i_302_, i_304_, anIntArray_214[3], i_318_);
                } else if (i_317_ == 2) {
                    int i_319_ = triangleRenderTypes[i] >> 2;
                    int i_320_ = textureTriangleVertex1[i_319_];
                    int i_321_ = textureTriangleVertex2[i_319_];
                    int i_322_ = textureTriangleVertex3[i_319_];
                    Rasterizer3D.void_method59(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_187[0],
                            anIntArray_187[1], anIntArray_187[2],
                            anIntArray_188[i_320_], anIntArray_188[i_321_],
                            anIntArray_188[i_322_], anIntArray_160[i_320_],
                            anIntArray_160[i_321_], anIntArray_160[i_322_],
                            anIntArray_195[i_320_], anIntArray_195[i_321_],
                            anIntArray_195[i_322_], modelColors[i]);
                    Rasterizer3D.void_method59(i_305_, i_307_,
                            anIntArray_180[3], i_302_, i_304_,
                            anIntArray_214[3], anIntArray_187[0],
                            anIntArray_187[2], anIntArray_187[3],
                            anIntArray_188[i_320_], anIntArray_188[i_321_],
                            anIntArray_188[i_322_], anIntArray_160[i_320_],
                            anIntArray_160[i_321_], anIntArray_160[i_322_],
                            anIntArray_195[i_320_], anIntArray_195[i_321_],
                            anIntArray_195[i_322_], modelColors[i]);
                } else if (i_317_ == 3) {
                    int i_323_ = triangleRenderTypes[i] >> 2;
                    int i_324_ = textureTriangleVertex1[i_323_];
                    int i_325_ = textureTriangleVertex2[i_323_];
                    int i_326_ = textureTriangleVertex3[i_323_];
                    Rasterizer3D.void_method59(i_305_, i_306_, i_307_, i_302_,
                            i_303_, i_304_, anIntArray_182[i],
                            anIntArray_182[i], anIntArray_182[i],
                            anIntArray_188[i_324_], anIntArray_188[i_325_],
                            anIntArray_188[i_326_], anIntArray_160[i_324_],
                            anIntArray_160[i_325_], anIntArray_160[i_326_],
                            anIntArray_195[i_324_], anIntArray_195[i_325_],
                            anIntArray_195[i_326_], modelColors[i]);
                    Rasterizer3D.void_method59(i_305_, i_307_,
                            anIntArray_180[3], i_302_, i_304_,
                            anIntArray_214[3], anIntArray_182[i],
                            anIntArray_182[i], anIntArray_182[i],
                            anIntArray_188[i_324_], anIntArray_188[i_325_],
                            anIntArray_188[i_326_], anIntArray_160[i_324_],
                            anIntArray_160[i_325_], anIntArray_160[i_326_],
                            anIntArray_195[i_324_], anIntArray_195[i_325_],
                            anIntArray_195[i_326_], modelColors[i]);
                }
            }
        }
    }

    public void void_method75(int i) {
        int i_344_ = anIntArray_150[i];
        int i_345_ = anIntArray_164[i];
        int i_347_;
        int i_346_ = i_347_ = 0;
        while (i_346_ < vertexCount) {
            int i_348_ = anIntArray_191[i_347_] * i_345_
                    - anIntArray_189[i_347_] * i_344_ >> 16;
            anIntArray_189[i_347_] = anIntArray_191[i_347_] * i_344_
                    + anIntArray_189[i_347_] * i_345_ >> 16;
            anIntArray_191[i_347_] = i_348_;
            i_346_ = ++i_347_;
        }
    }

    private void void_method78(int i) {
        if (aBooleanArray_198[i]) {
            void_method73(i);
        } else {
            int i_407_ = triangleVertex1[i];
            int i_408_ = triangleVertex2[i];
            int i_409_ = triangleVertex3[i];
            Rasterizer3D.aBoolean_128 = aBooleanArray_152[i];
            if (triangleAlphas == null) {
                Rasterizer3D.anInt_126 = 0;
            } else {
                Rasterizer3D.anInt_126 = triangleAlphas[i];
            }
            int i_410_;
            if (triangleRenderTypes == null) {
                i_410_ = 0;
            } else {
                i_410_ = triangleRenderTypes[i] & 0x3;
            }
            if (i_410_ == 0) {
                Rasterizer3D.void_method58(anIntArray_199[i_407_],
                        anIntArray_199[i_408_], anIntArray_199[i_409_],
                        anIntArray_148[i_407_], anIntArray_148[i_408_],
                        anIntArray_148[i_409_], anIntArray_182[i],
                        anIntArray_156[i], anIntArray_171[i]);
            } else if (i_410_ == 1) {
                Rasterizer3D.method60(anIntArray_199[i_407_],
                        anIntArray_199[i_408_], anIntArray_199[i_409_],
                        anIntArray_148[i_407_], anIntArray_148[i_408_],
                        anIntArray_148[i_409_],
                        anIntArray_154[anIntArray_182[i]]);
            } else if (i_410_ == 2) {
                int i_411_ = triangleRenderTypes[i] >> 2;
                int i_412_ = textureTriangleVertex1[i_411_];
                int i_413_ = textureTriangleVertex2[i_411_];
                int i_414_ = textureTriangleVertex3[i_411_];
                Rasterizer3D.void_method59(anIntArray_199[i_407_],
                        anIntArray_199[i_408_], anIntArray_199[i_409_],
                        anIntArray_148[i_407_], anIntArray_148[i_408_],
                        anIntArray_148[i_409_], anIntArray_182[i],
                        anIntArray_156[i], anIntArray_171[i],
                        anIntArray_188[i_412_], anIntArray_188[i_413_],
                        anIntArray_188[i_414_], anIntArray_160[i_412_],
                        anIntArray_160[i_413_], anIntArray_160[i_414_],
                        anIntArray_195[i_412_], anIntArray_195[i_413_],
                        anIntArray_195[i_414_], modelColors[i]);
            } else if (i_410_ == 3) {
                int i_415_ = triangleRenderTypes[i] >> 2;
                int i_416_ = textureTriangleVertex1[i_415_];
                int i_417_ = textureTriangleVertex2[i_415_];
                int i_418_ = textureTriangleVertex3[i_415_];
                Rasterizer3D.void_method59(anIntArray_199[i_407_],
                        anIntArray_199[i_408_], anIntArray_199[i_409_],
                        anIntArray_148[i_407_], anIntArray_148[i_408_],
                        anIntArray_148[i_409_], anIntArray_182[i],
                        anIntArray_182[i], anIntArray_182[i],
                        anIntArray_188[i_416_], anIntArray_188[i_417_],
                        anIntArray_188[i_418_], anIntArray_160[i_416_],
                        anIntArray_160[i_417_], anIntArray_160[i_418_],
                        anIntArray_195[i_416_], anIntArray_195[i_417_],
                        anIntArray_195[i_418_], modelColors[i]);
            }
        }
    }

    public void void_method79(int i) {
        int i_420_;
        int i_419_ = i_420_ = 0;
        while (i_419_ < vertexCount) {
            anIntArray_205[i_420_] = anIntArray_205[i_420_] / i;
            anIntArray_191[i_420_] = anIntArray_191[i_420_] / i;
            anIntArray_189[i_420_] = anIntArray_189[i_420_] / i;
            i_419_ = ++i_420_;
        }
    }

    public void light(int i, int i_421_, int i_422_, int i_423_, int i_424_,
                      boolean bool) {
        int i_425_ = (int) Math.sqrt((double) (i_422_ * i_422_ + i_423_
                * i_423_ + i_424_ * i_424_));
        int i_426_ = i_421_ * i_425_ >> 8;
        if (anIntArray_182 == null) {
            anIntArray_182 = new int[triangleCount];
            anIntArray_156 = new int[triangleCount];
            anIntArray_171 = new int[triangleCount];
        }
        if (vertexNormals == null) {
            vertexNormals = new VertexNormal[vertexCount];
            int i_428_;
            int i_427_ = i_428_ = 0;
            while (i_427_ < vertexCount) {
                vertexNormals[i_428_] = new VertexNormal();
                i_427_ = ++i_428_;
            }
        }
        int i_430_;
        int i_429_ = i_430_ = 0;
        while (i_429_ < triangleCount) {
            if (modelColors != null && triangleAlphas != null
                    && modelColors[i_430_] == 55232) {
                modelColors[i_430_] = 6798;
            }
            int i_431_ = triangleVertex1[i_430_];
            int i_432_ = triangleVertex2[i_430_];
            int i_433_ = triangleVertex3[i_430_];
            int i_434_ = anIntArray_205[i_432_] - anIntArray_205[i_431_];
            int i_435_ = anIntArray_191[i_432_] - anIntArray_191[i_431_];
            int i_436_ = anIntArray_189[i_432_] - anIntArray_189[i_431_];
            int i_437_ = anIntArray_205[i_433_] - anIntArray_205[i_431_];
            int i_438_ = anIntArray_191[i_433_] - anIntArray_191[i_431_];
            int i_439_ = anIntArray_189[i_433_] - anIntArray_189[i_431_];
            int i_440_ = i_435_ * i_439_ - i_438_ * i_436_;
            int i_441_ = i_436_ * i_437_ - i_439_ * i_434_;
            int i_442_ = i_434_ * i_438_ - i_437_ * i_435_;
            int i_443_ = i_440_;
            while (i_443_ > 8192 || i_441_ > 8192 || i_442_ > 8192
                    || i_440_ < -8192 || i_441_ < -8192 || i_442_ < -8192) {
                i_440_ >>= 1;
                i_441_ >>= 1;
                i_442_ >>= 1;
                i_443_ = i_440_;
            }
            int i_444_;
            if ((i_444_ = (int) Math.sqrt((double) (i_440_ * i_440_ + i_441_
                    * i_441_ + i_442_ * i_442_))) <= 0) {
                i_444_ = 1;
            }
            i_440_ = i_440_ * 256 / i_444_;
            i_441_ = i_441_ * 256 / i_444_;
            i_442_ = i_442_ * 256 / i_444_;
            if (triangleRenderTypes == null || (triangleRenderTypes[i_430_] & 0x1) == 0) {
                VertexNormal vertexNormal;
                (vertexNormal = vertexNormals[i_431_]).an_int_116 += i_440_;
                vertexNormal.an_int_118 += i_441_;
                vertexNormal.an_int_115 += i_442_;
                vertexNormal.an_int_117++;
                (vertexNormal = vertexNormals[i_432_]).an_int_116 += i_440_;
                vertexNormal.an_int_118 += i_441_;
                vertexNormal.an_int_115 += i_442_;
                vertexNormal.an_int_117++;
                (vertexNormal = vertexNormals[i_433_]).an_int_116 += i_440_;
                vertexNormal.an_int_118 += i_441_;
                vertexNormal.an_int_115 += i_442_;
                vertexNormal.an_int_117++;
            } else {
                int i_445_ = i
                        + (i_422_ * i_440_ + i_423_ * i_441_ + i_424_ * i_442_)
                        / (i_426_ + i_426_ / 2);
                anIntArray_182[i_430_] = int_method85(modelColors[i_430_],
                        i_445_, triangleRenderTypes[i_430_]);
            }
            i_429_ = ++i_430_;
        }
        if (bool) {
            void_method86(i, i_426_, i_422_, i_423_, i_424_);
        } else {
            aVertexNormaArray = new VertexNormal[vertexCount];
            int i_446_ = i_430_ = 0;
            while (i_446_ < vertexCount) {
                VertexNormal class_w = vertexNormals[i_430_];
                VertexNormal class_w_447_ = aVertexNormaArray[i_430_] = new VertexNormal();
                class_w_447_.an_int_116 = class_w.an_int_116;
                class_w_447_.an_int_118 = class_w.an_int_118;
                class_w_447_.an_int_115 = class_w.an_int_115;
                class_w_447_.an_int_117 = class_w.an_int_117;
                i_446_ = ++i_430_;
            }
        }
        if (bool) {
            void_method38();
        } else {
            void_method64();
        }
    }

    public void scale(int i, int i_448_, int i_449_) {
        int vertex;
        int i_450_ = vertex = 0;
        while (i_450_ < vertexCount) {
            anIntArray_205[vertex] = anIntArray_205[vertex] * i / 128;
            anIntArray_191[vertex] = anIntArray_191[vertex] * i_449_ / 128;
            anIntArray_189[vertex] = anIntArray_189[vertex] * i_448_ / 128;
            i_450_ = ++vertex;
        }
    }

    private void method84(int i, int[] is, int i_494_, int i_495_, int i_496_) {
        int i_497_ = is.length;
        if (i == 0) {
            int i_498_ = 0;
            anInt_192 = 0;
            anInt_157 = 0;
            anInt_167 = 0;
            int i_500_;
            int i_499_ = i_500_ = 0;
            while (i_499_ < i_497_) {
                int i_501_;
                if ((i_501_ = is[i_500_]) < anIntArrayArray_209.length) {
                    int[] is_502_ = anIntArrayArray_209[i_501_];
                    int i_504_;
                    int i_503_ = i_504_ = 0;
                    while (i_503_ < is_502_.length) {
                        int i_505_ = is_502_[i_504_];
                        anInt_192 += anIntArray_205[i_505_];
                        anInt_157 += anIntArray_191[i_505_];
                        anInt_167 += anIntArray_189[i_505_];
                        i_498_++;
                        i_503_ = ++i_504_;
                    }
                }
                i_499_ = ++i_500_;
            }
            if (i_498_ > 0) {
                anInt_192 = anInt_192 / i_498_ + i_494_;
                anInt_157 = anInt_157 / i_498_ + i_495_;
                anInt_167 = anInt_167 / i_498_ + i_496_;
            } else {
                anInt_192 = i_494_;
                anInt_157 = i_495_;
                anInt_167 = i_496_;
            }
        } else if (i == 1) {
            int i_507_;
            int i_506_ = i_507_ = 0;
            while (i_506_ < i_497_) {
                int i_508_;
                if ((i_508_ = is[i_507_]) < anIntArrayArray_209.length) {
                    int[] is_509_ = anIntArrayArray_209[i_508_];
                    int i_511_;
                    int i_510_ = i_511_ = 0;
                    while (i_510_ < is_509_.length) {
                        int i_512_ = is_509_[i_511_];
                        anIntArray_205[i_512_] += i_494_;
                        anIntArray_191[i_512_] += i_495_;
                        anIntArray_189[i_512_] += i_496_;
                        i_510_ = ++i_511_;
                    }
                }
                i_506_ = ++i_507_;
            }
        } else if (i == 2) {
            int i_514_;
            int i_513_ = i_514_ = 0;
            while (i_513_ < i_497_) {
                int i_515_;
                if ((i_515_ = is[i_514_]) < anIntArrayArray_209.length) {
                    int[] is_516_ = anIntArrayArray_209[i_515_];
                    for (int element : is_516_) {
                        int i_518_ = element;
                        anIntArray_205[i_518_] -= anInt_192;
                        anIntArray_191[i_518_] -= anInt_157;
                        anIntArray_189[i_518_] -= anInt_167;
                        int i_519_ = (i_494_ & 0xff) * 8;
                        int i_520_ = (i_495_ & 0xff) * 8;
                        int i_521_;
                        if ((i_521_ = (i_496_ & 0xff) * 8) != 0) {
                            int i_522_ = anIntArray_150[i_521_];
                            int i_523_ = anIntArray_164[i_521_];
                            int i_524_ = anIntArray_191[i_518_] * i_522_
                                    + anIntArray_205[i_518_] * i_523_ >> 16;
                            anIntArray_191[i_518_] = anIntArray_191[i_518_]
                                    * i_523_ - anIntArray_205[i_518_] * i_522_ >> 16;
                            anIntArray_205[i_518_] = i_524_;
                        }
                        if (i_519_ != 0) {
                            int i_525_ = anIntArray_150[i_519_];
                            int i_526_ = anIntArray_164[i_519_];
                            int i_527_ = anIntArray_191[i_518_] * i_526_
                                    - anIntArray_189[i_518_] * i_525_ >> 16;
                            anIntArray_189[i_518_] = anIntArray_191[i_518_]
                                    * i_525_ + anIntArray_189[i_518_] * i_526_ >> 16;
                            anIntArray_191[i_518_] = i_527_;
                        }
                        if (i_520_ != 0) {
                            int i_528_ = anIntArray_150[i_520_];
                            int i_529_ = anIntArray_164[i_520_];
                            int i_530_ = anIntArray_189[i_518_] * i_528_
                                    + anIntArray_205[i_518_] * i_529_ >> 16;
                            anIntArray_189[i_518_] = anIntArray_189[i_518_]
                                    * i_529_ - anIntArray_205[i_518_] * i_528_ >> 16;
                            anIntArray_205[i_518_] = i_530_;
                        }
                        anIntArray_205[i_518_] += anInt_192;
                        anIntArray_191[i_518_] += anInt_157;
                        anIntArray_189[i_518_] += anInt_167;
                    }
                }
                i_513_ = ++i_514_;
            }
        } else if (i == 3) {
            int i_532_;
            int i_531_ = i_532_ = 0;
            while (i_531_ < i_497_) {
                int i_533_;
                if ((i_533_ = is[i_532_]) < anIntArrayArray_209.length) {
                    int[] is_534_ = anIntArrayArray_209[i_533_];
                    int i_536_;
                    int i_535_ = i_536_ = 0;
                    while (i_535_ < is_534_.length) {
                        int i_537_ = is_534_[i_536_];
                        anIntArray_205[i_537_] -= anInt_192;
                        anIntArray_191[i_537_] -= anInt_157;
                        anIntArray_189[i_537_] -= anInt_167;
                        anIntArray_205[i_537_] = anIntArray_205[i_537_]
                                * i_494_ / 128;
                        anIntArray_191[i_537_] = anIntArray_191[i_537_]
                                * i_495_ / 128;
                        anIntArray_189[i_537_] = anIntArray_189[i_537_]
                                * i_496_ / 128;
                        anIntArray_205[i_537_] += anInt_192;
                        anIntArray_191[i_537_] += anInt_157;
                        anIntArray_189[i_537_] += anInt_167;
                        i_535_ = ++i_536_;
                    }
                }
                i_531_ = ++i_532_;
            }
        } else if (i == 5 && anIntArrayArray_173 != null
                && triangleAlphas != null) {
            int i_539_;
            int i_538_ = i_539_ = 0;
            while (i_538_ < i_497_) {
                int i_540_;
                if ((i_540_ = is[i_539_]) < anIntArrayArray_173.length) {
                    int[] is_541_ = anIntArrayArray_173[i_540_];
                    int i_543_;
                    int i_542_ = i_543_ = 0;
                    while (i_542_ < is_541_.length) {
                        int i_544_ = is_541_[i_543_];
                        triangleAlphas[i_544_] += i_494_ * 8;
                        if (triangleAlphas[i_544_] < 0) {
                            triangleAlphas[i_544_] = 0;
                        }
                        if (triangleAlphas[i_544_] > 255) {
                            triangleAlphas[i_544_] = 255;
                        }
                        i_542_ = ++i_543_;
                    }
                }
                i_538_ = ++i_539_;
            }
        }
    }

    public void void_method86(int i, int i_571_, int i_572_, int i_573_,
                              int i_574_) {
        int i_576_;
        int i_575_ = i_576_ = 0;
        while (i_575_ < triangleCount) {
            int i_577_ = triangleVertex1[i_576_];
            int i_578_ = triangleVertex2[i_576_];
            int i_579_ = triangleVertex3[i_576_];
            if (triangleRenderTypes == null) {
                int i_580_ = modelColors[i_576_];
                VertexNormal class_w = vertexNormals[i_577_];
                int i_581_ = i
                        + (i_572_ * class_w.an_int_116 + i_573_
                        * class_w.an_int_118 + i_574_
                        * class_w.an_int_115)
                        / (i_571_ * class_w.an_int_117);
                anIntArray_182[i_576_] = int_method85(i_580_, i_581_, 0);
                class_w = vertexNormals[i_578_];
                i_581_ = i
                        + (i_572_ * class_w.an_int_116 + i_573_
                        * class_w.an_int_118 + i_574_
                        * class_w.an_int_115)
                        / (i_571_ * class_w.an_int_117);
                anIntArray_156[i_576_] = int_method85(i_580_, i_581_, 0);
                class_w = vertexNormals[i_579_];
                i_581_ = i
                        + (i_572_ * class_w.an_int_116 + i_573_
                        * class_w.an_int_118 + i_574_
                        * class_w.an_int_115)
                        / (i_571_ * class_w.an_int_117);
                anIntArray_171[i_576_] = int_method85(i_580_, i_581_, 0);
            } else if ((triangleRenderTypes[i_576_] & 0x1) == 0) {
                int i_582_ = modelColors[i_576_];
                int i_583_ = triangleRenderTypes[i_576_];
                VertexNormal class_w = vertexNormals[i_577_];
                int i_584_ = i
                        + (i_572_ * class_w.an_int_116 + i_573_
                        * class_w.an_int_118 + i_574_
                        * class_w.an_int_115)
                        / (i_571_ * class_w.an_int_117);
                anIntArray_182[i_576_] = int_method85(i_582_, i_584_, i_583_);
                class_w = vertexNormals[i_578_];
                i_584_ = i
                        + (i_572_ * class_w.an_int_116 + i_573_
                        * class_w.an_int_118 + i_574_
                        * class_w.an_int_115)
                        / (i_571_ * class_w.an_int_117);
                anIntArray_156[i_576_] = int_method85(i_582_, i_584_, i_583_);
                class_w = vertexNormals[i_579_];
                i_584_ = i
                        + (i_572_ * class_w.an_int_116 + i_573_
                        * class_w.an_int_118 + i_574_
                        * class_w.an_int_115)
                        / (i_571_ * class_w.an_int_117);
                anIntArray_171[i_576_] = int_method85(i_582_, i_584_, i_583_);
            }
            i_575_ = ++i_576_;
        }
        vertexNormals = null;
        aVertexNormaArray = null;
        vertexSkins = null;
        triangleSkins = null;
        if (triangleRenderTypes != null) {
            int i_585_ = i_576_ = 0;
            while (i_585_ < triangleCount) {
                if ((triangleRenderTypes[i_576_] & 0x2) == 2) {
                    return;
                }
                i_585_ = ++i_576_;
            }
        }
        modelColors = null;
    }

    public void void_method87(int i, int i_586_, int i_587_) {
        int i_589_;
        int i_588_ = i_589_ = 0;
        while (i_588_ < vertexCount) {
            anIntArray_205[i_589_] += i;
            anIntArray_191[i_589_] += i_586_;
            anIntArray_189[i_589_] += i_587_;
            i_588_ = ++i_589_;
        }
    }

    public void transform(int frame) {
        Animation animation;
        if (anIntArrayArray_209 != null
                && frame != -1
                && (animation = Animation.getAnimation(frame)) != null) {
            Skins skins = animation.skins;
            anInt_192 = 0;
            anInt_157 = 0;
            anInt_167 = 0;
            int linkIndex;
            int pointer = linkIndex = 0;
            while (pointer < animation.translatorCount) {
                int opcode = animation.indexFrameIds[linkIndex];
                method84(skins.opcodes[opcode],
                        skins.anIntArrayArray_582[opcode],
                        animation.translator_x[linkIndex],
                        animation.translator_y[linkIndex],
                        animation.translator_z[linkIndex]);
                pointer = ++linkIndex;
            }
        }
    }


    private void readTriangleVertices(InputBuffer buf1, InputBuffer buf2) {
        int i_557_ = 0;
        int i_563_ = 0;
        int i_564_ = 0;
        int i_565_ = 0;
        int i_567_;
        int i_566_ = i_567_ = 0;
        while (i_566_ < triangleCount) {
            int i_568_ = buf2.readUnsignedByte();
            if (i_568_ == 1) {
                i_565_ = i_557_ = buf1.readSmart() + i_565_;
                i_565_ = i_563_ = buf1.readSmart() + i_565_;
                i_565_ = i_564_ = buf1.readSmart() + i_565_;
                triangleVertex1[i_567_] = i_557_;
                triangleVertex2[i_567_] = i_563_;
                triangleVertex3[i_567_] = i_564_;
            }
            if (i_568_ == 2) {
                i_563_ = i_564_;
                i_565_ = i_564_ = buf1.readSmart() + i_565_;
                triangleVertex1[i_567_] = i_557_;
                triangleVertex2[i_567_] = i_563_;
                triangleVertex3[i_567_] = i_564_;
            }
            if (i_568_ == 3) {
                i_557_ = i_564_;
                i_565_ = i_564_ = buf1.readSmart() + i_565_;
                triangleVertex1[i_567_] = i_557_;
                triangleVertex2[i_567_] = i_563_;
                triangleVertex3[i_567_] = i_564_;
            }
            if (i_568_ == 4) {
                int i_569_ = i_557_;
                i_557_ = i_563_;
                i_563_ = i_569_;
                i_565_ = i_564_ = buf1.readSmart() + i_565_;
                triangleVertex1[i_567_] = i_557_;
                triangleVertex2[i_567_] = i_563_;
                triangleVertex3[i_567_] = i_564_;
            }
            i_566_ = ++i_567_;
        }
    }

    private void readTriangleVerticesIdk(InputBuffer buf1, InputBuffer buf2) {
        int i_82_ = 0;
        int i_88_ = 0;
        int i_89_ = 0;
        int i_90_ = 0;
        int i_92_;
        int i_91_ = i_92_ = 0;
        while (i_91_ < triangleCount) {
            int i_93_;
            if ((i_93_ = buf2.readUnsignedByte()) == 1) {
                i_90_ = i_82_ = buf1.readSmart() + i_90_;
                i_90_ = i_88_ = buf1.readSmart() + i_90_;
                i_90_ = i_89_ = buf1.readSmart() + i_90_;
                triangleVertex1[i_92_] = i_82_;
                triangleVertex2[i_92_] = i_88_;
                triangleVertex3[i_92_] = i_89_;
            }
            if (i_93_ == 2) {
                i_88_ = i_89_;
                i_90_ = i_89_ = buf1.readSmart() + i_90_;
                triangleVertex1[i_92_] = i_82_;
                triangleVertex2[i_92_] = i_88_;
                triangleVertex3[i_92_] = i_89_;
            }
            if (i_93_ == 3) {
                i_82_ = i_89_;
                i_90_ = i_89_ = buf1.readSmart() + i_90_;
                triangleVertex1[i_92_] = i_82_;
                triangleVertex2[i_92_] = i_88_;
                triangleVertex3[i_92_] = i_89_;
            }
            if (i_93_ == 4) {
                int i_94_ = i_82_;
                i_82_ = i_88_;
                i_88_ = i_94_;
                i_90_ = i_89_ = buf1.readSmart() + i_90_;
                triangleVertex1[i_92_] = i_82_;
                triangleVertex2[i_92_] = i_88_;
                triangleVertex3[i_92_] = i_89_;
            }
            i_91_ = ++i_92_;
        }
    }

    private void readTriangleVerticesIdk2(InputBuffer buf1, InputBuffer buf2) {
        int vertex1 = 0;
        int vertex2 = 0;
        int i_259_ = 0;
        int i_260_ = 0;
        int i_262_;
        int i_261_ = i_262_ = 0;
        while (i_261_ < triangleCount) {
            int i_263_ = buf2.readUnsignedByte();
            if (i_263_ == 1) {
                i_260_ = vertex1 = buf1.readSmart() + i_260_;
                i_260_ = vertex2 = buf1.readSmart() + i_260_;
                i_260_ = i_259_ = buf1.readSmart() + i_260_;
                triangleVertex1[i_262_] = vertex1;
                triangleVertex2[i_262_] = vertex2;
                triangleVertex3[i_262_] = i_259_;
            }
            if (i_263_ == 2) {
                vertex2 = i_259_;
                i_260_ = i_259_ = buf1.readSmart() + i_260_;
                triangleVertex1[i_262_] = vertex1;
                triangleVertex2[i_262_] = vertex2;
                triangleVertex3[i_262_] = i_259_;
            }
            if (i_263_ == 3) {
                vertex1 = i_259_;
                i_260_ = i_259_ = buf1.readSmart() + i_260_;
                triangleVertex1[i_262_] = vertex1;
                triangleVertex2[i_262_] = vertex2;
                triangleVertex3[i_262_] = i_259_;
            }
            if (i_263_ == 4) {
                int i_264_ = vertex1;
                vertex1 = vertex2;
                vertex2 = i_264_;
                i_260_ = i_259_ = buf1.readSmart() + i_260_;
                triangleVertex1[i_262_] = vertex1;
                triangleVertex2[i_262_] = vertex2;
                triangleVertex3[i_262_] = i_259_;
            }
            i_261_ = ++i_262_;
        }
    }
}
