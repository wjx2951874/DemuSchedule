package g0;

import android.text.TextUtils;
import android.view.View;
import g0.s;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class u extends s.b<CharSequence> {
    public u() {
        super(2131231179, CharSequence.class, 64, 30);
    }

    @Override // g0.s.b
    public final CharSequence a(View view) {
        CharSequence stateDescription;
        stateDescription = view.getStateDescription();
        return stateDescription;
    }

    @Override // g0.s.b
    public final void b(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }

    @Override // g0.s.b
    public final boolean e(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
