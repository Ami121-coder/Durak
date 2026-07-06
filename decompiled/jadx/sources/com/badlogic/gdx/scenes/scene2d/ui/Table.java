package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Value;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.utils.Pools;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Table extends WidgetGroup {
    private static float[] columnWeightedWidth;
    private static float[] rowWeightedHeight;
    int align;

    @Null
    Drawable background;
    private final Cell cellDefaults;
    private final Array<Cell> cells;
    private boolean clip;
    private final Array<Cell> columnDefaults;
    private float[] columnMinWidth;
    private float[] columnPrefWidth;
    private float[] columnWidth;
    private int columns;
    Debug debug;
    Array<DebugRect> debugRects;
    private float[] expandHeight;
    private float[] expandWidth;
    private boolean implicitEndRow;
    Value padBottom;
    Value padLeft;
    Value padRight;
    Value padTop;
    boolean round;
    private Cell rowDefaults;
    private float[] rowHeight;
    private float[] rowMinHeight;
    private float[] rowPrefHeight;
    private int rows;
    private boolean sizeInvalid;

    @Null
    private Skin skin;
    private float tableMinHeight;
    private float tableMinWidth;
    private float tablePrefHeight;
    private float tablePrefWidth;
    public static Color debugTableColor = new Color(0.0f, 0.0f, 1.0f, 1.0f);
    public static Color debugCellColor = new Color(1.0f, 0.0f, 0.0f, 1.0f);
    public static Color debugActorColor = new Color(0.0f, 1.0f, 0.0f, 1.0f);
    static final Pool<Cell> cellPool = new Pool<Cell>() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Table.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.utils.Pool
        public Cell newObject() {
            return new Cell();
        }
    };
    public static Value backgroundTop = new Value() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Table.2
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(@Null Actor actor) {
            Drawable drawable = ((Table) actor).background;
            if (drawable == null) {
                return 0.0f;
            }
            return drawable.getTopHeight();
        }
    };
    public static Value backgroundLeft = new Value() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Table.3
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(@Null Actor actor) {
            Drawable drawable = ((Table) actor).background;
            if (drawable == null) {
                return 0.0f;
            }
            return drawable.getLeftWidth();
        }
    };
    public static Value backgroundBottom = new Value() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Table.4
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(@Null Actor actor) {
            Drawable drawable = ((Table) actor).background;
            if (drawable == null) {
                return 0.0f;
            }
            return drawable.getBottomHeight();
        }
    };
    public static Value backgroundRight = new Value() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Table.5
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(@Null Actor actor) {
            Drawable drawable = ((Table) actor).background;
            if (drawable == null) {
                return 0.0f;
            }
            return drawable.getRightWidth();
        }
    };

    /* loaded from: classes.dex */
    public enum Debug {
        none,
        all,
        table,
        cell,
        actor
    }

    /* loaded from: classes.dex */
    public static class DebugRect extends Rectangle {
        static Pool<DebugRect> pool = Pools.get(DebugRect.class);
        Color color;
    }

    public Table() {
        this(null);
    }

    public Table(@Null Skin skin) {
        this.cells = new Array<>(4);
        this.columnDefaults = new Array<>(2);
        this.sizeInvalid = true;
        this.padTop = backgroundTop;
        this.padLeft = backgroundLeft;
        this.padBottom = backgroundBottom;
        this.padRight = backgroundRight;
        this.align = 1;
        this.debug = Debug.none;
        this.round = true;
        this.skin = skin;
        this.cellDefaults = obtainCell();
        setTransform(false);
        setTouchable(Touchable.childrenOnly);
    }

    private void addDebugRect(float f4, float f5, float f6, float f7, Color color) {
        DebugRect obtain = DebugRect.pool.obtain();
        obtain.color = color;
        obtain.set(f4, f5, f6, f7);
        this.debugRects.add(obtain);
    }

    private void addDebugRects(float f4, float f5, float f6, float f7) {
        clearDebugRects();
        Debug debug = this.debug;
        if (debug == Debug.table || debug == Debug.all) {
            addDebugRect(0.0f, 0.0f, getWidth(), getHeight(), debugTableColor);
            addDebugRect(f4, getHeight() - f5, f6, -f7, debugTableColor);
        }
        int i4 = this.cells.size;
        float f8 = f4;
        for (int i5 = 0; i5 < i4; i5++) {
            Cell cell = this.cells.get(i5);
            Debug debug2 = this.debug;
            if (debug2 == Debug.actor || debug2 == Debug.all) {
                addDebugRect(cell.actorX, cell.actorY, cell.actorWidth, cell.actorHeight, debugActorColor);
            }
            int i6 = cell.column;
            int intValue = cell.colspan.intValue() + i6;
            float f9 = 0.0f;
            while (i6 < intValue) {
                f9 += this.columnWidth[i6];
                i6++;
            }
            float f10 = cell.computedPadLeft;
            float f11 = f9 - (cell.computedPadRight + f10);
            float f12 = f8 + f10;
            Debug debug3 = this.debug;
            if (debug3 == Debug.cell || debug3 == Debug.all) {
                float f13 = this.rowHeight[cell.row];
                float f14 = cell.computedPadTop;
                float f15 = (f13 - f14) - cell.computedPadBottom;
                addDebugRect(f12, getHeight() - (f14 + f5), f11, -f15, debugCellColor);
            }
            if (cell.endRow) {
                f5 += this.rowHeight[cell.row];
                f8 = f4;
            } else {
                f8 = f12 + f11 + cell.computedPadRight;
            }
        }
    }

    private void clearDebugRects() {
        if (this.debugRects == null) {
            this.debugRects = new Array<>();
        }
        DebugRect.pool.freeAll(this.debugRects);
        this.debugRects.clear();
    }

    private void computeSize() {
        this.sizeInvalid = false;
        Array<Cell> array = this.cells;
        Cell[] cellArr = array.items;
        int i4 = array.size;
        if (i4 > 0 && !cellArr[i4 - 1].endRow) {
            endRow();
            this.implicitEndRow = true;
        }
        int i5 = this.columns;
        int i6 = this.rows;
        float[] ensureSize = ensureSize(this.columnMinWidth, i5);
        this.columnMinWidth = ensureSize;
        float[] ensureSize2 = ensureSize(this.rowMinHeight, i6);
        this.rowMinHeight = ensureSize2;
        float[] ensureSize3 = ensureSize(this.columnPrefWidth, i5);
        this.columnPrefWidth = ensureSize3;
        float[] ensureSize4 = ensureSize(this.rowPrefHeight, i6);
        this.rowPrefHeight = ensureSize4;
        this.columnWidth = ensureSize(this.columnWidth, i5);
        this.rowHeight = ensureSize(this.rowHeight, i6);
        float[] ensureSize5 = ensureSize(this.expandWidth, i5);
        this.expandWidth = ensureSize5;
        float[] ensureSize6 = ensureSize(this.expandHeight, i6);
        this.expandHeight = ensureSize6;
        int i7 = 0;
        float f4 = 0.0f;
        while (i7 < i4) {
            Cell cell = cellArr[i7];
            int i8 = cell.column;
            int i9 = cell.row;
            int i10 = i4;
            int intValue = cell.colspan.intValue();
            int i11 = i7;
            Actor actor = cell.actor;
            float[] fArr = ensureSize2;
            if (cell.expandY.intValue() != 0 && ensureSize6[i9] == 0.0f) {
                ensureSize6[i9] = cell.expandY.intValue();
            }
            if (intValue == 1 && cell.expandX.intValue() != 0 && ensureSize5[i8] == 0.0f) {
                ensureSize5[i8] = cell.expandX.intValue();
            }
            float[] fArr2 = ensureSize6;
            cell.computedPadLeft = cell.padLeft.get(actor) + (i8 == 0 ? 0.0f : Math.max(0.0f, cell.spaceLeft.get(actor) - f4));
            float f5 = cell.padTop.get(actor);
            cell.computedPadTop = f5;
            int i12 = cell.cellAboveIndex;
            if (i12 != -1) {
                cell.computedPadTop = f5 + Math.max(0.0f, cell.spaceTop.get(actor) - cellArr[i12].spaceBottom.get(actor));
            }
            float f6 = cell.spaceRight.get(actor);
            cell.computedPadRight = cell.padRight.get(actor) + (i8 + intValue == i5 ? 0.0f : f6);
            cell.computedPadBottom = cell.padBottom.get(actor) + (i9 == i6 + (-1) ? 0.0f : cell.spaceBottom.get(actor));
            float f7 = cell.prefWidth.get(actor);
            float f8 = cell.prefHeight.get(actor);
            float f9 = cell.minWidth.get(actor);
            int i13 = i6;
            float f10 = cell.minHeight.get(actor);
            int i14 = i5;
            float f11 = cell.maxWidth.get(actor);
            float[] fArr3 = ensureSize5;
            float f12 = cell.maxHeight.get(actor);
            if (f7 < f9) {
                f7 = f9;
            }
            if (f8 < f10) {
                f8 = f10;
            }
            if (f11 <= 0.0f || f7 <= f11) {
                f11 = f7;
            }
            if (f12 <= 0.0f || f8 <= f12) {
                f12 = f8;
            }
            if (this.round) {
                float ceil = (float) Math.ceil(f9);
                f10 = (float) Math.ceil(f10);
                f11 = (float) Math.ceil(f11);
                f12 = (float) Math.ceil(f12);
                f9 = ceil;
            }
            if (intValue == 1) {
                float f13 = cell.computedPadLeft + cell.computedPadRight;
                ensureSize3[i8] = Math.max(ensureSize3[i8], f11 + f13);
                ensureSize[i8] = Math.max(ensureSize[i8], f9 + f13);
            }
            float f14 = cell.computedPadTop + cell.computedPadBottom;
            ensureSize4[i9] = Math.max(ensureSize4[i9], f12 + f14);
            fArr[i9] = Math.max(fArr[i9], f10 + f14);
            i7 = i11 + 1;
            i4 = i10;
            ensureSize2 = fArr;
            ensureSize6 = fArr2;
            f4 = f6;
            i6 = i13;
            i5 = i14;
            ensureSize5 = fArr3;
        }
        int i15 = i5;
        int i16 = i6;
        float[] fArr4 = ensureSize2;
        float[] fArr5 = ensureSize5;
        int i17 = i4;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        for (int i18 = 0; i18 < i17; i18++) {
            Cell cell2 = cellArr[i18];
            int i19 = cell2.column;
            int intValue2 = cell2.expandX.intValue();
            if (intValue2 != 0) {
                int intValue3 = cell2.colspan.intValue() + i19;
                int i20 = i19;
                while (true) {
                    if (i20 >= intValue3) {
                        int i21 = i19;
                        while (i21 < intValue3) {
                            fArr5[i21] = intValue2;
                            i21++;
                            intValue3 = intValue3;
                        }
                    } else if (fArr5[i20] != 0.0f) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            Boolean bool = cell2.uniformX;
            Boolean bool2 = Boolean.TRUE;
            if (bool == bool2 && cell2.colspan.intValue() == 1) {
                float f19 = cell2.computedPadLeft + cell2.computedPadRight;
                f17 = Math.max(f17, ensureSize[i19] - f19);
                f15 = Math.max(f15, ensureSize3[i19] - f19);
            }
            if (cell2.uniformY == bool2) {
                float f20 = cell2.computedPadTop + cell2.computedPadBottom;
                f18 = Math.max(f18, fArr4[cell2.row] - f20);
                f16 = Math.max(f16, ensureSize4[cell2.row] - f20);
            }
        }
        if (f15 > 0.0f || f16 > 0.0f) {
            for (int i22 = 0; i22 < i17; i22++) {
                Cell cell3 = cellArr[i22];
                if (f15 > 0.0f && cell3.uniformX == Boolean.TRUE && cell3.colspan.intValue() == 1) {
                    float f21 = cell3.computedPadLeft + cell3.computedPadRight;
                    int i23 = cell3.column;
                    ensureSize[i23] = f17 + f21;
                    ensureSize3[i23] = f21 + f15;
                }
                if (f16 > 0.0f && cell3.uniformY == Boolean.TRUE) {
                    float f22 = cell3.computedPadTop + cell3.computedPadBottom;
                    int i24 = cell3.row;
                    fArr4[i24] = f18 + f22;
                    ensureSize4[i24] = f22 + f16;
                }
            }
        }
        for (int i25 = 0; i25 < i17; i25++) {
            Cell cell4 = cellArr[i25];
            int intValue4 = cell4.colspan.intValue();
            if (intValue4 != 1) {
                int i26 = cell4.column;
                Actor actor2 = cell4.actor;
                float f23 = cell4.minWidth.get(actor2);
                float f24 = cell4.prefWidth.get(actor2);
                float f25 = cell4.maxWidth.get(actor2);
                if (f24 < f23) {
                    f24 = f23;
                }
                if (f25 <= 0.0f || f24 <= f25) {
                    f25 = f24;
                }
                if (this.round) {
                    f23 = (float) Math.ceil(f23);
                    f25 = (float) Math.ceil(f25);
                }
                float f26 = -(cell4.computedPadLeft + cell4.computedPadRight);
                int i27 = i26 + intValue4;
                float f27 = f26;
                float f28 = 0.0f;
                for (int i28 = i26; i28 < i27; i28++) {
                    f26 += ensureSize[i28];
                    f27 += ensureSize3[i28];
                    f28 += fArr5[i28];
                }
                float max = Math.max(0.0f, f23 - f26);
                float max2 = Math.max(0.0f, f25 - f27);
                while (i26 < i27) {
                    float f29 = f28 == 0.0f ? 1.0f / intValue4 : fArr5[i26] / f28;
                    ensureSize[i26] = ensureSize[i26] + (max * f29);
                    ensureSize3[i26] = ensureSize3[i26] + (f29 * max2);
                    i26++;
                }
            }
        }
        float f30 = this.padLeft.get(this) + this.padRight.get(this);
        float f31 = this.padTop.get(this) + this.padBottom.get(this);
        this.tableMinWidth = f30;
        this.tablePrefWidth = f30;
        for (int i29 = 0; i29 < i15; i29++) {
            this.tableMinWidth += ensureSize[i29];
            this.tablePrefWidth += ensureSize3[i29];
        }
        this.tableMinHeight = f31;
        this.tablePrefHeight = f31;
        for (int i30 = 0; i30 < i16; i30++) {
            float f32 = this.tableMinHeight;
            float f33 = fArr4[i30];
            this.tableMinHeight = f32 + f33;
            this.tablePrefHeight += Math.max(f33, ensureSize4[i30]);
        }
        this.tablePrefWidth = Math.max(this.tableMinWidth, this.tablePrefWidth);
        this.tablePrefHeight = Math.max(this.tableMinHeight, this.tablePrefHeight);
    }

    private void drawDebugRects(ShapeRenderer shapeRenderer) {
        float f4;
        float f5;
        if (this.debugRects == null || !getDebug()) {
            return;
        }
        shapeRenderer.set(ShapeRenderer.ShapeType.Line);
        if (getStage() != null) {
            shapeRenderer.setColor(getStage().getDebugColor());
        }
        if (isTransform()) {
            f4 = 0.0f;
            f5 = 0.0f;
        } else {
            f4 = getX();
            f5 = getY();
        }
        int i4 = this.debugRects.size;
        for (int i5 = 0; i5 < i4; i5++) {
            DebugRect debugRect = this.debugRects.get(i5);
            shapeRenderer.setColor(debugRect.color);
            shapeRenderer.rect(debugRect.f8836x + f4, debugRect.f8837y + f5, debugRect.width, debugRect.height);
        }
    }

    private void endRow() {
        Array<Cell> array = this.cells;
        Cell[] cellArr = array.items;
        int i4 = 0;
        for (int i5 = array.size - 1; i5 >= 0; i5--) {
            Cell cell = cellArr[i5];
            if (cell.endRow) {
                break;
            }
            i4 += cell.colspan.intValue();
        }
        this.columns = Math.max(this.columns, i4);
        this.rows++;
        this.cells.peek().endRow = true;
    }

    private float[] ensureSize(float[] fArr, int i4) {
        if (fArr == null || fArr.length < i4) {
            return new float[i4];
        }
        Arrays.fill(fArr, 0, i4, 0.0f);
        return fArr;
    }

    private Cell obtainCell() {
        Cell obtain = cellPool.obtain();
        obtain.setTable(this);
        return obtain;
    }

    public Cell add() {
        return add((Table) null);
    }

    public <T extends Actor> Cell<T> add(@Null T t4) {
        Cell<T> obtainCell = obtainCell();
        obtainCell.actor = t4;
        if (this.implicitEndRow) {
            this.implicitEndRow = false;
            this.rows--;
            this.cells.peek().endRow = false;
        }
        Array<Cell> array = this.cells;
        int i4 = array.size;
        if (i4 > 0) {
            Cell peek = array.peek();
            if (peek.endRow) {
                obtainCell.column = 0;
                obtainCell.row = peek.row + 1;
            } else {
                obtainCell.column = peek.column + peek.colspan.intValue();
                obtainCell.row = peek.row;
            }
            if (obtainCell.row > 0) {
                Cell[] cellArr = this.cells.items;
                int i5 = i4 - 1;
                loop0: while (true) {
                    if (i5 < 0) {
                        break;
                    }
                    Cell cell = cellArr[i5];
                    int i6 = cell.column;
                    int intValue = cell.colspan.intValue() + i6;
                    while (i6 < intValue) {
                        if (i6 == obtainCell.column) {
                            obtainCell.cellAboveIndex = i5;
                            break loop0;
                        }
                        i6++;
                    }
                    i5--;
                }
            }
        } else {
            obtainCell.column = 0;
            obtainCell.row = 0;
        }
        this.cells.add(obtainCell);
        obtainCell.set(this.cellDefaults);
        int i7 = obtainCell.column;
        Array<Cell> array2 = this.columnDefaults;
        if (i7 < array2.size) {
            obtainCell.merge(array2.get(i7));
        }
        obtainCell.merge(this.rowDefaults);
        if (t4 != null) {
            addActor(t4);
        }
        return obtainCell;
    }

    public Cell<Label> add(@Null CharSequence charSequence) {
        if (this.skin != null) {
            return add((Table) new Label(charSequence, this.skin));
        }
        throw new IllegalStateException(Application.s("\u0bbb"));
    }

    public Cell<Label> add(@Null CharSequence charSequence, String str) {
        if (this.skin != null) {
            return add((Table) new Label(charSequence, (Label.LabelStyle) this.skin.get(str, Label.LabelStyle.class)));
        }
        throw new IllegalStateException(Application.s("\u0bbb"));
    }

    public Cell<Label> add(@Null CharSequence charSequence, String str, @Null Color color) {
        if (this.skin != null) {
            return add((Table) new Label(charSequence, new Label.LabelStyle(this.skin.getFont(str), color)));
        }
        throw new IllegalStateException(Application.s("\u0bbb"));
    }

    public Cell<Label> add(@Null CharSequence charSequence, String str, String str2) {
        if (this.skin != null) {
            return add((Table) new Label(charSequence, new Label.LabelStyle(this.skin.getFont(str), this.skin.getColor(str2))));
        }
        throw new IllegalStateException(Application.s("\u0bbb"));
    }

    public Table add(Actor... actorArr) {
        for (Actor actor : actorArr) {
            add((Table) actor);
        }
        return this;
    }

    public Table align(int i4) {
        this.align = i4;
        return this;
    }

    public Table background(@Null Drawable drawable) {
        setBackground(drawable);
        return this;
    }

    public Table background(String str) {
        setBackground(str);
        return this;
    }

    public Table bottom() {
        this.align = (this.align | 4) & (-3);
        return this;
    }

    public Table center() {
        this.align = 1;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void clearChildren(boolean z4) {
        Array<Cell> array = this.cells;
        Cell[] cellArr = array.items;
        for (int i4 = array.size - 1; i4 >= 0; i4--) {
            Actor actor = cellArr[i4].actor;
            if (actor != null) {
                actor.remove();
            }
        }
        Pool<Cell> pool = cellPool;
        pool.freeAll(this.cells);
        this.cells.clear();
        this.rows = 0;
        this.columns = 0;
        Cell cell = this.rowDefaults;
        if (cell != null) {
            pool.free(cell);
        }
        this.rowDefaults = null;
        this.implicitEndRow = false;
        super.clearChildren(z4);
    }

    public Table clip() {
        setClip(true);
        return this;
    }

    public Table clip(boolean z4) {
        setClip(z4);
        return this;
    }

    public Cell columnDefaults(int i4) {
        Array<Cell> array = this.columnDefaults;
        Cell cell = array.size > i4 ? array.get(i4) : null;
        if (cell == null) {
            cell = obtainCell();
            cell.clear();
            Array<Cell> array2 = this.columnDefaults;
            int i5 = array2.size;
            if (i4 >= i5) {
                while (i5 < i4) {
                    this.columnDefaults.add(null);
                    i5++;
                }
                this.columnDefaults.add(cell);
            } else {
                array2.set(i4, cell);
            }
        }
        return cell;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public Table debug() {
        super.debug();
        return this;
    }

    public Table debug(Debug debug) {
        Debug debug2 = Debug.none;
        super.setDebug(debug != debug2);
        if (this.debug != debug) {
            this.debug = debug;
            if (debug == debug2) {
                clearDebugRects();
            } else {
                invalidate();
            }
        }
        return this;
    }

    public Table debugActor() {
        super.setDebug(true);
        Debug debug = this.debug;
        Debug debug2 = Debug.actor;
        if (debug != debug2) {
            this.debug = debug2;
            invalidate();
        }
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Table debugAll() {
        super.debugAll();
        return this;
    }

    public Table debugCell() {
        super.setDebug(true);
        Debug debug = this.debug;
        Debug debug2 = Debug.cell;
        if (debug != debug2) {
            this.debug = debug2;
            invalidate();
        }
        return this;
    }

    public Table debugTable() {
        super.setDebug(true);
        Debug debug = this.debug;
        Debug debug2 = Debug.table;
        if (debug != debug2) {
            this.debug = debug2;
            invalidate();
        }
        return this;
    }

    public Cell defaults() {
        return this.cellDefaults;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        validate();
        if (!isTransform()) {
            drawBackground(batch, f4, getX(), getY());
            super.draw(batch, f4);
            return;
        }
        applyTransform(batch, computeTransform());
        drawBackground(batch, f4, 0.0f, 0.0f);
        if (this.clip) {
            batch.flush();
            float f5 = this.padLeft.get(this);
            float f6 = this.padBottom.get(this);
            if (clipBegin(f5, f6, (getWidth() - f5) - this.padRight.get(this), (getHeight() - f6) - this.padTop.get(this))) {
                drawChildren(batch, f4);
                batch.flush();
                clipEnd();
            }
        } else {
            drawChildren(batch, f4);
        }
        resetTransform(batch);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void drawBackground(Batch batch, float f4, float f5, float f6) {
        if (this.background == null) {
            return;
        }
        Color color = getColor();
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f4);
        this.background.draw(batch, f5, f6, getWidth(), getHeight());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        float f4;
        float f5;
        if (!isTransform()) {
            drawDebugRects(shapeRenderer);
            super.drawDebug(shapeRenderer);
            return;
        }
        applyTransform(shapeRenderer, computeTransform());
        drawDebugRects(shapeRenderer);
        if (this.clip) {
            shapeRenderer.flush();
            float width = getWidth();
            float height = getHeight();
            if (this.background != null) {
                f4 = this.padLeft.get(this);
                f5 = this.padBottom.get(this);
                width -= this.padRight.get(this) + f4;
                height -= this.padTop.get(this) + f5;
            } else {
                f4 = 0.0f;
                f5 = 0.0f;
            }
            if (clipBegin(f4, f5, width, height)) {
                drawDebugChildren(shapeRenderer);
                clipEnd();
            }
        } else {
            drawDebugChildren(shapeRenderer);
        }
        resetTransform(shapeRenderer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebugBounds(ShapeRenderer shapeRenderer) {
    }

    public int getAlign() {
        return this.align;
    }

    @Null
    public Drawable getBackground() {
        return this.background;
    }

    @Null
    public <T extends Actor> Cell<T> getCell(T t4) {
        if (t4 == null) {
            throw new IllegalArgumentException(Application.s("\u0bbc"));
        }
        Array<Cell> array = this.cells;
        Cell<T>[] cellArr = array.items;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Cell<T> cell = cellArr[i5];
            if (cell.actor == t4) {
                return cell;
            }
        }
        return null;
    }

    public Array<Cell> getCells() {
        return this.cells;
    }

    public boolean getClip() {
        return this.clip;
    }

    public float getColumnMinWidth(int i4) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.columnMinWidth[i4];
    }

    public float getColumnPrefWidth(int i4) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.columnPrefWidth[i4];
    }

    public float getColumnWidth(int i4) {
        float[] fArr = this.columnWidth;
        if (fArr == null) {
            return 0.0f;
        }
        return fArr[i4];
    }

    public int getColumns() {
        return this.columns;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.tableMinHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.tableMinWidth;
    }

    public float getPadBottom() {
        return this.padBottom.get(this);
    }

    public Value getPadBottomValue() {
        return this.padBottom;
    }

    public float getPadLeft() {
        return this.padLeft.get(this);
    }

    public Value getPadLeftValue() {
        return this.padLeft;
    }

    public float getPadRight() {
        return this.padRight.get(this);
    }

    public Value getPadRightValue() {
        return this.padRight;
    }

    public float getPadTop() {
        return this.padTop.get(this);
    }

    public Value getPadTopValue() {
        return this.padTop;
    }

    public float getPadX() {
        return this.padLeft.get(this) + this.padRight.get(this);
    }

    public float getPadY() {
        return this.padTop.get(this) + this.padBottom.get(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.sizeInvalid) {
            computeSize();
        }
        float f4 = this.tablePrefHeight;
        Drawable drawable = this.background;
        return drawable != null ? Math.max(f4, drawable.getMinHeight()) : f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (this.sizeInvalid) {
            computeSize();
        }
        float f4 = this.tablePrefWidth;
        Drawable drawable = this.background;
        return drawable != null ? Math.max(f4, drawable.getMinWidth()) : f4;
    }

    public int getRow(float f4) {
        int i4 = this.cells.size;
        if (i4 == 0) {
            return -1;
        }
        float padTop = f4 + getPadTop();
        Cell[] cellArr = this.cells.items;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int i7 = i5 + 1;
            Cell cell = cellArr[i5];
            if (cell.actorY + cell.computedPadTop < padTop) {
                return i6;
            }
            if (cell.endRow) {
                i6++;
            }
            i5 = i7;
        }
        return -1;
    }

    public float getRowHeight(int i4) {
        float[] fArr = this.rowHeight;
        if (fArr == null) {
            return 0.0f;
        }
        return fArr[i4];
    }

    public float getRowMinHeight(int i4) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.rowMinHeight[i4];
    }

    public float getRowPrefHeight(int i4) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.rowPrefHeight[i4];
    }

    public int getRows() {
        return this.rows;
    }

    @Null
    public Skin getSkin() {
        return this.skin;
    }

    public Debug getTableDebug() {
        return this.debug;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    @Null
    public Actor hit(float f4, float f5, boolean z4) {
        if (!this.clip || (!(z4 && getTouchable() == Touchable.disabled) && f4 >= 0.0f && f4 < getWidth() && f5 >= 0.0f && f5 < getHeight())) {
            return super.hit(f4, f5, z4);
        }
        return null;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        this.sizeInvalid = true;
        super.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0287  */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layout() {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.ui.Table.layout():void");
    }

    public Table left() {
        this.align = (this.align | 8) & (-17);
        return this;
    }

    public Table pad(float f4) {
        pad(Value.Fixed.valueOf(f4));
        return this;
    }

    public Table pad(float f4, float f5, float f6, float f7) {
        this.padTop = Value.Fixed.valueOf(f4);
        this.padLeft = Value.Fixed.valueOf(f5);
        this.padBottom = Value.Fixed.valueOf(f6);
        this.padRight = Value.Fixed.valueOf(f7);
        this.sizeInvalid = true;
        return this;
    }

    public Table pad(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bbd"));
        }
        this.padTop = value;
        this.padLeft = value;
        this.padBottom = value;
        this.padRight = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table pad(Value value, Value value2, Value value3, Value value4) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("ு"));
        }
        if (value2 == null) {
            throw new IllegalArgumentException(Application.s("ீ"));
        }
        if (value3 == null) {
            throw new IllegalArgumentException(Application.s("ி"));
        }
        if (value4 == null) {
            throw new IllegalArgumentException(Application.s("ா"));
        }
        this.padTop = value;
        this.padLeft = value2;
        this.padBottom = value3;
        this.padRight = value4;
        this.sizeInvalid = true;
        return this;
    }

    public Table padBottom(float f4) {
        this.padBottom = Value.Fixed.valueOf(f4);
        this.sizeInvalid = true;
        return this;
    }

    public Table padBottom(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("ூ"));
        }
        this.padBottom = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padLeft(float f4) {
        this.padLeft = Value.Fixed.valueOf(f4);
        this.sizeInvalid = true;
        return this;
    }

    public Table padLeft(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bc3"));
        }
        this.padLeft = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padRight(float f4) {
        this.padRight = Value.Fixed.valueOf(f4);
        this.sizeInvalid = true;
        return this;
    }

    public Table padRight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bc4"));
        }
        this.padRight = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padTop(float f4) {
        this.padTop = Value.Fixed.valueOf(f4);
        this.sizeInvalid = true;
        return this;
    }

    public Table padTop(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bc5"));
        }
        this.padTop = value;
        this.sizeInvalid = true;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        return removeActor(actor, true);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z4) {
        if (!super.removeActor(actor, z4)) {
            return false;
        }
        Cell cell = getCell(actor);
        if (cell == null) {
            return true;
        }
        cell.actor = null;
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i4, boolean z4) {
        Actor removeActorAt = super.removeActorAt(i4, z4);
        Cell cell = getCell(removeActorAt);
        if (cell != null) {
            cell.actor = null;
        }
        return removeActorAt;
    }

    public void reset() {
        clearChildren();
        this.padTop = backgroundTop;
        this.padLeft = backgroundLeft;
        this.padBottom = backgroundBottom;
        this.padRight = backgroundRight;
        this.align = 1;
        debug(Debug.none);
        this.cellDefaults.reset();
        int i4 = this.columnDefaults.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Cell cell = this.columnDefaults.get(i5);
            if (cell != null) {
                cellPool.free(cell);
            }
        }
        this.columnDefaults.clear();
    }

    public Table right() {
        this.align = (this.align | 16) & (-9);
        return this;
    }

    public Cell row() {
        Array<Cell> array = this.cells;
        if (array.size > 0) {
            if (!this.implicitEndRow) {
                if (array.peek().endRow) {
                    return this.rowDefaults;
                }
                endRow();
            }
            invalidate();
        }
        this.implicitEndRow = false;
        Cell cell = this.rowDefaults;
        if (cell != null) {
            cellPool.free(cell);
        }
        Cell obtainCell = obtainCell();
        this.rowDefaults = obtainCell;
        obtainCell.clear();
        return this.rowDefaults;
    }

    public void setBackground(@Null Drawable drawable) {
        if (this.background == drawable) {
            return;
        }
        float padTop = getPadTop();
        float padLeft = getPadLeft();
        float padBottom = getPadBottom();
        float padRight = getPadRight();
        this.background = drawable;
        float padTop2 = getPadTop();
        float padLeft2 = getPadLeft();
        float padBottom2 = getPadBottom();
        float padRight2 = getPadRight();
        if (padTop + padBottom != padTop2 + padBottom2 || padLeft + padRight != padLeft2 + padRight2) {
            invalidateHierarchy();
        } else {
            if (padTop == padTop2 && padLeft == padLeft2 && padBottom == padBottom2 && padRight == padRight2) {
                return;
            }
            invalidate();
        }
    }

    public void setBackground(String str) {
        Skin skin = this.skin;
        if (skin == null) {
            throw new IllegalStateException(Application.s("\u0bbb"));
        }
        setBackground(skin.getDrawable(str));
    }

    public void setClip(boolean z4) {
        this.clip = z4;
        setTransform(z4);
        invalidate();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void setDebug(boolean z4) {
        debug(z4 ? Debug.all : Debug.none);
    }

    public void setRound(boolean z4) {
        this.round = z4;
    }

    public void setSkin(@Null Skin skin) {
        this.skin = skin;
    }

    public Cell<Stack> stack(@Null Actor... actorArr) {
        Stack stack = new Stack();
        if (actorArr != null) {
            for (Actor actor : actorArr) {
                stack.addActor(actor);
            }
        }
        return add((Table) stack);
    }

    public Table top() {
        this.align = (this.align | 2) & (-5);
        return this;
    }
}
