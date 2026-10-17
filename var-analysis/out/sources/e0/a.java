package e0;

import android.text.SpannableStringBuilder;
import e0.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final String f2356d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f2357e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f2358f;
    public static final a g;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2359a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2360b;
    public final d c;

    /* renamed from: e0.a$a, reason: collision with other inner class name */
    public static class C0036a {

        /* renamed from: e, reason: collision with root package name */
        public static final byte[] f2361e = new byte[1792];

        /* renamed from: a, reason: collision with root package name */
        public final CharSequence f2362a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2363b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public char f2364d;

        static {
            for (int i4 = 0; i4 < 1792; i4++) {
                f2361e[i4] = Character.getDirectionality(i4);
            }
        }

        public C0036a(CharSequence charSequence) {
            this.f2362a = charSequence;
            this.f2363b = charSequence.length();
        }

        public final byte a() {
            int i4 = this.c - 1;
            CharSequence charSequence = this.f2362a;
            char charAt = charSequence.charAt(i4);
            this.f2364d = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(charSequence, this.c);
                this.c -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.c--;
            char c = this.f2364d;
            return c < 1792 ? f2361e[c] : Character.getDirectionality(c);
        }
    }

    static {
        e.d dVar = e.c;
        f2356d = Character.toString((char) 8206);
        f2357e = Character.toString((char) 8207);
        f2358f = new a(false, 2, dVar);
        g = new a(true, 2, dVar);
    }

    public a(boolean z3, int i4, e.d dVar) {
        this.f2359a = z3;
        this.f2360b = i4;
        this.c = dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006e, code lost:
    
        if (r1 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0071, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x008f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0077, code lost:
    
        if (r0.c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007d, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0081, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0084, code lost:
    
        if (r1 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x008c, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0088, code lost:
    
        if (r1 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(java.lang.CharSequence r9) {
        /*
            e0.a$a r0 = new e0.a$a
            r0.<init>(r9)
            r9 = 0
            r0.c = r9
            r1 = 0
            r2 = 0
            r3 = 0
        Lb:
            int r4 = r0.c
            int r5 = r0.f2363b
            r6 = -1
            r7 = 1
            if (r4 >= r5) goto L6e
            if (r1 != 0) goto L6e
            java.lang.CharSequence r5 = r0.f2362a
            char r4 = r5.charAt(r4)
            r0.f2364d = r4
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L37
            int r4 = r0.c
            int r4 = java.lang.Character.codePointAt(r5, r4)
            int r5 = r0.c
            int r8 = java.lang.Character.charCount(r4)
            int r8 = r8 + r5
            r0.c = r8
            byte r4 = java.lang.Character.getDirectionality(r4)
            goto L4b
        L37:
            int r4 = r0.c
            int r4 = r4 + r7
            r0.c = r4
            char r4 = r0.f2364d
            r5 = 1792(0x700, float:2.511E-42)
            if (r4 >= r5) goto L47
            byte[] r5 = e0.a.C0036a.f2361e
            r4 = r5[r4]
            goto L4b
        L47:
            byte r4 = java.lang.Character.getDirectionality(r4)
        L4b:
            if (r4 == 0) goto L69
            if (r4 == r7) goto L66
            r5 = 2
            if (r4 == r5) goto L66
            r5 = 9
            if (r4 == r5) goto Lb
            switch(r4) {
                case 14: goto L62;
                case 15: goto L62;
                case 16: goto L5e;
                case 17: goto L5e;
                case 18: goto L5a;
                default: goto L59;
            }
        L59:
            goto L6c
        L5a:
            int r3 = r3 + (-1)
            r2 = 0
            goto Lb
        L5e:
            int r3 = r3 + 1
            r2 = 1
            goto Lb
        L62:
            int r3 = r3 + 1
            r2 = -1
            goto Lb
        L66:
            if (r3 != 0) goto L6c
            goto L86
        L69:
            if (r3 != 0) goto L6c
            goto L8a
        L6c:
            r1 = r3
            goto Lb
        L6e:
            if (r1 != 0) goto L71
            goto L8f
        L71:
            if (r2 == 0) goto L75
            r9 = r2
            goto L8f
        L75:
            int r2 = r0.c
            if (r2 <= 0) goto L8f
            byte r2 = r0.a()
            switch(r2) {
                case 14: goto L88;
                case 15: goto L88;
                case 16: goto L84;
                case 17: goto L84;
                case 18: goto L81;
                default: goto L80;
            }
        L80:
            goto L75
        L81:
            int r3 = r3 + 1
            goto L75
        L84:
            if (r1 != r3) goto L8c
        L86:
            r9 = 1
            goto L8f
        L88:
            if (r1 != r3) goto L8c
        L8a:
            r9 = -1
            goto L8f
        L8c:
            int r3 = r3 + (-1)
            goto L75
        L8f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.a.a(java.lang.CharSequence):int");
    }

    public static int b(CharSequence charSequence) {
        C0036a c0036a = new C0036a(charSequence);
        c0036a.c = c0036a.f2363b;
        int i4 = 0;
        int i5 = 0;
        while (c0036a.c > 0) {
            byte a4 = c0036a.a();
            if (a4 != 0) {
                if (a4 == 1 || a4 == 2) {
                    if (i4 == 0) {
                        return 1;
                    }
                    if (i5 == 0) {
                        i5 = i4;
                    }
                } else if (a4 != 9) {
                    switch (a4) {
                        case 14:
                        case 15:
                            if (i5 == i4) {
                                return -1;
                            }
                            i4--;
                            break;
                        case 16:
                        case 17:
                            if (i5 == i4) {
                                return 1;
                            }
                            i4--;
                            break;
                        case 18:
                            i4++;
                            break;
                        default:
                            if (i5 != 0) {
                                break;
                            } else {
                                i5 = i4;
                                break;
                            }
                    }
                } else {
                    continue;
                }
            } else {
                if (i4 == 0) {
                    return -1;
                }
                if (i5 == 0) {
                    i5 = i4;
                }
            }
        }
        return 0;
    }

    public final SpannableStringBuilder c(CharSequence charSequence, d dVar) {
        if (charSequence == null) {
            return null;
        }
        boolean b4 = ((e.c) dVar).b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = (this.f2360b & 2) != 0;
        String str = f2357e;
        String str2 = f2356d;
        boolean z4 = this.f2359a;
        if (z3) {
            boolean b5 = (b4 ? e.f2369b : e.f2368a).b(charSequence, charSequence.length());
            spannableStringBuilder.append((CharSequence) ((z4 || !(b5 || a(charSequence) == 1)) ? (!z4 || (b5 && a(charSequence) != -1)) ? "" : str : str2));
        }
        if (b4 != z4) {
            spannableStringBuilder.append(b4 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean b6 = (b4 ? e.f2369b : e.f2368a).b(charSequence, charSequence.length());
        if (!z4 && (b6 || b(charSequence) == 1)) {
            str = str2;
        } else if (!z4 || (b6 && b(charSequence) != -1)) {
            str = "";
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }
}
