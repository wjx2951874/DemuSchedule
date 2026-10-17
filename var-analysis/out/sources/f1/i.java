package f1;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.navigation.s;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import com.azuma.syclass.ui.io.TimetableIoActivity;
import com.azuma.syclass.ui.settings.SettingsFragment;
import e1.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executors;
import m1.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class i implements DialogInterface.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2456e;

    public /* synthetic */ i(int i4, Object obj, Object obj2) {
        this.c = i4;
        this.f2455d = obj;
        this.f2456e = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        int i5 = this.c;
        int i6 = -1;
        Object obj = this.f2456e;
        Object obj2 = this.f2455d;
        switch (i5) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) obj2;
                e1.a aVar = (e1.a) obj;
                int i7 = HomeFragment.Z;
                c3.b.e(homeFragment, "this$0");
                c3.b.e(aVar, "$course");
                ArrayList arrayList = homeFragment.V;
                Iterator it = arrayList.iterator();
                int i8 = 0;
                while (true) {
                    if (it.hasNext()) {
                        e1.a aVar2 = (e1.a) it.next();
                        if (aVar2.f2375a == aVar.f2375a && c3.b.a(aVar2.f2376b, aVar.f2376b) && c3.b.a(aVar2.c, aVar.c) && c3.b.a(aVar2.f2377d, aVar.f2377d) && c3.b.a(aVar2.f2378e, aVar.f2378e) && c3.b.a(a.C0037a.b(aVar2.f2379f), a.C0037a.b(aVar.f2379f))) {
                            i6 = i8;
                        } else {
                            i8++;
                        }
                    }
                }
                if (i6 >= 0) {
                    arrayList.remove(i6);
                    homeFragment.W();
                    homeFragment.V();
                    Toast.makeText(homeFragment.O(), "已删除课程", 0).show();
                }
                dialogInterface.dismiss();
                break;
            case 1:
                AiTimetableImportActivity aiTimetableImportActivity = (AiTimetableImportActivity) obj2;
                y0.a aVar3 = (y0.a) obj;
                int i9 = AiTimetableImportActivity.f1664x;
                c3.b.e(aiTimetableImportActivity, "this$0");
                c3.b.e(aVar3, "$mode");
                aiTimetableImportActivity.v(aVar3);
                break;
            case 2:
                TimetableIoActivity timetableIoActivity = (TimetableIoActivity) obj2;
                String str = (String) obj;
                int i10 = TimetableIoActivity.f1673y;
                c3.b.e(timetableIoActivity, "this$0");
                c3.b.e(str, "$suggestedDate");
                l1.h.f2925a.getClass();
                l1.h.k(timetableIoActivity, str);
                s.H(timetableIoActivity);
                timetableIoActivity.w("已设置学期起始日：".concat(str));
                break;
            default:
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                e.b bVar = (e.b) obj;
                c3.b.e(settingsFragment, "this$0");
                c3.b.e(bVar, "$result");
                int i11 = SettingsFragment.f1711e0;
                ProgressBar progressBar = new ProgressBar(settingsFragment.O(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setMax(100);
                progressBar.setProgress(0);
                TextView textView = new TextView(settingsFragment.O());
                textView.setText("准备中...");
                textView.setPadding(0, 24, 0, 0);
                LinearLayout linearLayout = new LinearLayout(settingsFragment.O());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(48, 24, 48, 24);
                linearLayout.addView(progressBar, new LinearLayout.LayoutParams(-1, -2));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = 16;
                u2.d dVar = u2.d.f3706a;
                linearLayout.addView(textView, layoutParams);
                settingsFragment.f1715d0 = new AlertDialog.Builder(settingsFragment.O()).setTitle("下载更新").setView(linearLayout).setCancelable(false).show();
                final Context O = settingsFragment.O();
                final j1.h hVar = new j1.h(progressBar, textView, settingsFragment);
                final String str2 = bVar.f3000d;
                c3.b.e(str2, "downloadUrl");
                if (str2.startsWith("http://")) {
                    str2 = "https://".concat(i3.j.K("http://", str2));
                }
                final Handler handler = new Handler(Looper.getMainLooper());
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: m1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        long contentLengthLong;
                        final int c;
                        Handler handler2 = handler;
                        c3.b.e(handler2, "$mainHandler");
                        String str3 = str2;
                        c3.b.e(str3, "$url");
                        Context context = O;
                        c3.b.e(context, "$context");
                        final b3.c cVar = hVar;
                        c3.b.e(cVar, "$onProgress");
                        try {
                            final int i12 = 0;
                            handler2.post(new Runnable() { // from class: m1.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i13 = i12;
                                    b3.c cVar2 = cVar;
                                    switch (i13) {
                                        case 0:
                                            c3.b.e(cVar2, "$onProgress");
                                            cVar2.b(0, "准备中...");
                                            break;
                                        default:
                                            c3.b.e(cVar2, "$onProgress");
                                            cVar2.b(100, "正在安装...");
                                            break;
                                    }
                                }
                            });
                            URLConnection openConnection = new URL(str3).openConnection();
                            if (openConnection == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                            }
                            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.120 Mobile Safari/537.36");
                            httpURLConnection.setRequestProperty("Accept", "*/*");
                            httpURLConnection.setConnectTimeout(15000);
                            httpURLConnection.setReadTimeout(30000);
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.connect();
                            final int responseCode = httpURLConnection.getResponseCode();
                            if (!(200 <= responseCode && responseCode < 300)) {
                                Log.e("VersionCheck", "Download HTTP " + responseCode + ": " + httpURLConnection.getResponseMessage());
                                handler2.post(new Runnable() { // from class: m1.d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i13 = i12;
                                        int i14 = responseCode;
                                        b3.c cVar2 = cVar;
                                        switch (i13) {
                                            case 0:
                                                c3.b.e(cVar2, "$onProgress");
                                                cVar2.b(0, "下载失败：HTTP " + i14);
                                                break;
                                            default:
                                                c3.b.e(cVar2, "$onProgress");
                                                cVar2.b(Integer.valueOf(i14), "下载中 " + i14 + '%');
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                            contentLengthLong = httpURLConnection.getContentLengthLong();
                            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                            if (externalFilesDir == null && (externalFilesDir = context.getExternalFilesDir(null)) == null) {
                                externalFilesDir = context.getFilesDir();
                            }
                            File file = new File(externalFilesDir, "class.apk");
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                try {
                                    byte[] bArr = new byte[8192];
                                    long j4 = 0;
                                    int i13 = -1;
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read == -1) {
                                            u2.d dVar2 = u2.d.f3706a;
                                            v2.e.b(fileOutputStream, null);
                                            v2.e.b(inputStream, null);
                                            final int i14 = 1;
                                            handler2.post(new Runnable() { // from class: m1.c
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i132 = i14;
                                                    b3.c cVar2 = cVar;
                                                    switch (i132) {
                                                        case 0:
                                                            c3.b.e(cVar2, "$onProgress");
                                                            cVar2.b(0, "准备中...");
                                                            break;
                                                        default:
                                                            c3.b.e(cVar2, "$onProgress");
                                                            cVar2.b(100, "正在安装...");
                                                            break;
                                                    }
                                                }
                                            });
                                            Uri fromFile = Uri.fromFile(file);
                                            c3.b.d(fromFile, "fromFile(file)");
                                            e.b(context, fromFile);
                                            return;
                                        }
                                        fileOutputStream.write(bArr, 0, read);
                                        byte[] bArr2 = bArr;
                                        j4 += read;
                                        if (contentLengthLong > 0 && (c = v2.e.c((int) ((100 * j4) / contentLengthLong), 0, 99)) != i13) {
                                            final int i15 = 1;
                                            handler2.post(new Runnable() { // from class: m1.d
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i132 = i15;
                                                    int i142 = c;
                                                    b3.c cVar2 = cVar;
                                                    switch (i132) {
                                                        case 0:
                                                            c3.b.e(cVar2, "$onProgress");
                                                            cVar2.b(0, "下载失败：HTTP " + i142);
                                                            break;
                                                        default:
                                                            c3.b.e(cVar2, "$onProgress");
                                                            cVar2.b(Integer.valueOf(i142), "下载中 " + i142 + '%');
                                                            break;
                                                    }
                                                }
                                            });
                                            i13 = c;
                                        }
                                        bArr = bArr2;
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        } catch (Exception e4) {
                            Log.e("VersionCheck", "Download failed", e4);
                            handler2.post(new x0.b(6, cVar, e4));
                        }
                    }
                });
                break;
        }
    }
}
