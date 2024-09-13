/* Class_a - Decompiled by JODE
 * Visit http://jode.sourceforge.net/
 */
package dev.openrune.rsds.fs.def;

import com.displee.cache.CacheLibrary;
import com.displee.io.impl.InputBuffer;
import dev.openrune.rsds.io.Buffer;

import java.util.HashMap;

public class RenderAnimation {

    @SuppressWarnings("rawtypes")
    public static HashMap caches = new HashMap();

    public static RenderAnimation get(CacheLibrary cache, int i) {
        return get(cache, i, true);
    }

    @SuppressWarnings("unchecked")
    public static RenderAnimation get(CacheLibrary cache, int id, boolean bool) {
        if (caches.containsKey(Integer.valueOf(id))) {
            return (RenderAnimation) caches.get(Integer.valueOf(id));
        }
        RenderAnimation animation = new RenderAnimation(cache, id, bool);
        caches.put(Integer.valueOf(id), animation);
        return animation;
    }

    public int[][] anIntArrayArray_409;
    public int[] anIntArray_377;
    public int[] anIntArray_387;
    public int[] anIntArray_410;
    public boolean an_boolean_371;
    private boolean loaded;
    public int anInt_368;
    public int anInt_369;
    public int anInt_370;
    public int anInt_372;
    public int anInt_373;
    public int anInt_374;
    public int anInt_375;
    public int anInt_376;
    public int anInt_378;
    public int anInt_379;
    public int anInt_380;
    public int anInt_381;
    public int anInt_382;
    public int anInt_383;
    public int anInt_384;
    public int anInt_385;
    public int anInt_386;
    public int anInt_388;
    public int anInt_389;
    public int anInt_390;
    public int anInt_391;
    public int anInt_393;
    public int anInt_394 = -1;
    public int anInt_396;
    public int anInt_397;
    public int anInt_398;
    public int anInt_399;
    public int anInt_400;
    public int anInt_401;
    public int anInt_402;
    public int anInt_403;
    public int file;
    public int anInt_405;
    public int anInt_406;
    public int anInt_407;
    public int anInt_408;

    public RenderAnimation(CacheLibrary cache, int file) {
        this(cache, file, true);
    }

    public RenderAnimation(CacheLibrary cache, int file,
                           boolean loadingRequired) {
        anInt_369 = -1;
        anInt_407 = 0;
        anIntArray_377 = null;
        this.file = file;
        resetValues();
        if (loadingRequired) {
            load(cache);
        }
    }

    public boolean loaded() {
        return loaded;
    }

    private void readValues(InputBuffer buffer) {
        int opcode;
        while ((opcode = buffer.readUnsignedByte()) != 0) {
            readValue(buffer, opcode);
        }
    }

    private void readValue(InputBuffer buffer, int i) {
        if (i == 54) {
        } else if (i == 1) {
            anInt_383 = buffer.readUnsignedShort();
            anInt_381 = buffer.readUnsignedShort();
            if (anInt_383 == 65535) {
                anInt_383 = -1;
            }
            if (anInt_381 == 65535) {
                anInt_381 = -1;
            }
        } else if (i == 2) {
            anInt_408 = buffer.readUnsignedShort();
        } else if (i == 3) {
            anInt_398 = buffer.readUnsignedShort();
        } else if (i == 4) {
            anInt_399 = buffer.readUnsignedShort();
        } else if (i == 5) {
            anInt_389 = buffer.readUnsignedShort();
        } else if (i == 6) {
            anInt_380 = buffer.readUnsignedShort();
        } else if (i == 7) {
            anInt_390 = buffer.readUnsignedShort();
        } else if (i == 8) {
            anInt_372 = buffer.readUnsignedShort();
        } else if (i == 9) {
            anInt_386 = buffer.readUnsignedShort();
        } else if (i == 26) {
            anInt_405 = (short) (buffer.readUnsignedByte() * 4);
            anInt_374 = (short) (buffer.readUnsignedByte() * 4);
        } else if (i == 27) {
            if (anIntArrayArray_409 == null) {
                anIntArrayArray_409 = new int[12][];
            }
            int i_2_ = buffer.readUnsignedByte();
            anIntArrayArray_409[i_2_] = new int[6];
            int i_4_;
            int i_3_ = i_4_ = 0;
            while (i_3_ < 6) {
                anIntArrayArray_409[i_2_][i_4_] = buffer
                        .readShort();
                i_3_ = ++i_4_;
            }
        } else if (i == 28) {
            anIntArray_410 = new int[12];
            int i_6_;
            int i_5_ = i_6_ = 0;
            while (i_5_ < 12) {
                anIntArray_410[i_6_] = buffer.readUnsignedByte();
                if (anIntArray_410[i_6_] == 255) {
                    anIntArray_410[i_6_] = -1;
                }
                i_5_ = ++i_6_;
            }
        } else if (i == 29) {
            anInt_384 = buffer.readUnsignedByte();
        } else if (i == 30) {
            anInt_401 = buffer.readUnsignedShort();
        } else if (i == 31) {
            anInt_391 = buffer.readUnsignedByte();
        } else if (i == 32) {
            anInt_407 = buffer.readUnsignedShort();
        } else if (i == 33) {
            anInt_373 = buffer.readShort();
        } else if (i == 34) {
            anInt_382 = buffer
                    .readUnsignedByte();
        } else if (i == 35) {
            anInt_406 = buffer
                    .readUnsignedShort();
        } else if (i == 36) {
            anInt_388 = buffer
                    .readShort();
        } else if (i == 37) {
            anInt_394 = buffer
                    .readUnsignedByte();
        } else if (i == 38) {
            anInt_368 = buffer
                    .readUnsignedShort();
        } else if (i == 39) {
            anInt_397 = buffer
                    .readUnsignedShort();
        } else if (i == 40) {
            anInt_376 = buffer
                    .readUnsignedShort();
        } else if (i == 41) {
            anInt_369 = buffer
                    .readUnsignedShort();
        } else if (i == 42) {
            anInt_393 = buffer
                    .readUnsignedShort();
        } else if (i == 43) {
            buffer.readUnsignedShort();
        } else if (i == 44) {
            anInt_400 = buffer
                    .readUnsignedShort();
        } else if (i == 45) {
            anInt_370 = buffer
                    .readUnsignedShort();
        } else if (i == 46) {
            anInt_378 = buffer
                    .readUnsignedShort();
        } else if (i == 47) {
            anInt_385 = buffer
                    .readUnsignedShort();
        } else if (i == 48) {
            anInt_403 = buffer
                    .readUnsignedShort();
        } else if (i == 49) {
            anInt_375 = buffer
                    .readUnsignedShort();
        } else if (i == 50) {
            anInt_396 = buffer
                    .readUnsignedShort();
        } else if (i == 51) {
            anInt_379 = buffer
                    .readUnsignedShort();
        } else if (i == 52) {
            int i_7_ = buffer
                    .readUnsignedByte();
            anIntArray_377 = new int[i_7_];
            anIntArray_387 = new int[i_7_];
            int i_9_;
            int i_8_ = i_9_ = 0;
            while (i_8_ < i_7_) {
                anIntArray_387[i_9_] = buffer
                        .readUnsignedShort();
                int i_10_ = buffer
                        .readUnsignedByte();
                anIntArray_377[i_9_] = i_10_;
                anInt_402 += i_10_;
                i_8_ = ++i_9_;
            }
        } else if (i == 53) {
            an_boolean_371 = false;
        }
    }

    private void resetValues() {
        anInt_386 = -1;
        anInt_397 = -1;
        anInt_390 = -1;
        anInt_368 = -1;
        anInt_388 = 0;
        anInt_405 = 0;
        anInt_376 = -1;
        anInt_373 = 0;
        anInt_383 = -1;
        anIntArray_387 = null;
        anInt_375 = -1;
        anInt_378 = -1;
        anInt_372 = -1;
        anInt_379 = -1;
        anInt_385 = -1;
        anInt_389 = -1;
        anInt_374 = 0;
        anInt_380 = -1;
        anInt_391 = 0;
        anInt_393 = -1;
        anInt_398 = -1;
        anInt_401 = 0;
        anInt_370 = -1;
        anInt_381 = -1;
        anInt_399 = -1;
        an_boolean_371 = true;
        anInt_384 = 0;
        anInt_400 = -1;
        anInt_403 = -1;
        anInt_408 = -1;
        anInt_406 = 0;
        anInt_402 = 0;
        anInt_396 = -1;
        anInt_382 = 0;
    }

    private void load(CacheLibrary cache) {
        byte[] data;
        if ((data = cache.data(2, 32, file)) == null) {
            System.out.println("FAILED LOADING RENDERANIM " + file);
        } else {
            readValues(new InputBuffer(data));
            loaded = true;
        }
    }

}