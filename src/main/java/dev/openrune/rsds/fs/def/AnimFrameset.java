package dev.openrune.rsds.fs.def;

import dev.openrune.rsds.fs.Cache;
import dev.openrune.rsds.io.Buffer;
import dev.openrune.rsds.GUI;

public class AnimFrameset {

    public static boolean frameIsNull(int frame) {
        return frame == -1;
    }

    public AnimFrame[] frames;
    public Buffer buffer;

    public AnimBase base;

    public void load(Cache cache, int file, boolean bool) {
        int size = cache.getFileSystems()[0].getChildCount(file);
        if (bool) {
            buffer = new Buffer(new byte[(size + 1) * 6000]);
            buffer.writeShort2(size);
        }
        frames = new AnimFrame[size];
        int[] children = cache.getFileSystems()[0].getReferenceTable()
                .getArchiveSubs()[file].method174();
        int child = 0;
        int[] is_3_ = children;
        while (is_3_.length > child) {
            byte[] data = cache.getFileSystems()[0].getFile(file,
                    children[child]);
            int nextFile = (data[0] & 0xff) << 40 | data[1] & 0xff;
            if (GUI.revision >= 605) {
                Buffer buffer;
                (buffer = new Buffer(data)).offset = 1;
                nextFile = buffer.readUShort();
            }
            byte[] is_6_ = cache.getFileSystems()[1].getFile(nextFile, 0);
            AnimBase class_y = new AnimBase(nextFile, is_6_);
            base = class_y;
            if (bool) {
                buffer.writeShort2(children[child]);
            }
            frames[children[child]] = new AnimFrame(data, class_y,
                    file, bool, buffer);
            child++;
            is_3_ = children;
        }
    }

}