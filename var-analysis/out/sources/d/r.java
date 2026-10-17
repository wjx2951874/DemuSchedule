package d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2270a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2271b;

    public r(int i4) {
        this.f2270a = i4;
        if (i4 == 1) {
            this.f2271b = new HashMap();
        } else if (i4 != 5) {
            this.f2271b = new ArrayDeque();
        } else {
            this.f2271b = new t2.d();
        }
    }

    public final void a(Exception exc) {
        t2.d dVar = (t2.d) this.f2271b;
        synchronized (dVar.f3595a) {
            if (!dVar.f3596b) {
                dVar.f3596b = true;
                dVar.f3597d = exc;
                dVar.a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Object obj) {
        t2.d dVar = (t2.d) this.f2271b;
        synchronized (dVar.f3595a) {
            if (!dVar.f3596b) {
                dVar.f3596b = true;
                dVar.c = obj;
                dVar.a();
            }
        }
    }

    public final String c(y0.c cVar, List list, y0.a aVar) {
        String str;
        String str2;
        BufferedReader bufferedReader;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        String optString;
        ArrayList arrayList = new ArrayList(h3.g.r(list, 10));
        Iterator it = list.iterator();
        while (true) {
            int i4 = 1;
            byte[] bArr = null;
            if (!it.hasNext()) {
                String obj = i3.j.Q(cVar.c).toString();
                JSONArray jSONArray = new JSONArray();
                JSONObject put = new JSONObject().put("type", "text");
                String[] strArr = new String[2];
                strArr[0] = "你是课程表图片识别工具。请从用户提供的一张或多张图片中识别课程表，并且只返回 XML。\n不要返回 Markdown，不要返回解释，不要使用代码块。\n\nXML 必须符合以下结构：\n<timetable>\n  <course>\n    <day>1</day>\n    <name>课程名</name>\n    <start>08:00</start>\n    <end>08:45</end>\n    <room>教室，没有则为空</room>\n    <weekType>all</weekType>\n    <keyword>短名，没有则为空</keyword>\n  </course>\n</timetable>\n\n字段规则：\nday 必须是 1-7，周一为 1，周日为 7。\nstart 和 end 必须是 HH:mm。\nweekType 只能是 all、a、b；没有 AB 周信息时填 all。\nkeyword 是适合小组件展示的短名，没有则留空。\n如果一个课程连续多节且图片没有给出具体时间，请按图片中能判断的节次推断整段开始和结束时间。\n无法可靠识别的课程不要输出。";
                int ordinal = aVar.ordinal();
                if (ordinal == 0) {
                    str = "用户明确选择：网格课表。\n这是一张二维课程表截图，不是课程列表。\n必须先识别顶部的星期列：一=day 1，二=day 2，三=day 3，四=day 4，五=day 5，六=day 6，日=day 7。\n必须根据课程卡片的横向位置确定 day。\n必须根据课程卡片顶部和底部对应的左侧节次时间确定 start 和 end。\n如果课程卡片跨越多节，start 使用第一节开始时间，end 使用最后一节结束时间。\n不要按从上到下、从左到右的阅读顺序给课程分配时间。\n顶部“第几周”和日期数字不是课程日期，不要把日期数字当作 day。\n底部导航、广告、状态栏不是课程，必须忽略。";
                } else if (ordinal == 1) {
                    str = "用户明确选择：列表课表。\n图片内容应按列表项解析，每个列表项通常已经包含星期、开始时间、结束时间、课程名、教室等信息。\n必须以列表项中明确写出的星期和时间为准。\n如果列表项没有星期或时间，不要从相邻列表项猜测，不可靠的课程不要输出。\n不要把手机状态栏、标题栏、按钮文字识别为课程。";
                } else {
                    if (ordinal != 2) {
                        throw new u2.a();
                    }
                    str = "用户选择：AI 自动识别课表类型。\n你必须先判断图片是二维网格课表还是列表课表，再按对应规则解析。\n如果是网格课表，必须根据横向星期列和纵向节次时间确定 day、start、end，不要按阅读顺序分配。\n如果是列表课表，必须以列表项中明确写出的星期和时间为准。\n如果无法可靠判断课表类型，只输出能可靠识别的课程。";
                }
                strArr[1] = str;
                jSONArray.put(put.put("text", v2.h.v(v2.e.i(strArr), "\n\n", null, null, null, 62)));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    jSONArray.put(new JSONObject().put("type", "image_url").put("image_url", new JSONObject().put("url", (String) it2.next())));
                }
                JSONObject put2 = new JSONObject().put("model", obj).put("messages", new JSONArray().put(new JSONObject().put("role", "user").put("content", jSONArray))).put("temperature", 0);
                c3.b.d(put2, "JSONObject()\n           …   .put(\"temperature\", 0)");
                URLConnection openConnection = new URL(i3.j.Q(cVar.f3918a).toString()).openConnection();
                if (openConnection == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(120000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                httpURLConnection.setRequestProperty("Authorization", "Bearer " + i3.j.Q(cVar.f3919b).toString());
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    String jSONObject = put2.toString();
                    c3.b.d(jSONObject, "payload.toString()");
                    Charset charset = i3.a.f2744a;
                    byte[] bytes = jSONObject.getBytes(charset);
                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                    outputStream.write(bytes);
                    u2.d dVar = u2.d.f3706a;
                    v2.e.b(outputStream, null);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 <= responseCode && responseCode < 300) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        c3.b.d(inputStream, "conn.inputStream");
                        Reader inputStreamReader = new InputStreamReader(inputStream, charset);
                        bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            str2 = v2.e.l(bufferedReader);
                            v2.e.b(bufferedReader, null);
                        } finally {
                        }
                    } else {
                        InputStream errorStream = httpURLConnection.getErrorStream();
                        if (errorStream != null) {
                            Reader inputStreamReader2 = new InputStreamReader(errorStream, charset);
                            bufferedReader = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                            try {
                                str2 = v2.e.l(bufferedReader);
                                v2.e.b(bufferedReader, null);
                            } finally {
                            }
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                    }
                    httpURLConnection.disconnect();
                    if (!(200 <= responseCode && responseCode < 300)) {
                        throw new IllegalStateException(("AI 请求失败：HTTP " + responseCode + ' ' + i3.k.R(180, str2)).toString());
                    }
                    JSONObject jSONObject2 = new JSONObject(str2);
                    JSONArray optJSONArray = jSONObject2.optJSONArray("choices");
                    if (optJSONArray != null && (optJSONObject = optJSONArray.optJSONObject(0)) != null && (optJSONObject2 = optJSONObject.optJSONObject("message")) != null && (optString = optJSONObject2.optString("content")) != null) {
                        if (!(!i3.g.v(optString))) {
                            optString = null;
                        }
                        if (optString != null) {
                            return optString;
                        }
                    }
                    String optString2 = jSONObject2.optString("output_text");
                    c3.b.d(optString2, "it");
                    if (!(!i3.g.v(optString2))) {
                        optString2 = null;
                    }
                    if (optString2 != null) {
                        return optString2;
                    }
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("output");
                    if (optJSONArray2 != null) {
                        int length = optJSONArray2.length();
                        for (int i5 = 0; i5 < length; i5++) {
                            JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i5);
                            JSONArray optJSONArray3 = optJSONObject3 != null ? optJSONObject3.optJSONArray("content") : null;
                            if (optJSONArray3 != null) {
                                int length2 = optJSONArray3.length();
                                for (int i6 = 0; i6 < length2; i6++) {
                                    JSONObject optJSONObject4 = optJSONArray3.optJSONObject(i6);
                                    String optString3 = optJSONObject4 != null ? optJSONObject4.optString("text") : null;
                                    if (optString3 == null) {
                                        optString3 = "";
                                    }
                                    if (!i3.g.v(optString3)) {
                                        return optString3;
                                    }
                                }
                            }
                        }
                    }
                    throw new IllegalStateException("AI 响应中没有可解析的文本".toString());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        v2.e.b(outputStream, th);
                        throw th2;
                    }
                }
            }
            Uri uri = (Uri) it.next();
            StringBuilder sb = new StringBuilder("data:image/jpeg;base64,");
            InputStream openInputStream = ((Context) this.f2271b).getContentResolver().openInputStream(uri);
            if (openInputStream != null) {
                try {
                    byte[] k4 = v2.e.k(openInputStream);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(k4, 0, k4.length, options);
                    int i7 = options.outWidth;
                    int i8 = options.outHeight;
                    int i9 = 1;
                    while (true) {
                        if (i7 / i9 <= 1600 && i8 / i9 <= 1600) {
                            break;
                        }
                        i9 *= 2;
                    }
                    if (i9 >= 1) {
                        i4 = i9;
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i4;
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(k4, 0, k4.length, options2);
                    if (decodeByteArray != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                            decodeByteArray.recycle();
                            k4 = byteArrayOutputStream.toByteArray();
                            v2.e.b(byteArrayOutputStream, null);
                        } finally {
                        }
                    }
                    v2.e.b(openInputStream, null);
                    bArr = k4;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        v2.e.b(openInputStream, th3);
                        throw th4;
                    }
                }
            }
            if (bArr == null) {
                throw new IllegalStateException("无法读取图片".toString());
            }
            String encodeToString = Base64.encodeToString(bArr, 2);
            c3.b.d(encodeToString, "encodeToString(bytes, Base64.NO_WRAP)");
            sb.append(encodeToString);
            arrayList.add(sb.toString());
        }
    }

    public final String toString() {
        switch (this.f2270a) {
            case 6:
                return (String) this.f2271b;
            default:
                return super.toString();
        }
    }

    public r(AiTimetableImportActivity aiTimetableImportActivity) {
        this.f2270a = 4;
        this.f2271b = aiTimetableImportActivity;
    }

    public r(String str) {
        this.f2270a = 6;
        this.f2271b = str;
    }
}
