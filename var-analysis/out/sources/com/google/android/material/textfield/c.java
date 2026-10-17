package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import i2.m;
import java.util.LinkedHashSet;
import q2.k;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends k {

    /* renamed from: d, reason: collision with root package name */
    public final a f2089d;

    /* renamed from: e, reason: collision with root package name */
    public final b f2090e;

    /* renamed from: f, reason: collision with root package name */
    public final C0027c f2091f;

    public class a extends m {
        public a() {
        }

        @Override // i2.m, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
            c.this.c.setChecked(!c.d(r1));
        }
    }

    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            c cVar = c.this;
            cVar.c.setChecked(true ^ c.d(cVar));
            a aVar = cVar.f2089d;
            editText.removeTextChangedListener(aVar);
            editText.addTextChangedListener(aVar);
        }
    }

    /* renamed from: com.google.android.material.textfield.c$c, reason: collision with other inner class name */
    public class C0027c implements TextInputLayout.g {

        /* renamed from: com.google.android.material.textfield.c$c$a */
        public class a implements Runnable {
            public final /* synthetic */ EditText c;

            public a(EditText editText) {
                this.c = editText;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.c.removeTextChangedListener(c.this.f2089d);
            }
        }

        public C0027c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i4) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i4 != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new a(editText));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar = c.this;
            EditText editText = cVar.f3405a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(c.d(cVar) ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            TextInputLayout textInputLayout = cVar.f3405a;
            textInputLayout.k(textInputLayout.f2024g0, textInputLayout.f2028i0);
        }
    }

    public c(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2089d = new a();
        this.f2090e = new b();
        this.f2091f = new C0027c();
    }

    public static boolean d(c cVar) {
        EditText editText = cVar.f3405a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // q2.k
    public final void a() {
        Drawable c = e.a.c(this.f3406b, 2131165295);
        TextInputLayout textInputLayout = this.f3405a;
        textInputLayout.setEndIconDrawable(c);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(2131755107));
        textInputLayout.setEndIconOnClickListener(new d());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f2019d0;
        b bVar = this.f2090e;
        linkedHashSet.add(bVar);
        if (textInputLayout.g != null) {
            bVar.a(textInputLayout);
        }
        textInputLayout.f2026h0.add(this.f2091f);
        EditText editText = textInputLayout.getEditText();
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
