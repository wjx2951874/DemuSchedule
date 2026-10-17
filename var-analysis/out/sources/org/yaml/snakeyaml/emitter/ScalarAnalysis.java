package org.yaml.snakeyaml.emitter;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class ScalarAnalysis {
    private final boolean allowBlock;
    private final boolean allowBlockPlain;
    private final boolean allowFlowPlain;
    private final boolean allowSingleQuoted;
    private final boolean empty;
    private final boolean multiline;
    private final String scalar;

    public ScalarAnalysis(String str, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.scalar = str;
        this.empty = z3;
        this.multiline = z4;
        this.allowFlowPlain = z5;
        this.allowBlockPlain = z6;
        this.allowSingleQuoted = z7;
        this.allowBlock = z8;
    }

    public String getScalar() {
        return this.scalar;
    }

    public boolean isAllowBlock() {
        return this.allowBlock;
    }

    public boolean isAllowBlockPlain() {
        return this.allowBlockPlain;
    }

    public boolean isAllowFlowPlain() {
        return this.allowFlowPlain;
    }

    public boolean isAllowSingleQuoted() {
        return this.allowSingleQuoted;
    }

    public boolean isEmpty() {
        return this.empty;
    }

    public boolean isMultiline() {
        return this.multiline;
    }
}
