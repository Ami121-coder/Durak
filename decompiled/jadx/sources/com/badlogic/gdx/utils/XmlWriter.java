package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.io.Writer;

/* loaded from: classes.dex */
public class XmlWriter extends Writer {
    private String currentElement;
    public int indent;
    private boolean indentNextClose;
    private final Array<String> stack = new Array<>();
    private final Writer writer;

    public XmlWriter(Writer writer) {
        this.writer = writer;
    }

    private void indent() {
        int i4 = this.indent;
        if (this.currentElement != null) {
            i4++;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            this.writer.write(9);
        }
    }

    private boolean startElementContent() {
        String str = this.currentElement;
        if (str == null) {
            return false;
        }
        this.indent++;
        this.stack.add(str);
        this.currentElement = null;
        this.writer.write(Application.s("ີ"));
        return true;
    }

    public XmlWriter attribute(String str, Object obj) {
        if (this.currentElement == null) {
            throw new IllegalStateException();
        }
        this.writer.write(32);
        this.writer.write(str);
        this.writer.write(Application.s("ຶ"));
        this.writer.write(obj == null ? Application.s("ື") : obj.toString());
        this.writer.write(34);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (this.stack.size != 0) {
            pop();
        }
        this.writer.close();
    }

    public XmlWriter element(String str) {
        if (startElementContent()) {
            this.writer.write(10);
        }
        indent();
        this.writer.write(60);
        this.writer.write(str);
        this.currentElement = str;
        return this;
    }

    public XmlWriter element(String str, Object obj) {
        return element(str).text(obj).pop();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        this.writer.flush();
    }

    public XmlWriter pop() {
        if (this.currentElement != null) {
            this.writer.write(Application.s("ຸ"));
            this.currentElement = null;
        } else {
            this.indent = Math.max(this.indent - 1, 0);
            if (this.indentNextClose) {
                indent();
            }
            this.writer.write(Application.s("ູ"));
            this.writer.write(this.stack.pop());
            this.writer.write(Application.s("຺"));
        }
        this.indentNextClose = true;
        return this;
    }

    public XmlWriter text(Object obj) {
        startElementContent();
        String s4 = obj == null ? Application.s("ື") : obj.toString();
        boolean z4 = s4.length() > 64;
        this.indentNextClose = z4;
        if (z4) {
            this.writer.write(10);
            indent();
        }
        this.writer.write(s4);
        if (this.indentNextClose) {
            this.writer.write(10);
        }
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i4, int i5) {
        startElementContent();
        this.writer.write(cArr, i4, i5);
    }
}
