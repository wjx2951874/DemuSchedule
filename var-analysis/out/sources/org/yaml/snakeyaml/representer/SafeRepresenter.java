package org.yaml.snakeyaml.representer;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.reader.StreamReader;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class SafeRepresenter extends BaseRepresenter {
    private static final Pattern MULTILINE_PATTERN = Pattern.compile("\n|\u0085|\u2028|\u2029");
    protected Map<Class<? extends Object>, Tag> classTags;
    protected DumperOptions.NonPrintableStyle nonPrintableStyle;
    protected TimeZone timeZone = null;

    public static class IteratorWrapper implements Iterable<Object> {
        private final Iterator<Object> iter;

        public IteratorWrapper(Iterator<Object> it) {
            this.iter = it;
        }

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.iter;
        }
    }

    public class RepresentArray implements Represent {
        public RepresentArray() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            return SafeRepresenter.this.representSequence(Tag.SEQ, Arrays.asList((Object[]) obj), DumperOptions.FlowStyle.AUTO);
        }
    }

    public class RepresentBoolean implements Represent {
        public RepresentBoolean() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            return SafeRepresenter.this.representScalar(Tag.BOOL, Boolean.TRUE.equals(obj) ? "true" : "false");
        }
    }

    public class RepresentByteArray implements Represent {
        public RepresentByteArray() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            Base64.Encoder encoder;
            String encodeToString;
            encoder = Base64.getEncoder();
            encodeToString = encoder.encodeToString((byte[]) obj);
            return SafeRepresenter.this.representScalar(Tag.BINARY, String.valueOf(encodeToString), DumperOptions.ScalarStyle.LITERAL);
        }
    }

    public class RepresentDate implements Represent {
        public RepresentDate() {
        }

        public Tag getDefaultTag() {
            return Tag.TIMESTAMP;
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            Calendar calendar;
            if (obj instanceof Calendar) {
                calendar = (Calendar) obj;
            } else {
                calendar = Calendar.getInstance(SafeRepresenter.this.getTimeZone() == null ? TimeZone.getTimeZone("UTC") : SafeRepresenter.this.timeZone);
                calendar.setTime((Date) obj);
            }
            int i4 = calendar.get(1);
            int i5 = calendar.get(2) + 1;
            int i6 = calendar.get(5);
            int i7 = calendar.get(11);
            int i8 = calendar.get(12);
            int i9 = calendar.get(13);
            int i10 = calendar.get(14);
            StringBuilder sb = new StringBuilder(String.valueOf(i4));
            while (sb.length() < 4) {
                sb.insert(0, "0");
            }
            sb.append("-");
            if (i5 < 10) {
                sb.append("0");
            }
            sb.append(i5);
            sb.append("-");
            if (i6 < 10) {
                sb.append("0");
            }
            sb.append(i6);
            sb.append("T");
            if (i7 < 10) {
                sb.append("0");
            }
            sb.append(i7);
            sb.append(":");
            if (i8 < 10) {
                sb.append("0");
            }
            sb.append(i8);
            sb.append(":");
            if (i9 < 10) {
                sb.append("0");
            }
            sb.append(i9);
            if (i10 > 0) {
                sb.append(i10 < 10 ? ".00" : i10 < 100 ? ".0" : ".");
                sb.append(i10);
            }
            int offset = calendar.getTimeZone().getOffset(calendar.getTime().getTime());
            if (offset == 0) {
                sb.append('Z');
            } else {
                if (offset < 0) {
                    sb.append('-');
                    offset *= -1;
                } else {
                    sb.append('+');
                }
                int i11 = offset / 60000;
                int i12 = i11 / 60;
                int i13 = i11 % 60;
                if (i12 < 10) {
                    sb.append('0');
                }
                sb.append(i12);
                sb.append(':');
                if (i13 < 10) {
                    sb.append('0');
                }
                sb.append(i13);
            }
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representScalar(safeRepresenter.getTag(obj.getClass(), getDefaultTag()), sb.toString());
        }
    }

    public class RepresentEnum implements Represent {
        public RepresentEnum() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            Tag tag = new Tag((Class<? extends Object>) obj.getClass());
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representScalar(safeRepresenter.getTag(obj.getClass(), tag), ((Enum) obj).name());
        }
    }

    public class RepresentIterator implements Represent {
        public RepresentIterator() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            Iterator it = (Iterator) obj;
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representSequence(safeRepresenter.getTag(obj.getClass(), Tag.SEQ), new IteratorWrapper(it), DumperOptions.FlowStyle.AUTO);
        }
    }

    public class RepresentList implements Represent {
        public RepresentList() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representSequence(safeRepresenter.getTag(obj.getClass(), Tag.SEQ), (List) obj, DumperOptions.FlowStyle.AUTO);
        }
    }

    public class RepresentMap implements Represent {
        public RepresentMap() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representMapping(safeRepresenter.getTag(obj.getClass(), Tag.MAP), (Map) obj, DumperOptions.FlowStyle.AUTO);
        }
    }

    public class RepresentNull implements Represent {
        public RepresentNull() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            return SafeRepresenter.this.representScalar(Tag.NULL, "null");
        }
    }

    public class RepresentNumber implements Represent {
        public RepresentNumber() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            Tag tag;
            String obj2;
            if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
                tag = Tag.INT;
                obj2 = obj.toString();
            } else {
                Number number = (Number) obj;
                tag = Tag.FLOAT;
                obj2 = number.equals(Double.valueOf(Double.NaN)) ? ".NaN" : number.equals(Double.valueOf(Double.POSITIVE_INFINITY)) ? ".inf" : number.equals(Double.valueOf(Double.NEGATIVE_INFINITY)) ? "-.inf" : number.toString();
            }
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representScalar(safeRepresenter.getTag(obj.getClass(), tag), obj2);
        }
    }

    public class RepresentPrimitiveArray implements Represent {
        public RepresentPrimitiveArray() {
        }

        private List<Boolean> asBooleanList(Object obj) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList = new ArrayList(zArr.length);
            for (boolean z3 : zArr) {
                arrayList.add(Boolean.valueOf(z3));
            }
            return arrayList;
        }

        private List<Byte> asByteList(Object obj) {
            byte[] bArr = (byte[]) obj;
            ArrayList arrayList = new ArrayList(bArr.length);
            for (byte b4 : bArr) {
                arrayList.add(Byte.valueOf(b4));
            }
            return arrayList;
        }

        private List<Character> asCharList(Object obj) {
            char[] cArr = (char[]) obj;
            ArrayList arrayList = new ArrayList(cArr.length);
            for (char c : cArr) {
                arrayList.add(Character.valueOf(c));
            }
            return arrayList;
        }

        private List<Double> asDoubleList(Object obj) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList = new ArrayList(dArr.length);
            for (double d4 : dArr) {
                arrayList.add(Double.valueOf(d4));
            }
            return arrayList;
        }

        private List<Float> asFloatList(Object obj) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f4 : fArr) {
                arrayList.add(Float.valueOf(f4));
            }
            return arrayList;
        }

        private List<Integer> asIntList(Object obj) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i4 : iArr) {
                arrayList.add(Integer.valueOf(i4));
            }
            return arrayList;
        }

        private List<Long> asLongList(Object obj) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList = new ArrayList(jArr.length);
            for (long j4 : jArr) {
                arrayList.add(Long.valueOf(j4));
            }
            return arrayList;
        }

        private List<Short> asShortList(Object obj) {
            short[] sArr = (short[]) obj;
            ArrayList arrayList = new ArrayList(sArr.length);
            for (short s3 : sArr) {
                arrayList.add(Short.valueOf(s3));
            }
            return arrayList;
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            SafeRepresenter safeRepresenter;
            Tag tag;
            Iterable<?> asBooleanList;
            Class<?> componentType = obj.getClass().getComponentType();
            if (Byte.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asByteList(obj);
            } else if (Short.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asShortList(obj);
            } else if (Integer.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asIntList(obj);
            } else if (Long.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asLongList(obj);
            } else if (Float.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asFloatList(obj);
            } else if (Double.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asDoubleList(obj);
            } else if (Character.TYPE == componentType) {
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asCharList(obj);
            } else {
                if (Boolean.TYPE != componentType) {
                    throw new YAMLException("Unexpected primitive '" + componentType.getCanonicalName() + "'");
                }
                safeRepresenter = SafeRepresenter.this;
                tag = Tag.SEQ;
                asBooleanList = asBooleanList(obj);
            }
            return safeRepresenter.representSequence(tag, asBooleanList, DumperOptions.FlowStyle.AUTO);
        }
    }

    public class RepresentSet implements Represent {
        public RepresentSet() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((Set) obj).iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), null);
            }
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representMapping(safeRepresenter.getTag(obj.getClass(), Tag.SET), linkedHashMap, DumperOptions.FlowStyle.AUTO);
        }
    }

    public class RepresentString implements Represent {
        public RepresentString() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            Base64.Encoder encoder;
            Tag tag = Tag.STR;
            DumperOptions.ScalarStyle scalarStyle = SafeRepresenter.this.defaultScalarStyle;
            String obj2 = obj.toString();
            if (SafeRepresenter.this.nonPrintableStyle == DumperOptions.NonPrintableStyle.BINARY && !StreamReader.isPrintable(obj2)) {
                tag = Tag.BINARY;
                byte[] bytes = obj2.getBytes(StandardCharsets.UTF_8);
                if (!new String(bytes, StandardCharsets.UTF_8).equals(obj2)) {
                    throw new YAMLException("invalid string value has occurred");
                }
                encoder = Base64.getEncoder();
                obj2 = encoder.encodeToString(bytes);
                scalarStyle = DumperOptions.ScalarStyle.LITERAL;
            }
            if (SafeRepresenter.this.defaultScalarStyle == DumperOptions.ScalarStyle.PLAIN && SafeRepresenter.MULTILINE_PATTERN.matcher(obj2).find()) {
                scalarStyle = DumperOptions.ScalarStyle.LITERAL;
            }
            return SafeRepresenter.this.representScalar(tag, obj2, scalarStyle);
        }
    }

    public class RepresentUuid implements Represent {
        public RepresentUuid() {
        }

        @Override // org.yaml.snakeyaml.representer.Represent
        public Node representData(Object obj) {
            SafeRepresenter safeRepresenter = SafeRepresenter.this;
            return safeRepresenter.representScalar(safeRepresenter.getTag(obj.getClass(), new Tag((Class<? extends Object>) UUID.class)), obj.toString());
        }
    }

    public SafeRepresenter(DumperOptions dumperOptions) {
        if (dumperOptions == null) {
            throw new NullPointerException("DumperOptions must be provided.");
        }
        this.nullRepresenter = new RepresentNull();
        this.representers.put(String.class, new RepresentString());
        this.representers.put(Boolean.class, new RepresentBoolean());
        this.representers.put(Character.class, new RepresentString());
        this.representers.put(UUID.class, new RepresentUuid());
        this.representers.put(byte[].class, new RepresentByteArray());
        RepresentPrimitiveArray representPrimitiveArray = new RepresentPrimitiveArray();
        this.representers.put(short[].class, representPrimitiveArray);
        this.representers.put(int[].class, representPrimitiveArray);
        this.representers.put(long[].class, representPrimitiveArray);
        this.representers.put(float[].class, representPrimitiveArray);
        this.representers.put(double[].class, representPrimitiveArray);
        this.representers.put(char[].class, representPrimitiveArray);
        this.representers.put(boolean[].class, representPrimitiveArray);
        this.multiRepresenters.put(Number.class, new RepresentNumber());
        this.multiRepresenters.put(List.class, new RepresentList());
        this.multiRepresenters.put(Map.class, new RepresentMap());
        this.multiRepresenters.put(Set.class, new RepresentSet());
        this.multiRepresenters.put(Iterator.class, new RepresentIterator());
        this.multiRepresenters.put(new Object[0].getClass(), new RepresentArray());
        this.multiRepresenters.put(Date.class, new RepresentDate());
        this.multiRepresenters.put(Enum.class, new RepresentEnum());
        this.multiRepresenters.put(Calendar.class, new RepresentDate());
        this.classTags = new HashMap();
        this.nonPrintableStyle = dumperOptions.getNonPrintableStyle();
        setDefaultScalarStyle(dumperOptions.getDefaultScalarStyle());
        setDefaultFlowStyle(dumperOptions.getDefaultFlowStyle());
    }

    public Tag addClassTag(Class<? extends Object> cls, Tag tag) {
        if (tag != null) {
            return this.classTags.put(cls, tag);
        }
        throw new NullPointerException("Tag must be provided.");
    }

    public Tag getTag(Class<?> cls, Tag tag) {
        return this.classTags.containsKey(cls) ? this.classTags.get(cls) : tag;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }
}
