package dev.openrune.rsds.fs.def;

import dev.openrune.rsds.io.Buffer;
import dev.openrune.rsds.GUI;

public class AnimFrame {

    public static short[] tempX;
    public static short[] tempPrevOriginIndices;
    public static short[] aShortArray_444 = new short[500];
    public static short[] tempY = new short[500];
    public static short[] tempZ;

    static {
        tempX = new short[500];
        tempZ = new short[500];
        tempPrevOriginIndices = new short[500];
    }

    public short[] aShortArray_540;
    public short[] aShortArray_546;
    public short[] aShortArray_547;
    public short[] aShortArray_549;
    public short[] aShortArray_551;
    public boolean transformsAlpha;
    public int anInt_541 = -1;

    public AnimBase base = null;

    public AnimFrame(byte[] is, AnimBase class_y, int i, boolean bool,
                     Buffer buffer) {
        transformsAlpha = false;
        base = class_y;
        Buffer buffer_2 = new Buffer(is);
        Buffer bffer_3 = new Buffer(is);
        if (GUI.revision >= 605) {
            buffer_2.readUByte2();
            buffer_2.offset += 2;
        } else {
            buffer_2.offset = 2;
        }
        int i_2_ = buffer_2.readUByte2();
        if (bool) {
            buffer.writeByte(i_2_);
        }
        int len = 0;
        int prevOriginIndex = -1;
        int prevUsedOriginIndex = -1;
        bffer_3.offset = buffer_2.offset + i_2_;
        int i_7_;
        int i_6_ = i_7_ = 0;
        while (i_6_ < i_2_) {
            int i_8_;
            if ((i_8_ = base.types[i_7_]) == 0) {
                prevOriginIndex = i_7_;
            }
            int i_9_ = buffer_2.readUByte2();
            if (bool) {
                buffer.writeByte(i_9_);
            }
            if (i_9_ > 0) {
                if (i_8_ == 0) {
                    prevUsedOriginIndex = i_7_;
                }
                aShortArray_444[len] = (short) i_7_;
                short i_10_ = 0;
                if (i_8_ == 3 || i_8_ == 10) {
                    i_10_ = (short) 128;
                }
                if ((i_9_ & 0x1) != 0) {
                    tempX[len] = (short) bffer_3.readSmarts2();
                    if (GUI.revision >= 605) {
                        if (i_8_ == 1) {
                            tempX[len] = (short) (tempX[len] / 4);
                        } else if (i_8_ == 2 || i_8_ == 9) {
                            tempX[len] = (short) (tempX[len] / 16);
                        }
                    }
                    if (bool) {
                        buffer.writeShort2(tempX[len]);
                    }
                } else {
                    tempX[len] = i_10_;
                }
                if ((i_9_ & 0x2) != 0) {
                    tempY[len] = (short) bffer_3.readSmarts2();
                    if (GUI.revision >= 605) {
                        if (i_8_ == 1) {
                            tempY[len] = (short) (tempY[len] / 4);
                        } else if (i_8_ == 2 || i_8_ == 9) {
                            tempY[len] = (short) (tempY[len] / 16);
                        }
                    }
                    if (bool) {
                        buffer.writeShort2(tempY[len]);
                    }
                } else {
                    tempY[len] = i_10_;
                }
                if ((i_9_ & 0x4) != 0) {
                    tempZ[len] = (short) bffer_3.readSmarts2();
                    if (GUI.revision >= 605) {
                        if (i_8_ == 1) {
                            tempZ[len] = (short) (tempZ[len] / 4);
                        } else if (i_8_ == 2 || i_8_ == 9) {
                            tempZ[len] = (short) (tempZ[len] / 16);
                        }
                    }
                    if (bool) {
                        buffer.writeShort2(tempZ[len]);
                    }
                } else {
                    tempZ[len] = i_10_;
                }
                if (i_8_ == 2 || i_8_ == 9) {
                    tempX[len] = (short) (((tempX[len] & 0xff) << 3) + (tempX[len] >> 8 & 0x7));
                    tempY[len] = (short) (((tempY[len] & 0xff) << 3) + (tempY[len] >> 8 & 0x7));
                    tempZ[len] = (short) (((tempZ[len] & 0xff) << 3) + (tempZ[len] >> 8 & 0x7));
                    tempX[len] <<= 3;
                    tempY[len] <<= 3;
                    tempZ[len] <<= 3;
                }
                tempPrevOriginIndices[len] = (short) -1;
                if (i_8_ == 1 || i_8_ == 2 || i_8_ == 3) {
                    if (prevOriginIndex > prevUsedOriginIndex) {
                        tempPrevOriginIndices[len] = (short) prevOriginIndex;
                        prevUsedOriginIndex = prevOriginIndex;
                    }
                } else if (i_8_ == 5) {
                    transformsAlpha = true;
                }
                len++;
            }
            i_6_ = ++i_7_;
        }
        if (bffer_3.offset != is.length) {
            throw new RuntimeException();
        }
    }
}
