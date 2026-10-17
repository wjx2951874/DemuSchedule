package m1;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import m1.e;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f2987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3.b f2988e;

    public /* synthetic */ a(Context context, b3.b bVar, int i4) {
        this.c = i4;
        this.f2987d = context;
        this.f2988e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        e.b bVar;
        long longVersionCode;
        int i5 = this.c;
        String str = null;
        String str2 = "0.0.0";
        b3.b bVar2 = this.f2988e;
        Context context = this.f2987d;
        switch (i5) {
            case 0:
                c3.b.e(context, "$context");
                c3.b.e(bVar2, "$callback");
                try {
                    URLConnection openConnection = new URL("https://vs.azumachiaki.com/api/v1/version/check").openConnection();
                    if (openConnection == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("X-Business-Key", "varclass");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    String str3 = packageInfo.versionName;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        longVersionCode = packageInfo.getLongVersionCode();
                        i4 = (int) longVersionCode;
                    } else {
                        i4 = packageInfo.versionCode;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("businessId", "varclass");
                    jSONObject.put("platform", "android");
                    jSONObject.put("channel", "prod");
                    jSONObject.put("currentVersion", str2);
                    jSONObject.put("buildNumber", i4);
                    jSONObject.put("stableHashKey", (Object) null);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        String jSONObject2 = jSONObject.toString();
                        c3.b.d(jSONObject2, "body.toString()");
                        Charset charset = i3.a.f2744a;
                        byte[] bytes = jSONObject2.getBytes(charset);
                        c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                        outputStream.write(bytes);
                        u2.d dVar = u2.d.f3706a;
                        v2.e.b(outputStream, null);
                        if (httpURLConnection.getResponseCode() != 200) {
                            bVar = new e.b(false, false, null, null, null, "HTTP " + httpURLConnection.getResponseCode(), 30);
                        } else {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            c3.b.d(inputStream, "conn.inputStream");
                            Reader inputStreamReader = new InputStreamReader(inputStream, charset);
                            JSONObject jSONObject3 = new JSONObject(v2.e.l(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)));
                            boolean optBoolean = jSONObject3.optBoolean("needUpdate", false);
                            boolean optBoolean2 = jSONObject3.optBoolean("forceUpdate", false);
                            String optString = jSONObject3.optString("latestVersion");
                            c3.b.d(optString, "it");
                            String str4 = optString.length() > 0 ? optString : null;
                            String optString2 = jSONObject3.optString("downloadUrl");
                            c3.b.d(optString2, "it");
                            String str5 = optString2.length() > 0 ? optString2 : null;
                            String optString3 = jSONObject3.optString("promptMessage");
                            c3.b.d(optString3, "it");
                            bVar = new e.b(optBoolean, optBoolean2, str4, str5, optString3.length() > 0 ? optString3 : null, null, 32);
                        }
                        bVar2.c(bVar);
                        return;
                    } finally {
                    }
                } catch (Exception e4) {
                    String message = e4.getMessage();
                    if (message == null) {
                        message = "网络请求失败";
                    }
                    bVar2.c(new e.b(false, false, null, null, null, message, 30));
                    return;
                }
            default:
                c3.b.e(context, "$context");
                c3.b.e(bVar2, "$callback");
                String str6 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                if (str6 == null) {
                    str6 = "0.0.0";
                }
                e.b a4 = e.a("android", str6);
                String str7 = a4 != null ? a4.c : null;
                e.b a5 = e.a("astro", "0.0.0");
                String str8 = a5 != null ? a5.c : null;
                e.b a6 = e.a("vela", "0.0.0");
                String str9 = a6 != null ? a6.c : null;
                if (str7 == null) {
                    str = "安卓版本获取失败";
                } else if (str8 == null) {
                    str = "插件版本获取失败";
                } else if (str9 == null) {
                    str = "手表版本获取失败";
                }
                bVar2.c(new e.a(str7, str8, str9, str));
                return;
        }
    }
}
