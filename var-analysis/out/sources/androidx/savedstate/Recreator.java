package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.u0;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.savedstate.a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;

@SuppressLint({"RestrictedApi"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
final class Recreator implements f {

    /* renamed from: a, reason: collision with root package name */
    public final c f1556a;

    public Recreator(c cVar) {
        this.f1556a = cVar;
    }

    @Override // androidx.lifecycle.f
    public final void c(h hVar, d.b bVar) {
        if (bVar != d.b.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        hVar.j().b(this);
        c cVar = this.f1556a;
        Bundle a4 = cVar.b().a("androidx.savedstate.Restarter");
        if (a4 == null) {
            return;
        }
        ArrayList<String> stringArrayList = a4.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            try {
                Class<? extends U> asSubclass = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(a.InterfaceC0014a.class);
                try {
                    Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        ((a.InterfaceC0014a) declaredConstructor.newInstance(new Object[0])).a(cVar);
                    } catch (Exception e4) {
                        throw new RuntimeException(u0.f("Failed to instantiate ", next), e4);
                    }
                } catch (NoSuchMethodException e5) {
                    throw new IllegalStateException("Class" + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
                }
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(u0.g("Class ", next, " wasn't found"), e6);
            }
        }
    }
}
