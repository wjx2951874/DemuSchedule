package org.yaml.snakeyaml.scanner;

import androidx.fragment.app.u0;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.comments.CommentType;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.tokens.AliasToken;
import org.yaml.snakeyaml.tokens.AnchorToken;
import org.yaml.snakeyaml.tokens.BlockEndToken;
import org.yaml.snakeyaml.tokens.BlockEntryToken;
import org.yaml.snakeyaml.tokens.BlockMappingStartToken;
import org.yaml.snakeyaml.tokens.BlockSequenceStartToken;
import org.yaml.snakeyaml.tokens.CommentToken;
import org.yaml.snakeyaml.tokens.DirectiveToken;
import org.yaml.snakeyaml.tokens.DocumentEndToken;
import org.yaml.snakeyaml.tokens.DocumentStartToken;
import org.yaml.snakeyaml.tokens.FlowEntryToken;
import org.yaml.snakeyaml.tokens.FlowMappingEndToken;
import org.yaml.snakeyaml.tokens.FlowMappingStartToken;
import org.yaml.snakeyaml.tokens.FlowSequenceEndToken;
import org.yaml.snakeyaml.tokens.FlowSequenceStartToken;
import org.yaml.snakeyaml.tokens.KeyToken;
import org.yaml.snakeyaml.tokens.ScalarToken;
import org.yaml.snakeyaml.tokens.StreamEndToken;
import org.yaml.snakeyaml.tokens.StreamStartToken;
import org.yaml.snakeyaml.tokens.TagToken;
import org.yaml.snakeyaml.tokens.TagTuple;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.ValueToken;
import org.yaml.snakeyaml.util.ArrayStack;
import org.yaml.snakeyaml.util.UriEncoder;
import p.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class ScannerImpl implements Scanner {
    public static final Map<Character, Integer> ESCAPE_CODES;
    public static final Map<Character, String> ESCAPE_REPLACEMENTS;
    private static final Pattern NOT_HEXA = Pattern.compile("[^0-9A-Fa-f]");
    private final ArrayStack<Integer> indents;
    private Token lastToken;
    private final LoaderOptions loaderOptions;
    private final boolean parseComments;
    private final Map<Integer, SimpleKey> possibleSimpleKeys;
    private final StreamReader reader;
    private final List<Token> tokens;
    private boolean done = false;
    private int flowLevel = 0;
    private int tokensTaken = 0;
    private int indent = -1;
    private boolean allowSimpleKey = true;

    public static class Chomping {
        private final int increment;
        private final Boolean value;

        public Chomping(Boolean bool, int i4) {
            this.value = bool;
            this.increment = i4;
        }

        public boolean chompTailIsNotFalse() {
            Boolean bool = this.value;
            return bool == null || bool.booleanValue();
        }

        public boolean chompTailIsTrue() {
            Boolean bool = this.value;
            return bool != null && bool.booleanValue();
        }

        public int getIncrement() {
            return this.increment;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        ESCAPE_REPLACEMENTS = hashMap;
        HashMap hashMap2 = new HashMap();
        ESCAPE_CODES = hashMap2;
        hashMap.put('0', "\u0000");
        hashMap.put('a', "\u0007");
        hashMap.put('b', "\b");
        hashMap.put('t', "\t");
        hashMap.put('n', "\n");
        hashMap.put('v', "\u000b");
        hashMap.put('f', "\f");
        hashMap.put('r', "\r");
        hashMap.put('e', "\u001b");
        hashMap.put(' ', " ");
        hashMap.put('\"', "\"");
        hashMap.put('\\', "\\");
        hashMap.put('N', "\u0085");
        hashMap.put('_', " ");
        hashMap.put('L', "\u2028");
        hashMap.put('P', "\u2029");
        hashMap2.put('x', 2);
        hashMap2.put('u', 4);
        hashMap2.put('U', 8);
    }

    public ScannerImpl(StreamReader streamReader, LoaderOptions loaderOptions) {
        if (loaderOptions == null) {
            throw new NullPointerException("LoaderOptions must be provided.");
        }
        this.parseComments = loaderOptions.isProcessComments();
        this.reader = streamReader;
        this.tokens = new ArrayList(100);
        this.indents = new ArrayStack<>(10);
        this.possibleSimpleKeys = new LinkedHashMap();
        this.loaderOptions = loaderOptions;
        fetchStreamStart();
    }

    private void addAllTokens(List<Token> list) {
        this.lastToken = list.get(list.size() - 1);
        this.tokens.addAll(list);
    }

    private boolean addIndent(int i4) {
        int i5 = this.indent;
        if (i5 >= i4) {
            return false;
        }
        this.indents.push(Integer.valueOf(i5));
        this.indent = i4;
        return true;
    }

    private void addToken(int i4, Token token) {
        if (i4 == this.tokens.size()) {
            this.lastToken = token;
        }
        this.tokens.add(i4, token);
    }

    private void addToken(Token token) {
        this.lastToken = token;
        this.tokens.add(token);
    }

    private boolean atEndOfPlain() {
        int i4;
        int column = this.reader.getColumn();
        int i5 = 0;
        while (true) {
            int peek = this.reader.peek(i5);
            if (peek == 0 || !Constant.NULL_BL_T_LINEBR.has(peek)) {
                break;
            }
            i5++;
            column = (Constant.LINEBR.has(peek) || (peek == 13 && this.reader.peek(i5 + 1) == 10) || peek == 65279) ? 0 : column + 1;
        }
        if (this.reader.peek(i5) == 35 || this.reader.peek(i5 + 1) == 0 || ((i4 = this.flowLevel) == 0 && column < this.indent)) {
            return true;
        }
        if (i4 == 0) {
            int i6 = 1;
            while (true) {
                int i7 = i5 + i6;
                int peek2 = this.reader.peek(i7);
                if (peek2 == 0) {
                    break;
                }
                Constant constant = Constant.NULL_BL_T_LINEBR;
                if (constant.has(peek2)) {
                    break;
                }
                if (peek2 == 58 && constant.has(this.reader.peek(i7 + 1))) {
                    return true;
                }
                i6++;
            }
        }
        return false;
    }

    private boolean checkBlockEntry() {
        return Constant.NULL_BL_T_LINEBR.has(this.reader.peek(1));
    }

    private boolean checkDirective() {
        return this.reader.getColumn() == 0;
    }

    private boolean checkDocumentEnd() {
        return this.reader.getColumn() == 0 && "...".equals(this.reader.prefix(3)) && Constant.NULL_BL_T_LINEBR.has(this.reader.peek(3));
    }

    private boolean checkDocumentStart() {
        return this.reader.getColumn() == 0 && "---".equals(this.reader.prefix(3)) && Constant.NULL_BL_T_LINEBR.has(this.reader.peek(3));
    }

    private boolean checkKey() {
        if (this.flowLevel != 0) {
            return true;
        }
        return Constant.NULL_BL_T_LINEBR.has(this.reader.peek(1));
    }

    private boolean checkPlain() {
        int peek = this.reader.peek();
        Constant constant = Constant.NULL_BL_T_LINEBR;
        if (constant.hasNo(peek, "-?:,[]{}#&*!|>'\"%@`")) {
            return true;
        }
        if (constant.hasNo(this.reader.peek(1))) {
            if (peek == 45) {
                return true;
            }
            if (this.flowLevel == 0 && "?:".indexOf(peek) != -1) {
                return true;
            }
        }
        return false;
    }

    private boolean checkValue() {
        if (this.flowLevel != 0) {
            return true;
        }
        return Constant.NULL_BL_T_LINEBR.has(this.reader.peek(1));
    }

    private String escapeChar(String str) {
        for (Character ch : ESCAPE_REPLACEMENTS.keySet()) {
            if (ESCAPE_REPLACEMENTS.get(ch).equals(str)) {
                return "\\" + ch;
            }
        }
        return str;
    }

    private void fetchAlias() {
        savePossibleSimpleKey();
        this.allowSimpleKey = false;
        addToken(scanAnchor(false));
    }

    private void fetchAnchor() {
        savePossibleSimpleKey();
        this.allowSimpleKey = false;
        addToken(scanAnchor(true));
    }

    private void fetchBlockEntry() {
        if (this.flowLevel == 0) {
            if (!this.allowSimpleKey) {
                throw new ScannerException(null, null, "sequence entries are not allowed here", this.reader.getMark());
            }
            if (addIndent(this.reader.getColumn())) {
                Mark mark = this.reader.getMark();
                addToken(new BlockSequenceStartToken(mark, mark));
            }
        }
        this.allowSimpleKey = true;
        removePossibleSimpleKey();
        Mark mark2 = this.reader.getMark();
        this.reader.forward();
        addToken(new BlockEntryToken(mark2, this.reader.getMark()));
    }

    private void fetchBlockScalar(char c) {
        this.allowSimpleKey = true;
        removePossibleSimpleKey();
        addAllTokens(scanBlockScalar(c));
    }

    private void fetchDirective() {
        unwindIndent(-1);
        removePossibleSimpleKey();
        this.allowSimpleKey = false;
        addAllTokens(scanDirective());
    }

    private void fetchDocumentEnd() {
        fetchDocumentIndicator(false);
    }

    private void fetchDocumentIndicator(boolean z3) {
        unwindIndent(-1);
        removePossibleSimpleKey();
        this.allowSimpleKey = false;
        Mark mark = this.reader.getMark();
        this.reader.forward(3);
        Mark mark2 = this.reader.getMark();
        addToken(z3 ? new DocumentStartToken(mark, mark2) : new DocumentEndToken(mark, mark2));
    }

    private void fetchDocumentStart() {
        fetchDocumentIndicator(true);
    }

    private void fetchDouble() {
        fetchFlowScalar('\"');
    }

    private void fetchFlowCollectionEnd(boolean z3) {
        removePossibleSimpleKey();
        this.flowLevel--;
        this.allowSimpleKey = false;
        Mark mark = this.reader.getMark();
        this.reader.forward();
        Mark mark2 = this.reader.getMark();
        addToken(z3 ? new FlowMappingEndToken(mark, mark2) : new FlowSequenceEndToken(mark, mark2));
    }

    private void fetchFlowCollectionStart(boolean z3) {
        savePossibleSimpleKey();
        this.flowLevel++;
        this.allowSimpleKey = true;
        Mark mark = this.reader.getMark();
        this.reader.forward(1);
        Mark mark2 = this.reader.getMark();
        addToken(z3 ? new FlowMappingStartToken(mark, mark2) : new FlowSequenceStartToken(mark, mark2));
    }

    private void fetchFlowEntry() {
        this.allowSimpleKey = true;
        removePossibleSimpleKey();
        Mark mark = this.reader.getMark();
        this.reader.forward();
        addToken(new FlowEntryToken(mark, this.reader.getMark()));
    }

    private void fetchFlowMappingEnd() {
        fetchFlowCollectionEnd(true);
    }

    private void fetchFlowMappingStart() {
        fetchFlowCollectionStart(true);
    }

    private void fetchFlowScalar(char c) {
        savePossibleSimpleKey();
        this.allowSimpleKey = false;
        addToken(scanFlowScalar(c));
    }

    private void fetchFlowSequenceEnd() {
        fetchFlowCollectionEnd(false);
    }

    private void fetchFlowSequenceStart() {
        fetchFlowCollectionStart(false);
    }

    private void fetchFolded() {
        fetchBlockScalar('>');
    }

    private void fetchKey() {
        if (this.flowLevel == 0) {
            if (!this.allowSimpleKey) {
                throw new ScannerException(null, null, "mapping keys are not allowed here", this.reader.getMark());
            }
            if (addIndent(this.reader.getColumn())) {
                Mark mark = this.reader.getMark();
                addToken(new BlockMappingStartToken(mark, mark));
            }
        }
        this.allowSimpleKey = this.flowLevel == 0;
        removePossibleSimpleKey();
        Mark mark2 = this.reader.getMark();
        this.reader.forward();
        addToken(new KeyToken(mark2, this.reader.getMark()));
    }

    private void fetchLiteral() {
        fetchBlockScalar('|');
    }

    private void fetchMoreTokens() {
        if (this.reader.getDocumentIndex() > this.loaderOptions.getCodePointLimit()) {
            throw new YAMLException("The incoming YAML document exceeds the limit: " + this.loaderOptions.getCodePointLimit() + " code points.");
        }
        scanToNextToken();
        stalePossibleSimpleKeys();
        unwindIndent(this.reader.getColumn());
        int peek = this.reader.peek();
        if (peek == 0) {
            fetchStreamEnd();
            return;
        }
        if (peek == 42) {
            fetchAlias();
            return;
        }
        if (peek != 58) {
            if (peek == 91) {
                fetchFlowSequenceStart();
                return;
            }
            if (peek == 93) {
                fetchFlowSequenceEnd();
                return;
            }
            if (peek == 33) {
                fetchTag();
                return;
            }
            if (peek == 34) {
                fetchDouble();
                return;
            }
            if (peek != 62) {
                if (peek != 63) {
                    switch (peek) {
                        case 37:
                            if (checkDirective()) {
                                fetchDirective();
                                return;
                            }
                            break;
                        case 38:
                            fetchAnchor();
                            return;
                        case 39:
                            fetchSingle();
                            return;
                        default:
                            switch (peek) {
                                case 44:
                                    fetchFlowEntry();
                                    return;
                                case 45:
                                    if (checkDocumentStart()) {
                                        fetchDocumentStart();
                                        return;
                                    } else if (checkBlockEntry()) {
                                        fetchBlockEntry();
                                        return;
                                    }
                                    break;
                                case 46:
                                    if (checkDocumentEnd()) {
                                        fetchDocumentEnd();
                                        return;
                                    }
                                    break;
                                default:
                                    switch (peek) {
                                        case 123:
                                            fetchFlowMappingStart();
                                            return;
                                        case 124:
                                            if (this.flowLevel == 0) {
                                                fetchLiteral();
                                                return;
                                            }
                                            break;
                                        case 125:
                                            fetchFlowMappingEnd();
                                            return;
                                    }
                            }
                    }
                } else if (checkKey()) {
                    fetchKey();
                    return;
                }
            } else if (this.flowLevel == 0) {
                fetchFolded();
                return;
            }
        } else if (checkValue()) {
            fetchValue();
            return;
        }
        if (checkPlain()) {
            fetchPlain();
            return;
        }
        String escapeChar = escapeChar(String.valueOf(Character.toChars(peek)));
        if (peek == 9) {
            escapeChar = g.a(escapeChar, "(TAB)");
        }
        throw new ScannerException("while scanning for the next token", null, String.format("found character '%s' that cannot start any token. (Do not use %s for indentation)", escapeChar, escapeChar), this.reader.getMark());
    }

    private void fetchPlain() {
        savePossibleSimpleKey();
        this.allowSimpleKey = false;
        addToken(scanPlain());
    }

    private void fetchSingle() {
        fetchFlowScalar('\'');
    }

    private void fetchStreamEnd() {
        unwindIndent(-1);
        removePossibleSimpleKey();
        this.allowSimpleKey = false;
        this.possibleSimpleKeys.clear();
        Mark mark = this.reader.getMark();
        addToken(new StreamEndToken(mark, mark));
        this.done = true;
    }

    private void fetchStreamStart() {
        Mark mark = this.reader.getMark();
        addToken(new StreamStartToken(mark, mark));
    }

    private void fetchTag() {
        savePossibleSimpleKey();
        this.allowSimpleKey = false;
        addToken(scanTag());
    }

    private void fetchValue() {
        SimpleKey remove = this.possibleSimpleKeys.remove(Integer.valueOf(this.flowLevel));
        if (remove != null) {
            addToken(remove.getTokenNumber() - this.tokensTaken, new KeyToken(remove.getMark(), remove.getMark()));
            if (this.flowLevel == 0 && addIndent(remove.getColumn())) {
                addToken(remove.getTokenNumber() - this.tokensTaken, new BlockMappingStartToken(remove.getMark(), remove.getMark()));
            }
            this.allowSimpleKey = false;
        } else {
            int i4 = this.flowLevel;
            if (i4 == 0 && !this.allowSimpleKey) {
                throw new ScannerException(null, null, "mapping values are not allowed here", this.reader.getMark());
            }
            if (i4 == 0 && addIndent(this.reader.getColumn())) {
                Mark mark = this.reader.getMark();
                addToken(new BlockMappingStartToken(mark, mark));
            }
            this.allowSimpleKey = this.flowLevel == 0;
            removePossibleSimpleKey();
        }
        Mark mark2 = this.reader.getMark();
        this.reader.forward();
        addToken(new ValueToken(mark2, this.reader.getMark()));
    }

    private List<Token> makeTokenList(Token... tokenArr) {
        ArrayList arrayList = new ArrayList();
        for (Token token : tokenArr) {
            if (token != null && (this.parseComments || !(token instanceof CommentToken))) {
                arrayList.add(token);
            }
        }
        return arrayList;
    }

    private boolean needMoreTokens() {
        if (this.done) {
            return false;
        }
        if (this.tokens.isEmpty()) {
            return true;
        }
        stalePossibleSimpleKeys();
        return nextPossibleSimpleKey() == this.tokensTaken;
    }

    private int nextPossibleSimpleKey() {
        if (this.possibleSimpleKeys.isEmpty()) {
            return -1;
        }
        return this.possibleSimpleKeys.values().iterator().next().getTokenNumber();
    }

    private void removePossibleSimpleKey() {
        SimpleKey remove = this.possibleSimpleKeys.remove(Integer.valueOf(this.flowLevel));
        if (remove != null && remove.isRequired()) {
            throw new ScannerException("while scanning a simple key", remove.getMark(), "could not find expected ':'", this.reader.getMark());
        }
    }

    private void savePossibleSimpleKey() {
        boolean z3 = this.flowLevel == 0 && this.indent == this.reader.getColumn();
        boolean z4 = this.allowSimpleKey;
        if (!z4 && z3) {
            throw new YAMLException("A simple key is required only if it is the first token in the current line");
        }
        if (z4) {
            removePossibleSimpleKey();
            this.possibleSimpleKeys.put(Integer.valueOf(this.flowLevel), new SimpleKey(this.tokens.size() + this.tokensTaken, z3, this.reader.getIndex(), this.reader.getLine(), this.reader.getColumn(), this.reader.getMark()));
        }
    }

    private Token scanAnchor(boolean z3) {
        int peek;
        Constant constant;
        Mark mark = this.reader.getMark();
        String str = this.reader.peek() == 42 ? "alias" : "anchor";
        this.reader.forward();
        StreamReader streamReader = this.reader;
        int i4 = 0;
        while (true) {
            peek = streamReader.peek(i4);
            constant = Constant.NULL_BL_T_LINEBR;
            if (!constant.hasNo(peek, ":,[]{}/.*&")) {
                break;
            }
            i4++;
            streamReader = this.reader;
        }
        if (i4 == 0) {
            String valueOf = String.valueOf(Character.toChars(peek));
            throw new ScannerException("while scanning an ".concat(str), mark, "unexpected character found " + valueOf + "(" + peek + ")", this.reader.getMark());
        }
        String prefixForward = this.reader.prefixForward(i4);
        int peek2 = this.reader.peek();
        if (!constant.hasNo(peek2, "?:,]}%@`")) {
            Mark mark2 = this.reader.getMark();
            return z3 ? new AnchorToken(prefixForward, mark, mark2) : new AliasToken(prefixForward, mark, mark2);
        }
        String valueOf2 = String.valueOf(Character.toChars(peek2));
        throw new ScannerException("while scanning an ".concat(str), mark, "unexpected character found " + valueOf2 + "(" + peek2 + ")", this.reader.getMark());
    }

    private List<Token> scanBlockScalar(char c) {
        int i4;
        String str;
        Mark mark;
        Mark mark2;
        char c4 = 1;
        boolean z3 = c == '>';
        StringBuilder sb = new StringBuilder();
        Mark mark3 = this.reader.getMark();
        this.reader.forward();
        Chomping scanBlockScalarIndicators = scanBlockScalarIndicators(mark3);
        int increment = scanBlockScalarIndicators.getIncrement();
        CommentToken scanBlockScalarIgnoredLine = scanBlockScalarIgnoredLine(mark3);
        int i5 = this.indent + 1;
        if (i5 < 1) {
            i5 = 1;
        }
        if (increment == -1) {
            Object[] scanBlockScalarIndentation = scanBlockScalarIndentation();
            str = (String) scanBlockScalarIndentation[0];
            int intValue = ((Integer) scanBlockScalarIndentation[1]).intValue();
            mark = (Mark) scanBlockScalarIndentation[2];
            i4 = Math.max(i5, intValue);
        } else {
            i4 = (i5 + increment) - 1;
            Object[] scanBlockScalarBreaks = scanBlockScalarBreaks(i4);
            str = (String) scanBlockScalarBreaks[0];
            mark = (Mark) scanBlockScalarBreaks[1];
        }
        String str2 = "";
        while (this.reader.getColumn() == i4 && this.reader.peek() != 0) {
            sb.append(str);
            boolean z4 = " \t".indexOf(this.reader.peek()) == -1;
            int i6 = 0;
            while (Constant.NULL_OR_LINEBR.hasNo(this.reader.peek(i6))) {
                i6++;
            }
            sb.append(this.reader.prefixForward(i6));
            str2 = scanLineBreak();
            Object[] scanBlockScalarBreaks2 = scanBlockScalarBreaks(i4);
            String str3 = (String) scanBlockScalarBreaks2[0];
            mark2 = (Mark) scanBlockScalarBreaks2[c4];
            if (this.reader.getColumn() != i4 || this.reader.peek() == 0) {
                str = str3;
                break;
            }
            if (!z3 || !"\n".equals(str2) || !z4 || " \t".indexOf(this.reader.peek()) != -1) {
                sb.append(str2);
            } else if (str3.isEmpty()) {
                sb.append(' ');
            }
            mark = mark2;
            str = str3;
            c4 = 1;
        }
        mark2 = mark;
        if (scanBlockScalarIndicators.chompTailIsNotFalse()) {
            sb.append(str2);
        }
        if (scanBlockScalarIndicators.chompTailIsTrue()) {
            sb.append(str);
        }
        return makeTokenList(scanBlockScalarIgnoredLine, new ScalarToken(sb.toString(), false, mark3, mark2, DumperOptions.ScalarStyle.createStyle(Character.valueOf(c))));
    }

    private Object[] scanBlockScalarBreaks(int i4) {
        StringBuilder sb = new StringBuilder();
        Mark mark = this.reader.getMark();
        for (int column = this.reader.getColumn(); column < i4 && this.reader.peek() == 32; column++) {
            this.reader.forward();
        }
        while (true) {
            String scanLineBreak = scanLineBreak();
            if (scanLineBreak.isEmpty()) {
                return new Object[]{sb.toString(), mark};
            }
            sb.append(scanLineBreak);
            mark = this.reader.getMark();
            for (int column2 = this.reader.getColumn(); column2 < i4 && this.reader.peek() == 32; column2++) {
                this.reader.forward();
            }
        }
    }

    private CommentToken scanBlockScalarIgnoredLine(Mark mark) {
        while (this.reader.peek() == 32) {
            this.reader.forward();
        }
        CommentToken scanComment = this.reader.peek() == 35 ? scanComment(CommentType.IN_LINE) : null;
        int peek = this.reader.peek();
        if (!scanLineBreak().isEmpty() || peek == 0) {
            return scanComment;
        }
        throw new ScannerException("while scanning a block scalar", mark, "expected a comment or a line break, but found " + String.valueOf(Character.toChars(peek)) + "(" + peek + ")", this.reader.getMark());
    }

    private Object[] scanBlockScalarIndentation() {
        StringBuilder sb = new StringBuilder();
        Mark mark = this.reader.getMark();
        int i4 = 0;
        while (Constant.LINEBR.has(this.reader.peek(), " \r")) {
            if (this.reader.peek() != 32) {
                sb.append(scanLineBreak());
                mark = this.reader.getMark();
            } else {
                this.reader.forward();
                if (this.reader.getColumn() > i4) {
                    i4 = this.reader.getColumn();
                }
            }
        }
        return new Object[]{sb.toString(), Integer.valueOf(i4), mark};
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.yaml.snakeyaml.scanner.ScannerImpl.Chomping scanBlockScalarIndicators(org.yaml.snakeyaml.error.Mark r9) {
        /*
            r8 = this;
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            int r0 = r0.peek()
            java.lang.String r1 = "expected indentation indicator in the range 1-9, but found 0"
            java.lang.String r2 = "while scanning a block scalar"
            r3 = 43
            r4 = -1
            r5 = 45
            if (r0 == r5) goto L4d
            if (r0 != r3) goto L14
            goto L4d
        L14:
            boolean r6 = java.lang.Character.isDigit(r0)
            r7 = 0
            if (r6 == 0) goto L86
            char[] r0 = java.lang.Character.toChars(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r4 = java.lang.Integer.parseInt(r0)
            if (r4 == 0) goto L41
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            r0.forward()
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            int r0 = r0.peek()
            if (r0 == r5) goto L38
            if (r0 != r3) goto L86
        L38:
            if (r0 != r3) goto L3d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L3f
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L3f:
            r7 = r0
            goto L74
        L41:
            org.yaml.snakeyaml.scanner.ScannerException r0 = new org.yaml.snakeyaml.scanner.ScannerException
            org.yaml.snakeyaml.reader.StreamReader r3 = r8.reader
            org.yaml.snakeyaml.error.Mark r3 = r3.getMark()
            r0.<init>(r2, r9, r1, r3)
            throw r0
        L4d:
            if (r0 != r3) goto L52
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L54
        L52:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L54:
            r7 = r0
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            r0.forward()
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            int r0 = r0.peek()
            boolean r3 = java.lang.Character.isDigit(r0)
            if (r3 == 0) goto L86
            char[] r0 = java.lang.Character.toChars(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r4 = java.lang.Integer.parseInt(r0)
            if (r4 == 0) goto L7a
        L74:
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            r0.forward()
            goto L86
        L7a:
            org.yaml.snakeyaml.scanner.ScannerException r0 = new org.yaml.snakeyaml.scanner.ScannerException
            org.yaml.snakeyaml.reader.StreamReader r3 = r8.reader
            org.yaml.snakeyaml.error.Mark r3 = r3.getMark()
            r0.<init>(r2, r9, r1, r3)
            throw r0
        L86:
            org.yaml.snakeyaml.reader.StreamReader r0 = r8.reader
            int r0 = r0.peek()
            org.yaml.snakeyaml.scanner.Constant r1 = org.yaml.snakeyaml.scanner.Constant.NULL_BL_LINEBR
            boolean r1 = r1.hasNo(r0)
            if (r1 != 0) goto L9a
            org.yaml.snakeyaml.scanner.ScannerImpl$Chomping r9 = new org.yaml.snakeyaml.scanner.ScannerImpl$Chomping
            r9.<init>(r7, r4)
            return r9
        L9a:
            char[] r1 = java.lang.Character.toChars(r0)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            org.yaml.snakeyaml.scanner.ScannerException r3 = new org.yaml.snakeyaml.scanner.ScannerException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "expected chomping or indentation indicators, but found "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = "("
            r4.append(r1)
            r4.append(r0)
            java.lang.String r0 = ")"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            org.yaml.snakeyaml.reader.StreamReader r1 = r8.reader
            org.yaml.snakeyaml.error.Mark r1 = r1.getMark()
            r3.<init>(r2, r9, r0, r1)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.scanner.ScannerImpl.scanBlockScalarIndicators(org.yaml.snakeyaml.error.Mark):org.yaml.snakeyaml.scanner.ScannerImpl$Chomping");
    }

    private CommentToken scanComment(CommentType commentType) {
        Mark mark = this.reader.getMark();
        this.reader.forward();
        int i4 = 0;
        while (Constant.NULL_OR_LINEBR.hasNo(this.reader.peek(i4))) {
            i4++;
        }
        return new CommentToken(commentType, this.reader.prefixForward(i4), mark, this.reader.getMark());
    }

    private List<Token> scanDirective() {
        Mark mark;
        List list;
        Mark mark2 = this.reader.getMark();
        this.reader.forward();
        String scanDirectiveName = scanDirectiveName(mark2);
        if ("YAML".equals(scanDirectiveName)) {
            list = scanYamlDirectiveValue(mark2);
        } else {
            if (!"TAG".equals(scanDirectiveName)) {
                mark = this.reader.getMark();
                int i4 = 0;
                while (Constant.NULL_OR_LINEBR.hasNo(this.reader.peek(i4))) {
                    i4++;
                }
                if (i4 > 0) {
                    this.reader.forward(i4);
                }
                list = null;
                return makeTokenList(new DirectiveToken(scanDirectiveName, list, mark2, mark), scanDirectiveIgnoredLine(mark2));
            }
            list = scanTagDirectiveValue(mark2);
        }
        mark = this.reader.getMark();
        return makeTokenList(new DirectiveToken(scanDirectiveName, list, mark2, mark), scanDirectiveIgnoredLine(mark2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r5.parseComments != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.yaml.snakeyaml.tokens.CommentToken scanDirectiveIgnoredLine(org.yaml.snakeyaml.error.Mark r6) {
        /*
            r5 = this;
        L0:
            org.yaml.snakeyaml.reader.StreamReader r0 = r5.reader
            int r0 = r0.peek()
            r1 = 32
            if (r0 != r1) goto L10
            org.yaml.snakeyaml.reader.StreamReader r0 = r5.reader
            r0.forward()
            goto L0
        L10:
            org.yaml.snakeyaml.reader.StreamReader r0 = r5.reader
            int r0 = r0.peek()
            r1 = 35
            if (r0 != r1) goto L25
            org.yaml.snakeyaml.comments.CommentType r0 = org.yaml.snakeyaml.comments.CommentType.IN_LINE
            org.yaml.snakeyaml.tokens.CommentToken r0 = r5.scanComment(r0)
            boolean r1 = r5.parseComments
            if (r1 == 0) goto L25
            goto L26
        L25:
            r0 = 0
        L26:
            org.yaml.snakeyaml.reader.StreamReader r1 = r5.reader
            int r1 = r1.peek()
            java.lang.String r2 = r5.scanLineBreak()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6a
            if (r1 != 0) goto L39
            goto L6a
        L39:
            char[] r0 = java.lang.Character.toChars(r1)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            org.yaml.snakeyaml.scanner.ScannerException r2 = new org.yaml.snakeyaml.scanner.ScannerException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "expected a comment or a line break, but found "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = "("
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ")"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            org.yaml.snakeyaml.reader.StreamReader r1 = r5.reader
            org.yaml.snakeyaml.error.Mark r1 = r1.getMark()
            java.lang.String r3 = "while scanning a directive"
            r2.<init>(r3, r6, r0, r1)
            throw r2
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.scanner.ScannerImpl.scanDirectiveIgnoredLine(org.yaml.snakeyaml.error.Mark):org.yaml.snakeyaml.tokens.CommentToken");
    }

    private String scanDirectiveName(Mark mark) {
        int peek;
        StreamReader streamReader = this.reader;
        int i4 = 0;
        while (true) {
            peek = streamReader.peek(i4);
            if (!Constant.ALPHA.has(peek)) {
                break;
            }
            i4++;
            streamReader = this.reader;
        }
        if (i4 == 0) {
            throw new ScannerException("while scanning a directive", mark, "expected alphabetic or numeric character, but found " + String.valueOf(Character.toChars(peek)) + "(" + peek + ")", this.reader.getMark());
        }
        String prefixForward = this.reader.prefixForward(i4);
        int peek2 = this.reader.peek();
        if (!Constant.NULL_BL_LINEBR.hasNo(peek2)) {
            return prefixForward;
        }
        throw new ScannerException("while scanning a directive", mark, "expected alphabetic or numeric character, but found " + String.valueOf(Character.toChars(peek2)) + "(" + peek2 + ")", this.reader.getMark());
    }

    private Token scanFlowScalar(char c) {
        boolean z3 = c == '\"';
        StringBuilder sb = new StringBuilder();
        Mark mark = this.reader.getMark();
        int peek = this.reader.peek();
        this.reader.forward();
        while (true) {
            scanFlowScalarNonSpaces(z3, mark, sb);
            if (this.reader.peek() == peek) {
                this.reader.forward();
                return new ScalarToken(sb.toString(), false, mark, this.reader.getMark(), DumperOptions.ScalarStyle.createStyle(Character.valueOf(c)));
            }
            scanFlowScalarSpaces(mark, sb);
        }
    }

    private String scanFlowScalarBreaks(Mark mark) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String prefix = this.reader.prefix(3);
            if (("---".equals(prefix) || "...".equals(prefix)) && Constant.NULL_BL_T_LINEBR.has(this.reader.peek(3))) {
                throw new ScannerException("while scanning a quoted scalar", mark, "found unexpected document separator", this.reader.getMark());
            }
            while (" \t".indexOf(this.reader.peek()) != -1) {
                this.reader.forward();
            }
            String scanLineBreak = scanLineBreak();
            if (scanLineBreak.isEmpty()) {
                return sb.toString();
            }
            sb.append(scanLineBreak);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r0 == 39) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void scanFlowScalarNonSpaces(boolean r7, org.yaml.snakeyaml.error.Mark r8, java.lang.StringBuilder r9) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.scanner.ScannerImpl.scanFlowScalarNonSpaces(boolean, org.yaml.snakeyaml.error.Mark, java.lang.StringBuilder):void");
    }

    private void scanFlowScalarSpaces(Mark mark, StringBuilder sb) {
        int i4 = 0;
        while (" \t".indexOf(this.reader.peek(i4)) != -1) {
            i4++;
        }
        String prefixForward = this.reader.prefixForward(i4);
        if (this.reader.peek() == 0) {
            throw new ScannerException("while scanning a quoted scalar", mark, "found unexpected end of stream", this.reader.getMark());
        }
        String scanLineBreak = scanLineBreak();
        if (scanLineBreak.isEmpty()) {
            sb.append(prefixForward);
            return;
        }
        String scanFlowScalarBreaks = scanFlowScalarBreaks(mark);
        if (!"\n".equals(scanLineBreak)) {
            sb.append(scanLineBreak);
        } else if (scanFlowScalarBreaks.isEmpty()) {
            sb.append(' ');
        }
        sb.append(scanFlowScalarBreaks);
    }

    private String scanLineBreak() {
        int peek = this.reader.peek();
        if (peek != 13 && peek != 10 && peek != 133) {
            if (peek != 8232 && peek != 8233) {
                return "";
            }
            this.reader.forward();
            return String.valueOf(Character.toChars(peek));
        }
        if (peek == 13 && 10 == this.reader.peek(1)) {
            this.reader.forward(2);
            return "\n";
        }
        this.reader.forward();
        return "\n";
    }

    private Token scanPlain() {
        StringBuilder sb = new StringBuilder();
        Mark mark = this.reader.getMark();
        int i4 = this.indent + 1;
        Mark mark2 = mark;
        String str = "";
        while (this.reader.peek() != 35) {
            int i5 = 0;
            while (true) {
                int peek = this.reader.peek(i5);
                Constant constant = Constant.NULL_BL_T_LINEBR;
                if (!constant.has(peek)) {
                    if (peek == 58) {
                        if (constant.has(this.reader.peek(i5 + 1), this.flowLevel != 0 ? ",[]{}" : "")) {
                            break;
                        }
                    }
                    if (this.flowLevel != 0 && ",?[]{}".indexOf(peek) != -1) {
                        break;
                    }
                    i5++;
                } else {
                    break;
                }
            }
            if (i5 != 0) {
                this.allowSimpleKey = false;
                sb.append(str);
                sb.append(this.reader.prefixForward(i5));
                mark2 = this.reader.getMark();
                str = scanPlainSpaces();
                if (str.isEmpty() || this.reader.peek() == 35 || (this.flowLevel == 0 && this.reader.getColumn() < i4)) {
                    break;
                }
            } else {
                break;
            }
        }
        return new ScalarToken(sb.toString(), mark, mark2, true);
    }

    private String scanPlainSpaces() {
        int i4 = 0;
        while (true) {
            if (this.reader.peek(i4) != 32 && this.reader.peek(i4) != 9) {
                break;
            }
            i4++;
        }
        String prefixForward = this.reader.prefixForward(i4);
        String scanLineBreak = scanLineBreak();
        if (scanLineBreak.isEmpty()) {
            return prefixForward;
        }
        this.allowSimpleKey = true;
        String prefix = this.reader.prefix(3);
        if ("---".equals(prefix) || ("...".equals(prefix) && Constant.NULL_BL_T_LINEBR.has(this.reader.peek(3)))) {
            return "";
        }
        if (this.parseComments && atEndOfPlain()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (this.reader.peek() == 32) {
                this.reader.forward();
            } else {
                String scanLineBreak2 = scanLineBreak();
                if (!scanLineBreak2.isEmpty()) {
                    sb.append(scanLineBreak2);
                    String prefix2 = this.reader.prefix(3);
                    if ("---".equals(prefix2) || ("...".equals(prefix2) && Constant.NULL_BL_T_LINEBR.has(this.reader.peek(3)))) {
                        break;
                    }
                } else {
                    if ("\n".equals(scanLineBreak)) {
                        return sb.length() == 0 ? " " : sb.toString();
                    }
                    return scanLineBreak + ((Object) sb);
                }
            }
        }
        return "";
    }

    private Token scanTag() {
        String scanTagUri;
        Mark mark = this.reader.getMark();
        boolean z3 = true;
        int peek = this.reader.peek(1);
        String str = null;
        if (peek == 60) {
            this.reader.forward(2);
            scanTagUri = scanTagUri("tag", mark);
            int peek2 = this.reader.peek();
            if (peek2 != 62) {
                throw new ScannerException("while scanning a tag", mark, "expected '>', but found '" + String.valueOf(Character.toChars(peek2)) + "' (" + peek2 + ")", this.reader.getMark());
            }
            this.reader.forward();
        } else if (Constant.NULL_BL_T_LINEBR.has(peek)) {
            this.reader.forward();
            scanTagUri = "!";
        } else {
            int i4 = 1;
            while (true) {
                if (!Constant.NULL_BL_LINEBR.hasNo(peek)) {
                    z3 = false;
                    break;
                }
                if (peek == 33) {
                    break;
                }
                i4++;
                peek = this.reader.peek(i4);
            }
            if (z3) {
                str = scanTagHandle("tag", mark);
            } else {
                this.reader.forward();
                str = "!";
            }
            scanTagUri = scanTagUri("tag", mark);
        }
        int peek3 = this.reader.peek();
        if (!Constant.NULL_BL_LINEBR.hasNo(peek3)) {
            return new TagToken(new TagTuple(str, scanTagUri), mark, this.reader.getMark());
        }
        throw new ScannerException("while scanning a tag", mark, "expected ' ', but found '" + String.valueOf(Character.toChars(peek3)) + "' (" + peek3 + ")", this.reader.getMark());
    }

    private String scanTagDirectiveHandle(Mark mark) {
        String scanTagHandle = scanTagHandle("directive", mark);
        int peek = this.reader.peek();
        if (peek == 32) {
            return scanTagHandle;
        }
        throw new ScannerException("while scanning a directive", mark, "expected ' ', but found " + String.valueOf(Character.toChars(peek)) + "(" + peek + ")", this.reader.getMark());
    }

    private String scanTagDirectivePrefix(Mark mark) {
        String scanTagUri = scanTagUri("directive", mark);
        int peek = this.reader.peek();
        if (!Constant.NULL_BL_LINEBR.hasNo(peek)) {
            return scanTagUri;
        }
        throw new ScannerException("while scanning a directive", mark, "expected ' ', but found " + String.valueOf(Character.toChars(peek)) + "(" + peek + ")", this.reader.getMark());
    }

    private List<String> scanTagDirectiveValue(Mark mark) {
        while (this.reader.peek() == 32) {
            this.reader.forward();
        }
        String scanTagDirectiveHandle = scanTagDirectiveHandle(mark);
        while (this.reader.peek() == 32) {
            this.reader.forward();
        }
        String scanTagDirectivePrefix = scanTagDirectivePrefix(mark);
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(scanTagDirectiveHandle);
        arrayList.add(scanTagDirectivePrefix);
        return arrayList;
    }

    private String scanTagHandle(String str, Mark mark) {
        int peek = this.reader.peek();
        if (peek != 33) {
            String valueOf = String.valueOf(Character.toChars(peek));
            throw new ScannerException(u0.f("while scanning a ", str), mark, "expected '!', but found " + valueOf + "(" + peek + ")", this.reader.getMark());
        }
        int i4 = 1;
        int peek2 = this.reader.peek(1);
        if (peek2 != 32) {
            int i5 = 1;
            while (Constant.ALPHA.has(peek2)) {
                i5++;
                peek2 = this.reader.peek(i5);
            }
            if (peek2 != 33) {
                this.reader.forward(i5);
                String valueOf2 = String.valueOf(Character.toChars(peek2));
                throw new ScannerException(u0.f("while scanning a ", str), mark, "expected '!', but found " + valueOf2 + "(" + peek2 + ")", this.reader.getMark());
            }
            i4 = 1 + i5;
        }
        return this.reader.prefixForward(i4);
    }

    private String scanTagUri(String str, Mark mark) {
        int peek;
        StringBuilder sb = new StringBuilder();
        StreamReader streamReader = this.reader;
        int i4 = 0;
        while (true) {
            peek = streamReader.peek(i4);
            if (!Constant.URI_CHARS.has(peek)) {
                break;
            }
            if (peek == 37) {
                sb.append(this.reader.prefixForward(i4));
                sb.append(scanUriEscapes(str, mark));
                i4 = 0;
            } else {
                i4++;
            }
            streamReader = this.reader;
        }
        if (i4 != 0) {
            sb.append(this.reader.prefixForward(i4));
        }
        if (sb.length() != 0) {
            return sb.toString();
        }
        String valueOf = String.valueOf(Character.toChars(peek));
        throw new ScannerException(u0.f("while scanning a ", str), mark, "expected URI, but found " + valueOf + "(" + peek + ")", this.reader.getMark());
    }

    private void scanToNextToken() {
        boolean z3;
        CommentType commentType;
        int i4;
        Token token;
        if (this.reader.getIndex() == 0 && this.reader.peek() == 65279) {
            this.reader.forward();
        }
        boolean z4 = false;
        int i5 = -1;
        while (!z4) {
            Mark mark = this.reader.getMark();
            int column = this.reader.getColumn();
            int i6 = 0;
            while (this.reader.peek(i6) == 32) {
                i6++;
            }
            if (i6 > 0) {
                this.reader.forward(i6);
            }
            if (this.reader.peek() == 35) {
                if (column != 0 && ((token = this.lastToken) == null || token.getTokenId() != Token.ID.BlockEntry)) {
                    commentType = CommentType.IN_LINE;
                    i4 = this.reader.getColumn();
                } else if (i5 == this.reader.getColumn()) {
                    i4 = i5;
                    commentType = CommentType.IN_LINE;
                } else {
                    commentType = CommentType.BLOCK;
                    i4 = -1;
                }
                CommentToken scanComment = scanComment(commentType);
                if (this.parseComments) {
                    addToken(scanComment);
                }
                i5 = i4;
                z3 = true;
            } else {
                z3 = false;
            }
            String scanLineBreak = scanLineBreak();
            if (scanLineBreak.isEmpty()) {
                z4 = true;
            } else {
                if (this.parseComments && !z3 && column == 0) {
                    addToken(new CommentToken(CommentType.BLANK_LINE, scanLineBreak, mark, this.reader.getMark()));
                }
                if (this.flowLevel == 0) {
                    this.allowSimpleKey = true;
                }
            }
        }
    }

    private String scanUriEscapes(String str, Mark mark) {
        int i4 = 1;
        while (this.reader.peek(i4 * 3) == 37) {
            i4++;
        }
        Mark mark2 = this.reader.getMark();
        ByteBuffer allocate = ByteBuffer.allocate(i4);
        while (this.reader.peek() == 37) {
            this.reader.forward();
            try {
                allocate.put((byte) Integer.parseInt(this.reader.prefix(2), 16));
                this.reader.forward(2);
            } catch (NumberFormatException unused) {
                int peek = this.reader.peek();
                String valueOf = String.valueOf(Character.toChars(peek));
                int peek2 = this.reader.peek(1);
                String valueOf2 = String.valueOf(Character.toChars(peek2));
                throw new ScannerException(u0.f("while scanning a ", str), mark, "expected URI escape sequence of 2 hexadecimal numbers, but found " + valueOf + "(" + peek + ") and " + valueOf2 + "(" + peek2 + ")", this.reader.getMark());
            }
        }
        allocate.flip();
        try {
            return UriEncoder.decode(allocate);
        } catch (CharacterCodingException e4) {
            throw new ScannerException(u0.f("while scanning a ", str), mark, "expected URI in UTF-8: " + e4.getMessage(), mark2);
        }
    }

    private Integer scanYamlDirectiveNumber(Mark mark) {
        int peek = this.reader.peek();
        if (Character.isDigit(peek)) {
            int i4 = 0;
            while (Character.isDigit(this.reader.peek(i4))) {
                i4++;
            }
            String prefixForward = this.reader.prefixForward(i4);
            if (i4 <= 3) {
                return Integer.valueOf(Integer.parseInt(prefixForward));
            }
            throw new ScannerException("while scanning a YAML directive", mark, u0.f("found a number which cannot represent a valid version: ", prefixForward), this.reader.getMark());
        }
        throw new ScannerException("while scanning a directive", mark, "expected a digit, but found " + String.valueOf(Character.toChars(peek)) + "(" + peek + ")", this.reader.getMark());
    }

    private List<Integer> scanYamlDirectiveValue(Mark mark) {
        while (this.reader.peek() == 32) {
            this.reader.forward();
        }
        Integer scanYamlDirectiveNumber = scanYamlDirectiveNumber(mark);
        int peek = this.reader.peek();
        if (peek != 46) {
            throw new ScannerException("while scanning a directive", mark, "expected a digit or '.', but found " + String.valueOf(Character.toChars(peek)) + "(" + peek + ")", this.reader.getMark());
        }
        this.reader.forward();
        Integer scanYamlDirectiveNumber2 = scanYamlDirectiveNumber(mark);
        int peek2 = this.reader.peek();
        if (!Constant.NULL_BL_LINEBR.hasNo(peek2)) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(scanYamlDirectiveNumber);
            arrayList.add(scanYamlDirectiveNumber2);
            return arrayList;
        }
        throw new ScannerException("while scanning a directive", mark, "expected a digit or ' ', but found " + String.valueOf(Character.toChars(peek2)) + "(" + peek2 + ")", this.reader.getMark());
    }

    private void stalePossibleSimpleKeys() {
        if (this.possibleSimpleKeys.isEmpty()) {
            return;
        }
        Iterator<SimpleKey> it = this.possibleSimpleKeys.values().iterator();
        while (it.hasNext()) {
            SimpleKey next = it.next();
            if (next.getLine() != this.reader.getLine() || this.reader.getIndex() - next.getIndex() > 1024) {
                if (next.isRequired()) {
                    throw new ScannerException("while scanning a simple key", next.getMark(), "could not find expected ':'", this.reader.getMark());
                }
                it.remove();
            }
        }
    }

    private void unwindIndent(int i4) {
        if (this.flowLevel != 0) {
            return;
        }
        while (this.indent > i4) {
            Mark mark = this.reader.getMark();
            this.indent = this.indents.pop().intValue();
            addToken(new BlockEndToken(mark, mark));
        }
    }

    @Override // org.yaml.snakeyaml.scanner.Scanner
    public boolean checkToken(Token.ID id) {
        while (needMoreTokens()) {
            fetchMoreTokens();
        }
        return !this.tokens.isEmpty() && this.tokens.get(0).getTokenId() == id;
    }

    @Override // org.yaml.snakeyaml.scanner.Scanner
    public boolean checkToken(Token.ID... idArr) {
        while (needMoreTokens()) {
            fetchMoreTokens();
        }
        if (!this.tokens.isEmpty()) {
            if (idArr.length == 0) {
                return true;
            }
            Token.ID tokenId = this.tokens.get(0).getTokenId();
            for (Token.ID id : idArr) {
                if (tokenId == id) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.yaml.snakeyaml.scanner.Scanner
    public Token getToken() {
        this.tokensTaken++;
        return this.tokens.remove(0);
    }

    @Override // org.yaml.snakeyaml.scanner.Scanner
    public Token peekToken() {
        while (needMoreTokens()) {
            fetchMoreTokens();
        }
        return this.tokens.get(0);
    }

    @Override // org.yaml.snakeyaml.scanner.Scanner
    public void resetDocumentIndex() {
        this.reader.resetDocumentIndex();
    }
}
