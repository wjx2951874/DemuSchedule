package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.LinkedHashSet;
import q2.k;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends k {

    /* renamed from: d, reason: collision with root package name */
    public final C0023a f2062d;

    /* renamed from: e, reason: collision with root package name */
    public final b f2063e;

    /* renamed from: f, reason: collision with root package name */
    public final c f2064f;
    public final d g;

    /* renamed from: h, reason: collision with root package name */
    public AnimatorSet f2065h;

    /* renamed from: i, reason: collision with root package name */
    public ValueAnimator f2066i;

    /* renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    public class C0023a implements TextWatcher {
        public C0023a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a aVar = a.this;
            if (aVar.f3405a.getSuffixText() != null) {
                return;
            }
            aVar.d(editable.length() > 0);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z3) {
            a.this.d((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z3);
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
        
            if ((r0.getText().length() > 0) != false) goto L11;
         */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.google.android.material.textfield.TextInputLayout r5) {
            /*
                r4 = this;
                android.widget.EditText r0 = r5.getEditText()
                boolean r1 = r0.hasFocus()
                r2 = 0
                if (r1 == 0) goto L1c
                android.text.Editable r1 = r0.getText()
                int r1 = r1.length()
                r3 = 1
                if (r1 <= 0) goto L18
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                if (r1 == 0) goto L1c
                goto L1d
            L1c:
                r3 = 0
            L1d:
                r5.setEndIconVisible(r3)
                r5.setEndIconCheckable(r2)
                com.google.android.material.textfield.a r5 = com.google.android.material.textfield.a.this
                com.google.android.material.textfield.a$b r1 = r5.f2063e
                r0.setOnFocusChangeListener(r1)
                com.google.android.material.textfield.a$a r5 = r5.f2062d
                r0.removeTextChangedListener(r5)
                r0.addTextChangedListener(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.a.c.a(com.google.android.material.textfield.TextInputLayout):void");
        }
    }

    public class d implements TextInputLayout.g {

        /* renamed from: com.google.android.material.textfield.a$d$a, reason: collision with other inner class name */
        public class RunnableC0024a implements Runnable {
            public final /* synthetic */ EditText c;

            public RunnableC0024a(EditText editText) {
                this.c = editText;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.c.removeTextChangedListener(a.this.f2062d);
            }
        }

        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i4) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i4 != 2) {
                return;
            }
            editText.post(new RunnableC0024a(editText));
            if (editText.getOnFocusChangeListener() == a.this.f2063e) {
                editText.setOnFocusChangeListener(null);
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            Editable text = aVar.f3405a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            TextInputLayout textInputLayout = aVar.f3405a;
            textInputLayout.k(textInputLayout.f2024g0, textInputLayout.f2028i0);
        }
    }

    public a(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2062d = new C0023a();
        this.f2063e = new b();
        this.f2064f = new c();
        this.g = new d();
    }

    @Override // q2.k
    public final void a() {
        Drawable c4 = e.a.c(this.f3406b, 2131165323);
        TextInputLayout textInputLayout = this.f3405a;
        textInputLayout.setEndIconDrawable(c4);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(2131755047));
        textInputLayout.setEndIconOnClickListener(new e());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f2019d0;
        c cVar = this.f2064f;
        linkedHashSet.add(cVar);
        if (textInputLayout.g != null) {
            cVar.a(textInputLayout);
        }
        textInputLayout.f2026h0.add(this.g);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(q1.a.f3382d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new q2.d(this));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = q1.a.f3380a;
        ofFloat2.setInterpolator(linearInterpolator);
        ofFloat2.setDuration(100L);
        ofFloat2.addUpdateListener(new q2.c(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2065h = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f2065h.addListener(new q2.a(this));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(linearInterpolator);
        ofFloat3.setDuration(100L);
        ofFloat3.addUpdateListener(new q2.c(this));
        this.f2066i = ofFloat3;
        ofFloat3.addListener(new q2.b(this));
    }

    @Override // q2.k
    public final void c(boolean z3) {
        if (this.f3405a.getSuffixText() == null) {
            return;
        }
        d(z3);
    }

    public final void d(boolean z3) {
        boolean z4 = this.f3405a.g() == z3;
        if (z3 && !this.f2065h.isRunning()) {
            this.f2066i.cancel();
            this.f2065h.start();
            if (z4) {
                this.f2065h.end();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f2065h.cancel();
        this.f2066i.start();
        if (z4) {
            this.f2066i.end();
        }
    }
}
