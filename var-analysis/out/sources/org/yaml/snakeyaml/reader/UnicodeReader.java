package org.yaml.snakeyaml.reader;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class UnicodeReader extends Reader {
    private static final int BOM_SIZE = 3;
    PushbackInputStream internalIn;
    InputStreamReader internalIn2 = null;
    private static final Charset UTF8 = StandardCharsets.UTF_8;
    private static final Charset UTF16BE = StandardCharsets.UTF_16BE;
    private static final Charset UTF16LE = StandardCharsets.UTF_16LE;

    public UnicodeReader(InputStream inputStream) {
        this.internalIn = new PushbackInputStream(inputStream, 3);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        init();
        this.internalIn2.close();
    }

    public String getEncoding() {
        return this.internalIn2.getEncoding();
    }

    public void init() {
        Charset charset;
        int i4;
        if (this.internalIn2 != null) {
            return;
        }
        byte[] bArr = new byte[3];
        int read = this.internalIn.read(bArr, 0, 3);
        byte b4 = bArr[0];
        if (b4 == -17 && bArr[1] == -69 && bArr[2] == -65) {
            charset = UTF8;
            i4 = read - 3;
        } else {
            if (b4 == -2 && bArr[1] == -1) {
                charset = UTF16BE;
            } else if (b4 == -1 && bArr[1] == -2) {
                charset = UTF16LE;
            } else {
                charset = UTF8;
                i4 = read;
            }
            i4 = read - 2;
        }
        if (i4 > 0) {
            this.internalIn.unread(bArr, read - i4, i4);
        }
        this.internalIn2 = new InputStreamReader(this.internalIn, charset.newDecoder().onUnmappableCharacter(CodingErrorAction.REPORT));
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i4, int i5) {
        init();
        return this.internalIn2.read(cArr, i4, i5);
    }
}
