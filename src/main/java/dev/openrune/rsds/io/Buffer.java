package dev.openrune.rsds.io;

public class Buffer {

    public int offset;
    public byte[] payload;

    public Buffer(byte[] data) {
        offset = 0;
        payload = data;
    }

    public final byte readByte() {
        return payload[offset++];
    }

    public int readInt() {
        offset += 4;
        return ((payload[offset - 4] & 0xff) << 24)
                - (-(payload[offset - 3] << 16 & 0xff0000) - (((payload[offset - 2] & 0xff) << 8) + (payload[offset - 1] & 0xff)));
    }


    public final int readShort() {
        offset += 2;
        int i;
        if ((i = ((payload[offset - 2] & 0xff) << 8)
                + (payload[offset - 1] & 0xff)) > 32767) {
            i -= 65536;
        }
        return i;
    }

    public int read24BitInt() {
        offset += 3;
        return ((payload[offset - 3] & 0xff) << 16)
                + ((payload[offset - 2] & 0xff) << 8)
                + (payload[offset - 1] & 0xff);
    }

    public int readSmart() {
        if ((payload[offset] & 0xff) < 128) {
            return readUnsignedByte() - 64;
        }
        return readUnsignedShort() - 49152;
    }

    public final int readUnsignedShort() {
        offset += 2;
        return (payload[offset - 2] << 8 & 0xff00)
                + (payload[offset - 1] & 0xff);
    }

    public final int readUnsignedByte() {
        return payload[offset++] & 0xff;
    }

    public final void writeByte(int i) {
        payload[offset++] = (byte) i;
    }

    public final void writeShort(int i) {
        payload[offset++] = (byte) (i >> 8);
        payload[offset++] = (byte) i;
    }

}