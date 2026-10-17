package com.azuma.syclass.ui.io;

import android.R;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.navigation.s;
import b.f;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import com.google.android.material.button.MaterialButton;
import d.g;
import e1.a;
import i3.c;
import i3.j;
import java.io.File;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;
import u2.c;
import v2.h;
import v2.m;
import y0.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class AiTimetableImportActivity extends g {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f1664x = 0;

    /* renamed from: q, reason: collision with root package name */
    public c1.a f1665q;

    /* renamed from: r, reason: collision with root package name */
    public e f1666r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f1667s = new ArrayList();
    public final ArrayList t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public Uri f1668u;
    public final androidx.activity.result.d v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.activity.result.d f1669w;

    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return v2.e.d(Integer.valueOf(((e1.a) t).f2375a), Integer.valueOf(((e1.a) t3).f2375a));
        }
    }

    public static final class b<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1670a;

        public b(a aVar) {
            this.f1670a = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1670a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).c, ((e1.a) t3).c);
        }
    }

    public static final class c<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1671a;

        public c(b bVar) {
            this.f1671a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1671a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2377d, ((e1.a) t3).f2377d);
        }
    }

    public static final class d<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1672a;

        public d(c cVar) {
            this.f1672a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1672a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2376b, ((e1.a) t3).f2376b);
        }
    }

    public AiTimetableImportActivity() {
        final int i4 = 0;
        this.v = n(new androidx.activity.result.b(this) { // from class: g1.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AiTimetableImportActivity f2549b;

            {
                this.f2549b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                int i5 = i4;
                AiTimetableImportActivity aiTimetableImportActivity = this.f2549b;
                switch (i5) {
                    case 0:
                        List list = (List) obj;
                        int i6 = AiTimetableImportActivity.f1664x;
                        c3.b.e(aiTimetableImportActivity, "this$0");
                        if (!(list == null || list.isEmpty())) {
                            ArrayList arrayList = aiTimetableImportActivity.f1667s;
                            arrayList.clear();
                            c3.b.d(list, "uris");
                            arrayList.addAll(list);
                            aiTimetableImportActivity.A();
                            break;
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        int i7 = AiTimetableImportActivity.f1664x;
                        c3.b.e(aiTimetableImportActivity, "this$0");
                        Uri uri = aiTimetableImportActivity.f1668u;
                        c3.b.d(bool, "success");
                        if (bool.booleanValue() && uri != null) {
                            aiTimetableImportActivity.f1667s.add(uri);
                            aiTimetableImportActivity.A();
                        }
                        aiTimetableImportActivity.f1668u = null;
                        break;
                }
            }
        }, new b.c());
        final int i5 = 1;
        this.f1669w = n(new androidx.activity.result.b(this) { // from class: g1.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AiTimetableImportActivity f2549b;

            {
                this.f2549b = this;
            }

            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                int i52 = i5;
                AiTimetableImportActivity aiTimetableImportActivity = this.f2549b;
                switch (i52) {
                    case 0:
                        List list = (List) obj;
                        int i6 = AiTimetableImportActivity.f1664x;
                        c3.b.e(aiTimetableImportActivity, "this$0");
                        if (!(list == null || list.isEmpty())) {
                            ArrayList arrayList = aiTimetableImportActivity.f1667s;
                            arrayList.clear();
                            c3.b.d(list, "uris");
                            arrayList.addAll(list);
                            aiTimetableImportActivity.A();
                            break;
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        int i7 = AiTimetableImportActivity.f1664x;
                        c3.b.e(aiTimetableImportActivity, "this$0");
                        Uri uri = aiTimetableImportActivity.f1668u;
                        c3.b.d(bool, "success");
                        if (bool.booleanValue() && uri != null) {
                            aiTimetableImportActivity.f1667s.add(uri);
                            aiTimetableImportActivity.A();
                        }
                        aiTimetableImportActivity.f1668u = null;
                        break;
                }
            }
        }, new f());
    }

    public static boolean s(e1.a aVar) {
        int i4 = aVar.f2375a;
        if (!(1 <= i4 && i4 < 8) || !(!i3.g.v(aVar.f2376b))) {
            return false;
        }
        Pattern compile = Pattern.compile("^\\d{2}:\\d{2}$");
        c3.b.d(compile, "compile(pattern)");
        String str = aVar.c;
        c3.b.e(str, "input");
        if (!compile.matcher(str).matches()) {
            return false;
        }
        Pattern compile2 = Pattern.compile("^\\d{2}:\\d{2}$");
        c3.b.d(compile2, "compile(pattern)");
        String str2 = aVar.f2377d;
        c3.b.e(str2, "input");
        return compile2.matcher(str2).matches();
    }

    public static String u(String str) {
        Pattern compile = Pattern.compile("^(\\d{1,2})[:：](\\d{1,2})$");
        c3.b.d(compile, "compile(pattern)");
        String obj = j.Q(str).toString();
        c3.b.e(obj, "input");
        Matcher matcher = compile.matcher(obj);
        c3.b.d(matcher, "nativePattern.matcher(input)");
        i3.c cVar = !matcher.matches() ? null : new i3.c(matcher, obj);
        if (cVar == null) {
            return j.Q(str).toString();
        }
        Integer t = i3.f.t((String) ((c.a) cVar.a()).get(1));
        if (t == null) {
            return j.Q(str).toString();
        }
        int intValue = t.intValue();
        Integer t3 = i3.f.t((String) ((c.a) cVar.a()).get(2));
        if (t3 == null) {
            return j.Q(str).toString();
        }
        int intValue2 = t3.intValue();
        if (intValue >= 0 && intValue < 24) {
            if (intValue2 >= 0 && intValue2 < 60) {
                String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(intValue2)}, 2));
                c3.b.d(format, "format(this, *args)");
                return format;
            }
        }
        return j.Q(str).toString();
    }

    public final void A() {
        c1.a aVar = this.f1665q;
        if (aVar == null) {
            c3.b.h("binding");
            throw null;
        }
        aVar.f1587l.setText("已选择图片：" + this.f1667s.size() + " 张");
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object aVar;
        String str;
        y0.a aVar2;
        super.onCreate(bundle);
        final int i4 = 0;
        View inflate = getLayoutInflater().inflate(2131427356, (ViewGroup) null, false);
        int i5 = 2131230827;
        Button button = (Button) s.t(inflate, 2131230827);
        if (button != null) {
            i5 = 2131230830;
            Button button2 = (Button) s.t(inflate, 2131230830);
            if (button2 != null) {
                i5 = 2131230833;
                MaterialButton materialButton = (MaterialButton) s.t(inflate, 2131230833);
                if (materialButton != null) {
                    i5 = 2131230834;
                    Button button3 = (Button) s.t(inflate, 2131230834);
                    if (button3 != null) {
                        i5 = 2131230839;
                        Button button4 = (Button) s.t(inflate, 2131230839);
                        if (button4 != null) {
                            i5 = 2131230915;
                            EditText editText = (EditText) s.t(inflate, 2131230915);
                            if (editText != null) {
                                i5 = 2131230921;
                                EditText editText2 = (EditText) s.t(inflate, 2131230921);
                                if (editText2 != null) {
                                    i5 = 2131230923;
                                    EditText editText3 = (EditText) s.t(inflate, 2131230923);
                                    if (editText3 != null) {
                                        i5 = 2131230975;
                                        LinearLayout linearLayout = (LinearLayout) s.t(inflate, 2131230975);
                                        if (linearLayout != null) {
                                            i5 = 2131230981;
                                            LinearLayout linearLayout2 = (LinearLayout) s.t(inflate, 2131230981);
                                            if (linearLayout2 != null) {
                                                i5 = 2131231147;
                                                Spinner spinner = (Spinner) s.t(inflate, 2131231147);
                                                if (spinner != null) {
                                                    i5 = 2131231242;
                                                    TextView textView = (TextView) s.t(inflate, 2131231242);
                                                    if (textView != null) {
                                                        i5 = 2131231245;
                                                        TextView textView2 = (TextView) s.t(inflate, 2131231245);
                                                        if (textView2 != null) {
                                                            i5 = 2131231248;
                                                            TextView textView3 = (TextView) s.t(inflate, 2131231248);
                                                            if (textView3 != null) {
                                                                ScrollView scrollView = (ScrollView) inflate;
                                                                this.f1665q = new c1.a(scrollView, button, button2, materialButton, button3, button4, editText, editText2, editText3, linearLayout, linearLayout2, spinner, textView, textView2, textView3);
                                                                setContentView(scrollView);
                                                                e eVar = new e(this);
                                                                this.f1666r = eVar;
                                                                SharedPreferences sharedPreferences = eVar.f3920a;
                                                                String string = sharedPreferences.getString("api_url", "");
                                                                if (string == null) {
                                                                    string = "";
                                                                }
                                                                String string2 = sharedPreferences.getString("token", "");
                                                                if (string2 == null) {
                                                                    string2 = "";
                                                                }
                                                                final int i6 = 1;
                                                                final int i7 = 2;
                                                                if (i3.g.v(string2)) {
                                                                    str = "";
                                                                } else {
                                                                    try {
                                                                        Key key = eVar.a().getKey("VarClassAiVisionToken", null);
                                                                        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                                                                        cipher.init(2, key);
                                                                        List N = j.N(string2, new String[]{"."});
                                                                        ArrayList arrayList = new ArrayList();
                                                                        for (Object obj : N) {
                                                                            if (!i3.g.v((String) obj)) {
                                                                                arrayList.add(obj);
                                                                            }
                                                                        }
                                                                        ArrayList arrayList2 = new ArrayList();
                                                                        Iterator it = arrayList.iterator();
                                                                        while (it.hasNext()) {
                                                                            byte[] doFinal = cipher.doFinal(Base64.decode((String) it.next(), 2));
                                                                            c3.b.d(doFinal, "cipher.doFinal(Base64.de…de(part, Base64.NO_WRAP))");
                                                                            arrayList2.addAll(v2.d.O(doFinal));
                                                                        }
                                                                        aVar = new String(h.y(arrayList2), i3.a.f2744a);
                                                                    } catch (Throwable th) {
                                                                        aVar = new c.a(th);
                                                                    }
                                                                    if (aVar instanceof c.a) {
                                                                        aVar = "";
                                                                    }
                                                                    str = (String) aVar;
                                                                }
                                                                String string3 = sharedPreferences.getString("model", "");
                                                                String str2 = string3 != null ? string3 : "";
                                                                c1.a aVar3 = this.f1665q;
                                                                if (aVar3 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                aVar3.f1582f.setText(string);
                                                                c1.a aVar4 = this.f1665q;
                                                                if (aVar4 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                aVar4.f1583h.setText(str);
                                                                c1.a aVar5 = this.f1665q;
                                                                if (aVar5 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                aVar5.g.setText(str2);
                                                                y0.a[] values = y0.a.values();
                                                                c1.a aVar6 = this.f1665q;
                                                                if (aVar6 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                ArrayList arrayList3 = new ArrayList(values.length);
                                                                for (y0.a aVar7 : values) {
                                                                    arrayList3.add(aVar7.f3911d);
                                                                }
                                                                aVar6.f1586k.setAdapter((SpinnerAdapter) new ArrayAdapter(this, R.layout.simple_spinner_dropdown_item, arrayList3));
                                                                c1.a aVar8 = this.f1665q;
                                                                if (aVar8 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                e eVar2 = this.f1666r;
                                                                if (eVar2 == null) {
                                                                    c3.b.h("configStore");
                                                                    throw null;
                                                                }
                                                                String string4 = eVar2.f3920a.getString("import_mode", null);
                                                                y0.a[] values2 = y0.a.values();
                                                                int length = values2.length;
                                                                int i8 = 0;
                                                                while (true) {
                                                                    if (i8 >= length) {
                                                                        aVar2 = null;
                                                                        break;
                                                                    }
                                                                    aVar2 = values2[i8];
                                                                    if (c3.b.a(aVar2.c, string4)) {
                                                                        break;
                                                                    } else {
                                                                        i8++;
                                                                    }
                                                                }
                                                                if (aVar2 == null) {
                                                                    aVar2 = y0.a.f3909e;
                                                                }
                                                                int length2 = values.length;
                                                                int i9 = 0;
                                                                while (true) {
                                                                    if (i9 >= length2) {
                                                                        i9 = -1;
                                                                        break;
                                                                    } else if (c3.b.a(aVar2, values[i9])) {
                                                                        break;
                                                                    } else {
                                                                        i9++;
                                                                    }
                                                                }
                                                                if (i9 < 0) {
                                                                    i9 = 0;
                                                                }
                                                                aVar8.f1586k.setSelection(i9);
                                                                c1.a aVar9 = this.f1665q;
                                                                if (aVar9 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                aVar9.f1578a.setOnClickListener(new View.OnClickListener(this) { // from class: g1.b

                                                                    /* renamed from: d, reason: collision with root package name */
                                                                    public final /* synthetic */ AiTimetableImportActivity f2550d;

                                                                    {
                                                                        this.f2550d = this;
                                                                    }

                                                                    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
                                                                    @Override // android.view.View.OnClickListener
                                                                    /*
                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                        To view partially-correct add '--show-bad-code' argument
                                                                    */
                                                                    public final void onClick(android.view.View r6) {
                                                                        /*
                                                                            r5 = this;
                                                                            int r6 = r2
                                                                            r0 = 1
                                                                            com.azuma.syclass.ui.io.AiTimetableImportActivity r1 = r5.f2550d
                                                                            java.lang.String r2 = "this$0"
                                                                            switch(r6) {
                                                                                case 0: goto Lcd;
                                                                                case 1: goto L71;
                                                                                case 2: goto L18;
                                                                                case 3: goto Lc;
                                                                                default: goto La;
                                                                            }
                                                                        La:
                                                                            goto Lde
                                                                        Lc:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r0 = 0
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        L18:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            y0.a[] r6 = y0.a.values()
                                                                            c1.a r2 = r1.f1665q
                                                                            r3 = 0
                                                                            if (r2 == 0) goto L6b
                                                                            android.widget.Spinner r2 = r2.f1586k
                                                                            int r2 = r2.getSelectedItemPosition()
                                                                            if (r2 < 0) goto L3b
                                                                            java.lang.String r4 = "<this>"
                                                                            c3.b.e(r6, r4)
                                                                            int r4 = r6.length
                                                                            int r4 = r4 + (-1)
                                                                            if (r2 > r4) goto L3b
                                                                            r6 = r6[r2]
                                                                            goto L3d
                                                                        L3b:
                                                                            y0.a r6 = y0.a.f3909e
                                                                        L3d:
                                                                            y0.a r2 = y0.a.f3910f
                                                                            if (r6 != r2) goto L67
                                                                            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
                                                                            r2.<init>(r1)
                                                                            java.lang.String r4 = "确认使用 AI 自动识别"
                                                                            android.app.AlertDialog$Builder r2 = r2.setTitle(r4)
                                                                            java.lang.String r4 = "AI 自动识别会先判断课表类型，再解析时间和星期。建议使用高智力视觉模型，否则可能导致识别错误。"
                                                                            android.app.AlertDialog$Builder r2 = r2.setMessage(r4)
                                                                            java.lang.String r4 = "取消"
                                                                            android.app.AlertDialog$Builder r2 = r2.setNegativeButton(r4, r3)
                                                                            f1.i r3 = new f1.i
                                                                            r3.<init>(r0, r1, r6)
                                                                            java.lang.String r6 = "继续识别"
                                                                            android.app.AlertDialog$Builder r6 = r2.setPositiveButton(r6, r3)
                                                                            r6.show()
                                                                            goto L6a
                                                                        L67:
                                                                            r1.v(r6)
                                                                        L6a:
                                                                            return
                                                                        L6b:
                                                                            java.lang.String r6 = "binding"
                                                                            c3.b.h(r6)
                                                                            throw r3
                                                                        L71:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.io.File r6 = new java.io.File
                                                                            java.io.File r0 = r1.getFilesDir()
                                                                            java.lang.String r2 = "ai_import_images"
                                                                            r6.<init>(r0, r2)
                                                                            r6.mkdirs()
                                                                            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
                                                                            java.lang.String r2 = "yyyyMMdd_HHmmss"
                                                                            java.util.Locale r3 = java.util.Locale.US
                                                                            r0.<init>(r2, r3)
                                                                            java.util.Date r2 = new java.util.Date
                                                                            r2.<init>()
                                                                            java.lang.String r0 = r0.format(r2)
                                                                            java.io.File r2 = new java.io.File
                                                                            java.lang.String r3 = "course_"
                                                                            java.lang.String r4 = ".jpg"
                                                                            java.lang.String r0 = androidx.fragment.app.u0.g(r3, r0, r4)
                                                                            r2.<init>(r6, r0)
                                                                            java.lang.StringBuilder r6 = new java.lang.StringBuilder
                                                                            r6.<init>()
                                                                            java.lang.String r0 = r1.getPackageName()
                                                                            r6.append(r0)
                                                                            java.lang.String r0 = ".fileprovider"
                                                                            r6.append(r0)
                                                                            java.lang.String r6 = r6.toString()
                                                                            androidx.core.content.FileProvider$a r6 = androidx.core.content.FileProvider.a(r1, r6)
                                                                            android.net.Uri r6 = r6.b(r2)
                                                                            java.lang.String r0 = "getUriForFile(this, \"${p…ame}.fileprovider\", file)"
                                                                            c3.b.d(r6, r0)
                                                                            r1.f1668u = r6
                                                                            androidx.activity.result.d r0 = r1.f1669w
                                                                            r0.m(r6)
                                                                            return
                                                                        Lcd:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.lang.String r6 = "image/*"
                                                                            java.lang.String[] r6 = new java.lang.String[]{r6}
                                                                            androidx.activity.result.d r0 = r1.v
                                                                            r0.m(r6)
                                                                            return
                                                                        Lde:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        */
                                                                        throw new UnsupportedOperationException("Method not decompiled: g1.b.onClick(android.view.View):void");
                                                                    }
                                                                });
                                                                c1.a aVar10 = this.f1665q;
                                                                if (aVar10 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                aVar10.f1581e.setOnClickListener(new View.OnClickListener(this) { // from class: g1.b

                                                                    /* renamed from: d, reason: collision with root package name */
                                                                    public final /* synthetic */ AiTimetableImportActivity f2550d;

                                                                    {
                                                                        this.f2550d = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        /*
                                                                            this = this;
                                                                            int r6 = r2
                                                                            r0 = 1
                                                                            com.azuma.syclass.ui.io.AiTimetableImportActivity r1 = r5.f2550d
                                                                            java.lang.String r2 = "this$0"
                                                                            switch(r6) {
                                                                                case 0: goto Lcd;
                                                                                case 1: goto L71;
                                                                                case 2: goto L18;
                                                                                case 3: goto Lc;
                                                                                default: goto La;
                                                                            }
                                                                        La:
                                                                            goto Lde
                                                                        Lc:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r0 = 0
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        L18:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            y0.a[] r6 = y0.a.values()
                                                                            c1.a r2 = r1.f1665q
                                                                            r3 = 0
                                                                            if (r2 == 0) goto L6b
                                                                            android.widget.Spinner r2 = r2.f1586k
                                                                            int r2 = r2.getSelectedItemPosition()
                                                                            if (r2 < 0) goto L3b
                                                                            java.lang.String r4 = "<this>"
                                                                            c3.b.e(r6, r4)
                                                                            int r4 = r6.length
                                                                            int r4 = r4 + (-1)
                                                                            if (r2 > r4) goto L3b
                                                                            r6 = r6[r2]
                                                                            goto L3d
                                                                        L3b:
                                                                            y0.a r6 = y0.a.f3909e
                                                                        L3d:
                                                                            y0.a r2 = y0.a.f3910f
                                                                            if (r6 != r2) goto L67
                                                                            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
                                                                            r2.<init>(r1)
                                                                            java.lang.String r4 = "确认使用 AI 自动识别"
                                                                            android.app.AlertDialog$Builder r2 = r2.setTitle(r4)
                                                                            java.lang.String r4 = "AI 自动识别会先判断课表类型，再解析时间和星期。建议使用高智力视觉模型，否则可能导致识别错误。"
                                                                            android.app.AlertDialog$Builder r2 = r2.setMessage(r4)
                                                                            java.lang.String r4 = "取消"
                                                                            android.app.AlertDialog$Builder r2 = r2.setNegativeButton(r4, r3)
                                                                            f1.i r3 = new f1.i
                                                                            r3.<init>(r0, r1, r6)
                                                                            java.lang.String r6 = "继续识别"
                                                                            android.app.AlertDialog$Builder r6 = r2.setPositiveButton(r6, r3)
                                                                            r6.show()
                                                                            goto L6a
                                                                        L67:
                                                                            r1.v(r6)
                                                                        L6a:
                                                                            return
                                                                        L6b:
                                                                            java.lang.String r6 = "binding"
                                                                            c3.b.h(r6)
                                                                            throw r3
                                                                        L71:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.io.File r6 = new java.io.File
                                                                            java.io.File r0 = r1.getFilesDir()
                                                                            java.lang.String r2 = "ai_import_images"
                                                                            r6.<init>(r0, r2)
                                                                            r6.mkdirs()
                                                                            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
                                                                            java.lang.String r2 = "yyyyMMdd_HHmmss"
                                                                            java.util.Locale r3 = java.util.Locale.US
                                                                            r0.<init>(r2, r3)
                                                                            java.util.Date r2 = new java.util.Date
                                                                            r2.<init>()
                                                                            java.lang.String r0 = r0.format(r2)
                                                                            java.io.File r2 = new java.io.File
                                                                            java.lang.String r3 = "course_"
                                                                            java.lang.String r4 = ".jpg"
                                                                            java.lang.String r0 = androidx.fragment.app.u0.g(r3, r0, r4)
                                                                            r2.<init>(r6, r0)
                                                                            java.lang.StringBuilder r6 = new java.lang.StringBuilder
                                                                            r6.<init>()
                                                                            java.lang.String r0 = r1.getPackageName()
                                                                            r6.append(r0)
                                                                            java.lang.String r0 = ".fileprovider"
                                                                            r6.append(r0)
                                                                            java.lang.String r6 = r6.toString()
                                                                            androidx.core.content.FileProvider$a r6 = androidx.core.content.FileProvider.a(r1, r6)
                                                                            android.net.Uri r6 = r6.b(r2)
                                                                            java.lang.String r0 = "getUriForFile(this, \"${p…ame}.fileprovider\", file)"
                                                                            c3.b.d(r6, r0)
                                                                            r1.f1668u = r6
                                                                            androidx.activity.result.d r0 = r1.f1669w
                                                                            r0.m(r6)
                                                                            return
                                                                        Lcd:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.lang.String r6 = "image/*"
                                                                            java.lang.String[] r6 = new java.lang.String[]{r6}
                                                                            androidx.activity.result.d r0 = r1.v
                                                                            r0.m(r6)
                                                                            return
                                                                        Lde:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        */
                                                                        throw new UnsupportedOperationException("Method not decompiled: g1.b.onClick(android.view.View):void");
                                                                    }
                                                                });
                                                                c1.a aVar11 = this.f1665q;
                                                                if (aVar11 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                aVar11.f1579b.setOnClickListener(new View.OnClickListener(this) { // from class: g1.b

                                                                    /* renamed from: d, reason: collision with root package name */
                                                                    public final /* synthetic */ AiTimetableImportActivity f2550d;

                                                                    {
                                                                        this.f2550d = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        /*
                                                                            this = this;
                                                                            int r6 = r2
                                                                            r0 = 1
                                                                            com.azuma.syclass.ui.io.AiTimetableImportActivity r1 = r5.f2550d
                                                                            java.lang.String r2 = "this$0"
                                                                            switch(r6) {
                                                                                case 0: goto Lcd;
                                                                                case 1: goto L71;
                                                                                case 2: goto L18;
                                                                                case 3: goto Lc;
                                                                                default: goto La;
                                                                            }
                                                                        La:
                                                                            goto Lde
                                                                        Lc:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r0 = 0
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        L18:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            y0.a[] r6 = y0.a.values()
                                                                            c1.a r2 = r1.f1665q
                                                                            r3 = 0
                                                                            if (r2 == 0) goto L6b
                                                                            android.widget.Spinner r2 = r2.f1586k
                                                                            int r2 = r2.getSelectedItemPosition()
                                                                            if (r2 < 0) goto L3b
                                                                            java.lang.String r4 = "<this>"
                                                                            c3.b.e(r6, r4)
                                                                            int r4 = r6.length
                                                                            int r4 = r4 + (-1)
                                                                            if (r2 > r4) goto L3b
                                                                            r6 = r6[r2]
                                                                            goto L3d
                                                                        L3b:
                                                                            y0.a r6 = y0.a.f3909e
                                                                        L3d:
                                                                            y0.a r2 = y0.a.f3910f
                                                                            if (r6 != r2) goto L67
                                                                            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
                                                                            r2.<init>(r1)
                                                                            java.lang.String r4 = "确认使用 AI 自动识别"
                                                                            android.app.AlertDialog$Builder r2 = r2.setTitle(r4)
                                                                            java.lang.String r4 = "AI 自动识别会先判断课表类型，再解析时间和星期。建议使用高智力视觉模型，否则可能导致识别错误。"
                                                                            android.app.AlertDialog$Builder r2 = r2.setMessage(r4)
                                                                            java.lang.String r4 = "取消"
                                                                            android.app.AlertDialog$Builder r2 = r2.setNegativeButton(r4, r3)
                                                                            f1.i r3 = new f1.i
                                                                            r3.<init>(r0, r1, r6)
                                                                            java.lang.String r6 = "继续识别"
                                                                            android.app.AlertDialog$Builder r6 = r2.setPositiveButton(r6, r3)
                                                                            r6.show()
                                                                            goto L6a
                                                                        L67:
                                                                            r1.v(r6)
                                                                        L6a:
                                                                            return
                                                                        L6b:
                                                                            java.lang.String r6 = "binding"
                                                                            c3.b.h(r6)
                                                                            throw r3
                                                                        L71:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.io.File r6 = new java.io.File
                                                                            java.io.File r0 = r1.getFilesDir()
                                                                            java.lang.String r2 = "ai_import_images"
                                                                            r6.<init>(r0, r2)
                                                                            r6.mkdirs()
                                                                            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
                                                                            java.lang.String r2 = "yyyyMMdd_HHmmss"
                                                                            java.util.Locale r3 = java.util.Locale.US
                                                                            r0.<init>(r2, r3)
                                                                            java.util.Date r2 = new java.util.Date
                                                                            r2.<init>()
                                                                            java.lang.String r0 = r0.format(r2)
                                                                            java.io.File r2 = new java.io.File
                                                                            java.lang.String r3 = "course_"
                                                                            java.lang.String r4 = ".jpg"
                                                                            java.lang.String r0 = androidx.fragment.app.u0.g(r3, r0, r4)
                                                                            r2.<init>(r6, r0)
                                                                            java.lang.StringBuilder r6 = new java.lang.StringBuilder
                                                                            r6.<init>()
                                                                            java.lang.String r0 = r1.getPackageName()
                                                                            r6.append(r0)
                                                                            java.lang.String r0 = ".fileprovider"
                                                                            r6.append(r0)
                                                                            java.lang.String r6 = r6.toString()
                                                                            androidx.core.content.FileProvider$a r6 = androidx.core.content.FileProvider.a(r1, r6)
                                                                            android.net.Uri r6 = r6.b(r2)
                                                                            java.lang.String r0 = "getUriForFile(this, \"${p…ame}.fileprovider\", file)"
                                                                            c3.b.d(r6, r0)
                                                                            r1.f1668u = r6
                                                                            androidx.activity.result.d r0 = r1.f1669w
                                                                            r0.m(r6)
                                                                            return
                                                                        Lcd:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.lang.String r6 = "image/*"
                                                                            java.lang.String[] r6 = new java.lang.String[]{r6}
                                                                            androidx.activity.result.d r0 = r1.v
                                                                            r0.m(r6)
                                                                            return
                                                                        Lde:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        */
                                                                        throw new UnsupportedOperationException("Method not decompiled: g1.b.onClick(android.view.View):void");
                                                                    }
                                                                });
                                                                c1.a aVar12 = this.f1665q;
                                                                if (aVar12 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                final int i10 = 3;
                                                                aVar12.f1580d.setOnClickListener(new View.OnClickListener(this) { // from class: g1.b

                                                                    /* renamed from: d, reason: collision with root package name */
                                                                    public final /* synthetic */ AiTimetableImportActivity f2550d;

                                                                    {
                                                                        this.f2550d = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        /*
                                                                            this = this;
                                                                            int r6 = r2
                                                                            r0 = 1
                                                                            com.azuma.syclass.ui.io.AiTimetableImportActivity r1 = r5.f2550d
                                                                            java.lang.String r2 = "this$0"
                                                                            switch(r6) {
                                                                                case 0: goto Lcd;
                                                                                case 1: goto L71;
                                                                                case 2: goto L18;
                                                                                case 3: goto Lc;
                                                                                default: goto La;
                                                                            }
                                                                        La:
                                                                            goto Lde
                                                                        Lc:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r0 = 0
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        L18:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            y0.a[] r6 = y0.a.values()
                                                                            c1.a r2 = r1.f1665q
                                                                            r3 = 0
                                                                            if (r2 == 0) goto L6b
                                                                            android.widget.Spinner r2 = r2.f1586k
                                                                            int r2 = r2.getSelectedItemPosition()
                                                                            if (r2 < 0) goto L3b
                                                                            java.lang.String r4 = "<this>"
                                                                            c3.b.e(r6, r4)
                                                                            int r4 = r6.length
                                                                            int r4 = r4 + (-1)
                                                                            if (r2 > r4) goto L3b
                                                                            r6 = r6[r2]
                                                                            goto L3d
                                                                        L3b:
                                                                            y0.a r6 = y0.a.f3909e
                                                                        L3d:
                                                                            y0.a r2 = y0.a.f3910f
                                                                            if (r6 != r2) goto L67
                                                                            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
                                                                            r2.<init>(r1)
                                                                            java.lang.String r4 = "确认使用 AI 自动识别"
                                                                            android.app.AlertDialog$Builder r2 = r2.setTitle(r4)
                                                                            java.lang.String r4 = "AI 自动识别会先判断课表类型，再解析时间和星期。建议使用高智力视觉模型，否则可能导致识别错误。"
                                                                            android.app.AlertDialog$Builder r2 = r2.setMessage(r4)
                                                                            java.lang.String r4 = "取消"
                                                                            android.app.AlertDialog$Builder r2 = r2.setNegativeButton(r4, r3)
                                                                            f1.i r3 = new f1.i
                                                                            r3.<init>(r0, r1, r6)
                                                                            java.lang.String r6 = "继续识别"
                                                                            android.app.AlertDialog$Builder r6 = r2.setPositiveButton(r6, r3)
                                                                            r6.show()
                                                                            goto L6a
                                                                        L67:
                                                                            r1.v(r6)
                                                                        L6a:
                                                                            return
                                                                        L6b:
                                                                            java.lang.String r6 = "binding"
                                                                            c3.b.h(r6)
                                                                            throw r3
                                                                        L71:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.io.File r6 = new java.io.File
                                                                            java.io.File r0 = r1.getFilesDir()
                                                                            java.lang.String r2 = "ai_import_images"
                                                                            r6.<init>(r0, r2)
                                                                            r6.mkdirs()
                                                                            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
                                                                            java.lang.String r2 = "yyyyMMdd_HHmmss"
                                                                            java.util.Locale r3 = java.util.Locale.US
                                                                            r0.<init>(r2, r3)
                                                                            java.util.Date r2 = new java.util.Date
                                                                            r2.<init>()
                                                                            java.lang.String r0 = r0.format(r2)
                                                                            java.io.File r2 = new java.io.File
                                                                            java.lang.String r3 = "course_"
                                                                            java.lang.String r4 = ".jpg"
                                                                            java.lang.String r0 = androidx.fragment.app.u0.g(r3, r0, r4)
                                                                            r2.<init>(r6, r0)
                                                                            java.lang.StringBuilder r6 = new java.lang.StringBuilder
                                                                            r6.<init>()
                                                                            java.lang.String r0 = r1.getPackageName()
                                                                            r6.append(r0)
                                                                            java.lang.String r0 = ".fileprovider"
                                                                            r6.append(r0)
                                                                            java.lang.String r6 = r6.toString()
                                                                            androidx.core.content.FileProvider$a r6 = androidx.core.content.FileProvider.a(r1, r6)
                                                                            android.net.Uri r6 = r6.b(r2)
                                                                            java.lang.String r0 = "getUriForFile(this, \"${p…ame}.fileprovider\", file)"
                                                                            c3.b.d(r6, r0)
                                                                            r1.f1668u = r6
                                                                            androidx.activity.result.d r0 = r1.f1669w
                                                                            r0.m(r6)
                                                                            return
                                                                        Lcd:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.lang.String r6 = "image/*"
                                                                            java.lang.String[] r6 = new java.lang.String[]{r6}
                                                                            androidx.activity.result.d r0 = r1.v
                                                                            r0.m(r6)
                                                                            return
                                                                        Lde:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        */
                                                                        throw new UnsupportedOperationException("Method not decompiled: g1.b.onClick(android.view.View):void");
                                                                    }
                                                                });
                                                                c1.a aVar13 = this.f1665q;
                                                                if (aVar13 == null) {
                                                                    c3.b.h("binding");
                                                                    throw null;
                                                                }
                                                                final int i11 = 4;
                                                                aVar13.c.setOnClickListener(new View.OnClickListener(this) { // from class: g1.b

                                                                    /* renamed from: d, reason: collision with root package name */
                                                                    public final /* synthetic */ AiTimetableImportActivity f2550d;

                                                                    {
                                                                        this.f2550d = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        /*
                                                                            this = this;
                                                                            int r6 = r2
                                                                            r0 = 1
                                                                            com.azuma.syclass.ui.io.AiTimetableImportActivity r1 = r5.f2550d
                                                                            java.lang.String r2 = "this$0"
                                                                            switch(r6) {
                                                                                case 0: goto Lcd;
                                                                                case 1: goto L71;
                                                                                case 2: goto L18;
                                                                                case 3: goto Lc;
                                                                                default: goto La;
                                                                            }
                                                                        La:
                                                                            goto Lde
                                                                        Lc:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r0 = 0
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        L18:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            y0.a[] r6 = y0.a.values()
                                                                            c1.a r2 = r1.f1665q
                                                                            r3 = 0
                                                                            if (r2 == 0) goto L6b
                                                                            android.widget.Spinner r2 = r2.f1586k
                                                                            int r2 = r2.getSelectedItemPosition()
                                                                            if (r2 < 0) goto L3b
                                                                            java.lang.String r4 = "<this>"
                                                                            c3.b.e(r6, r4)
                                                                            int r4 = r6.length
                                                                            int r4 = r4 + (-1)
                                                                            if (r2 > r4) goto L3b
                                                                            r6 = r6[r2]
                                                                            goto L3d
                                                                        L3b:
                                                                            y0.a r6 = y0.a.f3909e
                                                                        L3d:
                                                                            y0.a r2 = y0.a.f3910f
                                                                            if (r6 != r2) goto L67
                                                                            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
                                                                            r2.<init>(r1)
                                                                            java.lang.String r4 = "确认使用 AI 自动识别"
                                                                            android.app.AlertDialog$Builder r2 = r2.setTitle(r4)
                                                                            java.lang.String r4 = "AI 自动识别会先判断课表类型，再解析时间和星期。建议使用高智力视觉模型，否则可能导致识别错误。"
                                                                            android.app.AlertDialog$Builder r2 = r2.setMessage(r4)
                                                                            java.lang.String r4 = "取消"
                                                                            android.app.AlertDialog$Builder r2 = r2.setNegativeButton(r4, r3)
                                                                            f1.i r3 = new f1.i
                                                                            r3.<init>(r0, r1, r6)
                                                                            java.lang.String r6 = "继续识别"
                                                                            android.app.AlertDialog$Builder r6 = r2.setPositiveButton(r6, r3)
                                                                            r6.show()
                                                                            goto L6a
                                                                        L67:
                                                                            r1.v(r6)
                                                                        L6a:
                                                                            return
                                                                        L6b:
                                                                            java.lang.String r6 = "binding"
                                                                            c3.b.h(r6)
                                                                            throw r3
                                                                        L71:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.io.File r6 = new java.io.File
                                                                            java.io.File r0 = r1.getFilesDir()
                                                                            java.lang.String r2 = "ai_import_images"
                                                                            r6.<init>(r0, r2)
                                                                            r6.mkdirs()
                                                                            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
                                                                            java.lang.String r2 = "yyyyMMdd_HHmmss"
                                                                            java.util.Locale r3 = java.util.Locale.US
                                                                            r0.<init>(r2, r3)
                                                                            java.util.Date r2 = new java.util.Date
                                                                            r2.<init>()
                                                                            java.lang.String r0 = r0.format(r2)
                                                                            java.io.File r2 = new java.io.File
                                                                            java.lang.String r3 = "course_"
                                                                            java.lang.String r4 = ".jpg"
                                                                            java.lang.String r0 = androidx.fragment.app.u0.g(r3, r0, r4)
                                                                            r2.<init>(r6, r0)
                                                                            java.lang.StringBuilder r6 = new java.lang.StringBuilder
                                                                            r6.<init>()
                                                                            java.lang.String r0 = r1.getPackageName()
                                                                            r6.append(r0)
                                                                            java.lang.String r0 = ".fileprovider"
                                                                            r6.append(r0)
                                                                            java.lang.String r6 = r6.toString()
                                                                            androidx.core.content.FileProvider$a r6 = androidx.core.content.FileProvider.a(r1, r6)
                                                                            android.net.Uri r6 = r6.b(r2)
                                                                            java.lang.String r0 = "getUriForFile(this, \"${p…ame}.fileprovider\", file)"
                                                                            c3.b.d(r6, r0)
                                                                            r1.f1668u = r6
                                                                            androidx.activity.result.d r0 = r1.f1669w
                                                                            r0.m(r6)
                                                                            return
                                                                        Lcd:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.lang.String r6 = "image/*"
                                                                            java.lang.String[] r6 = new java.lang.String[]{r6}
                                                                            androidx.activity.result.d r0 = r1.v
                                                                            r0.m(r6)
                                                                            return
                                                                        Lde:
                                                                            int r6 = com.azuma.syclass.ui.io.AiTimetableImportActivity.f1664x
                                                                            c3.b.e(r1, r2)
                                                                            java.util.ArrayList r6 = r1.t
                                                                            r1.x(r6, r0)
                                                                            return
                                                                        */
                                                                        throw new UnsupportedOperationException("Method not decompiled: g1.b.onClick(android.view.View):void");
                                                                    }
                                                                });
                                                                r();
                                                                A();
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        r();
    }

    public final void r() {
        l1.e.f2921a.getClass();
        int c4 = l1.e.c(this);
        c1.a aVar = this.f1665q;
        if (aVar == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button = aVar.f1578a;
        c3.b.d(button, "binding.btnPickImages");
        l1.e.b(button, c4);
        c1.a aVar2 = this.f1665q;
        if (aVar2 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button2 = aVar2.f1581e;
        c3.b.d(button2, "binding.btnTakePhoto");
        l1.e.b(button2, c4);
        c1.a aVar3 = this.f1665q;
        if (aVar3 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button3 = aVar3.f1579b;
        c3.b.d(button3, "binding.btnRecognize");
        l1.e.b(button3, c4);
        c1.a aVar4 = this.f1665q;
        if (aVar4 == null) {
            c3.b.h("binding");
            throw null;
        }
        Button button4 = aVar4.f1580d;
        c3.b.d(button4, "binding.btnSaveOverwrite");
        l1.e.b(button4, c4);
        c1.a aVar5 = this.f1665q;
        if (aVar5 == null) {
            c3.b.h("binding");
            throw null;
        }
        MaterialButton materialButton = aVar5.c;
        c3.b.d(materialButton, "binding.btnSaveMerge");
        l1.e.a(materialButton, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<e1.a> t(java.util.List<e1.a> r15) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.io.AiTimetableImportActivity.t(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(y0.a r25) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.io.AiTimetableImportActivity.v(y0.a):void");
    }

    public final void w() {
        String str;
        String str2;
        String obj;
        c1.a aVar = this.f1665q;
        if (aVar == null) {
            c3.b.h("binding");
            throw null;
        }
        StringBuilder sb = new StringBuilder("识别结果：");
        ArrayList arrayList = this.t;
        sb.append(arrayList.size());
        sb.append(" 节");
        aVar.f1588m.setText(sb.toString());
        c1.a aVar2 = this.f1665q;
        if (aVar2 == null) {
            c3.b.h("binding");
            throw null;
        }
        aVar2.f1584i.removeAllViews();
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            e1.a aVar3 = (e1.a) next;
            LayoutInflater from = LayoutInflater.from(this);
            c1.a aVar4 = this.f1665q;
            if (aVar4 == null) {
                c3.b.h("binding");
                throw null;
            }
            View inflate = from.inflate(2131427386, (ViewGroup) aVar4.f1584i, false);
            ((TextView) inflate.findViewById(2131231224)).setText(aVar3.b());
            TextView textView = (TextView) inflate.findViewById(2131231223);
            List<Integer> list = aVar3.f2380h;
            int i6 = 1;
            if (!list.isEmpty()) {
                str2 = a.C0037a.a(list);
            } else {
                String str3 = aVar3.f2379f;
                if (str3 == null || (obj = j.Q(str3).toString()) == null) {
                    str = null;
                } else {
                    str = obj.toLowerCase(Locale.ROOT);
                    c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                String str4 = c3.b.a(str, "a") ? "a" : c3.b.a(str, "b") ? "b" : "all";
                str2 = c3.b.a(str4, "a") ? "A周" : c3.b.a(str4, "b") ? "B周" : "全周";
            }
            textView.setText("周" + aVar3.f2375a + "  " + aVar3.c + " - " + aVar3.f2377d + "  " + str2);
            inflate.setOnClickListener(new f1.e(i4, i6, this));
            c1.a aVar5 = this.f1665q;
            if (aVar5 == null) {
                c3.b.h("binding");
                throw null;
            }
            aVar5.f1584i.addView(inflate);
            i4 = i5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(ArrayList arrayList, boolean z3) {
        String str;
        String str2;
        String str3;
        ArrayList arrayList2;
        String str4;
        String str5;
        String str6;
        String obj;
        JSONArray jSONArray;
        int i4;
        String str7;
        String str8;
        List<e1.a> list;
        String str9;
        String str10;
        String str11;
        ArrayList arrayList3;
        String obj2;
        AiTimetableImportActivity aiTimetableImportActivity = this;
        String str12 = "keyword";
        String str13 = "all";
        String str14 = "room";
        String str15 = "name";
        if (z3) {
            File file = new File(getFilesDir(), "timetable.json");
            boolean exists = file.exists();
            List<e1.a> list2 = v2.j.c;
            if (exists) {
                String m4 = v2.e.m(file);
                if (!i3.g.v(m4)) {
                    JSONArray jSONArray2 = new JSONArray(m4);
                    ArrayList arrayList4 = new ArrayList();
                    str = "timetable.json";
                    int length = jSONArray2.length();
                    int i5 = 0;
                    while (i5 < length) {
                        int i6 = length;
                        JSONObject optJSONObject = jSONArray2.optJSONObject(i5);
                        if (optJSONObject == null) {
                            i4 = i5;
                            arrayList3 = arrayList4;
                            jSONArray = jSONArray2;
                            str8 = str14;
                            str7 = str15;
                        } else {
                            jSONArray = jSONArray2;
                            i4 = i5;
                            String optString = optJSONObject.optString(str15, "");
                            str7 = str15;
                            String optString2 = optJSONObject.optString(str14, "");
                            str8 = str14;
                            c3.b.d(optString2, "rawRoom");
                            boolean v = i3.g.v(optString2);
                            ArrayList arrayList5 = arrayList4;
                            c3.b.d(optString, "rawName");
                            u2.b c4 = v ? a.C0037a.c(optString) : new u2.b(j.Q(optString).toString(), j.Q(optString2).toString());
                            String str16 = (String) c4.c;
                            String str17 = (String) c4.f3705d;
                            JSONArray optJSONArray = optJSONObject.optJSONArray("weeks");
                            if (optJSONArray != null) {
                                f3.c p4 = v2.e.p(0, optJSONArray.length());
                                ArrayList arrayList6 = new ArrayList();
                                Iterator<Integer> it = p4.iterator();
                                while (((f3.b) it).f2471e) {
                                    Integer valueOf = Integer.valueOf(optJSONArray.optInt(((m) it).nextInt()));
                                    if (!(valueOf.intValue() > 0)) {
                                        valueOf = null;
                                    }
                                    if (valueOf != null) {
                                        arrayList6.add(valueOf);
                                    }
                                }
                                list = arrayList6;
                            } else {
                                list = list2;
                            }
                            int optInt = optJSONObject.optInt("day", 0);
                            String optString3 = optJSONObject.optString("start", "");
                            c3.b.d(optString3, "obj.optString(\"start\", \"\")");
                            String obj3 = j.Q(optString3).toString();
                            String optString4 = optJSONObject.optString("end", "");
                            c3.b.d(optString4, "obj.optString(\"end\", \"\")");
                            String obj4 = j.Q(optString4).toString();
                            String optString5 = optJSONObject.optString("weekType", "all");
                            if (optString5 == null || (obj2 = j.Q(optString5).toString()) == null) {
                                str9 = null;
                            } else {
                                str9 = obj2.toLowerCase(Locale.ROOT);
                                c3.b.d(str9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            }
                            if (c3.b.a(str9, "a")) {
                                str11 = "a";
                            } else if (c3.b.a(str9, "b")) {
                                str11 = "b";
                            } else {
                                str10 = "all";
                                String optString6 = optJSONObject.optString("keyword", "");
                                c3.b.d(optString6, "obj.optString(\"keyword\", \"\")");
                                e1.a aVar = new e1.a(optInt, str16, obj3, obj4, str17, str10, j.Q(optString6).toString(), list);
                                arrayList3 = arrayList5;
                                arrayList3.add(aVar);
                            }
                            str10 = str11;
                            String optString62 = optJSONObject.optString("keyword", "");
                            c3.b.d(optString62, "obj.optString(\"keyword\", \"\")");
                            e1.a aVar2 = new e1.a(optInt, str16, obj3, obj4, str17, str10, j.Q(optString62).toString(), list);
                            arrayList3 = arrayList5;
                            arrayList3.add(aVar2);
                        }
                        i5 = i4 + 1;
                        arrayList4 = arrayList3;
                        length = i6;
                        jSONArray2 = jSONArray;
                        str15 = str7;
                        str14 = str8;
                    }
                    aiTimetableImportActivity = this;
                    str2 = str14;
                    str3 = str15;
                    list2 = aiTimetableImportActivity.t(arrayList4);
                    List<e1.a> list3 = list2;
                    c3.b.e(arrayList, "elements");
                    arrayList2 = new ArrayList(arrayList.size() + list3.size());
                    arrayList2.addAll(list3);
                    arrayList2.addAll(arrayList);
                }
            }
            str = "timetable.json";
            str2 = "room";
            str3 = "name";
            List<e1.a> list32 = list2;
            c3.b.e(arrayList, "elements");
            arrayList2 = new ArrayList(arrayList.size() + list32.size());
            arrayList2.addAll(list32);
            arrayList2.addAll(arrayList);
        } else {
            str = "timetable.json";
            str2 = "room";
            str3 = "name";
            arrayList2 = arrayList;
        }
        List<e1.a> t = aiTimetableImportActivity.t(arrayList2);
        if (t.isEmpty()) {
            str4 = "没有可保存的课程";
        } else {
            JSONArray jSONArray3 = new JSONArray();
            Iterator it2 = t.iterator();
            while (it2.hasNext()) {
                e1.a aVar3 = (e1.a) it2.next();
                JSONObject jSONObject = new JSONObject();
                Iterator it3 = it2;
                jSONObject.put("day", aVar3.f2375a);
                String str18 = str13;
                jSONObject.put(str3, aVar3.f2376b);
                jSONObject.put("start", aVar3.c);
                jSONObject.put("end", aVar3.f2377d);
                String str19 = aVar3.f2378e;
                String str20 = str2;
                if (!i3.g.v(str19)) {
                    jSONObject.put(str20, str19);
                }
                String str21 = aVar3.g;
                if (!i3.g.v(str21)) {
                    jSONObject.put(str12, str21);
                }
                String str22 = aVar3.f2379f;
                if (str22 == null || (obj = j.Q(str22).toString()) == null) {
                    str5 = str12;
                    str6 = null;
                } else {
                    str5 = str12;
                    str6 = obj.toLowerCase(Locale.ROOT);
                    c3.b.d(str6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                jSONObject.put("weekType", c3.b.a(str6, "a") ? "a" : c3.b.a(str6, "b") ? "b" : str18);
                List<Integer> list4 = aVar3.f2380h;
                if (!list4.isEmpty()) {
                    JSONArray jSONArray4 = new JSONArray();
                    Iterator<T> it4 = list4.iterator();
                    while (it4.hasNext()) {
                        jSONArray4.put(((Number) it4.next()).intValue());
                    }
                    jSONObject.put("weeks", jSONArray4);
                }
                jSONArray3.put(jSONObject);
                it2 = it3;
                str2 = str20;
                str13 = str18;
                str12 = str5;
            }
            File file2 = new File(getFilesDir(), str);
            String jSONArray5 = jSONArray3.toString();
            c3.b.d(jSONArray5, "arr.toString()");
            v2.e.q(file2, jSONArray5);
            s.H(this);
            c1.a aVar4 = aiTimetableImportActivity.f1665q;
            if (aVar4 == null) {
                c3.b.h("binding");
                throw null;
            }
            aVar4.f1589n.setText("状态：保存成功，共 " + t.size() + " 节");
            str4 = "AI 课程表已保存";
        }
        aiTimetableImportActivity.z(str4);
    }

    public final void y(boolean z3) {
        c1.a aVar = this.f1665q;
        if (aVar == null) {
            c3.b.h("binding");
            throw null;
        }
        aVar.f1579b.setEnabled(!z3);
        c1.a aVar2 = this.f1665q;
        if (aVar2 == null) {
            c3.b.h("binding");
            throw null;
        }
        aVar2.f1578a.setEnabled(!z3);
        c1.a aVar3 = this.f1665q;
        if (aVar3 == null) {
            c3.b.h("binding");
            throw null;
        }
        aVar3.f1581e.setEnabled(!z3);
        c1.a aVar4 = this.f1665q;
        if (aVar4 != null) {
            aVar4.f1579b.setText(z3 ? "识别中..." : "开始识别");
        } else {
            c3.b.h("binding");
            throw null;
        }
    }

    public final void z(String str) {
        Toast.makeText(this, str, 0).show();
    }
}
