package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.navigation.q;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@q.a("activity")
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends q<C0008a> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1115a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f1116b;

    /* renamed from: androidx.navigation.a$a, reason: collision with other inner class name */
    public static class C0008a extends i {

        /* renamed from: k, reason: collision with root package name */
        public Intent f1117k;

        /* renamed from: l, reason: collision with root package name */
        public String f1118l;

        public C0008a(q<? extends C0008a> qVar) {
            super(qVar);
        }

        @Override // androidx.navigation.i
        public final void e(Context context, AttributeSet attributeSet) {
            super.e(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s.c);
            String string = obtainAttributes.getString(4);
            if (string != null) {
                string = string.replace("${applicationId}", context.getPackageName());
            }
            if (this.f1117k == null) {
                this.f1117k = new Intent();
            }
            this.f1117k.setPackage(string);
            String string2 = obtainAttributes.getString(0);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                ComponentName componentName = new ComponentName(context, string2);
                if (this.f1117k == null) {
                    this.f1117k = new Intent();
                }
                this.f1117k.setComponent(componentName);
            }
            String string3 = obtainAttributes.getString(1);
            if (this.f1117k == null) {
                this.f1117k = new Intent();
            }
            this.f1117k.setAction(string3);
            String string4 = obtainAttributes.getString(2);
            if (string4 != null) {
                Uri parse = Uri.parse(string4);
                if (this.f1117k == null) {
                    this.f1117k = new Intent();
                }
                this.f1117k.setData(parse);
            }
            this.f1118l = obtainAttributes.getString(3);
            obtainAttributes.recycle();
        }

        @Override // androidx.navigation.i
        public final String toString() {
            Intent intent = this.f1117k;
            ComponentName component = intent == null ? null : intent.getComponent();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (component != null) {
                sb.append(" class=");
                sb.append(component.getClassName());
            } else {
                Intent intent2 = this.f1117k;
                String action = intent2 != null ? intent2.getAction() : null;
                if (action != null) {
                    sb.append(" action=");
                    sb.append(action);
                }
            }
            return sb.toString();
        }
    }

    public a(Context context) {
        this.f1115a = context;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.f1116b = (Activity) context;
                return;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
    }

    @Override // androidx.navigation.q
    public final C0008a a() {
        return new C0008a(this);
    }

    @Override // androidx.navigation.q
    public final i b(i iVar, Bundle bundle, n nVar) {
        Intent intent;
        int intExtra;
        C0008a c0008a = (C0008a) iVar;
        if (c0008a.f1117k == null) {
            throw new IllegalStateException("Destination " + c0008a.f1154e + " does not have an Intent set.");
        }
        Intent intent2 = new Intent(c0008a.f1117k);
        if (bundle != null) {
            intent2.putExtras(bundle);
            String str = c0008a.f1118l;
            if (!TextUtils.isEmpty(str)) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String group = matcher.group(1);
                    if (!bundle.containsKey(group)) {
                        throw new IllegalArgumentException("Could not find " + group + " in " + bundle + " to fill data pattern " + str);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(bundle.get(group).toString()));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        Context context = this.f1115a;
        if (!(context instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        if (nVar != null && nVar.f1170a) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.f1116b;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", c0008a.f1154e);
        Resources resources = context.getResources();
        if (nVar != null) {
            int i4 = nVar.f1174f;
            int i5 = nVar.g;
            if ((i4 <= 0 || !resources.getResourceTypeName(i4).equals("animator")) && (i5 <= 0 || !resources.getResourceTypeName(i5).equals("animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i4);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i5);
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(i4) + " and popExit resource " + resources.getResourceName(i5) + "when launching " + c0008a);
            }
        }
        context.startActivity(intent2);
        if (nVar == null || activity == null) {
            return null;
        }
        int i6 = nVar.f1172d;
        int i7 = nVar.f1173e;
        if ((i6 <= 0 || !resources.getResourceTypeName(i6).equals("animator")) && (i7 <= 0 || !resources.getResourceTypeName(i7).equals("animator"))) {
            if (i6 < 0 && i7 < 0) {
                return null;
            }
            activity.overridePendingTransition(Math.max(i6, 0), Math.max(i7, 0));
            return null;
        }
        Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(i6) + " and exit resource " + resources.getResourceName(i7) + "when launching " + c0008a);
        return null;
    }

    @Override // androidx.navigation.q
    public final boolean e() {
        Activity activity = this.f1116b;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
