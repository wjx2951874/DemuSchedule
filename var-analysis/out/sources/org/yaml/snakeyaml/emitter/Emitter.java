package org.yaml.snakeyaml.emitter;

import androidx.fragment.app.u0;
import java.io.Writer;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.comments.CommentEventsCollector;
import org.yaml.snakeyaml.comments.CommentLine;
import org.yaml.snakeyaml.comments.CommentType;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.CollectionEndEvent;
import org.yaml.snakeyaml.events.CollectionStartEvent;
import org.yaml.snakeyaml.events.CommentEvent;
import org.yaml.snakeyaml.events.DocumentEndEvent;
import org.yaml.snakeyaml.events.DocumentStartEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingEndEvent;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.NodeEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import org.yaml.snakeyaml.events.SequenceStartEvent;
import org.yaml.snakeyaml.events.StreamEndEvent;
import org.yaml.snakeyaml.events.StreamStartEvent;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.scanner.Constant;
import org.yaml.snakeyaml.util.ArrayStack;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class Emitter implements Emitable {
    private static final Map<String, String> DEFAULT_TAG_PREFIXES;
    private static final Map<Character, String> ESCAPE_REPLACEMENTS;
    private static final Pattern HANDLE_FORMAT;
    private static final Set<Character> INVALID_ANCHOR;
    public static final int MAX_INDENT = 10;
    public static final int MIN_INDENT = 1;
    private static final char[] SPACE = {' '};
    private static final Pattern SPACES_PATTERN = Pattern.compile("\\s");
    private final boolean allowUnicode;
    private ScalarAnalysis analysis;
    private int bestIndent;
    private final char[] bestLineBreak;
    private int bestWidth;
    private final CommentEventsCollector blockCommentsCollector;
    private final Boolean canonical;
    private int column;
    private final boolean emitComments;
    private Event event;
    private final Queue<Event> events;
    private int flowLevel;
    private Integer indent;
    private final boolean indentWithIndicator;
    private boolean indention;
    private final ArrayStack<Integer> indents;
    private final int indicatorIndent;
    private final CommentEventsCollector inlineCommentsCollector;
    private boolean mappingContext;
    private final int maxSimpleKeyLength;
    private boolean openEnded;
    private String preparedAnchor;
    private String preparedTag;
    private final Boolean prettyFlow;
    private boolean rootContext;
    private boolean simpleKeyContext;
    private final boolean splitLines;
    private EmitterState state;
    private final ArrayStack<EmitterState> states;
    private final Writer stream;
    private DumperOptions.ScalarStyle style;
    private Map<String, String> tagPrefixes;
    private boolean whitespace;

    /* renamed from: org.yaml.snakeyaml.emitter.Emitter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle;

        static {
            int[] iArr = new int[DumperOptions.ScalarStyle.values().length];
            $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle = iArr;
            try {
                iArr[DumperOptions.ScalarStyle.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[DumperOptions.ScalarStyle.DOUBLE_QUOTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[DumperOptions.ScalarStyle.SINGLE_QUOTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[DumperOptions.ScalarStyle.FOLDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[DumperOptions.ScalarStyle.LITERAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class ExpectBlockMappingKey implements EmitterState {
        private final boolean first;

        public ExpectBlockMappingKey(boolean z3) {
            this.first = z3;
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter emitter = Emitter.this;
            emitter.event = emitter.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeBlockComment();
            if (!this.first && (Emitter.this.event instanceof MappingEndEvent)) {
                Emitter emitter2 = Emitter.this;
                emitter2.indent = (Integer) emitter2.indents.pop();
                Emitter emitter3 = Emitter.this;
                emitter3.state = (EmitterState) emitter3.states.pop();
                return;
            }
            Emitter.this.writeIndent();
            AnonymousClass1 anonymousClass1 = null;
            if (Emitter.this.checkSimpleKey()) {
                Emitter.this.states.push(new ExpectBlockMappingSimpleValue(Emitter.this, anonymousClass1));
                Emitter.this.expectNode(false, true, true);
            } else {
                Emitter.this.writeIndicator("?", true, false, true);
                Emitter.this.states.push(new ExpectBlockMappingValue(Emitter.this, anonymousClass1));
                Emitter.this.expectNode(false, true, false);
            }
        }
    }

    public class ExpectBlockMappingSimpleValue implements EmitterState {
        private ExpectBlockMappingSimpleValue() {
        }

        public /* synthetic */ ExpectBlockMappingSimpleValue(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter.this.writeIndicator(":", false, false, false);
            Emitter emitter = Emitter.this;
            emitter.event = emitter.inlineCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter emitter2 = Emitter.this;
            if (!emitter2.isFoldedOrLiteral(emitter2.event) && Emitter.this.writeInlineComments()) {
                Emitter.this.increaseIndent(true, false);
                Emitter.this.writeIndent();
                Emitter emitter3 = Emitter.this;
                emitter3.indent = (Integer) emitter3.indents.pop();
            }
            Emitter emitter4 = Emitter.this;
            emitter4.event = emitter4.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            if (!Emitter.this.blockCommentsCollector.isEmpty()) {
                Emitter.this.increaseIndent(true, false);
                Emitter.this.writeBlockComment();
                Emitter.this.writeIndent();
                Emitter emitter5 = Emitter.this;
                emitter5.indent = (Integer) emitter5.indents.pop();
            }
            Emitter.this.states.push(Emitter.this.new ExpectBlockMappingKey(false));
            Emitter.this.expectNode(false, true, false);
            Emitter.this.inlineCommentsCollector.collectEvents();
            Emitter.this.writeInlineComments();
        }
    }

    public class ExpectBlockMappingValue implements EmitterState {
        private ExpectBlockMappingValue() {
        }

        public /* synthetic */ ExpectBlockMappingValue(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter.this.writeIndent();
            Emitter.this.writeIndicator(":", true, false, true);
            Emitter emitter = Emitter.this;
            emitter.event = emitter.inlineCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeInlineComments();
            Emitter emitter2 = Emitter.this;
            emitter2.event = emitter2.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeBlockComment();
            Emitter.this.states.push(Emitter.this.new ExpectBlockMappingKey(false));
            Emitter.this.expectNode(false, true, false);
            Emitter.this.inlineCommentsCollector.collectEvents(Emitter.this.event);
            Emitter.this.writeInlineComments();
        }
    }

    public class ExpectBlockSequenceItem implements EmitterState {
        private final boolean first;

        public ExpectBlockSequenceItem(boolean z3) {
            this.first = z3;
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            if (!this.first && (Emitter.this.event instanceof SequenceEndEvent)) {
                Emitter emitter = Emitter.this;
                emitter.indent = (Integer) emitter.indents.pop();
                Emitter emitter2 = Emitter.this;
                emitter2.state = (EmitterState) emitter2.states.pop();
                return;
            }
            if (Emitter.this.event instanceof CommentEvent) {
                Emitter.this.blockCommentsCollector.collectEvents(Emitter.this.event);
                return;
            }
            Emitter.this.writeIndent();
            if (!Emitter.this.indentWithIndicator || this.first) {
                Emitter emitter3 = Emitter.this;
                emitter3.writeWhitespace(emitter3.indicatorIndent);
            }
            Emitter.this.writeIndicator("-", true, false, true);
            if (Emitter.this.indentWithIndicator && this.first) {
                Emitter emitter4 = Emitter.this;
                emitter4.indent = Integer.valueOf(Emitter.this.indicatorIndent + emitter4.indent.intValue());
            }
            if (!Emitter.this.blockCommentsCollector.isEmpty()) {
                Emitter.this.increaseIndent(false, false);
                Emitter.this.writeBlockComment();
                if (Emitter.this.event instanceof ScalarEvent) {
                    Emitter emitter5 = Emitter.this;
                    emitter5.analysis = emitter5.analyzeScalar(((ScalarEvent) emitter5.event).getValue());
                    if (!Emitter.this.analysis.isEmpty()) {
                        Emitter.this.writeIndent();
                    }
                }
                Emitter emitter6 = Emitter.this;
                emitter6.indent = (Integer) emitter6.indents.pop();
            }
            Emitter.this.states.push(Emitter.this.new ExpectBlockSequenceItem(false));
            Emitter.this.expectNode(false, false, false);
            Emitter.this.inlineCommentsCollector.collectEvents();
            Emitter.this.writeInlineComments();
        }
    }

    public class ExpectDocumentEnd implements EmitterState {
        private ExpectDocumentEnd() {
        }

        public /* synthetic */ ExpectDocumentEnd(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter emitter = Emitter.this;
            emitter.event = emitter.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeBlockComment();
            if (!(Emitter.this.event instanceof DocumentEndEvent)) {
                throw new EmitterException("expected DocumentEndEvent, but got " + Emitter.this.event);
            }
            Emitter.this.writeIndent();
            if (((DocumentEndEvent) Emitter.this.event).getExplicit()) {
                Emitter.this.writeIndicator("...", true, false, false);
                Emitter.this.writeIndent();
            }
            Emitter.this.flushStream();
            Emitter emitter2 = Emitter.this;
            emitter2.state = emitter2.new ExpectDocumentStart(false);
        }
    }

    public class ExpectDocumentRoot implements EmitterState {
        private ExpectDocumentRoot() {
        }

        public /* synthetic */ ExpectDocumentRoot(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter emitter = Emitter.this;
            emitter.event = emitter.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            AnonymousClass1 anonymousClass1 = null;
            if (!Emitter.this.blockCommentsCollector.isEmpty()) {
                Emitter.this.writeBlockComment();
                if (Emitter.this.event instanceof DocumentEndEvent) {
                    new ExpectDocumentEnd(Emitter.this, anonymousClass1).expect();
                    return;
                }
            }
            Emitter.this.states.push(new ExpectDocumentEnd(Emitter.this, anonymousClass1));
            Emitter.this.expectNode(true, false, false);
        }
    }

    public class ExpectDocumentStart implements EmitterState {
        private final boolean first;

        public ExpectDocumentStart(boolean z3) {
            this.first = z3;
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter emitter;
            EmitterState expectNothing;
            AnonymousClass1 anonymousClass1 = null;
            if (Emitter.this.event instanceof DocumentStartEvent) {
                DocumentStartEvent documentStartEvent = (DocumentStartEvent) Emitter.this.event;
                if ((documentStartEvent.getVersion() != null || documentStartEvent.getTags() != null) && Emitter.this.openEnded) {
                    Emitter.this.writeIndicator("...", true, false, false);
                    Emitter.this.writeIndent();
                }
                if (documentStartEvent.getVersion() != null) {
                    Emitter.this.writeVersionDirective(Emitter.this.prepareVersion(documentStartEvent.getVersion()));
                }
                Emitter.this.tagPrefixes = new LinkedHashMap(Emitter.DEFAULT_TAG_PREFIXES);
                if (documentStartEvent.getTags() != null) {
                    Iterator it = new TreeSet(documentStartEvent.getTags().keySet()).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        String str2 = documentStartEvent.getTags().get(str);
                        Emitter.this.tagPrefixes.put(str2, str);
                        Emitter.this.writeTagDirective(Emitter.this.prepareTagHandle(str), Emitter.this.prepareTagPrefix(str2));
                    }
                }
                if (!(this.first && !documentStartEvent.getExplicit() && !Emitter.this.canonical.booleanValue() && documentStartEvent.getVersion() == null && (documentStartEvent.getTags() == null || documentStartEvent.getTags().isEmpty()) && !Emitter.this.checkEmptyDocument())) {
                    Emitter.this.writeIndent();
                    Emitter.this.writeIndicator("---", true, false, false);
                    if (Emitter.this.canonical.booleanValue()) {
                        Emitter.this.writeIndent();
                    }
                }
                emitter = Emitter.this;
                expectNothing = new ExpectDocumentRoot(emitter, anonymousClass1);
            } else {
                if (!(Emitter.this.event instanceof StreamEndEvent)) {
                    if (Emitter.this.event instanceof CommentEvent) {
                        Emitter.this.blockCommentsCollector.collectEvents(Emitter.this.event);
                        Emitter.this.writeBlockComment();
                        return;
                    } else {
                        throw new EmitterException("expected DocumentStartEvent, but got " + Emitter.this.event);
                    }
                }
                Emitter.this.writeStreamEnd();
                emitter = Emitter.this;
                expectNothing = new ExpectNothing(emitter, anonymousClass1);
            }
            emitter.state = expectNothing;
        }
    }

    public class ExpectFirstBlockMappingKey implements EmitterState {
        private ExpectFirstBlockMappingKey() {
        }

        public /* synthetic */ ExpectFirstBlockMappingKey(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter.this.new ExpectBlockMappingKey(true).expect();
        }
    }

    public class ExpectFirstBlockSequenceItem implements EmitterState {
        private ExpectFirstBlockSequenceItem() {
        }

        public /* synthetic */ ExpectFirstBlockSequenceItem(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter.this.new ExpectBlockSequenceItem(true).expect();
        }
    }

    public class ExpectFirstDocumentStart implements EmitterState {
        private ExpectFirstDocumentStart() {
        }

        public /* synthetic */ ExpectFirstDocumentStart(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter.this.new ExpectDocumentStart(true).expect();
        }
    }

    public class ExpectFirstFlowMappingKey implements EmitterState {
        private ExpectFirstFlowMappingKey() {
        }

        public /* synthetic */ ExpectFirstFlowMappingKey(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter emitter = Emitter.this;
            emitter.event = emitter.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeBlockComment();
            if (Emitter.this.event instanceof MappingEndEvent) {
                Emitter emitter2 = Emitter.this;
                emitter2.indent = (Integer) emitter2.indents.pop();
                Emitter.access$2210(Emitter.this);
                Emitter.this.writeIndicator("}", false, false, false);
                Emitter.this.inlineCommentsCollector.collectEvents();
                Emitter.this.writeInlineComments();
                Emitter emitter3 = Emitter.this;
                emitter3.state = (EmitterState) emitter3.states.pop();
                return;
            }
            if (Emitter.this.canonical.booleanValue() || ((Emitter.this.column > Emitter.this.bestWidth && Emitter.this.splitLines) || Emitter.this.prettyFlow.booleanValue())) {
                Emitter.this.writeIndent();
            }
            AnonymousClass1 anonymousClass1 = null;
            if (!Emitter.this.canonical.booleanValue() && Emitter.this.checkSimpleKey()) {
                Emitter.this.states.push(new ExpectFlowMappingSimpleValue(Emitter.this, anonymousClass1));
                Emitter.this.expectNode(false, true, true);
            } else {
                Emitter.this.writeIndicator("?", true, false, false);
                Emitter.this.states.push(new ExpectFlowMappingValue(Emitter.this, anonymousClass1));
                Emitter.this.expectNode(false, true, false);
            }
        }
    }

    public class ExpectFirstFlowSequenceItem implements EmitterState {
        private ExpectFirstFlowSequenceItem() {
        }

        public /* synthetic */ ExpectFirstFlowSequenceItem(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            if (Emitter.this.event instanceof SequenceEndEvent) {
                Emitter emitter = Emitter.this;
                emitter.indent = (Integer) emitter.indents.pop();
                Emitter.access$2210(Emitter.this);
                Emitter.this.writeIndicator("]", false, false, false);
                Emitter.this.inlineCommentsCollector.collectEvents();
                Emitter.this.writeInlineComments();
                Emitter emitter2 = Emitter.this;
                emitter2.state = (EmitterState) emitter2.states.pop();
                return;
            }
            if (Emitter.this.event instanceof CommentEvent) {
                Emitter.this.blockCommentsCollector.collectEvents(Emitter.this.event);
                Emitter.this.writeBlockComment();
                return;
            }
            if (Emitter.this.canonical.booleanValue() || ((Emitter.this.column > Emitter.this.bestWidth && Emitter.this.splitLines) || Emitter.this.prettyFlow.booleanValue())) {
                Emitter.this.writeIndent();
            }
            Emitter.this.states.push(new ExpectFlowSequenceItem(Emitter.this, null));
            Emitter.this.expectNode(false, false, false);
            Emitter emitter3 = Emitter.this;
            emitter3.event = emitter3.inlineCommentsCollector.collectEvents(Emitter.this.event);
            Emitter.this.writeInlineComments();
        }
    }

    public class ExpectFlowMappingKey implements EmitterState {
        private ExpectFlowMappingKey() {
        }

        public /* synthetic */ ExpectFlowMappingKey(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            if (Emitter.this.event instanceof MappingEndEvent) {
                Emitter emitter = Emitter.this;
                emitter.indent = (Integer) emitter.indents.pop();
                Emitter.access$2210(Emitter.this);
                if (Emitter.this.canonical.booleanValue()) {
                    Emitter.this.writeIndicator(",", false, false, false);
                    Emitter.this.writeIndent();
                }
                if (Emitter.this.prettyFlow.booleanValue()) {
                    Emitter.this.writeIndent();
                }
                Emitter.this.writeIndicator("}", false, false, false);
                Emitter.this.inlineCommentsCollector.collectEvents();
                Emitter.this.writeInlineComments();
                Emitter emitter2 = Emitter.this;
                emitter2.state = (EmitterState) emitter2.states.pop();
                return;
            }
            Emitter.this.writeIndicator(",", false, false, false);
            Emitter emitter3 = Emitter.this;
            emitter3.event = emitter3.blockCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeBlockComment();
            if (Emitter.this.canonical.booleanValue() || ((Emitter.this.column > Emitter.this.bestWidth && Emitter.this.splitLines) || Emitter.this.prettyFlow.booleanValue())) {
                Emitter.this.writeIndent();
            }
            AnonymousClass1 anonymousClass1 = null;
            if (!Emitter.this.canonical.booleanValue() && Emitter.this.checkSimpleKey()) {
                Emitter.this.states.push(new ExpectFlowMappingSimpleValue(Emitter.this, anonymousClass1));
                Emitter.this.expectNode(false, true, true);
            } else {
                Emitter.this.writeIndicator("?", true, false, false);
                Emitter.this.states.push(new ExpectFlowMappingValue(Emitter.this, anonymousClass1));
                Emitter.this.expectNode(false, true, false);
            }
        }
    }

    public class ExpectFlowMappingSimpleValue implements EmitterState {
        private ExpectFlowMappingSimpleValue() {
        }

        public /* synthetic */ ExpectFlowMappingSimpleValue(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            Emitter.this.writeIndicator(":", false, false, false);
            Emitter emitter = Emitter.this;
            emitter.event = emitter.inlineCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeInlineComments();
            Emitter.this.states.push(new ExpectFlowMappingKey(Emitter.this, null));
            Emitter.this.expectNode(false, true, false);
            Emitter.this.inlineCommentsCollector.collectEvents(Emitter.this.event);
            Emitter.this.writeInlineComments();
        }
    }

    public class ExpectFlowMappingValue implements EmitterState {
        private ExpectFlowMappingValue() {
        }

        public /* synthetic */ ExpectFlowMappingValue(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            if (Emitter.this.canonical.booleanValue() || Emitter.this.column > Emitter.this.bestWidth || Emitter.this.prettyFlow.booleanValue()) {
                Emitter.this.writeIndent();
            }
            Emitter.this.writeIndicator(":", true, false, false);
            Emitter emitter = Emitter.this;
            emitter.event = emitter.inlineCommentsCollector.collectEventsAndPoll(Emitter.this.event);
            Emitter.this.writeInlineComments();
            Emitter.this.states.push(new ExpectFlowMappingKey(Emitter.this, null));
            Emitter.this.expectNode(false, true, false);
            Emitter.this.inlineCommentsCollector.collectEvents(Emitter.this.event);
            Emitter.this.writeInlineComments();
        }
    }

    public class ExpectFlowSequenceItem implements EmitterState {
        private ExpectFlowSequenceItem() {
        }

        public /* synthetic */ ExpectFlowSequenceItem(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r4.this$0.prettyFlow.booleanValue() != false) goto L7;
         */
        @Override // org.yaml.snakeyaml.emitter.EmitterState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void expect() {
            /*
                r4 = this;
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.events.Event r0 = org.yaml.snakeyaml.emitter.Emitter.access$100(r0)
                boolean r0 = r0 instanceof org.yaml.snakeyaml.events.SequenceEndEvent
                java.lang.String r1 = ","
                r2 = 0
                if (r0 == 0) goto L7c
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.util.ArrayStack r3 = org.yaml.snakeyaml.emitter.Emitter.access$2100(r0)
                java.lang.Object r3 = r3.pop()
                java.lang.Integer r3 = (java.lang.Integer) r3
                org.yaml.snakeyaml.emitter.Emitter.access$2002(r0, r3)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.emitter.Emitter.access$2210(r0)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                java.lang.Boolean r0 = org.yaml.snakeyaml.emitter.Emitter.access$1000(r0)
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L38
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                r0.writeIndicator(r1, r2, r2, r2)
            L32:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                r0.writeIndent()
                goto L45
            L38:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                java.lang.Boolean r0 = org.yaml.snakeyaml.emitter.Emitter.access$2800(r0)
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L45
                goto L32
            L45:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                java.lang.String r1 = "]"
                r0.writeIndicator(r1, r2, r2, r2)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.comments.CommentEventsCollector r0 = org.yaml.snakeyaml.emitter.Emitter.access$2300(r0)
                r0.collectEvents()
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.emitter.Emitter.access$2400(r0)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                java.lang.Boolean r0 = org.yaml.snakeyaml.emitter.Emitter.access$2800(r0)
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L6b
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                r0.writeIndent()
            L6b:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.util.ArrayStack r1 = org.yaml.snakeyaml.emitter.Emitter.access$1700(r0)
                java.lang.Object r1 = r1.pop()
                org.yaml.snakeyaml.emitter.EmitterState r1 = (org.yaml.snakeyaml.emitter.EmitterState) r1
                org.yaml.snakeyaml.emitter.Emitter.access$202(r0, r1)
                goto L104
            L7c:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.events.Event r0 = org.yaml.snakeyaml.emitter.Emitter.access$100(r0)
                boolean r0 = r0 instanceof org.yaml.snakeyaml.events.CommentEvent
                if (r0 == 0) goto L9a
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.comments.CommentEventsCollector r1 = org.yaml.snakeyaml.emitter.Emitter.access$1400(r0)
                org.yaml.snakeyaml.emitter.Emitter r2 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.events.Event r2 = org.yaml.snakeyaml.emitter.Emitter.access$100(r2)
                org.yaml.snakeyaml.events.Event r1 = r1.collectEvents(r2)
                org.yaml.snakeyaml.emitter.Emitter.access$102(r0, r1)
                goto L104
            L9a:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                r0.writeIndicator(r1, r2, r2, r2)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.emitter.Emitter.access$1500(r0)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                java.lang.Boolean r0 = org.yaml.snakeyaml.emitter.Emitter.access$1000(r0)
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto Ld2
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                int r0 = org.yaml.snakeyaml.emitter.Emitter.access$2500(r0)
                org.yaml.snakeyaml.emitter.Emitter r1 = org.yaml.snakeyaml.emitter.Emitter.this
                int r1 = org.yaml.snakeyaml.emitter.Emitter.access$2600(r1)
                if (r0 <= r1) goto Lc6
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                boolean r0 = org.yaml.snakeyaml.emitter.Emitter.access$2700(r0)
                if (r0 != 0) goto Ld2
            Lc6:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                java.lang.Boolean r0 = org.yaml.snakeyaml.emitter.Emitter.access$2800(r0)
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto Ld7
            Ld2:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                r0.writeIndent()
            Ld7:
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.util.ArrayStack r0 = org.yaml.snakeyaml.emitter.Emitter.access$1700(r0)
                org.yaml.snakeyaml.emitter.Emitter$ExpectFlowSequenceItem r1 = new org.yaml.snakeyaml.emitter.Emitter$ExpectFlowSequenceItem
                org.yaml.snakeyaml.emitter.Emitter r3 = org.yaml.snakeyaml.emitter.Emitter.this
                r1.<init>()
                r0.push(r1)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.emitter.Emitter.access$1800(r0, r2, r2, r2)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.comments.CommentEventsCollector r1 = org.yaml.snakeyaml.emitter.Emitter.access$2300(r0)
                org.yaml.snakeyaml.emitter.Emitter r2 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.events.Event r2 = org.yaml.snakeyaml.emitter.Emitter.access$100(r2)
                org.yaml.snakeyaml.events.Event r1 = r1.collectEvents(r2)
                org.yaml.snakeyaml.emitter.Emitter.access$102(r0, r1)
                org.yaml.snakeyaml.emitter.Emitter r0 = org.yaml.snakeyaml.emitter.Emitter.this
                org.yaml.snakeyaml.emitter.Emitter.access$2400(r0)
            L104:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.emitter.Emitter.ExpectFlowSequenceItem.expect():void");
        }
    }

    public class ExpectNothing implements EmitterState {
        private ExpectNothing() {
        }

        public /* synthetic */ ExpectNothing(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            throw new EmitterException("expecting nothing, but got " + Emitter.this.event);
        }
    }

    public class ExpectStreamStart implements EmitterState {
        private ExpectStreamStart() {
        }

        public /* synthetic */ ExpectStreamStart(Emitter emitter, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // org.yaml.snakeyaml.emitter.EmitterState
        public void expect() {
            if (!(Emitter.this.event instanceof StreamStartEvent)) {
                throw new EmitterException("expected StreamStartEvent, but got " + Emitter.this.event);
            }
            Emitter.this.writeStreamStart();
            Emitter emitter = Emitter.this;
            emitter.state = new ExpectFirstDocumentStart(emitter, null);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        INVALID_ANCHOR = hashSet;
        hashSet.add('[');
        hashSet.add(']');
        hashSet.add('{');
        hashSet.add('}');
        hashSet.add(',');
        hashSet.add('*');
        hashSet.add('&');
        HashMap hashMap = new HashMap();
        ESCAPE_REPLACEMENTS = hashMap;
        hashMap.put((char) 0, "0");
        hashMap.put((char) 7, "a");
        hashMap.put('\b', "b");
        hashMap.put('\t', "t");
        hashMap.put('\n', "n");
        hashMap.put((char) 11, "v");
        hashMap.put('\f', "f");
        hashMap.put('\r', "r");
        hashMap.put((char) 27, "e");
        hashMap.put('\"', "\"");
        hashMap.put('\\', "\\");
        hashMap.put((char) 133, "N");
        hashMap.put((char) 160, "_");
        hashMap.put((char) 8232, "L");
        hashMap.put((char) 8233, "P");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DEFAULT_TAG_PREFIXES = linkedHashMap;
        linkedHashMap.put("!", "!");
        linkedHashMap.put(Tag.PREFIX, "!!");
        HANDLE_FORMAT = Pattern.compile("^![-_\\w]*!$");
    }

    public Emitter(Writer writer, DumperOptions dumperOptions) {
        if (writer == null) {
            throw new NullPointerException("Writer must be provided.");
        }
        if (dumperOptions == null) {
            throw new NullPointerException("DumperOptions must be provided.");
        }
        this.stream = writer;
        this.states = new ArrayStack<>(100);
        this.state = new ExpectStreamStart(this, null);
        ArrayDeque arrayDeque = new ArrayDeque(100);
        this.events = arrayDeque;
        this.event = null;
        this.indents = new ArrayStack<>(10);
        this.indent = null;
        this.flowLevel = 0;
        this.mappingContext = false;
        this.simpleKeyContext = false;
        this.column = 0;
        this.whitespace = true;
        this.indention = true;
        this.openEnded = false;
        this.canonical = Boolean.valueOf(dumperOptions.isCanonical());
        this.prettyFlow = Boolean.valueOf(dumperOptions.isPrettyFlow());
        this.allowUnicode = dumperOptions.isAllowUnicode();
        this.bestIndent = 2;
        if (dumperOptions.getIndent() > 1 && dumperOptions.getIndent() < 10) {
            this.bestIndent = dumperOptions.getIndent();
        }
        this.indicatorIndent = dumperOptions.getIndicatorIndent();
        this.indentWithIndicator = dumperOptions.getIndentWithIndicator();
        this.bestWidth = 80;
        if (dumperOptions.getWidth() > this.bestIndent * 2) {
            this.bestWidth = dumperOptions.getWidth();
        }
        this.bestLineBreak = dumperOptions.getLineBreak().getString().toCharArray();
        this.splitLines = dumperOptions.getSplitLines();
        this.maxSimpleKeyLength = dumperOptions.getMaxSimpleKeyLength();
        this.emitComments = dumperOptions.isProcessComments();
        this.tagPrefixes = new LinkedHashMap();
        this.preparedAnchor = null;
        this.preparedTag = null;
        this.analysis = null;
        this.style = null;
        this.blockCommentsCollector = new CommentEventsCollector(arrayDeque, CommentType.BLANK_LINE, CommentType.BLOCK);
        this.inlineCommentsCollector = new CommentEventsCollector(arrayDeque, CommentType.IN_LINE);
    }

    public static /* synthetic */ int access$2210(Emitter emitter) {
        int i4 = emitter.flowLevel;
        emitter.flowLevel = i4 - 1;
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00a3, code lost:
    
        if (r13 != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r7 != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        r2 = true;
        r6 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.yaml.snakeyaml.emitter.ScalarAnalysis analyzeScalar(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.emitter.Emitter.analyzeScalar(java.lang.String):org.yaml.snakeyaml.emitter.ScalarAnalysis");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkEmptyDocument() {
        if (!(this.event instanceof DocumentStartEvent) || this.events.isEmpty()) {
            return false;
        }
        Event peek = this.events.peek();
        if (!(peek instanceof ScalarEvent)) {
            return false;
        }
        ScalarEvent scalarEvent = (ScalarEvent) peek;
        return scalarEvent.getAnchor() == null && scalarEvent.getTag() == null && scalarEvent.getImplicit() != null && scalarEvent.getValue().isEmpty();
    }

    private boolean checkEmptyMapping() {
        return (this.event instanceof MappingStartEvent) && !this.events.isEmpty() && (this.events.peek() instanceof MappingEndEvent);
    }

    private boolean checkEmptySequence() {
        return (this.event instanceof SequenceStartEvent) && !this.events.isEmpty() && (this.events.peek() instanceof SequenceEndEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkSimpleKey() {
        int i4;
        Event event = this.event;
        if (!(event instanceof NodeEvent) || ((NodeEvent) event).getAnchor() == null) {
            i4 = 0;
        } else {
            if (this.preparedAnchor == null) {
                this.preparedAnchor = prepareAnchor(((NodeEvent) this.event).getAnchor());
            }
            i4 = this.preparedAnchor.length() + 0;
        }
        Event event2 = this.event;
        String tag = event2 instanceof ScalarEvent ? ((ScalarEvent) event2).getTag() : event2 instanceof CollectionStartEvent ? ((CollectionStartEvent) event2).getTag() : null;
        if (tag != null) {
            if (this.preparedTag == null) {
                this.preparedTag = prepareTag(tag);
            }
            i4 += this.preparedTag.length();
        }
        Event event3 = this.event;
        if (event3 instanceof ScalarEvent) {
            if (this.analysis == null) {
                this.analysis = analyzeScalar(((ScalarEvent) event3).getValue());
            }
            i4 += this.analysis.getScalar().length();
        }
        if (i4 >= this.maxSimpleKeyLength) {
            return false;
        }
        Event event4 = this.event;
        return (event4 instanceof AliasEvent) || !(!(event4 instanceof ScalarEvent) || this.analysis.isEmpty() || this.analysis.isMultiline()) || checkEmptySequence() || checkEmptyMapping();
    }

    private DumperOptions.ScalarStyle chooseScalarStyle() {
        ScalarEvent scalarEvent = (ScalarEvent) this.event;
        if (this.analysis == null) {
            this.analysis = analyzeScalar(scalarEvent.getValue());
        }
        return ((scalarEvent.isPlain() || !scalarEvent.isDQuoted()) && !this.canonical.booleanValue()) ? (scalarEvent.isJson() && Tag.STR.getValue().equals(scalarEvent.getTag())) ? DumperOptions.ScalarStyle.DOUBLE_QUOTED : ((scalarEvent.isPlain() || scalarEvent.isJson()) && scalarEvent.getImplicit().canOmitTagInPlainScalar() && !(this.simpleKeyContext && (this.analysis.isEmpty() || this.analysis.isMultiline())) && ((this.flowLevel != 0 && this.analysis.isAllowFlowPlain()) || (this.flowLevel == 0 && this.analysis.isAllowBlockPlain()))) ? DumperOptions.ScalarStyle.PLAIN : ((scalarEvent.isLiteral() || scalarEvent.isFolded()) && this.flowLevel == 0 && !this.simpleKeyContext && this.analysis.isAllowBlock()) ? scalarEvent.getScalarStyle() : ((scalarEvent.isPlain() || scalarEvent.isSQuoted()) && this.analysis.isAllowSingleQuoted() && !(this.simpleKeyContext && this.analysis.isMultiline())) ? DumperOptions.ScalarStyle.SINGLE_QUOTED : DumperOptions.ScalarStyle.DOUBLE_QUOTED : DumperOptions.ScalarStyle.DOUBLE_QUOTED;
    }

    private String determineBlockHints(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        Constant constant = Constant.LINEBR;
        if (constant.has(str.charAt(0), " ")) {
            sb.append(this.bestIndent);
        }
        if (!constant.hasNo(str.charAt(str.length() - 1))) {
            str2 = (str.length() == 1 || constant.has(str.charAt(str.length() + (-2)))) ? "+" : "-";
            return sb.toString();
        }
        sb.append(str2);
        return sb.toString();
    }

    private void expectAlias() {
        if (!(this.event instanceof AliasEvent)) {
            throw new EmitterException("Alias must be provided");
        }
        processAnchor("*");
        this.state = this.states.pop();
    }

    private void expectBlockMapping() {
        increaseIndent(false, false);
        this.state = new ExpectFirstBlockMappingKey(this, null);
    }

    private void expectBlockSequence() {
        increaseIndent(false, this.mappingContext && !this.indention);
        this.state = new ExpectFirstBlockSequenceItem(this, null);
    }

    private void expectFlowMapping() {
        writeIndicator("{", true, true, false);
        this.flowLevel++;
        increaseIndent(true, false);
        if (this.prettyFlow.booleanValue()) {
            writeIndent();
        }
        this.state = new ExpectFirstFlowMappingKey(this, null);
    }

    private void expectFlowSequence() {
        writeIndicator("[", true, true, false);
        this.flowLevel++;
        increaseIndent(true, false);
        if (this.prettyFlow.booleanValue()) {
            writeIndent();
        }
        this.state = new ExpectFirstFlowSequenceItem(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void expectNode(boolean z3, boolean z4, boolean z5) {
        this.rootContext = z3;
        this.mappingContext = z4;
        this.simpleKeyContext = z5;
        Event event = this.event;
        if (event instanceof AliasEvent) {
            expectAlias();
            return;
        }
        if (!(event instanceof ScalarEvent) && !(event instanceof CollectionStartEvent)) {
            throw new EmitterException("expected NodeEvent, but got " + this.event);
        }
        processAnchor("&");
        processTag();
        Event event2 = this.event;
        if (event2 instanceof ScalarEvent) {
            expectScalar();
            return;
        }
        if (event2 instanceof SequenceStartEvent) {
            if (this.flowLevel != 0 || this.canonical.booleanValue() || ((SequenceStartEvent) this.event).isFlow() || checkEmptySequence()) {
                expectFlowSequence();
                return;
            } else {
                expectBlockSequence();
                return;
            }
        }
        if (this.flowLevel != 0 || this.canonical.booleanValue() || ((MappingStartEvent) this.event).isFlow() || checkEmptyMapping()) {
            expectFlowMapping();
        } else {
            expectBlockMapping();
        }
    }

    private void expectScalar() {
        increaseIndent(true, false);
        processScalar();
        this.indent = this.indents.pop();
        this.state = this.states.pop();
    }

    private static boolean hasLeadingZero(String str) {
        if (str.length() <= 1 || str.charAt(0) != '0') {
            return false;
        }
        for (int i4 = 1; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (!((charAt >= '0' && charAt <= '9') || charAt == '_')) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void increaseIndent(boolean z3, boolean z4) {
        int intValue;
        this.indents.push(this.indent);
        Integer num = this.indent;
        if (num == null) {
            intValue = z3 ? this.bestIndent : 0;
        } else if (z4) {
            return;
        } else {
            intValue = num.intValue() + this.bestIndent;
        }
        this.indent = Integer.valueOf(intValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFoldedOrLiteral(Event event) {
        if (!event.is(Event.ID.Scalar)) {
            return false;
        }
        DumperOptions.ScalarStyle scalarStyle = ((ScalarEvent) event).getScalarStyle();
        return scalarStyle == DumperOptions.ScalarStyle.FOLDED || scalarStyle == DumperOptions.ScalarStyle.LITERAL;
    }

    private boolean needEvents(Iterator<Event> it, int i4) {
        int i5 = 0;
        int i6 = 0;
        while (it.hasNext()) {
            Event next = it.next();
            if (!(next instanceof CommentEvent)) {
                i5++;
                if ((next instanceof DocumentStartEvent) || (next instanceof CollectionStartEvent)) {
                    i6++;
                } else if ((next instanceof DocumentEndEvent) || (next instanceof CollectionEndEvent)) {
                    i6--;
                } else if (next instanceof StreamEndEvent) {
                    i6 = -1;
                }
                if (i6 < 0) {
                    return false;
                }
            }
        }
        return i5 < i4;
    }

    private boolean needMoreEvents() {
        if (this.events.isEmpty()) {
            return true;
        }
        Iterator<Event> it = this.events.iterator();
        do {
            Event next = it.next();
            if (!(next instanceof CommentEvent)) {
                if (next instanceof DocumentStartEvent) {
                    return needEvents(it, 1);
                }
                if (next instanceof SequenceStartEvent) {
                    return needEvents(it, 2);
                }
                if (next instanceof MappingStartEvent) {
                    return needEvents(it, 3);
                }
                if (next instanceof StreamStartEvent) {
                    return needEvents(it, 2);
                }
                if (!(next instanceof StreamEndEvent) && this.emitComments) {
                    return needEvents(it, 1);
                }
                return false;
            }
        } while (it.hasNext());
        return true;
    }

    public static String prepareAnchor(String str) {
        if (str.isEmpty()) {
            throw new EmitterException("anchor must not be empty");
        }
        for (Character ch : INVALID_ANCHOR) {
            if (str.indexOf(ch.charValue()) > -1) {
                throw new EmitterException("Invalid character '" + ch + "' in the anchor: " + str);
            }
        }
        if (SPACES_PATTERN.matcher(str).find()) {
            throw new EmitterException("Anchor may not contain spaces: ".concat(str));
        }
        return str;
    }

    private String prepareTag(String str) {
        StringBuilder sb;
        if (str.isEmpty()) {
            throw new EmitterException("tag must not be empty");
        }
        if ("!".equals(str)) {
            return str;
        }
        String str2 = null;
        for (String str3 : this.tagPrefixes.keySet()) {
            if (str.startsWith(str3) && ("!".equals(str3) || str3.length() < str.length())) {
                str2 = str3;
            }
        }
        if (str2 != null) {
            str = str.substring(str2.length());
            str2 = this.tagPrefixes.get(str2);
        }
        if (str2 != null) {
            sb = new StringBuilder();
            sb.append(str2);
        } else {
            sb = new StringBuilder("!<");
            sb.append(str);
            str = ">";
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String prepareTagHandle(String str) {
        if (str.isEmpty()) {
            throw new EmitterException("tag handle must not be empty");
        }
        if (str.charAt(0) != '!' || str.charAt(str.length() - 1) != '!') {
            throw new EmitterException("tag handle must start and end with '!': ".concat(str));
        }
        if ("!".equals(str) || HANDLE_FORMAT.matcher(str).matches()) {
            return str;
        }
        throw new EmitterException("invalid character in the tag handle: ".concat(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String prepareTagPrefix(String str) {
        if (str.isEmpty()) {
            throw new EmitterException("tag prefix must not be empty");
        }
        StringBuilder sb = new StringBuilder();
        int i4 = str.charAt(0) == '!' ? 1 : 0;
        while (i4 < str.length()) {
            i4++;
        }
        sb.append((CharSequence) str, 0, i4);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String prepareVersion(DumperOptions.Version version) {
        if (version.major() == 1) {
            return version.getRepresentation();
        }
        throw new EmitterException("unsupported YAML version: " + version);
    }

    private void processAnchor(String str) {
        NodeEvent nodeEvent = (NodeEvent) this.event;
        if (nodeEvent.getAnchor() == null) {
            this.preparedAnchor = null;
            return;
        }
        if (this.preparedAnchor == null) {
            this.preparedAnchor = prepareAnchor(nodeEvent.getAnchor());
        }
        writeIndicator(str + this.preparedAnchor, true, false, false);
        this.preparedAnchor = null;
    }

    private void processScalar() {
        ScalarEvent scalarEvent = (ScalarEvent) this.event;
        if (this.analysis == null) {
            this.analysis = analyzeScalar(scalarEvent.getValue());
        }
        boolean z3 = !this.simpleKeyContext && this.splitLines;
        int i4 = AnonymousClass1.$SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[this.style.ordinal()];
        if (i4 == 1) {
            writePlain(this.analysis.getScalar(), z3);
        } else if (i4 == 2) {
            writeDoubleQuoted(this.analysis.getScalar(), z3);
        } else if (i4 == 3) {
            writeSingleQuoted(this.analysis.getScalar(), z3);
        } else if (i4 == 4) {
            writeFolded(this.analysis.getScalar(), z3);
        } else {
            if (i4 != 5) {
                throw new YAMLException("Unexpected style: " + this.style);
            }
            writeLiteral(this.analysis.getScalar());
        }
        this.analysis = null;
        this.style = null;
    }

    private void processTag() {
        String tag;
        Event event = this.event;
        if (event instanceof ScalarEvent) {
            ScalarEvent scalarEvent = (ScalarEvent) event;
            tag = scalarEvent.getTag();
            if (this.style == null) {
                this.style = chooseScalarStyle();
            }
            if (!this.canonical.booleanValue() || tag == null) {
                DumperOptions.ScalarStyle scalarStyle = this.style;
                DumperOptions.ScalarStyle scalarStyle2 = DumperOptions.ScalarStyle.PLAIN;
                if ((scalarStyle == scalarStyle2 && scalarEvent.getImplicit().canOmitTagInPlainScalar()) || (this.style != scalarStyle2 && scalarEvent.getImplicit().canOmitTagInNonPlainScalar())) {
                    this.preparedTag = null;
                    return;
                }
            }
            if (scalarEvent.getImplicit().canOmitTagInPlainScalar() && tag == null) {
                this.preparedTag = null;
                tag = "!";
            }
        } else {
            CollectionStartEvent collectionStartEvent = (CollectionStartEvent) event;
            tag = collectionStartEvent.getTag();
            if ((!this.canonical.booleanValue() || tag == null) && collectionStartEvent.getImplicit()) {
                this.preparedTag = null;
                return;
            }
        }
        if (tag == null) {
            throw new EmitterException("tag is not specified");
        }
        if (this.preparedTag == null) {
            this.preparedTag = prepareTag(tag);
        }
        writeIndicator(this.preparedTag, true, false, false);
        this.preparedTag = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeBlockComment() {
        if (this.blockCommentsCollector.isEmpty()) {
            return;
        }
        writeIndent();
        writeCommentLines(this.blockCommentsCollector.consume());
    }

    private boolean writeCommentLines(List<CommentLine> list) {
        if (!this.emitComments) {
            return false;
        }
        boolean z3 = false;
        boolean z4 = true;
        int i4 = 0;
        for (CommentLine commentLine : list) {
            if (commentLine.getCommentType() != CommentType.BLANK_LINE) {
                if (z4) {
                    writeIndicator("#", commentLine.getCommentType() == CommentType.IN_LINE, false, false);
                    int i5 = this.column;
                    i4 = i5 > 0 ? i5 - 1 : 0;
                    z4 = false;
                } else {
                    writeWhitespace(i4);
                    writeIndicator("#", false, false, false);
                }
                this.stream.write(commentLine.getValue());
                writeLineBreak(null);
            } else {
                writeLineBreak(null);
                writeIndent();
            }
            z3 = true;
        }
        return z3;
    }

    private void writeDoubleQuoted(String str, boolean z3) {
        String str2;
        StringBuilder sb;
        int length;
        String substring;
        String str3;
        int i4;
        String str4;
        writeIndicator("\"", true, false, false);
        int i5 = 0;
        int i6 = 0;
        while (i5 <= str.length()) {
            Character valueOf = i5 < str.length() ? Character.valueOf(str.charAt(i5)) : null;
            if (valueOf == null || "\"\\\u0085\u2028\u2029\ufeff".indexOf(valueOf.charValue()) != -1 || ' ' > valueOf.charValue() || valueOf.charValue() > '~') {
                if (i6 < i5) {
                    int i7 = i5 - i6;
                    this.column += i7;
                    this.stream.write(str, i6, i7);
                    i6 = i5;
                }
                if (valueOf != null) {
                    Map<Character, String> map = ESCAPE_REPLACEMENTS;
                    if (map.containsKey(valueOf)) {
                        sb = new StringBuilder("\\");
                        substring = map.get(valueOf);
                    } else {
                        int charValue = (!Character.isHighSurrogate(valueOf.charValue()) || (i4 = i5 + 1) >= str.length()) ? valueOf.charValue() : Character.toCodePoint(valueOf.charValue(), str.charAt(i4));
                        if (this.allowUnicode && StreamReader.isPrintable(charValue)) {
                            String valueOf2 = String.valueOf(Character.toChars(charValue));
                            if (Character.charCount(charValue) == 2) {
                                i5++;
                            }
                            str3 = valueOf2;
                            this.column = str3.length() + this.column;
                            this.stream.write(str3);
                            i6 = i5 + 1;
                        } else if (valueOf.charValue() <= 255) {
                            String str5 = "0" + Integer.toString(valueOf.charValue(), 16);
                            sb = new StringBuilder("\\x");
                            substring = str5.substring(str5.length() - 2);
                        } else {
                            if (Character.charCount(charValue) == 2) {
                                i5++;
                                str2 = "000" + Long.toHexString(charValue);
                                sb = new StringBuilder("\\U");
                                length = str2.length() - 8;
                            } else {
                                str2 = "000" + Integer.toString(valueOf.charValue(), 16);
                                sb = new StringBuilder("\\u");
                                length = str2.length() - 4;
                            }
                            substring = str2.substring(length);
                        }
                    }
                    sb.append(substring);
                    str3 = sb.toString();
                    this.column = str3.length() + this.column;
                    this.stream.write(str3);
                    i6 = i5 + 1;
                }
            }
            if (i5 > 0 && i5 < str.length() - 1 && (valueOf.charValue() == ' ' || i6 >= i5)) {
                if ((i5 - i6) + this.column > this.bestWidth && z3) {
                    if (i6 >= i5) {
                        str4 = "\\";
                    } else {
                        str4 = str.substring(i6, i5) + "\\";
                    }
                    if (i6 < i5) {
                        i6 = i5;
                    }
                    this.column = str4.length() + this.column;
                    this.stream.write(str4);
                    writeIndent();
                    this.whitespace = false;
                    this.indention = false;
                    if (str.charAt(i6) == ' ') {
                        this.column++;
                        this.stream.write("\\");
                    }
                }
            }
            i5++;
        }
        writeIndicator("\"", false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean writeInlineComments() {
        return writeCommentLines(this.inlineCommentsCollector.consume());
    }

    private void writeLineBreak(String str) {
        this.whitespace = true;
        this.indention = true;
        this.column = 0;
        if (str == null) {
            this.stream.write(this.bestLineBreak);
        } else {
            this.stream.write(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x003b, code lost:
    
        if (r5 != r17.length()) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0082, code lost:
    
        if (r8 < r5) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeSingleQuoted(java.lang.String r17, boolean r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "'"
            r3 = 1
            r4 = 0
            r0.writeIndicator(r2, r3, r4, r4)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        Lf:
            int r9 = r17.length()
            if (r5 > r9) goto Lb5
            int r9 = r17.length()
            if (r5 >= r9) goto L20
            char r9 = r1.charAt(r5)
            goto L21
        L20:
            r9 = 0
        L21:
            r10 = 32
            if (r6 == 0) goto L3e
            if (r9 == 0) goto L29
            if (r9 == r10) goto L91
        L29:
            int r11 = r8 + 1
            if (r11 != r5) goto L84
            int r11 = r0.column
            int r12 = r0.bestWidth
            if (r11 <= r12) goto L84
            if (r18 == 0) goto L84
            if (r8 == 0) goto L84
            int r11 = r17.length()
            if (r5 == r11) goto L84
            goto L74
        L3e:
            if (r7 == 0) goto L78
            if (r9 == 0) goto L4a
            org.yaml.snakeyaml.scanner.Constant r11 = org.yaml.snakeyaml.scanner.Constant.LINEBR
            boolean r11 = r11.hasNo(r9)
            if (r11 == 0) goto L91
        L4a:
            char r11 = r1.charAt(r8)
            r12 = 0
            r13 = 10
            if (r11 != r13) goto L56
            r0.writeLineBreak(r12)
        L56:
            java.lang.String r8 = r1.substring(r8, r5)
            char[] r8 = r8.toCharArray()
            int r11 = r8.length
            r14 = 0
        L60:
            if (r14 >= r11) goto L74
            char r15 = r8[r14]
            if (r15 != r13) goto L6a
            r0.writeLineBreak(r12)
            goto L71
        L6a:
            java.lang.String r15 = java.lang.String.valueOf(r15)
            r0.writeLineBreak(r15)
        L71:
            int r14 = r14 + 1
            goto L60
        L74:
            r16.writeIndent()
            goto L90
        L78:
            org.yaml.snakeyaml.scanner.Constant r11 = org.yaml.snakeyaml.scanner.Constant.LINEBR
            java.lang.String r12 = "\u0000 '"
            boolean r11 = r11.has(r9, r12)
            if (r11 == 0) goto L91
            if (r8 >= r5) goto L91
        L84:
            int r11 = r5 - r8
            int r12 = r0.column
            int r12 = r12 + r11
            r0.column = r12
            java.io.Writer r12 = r0.stream
            r12.write(r1, r8, r11)
        L90:
            r8 = r5
        L91:
            r11 = 39
            if (r9 != r11) goto La4
            int r8 = r0.column
            int r8 = r8 + 2
            r0.column = r8
            java.io.Writer r8 = r0.stream
            java.lang.String r11 = "''"
            r8.write(r11)
            int r8 = r5 + 1
        La4:
            if (r9 == 0) goto Lb1
            if (r9 != r10) goto Laa
            r6 = 1
            goto Lab
        Laa:
            r6 = 0
        Lab:
            org.yaml.snakeyaml.scanner.Constant r7 = org.yaml.snakeyaml.scanner.Constant.LINEBR
            boolean r7 = r7.has(r9)
        Lb1:
            int r5 = r5 + 1
            goto Lf
        Lb5:
            r0.writeIndicator(r2, r4, r4, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.emitter.Emitter.writeSingleQuoted(java.lang.String, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeWhitespace(int i4) {
        if (i4 <= 0) {
            return;
        }
        this.whitespace = true;
        char[] cArr = new char[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            cArr[i5] = ' ';
        }
        this.column += i4;
        this.stream.write(cArr);
    }

    @Override // org.yaml.snakeyaml.emitter.Emitable
    public void emit(Event event) {
        this.events.add(event);
        while (!needMoreEvents()) {
            this.event = this.events.poll();
            this.state.expect();
            this.event = null;
        }
    }

    public void flushStream() {
        this.stream.flush();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0087, code lost:
    
        if (r6 != 0) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeFolded(java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.emitter.Emitter.writeFolded(java.lang.String, boolean):void");
    }

    public void writeIndent() {
        int i4;
        Integer num = this.indent;
        int intValue = num != null ? num.intValue() : 0;
        if (!this.indention || (i4 = this.column) > intValue || (i4 == intValue && !this.whitespace)) {
            writeLineBreak(null);
        }
        writeWhitespace(intValue - this.column);
    }

    public void writeIndicator(String str, boolean z3, boolean z4, boolean z5) {
        if (!this.whitespace && z3) {
            this.column++;
            this.stream.write(SPACE);
        }
        this.whitespace = z4;
        this.indention = this.indention && z5;
        this.column = str.length() + this.column;
        this.openEnded = false;
        this.stream.write(str);
    }

    public void writeLiteral(String str) {
        String determineBlockHints = determineBlockHints(str);
        boolean z3 = true;
        writeIndicator(u0.f("|", determineBlockHints), true, false, false);
        if (determineBlockHints.length() > 0 && determineBlockHints.charAt(determineBlockHints.length() - 1) == '+') {
            this.openEnded = true;
        }
        if (!writeInlineComments()) {
            writeLineBreak(null);
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 <= str.length()) {
            char charAt = i4 < str.length() ? str.charAt(i4) : (char) 0;
            if (z3) {
                if (charAt == 0 || Constant.LINEBR.hasNo(charAt)) {
                    for (char c : str.substring(i5, i4).toCharArray()) {
                        if (c == '\n') {
                            writeLineBreak(null);
                        } else {
                            writeLineBreak(String.valueOf(c));
                        }
                    }
                    if (charAt != 0) {
                        writeIndent();
                    }
                    i5 = i4;
                }
            } else if (charAt == 0 || Constant.LINEBR.has(charAt)) {
                this.stream.write(str, i5, i4 - i5);
                if (charAt == 0) {
                    writeLineBreak(null);
                }
                i5 = i4;
            }
            if (charAt != 0) {
                z3 = Constant.LINEBR.has(charAt);
            }
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r15 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008e, code lost:
    
        if (r8.has(r6, "\u0000 ") != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writePlain(java.lang.String r14, boolean r15) {
        /*
            r13 = this;
            boolean r0 = r13.rootContext
            r1 = 1
            if (r0 == 0) goto L7
            r13.openEnded = r1
        L7:
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto Le
            return
        Le:
            boolean r0 = r13.whitespace
            if (r0 != 0) goto L1e
            int r0 = r13.column
            int r0 = r0 + r1
            r13.column = r0
            java.io.Writer r0 = r13.stream
            char[] r2 = org.yaml.snakeyaml.emitter.Emitter.SPACE
            r0.write(r2)
        L1e:
            r0 = 0
            r13.whitespace = r0
            r13.indention = r0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        L27:
            int r6 = r14.length()
            if (r2 > r6) goto Lae
            int r6 = r14.length()
            if (r2 >= r6) goto L38
            char r6 = r14.charAt(r2)
            goto L39
        L38:
            r6 = 0
        L39:
            r7 = 32
            if (r3 == 0) goto L4c
            if (r6 == r7) goto L9d
            int r8 = r5 + 1
            if (r8 != r2) goto L90
            int r8 = r13.column
            int r9 = r13.bestWidth
            if (r8 <= r9) goto L90
            if (r15 == 0) goto L90
            goto L80
        L4c:
            org.yaml.snakeyaml.scanner.Constant r8 = org.yaml.snakeyaml.scanner.Constant.LINEBR
            if (r4 == 0) goto L88
            boolean r8 = r8.hasNo(r6)
            if (r8 == 0) goto L9d
            char r8 = r14.charAt(r5)
            r9 = 0
            r10 = 10
            if (r8 != r10) goto L62
            r13.writeLineBreak(r9)
        L62:
            java.lang.String r5 = r14.substring(r5, r2)
            char[] r5 = r5.toCharArray()
            int r8 = r5.length
            r11 = 0
        L6c:
            if (r11 >= r8) goto L80
            char r12 = r5[r11]
            if (r12 != r10) goto L76
            r13.writeLineBreak(r9)
            goto L7d
        L76:
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r13.writeLineBreak(r12)
        L7d:
            int r11 = r11 + 1
            goto L6c
        L80:
            r13.writeIndent()
            r13.whitespace = r0
            r13.indention = r0
            goto L9c
        L88:
            java.lang.String r9 = "\u0000 "
            boolean r8 = r8.has(r6, r9)
            if (r8 == 0) goto L9d
        L90:
            int r8 = r2 - r5
            int r9 = r13.column
            int r9 = r9 + r8
            r13.column = r9
            java.io.Writer r9 = r13.stream
            r9.write(r14, r5, r8)
        L9c:
            r5 = r2
        L9d:
            if (r6 == 0) goto Laa
            if (r6 != r7) goto La3
            r3 = 1
            goto La4
        La3:
            r3 = 0
        La4:
            org.yaml.snakeyaml.scanner.Constant r4 = org.yaml.snakeyaml.scanner.Constant.LINEBR
            boolean r4 = r4.has(r6)
        Laa:
            int r2 = r2 + 1
            goto L27
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.yaml.snakeyaml.emitter.Emitter.writePlain(java.lang.String, boolean):void");
    }

    public void writeStreamEnd() {
        flushStream();
    }

    public void writeStreamStart() {
    }

    public void writeTagDirective(String str, String str2) {
        this.stream.write("%TAG ");
        this.stream.write(str);
        this.stream.write(SPACE);
        this.stream.write(str2);
        writeLineBreak(null);
    }

    public void writeVersionDirective(String str) {
        this.stream.write("%YAML ");
        this.stream.write(str);
        writeLineBreak(null);
    }
}
