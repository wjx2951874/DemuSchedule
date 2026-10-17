package org.yaml.snakeyaml.util;

import java.util.AbstractList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ArrayUtils {

    public static class CompositeUnmodifiableArrayList<E> extends AbstractList<E> {
        private final E[] array1;
        private final E[] array2;

        public CompositeUnmodifiableArrayList(E[] eArr, E[] eArr2) {
            this.array1 = eArr;
            this.array2 = eArr2;
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i4) {
            E[] eArr = this.array1;
            if (i4 < eArr.length) {
                return eArr[i4];
            }
            int length = i4 - eArr.length;
            E[] eArr2 = this.array2;
            if (length < eArr2.length) {
                return eArr2[i4 - eArr.length];
            }
            throw new IndexOutOfBoundsException("Index: " + i4 + ", Size: " + size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.array1.length + this.array2.length;
        }
    }

    public static class UnmodifiableArrayList<E> extends AbstractList<E> {
        private final E[] array;

        public UnmodifiableArrayList(E[] eArr) {
            this.array = eArr;
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i4) {
            E[] eArr = this.array;
            if (i4 < eArr.length) {
                return eArr[i4];
            }
            throw new IndexOutOfBoundsException("Index: " + i4 + ", Size: " + size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.array.length;
        }
    }

    private ArrayUtils() {
    }

    public static <E> List<E> toUnmodifiableCompositeList(E[] eArr, E[] eArr2) {
        return eArr.length == 0 ? toUnmodifiableList(eArr2) : eArr2.length == 0 ? toUnmodifiableList(eArr) : new CompositeUnmodifiableArrayList(eArr, eArr2);
    }

    public static <E> List<E> toUnmodifiableList(E[] eArr) {
        return eArr.length == 0 ? Collections.emptyList() : new UnmodifiableArrayList(eArr);
    }
}
