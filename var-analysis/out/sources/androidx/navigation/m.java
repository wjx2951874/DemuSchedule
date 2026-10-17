package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.o;
import java.io.Serializable;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m {
    public static final ThreadLocal<TypedValue> c = new ThreadLocal<>();

    /* renamed from: a, reason: collision with root package name */
    public final Context f1168a;

    /* renamed from: b, reason: collision with root package name */
    public final r f1169b;

    public m(Context context, r rVar) {
        this.f1168a = context;
        this.f1169b = rVar;
    }

    public static o a(TypedValue typedValue, o oVar, o oVar2, String str, String str2) {
        if (oVar == null || oVar == oVar2) {
            return oVar != null ? oVar : oVar2;
        }
        throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
    }

    public static d d(TypedArray typedArray, Resources resources, int i4) {
        boolean z3;
        o oVar;
        o oVar2;
        o oVar3;
        o oVar4;
        boolean z4;
        Object obj;
        o oVar5;
        o a4;
        float f4;
        Object obj2;
        int dimension;
        o oVar6;
        boolean z5 = typedArray.getBoolean(3, false);
        ThreadLocal<TypedValue> threadLocal = c;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        o oVar7 = o.c;
        o oVar8 = o.f1179h;
        o oVar9 = o.f1183l;
        o oVar10 = o.f1181j;
        o oVar11 = o.f1178f;
        o oVar12 = o.f1176d;
        o oVar13 = o.f1177e;
        o oVar14 = o.f1182k;
        o oVar15 = o.f1180i;
        o oVar16 = o.g;
        o oVar17 = o.f1175b;
        if (string != null) {
            oVar = oVar12;
            String resourcePackageName = resources.getResourcePackageName(i4);
            if ("integer".equals(string)) {
                z3 = z5;
                oVar2 = oVar13;
                oVar3 = oVar17;
            } else {
                z3 = z5;
                if ("integer[]".equals(string)) {
                    oVar2 = oVar13;
                    oVar3 = oVar;
                } else if ("long".equals(string)) {
                    oVar3 = oVar13;
                    oVar2 = oVar3;
                } else if ("long[]".equals(string)) {
                    oVar2 = oVar13;
                    oVar3 = oVar11;
                } else if ("boolean".equals(string)) {
                    oVar2 = oVar13;
                    oVar3 = oVar15;
                } else if ("boolean[]".equals(string)) {
                    oVar2 = oVar13;
                    oVar3 = oVar10;
                } else {
                    if (!"string".equals(string)) {
                        if ("string[]".equals(string)) {
                            oVar2 = oVar13;
                            oVar3 = oVar9;
                        } else if ("float".equals(string)) {
                            oVar2 = oVar13;
                            oVar3 = oVar16;
                        } else if ("float[]".equals(string)) {
                            oVar2 = oVar13;
                            oVar3 = oVar8;
                        } else if ("reference".equals(string)) {
                            oVar3 = oVar7;
                            oVar2 = oVar13;
                        } else if (!string.isEmpty()) {
                            try {
                                String concat = (!string.startsWith(".") || resourcePackageName == null) ? string : resourcePackageName.concat(string);
                                if (string.endsWith("[]")) {
                                    oVar2 = oVar13;
                                    concat = concat.substring(0, concat.length() - 2);
                                    Class<?> cls = Class.forName(concat);
                                    if (!Parcelable.class.isAssignableFrom(cls)) {
                                        if (Serializable.class.isAssignableFrom(cls)) {
                                            oVar3 = new o.C0010o(cls);
                                        }
                                        throw new IllegalArgumentException(concat + " is not Serializable or Parcelable.");
                                    }
                                    oVar3 = new o.m(cls);
                                } else {
                                    oVar2 = oVar13;
                                    Class<?> cls2 = Class.forName(concat);
                                    if (Parcelable.class.isAssignableFrom(cls2)) {
                                        oVar3 = new o.n(cls2);
                                    } else {
                                        if (!Enum.class.isAssignableFrom(cls2)) {
                                            if (Serializable.class.isAssignableFrom(cls2)) {
                                                oVar3 = new o.p(cls2);
                                            }
                                            throw new IllegalArgumentException(concat + " is not Serializable or Parcelable.");
                                        }
                                        oVar3 = new o.l(cls2);
                                    }
                                }
                            } catch (ClassNotFoundException e4) {
                                throw new RuntimeException(e4);
                            }
                        }
                    }
                    oVar2 = oVar13;
                    oVar3 = oVar14;
                }
            }
        } else {
            z3 = z5;
            oVar = oVar12;
            oVar2 = oVar13;
            oVar3 = null;
        }
        if (!typedArray.getValue(1, typedValue)) {
            oVar4 = oVar2;
            z4 = true;
            obj = null;
        } else if (oVar3 == oVar7) {
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                obj = Integer.valueOf(i5);
                oVar4 = oVar2;
                z4 = true;
            } else {
                if (typedValue.type != 16 || typedValue.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + oVar3.b() + ". Must be a reference to a resource.");
                }
                obj = 0;
                oVar6 = oVar3;
                oVar3 = oVar6;
                oVar4 = oVar2;
                z4 = true;
            }
        } else {
            int i6 = typedValue.resourceId;
            if (i6 == 0) {
                z4 = true;
                if (oVar3 == oVar14) {
                    obj = typedArray.getString(1);
                } else {
                    int i7 = typedValue.type;
                    if (i7 != 3) {
                        if (i7 != 4) {
                            if (i7 == 5) {
                                a4 = a(typedValue, oVar3, oVar17, string, "dimension");
                                dimension = (int) typedValue.getDimension(resources.getDisplayMetrics());
                            } else if (i7 == 18) {
                                a4 = a(typedValue, oVar3, oVar15, string, "boolean");
                                obj2 = Boolean.valueOf(typedValue.data != 0);
                                Object obj3 = obj2;
                                oVar3 = a4;
                                obj = obj3;
                            } else {
                                if (i7 < 16 || i7 > 31) {
                                    throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                                }
                                if (oVar3 == oVar16) {
                                    a4 = a(typedValue, oVar3, oVar16, string, "float");
                                    f4 = typedValue.data;
                                } else {
                                    a4 = a(typedValue, oVar3, oVar17, string, "integer");
                                    dimension = typedValue.data;
                                }
                            }
                            obj2 = Integer.valueOf(dimension);
                            Object obj32 = obj2;
                            oVar3 = a4;
                            obj = obj32;
                        } else {
                            a4 = a(typedValue, oVar3, oVar16, string, "float");
                            f4 = typedValue.getFloat();
                        }
                        obj2 = Float.valueOf(f4);
                        Object obj322 = obj2;
                        oVar3 = a4;
                        obj = obj322;
                    } else {
                        String charSequence = typedValue.string.toString();
                        if (oVar3 == null) {
                            try {
                                oVar17.e(charSequence);
                                oVar3 = oVar17;
                            } catch (IllegalArgumentException unused) {
                                oVar4 = oVar2;
                                try {
                                    try {
                                        try {
                                            oVar4.e(charSequence);
                                            oVar3 = oVar4;
                                        } catch (IllegalArgumentException unused2) {
                                            oVar3 = oVar14;
                                        }
                                    } catch (IllegalArgumentException unused3) {
                                        oVar15.e(charSequence);
                                        oVar3 = oVar15;
                                    }
                                } catch (IllegalArgumentException unused4) {
                                    oVar16.e(charSequence);
                                    oVar3 = oVar16;
                                }
                            }
                        }
                        oVar4 = oVar2;
                        obj = oVar3.e(charSequence);
                    }
                }
                oVar4 = oVar2;
            } else {
                if (oVar3 != null) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + oVar3.b() + ". You must use a \"reference\" type to reference other resources.");
                }
                obj = Integer.valueOf(i6);
                oVar6 = oVar7;
                oVar3 = oVar6;
                oVar4 = oVar2;
                z4 = true;
            }
        }
        if (obj == null) {
            obj = null;
            z4 = false;
        }
        o oVar18 = oVar3 != null ? oVar3 : null;
        if (oVar18 == null) {
            if (!(obj instanceof Integer)) {
                if (obj instanceof int[]) {
                    oVar5 = oVar;
                } else if (obj instanceof Long) {
                    oVar5 = oVar4;
                } else if (obj instanceof long[]) {
                    oVar5 = oVar11;
                } else if (obj instanceof Float) {
                    oVar5 = oVar16;
                } else if (obj instanceof float[]) {
                    oVar5 = oVar8;
                } else if (obj instanceof Boolean) {
                    oVar5 = oVar15;
                } else if (obj instanceof boolean[]) {
                    oVar5 = oVar10;
                } else if ((obj instanceof String) || obj == null) {
                    oVar5 = oVar14;
                } else if (obj instanceof String[]) {
                    oVar5 = oVar9;
                } else if (obj.getClass().isArray() && Parcelable.class.isAssignableFrom(obj.getClass().getComponentType())) {
                    oVar17 = new o.m(obj.getClass().getComponentType());
                } else if (obj.getClass().isArray() && Serializable.class.isAssignableFrom(obj.getClass().getComponentType())) {
                    oVar17 = new o.C0010o(obj.getClass().getComponentType());
                } else if (obj instanceof Parcelable) {
                    oVar17 = new o.n(obj.getClass());
                } else if (obj instanceof Enum) {
                    oVar17 = new o.l(obj.getClass());
                } else {
                    if (!(obj instanceof Serializable)) {
                        throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    oVar17 = new o.p(obj.getClass());
                }
            }
            oVar5 = oVar17;
        } else {
            oVar5 = oVar18;
        }
        return new d(oVar5, z3, obj, z4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0229, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.navigation.i b(android.content.res.Resources r24, android.content.res.XmlResourceParser r25, android.util.AttributeSet r26, int r27) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.m.b(android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, int):androidx.navigation.i");
    }

    @SuppressLint({"ResourceType"})
    public final j c(int i4) {
        int next;
        Resources resources = this.f1168a.getResources();
        XmlResourceParser xml = resources.getXml(i4);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e4) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i4) + " line " + xml.getLineNumber(), e4);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        i b4 = b(resources, xml, asAttributeSet, i4);
        if (b4 instanceof j) {
            return (j) b4;
        }
        throw new IllegalArgumentException("Root element <" + name + "> did not inflate into a NavGraph");
    }
}
