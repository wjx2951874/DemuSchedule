package org.yaml.snakeyaml.util;

import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ArrayStack<T> {
    private final ArrayList<T> stack;

    public ArrayStack(int i4) {
        this.stack = new ArrayList<>(i4);
    }

    public void clear() {
        this.stack.clear();
    }

    public boolean isEmpty() {
        return this.stack.isEmpty();
    }

    public T pop() {
        return this.stack.remove(r0.size() - 1);
    }

    public void push(T t) {
        this.stack.add(t);
    }
}
