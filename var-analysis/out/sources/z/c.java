package z;

import android.graphics.Path;
import android.util.Log;
import androidx.fragment.app.u0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public char f3927a;

        /* renamed from: b, reason: collision with root package name */
        public final float[] f3928b;

        public a(char c, float[] fArr) {
            this.f3927a = c;
            this.f3928b = fArr;
        }

        public a(a aVar) {
            this.f3927a = aVar.f3927a;
            float[] fArr = aVar.f3928b;
            this.f3928b = c.b(fArr, fArr.length);
        }

        public static void a(Path path, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z3, boolean z4) {
            double d4;
            double d5;
            double radians = Math.toRadians(f10);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d6 = f4;
            Double.isNaN(d6);
            Double.isNaN(d6);
            double d7 = f5;
            Double.isNaN(d7);
            Double.isNaN(d7);
            double d8 = (d7 * sin) + (d6 * cos);
            double d9 = d6;
            double d10 = f8;
            Double.isNaN(d10);
            Double.isNaN(d10);
            double d11 = d8 / d10;
            double d12 = -f4;
            Double.isNaN(d12);
            Double.isNaN(d12);
            Double.isNaN(d7);
            Double.isNaN(d7);
            double d13 = (d7 * cos) + (d12 * sin);
            double d14 = f9;
            Double.isNaN(d14);
            Double.isNaN(d14);
            double d15 = d13 / d14;
            double d16 = d7;
            double d17 = f6;
            Double.isNaN(d17);
            Double.isNaN(d17);
            double d18 = f7;
            Double.isNaN(d18);
            Double.isNaN(d18);
            Double.isNaN(d10);
            Double.isNaN(d10);
            double d19 = ((d18 * sin) + (d17 * cos)) / d10;
            double d20 = -f6;
            Double.isNaN(d20);
            Double.isNaN(d20);
            Double.isNaN(d18);
            Double.isNaN(d18);
            Double.isNaN(d14);
            Double.isNaN(d14);
            double d21 = ((d18 * cos) + (d20 * sin)) / d14;
            double d22 = d11 - d19;
            double d23 = d15 - d21;
            double d24 = (d11 + d19) / 2.0d;
            double d25 = (d15 + d21) / 2.0d;
            double d26 = (d23 * d23) + (d22 * d22);
            if (d26 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d27 = (1.0d / d26) - 0.25d;
            if (d27 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d26);
                float sqrt = (float) (Math.sqrt(d26) / 1.99999d);
                a(path, f4, f5, f6, f7, f8 * sqrt, f9 * sqrt, f10, z3, z4);
                return;
            }
            double sqrt2 = Math.sqrt(d27);
            double d28 = d22 * sqrt2;
            double d29 = sqrt2 * d23;
            if (z3 == z4) {
                d4 = d24 - d29;
                d5 = d25 + d28;
            } else {
                d4 = d24 + d29;
                d5 = d25 - d28;
            }
            double atan2 = Math.atan2(d15 - d5, d11 - d4);
            double atan22 = Math.atan2(d21 - d5, d19 - d4) - atan2;
            int i4 = 0;
            if (z4 != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            Double.isNaN(d10);
            Double.isNaN(d10);
            double d30 = d4 * d10;
            Double.isNaN(d14);
            Double.isNaN(d14);
            double d31 = d5 * d14;
            double d32 = (d30 * cos) - (d31 * sin);
            double d33 = (d31 * cos) + (d30 * sin);
            int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
            double cos2 = Math.cos(radians);
            double sin2 = Math.sin(radians);
            double cos3 = Math.cos(atan2);
            double sin3 = Math.sin(atan2);
            Double.isNaN(d10);
            Double.isNaN(d10);
            double d34 = -d10;
            double d35 = d34 * cos2;
            Double.isNaN(d14);
            Double.isNaN(d14);
            double d36 = d14 * sin2;
            double d37 = (d35 * sin3) - (d36 * cos3);
            double d38 = d34 * sin2;
            Double.isNaN(d14);
            Double.isNaN(d14);
            double d39 = d14 * cos2;
            double d40 = (cos3 * d39) + (sin3 * d38);
            double d41 = ceil;
            Double.isNaN(d41);
            Double.isNaN(d41);
            Double.isNaN(d41);
            double d42 = atan22 / d41;
            double d43 = atan2;
            while (i4 < ceil) {
                double d44 = d43 + d42;
                double sin4 = Math.sin(d44);
                double cos4 = Math.cos(d44);
                Double.isNaN(d10);
                Double.isNaN(d10);
                double d45 = d42;
                double d46 = (((d10 * cos2) * cos4) + d32) - (d36 * sin4);
                Double.isNaN(d10);
                Double.isNaN(d10);
                double d47 = d32;
                double d48 = (d39 * sin4) + (d10 * sin2 * cos4) + d33;
                double d49 = (d35 * sin4) - (d36 * cos4);
                double d50 = (cos4 * d39) + (sin4 * d38);
                double d51 = d44 - d43;
                double tan = Math.tan(d51 / 2.0d);
                double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d51)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d37 * sqrt3) + d9), (float) ((d40 * sqrt3) + d16), (float) (d46 - (sqrt3 * d49)), (float) (d48 - (sqrt3 * d50)), (float) d46, (float) d48);
                i4++;
                d39 = d39;
                d38 = d38;
                ceil = ceil;
                cos2 = cos2;
                d43 = d44;
                d10 = d10;
                d40 = d50;
                d37 = d49;
                d9 = d46;
                d16 = d48;
                d42 = d45;
                d32 = d47;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i4;
            int i5;
            char c;
            a aVar;
            int i6;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            float f24;
            a[] aVarArr2 = aVarArr;
            float[] fArr = new float[6];
            char c4 = 'm';
            char c5 = 0;
            char c6 = 'm';
            int i7 = 0;
            while (i7 < aVarArr2.length) {
                a aVar2 = aVarArr2[i7];
                char c7 = aVar2.f3927a;
                float f25 = fArr[c5];
                float f26 = fArr[1];
                float f27 = fArr[2];
                float f28 = fArr[3];
                float f29 = fArr[4];
                float f30 = fArr[5];
                switch (c7) {
                    case 'A':
                    case 'a':
                        i4 = 7;
                        break;
                    case 'C':
                    case 'c':
                        i4 = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        i4 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i4 = 4;
                        break;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(f29, f30);
                        f25 = f29;
                        f27 = f25;
                        f26 = f30;
                        f28 = f26;
                    default:
                        i4 = 2;
                        break;
                }
                float f31 = f29;
                float f32 = f30;
                float f33 = f25;
                float f34 = f26;
                int i8 = 0;
                while (true) {
                    float[] fArr2 = aVar2.f3928b;
                    if (i8 < fArr2.length) {
                        if (c7 != 'A') {
                            if (c7 != 'C') {
                                if (c7 == 'H') {
                                    i5 = i8;
                                    c = c7;
                                    aVar = aVar2;
                                    i6 = i7;
                                    int i9 = i5 + 0;
                                    path.lineTo(fArr2[i9], f34);
                                    f33 = fArr2[i9];
                                } else if (c7 == 'Q') {
                                    i5 = i8;
                                    c = c7;
                                    aVar = aVar2;
                                    i6 = i7;
                                    int i10 = i5 + 0;
                                    int i11 = i5 + 1;
                                    int i12 = i5 + 2;
                                    int i13 = i5 + 3;
                                    path.quadTo(fArr2[i10], fArr2[i11], fArr2[i12], fArr2[i13]);
                                    f4 = fArr2[i10];
                                    f5 = fArr2[i11];
                                    f33 = fArr2[i12];
                                    f34 = fArr2[i13];
                                } else if (c7 == 'V') {
                                    i5 = i8;
                                    c = c7;
                                    aVar = aVar2;
                                    i6 = i7;
                                    int i14 = i5 + 0;
                                    path.lineTo(f33, fArr2[i14]);
                                    f34 = fArr2[i14];
                                } else if (c7 != 'a') {
                                    if (c7 != 'c') {
                                        if (c7 == 'h') {
                                            i5 = i8;
                                            int i15 = i5 + 0;
                                            path.rLineTo(fArr2[i15], 0.0f);
                                            f33 += fArr2[i15];
                                        } else if (c7 != 'q') {
                                            if (c7 != 'v') {
                                                if (c7 != 'L') {
                                                    if (c7 == 'M') {
                                                        i5 = i8;
                                                        f15 = fArr2[i5 + 0];
                                                        f16 = fArr2[i5 + 1];
                                                        if (i5 > 0) {
                                                            path.lineTo(f15, f16);
                                                        } else {
                                                            path.moveTo(f15, f16);
                                                            f31 = f15;
                                                            f32 = f16;
                                                        }
                                                    } else if (c7 == 'S') {
                                                        i5 = i8;
                                                        float f35 = f34;
                                                        float f36 = f33;
                                                        if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                                            f17 = (f35 * 2.0f) - f28;
                                                            f18 = (f36 * 2.0f) - f27;
                                                        } else {
                                                            f18 = f36;
                                                            f17 = f35;
                                                        }
                                                        int i16 = i5 + 0;
                                                        int i17 = i5 + 1;
                                                        int i18 = i5 + 2;
                                                        int i19 = i5 + 3;
                                                        path.cubicTo(f18, f17, fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                                                        float f37 = fArr2[i16];
                                                        float f38 = fArr2[i17];
                                                        f12 = fArr2[i18];
                                                        f11 = fArr2[i19];
                                                        f27 = f37;
                                                        f28 = f38;
                                                        f33 = f12;
                                                        f34 = f11;
                                                    } else if (c7 == 'T') {
                                                        i5 = i8;
                                                        float f39 = f34;
                                                        float f40 = f33;
                                                        if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                                            f19 = (f40 * 2.0f) - f27;
                                                            f20 = (f39 * 2.0f) - f28;
                                                        } else {
                                                            f19 = f40;
                                                            f20 = f39;
                                                        }
                                                        int i20 = i5 + 0;
                                                        int i21 = i5 + 1;
                                                        path.quadTo(f19, f20, fArr2[i20], fArr2[i21]);
                                                        f28 = f20;
                                                        f27 = f19;
                                                        c = c7;
                                                        aVar = aVar2;
                                                        i6 = i7;
                                                        f33 = fArr2[i20];
                                                        f34 = fArr2[i21];
                                                    } else if (c7 == 'l') {
                                                        i5 = i8;
                                                        f13 = f34;
                                                        int i22 = i5 + 0;
                                                        float f41 = fArr2[i22];
                                                        int i23 = i5 + 1;
                                                        path.rLineTo(f41, fArr2[i23]);
                                                        f33 += fArr2[i22];
                                                        f14 = fArr2[i23];
                                                    } else if (c7 == c4) {
                                                        i5 = i8;
                                                        float f42 = fArr2[i5 + 0];
                                                        f33 += f42;
                                                        float f43 = fArr2[i5 + 1];
                                                        f34 += f43;
                                                        if (i5 > 0) {
                                                            path.rLineTo(f42, f43);
                                                        } else {
                                                            path.rMoveTo(f42, f43);
                                                            f32 = f34;
                                                            f31 = f33;
                                                        }
                                                    } else if (c7 != 's') {
                                                        if (c7 == 't') {
                                                            if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                                                f23 = f33 - f27;
                                                                f24 = f34 - f28;
                                                            } else {
                                                                f24 = 0.0f;
                                                                f23 = 0.0f;
                                                            }
                                                            int i24 = i8 + 0;
                                                            int i25 = i8 + 1;
                                                            path.rQuadTo(f23, f24, fArr2[i24], fArr2[i25]);
                                                            float f44 = f23 + f33;
                                                            float f45 = f24 + f34;
                                                            f33 += fArr2[i24];
                                                            f34 += fArr2[i25];
                                                            f28 = f45;
                                                            f27 = f44;
                                                        }
                                                        i5 = i8;
                                                    } else {
                                                        if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                                            float f46 = f33 - f27;
                                                            f21 = f34 - f28;
                                                            f22 = f46;
                                                        } else {
                                                            f21 = 0.0f;
                                                            f22 = 0.0f;
                                                        }
                                                        int i26 = i8 + 0;
                                                        int i27 = i8 + 1;
                                                        int i28 = i8 + 2;
                                                        int i29 = i8 + 3;
                                                        i5 = i8;
                                                        f6 = f34;
                                                        float f47 = f33;
                                                        path.rCubicTo(f22, f21, fArr2[i26], fArr2[i27], fArr2[i28], fArr2[i29]);
                                                        f7 = fArr2[i26] + f47;
                                                        f8 = fArr2[i27] + f6;
                                                        f9 = f47 + fArr2[i28];
                                                        f10 = fArr2[i29];
                                                    }
                                                    f33 = f31;
                                                    f34 = f32;
                                                } else {
                                                    i5 = i8;
                                                    int i30 = i5 + 0;
                                                    int i31 = i5 + 1;
                                                    path.lineTo(fArr2[i30], fArr2[i31]);
                                                    f15 = fArr2[i30];
                                                    f16 = fArr2[i31];
                                                }
                                                f33 = f15;
                                                f34 = f16;
                                            } else {
                                                i5 = i8;
                                                f13 = f34;
                                                int i32 = i5 + 0;
                                                path.rLineTo(0.0f, fArr2[i32]);
                                                f14 = fArr2[i32];
                                            }
                                            f34 = f13 + f14;
                                        } else {
                                            i5 = i8;
                                            f6 = f34;
                                            float f48 = f33;
                                            int i33 = i5 + 0;
                                            float f49 = fArr2[i33];
                                            int i34 = i5 + 1;
                                            int i35 = i5 + 2;
                                            int i36 = i5 + 3;
                                            path.rQuadTo(f49, fArr2[i34], fArr2[i35], fArr2[i36]);
                                            f7 = fArr2[i33] + f48;
                                            f8 = fArr2[i34] + f6;
                                            float f50 = f48 + fArr2[i35];
                                            float f51 = fArr2[i36];
                                            f9 = f50;
                                            f10 = f51;
                                        }
                                        c = c7;
                                        aVar = aVar2;
                                        i6 = i7;
                                    } else {
                                        i5 = i8;
                                        f6 = f34;
                                        float f52 = f33;
                                        int i37 = i5 + 2;
                                        int i38 = i5 + 3;
                                        int i39 = i5 + 4;
                                        int i40 = i5 + 5;
                                        path.rCubicTo(fArr2[i5 + 0], fArr2[i5 + 1], fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                        f7 = fArr2[i37] + f52;
                                        f8 = fArr2[i38] + f6;
                                        f9 = f52 + fArr2[i39];
                                        f10 = fArr2[i40];
                                    }
                                    f11 = f6 + f10;
                                    f27 = f7;
                                    f28 = f8;
                                    f12 = f9;
                                    f33 = f12;
                                    f34 = f11;
                                    c = c7;
                                    aVar = aVar2;
                                    i6 = i7;
                                } else {
                                    i5 = i8;
                                    float f53 = f34;
                                    float f54 = f33;
                                    int i41 = i5 + 5;
                                    int i42 = i5 + 6;
                                    c = c7;
                                    aVar = aVar2;
                                    i6 = i7;
                                    a(path, f54, f53, fArr2[i41] + f54, fArr2[i42] + f53, fArr2[i5 + 0], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f, fArr2[i5 + 4] != 0.0f);
                                    f33 = f54 + fArr2[i41];
                                    f34 = f53 + fArr2[i42];
                                }
                                i8 = i5 + i4;
                                aVar2 = aVar;
                                c6 = c;
                                c7 = c6;
                                i7 = i6;
                                c4 = 'm';
                            } else {
                                i5 = i8;
                                c = c7;
                                aVar = aVar2;
                                i6 = i7;
                                int i43 = i5 + 2;
                                int i44 = i5 + 3;
                                int i45 = i5 + 4;
                                int i46 = i5 + 5;
                                path.cubicTo(fArr2[i5 + 0], fArr2[i5 + 1], fArr2[i43], fArr2[i44], fArr2[i45], fArr2[i46]);
                                float f55 = fArr2[i45];
                                float f56 = fArr2[i46];
                                f4 = fArr2[i43];
                                f33 = f55;
                                f34 = f56;
                                f5 = fArr2[i44];
                            }
                            f27 = f4;
                            f28 = f5;
                            i8 = i5 + i4;
                            aVar2 = aVar;
                            c6 = c;
                            c7 = c6;
                            i7 = i6;
                            c4 = 'm';
                        } else {
                            i5 = i8;
                            c = c7;
                            aVar = aVar2;
                            i6 = i7;
                            int i47 = i5 + 5;
                            int i48 = i5 + 6;
                            a(path, f33, f34, fArr2[i47], fArr2[i48], fArr2[i5 + 0], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f, fArr2[i5 + 4] != 0.0f);
                            f33 = fArr2[i47];
                            f34 = fArr2[i48];
                        }
                        f28 = f34;
                        f27 = f33;
                        i8 = i5 + i4;
                        aVar2 = aVar;
                        c6 = c;
                        c7 = c6;
                        i7 = i6;
                        c4 = 'm';
                    }
                }
                int i49 = i7;
                fArr[0] = f33;
                fArr[1] = f34;
                fArr[2] = f27;
                fArr[3] = f28;
                fArr[4] = f31;
                fArr[5] = f32;
                i7 = i49 + 1;
                c6 = aVarArr[i49].f3927a;
                c4 = 'm';
                c5 = 0;
                aVarArr2 = aVarArr;
            }
        }
    }

    public static boolean a(a[] aVarArr, a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            a aVar = aVarArr[i4];
            char c = aVar.f3927a;
            a aVar2 = aVarArr2[i4];
            if (c != aVar2.f3927a || aVar.f3928b.length != aVar2.f3928b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i5 = i4 - 0;
        int min = Math.min(i5, length - 0);
        float[] fArr2 = new float[i5];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x008b, code lost:
    
        if (r13 == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098 A[Catch: NumberFormatException -> 0x00b9, LOOP:3: B:29:0x006d->B:40:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:40:0x0098, B:44:0x009d, B:49:0x00ad, B:61:0x00b1), top: B:25:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d A[Catch: NumberFormatException -> 0x00b9, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:40:0x0098, B:44:0x009d, B:49:0x00ad, B:61:0x00b1), top: B:25:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad A[Catch: NumberFormatException -> 0x00b9, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:40:0x0098, B:44:0x009d, B:49:0x00ad, B:61:0x00b1), top: B:25:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static z.c.a[] c(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.c.c(java.lang.String):z.c$a[]");
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] c = c(str);
        if (c == null) {
            return null;
        }
        try {
            a.b(c, path);
            return path;
        } catch (RuntimeException e4) {
            throw new RuntimeException(u0.f("Error in parsing ", str), e4);
        }
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            aVarArr2[i4] = new a(aVarArr[i4]);
        }
        return aVarArr2;
    }
}
