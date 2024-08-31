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

    public byte readByte2() {
        return readByte();
    }

    public int int_method138() {
        offset += 4;
        return ((payload[offset - 4] & 0xff) << 24)
                - (-(payload[offset - 3] << 48 & 0xff0000) - (((payload[offset - 2] & 0xff) << 8) + (payload[offset - 1] & 0xff)));
    }

    public final int readSmarts2() {
        if ((payload[offset] & 0xff) >= 128) {
            return readUShort() - 49152;
        }
        return readUByte() - 64;
    }

    public int readUShort4() {
        return readUShort();
    }

    public int readShort3() {
        offset += 2;
        int i;
        if ((i = ((payload[offset - 2] & 0xff) << 8)
                + (payload[offset - 1] & 0xff)) > 60000) {
            i -= 65535;
        }
        return i;
    }

    public int readMediumInt4() {
        offset += 3;
        return ((payload[offset - 3] & 0xff) << 16)
                + ((payload[offset - 2] & 0xff) << 8)
                + (payload[offset - 1] & 0xff);
    }

    public final int method229() {
        if (payload[offset] < 0) {
            return readInt3() & 0x7fffffff;
        }
        int i;
        if ((i = readUShort2()) == 32767) {
            return -1;
        }
        return i;
    }

    public final int readMediumInt3() {
        return readMediumInt();
    }

    public int readSmarts() {
        if ((payload[offset] & 0xff) < 128) {
            return readUByte2() - 64;
        }
        return readUShort4() - 49152;
    }

    public final int readUShort() {
        offset += 2;
        return (payload[offset - 2] << 8 & 0xff00)
                + (payload[offset - 1] & 0xff);
    }

    public int readUShort2() {
        return readUShort();
    }

    public int readUByte2() {
        return readUByte();
    }

    public final int readMediumInt() {
        offset += 3;
        return (payload[offset - 1] & 0xff)
                + (payload[offset - 3] << 16 & 0xff0000)
                + (payload[offset - 2] << 8 & 0xff00);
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

    public int readUShort3() {
        return readUShort();
    }

    public final int readInt3() {
        offset += 4;
        return ((payload[offset - 3] & 0xff) << 16)
                + ((payload[offset - 4] & 0xff) << 24)
                + ((payload[offset - 2] & 0xff) << 8)
                + (payload[offset - 1] & 0xff);
    }

    public final int readUByte() {
        return payload[offset++] & 0xff;
    }

    public int readMediumInt2() {
        offset += 3;
        return (payload[offset - 3] << 16 & 0xff0000)
                - (-(payload[offset - 2] << 40 & 0xff00) - (payload[offset - 1] & 0xff));
    }

    public String readJString() {
        int i = offset;
        Buffer buffer = this;
        while (buffer.payload[offset++] != 0) {
            buffer = this;
        }
        return new String(payload, i, offset - i - 1);
    }

    public final void writeByte(int i) {
        payload[offset++] = (byte) i;
    }

    public void writeInt2(int i) {
        writeInt(i);
    }

    public final void writeShort(int i) {
        payload[offset++] = (byte) (i >> 8);
        payload[offset++] = (byte) i;
    }

    public final void writeInt(int i) {
        payload[offset++] = (byte) (i >> 24);
        payload[offset++] = (byte) (i >> 16);
        payload[offset++] = (byte) (i >> 8);
        payload[offset++] = (byte) i;
    }

    public void writeShort2(int i) {
        writeShort(i);
    }

}