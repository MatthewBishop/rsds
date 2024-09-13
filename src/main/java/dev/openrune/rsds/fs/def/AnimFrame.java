package dev.openrune.rsds.fs.def;

import com.displee.io.impl.InputBuffer;
import com.displee.io.impl.OutputBuffer;
import dev.openrune.rsds.GUI;

public class AnimFrame {

    public static short[] tempPrevOriginIndices = new short[500];
    private static short[] indexFrameIds = new short[500];

    private static short[] scratchTranslatorX = new short[500];
    private static short[] scratchTranslatorY = new short[500];
    private static short[] scratchTranslatorZ = new short[500];

    public short[] aShortArray_540;
    public short[] aShortArray_546;
    public short[] aShortArray_547;
    public short[] aShortArray_549;
    public short[] aShortArray_551;
    public boolean showing;
    public int anInt_541 = -1;

    public AnimBase framemap = null;

    public AnimFrame(byte[] is, AnimBase class_y, int i, boolean bool,
                     OutputBuffer buffer) {
        showing = false;
        framemap = class_y;
        InputBuffer buffer_2 = new InputBuffer(is);
        InputBuffer bffer_3 = new InputBuffer(is);
        if (GUI.revision >= 605) {
            buffer_2.readUnsignedByte();
            buffer_2.setOffset(buffer_2.getOffset() + 2);
        } else {
            buffer_2.setOffset(2);
        }
        int i_2_ = buffer_2.readUnsignedByte();
        if (bool) {
            buffer.writeByte(i_2_);
        }
        int len = 0;
        int prevOriginIndex = -1;
        int prevUsedOriginIndex = -1;
        bffer_3.setOffset(buffer_2.getOffset() + i_2_);
        int i_7_;
        int i_6_ = i_7_ = 0;
        while (i_6_ < i_2_) {
            int i_8_;
            if ((i_8_ = framemap.types[i_7_]) == 0) {
                prevOriginIndex = i_7_;
            }
            int i_9_ = buffer_2.readUnsignedByte();
            if (bool) {
                buffer.writeByte(i_9_);
            }
            if (i_9_ > 0) {
                if (i_8_ == 0) {
                    prevUsedOriginIndex = i_7_;
                }
                indexFrameIds[len] = (short) i_7_;
                short i_10_ = 0;
                if (i_8_ == 3 || i_8_ == 10) {
                    i_10_ = (short) 128;
                }
                if ((i_9_ & 0x1) != 0) {
                    scratchTranslatorX[len] = (short) bffer_3.readSmart();
                    if (GUI.revision >= 605) {
                        if (i_8_ == 1) {
                            scratchTranslatorX[len] = (short) (scratchTranslatorX[len] / 4);
                        } else if (i_8_ == 2 || i_8_ == 9) {
                            scratchTranslatorX[len] = (short) (scratchTranslatorX[len] / 16);
                        }
                    }
                    if (bool) {
                        buffer.writeShort(scratchTranslatorX[len]);
                    }
                } else {
                    scratchTranslatorX[len] = i_10_;
                }
                if ((i_9_ & 0x2) != 0) {
                    scratchTranslatorY[len] = (short) bffer_3.readSmart();
                    if (GUI.revision >= 605) {
                        if (i_8_ == 1) {
                            scratchTranslatorY[len] = (short) (scratchTranslatorY[len] / 4);
                        } else if (i_8_ == 2 || i_8_ == 9) {
                            scratchTranslatorY[len] = (short) (scratchTranslatorY[len] / 16);
                        }
                    }
                    if (bool) {
                        buffer.writeShort(scratchTranslatorY[len]);
                    }
                } else {
                    scratchTranslatorY[len] = i_10_;
                }
                if ((i_9_ & 0x4) != 0) {
                    scratchTranslatorZ[len] = (short) bffer_3.readSmart();
                    if (GUI.revision >= 605) {
                        if (i_8_ == 1) {
                            scratchTranslatorZ[len] = (short) (scratchTranslatorZ[len] / 4);
                        } else if (i_8_ == 2 || i_8_ == 9) {
                            scratchTranslatorZ[len] = (short) (scratchTranslatorZ[len] / 16);
                        }
                    }
                    if (bool) {
                        buffer.writeShort(scratchTranslatorZ[len]);
                    }
                } else {
                    scratchTranslatorZ[len] = i_10_;
                }
                if (i_8_ == 2 || i_8_ == 9) {
                    scratchTranslatorX[len] = (short) (((scratchTranslatorX[len] & 0xff) << 3) + (scratchTranslatorX[len] >> 8 & 0x7));
                    scratchTranslatorY[len] = (short) (((scratchTranslatorY[len] & 0xff) << 3) + (scratchTranslatorY[len] >> 8 & 0x7));
                    scratchTranslatorZ[len] = (short) (((scratchTranslatorZ[len] & 0xff) << 3) + (scratchTranslatorZ[len] >> 8 & 0x7));
                    scratchTranslatorX[len] <<= 3;
                    scratchTranslatorY[len] <<= 3;
                    scratchTranslatorZ[len] <<= 3;
                }
                tempPrevOriginIndices[len] = (short) -1;
                if (i_8_ == 1 || i_8_ == 2 || i_8_ == 3) {
                    if (prevOriginIndex > prevUsedOriginIndex) {
                        tempPrevOriginIndices[len] = (short) prevOriginIndex;
                        prevUsedOriginIndex = prevOriginIndex;
                    }
                } else if (i_8_ == 5) {
                    showing = true;
                }
                len++;
            }
            i_6_ = ++i_7_;
        }
        if (bffer_3.getOffset() != is.length) {
            throw new RuntimeException();
        }
    }
}
