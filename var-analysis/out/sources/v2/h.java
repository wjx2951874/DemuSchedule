package v2;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class h extends g {
    public static final <T> List<T> A(Iterable<? extends T> iterable) {
        c3.b.e(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        j jVar = j.c;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return jVar;
            }
            if (size != 1) {
                return B(collection);
            }
            List<T> singletonList = Collections.singletonList(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            c3.b.d(singletonList, "singletonList(element)");
            return singletonList;
        }
        List<T> C = C(iterable);
        ArrayList arrayList = (ArrayList) C;
        int size2 = arrayList.size();
        if (size2 == 0) {
            return jVar;
        }
        if (size2 != 1) {
            return C;
        }
        List<T> singletonList2 = Collections.singletonList(arrayList.get(0));
        c3.b.d(singletonList2, "singletonList(element)");
        return singletonList2;
    }

    public static final ArrayList B(Collection collection) {
        c3.b.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final <T> List<T> C(Iterable<? extends T> iterable) {
        c3.b.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return B((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        z(iterable, arrayList);
        return arrayList;
    }

    public static final Set D(List list) {
        c3.b.e(list, "<this>");
        l lVar = l.c;
        int size = list.size();
        if (size == 0) {
            return lVar;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(e.j(list.size()));
            z(list, linkedHashSet);
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(list.get(0));
        c3.b.d(singleton, "singleton(element)");
        return singleton;
    }

    public static final Object u(int i4, List list) {
        if (i4 < 0 || i4 > list.size() - 1) {
            return null;
        }
        return list.get(i4);
    }

    public static String v(Iterable iterable, String str, String str2, String str3, b3.b bVar, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        if ((i4 & 2) != 0) {
            str2 = "";
        }
        if ((i4 & 4) != 0) {
            str3 = "";
        }
        int i5 = 0;
        int i6 = (i4 & 8) != 0 ? -1 : 0;
        String str4 = (i4 & 16) != 0 ? "..." : null;
        if ((i4 & 32) != 0) {
            bVar = null;
        }
        c3.b.e(iterable, "<this>");
        c3.b.e(str2, "prefix");
        c3.b.e(str3, "postfix");
        c3.b.e(str4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        for (Object obj : iterable) {
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) str);
            }
            if (i6 >= 0 && i5 > i6) {
                break;
            }
            e.a(sb, obj, bVar);
        }
        if (i6 >= 0 && i5 > i6) {
            sb.append((CharSequence) str4);
        }
        sb.append((CharSequence) str3);
        String sb2 = sb.toString();
        c3.b.d(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static final <T extends Comparable<? super T>> List<T> w(Iterable<? extends T> iterable) {
        c3.b.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> C = C(iterable);
            if (C.size() > 1) {
                Collections.sort(C);
            }
            return C;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return A(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Comparable[] comparableArr = (Comparable[]) array;
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return d.L(comparableArr);
    }

    public static final List x(AbstractCollection abstractCollection, Comparator comparator) {
        if (abstractCollection.size() <= 1) {
            return A(abstractCollection);
        }
        Object[] array = abstractCollection.toArray(new Object[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List asList = Arrays.asList(array);
        c3.b.d(asList, "asList(this)");
        return asList;
    }

    public static final byte[] y(Collection<Byte> collection) {
        c3.b.e(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator<Byte> it = collection.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            bArr[i4] = it.next().byteValue();
            i4++;
        }
        return bArr;
    }

    public static final void z(Iterable iterable, AbstractCollection abstractCollection) {
        c3.b.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }
}
