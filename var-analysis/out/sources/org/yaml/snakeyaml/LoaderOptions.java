package org.yaml.snakeyaml;

import org.yaml.snakeyaml.inspector.TagInspector;
import org.yaml.snakeyaml.inspector.UnTrustedTagInspector;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class LoaderOptions {
    private boolean allowDuplicateKeys = true;
    private boolean warnOnDuplicateKeys = true;
    private boolean wrappedToRootException = false;
    private int maxAliasesForCollections = 50;
    private boolean allowRecursiveKeys = false;
    private boolean processComments = false;
    private boolean enumCaseSensitive = true;
    private int nestingDepthLimit = 50;
    private int codePointLimit = 3145728;
    private boolean mergeOnCompose = false;
    private TagInspector tagInspector = new UnTrustedTagInspector();

    public final boolean getAllowRecursiveKeys() {
        return this.allowRecursiveKeys;
    }

    public final int getCodePointLimit() {
        return this.codePointLimit;
    }

    public final int getMaxAliasesForCollections() {
        return this.maxAliasesForCollections;
    }

    public final int getNestingDepthLimit() {
        return this.nestingDepthLimit;
    }

    public TagInspector getTagInspector() {
        return this.tagInspector;
    }

    public final boolean isAllowDuplicateKeys() {
        return this.allowDuplicateKeys;
    }

    public final boolean isEnumCaseSensitive() {
        return this.enumCaseSensitive;
    }

    public boolean isMergeOnCompose() {
        return this.mergeOnCompose;
    }

    public final boolean isProcessComments() {
        return this.processComments;
    }

    public final boolean isWarnOnDuplicateKeys() {
        return this.warnOnDuplicateKeys;
    }

    public final boolean isWrappedToRootException() {
        return this.wrappedToRootException;
    }

    public void setAllowDuplicateKeys(boolean z3) {
        this.allowDuplicateKeys = z3;
    }

    public void setAllowRecursiveKeys(boolean z3) {
        this.allowRecursiveKeys = z3;
    }

    public void setCodePointLimit(int i4) {
        this.codePointLimit = i4;
    }

    public void setEnumCaseSensitive(boolean z3) {
        this.enumCaseSensitive = z3;
    }

    public void setMaxAliasesForCollections(int i4) {
        this.maxAliasesForCollections = i4;
    }

    public void setMergeOnCompose(boolean z3) {
        this.mergeOnCompose = z3;
    }

    public void setNestingDepthLimit(int i4) {
        this.nestingDepthLimit = i4;
    }

    public LoaderOptions setProcessComments(boolean z3) {
        this.processComments = z3;
        return this;
    }

    public void setTagInspector(TagInspector tagInspector) {
        this.tagInspector = tagInspector;
    }

    public void setWarnOnDuplicateKeys(boolean z3) {
        this.warnOnDuplicateKeys = z3;
    }

    public void setWrappedToRootException(boolean z3) {
        this.wrappedToRootException = z3;
    }
}
