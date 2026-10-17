package l1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static File f2912a;

    /* renamed from: b, reason: collision with root package name */
    public static File f2913b;
    public static long c;

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentLinkedQueue<a> f2914d = new ConcurrentLinkedQueue<>();

    /* renamed from: e, reason: collision with root package name */
    public static final ExecutorService f2915e = Executors.newSingleThreadExecutor();

    /* renamed from: f, reason: collision with root package name */
    public static final SimpleDateFormat f2916f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
    public static boolean g;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f2917a;

        /* renamed from: b, reason: collision with root package name */
        public final String f2918b;
        public final String c;

        /* renamed from: d, reason: collision with root package name */
        public final String f2919d;

        /* renamed from: e, reason: collision with root package name */
        public final long f2920e;

        public a(String str, String str2, String str3, String str4) {
            long currentTimeMillis = System.currentTimeMillis();
            c3.b.e(str2, "tag");
            c3.b.e(str3, "message");
            this.f2917a = str;
            this.f2918b = str2;
            this.c = str3;
            this.f2919d = str4;
            this.f2920e = currentTimeMillis;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return c3.b.a(this.f2917a, aVar.f2917a) && c3.b.a(this.f2918b, aVar.f2918b) && c3.b.a(this.c, aVar.c) && c3.b.a(this.f2919d, aVar.f2919d) && this.f2920e == aVar.f2920e;
        }

        public final int hashCode() {
            int hashCode = (this.c.hashCode() + ((this.f2918b.hashCode() + (this.f2917a.hashCode() * 31)) * 31)) * 31;
            String str = this.f2919d;
            int hashCode2 = str == null ? 0 : str.hashCode();
            long j4 = this.f2920e;
            return ((hashCode + hashCode2) * 31) + ((int) (j4 ^ (j4 >>> 32)));
        }

        public final String toString() {
            return "LogEntry(level=" + this.f2917a + ", tag=" + this.f2918b + ", message=" + this.c + ", data=" + this.f2919d + ", time=" + this.f2920e + ')';
        }
    }

    /* renamed from: l1.b$b, reason: collision with other inner class name */
    public static final class C0051b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return v2.e.d(((File) t3).getName(), ((File) t).getName());
        }
    }

    public static final void a(a aVar) {
        if (!g || f2913b == null) {
            return;
        }
        try {
            SimpleDateFormat simpleDateFormat = f2916f;
            long j4 = aVar.f2920e;
            String str = aVar.f2917a;
            String str2 = aVar.c;
            String str3 = aVar.f2918b;
            String str4 = "[" + simpleDateFormat.format(new Date(j4)) + "] [" + str + "] [" + str3 + "] " + str2;
            String str5 = aVar.f2919d;
            if (str5 != null) {
                str4 = str4 + '\n' + str5;
            }
            String str6 = str4 + '\n';
            Charset charset = i3.a.f2744a;
            c3.b.d(str6.getBytes(charset), "this as java.lang.String).getBytes(charset)");
            if (c + r2.length > 1048576) {
                b();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(f2913b, true);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, charset);
                try {
                    outputStreamWriter.write(str6);
                    c += r2.length;
                    u2.d dVar = u2.d.f3706a;
                    v2.e.b(outputStreamWriter, null);
                    v2.e.b(fileOutputStream, null);
                    switch (str.hashCode()) {
                        case 2251950:
                            if (str.equals("INFO")) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(str2);
                                sb.append(str5 != null ? "\n".concat(str5) : "");
                                Log.i(str3, sb.toString());
                                return;
                            }
                            return;
                        case 2656902:
                            if (str.equals("WARN")) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str2);
                                sb2.append(str5 != null ? "\n".concat(str5) : "");
                                Log.w(str3, sb2.toString());
                                return;
                            }
                            return;
                        case 64921139:
                            if (str.equals("DEBUG")) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(str2);
                                sb3.append(str5 != null ? "\n".concat(str5) : "");
                                Log.d(str3, sb3.toString());
                                return;
                            }
                            return;
                        case 66247144:
                            if (str.equals("ERROR")) {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(str2);
                                sb4.append(str5 != null ? "\n".concat(str5) : "");
                                Log.e(str3, sb4.toString());
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e4) {
            Log.e("Logger", "写入日志失败", e4);
        }
    }

    public static void b() {
        if (f2912a == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        f2913b = new File(f2912a, "android_log_" + currentTimeMillis + ".txt");
        c = 0L;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(f2913b, false);
            try {
                Charset charset = i3.a.f2744a;
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, charset);
                try {
                    String str = "=== Android App Log ===\n启动时间: " + f2916f.format(new Date()) + "\n\n";
                    outputStreamWriter.write(str);
                    c3.b.d(str.getBytes(charset), "this as java.lang.String).getBytes(charset)");
                    c = r2.length;
                    u2.d dVar = u2.d.f3706a;
                    v2.e.b(outputStreamWriter, null);
                    v2.e.b(fileOutputStream, null);
                    StringBuilder sb = new StringBuilder("创建新日志文件: ");
                    File file = f2913b;
                    c3.b.c(file);
                    sb.append(file.getName());
                    Log.d("Logger", sb.toString());
                } finally {
                }
            } finally {
            }
        } catch (Exception e4) {
            Log.e("Logger", "创建日志文件失败", e4);
        }
    }

    public static void c(String str, String str2, Object obj) {
        c3.b.e(str, "tag");
        f("ERROR", str, str2, obj);
    }

    public static void d() {
        File file = f2912a;
        if (file == null) {
            return;
        }
        File[] listFiles = file.listFiles(new l1.a(0));
        List N = listFiles != null ? v2.d.N(listFiles, new C0051b()) : null;
        if (N == null || !(!N.isEmpty())) {
            b();
            return;
        }
        File file2 = (File) N.get(0);
        f2913b = file2;
        c3.b.c(file2);
        c = file2.length();
        StringBuilder sb = new StringBuilder("使用现有日志文件: ");
        File file3 = f2913b;
        c3.b.c(file3);
        sb.append(file3.getName());
        sb.append(", 大小: ");
        sb.append(c);
        Log.d("Logger", sb.toString());
    }

    public static void e(String str, String str2, Object obj) {
        c3.b.e(str, "tag");
        c3.b.e(str2, "message");
        f("INFO", str, str2, obj);
    }

    public static void f(String str, String str2, String str3, Object obj) {
        f2914d.offer(new a(str, str2, str3, obj == null ? null : obj instanceof Throwable ? Log.getStackTraceString((Throwable) obj) : obj.toString()));
    }

    public static void g(String str, String str2, Object obj) {
        c3.b.e(str, "tag");
        f("WARN", str, str2, obj);
    }
}
