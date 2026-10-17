package org.yaml.snakeyaml.error;

import java.io.Serializable;
import org.yaml.snakeyaml.scanner.Constant;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class Mark implements Serializable {
    private final int[] buffer;
    private final int column;
    private final int index;
    private final int line;
    private final String name;
    private final int pointer;

    public Mark(String str, int i4, int i5, int i6, char[] cArr, int i7) {
        this(str, i4, i5, i6, toCodePoints(cArr), i7);
    }

    public Mark(String str, int i4, int i5, int i6, int[] iArr, int i7) {
        this.name = str;
        this.index = i4;
        this.line = i5;
        this.column = i6;
        this.buffer = iArr;
        this.pointer = i7;
    }

    private boolean isLineBreak(int i4) {
        return Constant.NULL_OR_LINEBR.has(i4);
    }

    private static int[] toCodePoints(char[] cArr) {
        int i4 = 0;
        int[] iArr = new int[Character.codePointCount(cArr, 0, cArr.length)];
        int i5 = 0;
        while (i4 < cArr.length) {
            int codePointAt = Character.codePointAt(cArr, i4);
            iArr[i5] = codePointAt;
            i4 += Character.charCount(codePointAt);
            i5++;
        }
        return iArr;
    }

    public int[] getBuffer() {
        return this.buffer;
    }

    public int getColumn() {
        return this.column;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLine() {
        return this.line;
    }

    public String getName() {
        return this.name;
    }

    public int getPointer() {
        return this.pointer;
    }

    public String get_snippet() {
        return get_snippet(4, 75);
    }

    public String get_snippet(int i4, int i5) {
        String str;
        String str2;
        float f4 = (i5 / 2.0f) - 1.0f;
        int i6 = this.pointer;
        do {
            str = " ... ";
            if (i6 <= 0 || isLineBreak(this.buffer[i6 - 1])) {
                str2 = "";
                break;
            }
            i6--;
        } while (this.pointer - i6 <= f4);
        i6 += 5;
        str2 = " ... ";
        int i7 = this.pointer;
        do {
            int[] iArr = this.buffer;
            if (i7 >= iArr.length || isLineBreak(iArr[i7])) {
                str = "";
                break;
            }
            i7++;
        } while (i7 - this.pointer <= f4);
        i7 -= 5;
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < i4; i8++) {
            sb.append(" ");
        }
        sb.append(str2);
        for (int i9 = i6; i9 < i7; i9++) {
            sb.appendCodePoint(this.buffer[i9]);
        }
        sb.append(str);
        sb.append("\n");
        for (int i10 = 0; i10 < str2.length() + ((this.pointer + i4) - i6); i10++) {
            sb.append(" ");
        }
        sb.append("^");
        return sb.toString();
    }

    public String toString() {
        return " in " + this.name + ", line " + (this.line + 1) + ", column " + (this.column + 1) + ":\n" + get_snippet();
    }
}
