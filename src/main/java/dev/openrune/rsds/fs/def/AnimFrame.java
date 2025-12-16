package dev.openrune.rsds.fs.def;

import com.displee.io.impl.InputBuffer;
import com.displee.io.impl.OutputBuffer;
import dev.openrune.rsds.GUI;

public class AnimFrame {

    public static short[] tempPrevOriginIndices = new short[500];
    private static short[] indexFrameIds = new short[500];

    private static short[] xDeltas = new short[500];
    private static short[] yDeltas = new short[500];
    private static short[] zDeltas = new short[500];

    public short[] aShortArray_540;
    public short[] aShortArray_546;
    public short[] aShortArray_547;
    public short[] aShortArray_549;
    public short[] aShortArray_551;
    public boolean hasAlphaTransform;
    public int anInt_541 = -1;

    public AnimBase framemap = null;

    public static int getRevision() {
        return GUI.revision;
    }

    public AnimFrame(byte[] data, AnimBase class_y, int i, boolean encode,
                     OutputBuffer buffer) {
        hasAlphaTransform = false;
        framemap = class_y;
        InputBuffer buffer_2 = new InputBuffer(data);
        InputBuffer indicesBuffer = new InputBuffer(data);
        if (getRevision() >= 605) {
            buffer_2.readUnsignedByte();
            buffer_2.setOffset(buffer_2.getOffset() + 2);
        } else {
            buffer_2.setOffset(2);
        }
        int i_2_ = buffer_2.readUnsignedByte();
        if (encode) {
            buffer.writeByte(i_2_);
        }
        int len = 0;
        int prevOriginIndex = -1;
        int prevUsedOriginIndex = -1;
        indicesBuffer.setOffset(buffer_2.getOffset() + i_2_);
        int i_7_;
        int i_6_ = i_7_ = 0;
        while (i_6_ < i_2_) {
            int type;
            if ((type = framemap.types[i_7_]) == 0) {
                prevOriginIndex = i_7_;
            }
            int flag = buffer_2.readUnsignedByte();
            if (encode) {
                buffer.writeByte(flag);
            }
            if (flag > 0) {
                if (type == 0) {
                    prevUsedOriginIndex = i_7_;
                }
                indexFrameIds[len] = (short) i_7_;
                short defaultValue = 0;
                if (type == 3 || type == 10) {
                    defaultValue = (short) 128;
                }
                if ((flag & 0x1) != 0) {
                    xDeltas[len] = (short) indicesBuffer.readSmart();
                    if (getRevision() >= 605) {
                        if (type == 1) {
                            xDeltas[len] = (short) (xDeltas[len] / 4);
                        } else if (type == 2 || type == 9) {
                            xDeltas[len] = (short) (xDeltas[len] / 16);
                        }
                    }
                    if (encode) {
                        buffer.writeShort(xDeltas[len]);
                    }
                } else {
                    xDeltas[len] = defaultValue;
                }
                if ((flag & 0x2) != 0) {
                    yDeltas[len] = (short) indicesBuffer.readSmart();
                    if (getRevision() >= 605) {
                        if (type == 1) {
                            yDeltas[len] = (short) (yDeltas[len] / 4);
                        } else if (type == 2 || type == 9) {
                            yDeltas[len] = (short) (yDeltas[len] / 16);
                        }
                    }
                    if (encode) {
                        buffer.writeShort(yDeltas[len]);
                    }
                } else {
                    yDeltas[len] = defaultValue;
                }
                if ((flag & 0x4) != 0) {
                    zDeltas[len] = (short) indicesBuffer.readSmart();
                    if (getRevision() >= 605) {
                        if (type == 1) {
                            zDeltas[len] = (short) (zDeltas[len] / 4);
                        } else if (type == 2 || type == 9) {
                            zDeltas[len] = (short) (zDeltas[len] / 16);
                        }
                    }
                    if (encode) {
                        buffer.writeShort(zDeltas[len]);
                    }
                } else {
                    zDeltas[len] = defaultValue;
                }
                if (type == 2 || type == 9) {
                    //lower bits are there
                    xDeltas[len] = (short) (((xDeltas[len] & 0xff) << 3) + (xDeltas[len] >> 8 & 0x7));
                    yDeltas[len] = (short) (((yDeltas[len] & 0xff) << 3) + (yDeltas[len] >> 8 & 0x7));
                    zDeltas[len] = (short) (((zDeltas[len] & 0xff) << 3) + (zDeltas[len] >> 8 & 0x7));
                    xDeltas[len] <<= 3;//we then scale up to the full 16,376 rotations.
                    yDeltas[len] <<= 3;
                    zDeltas[len] <<= 3;
                }
                tempPrevOriginIndices[len] = (short) -1;
                if (type == 1 || type == 2 || type == 3) {
                    if (prevOriginIndex > prevUsedOriginIndex) {
                        tempPrevOriginIndices[len] = (short) prevOriginIndex;
                        prevUsedOriginIndex = prevOriginIndex;
                    }
                } else if (type == 5) {
                    hasAlphaTransform = true;
                }
                len++;
            }
            i_6_ = ++i_7_;
        }
        if (indicesBuffer.getOffset() != data.length) {
            throw new RuntimeException();
        }
    }
}
