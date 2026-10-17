package com.azuma.syclass.ui.io;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.navigation.s;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import com.azuma.syclass.ui.io.TimetableIoActivity;
import com.google.android.material.button.MaterialButton;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import d.g;
import d1.a;
import f1.i;
import i3.j;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import n1.a;
import org.json.JSONArray;
import org.json.JSONObject;
import u2.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class TimetableIoActivity extends g {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f1673y = 0;

    /* renamed from: q, reason: collision with root package name */
    public c1.e f1674q;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.activity.result.d f1675r;

    /* renamed from: s, reason: collision with root package name */
    public final androidx.activity.result.d f1676s;
    public final androidx.activity.result.d t;

    /* renamed from: u, reason: collision with root package name */
    public final androidx.activity.result.d f1677u;
    public final androidx.activity.result.d v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.activity.result.d f1678w;

    /* renamed from: x, reason: collision with root package name */
    public final androidx.activity.result.d f1679x;

    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return v2.e.d(Integer.valueOf(((e1.a) t).f2375a), Integer.valueOf(((e1.a) t3).f2375a));
        }
    }

    public static final class b<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1680a;

        public b(a aVar) {
            this.f1680a = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1680a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).c, ((e1.a) t3).c);
        }
    }

    public static final class c<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1681a;

        public c(b bVar) {
            this.f1681a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1681a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2377d, ((e1.a) t3).f2377d);
        }
    }

    public static final class d<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1682a;

        public d(c cVar) {
            this.f1682a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1682a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2376b, ((e1.a) t3).f2376b);
        }
    }

    public static final class e<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1683a;

        public e(d dVar) {
            this.f1683a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1683a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2378e, ((e1.a) t3).f2378e);
        }
    }

    public TimetableIoActivity() {
        final int i4 = 0;
        this.f1675r = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i5 = i4;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i5) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i6 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i7 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i8 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i9 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i10 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new b.b());
        final int i5 = 1;
        this.f1676s = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i52 = i5;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i52) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i6 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i7 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i8 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i9 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i10 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new b.b());
        final int i6 = 2;
        this.t = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i52 = i6;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i52) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i62 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i7 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i8 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i9 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i10 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new g1.g("text/plain", "timetable.wakeup.txt"));
        final int i7 = 3;
        this.f1677u = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i52 = i7;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i52) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i62 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i72 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i8 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i9 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i10 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new g1.g("application/x-yaml", "timetable.cses.yaml"));
        final int i8 = 4;
        this.v = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i52 = i8;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i52) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i62 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i72 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i82 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i9 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i10 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new b.b());
        final int i9 = 5;
        this.f1678w = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i52 = i9;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i52) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i62 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i72 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i82 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i92 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i10 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new g1.g("application/x-yaml", "timetable.class-island.yaml"));
        final int i10 = 6;
        this.f1679x = n(new androidx.activity.result.b(this) { // from class: g1.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimetableIoActivity f2568b;

            {
                this.f2568b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                Object aVar;
                InputStream openInputStream;
                String str;
                Object aVar2;
                InputStream openInputStream2;
                String str2;
                Object aVar3;
                InputStream openInputStream3;
                Object aVar4;
                OutputStream openOutputStream;
                c1.e eVar;
                Object aVar5;
                c1.e eVar2;
                Object aVar6;
                InputStream openInputStream4;
                Object aVar7;
                c1.e eVar3;
                int i52 = i10;
                String str3 = "导入失败：未解析到课程";
                TimetableIoActivity timetableIoActivity = this.f2568b;
                switch (i52) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i62 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri == null) {
                            return;
                        }
                        try {
                            openInputStream2 = timetableIoActivity.getContentResolver().openInputStream(uri);
                        } catch (Throwable th) {
                            aVar2 = new c.a(th);
                        }
                        if (openInputStream2 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        n1.a.f3075a.getClass();
                        a.C0057a c4 = n1.a.c(openInputStream2);
                        List<e1.a> t = timetableIoActivity.t(c4.f3076a);
                        if (t.isEmpty()) {
                            str2 = "导入失败：" + c4.f3077b;
                        } else {
                            timetableIoActivity.u(t);
                            c1.e eVar4 = timetableIoActivity.f1674q;
                            if (eVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar4.f1613j.setText("状态：WakeUp 导入成功，共 " + t.size() + " 节");
                            timetableIoActivity.x();
                            str2 = "WakeUp 导入成功";
                        }
                        timetableIoActivity.w(str2);
                        aVar2 = u2.d.f3706a;
                        Throwable a4 = u2.c.a(aVar2);
                        if (a4 != null) {
                            c1.e eVar5 = timetableIoActivity.f1674q;
                            if (eVar5 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar5.f1613j.setText("状态：WakeUp 导入失败 " + a4.getMessage());
                            timetableIoActivity.w("导入失败：" + a4.getMessage());
                            return;
                        }
                        return;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        int i72 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri2 == null) {
                            return;
                        }
                        try {
                            openInputStream3 = timetableIoActivity.getContentResolver().openInputStream(uri2);
                        } catch (Throwable th2) {
                            aVar3 = new c.a(th2);
                        }
                        if (openInputStream3 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t3 = timetableIoActivity.t(b1.a.b(openInputStream3).f1565a);
                        if (!t3.isEmpty()) {
                            timetableIoActivity.u(t3);
                            c1.e eVar6 = timetableIoActivity.f1674q;
                            if (eVar6 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar6.f1613j.setText("状态：CSES 导入成功，共 " + t3.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "CSES 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar3 = u2.d.f3706a;
                        Throwable a5 = u2.c.a(aVar3);
                        if (a5 != null) {
                            c1.e eVar7 = timetableIoActivity.f1674q;
                            if (eVar7 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar7.f1613j.setText("状态：CSES 导入失败 " + a5.getMessage());
                            timetableIoActivity.w("导入失败：" + a5.getMessage());
                            return;
                        }
                        return;
                    case 2:
                        Uri uri3 = (Uri) obj;
                        int i82 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri3 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s3 = timetableIoActivity.s();
                            n1.a.f3075a.getClass();
                            String b4 = n1.a.b(s3);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri3);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes = b4.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes);
                                    u2.d dVar = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar = timetableIoActivity.f1674q;
                        } catch (Throwable th3) {
                            aVar4 = new c.a(th3);
                        }
                        if (eVar == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar.f1613j.setText("状态：WakeUp 导出成功");
                        timetableIoActivity.w("WakeUp 导出成功");
                        aVar4 = u2.d.f3706a;
                        Throwable a6 = u2.c.a(aVar4);
                        if (a6 != null) {
                            c1.e eVar8 = timetableIoActivity.f1674q;
                            if (eVar8 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar8.f1613j.setText("状态：WakeUp 导出失败 " + a6.getMessage());
                            timetableIoActivity.w("导出失败：" + a6.getMessage());
                            return;
                        }
                        return;
                    case 3:
                        Uri uri4 = (Uri) obj;
                        int i92 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri4 == null) {
                            return;
                        }
                        try {
                            List<e1.a> s4 = timetableIoActivity.s();
                            b1.a.f1563a.getClass();
                            String a7 = b1.a.a(s4);
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri4);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes2 = a7.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes2);
                                    u2.d dVar2 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            eVar2 = timetableIoActivity.f1674q;
                        } catch (Throwable th4) {
                            aVar5 = new c.a(th4);
                        }
                        if (eVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar2.f1613j.setText("状态：CSES 导出成功");
                        timetableIoActivity.w("CSES 导出成功");
                        aVar5 = u2.d.f3706a;
                        Throwable a8 = u2.c.a(aVar5);
                        if (a8 != null) {
                            c1.e eVar9 = timetableIoActivity.f1674q;
                            if (eVar9 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar9.f1613j.setText("状态：CSES 导出失败 " + a8.getMessage());
                            timetableIoActivity.w("导出失败：" + a8.getMessage());
                            return;
                        }
                        return;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        Uri uri5 = (Uri) obj;
                        int i102 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri5 == null) {
                            return;
                        }
                        try {
                            openInputStream4 = timetableIoActivity.getContentResolver().openInputStream(uri5);
                        } catch (Throwable th5) {
                            aVar6 = new c.a(th5);
                        }
                        if (openInputStream4 == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        b1.a.f1563a.getClass();
                        List<e1.a> t4 = timetableIoActivity.t(b1.a.b(openInputStream4).f1565a);
                        if (!t4.isEmpty()) {
                            timetableIoActivity.u(t4);
                            c1.e eVar10 = timetableIoActivity.f1674q;
                            if (eVar10 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar10.f1613j.setText("状态：Class Island 导入成功，共 " + t4.size() + " 节");
                            timetableIoActivity.x();
                            str3 = "Class Island 导入成功";
                        }
                        timetableIoActivity.w(str3);
                        aVar6 = u2.d.f3706a;
                        Throwable a9 = u2.c.a(aVar6);
                        if (a9 != null) {
                            c1.e eVar11 = timetableIoActivity.f1674q;
                            if (eVar11 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar11.f1613j.setText("状态：Class Island 导入失败 " + a9.getMessage());
                            timetableIoActivity.w("导入失败：" + a9.getMessage());
                            return;
                        }
                        return;
                    case 5:
                        Uri uri6 = (Uri) obj;
                        int i11 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri6 == null) {
                            return;
                        }
                        try {
                            String g = v2.e.g(timetableIoActivity.s());
                            openOutputStream = timetableIoActivity.getContentResolver().openOutputStream(uri6);
                            if (openOutputStream != null) {
                                try {
                                    byte[] bytes3 = g.getBytes(i3.a.f2744a);
                                    c3.b.d(bytes3, "this as java.lang.String).getBytes(charset)");
                                    openOutputStream.write(bytes3);
                                    u2.d dVar3 = u2.d.f3706a;
                                    v2.e.b(openOutputStream, null);
                                } finally {
                                }
                            }
                            eVar3 = timetableIoActivity.f1674q;
                        } catch (Throwable th6) {
                            aVar7 = new c.a(th6);
                        }
                        if (eVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        eVar3.f1613j.setText("状态：Class Island 导出成功");
                        timetableIoActivity.w("Class Island 导出成功");
                        aVar7 = u2.d.f3706a;
                        Throwable a10 = u2.c.a(aVar7);
                        if (a10 != null) {
                            c1.e eVar12 = timetableIoActivity.f1674q;
                            if (eVar12 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar12.f1613j.setText("状态：Class Island 导出失败 " + a10.getMessage());
                            timetableIoActivity.w("导出失败：" + a10.getMessage());
                            return;
                        }
                        return;
                    default:
                        Uri uri7 = (Uri) obj;
                        int i12 = TimetableIoActivity.f1673y;
                        c3.b.e(timetableIoActivity, "this$0");
                        if (uri7 == null) {
                            return;
                        }
                        try {
                            openInputStream = timetableIoActivity.getContentResolver().openInputStream(uri7);
                        } catch (Throwable th7) {
                            aVar = new c.a(th7);
                        }
                        if (openInputStream == null) {
                            throw new IllegalStateException("无法打开文件".toString());
                        }
                        l1.h.f2925a.getClass();
                        a.C0034a c5 = d1.a.c(openInputStream, l1.h.e(timetableIoActivity));
                        List<e1.a> t5 = timetableIoActivity.t(c5.f2347a);
                        if (t5.isEmpty()) {
                            String str4 = c5.f2348b;
                            if (str4 == null) {
                                str4 = "未解析到课程";
                            }
                            timetableIoActivity.w("导入失败：".concat(str4));
                            c1.e eVar13 = timetableIoActivity.f1674q;
                            if (eVar13 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar13.f1613j.setText("状态：ICS 导入失败（无有效日程）");
                        } else {
                            timetableIoActivity.u(t5);
                            c1.e eVar14 = timetableIoActivity.f1674q;
                            if (eVar14 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar14.f1613j.setText("状态：ICS 导入成功，共 " + t5.size() + " 节");
                            timetableIoActivity.x();
                            timetableIoActivity.w("ICS 导入成功");
                            if (!(l1.h.e(timetableIoActivity) != null) && (str = c5.c) != null) {
                                timetableIoActivity.v(str);
                            }
                        }
                        aVar = u2.d.f3706a;
                        Throwable a11 = u2.c.a(aVar);
                        if (a11 != null) {
                            c1.e eVar15 = timetableIoActivity.f1674q;
                            if (eVar15 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            eVar15.f1613j.setText("状态：ICS 导入失败 " + a11.getMessage());
                            timetableIoActivity.w("导入失败：" + a11.getMessage());
                            return;
                        }
                        return;
                }
            }
        }, new b.b());
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i4 = 0;
        View inflate = getLayoutInflater().inflate(2131427363, (ViewGroup) null, false);
        int i5 = 2131230815;
        MaterialButton materialButton = (MaterialButton) s.t(inflate, 2131230815);
        if (materialButton != null) {
            i5 = 2131230816;
            MaterialButton materialButton2 = (MaterialButton) s.t(inflate, 2131230816);
            if (materialButton2 != null) {
                i5 = 2131230817;
                MaterialButton materialButton3 = (MaterialButton) s.t(inflate, 2131230817);
                if (materialButton3 != null) {
                    i5 = 2131230819;
                    Button button = (Button) s.t(inflate, 2131230819);
                    if (button != null) {
                        i5 = 2131230820;
                        Button button2 = (Button) s.t(inflate, 2131230820);
                        if (button2 != null) {
                            i5 = 2131230821;
                            Button button3 = (Button) s.t(inflate, 2131230821);
                            if (button3 != null) {
                                i5 = 2131230822;
                                Button button4 = (Button) s.t(inflate, 2131230822);
                                if (button4 != null) {
                                    i5 = 2131230823;
                                    Button button5 = (Button) s.t(inflate, 2131230823);
                                    if (button5 != null) {
                                        i5 = 2131231244;
                                        TextView textView = (TextView) s.t(inflate, 2131231244);
                                        if (textView != null) {
                                            i5 = 2131231248;
                                            TextView textView2 = (TextView) s.t(inflate, 2131231248);
                                            if (textView2 != null) {
                                                ScrollView scrollView = (ScrollView) inflate;
                                                this.f1674q = new c1.e(scrollView, materialButton, materialButton2, materialButton3, button, button2, button3, button4, button5, textView, textView2);
                                                setContentView(scrollView);
                                                c1.e eVar = this.f1674q;
                                                if (eVar == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                eVar.f1611h.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i6 = i4;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i6) {
                                                            case 0:
                                                                int i7 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i8 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i9 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i10 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i11 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar2 = this.f1674q;
                                                if (eVar2 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i6 = 1;
                                                eVar2.c.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i6;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i7 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i8 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i9 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i10 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i11 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar3 = this.f1674q;
                                                if (eVar3 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i7 = 2;
                                                eVar3.f1610f.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i7;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i72 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i8 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i9 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i10 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i11 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar4 = this.f1674q;
                                                if (eVar4 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i8 = 3;
                                                eVar4.f1607b.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i8;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i72 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i82 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i9 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i10 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i11 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar5 = this.f1674q;
                                                if (eVar5 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i9 = 4;
                                                eVar5.f1609e.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i9;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i72 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i82 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i92 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i10 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i11 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar6 = this.f1674q;
                                                if (eVar6 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i10 = 5;
                                                eVar6.f1606a.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i10;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i72 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i82 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i92 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i102 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i11 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar7 = this.f1674q;
                                                if (eVar7 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i11 = 6;
                                                eVar7.g.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i11;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i72 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i82 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i92 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i102 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i112 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i12 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                c1.e eVar8 = this.f1674q;
                                                if (eVar8 == null) {
                                                    c3.b.h("binding");
                                                    throw null;
                                                }
                                                final int i12 = 7;
                                                eVar8.f1608d.setOnClickListener(new View.OnClickListener(this) { // from class: g1.h

                                                    /* renamed from: d, reason: collision with root package name */
                                                    public final /* synthetic */ TimetableIoActivity f2566d;

                                                    {
                                                        this.f2566d = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i62 = i12;
                                                        TimetableIoActivity timetableIoActivity = this.f2566d;
                                                        switch (i62) {
                                                            case 0:
                                                                int i72 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1675r.m(new String[]{"text/plain", "application/json", "application/octet-stream", "*/*"});
                                                                break;
                                                            case 1:
                                                                int i82 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.t.m(u2.d.f3706a);
                                                                break;
                                                            case 2:
                                                                int i92 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1676s.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 3:
                                                                int i102 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1677u.m(u2.d.f3706a);
                                                                break;
                                                            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                                int i112 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.v.m(new String[]{"application/x-yaml", "text/yaml", "text/plain", "application/octet-stream"});
                                                                break;
                                                            case 5:
                                                                int i122 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1678w.m(u2.d.f3706a);
                                                                break;
                                                            case 6:
                                                                int i13 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.f1679x.m(new String[]{"text/calendar", "application/ics", "text/plain", "application/octet-stream", "*/*"});
                                                                break;
                                                            default:
                                                                int i14 = TimetableIoActivity.f1673y;
                                                                c3.b.e(timetableIoActivity, "this$0");
                                                                timetableIoActivity.startActivity(new Intent(timetableIoActivity, (Class<?>) AiTimetableImportActivity.class));
                                                                break;
                                                        }
                                                    }
                                                });
                                                x();
                                                r();
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        x();
        r();
        s.H(this);
    }

    public final void r() {
        l1.e.f2921a.getClass();
        int c4 = l1.e.c(this);
        c1.e eVar = this.f1674q;
        if (eVar == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button = eVar.f1611h;
        c3.b.d(button, "binding.btnImportWakeup");
        l1.e.b(button, c4);
        c1.e eVar2 = this.f1674q;
        if (eVar2 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button2 = eVar2.f1610f;
        c3.b.d(button2, "binding.btnImportCses");
        l1.e.b(button2, c4);
        c1.e eVar3 = this.f1674q;
        if (eVar3 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button3 = eVar3.f1609e;
        c3.b.d(button3, "binding.btnImportClassIsland");
        l1.e.b(button3, c4);
        c1.e eVar4 = this.f1674q;
        if (eVar4 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button4 = eVar4.g;
        c3.b.d(button4, "binding.btnImportIcs");
        l1.e.b(button4, c4);
        c1.e eVar5 = this.f1674q;
        if (eVar5 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button5 = eVar5.f1608d;
        c3.b.d(button5, "binding.btnImportAi");
        l1.e.b(button5, c4);
        c1.e eVar6 = this.f1674q;
        if (eVar6 == null) {
            c3.b.h("binding");
            throw null;
        }
        MaterialButton materialButton = eVar6.c;
        c3.b.d(materialButton, "binding.btnExportWakeup");
        l1.e.a(materialButton, this);
        c1.e eVar7 = this.f1674q;
        if (eVar7 == null) {
            c3.b.h("binding");
            throw null;
        }
        MaterialButton materialButton2 = eVar7.f1607b;
        c3.b.d(materialButton2, "binding.btnExportCses");
        l1.e.a(materialButton2, this);
        c1.e eVar8 = this.f1674q;
        if (eVar8 == null) {
            c3.b.h("binding");
            throw null;
        }
        MaterialButton materialButton3 = eVar8.f1606a;
        c3.b.d(materialButton3, "binding.btnExportClassIsland");
        l1.e.a(materialButton3, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bd, code lost:
    
        if (c3.b.a(r7, "b") != false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<e1.a> s() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.io.TimetableIoActivity.s():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<e1.a> t(java.util.List<e1.a> r15) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.io.TimetableIoActivity.t(java.util.List):java.util.List");
    }

    public final void u(List<e1.a> list) {
        String str;
        String obj;
        JSONArray jSONArray = new JSONArray();
        for (e1.a aVar : t(list)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("day", aVar.f2375a);
            jSONObject.put("name", aVar.f2376b);
            jSONObject.put("start", aVar.c);
            jSONObject.put("end", aVar.f2377d);
            String str2 = aVar.f2378e;
            if (!i3.g.v(str2)) {
                jSONObject.put("room", str2);
            }
            String str3 = aVar.g;
            if (!i3.g.v(str3)) {
                jSONObject.put("keyword", str3);
            }
            String str4 = aVar.f2379f;
            if (str4 == null || (obj = j.Q(str4).toString()) == null) {
                str = null;
            } else {
                str = obj.toLowerCase(Locale.ROOT);
                c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            String str5 = "a";
            if (!c3.b.a(str, "a")) {
                str5 = "b";
                if (!c3.b.a(str, "b")) {
                    str5 = "all";
                }
            }
            jSONObject.put("weekType", str5);
            List<Integer> list2 = aVar.f2380h;
            if (!list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(((Number) it.next()).intValue());
                }
                jSONObject.put("weeks", jSONArray2);
            }
            jSONArray.put(jSONObject);
        }
        File file = new File(getFilesDir(), "timetable.json");
        String jSONArray3 = jSONArray.toString();
        c3.b.d(jSONArray3, "arr.toString()");
        v2.e.q(file, jSONArray3);
        s.H(this);
    }

    public final void v(String str) {
        new AlertDialog.Builder(this).setTitle("设置学期起始日").setMessage("检测到学期可能从 " + str + " 开始（第1周周一），是否设置为学期起始日？\n\n设置后可按教学周过滤课程显示。").setPositiveButton("设置", new i(2, this, str)).setNegativeButton("暂不设置", (DialogInterface.OnClickListener) null).show();
    }

    public final void w(String str) {
        Toast.makeText(this, str, 0).show();
    }

    public final void x() {
        Object aVar;
        try {
            aVar = Integer.valueOf(s().size());
        } catch (Throwable th) {
            aVar = new c.a(th);
        }
        if (aVar instanceof c.a) {
            aVar = 0;
        }
        int intValue = ((Number) aVar).intValue();
        c1.e eVar = this.f1674q;
        if (eVar == null) {
            c3.b.h("binding");
            throw null;
        }
        eVar.f1612i.setText("本地课表：" + intValue + " 节");
    }
}
