package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class UnicodeEscaper implements Escaper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEST_PAD = 32;
    private static final ThreadLocal<char[]> DEST_TL = new ThreadLocal<char[]>() { // from class: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.2
        @Override // java.lang.ThreadLocal
        public char[] initialValue() {
            return new char[1024];
        }
    };

    public static final int codePointAt(CharSequence charSequence, int i4, int i5) {
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        int i6 = i4 + 1;
        char charAt = charSequence.charAt(i4);
        if (charAt < 55296 || charAt > 57343) {
            return charAt;
        }
        if (charAt > 56319) {
            StringBuilder sb = new StringBuilder("Unexpected low surrogate character '");
            sb.append(charAt);
            sb.append("' with value ");
            sb.append((int) charAt);
            sb.append(" at index ");
            sb.append(i6 - 1);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i6 == i5) {
            return -charAt;
        }
        char charAt2 = charSequence.charAt(i6);
        if (Character.isLowSurrogate(charAt2)) {
            return Character.toCodePoint(charAt, charAt2);
        }
        throw new IllegalArgumentException("Expected low surrogate but got char '" + charAt2 + "' with value " + ((int) charAt2) + " at index " + i6);
    }

    private static final char[] growBuffer(char[] cArr, int i4, int i5) {
        char[] cArr2 = new char[i5];
        if (i4 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i4);
        }
        return cArr2;
    }

    @Override // org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper
    public Appendable escape(final Appendable appendable) {
        return new Appendable() { // from class: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.1
            int pendingHighSurrogate = -1;
            final char[] decodedChars = new char[2];

            private void outputChars(char[] cArr, int i4) {
                for (int i5 = 0; i5 < i4; i5++) {
                    appendable.append(cArr[i5]);
                }
            }

            @Override // java.lang.Appendable
            public Appendable append(char c) {
                if (this.pendingHighSurrogate != -1) {
                    if (!Character.isLowSurrogate(c)) {
                        throw new IllegalArgumentException("Expected low surrogate character but got '" + c + "' with value " + ((int) c));
                    }
                    char[] escape = UnicodeEscaper.this.escape(Character.toCodePoint((char) this.pendingHighSurrogate, c));
                    if (escape != null) {
                        outputChars(escape, escape.length);
                    } else {
                        appendable.append((char) this.pendingHighSurrogate);
                        appendable.append(c);
                    }
                    this.pendingHighSurrogate = -1;
                } else if (Character.isHighSurrogate(c)) {
                    this.pendingHighSurrogate = c;
                } else {
                    if (Character.isLowSurrogate(c)) {
                        throw new IllegalArgumentException("Unexpected low surrogate character '" + c + "' with value " + ((int) c));
                    }
                    char[] escape2 = UnicodeEscaper.this.escape(c);
                    if (escape2 != null) {
                        outputChars(escape2, escape2.length);
                    } else {
                        appendable.append(c);
                    }
                }
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence) {
                return append(charSequence, 0, charSequence.length());
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence, int i4, int i5) {
                int i6;
                if (i4 < i5) {
                    if (this.pendingHighSurrogate != -1) {
                        int i7 = i4 + 1;
                        char charAt = charSequence.charAt(i4);
                        if (!Character.isLowSurrogate(charAt)) {
                            throw new IllegalArgumentException("Expected low surrogate character but got " + charAt);
                        }
                        char[] escape = UnicodeEscaper.this.escape(Character.toCodePoint((char) this.pendingHighSurrogate, charAt));
                        if (escape != null) {
                            outputChars(escape, escape.length);
                            i4 = i7;
                        } else {
                            appendable.append((char) this.pendingHighSurrogate);
                        }
                        this.pendingHighSurrogate = -1;
                        i6 = i4;
                        i4 = i7;
                    } else {
                        i6 = i4;
                    }
                    while (true) {
                        int nextEscapeIndex = UnicodeEscaper.this.nextEscapeIndex(charSequence, i4, i5);
                        if (nextEscapeIndex > i6) {
                            appendable.append(charSequence, i6, nextEscapeIndex);
                        }
                        if (nextEscapeIndex == i5) {
                            break;
                        }
                        int codePointAt = UnicodeEscaper.codePointAt(charSequence, nextEscapeIndex, i5);
                        if (codePointAt < 0) {
                            this.pendingHighSurrogate = -codePointAt;
                            break;
                        }
                        char[] escape2 = UnicodeEscaper.this.escape(codePointAt);
                        if (escape2 != null) {
                            outputChars(escape2, escape2.length);
                        } else {
                            outputChars(this.decodedChars, Character.toChars(codePointAt, this.decodedChars, 0));
                        }
                        i6 = (Character.isSupplementaryCodePoint(codePointAt) ? 2 : 1) + nextEscapeIndex;
                        i4 = i6;
                    }
                }
                return this;
            }
        };
    }

    @Override // org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper
    public String escape(String str) {
        int length = str.length();
        int nextEscapeIndex = nextEscapeIndex(str, 0, length);
        return nextEscapeIndex == length ? str : escapeSlow(str, nextEscapeIndex);
    }

    public abstract char[] escape(int i4);

    public final String escapeSlow(String str, int i4) {
        int length = str.length();
        char[] cArr = DEST_TL.get();
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            int codePointAt = codePointAt(str, i4, length);
            if (codePointAt < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] escape = escape(codePointAt);
            if (escape != null) {
                int i7 = i4 - i5;
                int i8 = i6 + i7;
                int length2 = escape.length + i8;
                if (cArr.length < length2) {
                    cArr = growBuffer(cArr, i6, (length - i4) + length2 + DEST_PAD);
                }
                if (i7 > 0) {
                    str.getChars(i5, i4, cArr, i6);
                    i6 = i8;
                }
                if (escape.length > 0) {
                    System.arraycopy(escape, 0, cArr, i6, escape.length);
                    i6 += escape.length;
                }
            }
            i5 = (Character.isSupplementaryCodePoint(codePointAt) ? 2 : 1) + i4;
            i4 = nextEscapeIndex(str, i5, length);
        }
        int i9 = length - i5;
        if (i9 > 0) {
            int i10 = i9 + i6;
            if (cArr.length < i10) {
                cArr = growBuffer(cArr, i6, i10);
            }
            str.getChars(i5, length, cArr, i6);
            i6 = i10;
        }
        return new String(cArr, 0, i6);
    }

    public int nextEscapeIndex(CharSequence charSequence, int i4, int i5) {
        while (i4 < i5) {
            int codePointAt = codePointAt(charSequence, i4, i5);
            if (codePointAt < 0 || escape(codePointAt) != null) {
                break;
            }
            i4 += Character.isSupplementaryCodePoint(codePointAt) ? 2 : 1;
        }
        return i4;
    }
}
