package dev.openrune.rsds.fs.def;

import com.displee.cache.CacheLibrary;
import com.displee.io.impl.InputBuffer;
import com.displee.io.impl.OutputBuffer;
import dev.openrune.rsds.GUI;

public class AnimFrameset {

    public static boolean frameIsNull(int frame) {
        return frame == -1;
    }

    public AnimFrame[] frames;
    public OutputBuffer buffer;

    public AnimBase base;

    public void load(CacheLibrary cache, int file, boolean bool) {
        int size = cache.index(0).archive(file).files().length;
        if (bool) {
            buffer = new OutputBuffer((size + 1) * 6000);
            buffer.writeShort(size);
        }
        frames = new AnimFrame[size];
        int[] children = cache.index(0).archive(file).fileIds();
        int child = 0;
        int[] is_3_ = children;
        while (is_3_.length > child) {
            byte[] data = cache.data(0, file,
                    children[child]);
            int nextFile = (data[0] & 0xff) << 8 | data[1] & 0xff;
            if (GUI.revision >= 605) {
                InputBuffer buffer;
                (buffer = new InputBuffer(data)).setOffset(1);
                nextFile = buffer.readUnsignedShort();
            }
            byte[] is_6_ = cache.data(1, nextFile, 0);
            AnimBase class_y = new AnimBase(nextFile, is_6_);
            base = class_y;
            if (bool) {
                buffer.writeShort(children[child]);
            }
            frames[children[child]] = new AnimFrame(data, class_y,
                    file, bool, buffer);
            child++;
            is_3_ = children;
        }
    }

}