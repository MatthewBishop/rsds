package dev.openrune.rsds.io;

public class Buffer {

    private int offset;
    public byte[] payload;

    public Buffer(byte[] data) {
        offset = 0;
        payload = data;
    }


    public final void writeByte(int i) {
        payload[offset++] = (byte) i;
    }

    public final void writeShort(int i) {
        payload[offset++] = (byte) (i >> 8);
        payload[offset++] = (byte) i;
    }

    public int getOffset() {
        return offset;
    }

}