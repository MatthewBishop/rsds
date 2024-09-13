package dev.openrune.rsds.fs.def;

import java.util.HashMap;

import com.displee.cache.CacheLibrary;
import dev.openrune.rsds.io.Buffer;
import dev.openrune.rsds.GUI;
import dev.openrune.rsds.client.Model;
import dev.openrune.rsds.ui.ModelViewerFrame;

public class IdentityKit {

    @SuppressWarnings("rawtypes")
    public static HashMap caches = new HashMap();

    @SuppressWarnings("unchecked")
    public static IdentityKit get(CacheLibrary cache, int id, boolean bool) {
        if (caches.containsKey(Integer.valueOf(id))) {
            return (IdentityKit) caches.get(Integer.valueOf(id));
        }
        IdentityKit class_i = new IdentityKit(cache, id, bool);
        caches.put(Integer.valueOf(id), class_i);
        return class_i;
    }

    public static IdentityKit get(CacheLibrary cache, int file) {
        return get(cache, file, true);
    }

    public int[] chatheadModels;
    public int[] models;
    public short[] retextureToReplace;
    public short[] recolorToFind;
    public short[] recolorToReplace;
    public short[] retextureToFind;
    private boolean loaded;
    public boolean nonSelectable = false;
    public int file;
    public int bodyPartId;

    public IdentityKit(CacheLibrary cache, int file) {
        this(cache, file, true);
    }

    public IdentityKit(CacheLibrary cache, int file, boolean loadingRequired) {
        this.file = file;
        method3();
        if (loadingRequired) {
            load(cache);
        }
    }

    public boolean loaded() {
        return loaded;
    }

    public Model method190() {
        if (models == null) {
            return null;
        }
        Model[] models = new Model[this.models.length];
        int modelId;
        int i = modelId = 0;
        while (i < this.models.length) {
            Model[] models_2 = models;
            if (GUI.modelViewerFrame != null) {
                /* empty */
            }
            models_2[modelId] = ModelViewerFrame
                    .getModelFromCache(this.models[modelId]);
            i = ++modelId;
        }
        Model model;
        if (models.length == 1) {
            model = models[0];
        } else {
            model = new Model(models.length, models);
        }
        return model;
    }

    private void readValues(Buffer buffer) {
        int opcode;
        while ((opcode = buffer.readUnsignedByte()) != 0) {
            readValue(buffer, opcode);
        }
    }

    public void writeValues(Buffer buffer) {
        if (bodyPartId != -1) {
            buffer.writeByte(1);
            buffer.writeByte(bodyPartId);
        }
        if (models != null) {
            buffer.writeByte(2);
            buffer.writeByte(models.length);
            int i_9_;
            int i = i_9_ = 0;
            while (i < models.length) {
                if (GUI.revision > 696) {
                    buffer.writeInt(models[i_9_]);
                } else {
                    buffer.writeShort(models[i_9_]);
                }
                i = ++i_9_;
            }
        }
        if (nonSelectable) {
            buffer.writeByte(3);
        }
        if (chatheadModels != null) {
            int i_10_;
            int i = i_10_ = 0;
            while (i < chatheadModels.length) {
                if (chatheadModels[i_10_] != -1) {
                    buffer.writeByte(i_10_ + 60);
                    if (GUI.revision > 696) {
                        buffer.writeInt(chatheadModels[i_10_]);
                    } else {
                        buffer.writeShort(chatheadModels[i_10_]);
                    }
                }
                i = ++i_10_;
            }
        }
        buffer.writeByte(0);
    }

    private void readValue(Buffer buffer, int opcode) {
        if (opcode == 1) {
            bodyPartId = buffer.readUByte2();
        } else if (opcode == 2) {
            int i_0_ = buffer.readUByte2();
            models = new int[i_0_];
            int i_2_;
            int i_1_ = i_2_ = 0;
            while (i_1_ < i_0_) {
                if (GUI.revision >= 696) {
                    models[i_2_] = buffer.method229();
                } else {
                    models[i_2_] = buffer.readUnsignedShort();
                }
                i_1_ = ++i_2_;
            }
        } else if (opcode == 3) {
            nonSelectable = true;
        } else if (opcode == 40) {
            int i_3_ = buffer.readUByte2();
            recolorToFind = new short[i_3_];
            recolorToReplace = new short[i_3_];
            int i_5_;
            int i_4_ = i_5_ = 0;
            while (i_4_ < i_3_) {
                recolorToFind[i_5_] = (short) buffer.readUnsignedShort();
                recolorToReplace[i_5_] = (short) buffer.readUnsignedShort();
                i_4_ = ++i_5_;
            }
        } else if (opcode == 41) {
            int i_6_ = buffer.readUByte2();
            retextureToFind = new short[i_6_];
            retextureToReplace = new short[i_6_];
            int i_8_;
            int i_7_ = i_8_ = 0;
            while (i_7_ < i_6_) {
                retextureToFind[i_8_] = (short) buffer.readUnsignedShort();
                retextureToReplace[i_8_] = (short) buffer.readUnsignedShort();
                i_7_ = ++i_8_;
            }
        } else if (opcode >= 60 && opcode < 70) {
            if (GUI.revision >= 696) {
                chatheadModels[opcode - 60] = buffer.method229();
            } else {
                chatheadModels[opcode - 60] = buffer.readUnsignedShort();
            }
        } else {
            System.out.println(new StringBuilder()
                    .append("Unrecognized IDKdef opcode: ").append(opcode)
                    .toString());
        }
    }

    private void method3() {
        bodyPartId = -1;
        chatheadModels = new int[]{-1, -1, -1, -1, -1};
    }

    private void load(CacheLibrary cache) {
        byte[] data;
        if ((data = cache.data(2, 3, file)) == null) {
            System.out.println(new StringBuilder()
                    .append("FAILED LOADING IDKDEF ").append(file).toString());
        } else {
            readValues(new Buffer(data));
            loaded = true;
        }
    }

}