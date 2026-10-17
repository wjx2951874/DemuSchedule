package i3;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends c3.c implements b3.c<CharSequence, Integer, u2.b<? extends Integer, ? extends Integer>> {
    public final /* synthetic */ List<String> c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List<String> list, boolean z3) {
        super(2);
        this.c = list;
        this.f2754d = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b3.c
    public final u2.b<? extends Integer, ? extends Integer> b(CharSequence charSequence, Integer num) {
        Object obj;
        u2.b bVar;
        Object obj2;
        CharSequence charSequence2 = charSequence;
        int intValue = num.intValue();
        c3.b.e(charSequence2, "$this$$receiver");
        boolean z3 = this.f2754d;
        List<String> list = this.c;
        if (z3 || list.size() != 1) {
            if (intValue < 0) {
                intValue = 0;
            }
            f3.c cVar = new f3.c(intValue, charSequence2.length());
            boolean z4 = charSequence2 instanceof String;
            int i4 = cVar.f2469e;
            int i5 = cVar.f2468d;
            if (z4) {
                if ((i4 > 0 && intValue <= i5) || (i4 < 0 && i5 <= intValue)) {
                    while (true) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            String str = (String) obj2;
                            if (g.w(0, intValue, str.length(), str, (String) charSequence2, z3)) {
                                break;
                            }
                        }
                        String str2 = (String) obj2;
                        if (str2 == null) {
                            if (intValue == i5) {
                                break;
                            }
                            intValue += i4;
                        } else {
                            bVar = new u2.b(Integer.valueOf(intValue), str2);
                            break;
                        }
                    }
                }
                bVar = null;
            } else {
                if ((i4 > 0 && intValue <= i5) || (i4 < 0 && i5 <= intValue)) {
                    while (true) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            String str3 = (String) obj;
                            if (j.J(str3, charSequence2, intValue, str3.length(), z3)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (intValue == i5) {
                                break;
                            }
                            intValue += i4;
                        } else {
                            bVar = new u2.b(Integer.valueOf(intValue), str4);
                            break;
                        }
                    }
                }
                bVar = null;
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = list.get(0);
            int E = j.E(charSequence2, str5, intValue, false, 4);
            if (E >= 0) {
                bVar = new u2.b(Integer.valueOf(E), str5);
            }
            bVar = null;
        }
        if (bVar == null) {
            return null;
        }
        return new u2.b<>(bVar.c, Integer.valueOf(((String) bVar.f3705d).length()));
    }
}
