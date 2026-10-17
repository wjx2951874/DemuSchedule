package m1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f2995a;

        /* renamed from: b, reason: collision with root package name */
        public final String f2996b;
        public final String c;

        /* renamed from: d, reason: collision with root package name */
        public final String f2997d;

        public a(String str, String str2, String str3, String str4) {
            this.f2995a = str;
            this.f2996b = str2;
            this.c = str3;
            this.f2997d = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return c3.b.a(this.f2995a, aVar.f2995a) && c3.b.a(this.f2996b, aVar.f2996b) && c3.b.a(this.c, aVar.c) && c3.b.a(this.f2997d, aVar.f2997d);
        }

        public final int hashCode() {
            String str = this.f2995a;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f2996b;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f2997d;
            return hashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public final String toString() {
            return "AllPlatformVersions(android=" + this.f2995a + ", astro=" + this.f2996b + ", vela=" + this.c + ", error=" + this.f2997d + ')';
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f2998a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f2999b;
        public final String c;

        /* renamed from: d, reason: collision with root package name */
        public final String f3000d;

        /* renamed from: e, reason: collision with root package name */
        public final String f3001e;

        /* renamed from: f, reason: collision with root package name */
        public final String f3002f;

        public b(boolean z3, boolean z4, String str, String str2, String str3, String str4, int i4) {
            z4 = (i4 & 2) != 0 ? false : z4;
            str = (i4 & 4) != 0 ? null : str;
            str2 = (i4 & 8) != 0 ? null : str2;
            str3 = (i4 & 16) != 0 ? null : str3;
            str4 = (i4 & 32) != 0 ? null : str4;
            this.f2998a = z3;
            this.f2999b = z4;
            this.c = str;
            this.f3000d = str2;
            this.f3001e = str3;
            this.f3002f = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2998a == bVar.f2998a && this.f2999b == bVar.f2999b && c3.b.a(this.c, bVar.c) && c3.b.a(this.f3000d, bVar.f3000d) && c3.b.a(this.f3001e, bVar.f3001e) && c3.b.a(this.f3002f, bVar.f3002f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            boolean z3 = this.f2998a;
            int i4 = z3;
            if (z3 != 0) {
                i4 = 1;
            }
            int i5 = i4 * 31;
            boolean z4 = this.f2999b;
            int i6 = (i5 + (z4 ? 1 : z4 ? 1 : 0)) * 31;
            String str = this.c;
            int hashCode = (i6 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f3000d;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f3001e;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f3002f;
            return hashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public final String toString() {
            return "VersionResult(needUpdate=" + this.f2998a + ", forceUpdate=" + this.f2999b + ", latestVersion=" + this.c + ", downloadUrl=" + this.f3000d + ", promptMessage=" + this.f3001e + ", error=" + this.f3002f + ')';
        }
    }

    public static b a(String str, String str2) {
        try {
            URLConnection openConnection = new URL("https://vs.azumachiaki.com/api/v1/version/check").openConnection();
            if (openConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("X-Business-Key", "varclass");
            boolean z3 = true;
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("businessId", "varclass");
            jSONObject.put("platform", str);
            jSONObject.put("channel", "prod");
            jSONObject.put("currentVersion", str2);
            jSONObject.put("buildNumber", (Object) null);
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
                    return null;
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                c3.b.d(inputStream, "conn.inputStream");
                Reader inputStreamReader = new InputStreamReader(inputStream, charset);
                JSONObject jSONObject3 = new JSONObject(v2.e.l(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)));
                boolean optBoolean = jSONObject3.optBoolean("needUpdate", false);
                boolean optBoolean2 = jSONObject3.optBoolean("forceUpdate", false);
                String optString = jSONObject3.optString("latestVersion");
                c3.b.d(optString, "it");
                String str3 = optString.length() > 0 ? optString : null;
                String optString2 = jSONObject3.optString("downloadUrl");
                c3.b.d(optString2, "it");
                String str4 = optString2.length() > 0 ? optString2 : null;
                String optString3 = jSONObject3.optString("promptMessage");
                c3.b.d(optString3, "it");
                if (optString3.length() <= 0) {
                    z3 = false;
                }
                return new b(optBoolean, optBoolean2, str3, str4, z3 ? optString3 : null, null, 32);
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static void b(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addFlags(1);
        if (Build.VERSION.SDK_INT >= 24) {
            String path = uri.getPath();
            if (path == null) {
                return;
            }
            File file = new File(path);
            if (file.exists()) {
                uri = FileProvider.a(context, context.getPackageName() + ".fileprovider").b(file);
            }
        }
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        try {
            context.startActivity(intent);
        } catch (Exception e4) {
            Log.e("VersionCheck", "install failed", e4);
        }
    }
}
