package com.azuma.syclass.ui.settings;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.n;
import androidx.fragment.app.q;
import androidx.fragment.app.u0;
import androidx.navigation.s;
import c1.h;
import c3.b;
import com.azuma.syclass.MainActivity;
import com.azuma.syclass.ui.settings.SettingsFragment;
import com.google.android.material.button.MaterialButton;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import h1.a;
import h3.g;
import j1.c;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import l1.h;
import org.json.JSONObject;
import org.yaml.snakeyaml.emitter.Emitter;
import v2.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class SettingsFragment extends n {

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f1711e0 = 0;
    public h U;
    public int V;
    public long W;
    public String Y;
    public boolean Z;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f1713b0;

    /* renamed from: d0, reason: collision with root package name */
    public AlertDialog f1715d0;
    public final long X = 3000;

    /* renamed from: a0, reason: collision with root package name */
    public final long f1712a0 = 10000;

    /* renamed from: c0, reason: collision with root package name */
    public final a f1714c0 = new a(1, this);

    public static String U() {
        StringBuilder sb = new StringBuilder("=== 系统信息 ===\n应用版本：1.6.0 (6)\n");
        sb.append("设备型号：" + Build.MODEL);
        sb.append('\n');
        sb.append("系统版本：Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ')');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("设备制造商：");
        sb2.append(Build.MANUFACTURER);
        sb.append(sb2.toString());
        sb.append('\n');
        sb.append("设备品牌：" + Build.BRAND);
        sb.append('\n');
        sb.append("导出时间：" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        sb.append("\n\n");
        String sb3 = sb.toString();
        b.d(sb3, "sb.toString()");
        return sb3;
    }

    @Override // androidx.fragment.app.n
    public final void B() {
        this.E = true;
        T();
        a0();
    }

    @Override // androidx.fragment.app.n
    public final void D() {
        this.E = true;
        a1.h.f23a.getClass();
        a aVar = this.f1714c0;
        b.e(aVar, "callback");
        a1.h.f31k.add(aVar);
        a1.h.a();
    }

    @Override // androidx.fragment.app.n
    public final void E() {
        this.E = true;
        a1.h.f23a.getClass();
        a aVar = this.f1714c0;
        b.e(aVar, "callback");
        a1.h.f31k.remove(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.n
    public final void F(View view) {
        b.e(view, "view");
        String str = q(2131755038) + "1.6.0";
        h hVar = this.U;
        b.c(hVar);
        hVar.C.setText(str);
        h hVar2 = this.U;
        b.c(hVar2);
        final int i4 = 0;
        hVar2.f1647u.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i4;
                int i6 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i5) {
                    case 0:
                        int i7 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar3 = settingsFragment.U;
                        c3.b.c(hVar3);
                        hVar3.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar4 = settingsFragment.U;
                        c3.b.c(hVar4);
                        hVar4.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i8 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i9 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i10 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i11 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i6));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i12 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar5 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar5.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar6 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar6.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar7 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar7.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar8 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar8.getClass();
                        String e4 = l1.h.e(O4);
                        if (e4 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e4);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar9 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar9.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar9 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar9.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar10 = settingsFragment.U;
                        c3.b.c(hVar10);
                        settingsFragment.X(hVar10.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar3 = this.U;
        b.c(hVar3);
        final int i5 = 1;
        hVar3.v.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i5;
                int i6 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i7 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar4 = settingsFragment.U;
                        c3.b.c(hVar4);
                        hVar4.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i8 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i9 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i10 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i11 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i6));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i12 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar5 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar5.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar6 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar6.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar7 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar7.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar8 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar8.getClass();
                        String e4 = l1.h.e(O4);
                        if (e4 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e4);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar9 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar9.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar9 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar9.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar10 = settingsFragment.U;
                        c3.b.c(hVar10);
                        settingsFragment.X(hVar10.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar4 = this.U;
        b.c(hVar4);
        final int i6 = 2;
        hVar4.f1649x.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i6;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i7 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i8 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i9 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i10 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i11 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i12 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar5 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar5.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar6 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar6.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar7 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar7.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar8 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar8.getClass();
                        String e4 = l1.h.e(O4);
                        if (e4 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e4);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar9 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar9.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar9 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar9.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar10 = settingsFragment.U;
                        c3.b.c(hVar10);
                        settingsFragment.X(hVar10.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar5 = this.U;
        b.c(hVar5);
        final int i7 = 3;
        hVar5.C.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i7;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i8 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i9 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i10 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i11 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i12 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar6 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar6.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar7 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar7.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar8 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar8.getClass();
                        String e4 = l1.h.e(O4);
                        if (e4 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e4);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar9 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar9.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar9 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar9.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar10 = settingsFragment.U;
                        c3.b.c(hVar10);
                        settingsFragment.X(hVar10.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar6 = this.U;
        b.c(hVar6);
        final int i8 = 4;
        hVar6.f1632b.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i8;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i9 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i10 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i11 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i12 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar7 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar7.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar8 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar8.getClass();
                        String e4 = l1.h.e(O4);
                        if (e4 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e4);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar9 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar9.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar9 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar9.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar10 = settingsFragment.U;
                        c3.b.c(hVar10);
                        settingsFragment.X(hVar10.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar7 = this.U;
        b.c(hVar7);
        final int i9 = 5;
        hVar7.f1650y.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i9;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i10 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i11 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i12 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar8 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar8.getClass();
                        String e4 = l1.h.e(O4);
                        if (e4 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e4);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar9 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar9.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar9 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar9.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar10 = settingsFragment.U;
                        c3.b.c(hVar10);
                        settingsFragment.X(hVar10.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar8 = this.U;
        b.c(hVar8);
        c1.h hVar9 = this.U;
        b.c(hVar9);
        c1.h hVar10 = this.U;
        b.c(hVar10);
        c1.h hVar11 = this.U;
        b.c(hVar11);
        c1.h hVar12 = this.U;
        b.c(hVar12);
        List i10 = e.i(hVar8.f1636h, hVar9.f1640l, hVar10.f1638j, hVar11.f1639k, hVar12.f1637i);
        l1.e.f2921a.getClass();
        List<String> list = l1.e.f2922b;
        b.e(list, "<this>");
        Iterator<T> it = list.iterator();
        Iterator it2 = i10.iterator();
        final int i11 = 10;
        ArrayList arrayList = new ArrayList(Math.min(g.r(list, 10), g.r(i10, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new u2.b(it.next(), it2.next()));
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            u2.b bVar = (u2.b) it3.next();
            final String str2 = (String) bVar.c;
            Button button = (Button) bVar.f3705d;
            l1.e.f2921a.getClass();
            Integer e4 = l1.e.e(str2);
            if (e4 != null) {
                button.setBackgroundTintList(ColorStateList.valueOf(e4.intValue()));
                button.setContentDescription(str2);
                button.setOnClickListener(new View.OnClickListener() { // from class: j1.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i12 = SettingsFragment.f1711e0;
                        SettingsFragment settingsFragment = SettingsFragment.this;
                        c3.b.e(settingsFragment, "this$0");
                        String str3 = str2;
                        c3.b.e(str3, "$colorText");
                        settingsFragment.X(str3);
                    }
                });
            }
        }
        c1.h hVar13 = this.U;
        b.c(hVar13);
        final int i12 = 11;
        hVar13.f1631a.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i12;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i102 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i112 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i122 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i13 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar82 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar82.getClass();
                        String e42 = l1.h.e(O4);
                        if (e42 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e42);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar92 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar92.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar92 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar92.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar102 = settingsFragment.U;
                        c3.b.c(hVar102);
                        settingsFragment.X(hVar102.f1641m.getText().toString());
                        break;
                }
            }
        });
        a0();
        c1.h hVar14 = this.U;
        b.c(hVar14);
        hVar14.t.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: j1.b
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i13) {
                String str3;
                int i14 = SettingsFragment.f1711e0;
                SettingsFragment settingsFragment = SettingsFragment.this;
                c3.b.e(settingsFragment, "this$0");
                switch (i13) {
                    case 2131231090:
                        str3 = "ab";
                        break;
                    case 2131231091:
                        str3 = "multi";
                        break;
                    default:
                        str3 = "none";
                        break;
                }
                l1.h hVar15 = l1.h.f2925a;
                Context O = settingsFragment.O();
                hVar15.getClass();
                l1.h.l(O, str3);
                settingsFragment.a0();
                s.H(settingsFragment.O());
            }
        });
        c1.h hVar15 = this.U;
        b.c(hVar15);
        final int i13 = 6;
        hVar15.f1635f.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i13;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i102 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i112 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i122 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i132 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i14 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar82 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar82.getClass();
                        String e42 = l1.h.e(O4);
                        if (e42 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e42);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar92 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar92.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar92 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar92.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar102 = settingsFragment.U;
                        c3.b.c(hVar102);
                        settingsFragment.X(hVar102.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar16 = this.U;
        b.c(hVar16);
        final int i14 = 7;
        hVar16.g.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i14;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i102 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i112 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i122 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i132 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i142 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i15 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar82 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar82.getClass();
                        String e42 = l1.h.e(O4);
                        if (e42 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e42);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar92 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar92.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar92 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar92.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar102 = settingsFragment.U;
                        c3.b.c(hVar102);
                        settingsFragment.X(hVar102.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar17 = this.U;
        b.c(hVar17);
        final int i15 = 8;
        hVar17.f1633d.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i15;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i102 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i112 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i122 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i132 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i142 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i152 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i16 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar82 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar82.getClass();
                        String e42 = l1.h.e(O4);
                        if (e42 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e42);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar92 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar92.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar92 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar92.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar102 = settingsFragment.U;
                        c3.b.c(hVar102);
                        settingsFragment.X(hVar102.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar18 = this.U;
        b.c(hVar18);
        final int i16 = 9;
        hVar18.f1634e.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i16;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i102 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i112 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i122 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i132 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i142 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i152 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i162 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar82 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar82.getClass();
                        String e42 = l1.h.e(O4);
                        if (e42 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e42);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar92 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar92.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar92 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar92.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar102 = settingsFragment.U;
                        c3.b.c(hVar102);
                        settingsFragment.X(hVar102.f1641m.getText().toString());
                        break;
                }
            }
        });
        c1.h hVar19 = this.U;
        b.c(hVar19);
        hVar19.c.setOnClickListener(new View.OnClickListener(this) { // from class: j1.a

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f2812d;

            {
                this.f2812d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i52 = i11;
                int i62 = 1;
                final SettingsFragment settingsFragment = this.f2812d;
                switch (i52) {
                    case 0:
                        int i72 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.f1713b0 = !settingsFragment.f1713b0;
                        c1.h hVar32 = settingsFragment.U;
                        c3.b.c(hVar32);
                        hVar32.o.setVisibility(settingsFragment.f1713b0 ? 0 : 8);
                        c1.h hVar42 = settingsFragment.U;
                        c3.b.c(hVar42);
                        hVar42.f1647u.setText(settingsFragment.f1713b0 ? "关于 ▲" : "关于 ▼");
                        break;
                    case 1:
                        int i82 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(0);
                        break;
                    case 2:
                        int i92 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(1);
                        break;
                    case 3:
                        int i102 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.V(2);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        int i112 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Toast.makeText(settingsFragment.O(), "正在检查更新...", 0).show();
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new f(settingsFragment), i62));
                        Executors.newSingleThreadExecutor().execute(new m1.a(settingsFragment.O(), new g(settingsFragment), r4));
                        break;
                    case 5:
                        int i122 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        settingsFragment.S(new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn/")));
                        break;
                    case 6:
                        int i132 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar52 = l1.h.f2925a;
                        Context O = settingsFragment.O();
                        hVar52.getClass();
                        l1.h.j(O, "a");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 A 周", 0).show();
                        break;
                    case 7:
                        int i142 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar62 = l1.h.f2925a;
                        Context O2 = settingsFragment.O();
                        hVar62.getClass();
                        l1.h.j(O2, "b");
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已设为 B 周", 0).show();
                        break;
                    case 8:
                        int i152 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar72 = l1.h.f2925a;
                        Context O3 = settingsFragment.O();
                        hVar72.getClass();
                        O3.getSharedPreferences("ab_week_prefs", 0).edit().remove("ab_ref_date").remove("ab_ref_type").remove("ab_ref_day").apply();
                        l1.h.n(O3, null);
                        settingsFragment.Y();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除 AB 周设置", 0).show();
                        break;
                    case 9:
                        int i162 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        Calendar calendar = Calendar.getInstance();
                        l1.h hVar82 = l1.h.f2925a;
                        Context O4 = settingsFragment.O();
                        hVar82.getClass();
                        String e42 = l1.h.e(O4);
                        if (e42 != null) {
                            try {
                                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(e42);
                                if (parse != null) {
                                    calendar.setTime(parse);
                                }
                                u2.d dVar = u2.d.f3706a;
                            } catch (Throwable unused) {
                            }
                        }
                        new DatePickerDialog(settingsFragment.O(), new DatePickerDialog.OnDateSetListener() { // from class: j1.e
                            @Override // android.app.DatePickerDialog.OnDateSetListener
                            public final void onDateSet(DatePicker datePicker, int i17, int i18, int i19) {
                                Context O5;
                                String concat;
                                int i20 = SettingsFragment.f1711e0;
                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                c3.b.e(settingsFragment2, "this$0");
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(i17, i18, i19);
                                if (calendar2.get(7) != 2) {
                                    O5 = settingsFragment2.O();
                                    concat = "请选择周一作为学期起始日";
                                } else {
                                    String format = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18 + 1), Integer.valueOf(i19)}, 3));
                                    c3.b.d(format, "format(format, *args)");
                                    l1.h hVar92 = l1.h.f2925a;
                                    Context O6 = settingsFragment2.O();
                                    hVar92.getClass();
                                    l1.h.k(O6, format);
                                    settingsFragment2.Z();
                                    s.H(settingsFragment2.O());
                                    O5 = settingsFragment2.O();
                                    concat = "已设置学期起始日：".concat(format);
                                }
                                Toast.makeText(O5, concat, 0).show();
                            }
                        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        int i17 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        l1.h hVar92 = l1.h.f2925a;
                        Context O5 = settingsFragment.O();
                        hVar92.getClass();
                        O5.getSharedPreferences("ab_week_prefs", 0).edit().remove("semester_start").apply();
                        h.a h4 = l1.h.h(O5);
                        l1.h.n(O5, h4 != null ? h.a.a(h4, "") : null);
                        settingsFragment.Z();
                        s.H(settingsFragment.O());
                        Toast.makeText(settingsFragment.O(), "已清除学期起始日", 0).show();
                        break;
                    default:
                        int i18 = SettingsFragment.f1711e0;
                        c3.b.e(settingsFragment, "this$0");
                        c1.h hVar102 = settingsFragment.U;
                        c3.b.c(hVar102);
                        settingsFragment.X(hVar102.f1641m.getText().toString());
                        break;
                }
            }
        });
        T();
    }

    public final void T() {
        l1.e eVar = l1.e.f2921a;
        Context O = O();
        eVar.getClass();
        int c = l1.e.c(O);
        String format = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(l1.e.c(O()) & 16777215)}, 1));
        b.d(format, "format(format, *args)");
        c1.h hVar = this.U;
        b.c(hVar);
        hVar.B.setText("当前：".concat(format));
        c1.h hVar2 = this.U;
        b.c(hVar2);
        if (!b.a(hVar2.f1641m.getText().toString(), format)) {
            c1.h hVar3 = this.U;
            b.c(hVar3);
            hVar3.f1641m.setText(format);
            c1.h hVar4 = this.U;
            b.c(hVar4);
            hVar4.f1641m.setSelection(format.length());
        }
        c1.h hVar5 = this.U;
        b.c(hVar5);
        Button button = hVar5.f1632b;
        b.d(button, "binding.btnCheckUpdate");
        l1.e.b(button, c);
        c1.h hVar6 = this.U;
        b.c(hVar6);
        Button button2 = hVar6.f1631a;
        b.d(button2, "binding.btnApplyCustomColor");
        l1.e.b(button2, c);
        c1.h hVar7 = this.U;
        b.c(hVar7);
        MaterialButton materialButton = hVar7.f1635f;
        b.d(materialButton, "binding.btnSetWeekA");
        l1.e.b(materialButton, c);
        c1.h hVar8 = this.U;
        b.c(hVar8);
        MaterialButton materialButton2 = hVar8.g;
        b.d(materialButton2, "binding.btnSetWeekB");
        l1.e.b(materialButton2, c);
        c1.h hVar9 = this.U;
        b.c(hVar9);
        MaterialButton materialButton3 = hVar9.f1634e;
        b.d(materialButton3, "binding.btnSetSemesterStart");
        l1.e.b(materialButton3, c);
        c1.h hVar10 = this.U;
        b.c(hVar10);
        MaterialButton materialButton4 = hVar10.f1633d;
        b.d(materialButton4, "binding.btnClearWeek");
        l1.e.a(materialButton4, O());
        c1.h hVar11 = this.U;
        b.c(hVar11);
        MaterialButton materialButton5 = hVar11.c;
        b.d(materialButton5, "binding.btnClearSemesterStart");
        l1.e.a(materialButton5, O());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(int r9) {
        /*
            r8 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r8.W
            long r2 = r0 - r2
            long r4 = r8.X
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L11
            r8.V = r6
        L11:
            r8.W = r0
            int r0 = r8.V
            java.lang.String r1 = "DEBUG"
            r2 = 1
            java.lang.String r3 = "SettingsFragment"
            if (r9 != r0) goto L37
            int r0 = r0 + r2
            r8.V = r0
            java.io.File r9 = l1.b.f2912a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "stage="
            r9.<init>(r0)
            int r0 = r8.V
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            java.lang.String r0 = "关于信息点击"
            l1.b.f(r1, r3, r0, r9)
            goto L5d
        L37:
            java.io.File r0 = l1.b.f2912a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "target="
            r0.<init>(r4)
            r0.append(r9)
            java.lang.String r4 = ", stage="
            r0.append(r4)
            int r4 = r8.V
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "关于信息点击顺序错误，重置"
            l1.b.f(r1, r3, r4, r0)
            if (r9 != 0) goto L5a
            r9 = 1
            goto L5b
        L5a:
            r9 = 0
        L5b:
            r8.V = r9
        L5d:
            int r9 = r8.V
            if (r9 == r2) goto L6c
            r0 = 2
            if (r9 == r0) goto L65
            goto L79
        L65:
            android.content.Context r9 = r8.O()
            java.lang.String r0 = "已点击设计师，最后点击版本号导出日志"
            goto L72
        L6c:
            android.content.Context r9 = r8.O()
            java.lang.String r0 = "已点击作者，再点击设计师"
        L72:
            android.widget.Toast r9 = android.widget.Toast.makeText(r9, r0, r6)
            r9.show()
        L79:
            int r9 = r8.V
            r0 = 3
            if (r9 < r0) goto Ld7
            r8.V = r6
            java.io.File r9 = l1.b.f2912a
            java.lang.String r9 = "开始导出日志"
            r0 = 0
            l1.b.e(r3, r9, r0)
            android.content.Context r9 = r8.O()
            java.lang.String r1 = "正在导出日志..."
            android.widget.Toast r9 = android.widget.Toast.makeText(r9, r1, r6)
            r9.show()
            java.lang.String r9 = "尝试获取手环日志"
            l1.b.e(r3, r9, r0)
            android.content.Context r9 = r8.O()
            java.lang.String r1 = "正在拉取手环日志..."
            android.widget.Toast r9 = android.widget.Toast.makeText(r9, r1, r6)
            r9.show()
            r8.Z = r2
            r8.Y = r0
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r1 = "type"
            java.lang.String r2 = "requestLogs"
            r9.put(r1, r2)
            java.lang.String r1 = "发送 requestLogs 消息"
            l1.b.e(r3, r1, r0)
            a1.h r0 = a1.h.f23a
            r0.getClass()
            a1.h.g(r9)
            android.os.Handler r9 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r9.<init>(r0)
            j1.c r0 = new j1.c
            r0.<init>(r8, r6)
            long r1 = r8.f1712a0
            r9.postDelayed(r0, r1)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.settings.SettingsFragment.V(int):void");
    }

    public final void W(JSONObject jSONObject) {
        if (this.Z) {
            if (jSONObject.optBoolean("success", false)) {
                this.Y = jSONObject.optString("content", "");
                boolean optBoolean = jSONObject.optBoolean("truncated", false);
                long optLong = jSONObject.optLong("originalSize", 0L);
                File file = l1.b.f2912a;
                StringBuilder sb = new StringBuilder("length=");
                String str = this.Y;
                sb.append(str != null ? Integer.valueOf(str.length()) : null);
                sb.append(", truncated=");
                sb.append(optBoolean);
                sb.append(", originalSize=");
                sb.append(optLong);
                l1.b.e("SettingsFragment", "收到手环日志", sb.toString());
                if (optBoolean && optLong > 0) {
                    StringBuilder sb2 = new StringBuilder("=== 手环日志（已截断）===\n原始大小: ");
                    sb2.append(optLong / 1024);
                    sb2.append(" KB\n传输大小: ");
                    String str2 = this.Y;
                    sb2.append((str2 != null ? str2.length() : 0) / 1024);
                    sb2.append(" KB\n说明: 由于日志过大，仅保留最新部分\n\n");
                    String sb3 = sb2.toString();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(sb3);
                    String str3 = this.Y;
                    sb4.append(str3 != null ? str3 : "");
                    this.Y = sb4.toString();
                }
            } else {
                String optString = jSONObject.optString("message", "未知错误");
                File file2 = l1.b.f2912a;
                l1.b.g("SettingsFragment", "手环日志获取失败", optString);
                this.Y = "";
            }
            this.Z = false;
            new Thread(new c(this, 1)).start();
        }
    }

    public final void X(String str) {
        boolean z3;
        Context O;
        String str2;
        l1.e eVar = l1.e.f2921a;
        Context O2 = O();
        eVar.getClass();
        b.e(str, "colorText");
        String d4 = l1.e.d(str);
        if (d4 == null) {
            z3 = false;
        } else {
            O2.getSharedPreferences("theme_color", 0).edit().putString("primary", d4).apply();
            z3 = true;
        }
        if (z3) {
            T();
            q h4 = h();
            MainActivity mainActivity = h4 instanceof MainActivity ? (MainActivity) h4 : null;
            if (mainActivity != null) {
                mainActivity.s();
            }
            s.H(O());
            O = O();
            str2 = "主题色已应用";
        } else {
            O = O();
            str2 = "请输入 6 位十六进制颜色，例如 #2563EB";
        }
        Toast.makeText(O, str2, 0).show();
    }

    public final void Y() {
        l1.h hVar = l1.h.f2925a;
        Context O = O();
        hVar.getClass();
        Integer b4 = l1.h.b(O);
        String c = l1.h.c(O());
        String str = b.a(c, "a") ? "A周" : b.a(c, "b") ? "B周" : null;
        ArrayList arrayList = new ArrayList();
        if (b4 != null) {
            arrayList.add("第" + b4 + (char) 21608);
        }
        if (str != null) {
            arrayList.add(str);
        }
        c1.h hVar2 = this.U;
        b.c(hVar2);
        hVar2.f1648w.setText(arrayList.isEmpty() ? "当前: 无AB区分" : "当前: ".concat(v2.h.v(arrayList, " | ", null, null, null, 62)));
    }

    public final void Z() {
        l1.h hVar = l1.h.f2925a;
        Context O = O();
        hVar.getClass();
        String e4 = l1.h.e(O);
        c1.h hVar2 = this.U;
        b.c(hVar2);
        hVar2.A.setText(e4 != null ? u0.g("学期起始日：", e4, "（第1周周一）") : "学期起始日：未设置");
    }

    public final void a0() {
        RadioButton radioButton;
        l1.h hVar = l1.h.f2925a;
        Context O = O();
        hVar.getClass();
        String f4 = l1.h.f(O);
        if (b.a(f4, "ab")) {
            c1.h hVar2 = this.U;
            b.c(hVar2);
            radioButton = hVar2.f1644q;
        } else if (b.a(f4, "multi")) {
            c1.h hVar3 = this.U;
            b.c(hVar3);
            radioButton = hVar3.f1645r;
        } else {
            c1.h hVar4 = this.U;
            b.c(hVar4);
            radioButton = hVar4.f1646s;
        }
        radioButton.setChecked(true);
        c1.h hVar5 = this.U;
        b.c(hVar5);
        hVar5.f1642n.setVisibility(b.a(f4, "ab") ? 0 : 8);
        c1.h hVar6 = this.U;
        b.c(hVar6);
        hVar6.f1643p.setVisibility(b.a(f4, "multi") ? 0 : 8);
        Y();
        Z();
    }

    @Override // androidx.fragment.app.n
    public final void s(Context context) {
        b.e(context, "context");
        super.s(context);
        a1.h hVar = a1.h.f23a;
        Context applicationContext = context.getApplicationContext();
        b.d(applicationContext, "context.applicationContext");
        hVar.getClass();
        a1.h.d(applicationContext);
    }

    @Override // androidx.fragment.app.n
    public final View v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(2131427385, viewGroup, false);
        int i4 = 2131230808;
        Button button = (Button) s.t(inflate, 2131230808);
        if (button != null) {
            i4 = 2131230810;
            Button button2 = (Button) s.t(inflate, 2131230810);
            if (button2 != null) {
                i4 = 2131230811;
                MaterialButton materialButton = (MaterialButton) s.t(inflate, 2131230811);
                if (materialButton != null) {
                    i4 = 2131230812;
                    MaterialButton materialButton2 = (MaterialButton) s.t(inflate, 2131230812);
                    if (materialButton2 != null) {
                        i4 = 2131230836;
                        MaterialButton materialButton3 = (MaterialButton) s.t(inflate, 2131230836);
                        if (materialButton3 != null) {
                            i4 = 2131230837;
                            MaterialButton materialButton4 = (MaterialButton) s.t(inflate, 2131230837);
                            if (materialButton4 != null) {
                                i4 = 2131230838;
                                MaterialButton materialButton5 = (MaterialButton) s.t(inflate, 2131230838);
                                if (materialButton5 != null) {
                                    i4 = 2131230840;
                                    Button button3 = (Button) s.t(inflate, 2131230840);
                                    if (button3 != null) {
                                        i4 = 2131230841;
                                        Button button4 = (Button) s.t(inflate, 2131230841);
                                        if (button4 != null) {
                                            i4 = 2131230842;
                                            Button button5 = (Button) s.t(inflate, 2131230842);
                                            if (button5 != null) {
                                                i4 = 2131230843;
                                                Button button6 = (Button) s.t(inflate, 2131230843);
                                                if (button6 != null) {
                                                    i4 = 2131230844;
                                                    Button button7 = (Button) s.t(inflate, 2131230844);
                                                    if (button7 != null) {
                                                        i4 = 2131230919;
                                                        EditText editText = (EditText) s.t(inflate, 2131230919);
                                                        if (editText != null) {
                                                            i4 = 2131230959;
                                                            if (((ImageView) s.t(inflate, 2131230959)) != null) {
                                                                i4 = 2131230973;
                                                                LinearLayout linearLayout = (LinearLayout) s.t(inflate, 2131230973);
                                                                if (linearLayout != null) {
                                                                    i4 = 2131230974;
                                                                    LinearLayout linearLayout2 = (LinearLayout) s.t(inflate, 2131230974);
                                                                    if (linearLayout2 != null) {
                                                                        i4 = 2131230976;
                                                                        if (((LinearLayout) s.t(inflate, 2131230976)) != null) {
                                                                            i4 = 2131230979;
                                                                            LinearLayout linearLayout3 = (LinearLayout) s.t(inflate, 2131230979);
                                                                            if (linearLayout3 != null) {
                                                                                i4 = 2131230980;
                                                                                if (((LinearLayout) s.t(inflate, 2131230980)) != null) {
                                                                                    i4 = 2131230983;
                                                                                    if (((LinearLayout) s.t(inflate, 2131230983)) != null) {
                                                                                        i4 = 2131231090;
                                                                                        RadioButton radioButton = (RadioButton) s.t(inflate, 2131231090);
                                                                                        if (radioButton != null) {
                                                                                            i4 = 2131231091;
                                                                                            RadioButton radioButton2 = (RadioButton) s.t(inflate, 2131231091);
                                                                                            if (radioButton2 != null) {
                                                                                                i4 = 2131231092;
                                                                                                RadioButton radioButton3 = (RadioButton) s.t(inflate, 2131231092);
                                                                                                if (radioButton3 != null) {
                                                                                                    i4 = 2131231102;
                                                                                                    RadioGroup radioGroup = (RadioGroup) s.t(inflate, 2131231102);
                                                                                                    if (radioGroup != null) {
                                                                                                        i4 = 2131231220;
                                                                                                        TextView textView = (TextView) s.t(inflate, 2131231220);
                                                                                                        if (textView != null) {
                                                                                                            i4 = 2131231221;
                                                                                                            if (((TextView) s.t(inflate, 2131231221)) != null) {
                                                                                                                i4 = 2131231222;
                                                                                                                TextView textView2 = (TextView) s.t(inflate, 2131231222);
                                                                                                                if (textView2 != null) {
                                                                                                                    i4 = 2131231227;
                                                                                                                    TextView textView3 = (TextView) s.t(inflate, 2131231227);
                                                                                                                    if (textView3 != null) {
                                                                                                                        i4 = 2131231236;
                                                                                                                        TextView textView4 = (TextView) s.t(inflate, 2131231236);
                                                                                                                        if (textView4 != null) {
                                                                                                                            i4 = 2131231241;
                                                                                                                            TextView textView5 = (TextView) s.t(inflate, 2131231241);
                                                                                                                            if (textView5 != null) {
                                                                                                                                i4 = 2131231243;
                                                                                                                                TextView textView6 = (TextView) s.t(inflate, 2131231243);
                                                                                                                                if (textView6 != null) {
                                                                                                                                    i4 = 2131231246;
                                                                                                                                    TextView textView7 = (TextView) s.t(inflate, 2131231246);
                                                                                                                                    if (textView7 != null) {
                                                                                                                                        i4 = 2131231250;
                                                                                                                                        TextView textView8 = (TextView) s.t(inflate, 2131231250);
                                                                                                                                        if (textView8 != null) {
                                                                                                                                            i4 = 2131231251;
                                                                                                                                            if (((TextView) s.t(inflate, 2131231251)) != null) {
                                                                                                                                                i4 = 2131231252;
                                                                                                                                                TextView textView9 = (TextView) s.t(inflate, 2131231252);
                                                                                                                                                if (textView9 != null) {
                                                                                                                                                    ScrollView scrollView = (ScrollView) inflate;
                                                                                                                                                    this.U = new c1.h(scrollView, button, button2, materialButton, materialButton2, materialButton3, materialButton4, materialButton5, button3, button4, button5, button6, button7, editText, linearLayout, linearLayout2, linearLayout3, radioButton, radioButton2, radioButton3, radioGroup, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
                                                                                                                                                    b.d(scrollView, "binding.root");
                                                                                                                                                    return scrollView;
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i4)));
    }

    @Override // androidx.fragment.app.n
    public final void w() {
        this.E = true;
        this.U = null;
    }
}
