package g0;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import h0.d;
import h0.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class a {
    public static final View.AccessibilityDelegate c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f2474a;

    /* renamed from: b, reason: collision with root package name */
    public final C0040a f2475b;

    /* renamed from: g0.a$a, reason: collision with other inner class name */
    public static final class C0040a extends View.AccessibilityDelegate {

        /* renamed from: a, reason: collision with root package name */
        public final a f2476a;

        public C0040a(a aVar) {
            this.f2476a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f2476a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            h0.e b4 = this.f2476a.b(view);
            if (b4 != null) {
                return (AccessibilityNodeProvider) b4.f2586a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2476a.c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Object tag;
            Object tag2;
            Object tag3;
            int i4;
            boolean isAccessibilityHeading;
            boolean isScreenReaderFocusable;
            h0.d dVar = new h0.d(accessibilityNodeInfo);
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28) {
                isScreenReaderFocusable = view.isScreenReaderFocusable();
                tag = Boolean.valueOf(isScreenReaderFocusable);
            } else {
                tag = view.getTag(2131231178);
                if (!Boolean.class.isInstance(tag)) {
                    tag = null;
                }
            }
            Boolean bool = (Boolean) tag;
            boolean booleanValue = bool == null ? false : bool.booleanValue();
            if (i5 >= 28) {
                accessibilityNodeInfo.setScreenReaderFocusable(booleanValue);
            } else {
                dVar.g(1, booleanValue);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                isAccessibilityHeading = view.isAccessibilityHeading();
                tag2 = Boolean.valueOf(isAccessibilityHeading);
            } else {
                tag2 = view.getTag(2131231173);
                if (!Boolean.class.isInstance(tag2)) {
                    tag2 = null;
                }
            }
            Boolean bool2 = (Boolean) tag2;
            boolean booleanValue2 = bool2 == null ? false : bool2.booleanValue();
            if (i5 >= 28) {
                accessibilityNodeInfo.setHeading(booleanValue2);
            } else {
                dVar.g(2, booleanValue2);
            }
            CharSequence d4 = s.d(view);
            if (i5 >= 28) {
                accessibilityNodeInfo.setPaneTitle(d4);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", d4);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                tag3 = view.getStateDescription();
            } else {
                tag3 = view.getTag(2131231179);
                if (!CharSequence.class.isInstance(tag3)) {
                    tag3 = null;
                }
            }
            CharSequence charSequence = (CharSequence) tag3;
            if (i5 >= 30) {
                accessibilityNodeInfo.setStateDescription(charSequence);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
            }
            this.f2476a.d(view, dVar);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i5 < 26) {
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                SparseArray sparseArray = (SparseArray) view.getTag(2131231172);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                        if (((WeakReference) sparseArray.valueAt(i6)).get() == null) {
                            arrayList.add(Integer.valueOf(i6));
                        }
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        sparseArray.remove(((Integer) arrayList.get(i7)).intValue());
                    }
                }
                ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
                if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                    dVar.f2572a.getExtras().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", 2131230735);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(2131231172);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(2131231172, sparseArray2);
                    }
                    for (int i8 = 0; i8 < clickableSpanArr.length; i8++) {
                        ClickableSpan clickableSpan = clickableSpanArr[i8];
                        int i9 = 0;
                        while (true) {
                            if (i9 >= sparseArray2.size()) {
                                i4 = h0.d.f2571d;
                                h0.d.f2571d = i4 + 1;
                                break;
                            } else {
                                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i9)).get())) {
                                    i4 = sparseArray2.keyAt(i9);
                                    break;
                                }
                                i9++;
                            }
                        }
                        sparseArray2.put(i4, new WeakReference(clickableSpanArr[i8]));
                        ClickableSpan clickableSpan2 = clickableSpanArr[i8];
                        Spanned spanned = (Spanned) text;
                        dVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        dVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        dVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        dVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i4));
                    }
                }
            }
            List list = (List) view.getTag(2131231171);
            if (list == null) {
                list = Collections.emptyList();
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                dVar.b((d.a) list.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2476a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f2476a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i4, Bundle bundle) {
            return this.f2476a.g(view, i4, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i4) {
            this.f2476a.h(view, i4);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f2476a.i(view, accessibilityEvent);
        }
    }

    public a() {
        this(c);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f2474a = accessibilityDelegate;
        this.f2475b = new C0040a(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f2474a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public h0.e b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f2474a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new h0.e(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f2474a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, h0.d dVar) {
        this.f2474a.onInitializeAccessibilityNodeInfo(view, dVar.f2572a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f2474a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f2474a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i4, Bundle bundle) {
        boolean z3;
        WeakReference weakReference;
        boolean z4;
        List list = (List) view.getTag(2131231171);
        if (list == null) {
            list = Collections.emptyList();
        }
        boolean z5 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= list.size()) {
                break;
            }
            d.a aVar = (d.a) list.get(i5);
            if (aVar.a() == i4) {
                h0.f fVar = aVar.f2583d;
                if (fVar != null) {
                    Class<? extends f.a> cls = aVar.c;
                    if (cls != null) {
                        try {
                            cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass();
                        } catch (Exception e4) {
                            Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e4);
                        }
                    }
                    z3 = fVar.a(view);
                }
            } else {
                i5++;
            }
        }
        z3 = false;
        if (!z3) {
            z3 = this.f2474a.performAccessibilityAction(view, i4, bundle);
        }
        if (z3 || i4 != 2131230735) {
            return z3;
        }
        int i6 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(2131231172);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i6)) != null) {
            ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
            if (clickableSpan != null) {
                CharSequence text = view.createAccessibilityNodeInfo().getText();
                ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
                for (int i7 = 0; clickableSpanArr != null && i7 < clickableSpanArr.length; i7++) {
                    if (clickableSpan.equals(clickableSpanArr[i7])) {
                        z4 = true;
                        break;
                    }
                }
            }
            z4 = false;
            if (z4) {
                clickableSpan.onClick(view);
                z5 = true;
            }
        }
        return z5;
    }

    public void h(View view, int i4) {
        this.f2474a.sendAccessibilityEvent(view, i4);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f2474a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
