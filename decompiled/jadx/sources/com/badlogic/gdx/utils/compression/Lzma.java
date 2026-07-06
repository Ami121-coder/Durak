package com.badlogic.gdx.utils.compression;

import com.badlogic.gdx.utils.compression.lzma.Decoder;
import com.badlogic.gdx.utils.compression.lzma.Encoder;
import com.google.android.play.core.common.Application;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class Lzma {

    /* loaded from: classes.dex */
    static class CommandLine {
        public static final int kBenchmak = 2;
        public static final int kDecode = 1;
        public static final int kEncode = 0;
        public String InFile;
        public String OutFile;
        public int Command = -1;
        public int NumBenchmarkPasses = 10;
        public int DictionarySize = 8388608;
        public boolean DictionarySizeIsDefined = false;
        public int Lc = 3;
        public int Lp = 0;
        public int Pb = 2;
        public int Fb = 128;
        public boolean FbIsDefined = false;
        public boolean Eos = false;
        public int Algorithm = 2;
        public int MatchFinder = 1;

        CommandLine() {
        }
    }

    public static void compress(InputStream inputStream, OutputStream outputStream) {
        CommandLine commandLine = new CommandLine();
        boolean z4 = commandLine.Eos;
        Encoder encoder = new Encoder();
        if (!encoder.SetAlgorithm(commandLine.Algorithm)) {
            throw new RuntimeException(Application.s("ໂ"));
        }
        if (!encoder.SetDictionarySize(commandLine.DictionarySize)) {
            throw new RuntimeException(Application.s("ແ"));
        }
        if (!encoder.SetNumFastBytes(commandLine.Fb)) {
            throw new RuntimeException(Application.s("ເ"));
        }
        if (!encoder.SetMatchFinder(commandLine.MatchFinder)) {
            throw new RuntimeException(Application.s("\u0ebf"));
        }
        if (!encoder.SetLcLpPb(commandLine.Lc, commandLine.Lp, commandLine.Pb)) {
            throw new RuntimeException(Application.s("\u0ebe"));
        }
        encoder.SetEndMarkerMode(z4);
        encoder.WriteCoderProperties(outputStream);
        long j2 = -1;
        if (!z4) {
            long available = inputStream.available();
            if (available != 0) {
                j2 = available;
            }
        }
        for (int i4 = 0; i4 < 8; i4++) {
            outputStream.write(((int) (j2 >>> (i4 * 8))) & 255);
        }
        encoder.Code(inputStream, outputStream, -1L, -1L, null);
    }

    public static void decompress(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[5];
        if (inputStream.read(bArr, 0, 5) != 5) {
            throw new RuntimeException(Application.s("ໆ"));
        }
        Decoder decoder = new Decoder();
        if (!decoder.SetDecoderProperties(bArr)) {
            throw new RuntimeException(Application.s("\u0ec5"));
        }
        long j2 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            int read = inputStream.read();
            if (read < 0) {
                throw new RuntimeException(Application.s("ໃ"));
            }
            j2 |= read << (i4 * 8);
        }
        if (!decoder.Code(inputStream, outputStream, j2)) {
            throw new RuntimeException(Application.s("ໄ"));
        }
    }
}
