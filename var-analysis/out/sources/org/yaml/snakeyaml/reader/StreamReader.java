package org.yaml.snakeyaml.reader;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.scanner.Constant;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class StreamReader {
    private final char[] buffer;
    private int column;
    private int dataLength;
    private int[] dataWindow;
    private int documentIndex;
    private boolean eof;
    private int index;
    private int line;
    private String name;
    private int pointer;
    private final Reader stream;

    public StreamReader(Reader reader) {
        this.pointer = 0;
        this.index = 0;
        this.documentIndex = 0;
        this.line = 0;
        this.column = 0;
        if (reader == null) {
            throw new NullPointerException("Reader must be provided.");
        }
        this.name = "'reader'";
        this.dataWindow = new int[0];
        this.dataLength = 0;
        this.stream = reader;
        this.eof = false;
        this.buffer = new char[1024];
    }

    public StreamReader(String str) {
        this(new StringReader(str));
        this.name = "'string'";
    }

    private boolean ensureEnoughData() {
        return ensureEnoughData(0);
    }

    private boolean ensureEnoughData(int i4) {
        if (!this.eof && this.pointer + i4 >= this.dataLength) {
            update();
        }
        return this.pointer + i4 < this.dataLength;
    }

    public static boolean isPrintable(int i4) {
        return (i4 >= 32 && i4 <= 126) || i4 == 9 || i4 == 10 || i4 == 13 || i4 == 133 || (i4 >= 160 && i4 <= 55295) || ((i4 >= 57344 && i4 <= 65533) || (i4 >= 65536 && i4 <= 1114111));
    }

    public static boolean isPrintable(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int codePointAt = str.codePointAt(i4);
            if (!isPrintable(codePointAt)) {
                return false;
            }
            i4 += Character.charCount(codePointAt);
        }
        return true;
    }

    private void moveIndices(int i4) {
        this.index += i4;
        this.documentIndex += i4;
    }

    private void update() {
        try {
            Reader reader = this.stream;
            char[] cArr = this.buffer;
            int read = reader.read(cArr, 0, cArr.length - 1);
            if (read <= 0) {
                this.eof = true;
                return;
            }
            int i4 = this.dataLength;
            int i5 = this.pointer;
            int i6 = i4 - i5;
            this.dataWindow = Arrays.copyOfRange(this.dataWindow, i5, i4 + read);
            int i7 = read - 1;
            if (Character.isHighSurrogate(this.buffer[i7])) {
                if (this.stream.read(this.buffer, read, 1) == -1) {
                    throw new ReaderException(this.name, this.index + read, this.buffer[i7], "The last char is HighSurrogate (no LowSurrogate detected).");
                }
                read++;
            }
            int i8 = 0;
            int i9 = 32;
            while (i8 < read) {
                int codePointAt = Character.codePointAt(this.buffer, i8);
                this.dataWindow[i6] = codePointAt;
                if (isPrintable(codePointAt)) {
                    i8 += Character.charCount(codePointAt);
                } else {
                    i8 = read;
                    i9 = codePointAt;
                }
                i6++;
            }
            this.dataLength = i6;
            this.pointer = 0;
            if (i9 != 32) {
                throw new ReaderException(this.name, (this.index + i6) - 1, i9, "special characters are not allowed");
            }
        } catch (IOException e4) {
            throw new YAMLException(e4);
        }
    }

    public void forward() {
        forward(1);
    }

    public void forward(int i4) {
        for (int i5 = 0; i5 < i4 && ensureEnoughData(); i5++) {
            int[] iArr = this.dataWindow;
            int i6 = this.pointer;
            this.pointer = i6 + 1;
            int i7 = iArr[i6];
            moveIndices(1);
            if (Constant.LINEBR.has(i7) || (i7 == 13 && ensureEnoughData() && this.dataWindow[this.pointer] != 10)) {
                this.line++;
                this.column = 0;
            } else if (i7 != 65279) {
                this.column++;
            }
        }
    }

    public int getColumn() {
        return this.column;
    }

    public int getDocumentIndex() {
        return this.documentIndex;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLine() {
        return this.line;
    }

    public Mark getMark() {
        return new Mark(this.name, this.index, this.line, this.column, this.dataWindow, this.pointer);
    }

    public int peek() {
        if (ensureEnoughData()) {
            return this.dataWindow[this.pointer];
        }
        return 0;
    }

    public int peek(int i4) {
        if (ensureEnoughData(i4)) {
            return this.dataWindow[this.pointer + i4];
        }
        return 0;
    }

    public String prefix(int i4) {
        if (i4 == 0) {
            return "";
        }
        if (ensureEnoughData(i4)) {
            return new String(this.dataWindow, this.pointer, i4);
        }
        int[] iArr = this.dataWindow;
        int i5 = this.pointer;
        return new String(iArr, i5, Math.min(i4, this.dataLength - i5));
    }

    public String prefixForward(int i4) {
        String prefix = prefix(i4);
        this.pointer += i4;
        moveIndices(i4);
        this.column += i4;
        return prefix;
    }

    public void resetDocumentIndex() {
        this.documentIndex = 0;
    }
}
