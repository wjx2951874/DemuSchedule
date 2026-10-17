package y0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.Calendar;
import javax.security.auth.x500.X500Principal;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f3920a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f3921b;

    public e(Context context) {
        c3.b.e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("ai_vision_config", 0);
        c3.b.d(sharedPreferences, "context.getSharedPrefere…g\", Context.MODE_PRIVATE)");
        this.f3920a = sharedPreferences;
        this.f3921b = context.getApplicationContext();
    }

    public final KeyStore a() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias("VarClassAiVisionToken")) {
            if (Build.VERSION.SDK_INT >= 23) {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("VarClassAiVisionToken", 3).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("PKCS1Padding").build());
                keyPairGenerator.generateKeyPair();
            } else {
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 30);
                KeyPairGeneratorSpec build = new KeyPairGeneratorSpec.Builder(this.f3921b).setAlias("VarClassAiVisionToken").setSubject(new X500Principal("CN=VarClassAiVisionToken")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
                c3.b.d(build, "Builder(appContext)\n    …ime)\n            .build()");
                KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator2.initialize(build);
                keyPairGenerator2.generateKeyPair();
            }
            keyStore.load(null);
        }
        return keyStore;
    }
}
