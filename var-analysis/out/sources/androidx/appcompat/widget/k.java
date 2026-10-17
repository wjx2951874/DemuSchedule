package androidx.appcompat.widget;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import g0.c;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class k extends EditText implements g0.r, g0.o {
    public final e c;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f535d;

    /* renamed from: e, reason: collision with root package name */
    public final z f536e;

    /* renamed from: f, reason: collision with root package name */
    public final j0.h f537f;

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k(Context context, AttributeSet attributeSet, int i4) {
        super(x0.a(context), attributeSet, 2130903341);
        v0.a(this, getContext());
        e eVar = new e(this);
        this.c = eVar;
        eVar.d(attributeSet, 2130903341);
        a0 a0Var = new a0(this);
        this.f535d = a0Var;
        a0Var.d(attributeSet, 2130903341);
        a0Var.b();
        this.f536e = new z(this);
        this.f537f = new j0.h();
    }

    @Override // g0.o
    public final g0.c a(g0.c cVar) {
        return this.f537f.a(this, cVar);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.c;
        if (eVar != null) {
            eVar.a();
        }
        a0 a0Var = this.f535d;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // g0.r
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // g0.r
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        z zVar;
        return (Build.VERSION.SDK_INT >= 28 || (zVar = this.f536e) == null) ? super.getTextClassifier() : zVar.a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection dVar;
        String[] strArr;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f535d.getClass();
        a0.f(this, onCreateInputConnection, editorInfo);
        androidx.navigation.s.x(onCreateInputConnection, editorInfo, this);
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        String[] strArr2 = (String[]) getTag(2131231177);
        if (onCreateInputConnection == null || strArr2 == null) {
            return onCreateInputConnection;
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 25) {
            editorInfo.contentMimeTypes = strArr2;
        } else {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr2);
            editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr2);
        }
        t tVar = new t(this);
        if (i4 >= 25) {
            dVar = new i0.c(onCreateInputConnection, tVar);
        } else {
            String[] strArr3 = i0.b.f2662a;
            if (i4 >= 25) {
                strArr = editorInfo.contentMimeTypes;
                if (strArr != null) {
                    strArr3 = strArr;
                }
            } else {
                Bundle bundle = editorInfo.extras;
                if (bundle != null) {
                    String[] stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                    if (stringArray == null) {
                        stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                    }
                    if (stringArray != null) {
                        strArr3 = stringArray;
                    }
                }
            }
            if (strArr3.length == 0) {
                return onCreateInputConnection;
            }
            dVar = new i0.d(onCreateInputConnection, tVar);
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDragEvent(android.view.DragEvent r5) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            r2 = 1
            if (r0 < r1) goto L8d
            java.lang.Object r0 = r5.getLocalState()
            if (r0 != 0) goto L8d
            java.util.WeakHashMap<android.view.View, java.lang.String> r0 = g0.s.f2530a
            r0 = 2131231177(0x7f0801c9, float:1.8078428E38)
            java.lang.Object r0 = r4.getTag(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            if (r0 != 0) goto L1c
            goto L8d
        L1c:
            android.content.Context r0 = r4.getContext()
        L20:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L32
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2b
            android.app.Activity r0 = (android.app.Activity) r0
            goto L33
        L2b:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto L20
        L32:
            r0 = 0
        L33:
            if (r0 != 0) goto L49
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Can't handle drop: no activity: view="
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ReceiveContent"
            android.util.Log.i(r1, r0)
            goto L8d
        L49:
            int r1 = r5.getAction()
            if (r1 != r2) goto L50
            goto L8d
        L50:
            int r1 = r5.getAction()
            r3 = 3
            if (r1 != r3) goto L8d
            a1.a.l(r0, r5)
            float r0 = r5.getX()
            float r1 = r5.getY()
            int r0 = r4.getOffsetForPosition(r0, r1)
            r4.beginBatchEdit()
            java.lang.CharSequence r1 = r4.getText()     // Catch: java.lang.Throwable -> L88
            android.text.Spannable r1 = (android.text.Spannable) r1     // Catch: java.lang.Throwable -> L88
            android.text.Selection.setSelection(r1, r0)     // Catch: java.lang.Throwable -> L88
            g0.c$a r0 = new g0.c$a     // Catch: java.lang.Throwable -> L88
            android.content.ClipData r1 = r5.getClipData()     // Catch: java.lang.Throwable -> L88
            r0.<init>(r1, r3)     // Catch: java.lang.Throwable -> L88
            g0.c r1 = new g0.c     // Catch: java.lang.Throwable -> L88
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L88
            g0.s.l(r4, r1)     // Catch: java.lang.Throwable -> L88
            r4.endBatchEdit()
            r0 = 1
            goto L8e
        L88:
            r5 = move-exception
            r4.endBatchEdit()
            throw r5
        L8d:
            r0 = 0
        L8e:
            if (r0 == 0) goto L91
            return r2
        L91:
            boolean r5 = super.onDragEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k.onDragEvent(android.view.DragEvent):boolean");
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i4) {
        if (i4 == 16908322 || i4 == 16908337) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (((String[]) getTag(2131231177)) != null) {
                ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
                ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() > 0) {
                    c.a aVar = new c.a(primaryClip, 1);
                    aVar.c = i4 != 16908322 ? 1 : 0;
                    g0.s.l(this, new g0.c(aVar));
                }
                r1 = 1;
            }
        }
        if (r1 != 0) {
            return true;
        }
        return super.onTextContextMenuItem(i4);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.c;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        e eVar = this.c;
        if (eVar != null) {
            eVar.f(i4);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.g.f(callback, this));
    }

    @Override // g0.r
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.c;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.c;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        a0 a0Var = this.f535d;
        if (a0Var != null) {
            a0Var.e(context, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        z zVar;
        if (Build.VERSION.SDK_INT >= 28 || (zVar = this.f536e) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            zVar.f643b = textClassifier;
        }
    }
}
