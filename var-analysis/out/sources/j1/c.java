package j1;

import android.os.Environment;
import android.widget.Toast;
import androidx.fragment.app.q;
import com.azuma.syclass.ui.settings.SettingsFragment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import v2.j;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsFragment f2814d;

    public /* synthetic */ c(SettingsFragment settingsFragment, int i4) {
        this.c = i4;
        this.f2814d = settingsFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb;
        String str;
        int i4 = 1;
        int i5 = this.c;
        SettingsFragment settingsFragment = this.f2814d;
        switch (i5) {
            case 0:
                int i6 = SettingsFragment.f1711e0;
                c3.b.e(settingsFragment, "this$0");
                if (settingsFragment.Z) {
                    File file = l1.b.f2912a;
                    l1.b.g("SettingsFragment", "等待手环日志超时", null);
                    settingsFragment.Z = false;
                    settingsFragment.Y = "";
                    Toast.makeText(settingsFragment.O(), "手环日志获取超时，仅导出安卓日志", 0).show();
                    new Thread(new c(settingsFragment, i4)).start();
                    return;
                }
                return;
            case 1:
                int i7 = SettingsFragment.f1711e0;
                c3.b.e(settingsFragment, "this$0");
                int i8 = 2;
                try {
                    File file2 = l1.b.f2912a;
                    List<File> list = j.c;
                    if (file2 != null && file2.exists()) {
                        File file3 = l1.b.f2912a;
                        c3.b.c(file3);
                        File[] listFiles = file3.listFiles(new l1.a(1));
                        if (listFiles != null) {
                            list = v2.d.N(listFiles, new l1.c());
                        }
                    }
                    if (list.isEmpty()) {
                        q h4 = settingsFragment.h();
                        if (h4 != null) {
                            h4.runOnUiThread(new c(settingsFragment, i8));
                            return;
                        }
                        return;
                    }
                    String str2 = "varclass_logs_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".zip";
                    File externalFilesDir = settingsFragment.O().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (externalFilesDir == null) {
                        externalFilesDir = settingsFragment.O().getFilesDir();
                    }
                    if (!externalFilesDir.exists()) {
                        externalFilesDir.mkdirs();
                    }
                    File file4 = new File(externalFilesDir, str2);
                    ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file4));
                    try {
                        for (File file5 : list) {
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry("android/" + file5.getName()));
                                FileInputStream fileInputStream = new FileInputStream(file5);
                                try {
                                    v2.e.e(fileInputStream, zipOutputStream);
                                    v2.e.b(fileInputStream, null);
                                    zipOutputStream.closeEntry();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                        break;
                                    } catch (Throwable th2) {
                                        v2.e.b(fileInputStream, th);
                                        throw th2;
                                        break;
                                    }
                                }
                            } catch (Exception e4) {
                                File file6 = l1.b.f2912a;
                                l1.b.c("SettingsFragment", "添加安卓日志文件失败", e4);
                            }
                        }
                        String str3 = settingsFragment.Y;
                        if (!(str3 == null || str3.length() == 0)) {
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry("watch/vela_logs_all.txt"));
                                String str4 = settingsFragment.Y;
                                c3.b.c(str4);
                                byte[] bytes = str4.getBytes(i3.a.f2744a);
                                c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                                zipOutputStream.write(bytes);
                                zipOutputStream.closeEntry();
                                File file7 = l1.b.f2912a;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("length=");
                                String str5 = settingsFragment.Y;
                                c3.b.c(str5);
                                sb2.append(str5.length());
                                l1.b.e("SettingsFragment", "手环日志已添加到 ZIP", sb2.toString());
                            } catch (Exception e5) {
                                File file8 = l1.b.f2912a;
                                l1.b.c("SettingsFragment", "添加手环日志失败", e5);
                            }
                        }
                        try {
                            String U = SettingsFragment.U();
                            zipOutputStream.putNextEntry(new ZipEntry("system_info.txt"));
                            byte[] bytes2 = U.getBytes(i3.a.f2744a);
                            c3.b.d(bytes2, "this as java.lang.String).getBytes(charset)");
                            zipOutputStream.write(bytes2);
                            zipOutputStream.closeEntry();
                        } catch (Exception e6) {
                            File file9 = l1.b.f2912a;
                            l1.b.c("SettingsFragment", "添加系统信息失败", e6);
                        }
                        u2.d dVar = u2.d.f3706a;
                        v2.e.b(zipOutputStream, null);
                        File file10 = l1.b.f2912a;
                        l1.b.e("SettingsFragment", "日志导出成功", file4.getAbsolutePath());
                        String str6 = settingsFragment.Y;
                        if (!(str6 == null || str6.length() == 0)) {
                            sb = new StringBuilder();
                            str = "日志已导出（包含手环日志）\n";
                        } else {
                            sb = new StringBuilder();
                            str = "日志已导出（仅安卓日志）\n";
                        }
                        sb.append(str);
                        sb.append(file4.getAbsolutePath());
                        String sb3 = sb.toString();
                        q h5 = settingsFragment.h();
                        if (h5 != null) {
                            h5.runOnUiThread(new g1.c(settingsFragment, sb3, file4, i4));
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v2.e.b(zipOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Exception e7) {
                    File file11 = l1.b.f2912a;
                    l1.b.c("SettingsFragment", "导出日志失败", e7);
                    q h6 = settingsFragment.h();
                    if (h6 != null) {
                        h6.runOnUiThread(new x0.b(i8, settingsFragment, e7));
                        return;
                    }
                    return;
                }
            default:
                int i9 = SettingsFragment.f1711e0;
                c3.b.e(settingsFragment, "this$0");
                Toast.makeText(settingsFragment.O(), "没有找到日志文件", 0).show();
                return;
        }
    }
}
