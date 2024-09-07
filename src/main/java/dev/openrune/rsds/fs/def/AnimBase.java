package dev.openrune.rsds.fs.def;

import dev.openrune.rsds.io.Buffer;
import dev.openrune.rsds.GUI;

public class AnimBase {

    public int[][] frameMaps;
    public boolean[] shadow;
    public int[] types;
    public int[] parts;
    public int id;
    public int transforms;

    public AnimBase(int i, byte[] data) {
        id = i;
        Buffer buffer = new Buffer(data);
        transforms = buffer.readUByte2();
        frameMaps = new int[transforms][];
        shadow = new boolean[transforms];
        types = new int[transforms];
        parts = new int[transforms];
        int i_0_ = 0;
        AnimBase class_y_1_ = this;
        while (class_y_1_.transforms > i_0_) {
            types[i_0_] = buffer.readUByte2();
            if (types[i_0_] == 6) {
                types[i_0_] = 2;
            }
            i_0_++;
            class_y_1_ = this;
        }
        i_0_ = 0;
        AnimBase class_y_2_ = this;
        while (class_y_2_.transforms > i_0_) {
            shadow[i_0_] = buffer.readUByte2() == 1;
            i_0_++;
            class_y_2_ = this;
        }
        if (GUI.revision >= 569) {
            i_0_ = 0;
            AnimBase class_y_3_ = this;
            while (class_y_3_.transforms > i_0_) {
                parts[i_0_] = buffer.readShort();
                i_0_++;
                class_y_3_ = this;
            }
        }
        i_0_ = 0;
        AnimBase class_y_4_ = this;
        while (class_y_4_.transforms > i_0_) {
            frameMaps[i_0_] = new int[buffer.readUByte2()];
            i_0_++;
            class_y_4_ = this;
        }
        i_0_ = 0;
        AnimBase class_y_5_ = this;
        while (class_y_5_.transforms > i_0_) {
            int i_6_ = 0;
            AnimBase class_y_7_ = this;
            while (class_y_7_.frameMaps[i_0_].length > i_6_) {
                frameMaps[i_0_][i_6_] = buffer.readUByte2();
                i_6_++;
                class_y_7_ = this;
            }
            i_0_++;
            class_y_5_ = this;
        }
    }

    public byte[] writeValues() {
        Buffer buffer;
        (buffer = new Buffer(new byte[20000])).writeShort2(transforms);
        int i_8_;
        int i = i_8_ = 0;
        while (i < transforms) {
            buffer.writeShort2(types[i_8_]);
            i = ++i_8_;
        }
        int i_9_ = i_8_ = 0;
        while (i_9_ < transforms) {
            buffer.writeShort2(frameMaps[i_8_].length);
            i_9_ = ++i_8_;
        }
        int i_10_ = i_8_ = 0;
        while (i_10_ < transforms) {
            int i_12_;
            int i_11_ = i_12_ = 0;
            while (i_11_ < frameMaps[i_8_].length) {
                buffer.writeShort2(frameMaps[i_8_][i_12_]);
                i_11_ = ++i_12_;
            }
            i_10_ = ++i_8_;
        }
        byte[] is = new byte[buffer.offset];
        System.arraycopy(buffer.payload, 0, is, 0, buffer.offset);
        return is;
    }

}