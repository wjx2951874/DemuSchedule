package y;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g {

    public static abstract class a {
        public final void a(int i4) {
            new Handler(Looper.getMainLooper()).post(new f(this, i4));
        }

        public final void b(Typeface typeface) {
            new Handler(Looper.getMainLooper()).post(new e(this, typeface));
        }

        public abstract void c(int i4);

        public abstract void d(Typeface typeface);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0090, code lost:
    
        r14.a(-3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        if (r14 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r14 != null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0096 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface a(android.content.Context r10, int r11, android.util.TypedValue r12, int r13, y.g.a r14, boolean r15) {
        /*
            android.content.res.Resources r6 = r10.getResources()
            r0 = 1
            r6.getValue(r11, r12, r0)
            java.lang.String r7 = "ResourcesCompat"
            java.lang.CharSequence r0 = r12.string
            if (r0 == 0) goto Lb7
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "res/"
            boolean r0 = r12.startsWith(r0)
            r8 = -3
            if (r0 != 0) goto L1f
            if (r14 == 0) goto L93
            goto L90
        L1f:
            n.f<java.lang.String, android.graphics.Typeface> r9 = z.d.f3930b
            java.lang.String r0 = z.d.b(r6, r11, r13)
            java.lang.Object r0 = r9.a(r0)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L33
            if (r14 == 0) goto L7e
            r14.b(r0)
            goto L7e
        L33:
            java.lang.String r0 = r12.toLowerCase()     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            java.lang.String r1 = ".xml"
            boolean r0 = r0.endsWith(r1)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            if (r0 == 0) goto L5f
            android.content.res.XmlResourceParser r0 = r6.getXml(r11)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            y.c$a r1 = y.c.a(r0, r6)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            if (r1 != 0) goto L54
            java.lang.String r10 = "Failed to find font-family tag"
            android.util.Log.e(r7, r10)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            if (r14 == 0) goto L93
            r14.a(r8)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            goto L93
        L54:
            r0 = r10
            r2 = r6
            r3 = r11
            r4 = r13
            r5 = r14
            r6 = r15
            android.graphics.Typeface r10 = z.d.a(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            goto L94
        L5f:
            z.l r0 = z.d.f3929a     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            r1 = r10
            r2 = r6
            r3 = r11
            r4 = r12
            r5 = r13
            android.graphics.Typeface r0 = r0.d(r1, r2, r3, r4, r5)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            if (r0 == 0) goto L73
            java.lang.String r10 = z.d.b(r6, r11, r13)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            r9.b(r10, r0)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
        L73:
            if (r14 == 0) goto L7e
            if (r0 == 0) goto L7b
            r14.b(r0)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
            goto L7e
        L7b:
            r14.a(r8)     // Catch: java.io.IOException -> L80 org.xmlpull.v1.XmlPullParserException -> L84
        L7e:
            r10 = r0
            goto L94
        L80:
            r10 = move-exception
            java.lang.String r13 = "Failed to read xml resource "
            goto L87
        L84:
            r10 = move-exception
            java.lang.String r13 = "Failed to parse xml resource "
        L87:
            java.lang.String r12 = r13.concat(r12)
            android.util.Log.e(r7, r12, r10)
            if (r14 == 0) goto L93
        L90:
            r14.a(r8)
        L93:
            r10 = 0
        L94:
            if (r10 != 0) goto Lb6
            if (r14 == 0) goto L99
            goto Lb6
        L99:
            android.content.res.Resources$NotFoundException r10 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Font resource ID #0x"
            r12.<init>(r13)
            java.lang.String r11 = java.lang.Integer.toHexString(r11)
            r12.append(r11)
            java.lang.String r11 = " could not be retrieved."
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.<init>(r11)
            throw r10
        Lb6:
            return r10
        Lb7:
            android.content.res.Resources$NotFoundException r10 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Resource \""
            r13.<init>(r14)
            java.lang.String r14 = r6.getResourceName(r11)
            r13.append(r14)
            java.lang.String r14 = "\" ("
            r13.append(r14)
            java.lang.String r11 = java.lang.Integer.toHexString(r11)
            r13.append(r11)
            java.lang.String r11 = ") is not a Font: "
            r13.append(r11)
            r13.append(r12)
            java.lang.String r11 = r13.toString()
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: y.g.a(android.content.Context, int, android.util.TypedValue, int, y.g$a, boolean):android.graphics.Typeface");
    }
}
