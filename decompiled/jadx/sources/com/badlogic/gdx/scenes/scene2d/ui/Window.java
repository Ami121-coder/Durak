package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Null;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Window extends Table {
    private static final int MOVE = 32;
    private static final Vector2 tmpPosition = new Vector2();
    private static final Vector2 tmpSize = new Vector2();
    protected boolean dragging;
    boolean drawTitleTable;
    protected int edge;
    boolean isModal;
    boolean isMovable;
    boolean isResizable;
    boolean keepWithinStage;
    int resizeBorder;
    private WindowStyle style;
    Label titleLabel;
    Table titleTable;

    /* loaded from: classes.dex */
    public static class WindowStyle {

        @Null
        public Drawable background;

        @Null
        public Drawable stageBackground;
        public BitmapFont titleFont;

        @Null
        public Color titleFontColor;

        public WindowStyle() {
            this.titleFontColor = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        }

        public WindowStyle(BitmapFont bitmapFont, Color color, @Null Drawable drawable) {
            Color color2 = new Color(1.0f, 1.0f, 1.0f, 1.0f);
            this.titleFontColor = color2;
            this.titleFont = bitmapFont;
            color2.set(color);
            this.background = drawable;
        }

        public WindowStyle(WindowStyle windowStyle) {
            this.titleFontColor = new Color(1.0f, 1.0f, 1.0f, 1.0f);
            this.titleFont = windowStyle.titleFont;
            if (windowStyle.titleFontColor != null) {
                this.titleFontColor = new Color(windowStyle.titleFontColor);
            }
            this.background = windowStyle.background;
            this.stageBackground = windowStyle.stageBackground;
        }
    }

    public Window(String str, Skin skin) {
        this(str, (WindowStyle) skin.get(WindowStyle.class));
        setSkin(skin);
    }

    public Window(String str, Skin skin, String str2) {
        this(str, (WindowStyle) skin.get(str2, WindowStyle.class));
        setSkin(skin);
    }

    public Window(String str, WindowStyle windowStyle) {
        this.isMovable = true;
        this.resizeBorder = 8;
        this.keepWithinStage = true;
        if (str == null) {
            throw new IllegalArgumentException(Application.s("అ"));
        }
        setTouchable(Touchable.enabled);
        setClip(true);
        Label newLabel = newLabel(str, new Label.LabelStyle(windowStyle.titleFont, windowStyle.titleFontColor));
        this.titleLabel = newLabel;
        newLabel.setEllipsis(true);
        Table table = new Table() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Window.1
            @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
            public void draw(Batch batch, float f4) {
                if (Window.this.drawTitleTable) {
                    super.draw(batch, f4);
                }
            }
        };
        this.titleTable = table;
        table.add((Table) this.titleLabel).growX().minWidth(0.0f);
        addActor(this.titleTable);
        setStyle(windowStyle);
        setWidth(150.0f);
        setHeight(150.0f);
        addCaptureListener(new InputListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Window.2
            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                Window.this.toFront();
                return false;
            }
        });
        addListener(new InputListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Window.3
            float lastX;
            float lastY;
            float startX;
            float startY;

            private void updateEdge(float f4, float f5) {
                float f6 = r0.resizeBorder / 2.0f;
                float width = Window.this.getWidth();
                float height = Window.this.getHeight();
                float padTop = Window.this.getPadTop();
                float padLeft = Window.this.getPadLeft();
                float padBottom = Window.this.getPadBottom();
                float padRight = width - Window.this.getPadRight();
                Window window = Window.this;
                window.edge = 0;
                if (window.isResizable && f4 >= padLeft - f6 && f4 <= padRight + f6 && f5 >= padBottom - f6) {
                    if (f4 < padLeft + f6) {
                        window.edge = 8;
                    }
                    if (f4 > padRight - f6) {
                        window.edge |= 16;
                    }
                    if (f5 < padBottom + f6) {
                        window.edge |= 4;
                    }
                    int i4 = window.edge;
                    if (i4 != 0) {
                        f6 += 25.0f;
                    }
                    if (f4 < padLeft + f6) {
                        window.edge = i4 | 8;
                    }
                    if (f4 > padRight - f6) {
                        window.edge |= 16;
                    }
                    if (f5 < padBottom + f6) {
                        window.edge |= 4;
                    }
                }
                if (!window.isMovable || window.edge != 0 || f5 > height || f5 < height - padTop || f4 < padLeft || f4 > padRight) {
                    return;
                }
                window.edge = 32;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean keyDown(InputEvent inputEvent, int i4) {
                return Window.this.isModal;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean keyTyped(InputEvent inputEvent, char c2) {
                return Window.this.isModal;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean keyUp(InputEvent inputEvent, int i4) {
                return Window.this.isModal;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean mouseMoved(InputEvent inputEvent, float f4, float f5) {
                updateEdge(f4, f5);
                return Window.this.isModal;
            }

            public boolean scrolled(InputEvent inputEvent, float f4, float f5, int i4) {
                return Window.this.isModal;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                if (i5 == 0) {
                    updateEdge(f4, f5);
                    Window window = Window.this;
                    window.dragging = window.edge != 0;
                    this.startX = f4;
                    this.startY = f5;
                    this.lastX = f4 - window.getWidth();
                    this.lastY = f5 - Window.this.getHeight();
                }
                Window window2 = Window.this;
                return window2.edge != 0 || window2.isModal;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchDragged(InputEvent inputEvent, float f4, float f5, int i4) {
                Window window = Window.this;
                if (window.dragging) {
                    float width = window.getWidth();
                    float height = Window.this.getHeight();
                    float x4 = Window.this.getX();
                    float y4 = Window.this.getY();
                    float minWidth = Window.this.getMinWidth();
                    Window.this.getMaxWidth();
                    float minHeight = Window.this.getMinHeight();
                    Window.this.getMaxHeight();
                    Stage stage = Window.this.getStage();
                    Window window2 = Window.this;
                    boolean z4 = window2.keepWithinStage && stage != null && window2.getParent() == stage.getRoot();
                    int i5 = Window.this.edge;
                    if ((i5 & 32) != 0) {
                        x4 += f4 - this.startX;
                        y4 += f5 - this.startY;
                    }
                    if ((i5 & 8) != 0) {
                        float f6 = f4 - this.startX;
                        if (width - f6 < minWidth) {
                            f6 = -(minWidth - width);
                        }
                        if (z4 && x4 + f6 < 0.0f) {
                            f6 = -x4;
                        }
                        width -= f6;
                        x4 += f6;
                    }
                    if ((i5 & 4) != 0) {
                        float f7 = f5 - this.startY;
                        if (height - f7 < minHeight) {
                            f7 = -(minHeight - height);
                        }
                        if (z4 && y4 + f7 < 0.0f) {
                            f7 = -y4;
                        }
                        height -= f7;
                        y4 += f7;
                    }
                    if ((i5 & 16) != 0) {
                        float f8 = (f4 - this.lastX) - width;
                        if (width + f8 < minWidth) {
                            f8 = minWidth - width;
                        }
                        if (z4 && x4 + width + f8 > stage.getWidth()) {
                            f8 = (stage.getWidth() - x4) - width;
                        }
                        width += f8;
                    }
                    if ((Window.this.edge & 2) != 0) {
                        float f9 = (f5 - this.lastY) - height;
                        if (height + f9 < minHeight) {
                            f9 = minHeight - height;
                        }
                        if (z4 && y4 + height + f9 > stage.getHeight()) {
                            f9 = (stage.getHeight() - y4) - height;
                        }
                        height += f9;
                    }
                    Window.this.setBounds(Math.round(x4), Math.round(y4), Math.round(width), Math.round(height));
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                Window.this.dragging = false;
            }
        });
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        Stage stage = getStage();
        if (stage != null) {
            if (stage.getKeyboardFocus() == null) {
                stage.setKeyboardFocus(this);
            }
            keepWithinStage();
            if (this.style.stageBackground != null) {
                Vector2 vector2 = tmpPosition;
                stageToLocalCoordinates(vector2.set(0.0f, 0.0f));
                Vector2 vector22 = tmpSize;
                stageToLocalCoordinates(vector22.set(stage.getWidth(), stage.getHeight()));
                drawStageBackground(batch, f4, getX() + vector2.f8838x, getY() + vector2.f8839y, getX() + vector22.f8838x, getY() + vector22.f8839y);
            }
        }
        super.draw(batch, f4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table
    public void drawBackground(Batch batch, float f4, float f5, float f6) {
        super.drawBackground(batch, f4, f5, f6);
        this.titleTable.getColor().a = getColor().a;
        float padTop = getPadTop();
        float padLeft = getPadLeft();
        this.titleTable.setSize((getWidth() - padLeft) - getPadRight(), padTop);
        this.titleTable.setPosition(padLeft, getHeight() - padTop);
        this.drawTitleTable = true;
        this.titleTable.draw(batch, f4);
        this.drawTitleTable = false;
    }

    protected void drawStageBackground(Batch batch, float f4, float f5, float f6, float f7, float f8) {
        Color color = getColor();
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f4);
        this.style.stageBackground.draw(batch, f5, f6, f7, f8);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        return Math.max(super.getPrefWidth(), this.titleTable.getPrefWidth() + getPadLeft() + getPadRight());
    }

    public WindowStyle getStyle() {
        return this.style;
    }

    public Label getTitleLabel() {
        return this.titleLabel;
    }

    public Table getTitleTable() {
        return this.titleTable;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    @Null
    public Actor hit(float f4, float f5, boolean z4) {
        if (!isVisible()) {
            return null;
        }
        Actor hit = super.hit(f4, f5, z4);
        if (hit == null && this.isModal && (!z4 || getTouchable() == Touchable.enabled)) {
            return this;
        }
        float height = getHeight();
        if (hit != null && hit != this && f5 <= height && f5 >= height - getPadTop() && f4 >= 0.0f && f4 <= getWidth()) {
            Actor actor = hit;
            while (actor.getParent() != this) {
                actor = actor.getParent();
            }
            if (getCell(actor) != null) {
                return this;
            }
        }
        return hit;
    }

    public boolean isDragging() {
        return this.dragging;
    }

    public boolean isModal() {
        return this.isModal;
    }

    public boolean isMovable() {
        return this.isMovable;
    }

    public boolean isResizable() {
        return this.isResizable;
    }

    public void keepWithinStage() {
        Stage stage;
        if (this.keepWithinStage && (stage = getStage()) != null) {
            Camera camera = stage.getCamera();
            if (!(camera instanceof OrthographicCamera)) {
                if (getParent() == stage.getRoot()) {
                    float width = stage.getWidth();
                    float height = stage.getHeight();
                    if (getX() < 0.0f) {
                        setX(0.0f);
                    }
                    if (getRight() > width) {
                        setX(width - getWidth());
                    }
                    if (getY() < 0.0f) {
                        setY(0.0f);
                    }
                    if (getTop() > height) {
                        setY(height - getHeight());
                        return;
                    }
                    return;
                }
                return;
            }
            OrthographicCamera orthographicCamera = (OrthographicCamera) camera;
            float width2 = stage.getWidth();
            float height2 = stage.getHeight();
            float x4 = getX(16);
            float f4 = camera.position.f8840x;
            float f5 = x4 - f4;
            float f6 = width2 / 2.0f;
            float f7 = orthographicCamera.zoom;
            if (f5 > f6 / f7) {
                setPosition(f4 + (f6 / f7), getY(16), 16);
            }
            float x5 = getX(8);
            float f8 = camera.position.f8840x;
            float f9 = x5 - f8;
            float f10 = orthographicCamera.zoom;
            if (f9 < ((-width2) / 2.0f) / f10) {
                setPosition(f8 - (f6 / f10), getY(8), 8);
            }
            float f11 = height2 / 2.0f;
            if (getY(2) - camera.position.f8841y > f11 / orthographicCamera.zoom) {
                setPosition(getX(2), camera.position.f8841y + (f11 / orthographicCamera.zoom), 2);
            }
            if (getY(4) - camera.position.f8841y < ((-height2) / 2.0f) / orthographicCamera.zoom) {
                setPosition(getX(4), camera.position.f8841y - (f11 / orthographicCamera.zoom), 4);
            }
        }
    }

    protected Label newLabel(String str, Label.LabelStyle labelStyle) {
        return new Label(str, labelStyle);
    }

    public void setKeepWithinStage(boolean z4) {
        this.keepWithinStage = z4;
    }

    public void setModal(boolean z4) {
        this.isModal = z4;
    }

    public void setMovable(boolean z4) {
        this.isMovable = z4;
    }

    public void setResizable(boolean z4) {
        this.isResizable = z4;
    }

    public void setResizeBorder(int i4) {
        this.resizeBorder = i4;
    }

    public void setStyle(WindowStyle windowStyle) {
        if (windowStyle == null) {
            throw new IllegalArgumentException(Application.s("ఆ"));
        }
        this.style = windowStyle;
        setBackground(windowStyle.background);
        this.titleLabel.setStyle(new Label.LabelStyle(windowStyle.titleFont, windowStyle.titleFontColor));
        invalidateHierarchy();
    }
}
