package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.error.Mark;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
final class SimpleKey {
    private final int column;
    private final int index;
    private final int line;
    private final Mark mark;
    private final boolean required;
    private final int tokenNumber;

    public SimpleKey(int i4, boolean z3, int i5, int i6, int i7, Mark mark) {
        this.tokenNumber = i4;
        this.required = z3;
        this.index = i5;
        this.line = i6;
        this.column = i7;
        this.mark = mark;
    }

    public int getColumn() {
        return this.column;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLine() {
        return this.line;
    }

    public Mark getMark() {
        return this.mark;
    }

    public int getTokenNumber() {
        return this.tokenNumber;
    }

    public boolean isRequired() {
        return this.required;
    }

    public String toString() {
        return "SimpleKey - tokenNumber=" + this.tokenNumber + " required=" + this.required + " index=" + this.index + " line=" + this.line + " column=" + this.column;
    }
}
