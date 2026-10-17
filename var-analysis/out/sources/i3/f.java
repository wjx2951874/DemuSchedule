package i3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class f extends e {
    /* JADX WARN: Code restructure failed: missing block: B:34:0x002c, code lost:
    
        if (r2 == '+') goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Integer t(java.lang.String r9) {
        /*
            java.lang.String r0 = "<this>"
            c3.b.e(r9, r0)
            int r0 = r9.length()
            if (r0 != 0) goto Lc
            goto L58
        Lc:
            r1 = 0
            char r2 = r9.charAt(r1)
            r3 = 1
            r4 = 48
            if (r2 >= r4) goto L18
            r4 = -1
            goto L1d
        L18:
            if (r2 != r4) goto L1c
            r4 = 0
            goto L1d
        L1c:
            r4 = 1
        L1d:
            if (r4 >= 0) goto L2f
            if (r0 != r3) goto L22
            goto L58
        L22:
            r4 = 45
            if (r2 != r4) goto L2a
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1
            goto L34
        L2a:
            r4 = 43
            if (r2 != r4) goto L58
            goto L30
        L2f:
            r3 = 0
        L30:
            r2 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r4 = 0
        L34:
            r5 = -59652323(0xfffffffffc71c71d, float:-5.0215282E36)
            r6 = -59652323(0xfffffffffc71c71d, float:-5.0215282E36)
        L3a:
            if (r3 >= r0) goto L5e
            char r7 = r9.charAt(r3)
            r8 = 10
            int r7 = java.lang.Character.digit(r7, r8)
            if (r7 >= 0) goto L49
            goto L58
        L49:
            if (r1 >= r6) goto L52
            if (r6 != r5) goto L58
            int r6 = r2 / 10
            if (r1 >= r6) goto L52
            goto L58
        L52:
            int r1 = r1 * 10
            int r8 = r2 + r7
            if (r1 >= r8) goto L5a
        L58:
            r9 = 0
            goto L6a
        L5a:
            int r1 = r1 - r7
            int r3 = r3 + 1
            goto L3a
        L5e:
            if (r4 == 0) goto L65
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            goto L6a
        L65:
            int r9 = -r1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
        L6a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.f.t(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x002a, code lost:
    
        if (r3 == '+') goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Long u(java.lang.String r17) {
        /*
            r0 = r17
            int r1 = r17.length()
            if (r1 != 0) goto L9
            goto L64
        L9:
            r2 = 0
            char r3 = r0.charAt(r2)
            r4 = 1
            r5 = 48
            if (r3 >= r5) goto L15
            r5 = -1
            goto L1a
        L15:
            if (r3 != r5) goto L19
            r5 = 0
            goto L1a
        L19:
            r5 = 1
        L1a:
            if (r5 >= 0) goto L2d
            if (r1 != r4) goto L1f
            goto L64
        L1f:
            r5 = 45
            if (r3 != r5) goto L28
            r2 = -9223372036854775808
            r5 = r2
            r2 = 1
            goto L33
        L28:
            r5 = 43
            if (r3 != r5) goto L64
            goto L2e
        L2d:
            r4 = 0
        L2e:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L33:
            r7 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r9 = 0
            r11 = r7
        L3b:
            if (r4 >= r1) goto L6a
            char r3 = r0.charAt(r4)
            r13 = 10
            int r3 = java.lang.Character.digit(r3, r13)
            if (r3 >= 0) goto L4a
            goto L64
        L4a:
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 >= 0) goto L5a
            int r14 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r14 != 0) goto L64
            long r11 = (long) r13
            long r11 = r5 / r11
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 >= 0) goto L5a
            goto L64
        L5a:
            long r13 = (long) r13
            long r9 = r9 * r13
            long r13 = (long) r3
            long r15 = r5 + r13
            int r3 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r3 >= 0) goto L66
        L64:
            r0 = 0
            goto L76
        L66:
            long r9 = r9 - r13
            int r4 = r4 + 1
            goto L3b
        L6a:
            if (r2 == 0) goto L71
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            goto L76
        L71:
            long r0 = -r9
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.f.u(java.lang.String):java.lang.Long");
    }
}
