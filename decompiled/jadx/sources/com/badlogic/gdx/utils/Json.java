package com.badlogic.gdx.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.IntSet;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.JsonWriter;
import com.badlogic.gdx.utils.LongMap;
import com.badlogic.gdx.utils.ObjectFloatMap;
import com.badlogic.gdx.utils.ObjectIntMap;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.ObjectSet;
import com.badlogic.gdx.utils.reflect.ArrayReflection;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.badlogic.gdx.utils.reflect.Constructor;
import com.badlogic.gdx.utils.reflect.Field;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.google.android.play.core.common.Application;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class Json {
    private static final boolean debug = false;
    private final ObjectMap<Class, Object[]> classToDefaultValues;
    private final ObjectMap<Class, Serializer> classToSerializer;
    private final ObjectMap<Class, String> classToTag;
    private Serializer defaultSerializer;
    private boolean enumNames;
    private final Object[] equals1;
    private final Object[] equals2;
    private boolean ignoreDeprecated;
    private boolean ignoreUnknownFields;
    private JsonWriter.OutputType outputType;
    private boolean quoteLongValues;
    private boolean readDeprecated;
    private boolean sortFields;
    private final ObjectMap<String, Class> tagToClass;
    private String typeName;
    private final ObjectMap<Class, OrderedMap<String, FieldMetadata>> typeToFields;
    private boolean usePrototypes;
    private JsonWriter writer;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FieldMetadata {
        boolean deprecated;
        Class elementType;
        final Field field;

        public FieldMetadata(Field field) {
            this.field = field;
            this.elementType = field.getElementType((ClassReflection.isAssignableFrom(ObjectMap.class, field.getType()) || ClassReflection.isAssignableFrom(Map.class, field.getType())) ? 1 : 0);
            this.deprecated = field.isAnnotationPresent(Deprecated.class);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ReadOnlySerializer<T> implements Serializer<T> {
        @Override // com.badlogic.gdx.utils.Json.Serializer
        public abstract T read(Json json, JsonValue jsonValue, Class cls);

        @Override // com.badlogic.gdx.utils.Json.Serializer
        public void write(Json json, T t4, Class cls) {
        }
    }

    /* loaded from: classes.dex */
    public interface Serializable {
        void read(Json json, JsonValue jsonValue);

        void write(Json json);
    }

    /* loaded from: classes.dex */
    public interface Serializer<T> {
        T read(Json json, JsonValue jsonValue, Class cls);

        void write(Json json, T t4, Class cls);
    }

    public Json() {
        this.typeName = Application.s("ఱ");
        this.usePrototypes = true;
        this.enumNames = true;
        this.typeToFields = new ObjectMap<>();
        this.tagToClass = new ObjectMap<>();
        this.classToTag = new ObjectMap<>();
        this.classToSerializer = new ObjectMap<>();
        this.classToDefaultValues = new ObjectMap<>();
        this.equals1 = new Object[]{null};
        this.equals2 = new Object[]{null};
        this.outputType = JsonWriter.OutputType.minimal;
    }

    public Json(JsonWriter.OutputType outputType) {
        this.typeName = Application.s("ఱ");
        this.usePrototypes = true;
        this.enumNames = true;
        this.typeToFields = new ObjectMap<>();
        this.tagToClass = new ObjectMap<>();
        this.classToTag = new ObjectMap<>();
        this.classToSerializer = new ObjectMap<>();
        this.classToDefaultValues = new ObjectMap<>();
        this.equals1 = new Object[]{null};
        this.equals2 = new Object[]{null};
        this.outputType = outputType;
    }

    private String convertToString(Enum r22) {
        return this.enumNames ? r22.name() : r22.toString();
    }

    private String convertToString(Object obj) {
        return obj instanceof Enum ? convertToString((Enum) obj) : obj instanceof Class ? ((Class) obj).getName() : String.valueOf(obj);
    }

    @Null
    private Object[] getDefaultValues(Class cls) {
        String s4 = Application.s("ల");
        String s5 = Application.s("ళ");
        if (!this.usePrototypes) {
            return null;
        }
        if (this.classToDefaultValues.containsKey(cls)) {
            return this.classToDefaultValues.get(cls);
        }
        try {
            Object newInstance = newInstance(cls);
            OrderedMap<String, FieldMetadata> fields = getFields(cls);
            Object[] objArr = new Object[fields.size];
            this.classToDefaultValues.put(cls, objArr);
            Array<String> orderedKeys = fields.orderedKeys();
            int i4 = orderedKeys.size;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                FieldMetadata fieldMetadata = fields.get(orderedKeys.get(i6));
                if (!this.ignoreDeprecated || !fieldMetadata.deprecated) {
                    Field field = fieldMetadata.field;
                    int i7 = i5 + 1;
                    try {
                        objArr[i5] = field.get(newInstance);
                        i5 = i7;
                    } catch (SerializationException e4) {
                        e4.addTrace(field + s5 + cls.getName() + s4);
                        throw e4;
                    } catch (ReflectionException e5) {
                        throw new SerializationException(Application.s("ఴ") + field.getName() + s5 + cls.getName() + s4, e5);
                    } catch (RuntimeException e6) {
                        SerializationException serializationException = new SerializationException(e6);
                        serializationException.addTrace(field + s5 + cls.getName() + s4);
                        throw serializationException;
                    }
                }
            }
            return objArr;
        } catch (Exception unused) {
            this.classToDefaultValues.put(cls, null);
            return null;
        }
    }

    private OrderedMap<String, FieldMetadata> getFields(Class cls) {
        OrderedMap<String, FieldMetadata> orderedMap = this.typeToFields.get(cls);
        if (orderedMap != null) {
            return orderedMap;
        }
        Array array = new Array();
        for (Class cls2 = cls; cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            array.add(cls2);
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = array.size - 1; i4 >= 0; i4--) {
            java.util.Collections.addAll(arrayList, ClassReflection.getDeclaredFields((Class) array.get(i4)));
        }
        OrderedMap<String, FieldMetadata> orderedMap2 = new OrderedMap<>(arrayList.size());
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            Field field = (Field) arrayList.get(i5);
            if (!field.isTransient() && !field.isStatic() && !field.isSynthetic()) {
                if (!field.isAccessible()) {
                    try {
                        field.setAccessible(true);
                    } catch (RuntimeException unused) {
                    }
                }
                orderedMap2.put(field.getName(), new FieldMetadata(field));
            }
        }
        sortFields(cls, orderedMap2.keys);
        this.typeToFields.put(cls, orderedMap2);
        return orderedMap2;
    }

    public void addClassTag(String str, Class cls) {
        this.tagToClass.put(str, cls);
        this.classToTag.put(cls, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void copyFields(Object obj, Object obj2) {
        OrderedMap<String, FieldMetadata> fields = getFields(obj2.getClass());
        ObjectMap.Entries<String, FieldMetadata> it = getFields(obj.getClass()).iterator();
        while (it.hasNext()) {
            ObjectMap.Entry next = it.next();
            FieldMetadata fieldMetadata = fields.get(next.key);
            Field field = ((FieldMetadata) next.value).field;
            if (fieldMetadata == null) {
                throw new SerializationException(Application.s("శ") + ((String) next.key));
            }
            try {
                fieldMetadata.field.set(obj2, field.get(obj));
            } catch (ReflectionException e4) {
                throw new SerializationException(Application.s("వ") + field.getName(), e4);
            }
        }
    }

    @Null
    public <T> T fromJson(Class<T> cls, FileHandle fileHandle) {
        try {
            return (T) readValue(cls, (Class) null, new JsonReader().parse(fileHandle));
        } catch (Exception e4) {
            throw new SerializationException(Application.s("ష") + fileHandle, e4);
        }
    }

    @Null
    public <T> T fromJson(Class<T> cls, InputStream inputStream) {
        return (T) readValue(cls, (Class) null, new JsonReader().parse(inputStream));
    }

    @Null
    public <T> T fromJson(Class<T> cls, Reader reader) {
        return (T) readValue(cls, (Class) null, new JsonReader().parse(reader));
    }

    @Null
    public <T> T fromJson(Class<T> cls, Class cls2, FileHandle fileHandle) {
        try {
            return (T) readValue(cls, cls2, new JsonReader().parse(fileHandle));
        } catch (Exception e4) {
            throw new SerializationException(Application.s("ష") + fileHandle, e4);
        }
    }

    @Null
    public <T> T fromJson(Class<T> cls, Class cls2, InputStream inputStream) {
        return (T) readValue(cls, cls2, new JsonReader().parse(inputStream));
    }

    @Null
    public <T> T fromJson(Class<T> cls, Class cls2, Reader reader) {
        return (T) readValue(cls, cls2, new JsonReader().parse(reader));
    }

    @Null
    public <T> T fromJson(Class<T> cls, Class cls2, String str) {
        return (T) readValue(cls, cls2, new JsonReader().parse(str));
    }

    @Null
    public <T> T fromJson(Class<T> cls, Class cls2, char[] cArr, int i4, int i5) {
        return (T) readValue(cls, cls2, new JsonReader().parse(cArr, i4, i5));
    }

    @Null
    public <T> T fromJson(Class<T> cls, String str) {
        return (T) readValue(cls, (Class) null, new JsonReader().parse(str));
    }

    @Null
    public <T> T fromJson(Class<T> cls, char[] cArr, int i4, int i5) {
        return (T) readValue(cls, (Class) null, new JsonReader().parse(cArr, i4, i5));
    }

    @Null
    public Class getClass(String str) {
        return this.tagToClass.get(str);
    }

    public boolean getIgnoreUnknownFields() {
        return this.ignoreUnknownFields;
    }

    public <T> Serializer<T> getSerializer(Class<T> cls) {
        return this.classToSerializer.get(cls);
    }

    @Null
    public String getTag(Class cls) {
        return this.classToTag.get(cls);
    }

    public JsonWriter getWriter() {
        return this.writer;
    }

    protected boolean ignoreUnknownField(Class cls, String str) {
        return false;
    }

    protected Object newInstance(Class cls) {
        try {
            return ClassReflection.newInstance(cls);
        } catch (Exception e4) {
            e = e4;
            try {
                Constructor declaredConstructor = ClassReflection.getDeclaredConstructor(cls, new Class[0]);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(new Object[0]);
            } catch (ReflectionException unused) {
                if (ClassReflection.isAssignableFrom(Enum.class, cls)) {
                    if (cls.getEnumConstants() == null) {
                        cls = cls.getSuperclass();
                    }
                    return cls.getEnumConstants()[0];
                }
                if (cls.isArray()) {
                    throw new SerializationException(Application.s("\u0c3a") + cls.getName(), e);
                }
                if (!ClassReflection.isMemberClass(cls) || ClassReflection.isStaticClass(cls)) {
                    throw new SerializationException(Application.s("హ") + cls.getName(), e);
                }
                throw new SerializationException(Application.s("స") + cls.getName(), e);
            } catch (SecurityException unused2) {
                throw new SerializationException(Application.s("\u0c3b") + cls.getName(), e);
            } catch (Exception e5) {
                e = e5;
                throw new SerializationException(Application.s("\u0c3b") + cls.getName(), e);
            }
        }
    }

    public String prettyPrint(@Null Object obj) {
        return prettyPrint(obj, 0);
    }

    public String prettyPrint(@Null Object obj, int i4) {
        return prettyPrint(toJson(obj), i4);
    }

    public String prettyPrint(@Null Object obj, JsonValue.PrettyPrintSettings prettyPrintSettings) {
        return prettyPrint(toJson(obj), prettyPrintSettings);
    }

    public String prettyPrint(String str) {
        return prettyPrint(str, 0);
    }

    public String prettyPrint(String str, int i4) {
        return new JsonReader().parse(str).prettyPrint(this.outputType, i4);
    }

    public String prettyPrint(String str, JsonValue.PrettyPrintSettings prettyPrintSettings) {
        return new JsonReader().parse(str).prettyPrint(prettyPrintSettings);
    }

    public void readField(@Null Object obj, Field field, String str, @Null Class cls, JsonValue jsonValue) {
        String s4 = Application.s("ల");
        String s5 = Application.s("ళ");
        JsonValue jsonValue2 = jsonValue.get(str);
        if (jsonValue2 == null) {
            return;
        }
        try {
            field.set(obj, readValue(field.getType(), cls, jsonValue2));
        } catch (SerializationException e4) {
            e4.addTrace(field.getName() + s5 + field.getDeclaringClass().getName() + s4);
            throw e4;
        } catch (ReflectionException e5) {
            throw new SerializationException(Application.s("ఴ") + field.getName() + s5 + field.getDeclaringClass().getName() + s4, e5);
        } catch (RuntimeException e6) {
            SerializationException serializationException = new SerializationException(e6);
            serializationException.addTrace(jsonValue2.trace());
            serializationException.addTrace(field.getName() + s5 + field.getDeclaringClass().getName() + s4);
            throw serializationException;
        }
    }

    public void readField(Object obj, String str, JsonValue jsonValue) {
        readField(obj, str, str, (Class) null, jsonValue);
    }

    public void readField(Object obj, String str, @Null Class cls, JsonValue jsonValue) {
        readField(obj, str, str, cls, jsonValue);
    }

    public void readField(Object obj, String str, String str2, JsonValue jsonValue) {
        readField(obj, str, str2, (Class) null, jsonValue);
    }

    public void readField(Object obj, String str, String str2, @Null Class cls, JsonValue jsonValue) {
        Class<?> cls2 = obj.getClass();
        FieldMetadata fieldMetadata = getFields(cls2).get(str);
        if (fieldMetadata != null) {
            Field field = fieldMetadata.field;
            if (cls == null) {
                cls = fieldMetadata.elementType;
            }
            readField(obj, field, str2, cls, jsonValue);
            return;
        }
        throw new SerializationException(Application.s("఼") + str + Application.s("ళ") + cls2.getName() + Application.s("ల"));
    }

    public void readFields(Object obj, JsonValue jsonValue) {
        Class<?> cls = obj.getClass();
        OrderedMap<String, FieldMetadata> fields = getFields(cls);
        for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
            FieldMetadata fieldMetadata = fields.get(jsonValue2.name().replace(Application.s("ఽ"), Application.s("ా")));
            String s4 = Application.s("ల");
            String s5 = Application.s("ళ");
            if (fieldMetadata == null) {
                if (!jsonValue2.name.equals(this.typeName) && !this.ignoreUnknownFields && !ignoreUnknownField(cls, jsonValue2.name)) {
                    SerializationException serializationException = new SerializationException(Application.s("఼") + jsonValue2.name + s5 + cls.getName() + s4);
                    serializationException.addTrace(jsonValue2.trace());
                    throw serializationException;
                }
            } else if (!this.ignoreDeprecated || this.readDeprecated || !fieldMetadata.deprecated) {
                Field field = fieldMetadata.field;
                try {
                    field.set(obj, readValue(field.getType(), fieldMetadata.elementType, jsonValue2));
                } catch (SerializationException e4) {
                    e4.addTrace(field.getName() + s5 + cls.getName() + s4);
                    throw e4;
                } catch (ReflectionException e5) {
                    throw new SerializationException(Application.s("ఴ") + field.getName() + s5 + cls.getName() + s4, e5);
                } catch (RuntimeException e6) {
                    SerializationException serializationException2 = new SerializationException(e6);
                    serializationException2.addTrace(jsonValue2.trace());
                    serializationException2.addTrace(field.getName() + s5 + cls.getName() + s4);
                    throw serializationException2;
                }
            }
        }
    }

    @Null
    public <T> T readValue(@Null Class<T> cls, JsonValue jsonValue) {
        return (T) readValue(cls, (Class) null, jsonValue);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x038e, code lost:
    
        if (r2 == r6) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0338, code lost:
    
        if (r2 != r4) goto L220;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x046b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0386  */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Enum, T] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v30, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v31, types: [T, com.badlogic.gdx.utils.ArrayMap] */
    /* JADX WARN: Type inference failed for: r4v32, types: [T, com.badlogic.gdx.utils.IntSet] */
    /* JADX WARN: Type inference failed for: r4v33, types: [com.badlogic.gdx.utils.LongMap, T] */
    /* JADX WARN: Type inference failed for: r4v34, types: [T, com.badlogic.gdx.utils.IntMap] */
    /* JADX WARN: Type inference failed for: r4v35, types: [T, com.badlogic.gdx.utils.ObjectSet] */
    /* JADX WARN: Type inference failed for: r4v36, types: [T, com.badlogic.gdx.utils.ObjectFloatMap] */
    /* JADX WARN: Type inference failed for: r4v37, types: [T, com.badlogic.gdx.utils.ObjectIntMap] */
    /* JADX WARN: Type inference failed for: r4v38, types: [T, com.badlogic.gdx.utils.ObjectMap] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, java.lang.String] */
    @com.badlogic.gdx.utils.Null
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T readValue(@com.badlogic.gdx.utils.Null java.lang.Class<T> r21, @com.badlogic.gdx.utils.Null java.lang.Class r22, com.badlogic.gdx.utils.JsonValue r23) {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.Json.readValue(java.lang.Class, java.lang.Class, com.badlogic.gdx.utils.JsonValue):java.lang.Object");
    }

    @Null
    public <T> T readValue(@Null Class<T> cls, @Null Class cls2, T t4, JsonValue jsonValue) {
        return jsonValue == null ? t4 : (T) readValue(cls, cls2, jsonValue);
    }

    @Null
    public <T> T readValue(String str, @Null Class<T> cls, JsonValue jsonValue) {
        return (T) readValue(cls, (Class) null, jsonValue.get(str));
    }

    @Null
    public <T> T readValue(String str, @Null Class<T> cls, @Null Class cls2, JsonValue jsonValue) {
        return (T) readValue(cls, cls2, jsonValue.get(str));
    }

    @Null
    public <T> T readValue(String str, @Null Class<T> cls, @Null Class cls2, T t4, JsonValue jsonValue) {
        return (T) readValue((Class<Class>) cls, cls2, (Class) t4, jsonValue.get(str));
    }

    @Null
    public <T> T readValue(String str, @Null Class<T> cls, T t4, JsonValue jsonValue) {
        JsonValue jsonValue2 = jsonValue.get(str);
        return jsonValue2 == null ? t4 : (T) readValue(cls, (Class) null, jsonValue2);
    }

    public void setDefaultSerializer(@Null Serializer serializer) {
        this.defaultSerializer = serializer;
    }

    public void setDeprecated(Class cls, String str, boolean z4) {
        FieldMetadata fieldMetadata = getFields(cls).get(str);
        if (fieldMetadata != null) {
            fieldMetadata.deprecated = z4;
            return;
        }
        throw new SerializationException(Application.s("఼") + str + Application.s("ళ") + cls.getName() + Application.s("ల"));
    }

    public void setElementType(Class cls, String str, Class cls2) {
        FieldMetadata fieldMetadata = getFields(cls).get(str);
        if (fieldMetadata != null) {
            fieldMetadata.elementType = cls2;
            return;
        }
        throw new SerializationException(Application.s("఼") + str + Application.s("ళ") + cls.getName() + Application.s("ల"));
    }

    public void setEnumNames(boolean z4) {
        this.enumNames = z4;
    }

    public void setIgnoreDeprecated(boolean z4) {
        this.ignoreDeprecated = z4;
    }

    public void setIgnoreUnknownFields(boolean z4) {
        this.ignoreUnknownFields = z4;
    }

    public void setOutputType(JsonWriter.OutputType outputType) {
        this.outputType = outputType;
    }

    public void setQuoteLongValues(boolean z4) {
        this.quoteLongValues = z4;
    }

    public void setReadDeprecated(boolean z4) {
        this.readDeprecated = z4;
    }

    public <T> void setSerializer(Class<T> cls, Serializer<T> serializer) {
        this.classToSerializer.put(cls, serializer);
    }

    public void setSortFields(boolean z4) {
        this.sortFields = z4;
    }

    public void setTypeName(@Null String str) {
        this.typeName = str;
    }

    public void setUsePrototypes(boolean z4) {
        this.usePrototypes = z4;
    }

    public void setWriter(Writer writer) {
        if (!(writer instanceof JsonWriter)) {
            writer = new JsonWriter(writer);
        }
        JsonWriter jsonWriter = (JsonWriter) writer;
        this.writer = jsonWriter;
        jsonWriter.setOutputType(this.outputType);
        this.writer.setQuoteLongValues(this.quoteLongValues);
    }

    protected void sortFields(Class cls, Array<String> array) {
        if (this.sortFields) {
            array.sort();
        }
    }

    public String toJson(@Null Object obj) {
        return toJson(obj, obj == null ? null : obj.getClass(), (Class) null);
    }

    public String toJson(@Null Object obj, @Null Class cls) {
        return toJson(obj, cls, (Class) null);
    }

    public String toJson(@Null Object obj, @Null Class cls, @Null Class cls2) {
        StringWriter stringWriter = new StringWriter();
        toJson(obj, cls, cls2, stringWriter);
        return stringWriter.toString();
    }

    public void toJson(@Null Object obj, FileHandle fileHandle) {
        toJson(obj, obj == null ? null : obj.getClass(), (Class) null, fileHandle);
    }

    public void toJson(@Null Object obj, Writer writer) {
        toJson(obj, obj == null ? null : obj.getClass(), (Class) null, writer);
    }

    public void toJson(@Null Object obj, @Null Class cls, FileHandle fileHandle) {
        toJson(obj, cls, (Class) null, fileHandle);
    }

    public void toJson(@Null Object obj, @Null Class cls, Writer writer) {
        toJson(obj, cls, (Class) null, writer);
    }

    public void toJson(@Null Object obj, @Null Class cls, @Null Class cls2, FileHandle fileHandle) {
        Writer writer = null;
        try {
            try {
                writer = fileHandle.writer(false, Application.s("ౄ"));
                toJson(obj, cls, cls2, writer);
            } catch (Exception e4) {
                throw new SerializationException(Application.s("\u0c45") + fileHandle, e4);
            }
        } finally {
            StreamUtils.closeQuietly(writer);
        }
    }

    public void toJson(@Null Object obj, @Null Class cls, @Null Class cls2, Writer writer) {
        setWriter(writer);
        try {
            writeValue(obj, cls, cls2);
        } finally {
            StreamUtils.closeQuietly(this.writer);
            this.writer = null;
        }
    }

    public void writeArrayEnd() {
        try {
            this.writer.pop();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeArrayStart() {
        try {
            this.writer.array();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeArrayStart(String str) {
        try {
            this.writer.name(str);
            this.writer.array();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeField(Object obj, String str) {
        writeField(obj, str, str, null);
    }

    public void writeField(Object obj, String str, @Null Class cls) {
        writeField(obj, str, str, cls);
    }

    public void writeField(Object obj, String str, String str2) {
        writeField(obj, str, str2, null);
    }

    public void writeField(Object obj, String str, String str2, @Null Class cls) {
        Class<?> cls2 = obj.getClass();
        FieldMetadata fieldMetadata = getFields(cls2).get(str);
        String s4 = Application.s("ల");
        String s5 = Application.s("ళ");
        if (fieldMetadata == null) {
            throw new SerializationException(Application.s("఼") + str + s5 + cls2.getName() + s4);
        }
        Field field = fieldMetadata.field;
        if (cls == null) {
            cls = fieldMetadata.elementType;
        }
        try {
            this.writer.name(str2);
            writeValue(field.get(obj), field.getType(), cls);
        } catch (SerializationException e4) {
            e4.addTrace(field + s5 + cls2.getName() + s4);
            throw e4;
        } catch (ReflectionException e5) {
            throw new SerializationException(Application.s("ఴ") + field.getName() + s5 + cls2.getName() + s4, e5);
        } catch (Exception e6) {
            SerializationException serializationException = new SerializationException(e6);
            serializationException.addTrace(field + s5 + cls2.getName() + s4);
            throw serializationException;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if (java.util.Arrays.deepEquals(r0, r5) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeFields(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.Json.writeFields(java.lang.Object):void");
    }

    public void writeObjectEnd() {
        try {
            this.writer.pop();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeObjectStart() {
        try {
            this.writer.object();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeObjectStart(Class cls, @Null Class cls2) {
        try {
            this.writer.object();
            if (cls2 == null || cls2 != cls) {
                writeType(cls);
            }
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeObjectStart(String str) {
        try {
            this.writer.name(str);
            writeObjectStart();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeObjectStart(String str, Class cls, @Null Class cls2) {
        try {
            this.writer.name(str);
            writeObjectStart(cls, cls2);
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeType(Class cls) {
        if (this.typeName == null) {
            return;
        }
        String tag = getTag(cls);
        if (tag == null) {
            tag = cls.getName();
        }
        try {
            this.writer.set(this.typeName, tag);
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeValue(@Null Object obj) {
        if (obj == null) {
            writeValue(obj, (Class) null, (Class) null);
        } else {
            writeValue(obj, obj.getClass(), (Class) null);
        }
    }

    public void writeValue(@Null Object obj, @Null Class cls) {
        writeValue(obj, cls, (Class) null);
    }

    public void writeValue(@Null Object obj, @Null Class cls, @Null Class cls2) {
        Class cls3 = cls;
        try {
            if (obj == null) {
                this.writer.value(null);
                return;
            }
            if ((cls3 != null && cls.isPrimitive()) || cls3 == String.class || cls3 == Integer.class || cls3 == Boolean.class || cls3 == Float.class || cls3 == Long.class || cls3 == Double.class || cls3 == Short.class || cls3 == Byte.class || cls3 == Character.class) {
                this.writer.value(obj);
                return;
            }
            Class<?> cls4 = obj.getClass();
            boolean isPrimitive = cls4.isPrimitive();
            String s4 = Application.s("ూ");
            if (isPrimitive || cls4 == String.class || cls4 == Integer.class || cls4 == Boolean.class || cls4 == Float.class || cls4 == Long.class || cls4 == Double.class || cls4 == Short.class || cls4 == Byte.class || cls4 == Character.class) {
                writeObjectStart(cls4, null);
                writeValue(s4, obj);
                writeObjectEnd();
                return;
            }
            if (obj instanceof Serializable) {
                writeObjectStart(cls4, cls3);
                ((Serializable) obj).write(this);
                writeObjectEnd();
                return;
            }
            Serializer serializer = this.classToSerializer.get(cls4);
            if (serializer != null) {
                serializer.write(this, obj, cls3);
                return;
            }
            boolean z4 = obj instanceof Array;
            String s5 = Application.s("ె");
            int i4 = 0;
            if (z4) {
                if (cls3 != null && cls4 != cls3 && cls4 != Array.class) {
                    throw new SerializationException(Application.s("ే") + cls3 + s5 + cls4);
                }
                writeArrayStart();
                Array array = (Array) obj;
                int i5 = array.size;
                while (i4 < i5) {
                    writeValue(array.get(i4), cls2, (Class) null);
                    i4++;
                }
                writeArrayEnd();
                return;
            }
            if (obj instanceof Queue) {
                if (cls3 != null && cls4 != cls3 && cls4 != Queue.class) {
                    throw new SerializationException(Application.s("ై") + cls3 + s5 + cls4);
                }
                writeArrayStart();
                Queue queue = (Queue) obj;
                int i6 = queue.size;
                while (i4 < i6) {
                    writeValue(queue.get(i4), cls2, (Class) null);
                    i4++;
                }
                writeArrayEnd();
                return;
            }
            if (obj instanceof Collection) {
                if (this.typeName == null || cls4 == ArrayList.class || (cls3 != null && cls3 == cls4)) {
                    writeArrayStart();
                    Iterator it = ((Collection) obj).iterator();
                    while (it.hasNext()) {
                        writeValue(it.next(), cls2, (Class) null);
                    }
                    writeArrayEnd();
                    return;
                }
                writeObjectStart(cls4, cls3);
                writeArrayStart(Application.s("ి"));
                Iterator it2 = ((Collection) obj).iterator();
                while (it2.hasNext()) {
                    writeValue(it2.next(), cls2, (Class) null);
                }
                writeArrayEnd();
                writeObjectEnd();
                return;
            }
            if (cls4.isArray()) {
                Class componentType = cls2 == null ? cls4.getComponentType() : cls2;
                int length = ArrayReflection.getLength(obj);
                writeArrayStart();
                while (i4 < length) {
                    writeValue(ArrayReflection.get(obj, i4), componentType, (Class) null);
                    i4++;
                }
                writeArrayEnd();
                return;
            }
            if (obj instanceof ObjectMap) {
                if (cls3 == null) {
                    cls3 = ObjectMap.class;
                }
                writeObjectStart(cls4, cls3);
                ObjectMap.Entries it3 = ((ObjectMap) obj).entries().iterator();
                while (it3.hasNext()) {
                    ObjectMap.Entry next = it3.next();
                    this.writer.name(convertToString(next.key));
                    writeValue(next.value, cls2, (Class) null);
                }
                writeObjectEnd();
                return;
            }
            if (obj instanceof ObjectIntMap) {
                if (cls3 == null) {
                    cls3 = ObjectIntMap.class;
                }
                writeObjectStart(cls4, cls3);
                ObjectIntMap.Entries it4 = ((ObjectIntMap) obj).entries().iterator();
                while (it4.hasNext()) {
                    ObjectIntMap.Entry next2 = it4.next();
                    this.writer.name(convertToString(next2.key));
                    writeValue(Integer.valueOf(next2.value), Integer.class);
                }
                writeObjectEnd();
                return;
            }
            if (obj instanceof ObjectFloatMap) {
                if (cls3 == null) {
                    cls3 = ObjectFloatMap.class;
                }
                writeObjectStart(cls4, cls3);
                ObjectFloatMap.Entries it5 = ((ObjectFloatMap) obj).entries().iterator();
                while (it5.hasNext()) {
                    ObjectFloatMap.Entry next3 = it5.next();
                    this.writer.name(convertToString(next3.key));
                    writeValue(Float.valueOf(next3.value), Float.class);
                }
                writeObjectEnd();
                return;
            }
            boolean z5 = obj instanceof ObjectSet;
            String s6 = Application.s("ు");
            if (z5) {
                if (cls3 == null) {
                    cls3 = ObjectSet.class;
                }
                writeObjectStart(cls4, cls3);
                this.writer.name(s6);
                writeArrayStart();
                ObjectSet.ObjectSetIterator it6 = ((ObjectSet) obj).iterator();
                while (it6.hasNext()) {
                    writeValue(it6.next(), cls2, (Class) null);
                }
                writeArrayEnd();
                writeObjectEnd();
                return;
            }
            if (obj instanceof IntMap) {
                if (cls3 == null) {
                    cls3 = IntMap.class;
                }
                writeObjectStart(cls4, cls3);
                Iterator it7 = ((IntMap) obj).entries().iterator();
                while (it7.hasNext()) {
                    IntMap.Entry entry = (IntMap.Entry) it7.next();
                    this.writer.name(String.valueOf(entry.key));
                    writeValue(entry.value, cls2, (Class) null);
                }
                writeObjectEnd();
                return;
            }
            if (obj instanceof LongMap) {
                if (cls3 == null) {
                    cls3 = LongMap.class;
                }
                writeObjectStart(cls4, cls3);
                Iterator it8 = ((LongMap) obj).entries().iterator();
                while (it8.hasNext()) {
                    LongMap.Entry entry2 = (LongMap.Entry) it8.next();
                    this.writer.name(String.valueOf(entry2.key));
                    writeValue(entry2.value, cls2, (Class) null);
                }
                writeObjectEnd();
                return;
            }
            if (obj instanceof IntSet) {
                if (cls3 == null) {
                    cls3 = IntSet.class;
                }
                writeObjectStart(cls4, cls3);
                this.writer.name(s6);
                writeArrayStart();
                IntSet.IntSetIterator it9 = ((IntSet) obj).iterator();
                while (it9.hasNext) {
                    writeValue(Integer.valueOf(it9.next()), Integer.class, (Class) null);
                }
                writeArrayEnd();
                writeObjectEnd();
                return;
            }
            if (obj instanceof ArrayMap) {
                if (cls3 == null) {
                    cls3 = ArrayMap.class;
                }
                writeObjectStart(cls4, cls3);
                ArrayMap arrayMap = (ArrayMap) obj;
                int i7 = arrayMap.size;
                while (i4 < i7) {
                    this.writer.name(convertToString(arrayMap.keys[i4]));
                    writeValue(arrayMap.values[i4], cls2, (Class) null);
                    i4++;
                }
                writeObjectEnd();
                return;
            }
            if (obj instanceof Map) {
                if (cls3 == null) {
                    cls3 = HashMap.class;
                }
                writeObjectStart(cls4, cls3);
                for (Map.Entry entry3 : ((Map) obj).entrySet()) {
                    this.writer.name(convertToString(entry3.getKey()));
                    writeValue(entry3.getValue(), cls2, (Class) null);
                }
                writeObjectEnd();
                return;
            }
            if (!ClassReflection.isAssignableFrom(Enum.class, cls4)) {
                writeObjectStart(cls4, cls3);
                writeFields(obj);
                writeObjectEnd();
                return;
            }
            if (cls4.getEnumConstants() == null) {
                cls4 = cls4.getSuperclass();
            }
            if (this.typeName == null || (cls3 != null && cls3 == cls4)) {
                this.writer.value(convertToString((Enum) obj));
                return;
            }
            writeObjectStart(cls4, null);
            this.writer.name(s4);
            this.writer.value(convertToString((Enum) obj));
            writeObjectEnd();
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeValue(String str, @Null Object obj) {
        try {
            this.writer.name(str);
            if (obj == null) {
                writeValue(obj, (Class) null, (Class) null);
            } else {
                writeValue(obj, obj.getClass(), (Class) null);
            }
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeValue(String str, @Null Object obj, @Null Class cls) {
        try {
            this.writer.name(str);
            writeValue(obj, cls, (Class) null);
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }

    public void writeValue(String str, @Null Object obj, @Null Class cls, @Null Class cls2) {
        try {
            this.writer.name(str);
            writeValue(obj, cls, cls2);
        } catch (IOException e4) {
            throw new SerializationException(e4);
        }
    }
}
