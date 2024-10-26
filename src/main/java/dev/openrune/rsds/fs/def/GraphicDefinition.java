package dev.openrune.rsds.fs.def;

import java.util.HashMap;

import com.displee.cache.CacheLibrary;
import com.displee.io.impl.InputBuffer;
import com.displee.io.impl.OutputBuffer;
import dev.openrune.rsds.GUI;
import dev.openrune.rsds.client.Model;
import dev.openrune.rsds.ui.ModelViewerFrame;

public class GraphicDefinition {

    @SuppressWarnings("rawtypes")
    public static HashMap graphicDefinitions = new HashMap();

    public static int getChild(int i) {
        return i & 0xff;
    }

    public static int getParent(int i) {
        return i >>> 8;
    }

    public static GraphicDefinition getDefinition(CacheLibrary cache, int id) {
        return getDefinition(cache, id, true);
    }

    @SuppressWarnings("unchecked")
    public static GraphicDefinition getDefinition(CacheLibrary cache, int id,
                                                  boolean bool) {
        if (graphicDefinitions.containsKey(Integer.valueOf(id))) {
            return (GraphicDefinition) graphicDefinitions.get(Integer
                    .valueOf(id));
        }
        GraphicDefinition definition = new GraphicDefinition(cache, id, bool);
        graphicDefinitions.put(Integer.valueOf(id), definition);
        return definition;
    }

    public short[] textureToFind;
    public short[] recolorToFind;
    public short[] textureToReplace;
    public short[] recolorToReplace;
    private boolean initialize;
    public int ambient;
    public int animationId;
    public int resizeX;
    public int contrast;
    public int file;
    public int modelId;
    public int rotation;
    public int resizeY = 128;
    public AnimationDefinition animationDefinition;

    public GraphicDefinition(CacheLibrary cache, int i) {
        this(cache, i, true);
    }

    public GraphicDefinition(CacheLibrary cache, int file,
                             boolean loadingRequired) {
        this.file = file;
        setDefaultValues();
        if (loadingRequired) {
            loadGraphicDefinitions(cache);
        }
    }

    public boolean initialized() {
        return initialize;
    }

    public Model getModel() {
        if (GUI.modelViewerFrame != null) {
            /* empty */
        }
        Model model;
        if ((model = ModelViewerFrame.getModelFromCache(modelId)) == null) {
            return null;
        }
        if (recolorToFind != null) {
            int color;
            int i = color = 0;
            while (i < recolorToFind.length) {
                if (recolorToFind[0] != 0) {
                    model.recolor(recolorToFind[color],
                            recolorToReplace[color]);
                }
                i = ++color;
            }
        }
        return model;
    }

    private void readValues(InputBuffer buffer) {
        int opcode;
        while ((opcode = buffer.readUnsignedByte()) != 0) {
            readValue(buffer, opcode);
        }
    }

    public void writeValues(OutputBuffer buffer) {
        if (modelId != 0) {
            buffer.writeByte(1);
            if (GUI.revision > 700) {
                buffer.writeInt(modelId);
            } else {
                buffer.writeShort(modelId);
            }
        }
        if (animationId != -1) {
            buffer.writeByte(2);
            if (GUI.revision > 700) {
                buffer.writeInt(animationId);
            } else {
                buffer.writeShort(animationId);
            }
        }
        if (resizeX != 128) {
            buffer.writeByte(4);
            buffer.writeShort(resizeX);
        }
        if (resizeY != 128) {
            buffer.writeByte(5);
            buffer.writeShort(resizeY);
        }
        if (rotation != 0) {
            buffer.writeByte(6);
            buffer.writeShort(rotation);
        }
        if (ambient != 0) {
            buffer.writeByte(7);
            buffer.writeByte(ambient);
        }
        if (contrast != 0) {
            buffer.writeByte(7);
            buffer.writeByte(contrast);
        }
        if (recolorToFind != null) {
            buffer.writeByte(40);
            buffer.writeByte(recolorToFind.length);
            int i_13_;
            int i = i_13_ = 0;
            while (i < recolorToFind.length) {
                buffer.writeShort(recolorToFind[i_13_]);
                buffer.writeShort(recolorToReplace[i_13_]);
                i = ++i_13_;
            }
        }
        buffer.writeByte(0);
    }

    private void readValue(InputBuffer buffer, int opcode) {
        if (opcode == 1) {
            if (GUI.revision > 700) {
                modelId = buffer.readBigSmart();
            } else {
                modelId = buffer.readUnsignedShort();
            }
        } else if (opcode == 2) {
            if (GUI.revision > 700) {
                animationId = buffer.readBigSmart();
            } else {
                animationId = buffer.readUnsignedShort();
            }
            try {
                animationDefinition = AnimationDefinition.getDefinition(GUI.cache, animationId);
            } catch (Exception exception) {
            }
        } else if (opcode == 4) {
            resizeX = buffer.readUnsignedShort();
        } else if (opcode == 5) {
            resizeY = buffer.readUnsignedShort();
        } else if (opcode == 6) {
            rotation = buffer.readUnsignedShort();
        } else if (opcode == 7) {
            ambient = buffer.readUnsignedByte();
        } else if (opcode == 8) {
            contrast = buffer.readUnsignedByte();
        } else if (opcode == 9) {
            return;
        } else if (opcode == 10) {
            return;
        } else if (opcode == 11) {
            return;
        } else if (opcode == 12) {
            return;
        } else if (opcode == 13) {
            return;
        } else if (opcode == 14) {
            return;
        } else if (opcode == 15) {
            buffer.readUnsignedShort();
        } else if (opcode == 16) {
            buffer.readInt();
        } else if (opcode == 40) {
            int i_6_ = buffer.readUnsignedByte();
            recolorToFind = new short[i_6_];
            recolorToReplace = new short[i_6_];
            int i_8_;
            int i_7_ = i_8_ = 0;
            while (i_7_ < i_6_) {
                recolorToFind[i_8_] = (short) buffer.readUnsignedShort();
                recolorToReplace[i_8_] = (short) buffer.readUnsignedShort();
                i_7_ = ++i_8_;
            }
        } else if (opcode == 41) {
            int i_9_ = buffer.readUnsignedByte();
            textureToReplace = new short[i_9_];
            textureToFind = new short[i_9_];
            int i_10_ = 0;
            int i_11_ = i_9_;
            while (i_11_ > i_10_) {
                textureToFind[i_10_] = (short) buffer.readUnsignedShort();
                textureToReplace[i_10_] = (short) buffer.readUnsignedShort();
                i_10_++;
                i_11_ = i_9_;
            }
        } else if (opcode == 44) {
            buffer.readUnsignedShort();
        } else if (opcode == 45) {
            buffer.readUnsignedShort();
        } else if (opcode == 46) {
            //TODO skip
        } else {
            System.out.println("Unregistered Opcode: " + opcode);
        }

    }

    private void loadGraphicDefinitions(CacheLibrary cache) {
        byte[] buffer;
        if ((buffer = cache.data(21, getParent(file), getChild(file))) == null) {
            System.out.println("FAILED LOADING GXFDEF " + file);
        } else {
            readValues(new InputBuffer(buffer));
            initialize = true;
        }
    }

    private void setDefaultValues() {
        resizeX = 128;
        animationId = -1;
        rotation = 0;
        contrast = 0;
        ambient = 0;
    }

}