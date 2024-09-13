package dev.openrune.rsds.fs.def;

import java.util.HashMap;

import com.displee.cache.CacheLibrary;
import com.displee.io.impl.InputBuffer;
import dev.openrune.rsds.io.Buffer;
import dev.openrune.rsds.GUI;
import dev.openrune.rsds.client.Model;
import dev.openrune.rsds.ui.ModelViewerFrame;

public class NpcDefinition {

    @SuppressWarnings("rawtypes")
    public static HashMap definitionMap = new HashMap();

    public static int method152(int i) {
        return i & 0x7f;
    }

    public static int method178(int i) {
        if (GUI.revision >= 667) {
            return i >>> 7;
        }
        if (GUI.revision >= 600) {
            return i >>> 7;
        }
        return i >>> 39;
    }

    @SuppressWarnings("unchecked")
    public static NpcDefinition getDefinition(CacheLibrary class_n, int id,
                                              boolean bool) {
        if (definitionMap.containsKey(Integer.valueOf(id))) {
            return (NpcDefinition) definitionMap.get(Integer.valueOf(id));
        }
        NpcDefinition definition = new NpcDefinition(class_n, id, bool);
        definitionMap.put(Integer.valueOf(id), definition);
        return definition;
    }

    public static NpcDefinition getDefinition(CacheLibrary class_n, int i) {
        return getDefinition(class_n, i, true);
    }

    public int[][] an_an_2Dims_int_array502_502;
    public byte[] an_an_byte_array481_481;
    public int[] chatheadModels;
    public int[] configs;
    public int[] models;
    public short[] recolorToFind;
    public short[] retextureToReplace;
    public short[] recolorToReplace;
    public short[] retextureToFind;
    public String[] actions;
    public boolean rotationFlag;
    public boolean isInteractable;
    public boolean hasShadow;
    private boolean aBoolean527;
    public boolean isMinimapVisible;
    public boolean hasRenderPriority;
    public byte walkMask;
    public byte innerShadowBrightness;
    public byte outerShadowBrightness;
    public byte respawnDirection;
    public int rotate180Animation;
    public int varpIndex;
    public int idleRotateLeftAnimation;
    public int an_int_489;
    public int heightScale;
    public int an_int_494;
    public int varbitId;
    public int idleRotateRightAnimation;
    public int an_int_498;
    public int ambient;
    public int standingAnimation;
    public int an_int_503;
    public int widthScale;
    public int an_int_506;
    public int renderEmote;
    public int an_int_508;
    public int an_int_509;
    public int rotationSpeed;
    public int rotateLeftAnimation;
    public int contrast;
    public int headIconSprite;
    public int combatLevel = -1;
    public int size;
    public int an_int_524;
    public int walkingAnimation;
    public int rotateRightAnimation;
    public short an_short_490;
    public short outerShadowColor;
    public short innerShadowColor;
    public short an_short_531;
    public String name;

    public NpcDefinition(CacheLibrary class_n, int i) {
        this(class_n, i, true);
    }

    public NpcDefinition(CacheLibrary class_n, int i, boolean bool) {
        idleRotateRightAnimation = -1;
        an_int_489 = i;
        void_method65();
        if (bool) {
            void_method30(class_n);
        }
    }

    public boolean method179() {
        return aBoolean527;
    }

    public Model o_method159() {
        if (configs != null) {
            NpcDefinition definition;
            if ((definition = o_method182()) == null) {
                return null;
            }
            return definition.o_method159();
        }
        if (models == null) {
            return null;
        }
        Model[] var_a_sub_46s = new Model[models.length];
        int i_2_;
        int i = i_2_ = 0;
        while (i < models.length) {
            Model[] var_a_sub_46s_3_ = var_a_sub_46s;
            int i_4_ = i_2_;
            if (GUI.modelViewerFrame != null) {
                /* empty */
            }
            var_a_sub_46s_3_[i_4_] = ModelViewerFrame
                    .getModelFromCache(models[i_2_]);
            i = ++i_2_;
        }
        Model var_a_sub_46;
        if (var_a_sub_46s.length == 1) {
            var_a_sub_46 = var_a_sub_46s[0];
        } else {
            var_a_sub_46 = new Model(var_a_sub_46s.length, var_a_sub_46s);
        }
        if (recolorToFind != null) {
            int i_5_ = i_2_ = 0;
            while (i_5_ < recolorToFind.length) {
                var_a_sub_46.recolor(recolorToFind[i_2_], recolorToReplace[i_2_]);
                i_5_ = ++i_2_;
            }
        }
        return var_a_sub_46;
    }

    public NpcDefinition o_method182() {
        int child;
        int i = child = 0;
        while (i < configs.length && configs[child] == -1) {
            i = ++child;
        }
        return getDefinition(GUI.cache, configs[child], true);
    }

    public void void_method156(Buffer buffer) {
        /* empty */
    }

    private void readValues(InputBuffer buffer) {
        int i;
        while ((i = buffer.readUnsignedByte()) != 0) {
            readValues(buffer, i);
        }
    }

    private void readValues(InputBuffer buffer, int opcode) {
        if (opcode == 1) {
            int i_6_ = buffer.readUnsignedByte();
            models = new int[i_6_];
            int i_8_;
            int i_7_ = i_8_ = 0;
            while (i_7_ < i_6_) {
                if (GUI.revision >= 667) {
                    models[i_8_] = buffer.readBigSmart();
                    if (models[i_8_] == 65535) {
                        models[i_8_] = -1;
                    }
                } else {
                    models[i_8_] = buffer.readUnsignedShort();
                }
                i_7_ = ++i_8_;
            }
        } else if (opcode == 2) {
            name = buffer.readString();
        } else if (opcode == 12) {
            size = buffer.readUnsignedByte();
        } else if (opcode == 13) {
            standingAnimation = buffer.readUnsignedShort();
        } else if (opcode == 14) {
            walkingAnimation = buffer.readUnsignedShort();
        } else if (opcode == 15) {
            idleRotateLeftAnimation = buffer.readUnsignedShort();
        } else if (opcode == 16) {
            idleRotateRightAnimation = buffer.readUnsignedShort();
        } else if (opcode == 17) {
            walkingAnimation = buffer.readUnsignedShort();
            rotate180Animation = buffer.readUnsignedShort();
            rotateLeftAnimation = buffer.readUnsignedShort();
            rotateRightAnimation = buffer.readUnsignedShort();
        } else if (opcode >= 30 && opcode < 35) {
            actions[opcode - 30] = buffer.readString();
        } else if (opcode == 40) {
            int i_9_ = buffer.readUnsignedByte();
            recolorToFind = new short[i_9_];
            recolorToReplace = new short[i_9_];
            int i_10_ = 0;
            int i_11_ = i_9_;
            while (i_11_ > i_10_) {
                recolorToFind[i_10_] = (short) buffer.readUnsignedShort();
                recolorToReplace[i_10_] = (short) buffer.readUnsignedShort();
                i_10_++;
                i_11_ = i_9_;
            }
        } else if (opcode == 41) {
            int i_12_ = buffer.readUnsignedByte();
            retextureToFind = new short[i_12_];
            retextureToReplace = new short[i_12_];
            int i_14_;
            int i_13_ = i_14_ = 0;
            while (i_13_ < i_12_) {
                retextureToFind[i_14_] = (short) buffer.readUnsignedShort();
                retextureToReplace[i_14_] = (short) buffer.readUnsignedShort();
                i_13_ = ++i_14_;
            }
        } else if (opcode == 42) {
            int i_15_ = buffer.readUnsignedByte();
            an_an_byte_array481_481 = new byte[i_15_];
            int i_16_ = 0;
            int i_17_ = i_15_;
            while (i_17_ > i_16_) {
                an_an_byte_array481_481[i_16_] = buffer.readByte();
                i_16_++;
                i_17_ = i_15_;
            }
        } else if (opcode == 60) {
            int i_18_ = buffer.readUnsignedByte();
            chatheadModels = new int[i_18_];
            int i_20_;
            int i_19_ = i_20_ = 0;
            while (i_19_ < i_18_) {
                if (GUI.revision >= 667) {
                    chatheadModels[i_20_] = buffer.readBigSmart();
                } else {
                    chatheadModels[i_20_] = buffer.readUnsignedShort();
                }
                i_19_ = ++i_20_;
            }
        } else if (opcode == 93) {
            isMinimapVisible = false;
        } else if (opcode == 95) {
            combatLevel = buffer.readUnsignedShort();
        } else if (opcode == 97) {
            widthScale = buffer.readUnsignedShort();
        } else if (opcode == 98) {
            heightScale = buffer.readUnsignedShort();
        } else if (opcode == 99) {
            hasRenderPriority = true;
        } else if (opcode == 100) {
            ambient = buffer.readByte();
        } else if (opcode == 101) {
            contrast = buffer.readByte() * 5;
        } else if (opcode == 102) {
            headIconSprite = buffer.readUnsignedShort();
        } else if (opcode == 103) {
            rotationSpeed = buffer.readUnsignedShort();
        } else if (opcode == 106 || opcode == 118) {
            varbitId = buffer.readUnsignedShort();
            if (varbitId == 65535) {
                varbitId = -1;
            }
            varpIndex = buffer.readUnsignedShort();
            int i_21_ = -1;
            if (varpIndex == 65535) {
                varpIndex = -1;
            }
            if (opcode == 118 && (i_21_ = buffer.readUnsignedShort()) == 65535) {
                i_21_ = -1;
            }
            int i_22_ = buffer.readUnsignedByte();
            configs = new int[i_22_ + 2];
            int i_24_;
            int i_23_ = i_24_ = 0;
            while (i_23_ <= i_22_) {
                configs[i_24_] = buffer.readUnsignedShort();
                if (configs[i_24_] == 65535) {
                    configs[i_24_] = -1;
                }
                i_23_ = ++i_24_;
            }
            configs[i_22_ + 1] = i_21_;
        } else if (opcode == 107) {
            isInteractable = false;
        } else if (opcode == 109) {
            rotationFlag = false;
        } else if (opcode == 111) {
            hasShadow = false;
        } else if (opcode == 113) {
            innerShadowColor = (short) buffer.readUnsignedShort();
            outerShadowColor = (short) buffer.readUnsignedShort();
        } else if (opcode == 114) {
            innerShadowBrightness = buffer.readByte();
            outerShadowBrightness = buffer.readByte();
        } else if (opcode == 115) {
            an_short_490 = (short) (buffer.readUnsignedByte() * 4);
            an_short_531 = (short) (buffer.readUnsignedByte() * 4);
        } else if (opcode == 119) {
            walkMask = buffer.readByte();
        } else if (opcode == 120) {
            an_int_524 = buffer.readUnsignedShort();
            an_int_509 = buffer.readUnsignedShort();
            an_int_506 = buffer.readUnsignedShort();
            an_int_494 = buffer.readUnsignedByte();
        } else if (opcode == 121) {
            an_an_2Dims_int_array502_502 = new int[models.length][];
            int i_25_ = buffer.readUnsignedByte();
            int i_27_;
            int i_26_ = i_27_ = 0;
            while (i_26_ < i_25_) {
                int i_28_ = buffer.readUnsignedByte();
                int[] is;
                (is = an_an_2Dims_int_array502_502[i_28_] = new int[3])[0] = buffer
                        .readByte();
                is[1] = buffer.readByte();
                is[2] = buffer.readByte();
                i_26_ = ++i_27_;
            }
        } else if (opcode == 122) {
            if (GUI.revision >= 667) {
                an_int_508 = buffer.readBigSmart();
            } else {
                an_int_508 = buffer.readUnsignedShort();
            }
        } else if (opcode == 123) {
            an_int_498 = buffer.readUnsignedShort();
        } else if (opcode == 125) {
            respawnDirection = buffer.readByte();
        } else if (opcode == 126) {
            an_int_503 = buffer.readUnsignedShort();
        } else if (opcode == 127) {
            renderEmote = buffer.readUnsignedShort();
            RenderAnimation class_a = RenderAnimation.get(GUI.cache, renderEmote,
                    true);
            standingAnimation = class_a.anInt_383;
            walkingAnimation = class_a.anInt_381;
        } else if (opcode == 128) {
            buffer.readUnsignedByte();
        } else if (opcode == 134) {
            if ((buffer.readUnsignedShort()) == 65535) {
            }
            if ((buffer.readUnsignedShort()) == 65535) {
            }
            if ((buffer.readUnsignedShort()) == 65535) {
            }
            if ((buffer.readUnsignedShort()) == 65535) {
            }
            buffer.readUnsignedByte();
        } else if (opcode == 135) {
            buffer.readUnsignedByte();
            buffer.readUnsignedShort();
        } else if (opcode == 136) {
            buffer.readUnsignedByte();
            buffer.readUnsignedShort();
        } else if (opcode == 137) {
            if (GUI.revision >= 667) {
                buffer.readBigSmart();
            } else {
                buffer.readUnsignedShort();
            }
        } else if (opcode == 138) {
            if (GUI.revision >= 667) {
                buffer.readBigSmart();
            } else {
                buffer.readUnsignedShort();
            }
        } else if (opcode == 139) {
            buffer.readUnsignedShort();
        } else if (opcode == 140) {
            buffer.readUnsignedByte();
        } else if (opcode == 141) {
        } else if (opcode == 142) {
            buffer.readUnsignedShort();
        } else if (opcode == 143) {
        } else if (opcode >= 150 && opcode < 155) {
            actions[opcode - 150] = buffer.readString();
        } else if (opcode == 155) {
            buffer.readByte();
            buffer.readByte();
            buffer.readByte();
            buffer.readByte();
        } else if (opcode != 158 && opcode != 159) {
            if (opcode == 160) {
                int i_45_;
                int[] is = new int[i_45_ = buffer.readUnsignedByte()];
                int i_46_ = 0;
                int i_47_ = i_45_;
                while (i_47_ > i_46_) {
                    is[i_46_] = buffer.readUnsignedShort();
                    i_46_++;
                    i_47_ = i_45_;
                }
            } else if (opcode == 161) {
            } else if (opcode == 162) {
            } else if (opcode == 163) {
                buffer.readUnsignedByte();
            } else if (opcode == 164) {
                buffer.readUnsignedShort();
                buffer.readUnsignedShort();
            } else if (opcode == 165) {
                buffer.readUnsignedByte();
            } else if (opcode == 168) {
                buffer.readUnsignedByte();
            } else if (opcode == 249) {
                int i_53_ = buffer.readUnsignedByte();
                int i_55_;
                int i_54_ = i_55_ = 0;
                while (i_54_ < i_53_) {
                    boolean bool = buffer.readUnsignedByte() == 1;
                    buffer.read24BitInt();
                    if (!bool) {
                        buffer.readInt();
                    } else {
                        buffer.readString();
                    }
                    i_54_ = ++i_55_;
                }
            } else {
                System.out.println("UNRECOGNIZED NPCDEF OPCODE: " + opcode);
            }
        }
    }

    private void void_method30(CacheLibrary class_n) {
        byte[] is;
        if ((is = class_n.data(18, method178(an_int_489),
                method152(an_int_489))) == null) {
            System.out.println("FAILED LOADING NPCDEF " + an_int_489);
        } else {
            readValues(new InputBuffer(is));
            aBoolean527 = true;
        }
    }

    private void void_method65() {
        innerShadowBrightness = (byte) -96;
        size = 1;
        widthScale = 128;
        an_int_524 = -1;
        name = null;
        innerShadowColor = (short) 0;
        respawnDirection = (byte) 7;
        an_int_509 = -1;
        an_int_508 = -1;
        an_short_490 = (short) 0;
        actions = new String[5];
        an_int_503 = -1;
        rotateLeftAnimation = -1;
        walkingAnimation = -1;
        headIconSprite = -1;
        varbitId = -1;
        rotate180Animation = -1;
        hasShadow = true;
        outerShadowColor = (short) 0;
        rotationSpeed = 32;
        outerShadowBrightness = (byte) -16;
        an_short_531 = (short) 0;
        isInteractable = true;
        rotateRightAnimation = -1;
        ambient = 0;
        varpIndex = -1;
        rotationFlag = true;
        hasRenderPriority = false;
        standingAnimation = -1;
        renderEmote = -1;
        idleRotateLeftAnimation = -1;
        an_int_506 = -1;
        an_int_494 = 0;
        contrast = 0;
        heightScale = 128;
        isMinimapVisible = true;
        walkMask = (byte) 0;
        an_int_498 = -1;
    }

}