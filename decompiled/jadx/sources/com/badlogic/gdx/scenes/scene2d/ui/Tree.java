package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Tree.Node;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.scenes.scene2d.utils.Selection;
import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Null;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Tree<N extends Node, V> extends WidgetGroup {
    private static final Vector2 tmp = new Vector2();
    private ClickListener clickListener;
    private N foundNode;
    float iconSpacingLeft;
    float iconSpacingRight;
    float indentSpacing;
    private N overNode;
    float paddingLeft;
    float paddingRight;
    private float prefHeight;
    private float prefWidth;
    N rangeStart;
    final Array<N> rootNodes;
    final Selection<N> selection;
    private boolean sizeInvalid;
    TreeStyle style;
    float ySpacing;

    /* loaded from: classes.dex */
    public static abstract class Node<N extends Node, V, A extends Actor> {
        A actor;
        boolean expanded;
        float height;
        Drawable icon;
        N parent;
        V value;
        final Array<N> children = new Array<>(0);
        boolean selectable = true;

        public Node() {
        }

        public Node(A a) {
            if (a == null) {
                throw new IllegalArgumentException(Application.s("ಐ"));
            }
            this.actor = a;
        }

        public void add(N n4) {
            insert(this.children.size, n4);
        }

        public void addAll(Array<N> array) {
            int i4 = array.size;
            for (int i5 = 0; i5 < i4; i5++) {
                insert(this.children.size, array.get(i5));
            }
        }

        protected int addToTree(Tree<N, V> tree, int i4) {
            tree.addActorAt(i4, this.actor);
            if (!this.expanded) {
                return 1;
            }
            int i5 = i4 + 1;
            Array<N> array = this.children;
            N[] nArr = array.items;
            int i6 = array.size;
            for (int i7 = 0; i7 < i6; i7++) {
                i5 += nArr[i7].addToTree(tree, i5);
            }
            return i5 - i4;
        }

        public void clearChildren() {
            Tree<N, V> tree;
            if (this.expanded && (tree = getTree()) != null) {
                int zIndex = this.actor.getZIndex() + 1;
                Array<N> array = this.children;
                N[] nArr = array.items;
                int i4 = array.size;
                for (int i5 = 0; i5 < i4; i5++) {
                    nArr[i5].removeFromTree(tree, zIndex);
                }
            }
            this.children.clear();
        }

        public void collapseAll() {
            setExpanded(false);
            Tree.collapseAll(this.children);
        }

        int countActors() {
            int i4 = 1;
            if (!this.expanded) {
                return 1;
            }
            Array<N> array = this.children;
            N[] nArr = array.items;
            int i5 = array.size;
            for (int i6 = 0; i6 < i5; i6++) {
                i4 += nArr[i6].countActors();
            }
            return i4;
        }

        public void expandAll() {
            setExpanded(true);
            Array<N> array = this.children;
            if (array.size > 0) {
                Tree.expandAll(array);
            }
        }

        public void expandTo() {
            for (N n4 = this.parent; n4 != null; n4 = n4.parent) {
                n4.setExpanded(true);
            }
        }

        public void findExpandedValues(Array<V> array) {
            if (!this.expanded || Tree.findExpandedValues(this.children, array)) {
                return;
            }
            array.add(this.value);
        }

        @Null
        public N findNode(V v4) {
            if (v4 != null) {
                return v4.equals(this.value) ? this : (N) Tree.findNode(this.children, v4);
            }
            throw new IllegalArgumentException(Application.s("\u0c91"));
        }

        public A getActor() {
            return this.actor;
        }

        public Array<N> getChildren() {
            return this.children;
        }

        public float getHeight() {
            return this.height;
        }

        @Null
        public Drawable getIcon() {
            return this.icon;
        }

        public int getLevel() {
            int i4 = 0;
            Node<N, V, A> node = this;
            do {
                i4++;
                node = node.getParent();
            } while (node != null);
            return i4;
        }

        @Null
        public N getParent() {
            return this.parent;
        }

        @Null
        public Tree<N, V> getTree() {
            Group parent = this.actor.getParent();
            if (parent instanceof Tree) {
                return (Tree) parent;
            }
            return null;
        }

        @Null
        public V getValue() {
            return this.value;
        }

        public boolean hasChildren() {
            return this.children.size > 0;
        }

        public void insert(int i4, N n4) {
            Tree<N, V> tree;
            int countActors;
            n4.parent = this;
            this.children.insert(i4, n4);
            if (this.expanded && (tree = getTree()) != null) {
                if (i4 == 0) {
                    countActors = this.actor.getZIndex() + 1;
                } else {
                    Array<N> array = this.children;
                    if (i4 < array.size - 1) {
                        countActors = array.get(i4 + 1).actor.getZIndex();
                    } else {
                        N n5 = array.get(i4 - 1);
                        countActors = n5.countActors() + n5.actor.getZIndex();
                    }
                }
                n4.addToTree(tree, countActors);
            }
        }

        public boolean isAscendantOf(N n4) {
            if (n4 == null) {
                throw new IllegalArgumentException(Application.s("ಒ"));
            }
            while (n4 != this) {
                n4 = n4.parent;
                if (n4 == null) {
                    return false;
                }
            }
            return true;
        }

        public boolean isDescendantOf(N n4) {
            if (n4 == null) {
                throw new IllegalArgumentException(Application.s("ಒ"));
            }
            N n5 = this;
            while (n5 != n4) {
                n5 = n5.parent;
                if (n5 == null) {
                    return false;
                }
            }
            return true;
        }

        public boolean isExpanded() {
            return this.expanded;
        }

        public boolean isSelectable() {
            return this.selectable;
        }

        public void remove() {
            Tree<N, V> tree = getTree();
            if (tree != null) {
                tree.remove(this);
                return;
            }
            N n4 = this.parent;
            if (n4 != null) {
                n4.remove(this);
            }
        }

        public void remove(N n4) {
            Tree<N, V> tree;
            if (this.children.removeValue(n4, true) && this.expanded && (tree = getTree()) != null) {
                n4.removeFromTree(tree, n4.actor.getZIndex());
            }
        }

        protected void removeFromTree(Tree<N, V> tree, int i4) {
            tree.removeActorAt(i4, true);
            if (this.expanded) {
                Array<N> array = this.children;
                N[] nArr = array.items;
                int i5 = array.size;
                for (int i6 = 0; i6 < i5; i6++) {
                    nArr[i6].removeFromTree(tree, i4);
                }
            }
        }

        public void restoreExpandedValues(Array<V> array) {
            int i4 = array.size;
            for (int i5 = 0; i5 < i4; i5++) {
                N findNode = findNode(array.get(i5));
                if (findNode != null) {
                    findNode.setExpanded(true);
                    findNode.expandTo();
                }
            }
        }

        public void setActor(A a) {
            Tree<N, V> tree;
            if (this.actor != null && (tree = getTree()) != null) {
                int zIndex = this.actor.getZIndex();
                tree.removeActorAt(zIndex, true);
                tree.addActorAt(zIndex, a);
            }
            this.actor = a;
        }

        public void setExpanded(boolean z4) {
            Tree<N, V> tree;
            if (z4 == this.expanded) {
                return;
            }
            this.expanded = z4;
            if (this.children.size == 0 || (tree = getTree()) == null) {
                return;
            }
            N[] nArr = this.children.items;
            int zIndex = this.actor.getZIndex() + 1;
            int i4 = 0;
            if (z4) {
                int i5 = this.children.size;
                while (i4 < i5) {
                    zIndex += nArr[i4].addToTree(tree, zIndex);
                    i4++;
                }
                return;
            }
            int i6 = this.children.size;
            while (i4 < i6) {
                nArr[i4].removeFromTree(tree, zIndex);
                i4++;
            }
        }

        public void setIcon(@Null Drawable drawable) {
            this.icon = drawable;
        }

        public void setSelectable(boolean z4) {
            this.selectable = z4;
        }

        public void setValue(@Null V v4) {
            this.value = v4;
        }

        public void updateChildren() {
            Tree<N, V> tree;
            if (this.expanded && (tree = getTree()) != null) {
                Array<N> array = this.children;
                N[] nArr = array.items;
                int i4 = array.size;
                int zIndex = this.actor.getZIndex() + 1;
                for (int i5 = 0; i5 < i4; i5++) {
                    nArr[i5].removeFromTree(tree, zIndex);
                }
                for (int i6 = 0; i6 < i4; i6++) {
                    zIndex += nArr[i6].addToTree(tree, zIndex);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class TreeStyle {

        @Null
        public Drawable background;
        public Drawable minus;

        @Null
        public Drawable minusOver;

        @Null
        public Drawable over;
        public Drawable plus;

        @Null
        public Drawable plusOver;

        @Null
        public Drawable selection;

        public TreeStyle() {
        }

        public TreeStyle(TreeStyle treeStyle) {
            this.plus = treeStyle.plus;
            this.minus = treeStyle.minus;
            this.plusOver = treeStyle.plusOver;
            this.minusOver = treeStyle.minusOver;
            this.over = treeStyle.over;
            this.selection = treeStyle.selection;
            this.background = treeStyle.background;
        }

        public TreeStyle(Drawable drawable, Drawable drawable2, @Null Drawable drawable3) {
            this.plus = drawable;
            this.minus = drawable2;
            this.selection = drawable3;
        }
    }

    public Tree(Skin skin) {
        this((TreeStyle) skin.get(TreeStyle.class));
    }

    public Tree(Skin skin, String str) {
        this((TreeStyle) skin.get(str, TreeStyle.class));
    }

    public Tree(TreeStyle treeStyle) {
        this.rootNodes = new Array<>();
        this.ySpacing = 4.0f;
        this.iconSpacingLeft = 2.0f;
        this.iconSpacingRight = 2.0f;
        this.sizeInvalid = true;
        Selection<N> selection = (Selection<N>) new Selection<N>() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Tree.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
            protected void changed() {
                int size = size();
                if (size == 0) {
                    Tree.this.rangeStart = null;
                } else {
                    if (size != 1) {
                        return;
                    }
                    Tree.this.rangeStart = (N) first();
                }
            }
        };
        this.selection = selection;
        selection.setActor(this);
        selection.setMultiple(true);
        setStyle(treeStyle);
        initialize();
    }

    static void collapseAll(Array<? extends Node> array) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Node node = array.get(i5);
            node.setExpanded(false);
            collapseAll(node.children);
        }
    }

    private void computeSize() {
        this.sizeInvalid = false;
        float plusMinusWidth = plusMinusWidth();
        this.prefWidth = plusMinusWidth;
        this.prefHeight = 0.0f;
        computeSize(this.rootNodes, 0.0f, plusMinusWidth);
        this.prefWidth += this.paddingLeft + this.paddingRight;
    }

    private void computeSize(Array<N> array, float f4, float f5) {
        float width;
        float f6 = this.ySpacing;
        float f7 = this.iconSpacingLeft + this.iconSpacingRight;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            N n4 = array.get(i5);
            float f8 = f4 + f5;
            A a = n4.actor;
            if (a instanceof Layout) {
                Layout layout = (Layout) a;
                width = f8 + layout.getPrefWidth();
                n4.height = layout.getPrefHeight();
            } else {
                width = f8 + a.getWidth();
                n4.height = a.getHeight();
            }
            Drawable drawable = n4.icon;
            if (drawable != null) {
                width += drawable.getMinWidth() + f7;
                n4.height = Math.max(n4.height, n4.icon.getMinHeight());
            }
            this.prefWidth = Math.max(this.prefWidth, width);
            this.prefHeight += n4.height + f6;
            if (n4.expanded) {
                computeSize(n4.children, this.indentSpacing + f4, f5);
            }
        }
    }

    static void expandAll(Array<? extends Node> array) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            array.get(i5).expandAll();
        }
    }

    static boolean findExpandedValues(Array<? extends Node> array, Array array2) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Node node = array.get(i5);
            if (node.expanded && !findExpandedValues(node.children, array2)) {
                array2.add(node.value);
            }
        }
        return false;
    }

    @Null
    static Node findNode(Array<? extends Node> array, Object obj) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Node node = array.get(i5);
            if (obj.equals(node.value)) {
                return node;
            }
        }
        int i6 = array.size;
        for (int i7 = 0; i7 < i6; i7++) {
            Node findNode = findNode(array.get(i7).children, obj);
            if (findNode != null) {
                return findNode;
            }
        }
        return null;
    }

    private float getNodeAt(Array<N> array, float f4, float f5) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            N n4 = array.get(i5);
            float f6 = n4.height;
            float height = f5 - (n4.getHeight() - f6);
            float f7 = this.ySpacing;
            if (f4 >= (height - f6) - f7 && f4 < height) {
                this.foundNode = n4;
                return -1.0f;
            }
            f5 = height - (f6 + f7);
            if (n4.expanded) {
                f5 = getNodeAt(n4.children, f4, f5);
                if (f5 == -1.0f) {
                    return -1.0f;
                }
            }
        }
        return f5;
    }

    private void initialize() {
        ClickListener clickListener = new ClickListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Tree.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f4, float f5) {
                N n4 = (N) Tree.this.getNodeAt(f5);
                if (n4 != null && n4 == Tree.this.getNodeAt(getTouchDownY())) {
                    if (Tree.this.selection.getMultiple() && Tree.this.selection.notEmpty() && UIUtils.shift()) {
                        Tree tree = Tree.this;
                        if (tree.rangeStart == null) {
                            tree.rangeStart = n4;
                        }
                        N n5 = tree.rangeStart;
                        if (!UIUtils.ctrl()) {
                            Tree.this.selection.clear();
                        }
                        float y4 = n5.actor.getY();
                        float y5 = n4.actor.getY();
                        if (y4 > y5) {
                            Tree tree2 = Tree.this;
                            tree2.selectNodes(tree2.rootNodes, y5, y4);
                        } else {
                            Tree tree3 = Tree.this;
                            tree3.selectNodes(tree3.rootNodes, y4, y5);
                            Tree.this.selection.items().orderedItems().reverse();
                        }
                        Tree.this.selection.fireChangeEvent();
                        Tree.this.rangeStart = n5;
                        return;
                    }
                    if (n4.children.size > 0 && (!Tree.this.selection.getMultiple() || !UIUtils.ctrl())) {
                        float x4 = n4.actor.getX();
                        Drawable drawable = n4.icon;
                        if (drawable != null) {
                            x4 -= Tree.this.iconSpacingRight + drawable.getMinWidth();
                        }
                        if (f4 < x4) {
                            n4.setExpanded(!n4.expanded);
                            return;
                        }
                    }
                    if (n4.isSelectable()) {
                        Tree.this.selection.choose(n4);
                        if (Tree.this.selection.isEmpty()) {
                            return;
                        }
                        Tree.this.rangeStart = n4;
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void enter(InputEvent inputEvent, float f4, float f5, int i4, Actor actor) {
                super.enter(inputEvent, f4, f5, i4, actor);
                Tree tree = Tree.this;
                tree.setOverNode(tree.getNodeAt(f5));
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void exit(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
                super.exit(inputEvent, f4, f5, i4, actor);
                if (actor == null || !actor.isDescendantOf(Tree.this)) {
                    Tree.this.setOverNode(null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean mouseMoved(InputEvent inputEvent, float f4, float f5) {
                Tree tree = Tree.this;
                tree.setOverNode(tree.getNodeAt(f5));
                return false;
            }
        };
        this.clickListener = clickListener;
        addListener(clickListener);
    }

    private float layout(Array<N> array, float f4, float f5, float f6) {
        float f7 = this.ySpacing;
        float f8 = this.iconSpacingLeft;
        float f9 = this.iconSpacingRight + f8;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            N n4 = array.get(i5);
            float f10 = f4 + f6;
            Drawable drawable = n4.icon;
            float minWidth = drawable != null ? f10 + drawable.getMinWidth() + f9 : f10 + f8;
            A a = n4.actor;
            if (a instanceof Layout) {
                ((Layout) a).pack();
            }
            float height = f5 - n4.getHeight();
            n4.actor.setPosition(minWidth, height);
            f5 = height - f7;
            if (n4.expanded) {
                f5 = layout(n4.children, this.indentSpacing + f4, f5, f6);
            }
        }
        return f5;
    }

    private float plusMinusWidth() {
        float max = Math.max(this.style.plus.getMinWidth(), this.style.minus.getMinWidth());
        Drawable drawable = this.style.plusOver;
        if (drawable != null) {
            max = Math.max(max, drawable.getMinWidth());
        }
        Drawable drawable2 = this.style.minusOver;
        return drawable2 != null ? Math.max(max, drawable2.getMinWidth()) : max;
    }

    public void add(N n4) {
        insert(this.rootNodes.size, n4);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void clearChildren(boolean z4) {
        super.clearChildren(z4);
        setOverNode(null);
        this.rootNodes.clear();
        this.selection.clear();
    }

    public void collapseAll() {
        collapseAll(this.rootNodes);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        drawBackground(batch, f4);
        Color color = getColor();
        float f5 = color.a * f4;
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, f5);
        drawIcons(batch, color.f8773r, color.f8772g, color.f8771b, f5, null, this.rootNodes, this.paddingLeft, plusMinusWidth());
        super.draw(batch, f4);
    }

    protected void drawBackground(Batch batch, float f4) {
        if (this.style.background != null) {
            Color color = getColor();
            batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f4);
            this.style.background.draw(batch, getX(), getY(), getWidth(), getHeight());
        }
    }

    protected void drawExpandIcon(N n4, Drawable drawable, Batch batch, float f4, float f5) {
        drawable.draw(batch, f4, f5, drawable.getMinWidth(), drawable.getMinHeight());
    }

    protected void drawIcon(N n4, Drawable drawable, Batch batch, float f4, float f5) {
        drawable.draw(batch, f4, f5, drawable.getMinWidth(), drawable.getMinHeight());
    }

    protected float drawIcons(Batch batch, float f4, float f5, float f6, float f7, @Null N n4, Array<N> array, float f8, float f9) {
        float f10;
        float f11;
        float f12;
        Actor actor;
        int i4;
        int i5;
        N n5;
        Drawable drawable;
        Drawable drawable2;
        float f13;
        Rectangle cullingArea = getCullingArea();
        float f14 = 0.0f;
        if (cullingArea != null) {
            float f15 = cullingArea.f8837y;
            f10 = f15;
            f11 = cullingArea.height + f15;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        TreeStyle treeStyle = this.style;
        float x4 = getX();
        float y4 = getY();
        float f16 = x4 + f8;
        float f17 = f16 + f9 + this.iconSpacingLeft;
        int i6 = 0;
        for (int i7 = array.size; i6 < i7; i7 = i5) {
            N n6 = array.get(i6);
            Actor actor2 = n6.actor;
            float y5 = actor2.getY();
            float f18 = n6.height;
            if (cullingArea == null || (y5 + f18 >= f10 && y5 <= f11)) {
                if (!this.selection.contains(n6) || (drawable2 = treeStyle.selection) == null) {
                    f12 = f18;
                    actor = actor2;
                    i4 = i6;
                    i5 = i7;
                    n5 = n6;
                    if (n5 == this.overNode && (drawable = treeStyle.over) != null) {
                        drawOver(n5, drawable, batch, x4, (y4 + y5) - (this.ySpacing / 2.0f), getWidth(), f12 + this.ySpacing);
                    }
                } else {
                    f12 = f18;
                    actor = actor2;
                    i5 = i7;
                    n5 = n6;
                    i4 = i6;
                    drawSelection(n6, drawable2, batch, x4, (y4 + y5) - (this.ySpacing / 2.0f), getWidth(), f18 + this.ySpacing);
                }
                if (n5.icon != null) {
                    float round = y4 + y5 + Math.round((f12 - r0.getMinHeight()) / 2.0f);
                    Color color = actor.getColor();
                    batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f7);
                    drawIcon(n5, n5.icon, batch, f17, round);
                    batch.setColor(f4, f5, f6, f7);
                }
                if (n5.children.size > 0) {
                    drawExpandIcon(n5, getExpandIcon(n5, f17), batch, f16, y4 + y5 + Math.round((f12 - r2.getMinHeight()) / 2.0f));
                }
            } else {
                if (y5 < f10) {
                    return y5;
                }
                i4 = i6;
                i5 = i7;
                n5 = n6;
            }
            if (n5.expanded) {
                Array<N> array2 = n5.children;
                if (array2.size > 0) {
                    f13 = f17;
                    drawIcons(batch, f4, f5, f6, f7, n5, array2, f8 + this.indentSpacing, f9);
                    i6 = i4 + 1;
                    f14 = y5;
                    f17 = f13;
                }
            }
            f13 = f17;
            i6 = i4 + 1;
            f14 = y5;
            f17 = f13;
        }
        return f14;
    }

    protected void drawOver(N n4, Drawable drawable, Batch batch, float f4, float f5, float f6, float f7) {
        drawable.draw(batch, f4, f5, f6, f7);
    }

    protected void drawSelection(N n4, Drawable drawable, Batch batch, float f4, float f5, float f6, float f7) {
        drawable.draw(batch, f4, f5, f6, f7);
    }

    public void expandAll() {
        expandAll(this.rootNodes);
    }

    public void findExpandedValues(Array<V> array) {
        findExpandedValues(this.rootNodes, array);
    }

    @Null
    public N findNode(V v4) {
        if (v4 != null) {
            return (N) findNode(this.rootNodes, v4);
        }
        throw new IllegalArgumentException(Application.s("ಓ"));
    }

    public ClickListener getClickListener() {
        return this.clickListener;
    }

    protected Drawable getExpandIcon(N n4, float f4) {
        if (n4 == this.overNode && Gdx.app.getType() == Application.ApplicationType.Desktop && (!this.selection.getMultiple() || (!UIUtils.ctrl() && !UIUtils.shift()))) {
            float x4 = screenToLocalCoordinates(tmp.set(Gdx.input.getX(), 0.0f)).f8838x + getX();
            if (x4 >= 0.0f && x4 < f4) {
                Drawable drawable = n4.expanded ? this.style.minusOver : this.style.plusOver;
                if (drawable != null) {
                    return drawable;
                }
            }
        }
        return n4.expanded ? this.style.minus : this.style.plus;
    }

    public float getIndentSpacing() {
        return this.indentSpacing;
    }

    @Null
    public N getNodeAt(float f4) {
        this.foundNode = null;
        getNodeAt(this.rootNodes, f4, getHeight());
        try {
            return this.foundNode;
        } finally {
            this.foundNode = null;
        }
    }

    @Deprecated
    public Array<N> getNodes() {
        return this.rootNodes;
    }

    @Null
    public N getOverNode() {
        return this.overNode;
    }

    @Null
    public V getOverValue() {
        N n4 = this.overNode;
        if (n4 == null) {
            return null;
        }
        return (V) n4.getValue();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefWidth;
    }

    public Array<N> getRootNodes() {
        return this.rootNodes;
    }

    @Null
    public N getSelectedNode() {
        return this.selection.first();
    }

    @Null
    public V getSelectedValue() {
        N first = this.selection.first();
        if (first == null) {
            return null;
        }
        return (V) first.getValue();
    }

    public Selection<N> getSelection() {
        return this.selection;
    }

    public TreeStyle getStyle() {
        return this.style;
    }

    public float getYSpacing() {
        return this.ySpacing;
    }

    public void insert(int i4, N n4) {
        int countActors;
        N n5 = n4.parent;
        if (n5 != null) {
            n5.remove(n4);
            n4.parent = null;
        } else {
            int indexOf = this.rootNodes.indexOf(n4, true);
            if (indexOf != -1) {
                if (indexOf == i4) {
                    return;
                }
                if (indexOf < i4) {
                    i4--;
                }
                this.rootNodes.removeIndex(indexOf);
                int zIndex = n4.actor.getZIndex();
                if (zIndex != -1) {
                    n4.removeFromTree(this, zIndex);
                }
            }
        }
        this.rootNodes.insert(i4, n4);
        if (i4 == 0) {
            countActors = 0;
        } else {
            Array<N> array = this.rootNodes;
            if (i4 < array.size - 1) {
                countActors = array.get(i4 + 1).actor.getZIndex();
            } else {
                N n6 = array.get(i4 - 1);
                countActors = n6.countActors() + n6.actor.getZIndex();
            }
        }
        n4.addToTree(this, countActors);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        super.invalidate();
        this.sizeInvalid = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        if (this.sizeInvalid) {
            computeSize();
        }
        layout(this.rootNodes, this.paddingLeft, getHeight() - (this.ySpacing / 2.0f), plusMinusWidth());
    }

    public void remove(N n4) {
        int zIndex;
        N n5 = n4.parent;
        if (n5 != null) {
            n5.remove(n4);
        } else if (this.rootNodes.removeValue(n4, true) && (zIndex = n4.actor.getZIndex()) != -1) {
            n4.removeFromTree(this, zIndex);
        }
    }

    public void restoreExpandedValues(Array<V> array) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            N findNode = findNode(array.get(i5));
            if (findNode != null) {
                findNode.setExpanded(true);
                findNode.expandTo();
            }
        }
    }

    void selectNodes(Array<N> array, float f4, float f5) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            N n4 = array.get(i5);
            if (n4.actor.getY() < f4) {
                return;
            }
            if (n4.isSelectable()) {
                if (n4.actor.getY() <= f5) {
                    this.selection.add(n4);
                }
                if (n4.expanded) {
                    selectNodes(n4.children, f4, f5);
                }
            }
        }
    }

    public void setIconSpacing(float f4, float f5) {
        this.iconSpacingLeft = f4;
        this.iconSpacingRight = f5;
    }

    public void setIndentSpacing(float f4) {
        this.indentSpacing = f4;
    }

    public void setOverNode(@Null N n4) {
        this.overNode = n4;
    }

    public void setPadding(float f4) {
        this.paddingLeft = f4;
        this.paddingRight = f4;
    }

    public void setPadding(float f4, float f5) {
        this.paddingLeft = f4;
        this.paddingRight = f5;
    }

    public void setStyle(TreeStyle treeStyle) {
        this.style = treeStyle;
        if (this.indentSpacing == 0.0f) {
            this.indentSpacing = plusMinusWidth();
        }
    }

    public void setYSpacing(float f4) {
        this.ySpacing = f4;
    }

    public void updateRootNodes() {
        int i4 = this.rootNodes.size;
        for (int i5 = 0; i5 < i4; i5++) {
            N n4 = this.rootNodes.get(i5);
            int zIndex = n4.actor.getZIndex();
            if (zIndex != -1) {
                n4.removeFromTree(this, zIndex);
            }
        }
        int i6 = this.rootNodes.size;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += this.rootNodes.get(i8).addToTree(this, i7);
        }
    }
}
