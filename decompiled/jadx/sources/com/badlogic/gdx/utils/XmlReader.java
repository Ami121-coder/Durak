package com.badlogic.gdx.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes.dex */
public class XmlReader {
    static final int xml_en_elementBody = 15;
    static final int xml_en_main = 1;
    static final int xml_error = 0;
    static final int xml_first_final = 34;
    static final int xml_start = 1;
    private Element current;
    private String entitiesText;
    private Element root;
    private static final byte[] _xml_actions = init__xml_actions_0();
    private static final byte[] _xml_key_offsets = init__xml_key_offsets_0();
    private static final char[] _xml_trans_keys = init__xml_trans_keys_0();
    private static final byte[] _xml_single_lengths = init__xml_single_lengths_0();
    private static final byte[] _xml_range_lengths = init__xml_range_lengths_0();
    private static final short[] _xml_index_offsets = init__xml_index_offsets_0();
    private static final byte[] _xml_indicies = init__xml_indicies_0();
    private static final byte[] _xml_trans_targs = init__xml_trans_targs_0();
    private static final byte[] _xml_trans_actions = init__xml_trans_actions_0();
    private final Array<Element> elements = new Array<>(8);
    private final StringBuilder textBuffer = new StringBuilder(64);

    /* loaded from: classes.dex */
    public static class Element {
        private ObjectMap<String, String> attributes;
        private Array<Element> children;
        private final String name;
        private Element parent;
        private String text;

        public Element(String str, Element element) {
            this.name = str;
            this.parent = element;
        }

        private void getChildrenByNameRecursively(String str, Array<Element> array) {
            if (this.children == null) {
                return;
            }
            int i4 = 0;
            while (true) {
                Array<Element> array2 = this.children;
                if (i4 >= array2.size) {
                    return;
                }
                Element element = array2.get(i4);
                if (element.name.equals(str)) {
                    array.add(element);
                }
                element.getChildrenByNameRecursively(str, array);
                i4++;
            }
        }

        public void addChild(Element element) {
            if (this.children == null) {
                this.children = new Array<>(8);
            }
            this.children.add(element);
        }

        public String get(String str) {
            String str2 = get(str, null);
            if (str2 != null) {
                return str2;
            }
            throw new GdxRuntimeException(Application.s("ປ") + this.name + Application.s("ຜ") + str);
        }

        public String get(String str, String str2) {
            String text;
            String str3;
            ObjectMap<String, String> objectMap = this.attributes;
            if (objectMap != null && (str3 = objectMap.get(str)) != null) {
                return str3;
            }
            Element childByName = getChildByName(str);
            return (childByName == null || (text = childByName.getText()) == null) ? str2 : text;
        }

        public String getAttribute(String str) {
            ObjectMap<String, String> objectMap = this.attributes;
            String s4 = Application.s("ຝ");
            String s5 = Application.s("ປ");
            if (objectMap == null) {
                throw new GdxRuntimeException(s5 + this.name + s4 + str);
            }
            String str2 = objectMap.get(str);
            if (str2 != null) {
                return str2;
            }
            throw new GdxRuntimeException(s5 + this.name + s4 + str);
        }

        public String getAttribute(String str, String str2) {
            String str3;
            ObjectMap<String, String> objectMap = this.attributes;
            return (objectMap == null || (str3 = objectMap.get(str)) == null) ? str2 : str3;
        }

        public ObjectMap<String, String> getAttributes() {
            return this.attributes;
        }

        public boolean getBoolean(String str) {
            String str2 = get(str, null);
            if (str2 != null) {
                return Boolean.parseBoolean(str2);
            }
            throw new GdxRuntimeException(Application.s("ປ") + this.name + Application.s("ຜ") + str);
        }

        public boolean getBoolean(String str, boolean z4) {
            String str2 = get(str, null);
            return str2 == null ? z4 : Boolean.parseBoolean(str2);
        }

        public boolean getBooleanAttribute(String str) {
            return Boolean.parseBoolean(getAttribute(str));
        }

        public boolean getBooleanAttribute(String str, boolean z4) {
            String attribute = getAttribute(str, null);
            return attribute == null ? z4 : Boolean.parseBoolean(attribute);
        }

        public Element getChild(int i4) {
            Array<Element> array = this.children;
            if (array != null) {
                return array.get(i4);
            }
            throw new GdxRuntimeException(Application.s("ພ") + this.name);
        }

        @Null
        public Element getChildByName(String str) {
            if (this.children == null) {
                return null;
            }
            int i4 = 0;
            while (true) {
                Array<Element> array = this.children;
                if (i4 >= array.size) {
                    return null;
                }
                Element element = array.get(i4);
                if (element.name.equals(str)) {
                    return element;
                }
                i4++;
            }
        }

        @Null
        public Element getChildByNameRecursive(String str) {
            if (this.children == null) {
                return null;
            }
            int i4 = 0;
            while (true) {
                Array<Element> array = this.children;
                if (i4 >= array.size) {
                    return null;
                }
                Element element = array.get(i4);
                if (element.name.equals(str)) {
                    return element;
                }
                Element childByNameRecursive = element.getChildByNameRecursive(str);
                if (childByNameRecursive != null) {
                    return childByNameRecursive;
                }
                i4++;
            }
        }

        public int getChildCount() {
            Array<Element> array = this.children;
            if (array == null) {
                return 0;
            }
            return array.size;
        }

        public Array<Element> getChildren() {
            return this.children;
        }

        public Array<Element> getChildrenByName(String str) {
            Array<Element> array = new Array<>();
            if (this.children == null) {
                return array;
            }
            int i4 = 0;
            while (true) {
                Array<Element> array2 = this.children;
                if (i4 >= array2.size) {
                    return array;
                }
                Element element = array2.get(i4);
                if (element.name.equals(str)) {
                    array.add(element);
                }
                i4++;
            }
        }

        public Array<Element> getChildrenByNameRecursively(String str) {
            Array<Element> array = new Array<>();
            getChildrenByNameRecursively(str, array);
            return array;
        }

        public float getFloat(String str) {
            String str2 = get(str, null);
            if (str2 != null) {
                return Float.parseFloat(str2);
            }
            throw new GdxRuntimeException(Application.s("ປ") + this.name + Application.s("ຜ") + str);
        }

        public float getFloat(String str, float f4) {
            String str2 = get(str, null);
            return str2 == null ? f4 : Float.parseFloat(str2);
        }

        public float getFloatAttribute(String str) {
            return Float.parseFloat(getAttribute(str));
        }

        public float getFloatAttribute(String str, float f4) {
            String attribute = getAttribute(str, null);
            return attribute == null ? f4 : Float.parseFloat(attribute);
        }

        public int getInt(String str) {
            String str2 = get(str, null);
            if (str2 != null) {
                return Integer.parseInt(str2);
            }
            throw new GdxRuntimeException(Application.s("ປ") + this.name + Application.s("ຜ") + str);
        }

        public int getInt(String str, int i4) {
            String str2 = get(str, null);
            return str2 == null ? i4 : Integer.parseInt(str2);
        }

        public int getIntAttribute(String str) {
            return Integer.parseInt(getAttribute(str));
        }

        public int getIntAttribute(String str, int i4) {
            String attribute = getAttribute(str, null);
            return attribute == null ? i4 : Integer.parseInt(attribute);
        }

        public String getName() {
            return this.name;
        }

        public Element getParent() {
            return this.parent;
        }

        public String getText() {
            return this.text;
        }

        public boolean hasAttribute(String str) {
            ObjectMap<String, String> objectMap = this.attributes;
            if (objectMap == null) {
                return false;
            }
            return objectMap.containsKey(str);
        }

        public boolean hasChild(String str) {
            return (this.children == null || getChildByName(str) == null) ? false : true;
        }

        public boolean hasChildRecursive(String str) {
            return (this.children == null || getChildByNameRecursive(str) == null) ? false : true;
        }

        public void remove() {
            this.parent.removeChild(this);
        }

        public void removeChild(int i4) {
            Array<Element> array = this.children;
            if (array != null) {
                array.removeIndex(i4);
            }
        }

        public void removeChild(Element element) {
            Array<Element> array = this.children;
            if (array != null) {
                array.removeValue(element, true);
            }
        }

        public void replaceChild(Element element, Element element2) {
            Array<Element> array = this.children;
            if (array == null) {
                throw new GdxRuntimeException(Application.s("ພ") + this.name);
            }
            if (array.replaceFirst(element, true, element2)) {
                return;
            }
            throw new GdxRuntimeException(Application.s("ຟ") + this.name + Application.s("ຠ") + element);
        }

        public void setAttribute(String str, String str2) {
            if (this.attributes == null) {
                this.attributes = new ObjectMap<>(8);
            }
            this.attributes.put(str, str2);
        }

        public void setText(String str) {
            this.text = str;
        }

        public String toString() {
            return toString("");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public String toString(String str) {
            String str2;
            StringBuilder stringBuilder = new StringBuilder(128);
            stringBuilder.append(str);
            stringBuilder.append('<');
            stringBuilder.append(this.name);
            ObjectMap<String, String> objectMap = this.attributes;
            if (objectMap != null) {
                ObjectMap.Entries<String, String> it = objectMap.entries().iterator();
                while (it.hasNext()) {
                    ObjectMap.Entry next = it.next();
                    stringBuilder.append(' ');
                    stringBuilder.append((String) next.key);
                    stringBuilder.append(Application.s("ມ"));
                    stringBuilder.append((String) next.value);
                    stringBuilder.append('\"');
                }
            }
            if (this.children == null && ((str2 = this.text) == null || str2.length() == 0)) {
                stringBuilder.append(Application.s("ຢ"));
            } else {
                stringBuilder.append(Application.s("ຣ"));
                String str3 = str + '\t';
                String str4 = this.text;
                if (str4 != null && str4.length() > 0) {
                    stringBuilder.append(str3);
                    stringBuilder.append(this.text);
                    stringBuilder.append('\n');
                }
                Array<Element> array = this.children;
                if (array != null) {
                    Array.ArrayIterator<Element> it2 = array.iterator();
                    while (it2.hasNext()) {
                        stringBuilder.append(it2.next().toString(str3));
                        stringBuilder.append('\n');
                    }
                }
                stringBuilder.append(str);
                stringBuilder.append(Application.s("\u0ea4"));
                stringBuilder.append(this.name);
                stringBuilder.append('>');
            }
            return stringBuilder.toString();
        }
    }

    private static byte[] init__xml_actions_0() {
        return new byte[]{0, 1, 0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 5, 2, 1, 4, 2, 2, 4, 2, 6, 7, 2, 6, 8, 3, 0, 6, 7};
    }

    private static short[] init__xml_index_offsets_0() {
        return new short[]{0, 0, 4, 9, 14, 20, 26, 30, 35, 37, 39, 44, 48, 52, 54, 56, 60, 62, 67, 72, 78, 84, 88, 93, 95, 97, 102, 106, 110, 112, 116, 118, 120, 122, 124, 127};
    }

    private static byte[] init__xml_indicies_0() {
        return new byte[]{0, 2, 0, 1, 2, 1, 1, 2, 3, 5, 6, 7, 5, 4, 9, 10, 1, 11, 9, 8, 13, 1, 14, 1, 13, 12, 15, 16, 15, 1, 16, 17, 18, 16, 1, 20, 19, 22, 21, 9, 10, 11, 9, 1, 23, 24, 23, 1, 25, 11, 25, 1, 20, 26, 22, 27, 29, 30, 29, 28, 32, 31, 30, 34, 1, 30, 33, 36, 37, 38, 36, 35, 40, 41, 1, 42, 40, 39, 44, 1, 45, 1, 44, 43, 46, 47, 46, 1, 47, 48, 49, 47, 1, 51, 50, 53, 52, 40, 41, 42, 40, 1, 54, 55, 54, 1, 56, 42, 56, 1, 57, 1, 57, 34, 57, 1, 1, 58, 59, 58, 51, 60, 53, 61, 62, 62, 1, 1, 0};
    }

    private static byte[] init__xml_key_offsets_0() {
        return new byte[]{0, 0, 4, 9, 14, 20, 26, 30, 35, 36, 37, 42, 46, 50, 51, 52, 56, 57, 62, 67, 73, 79, 83, 88, 89, 90, 95, 99, 103, 104, 108, 109, 110, 111, 112, 115};
    }

    private static byte[] init__xml_range_lengths_0() {
        return new byte[]{0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 1, 0};
    }

    private static byte[] init__xml_single_lengths_0() {
        return new byte[]{0, 2, 3, 3, 4, 4, 2, 3, 1, 1, 3, 2, 2, 1, 1, 2, 1, 3, 3, 4, 4, 2, 3, 1, 1, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0};
    }

    private static byte[] init__xml_trans_actions_0() {
        return new byte[]{0, 0, 0, 1, 0, 3, 3, 13, 1, 0, 0, 9, 0, 11, 11, 0, 0, 0, 0, 1, 25, 0, 19, 5, 16, 0, 1, 0, 1, 0, 0, 0, 22, 1, 0, 0, 3, 3, 13, 1, 0, 0, 9, 0, 11, 11, 0, 0, 0, 0, 1, 25, 0, 19, 5, 16, 0, 0, 0, 7, 1, 0, 0};
    }

    private static char[] init__xml_trans_keys_0() {
        return new char[]{' ', '<', '\t', '\r', ' ', '/', '>', '\t', '\r', ' ', '/', '>', '\t', '\r', ' ', '/', '=', '>', '\t', '\r', ' ', '/', '=', '>', '\t', '\r', ' ', '=', '\t', '\r', ' ', '\"', '\'', '\t', '\r', '\"', '\"', ' ', '/', '>', '\t', '\r', ' ', '>', '\t', '\r', ' ', '>', '\t', '\r', '\'', '\'', ' ', '<', '\t', '\r', '<', ' ', '/', '>', '\t', '\r', ' ', '/', '>', '\t', '\r', ' ', '/', '=', '>', '\t', '\r', ' ', '/', '=', '>', '\t', '\r', ' ', '=', '\t', '\r', ' ', '\"', '\'', '\t', '\r', '\"', '\"', ' ', '/', '>', '\t', '\r', ' ', '>', '\t', '\r', ' ', '>', '\t', '\r', '<', ' ', '/', '\t', '\r', '>', '>', '\'', '\'', ' ', '\t', '\r', 0};
    }

    private static byte[] init__xml_trans_targs_0() {
        return new byte[]{1, 0, 2, 3, 3, 4, 11, 34, 5, 4, 11, 34, 5, 6, 7, 6, 7, 8, 13, 9, 10, 9, 10, 12, 34, 12, 14, 14, 16, 15, 17, 16, 17, 18, 30, 18, 19, 26, 28, 20, 19, 26, 28, 20, 21, 22, 21, 22, 23, 32, 24, 25, 24, 25, 27, 28, 27, 29, 31, 35, 33, 33, 34};
    }

    protected void attribute(String str, String str2) {
        this.current.setAttribute(str, str2);
    }

    protected void close() {
        this.root = this.elements.pop();
        Array<Element> array = this.elements;
        this.current = array.size > 0 ? array.peek() : null;
    }

    @Null
    protected String entity(String str) {
        if (str.equals(Application.s("ລ"))) {
            return Application.s("\u0ea6");
        }
        if (str.equals(Application.s("ວ"))) {
            return Application.s("ຨ");
        }
        if (str.equals(Application.s("ຩ"))) {
            return Application.s("ສ");
        }
        if (str.equals(Application.s("ຫ"))) {
            return Application.s("ຬ");
        }
        if (str.equals(Application.s("ອ"))) {
            return Application.s("ຮ");
        }
        if (str.startsWith(Application.s("ຯ"))) {
            return Character.toString((char) Integer.parseInt(str.substring(2), 16));
        }
        return null;
    }

    protected void open(String str) {
        Element element = new Element(str, this.current);
        Element element2 = this.current;
        if (element2 != null) {
            element2.addChild(element);
        }
        this.elements.add(element);
        this.current = element;
    }

    public Element parse(FileHandle fileHandle) {
        try {
            return parse(fileHandle.reader(Application.s("ະ")));
        } catch (Exception e4) {
            throw new SerializationException(Application.s("ັ") + fileHandle, e4);
        }
    }

    public Element parse(InputStream inputStream) {
        try {
            try {
                return parse(new InputStreamReader(inputStream, Application.s("ະ")));
            } catch (IOException e4) {
                throw new SerializationException(e4);
            }
        } finally {
            StreamUtils.closeQuietly(inputStream);
        }
    }

    public Element parse(Reader reader) {
        try {
            try {
                char[] cArr = new char[1024];
                int i4 = 0;
                while (true) {
                    int read = reader.read(cArr, i4, cArr.length - i4);
                    if (read == -1) {
                        return parse(cArr, 0, i4);
                    }
                    if (read == 0) {
                        char[] cArr2 = new char[cArr.length * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        cArr = cArr2;
                    } else {
                        i4 += read;
                    }
                }
            } catch (IOException e4) {
                throw new SerializationException(e4);
            }
        } finally {
            StreamUtils.closeQuietly(reader);
        }
    }

    public Element parse(String str) {
        char[] charArray = str.toCharArray();
        return parse(charArray, 0, charArray.length);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0157, code lost:
    
        r5 = r17;
        r7 = 2;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00aa. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    /* JADX WARN: Type inference failed for: r16v3, types: [int] */
    /* JADX WARN: Type inference failed for: r16v5, types: [int] */
    /* JADX WARN: Type inference failed for: r16v6, types: [int] */
    /* JADX WARN: Type inference failed for: r18v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.badlogic.gdx.utils.XmlReader.Element parse(char[] r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.XmlReader.parse(char[], int, int):com.badlogic.gdx.utils.XmlReader$Element");
    }

    protected void text(String str) {
        String text = this.current.getText();
        Element element = this.current;
        if (text != null) {
            str = text + str;
        }
        element.setText(str);
    }
}
