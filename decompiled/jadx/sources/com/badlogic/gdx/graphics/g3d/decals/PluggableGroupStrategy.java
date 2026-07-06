package com.badlogic.gdx.graphics.g3d.decals;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.IntMap;

/* loaded from: classes.dex */
public abstract class PluggableGroupStrategy implements GroupStrategy {
    private IntMap<GroupPlug> plugs = new IntMap<>();

    @Override // com.badlogic.gdx.graphics.g3d.decals.GroupStrategy
    public void afterGroup(int i4) {
        this.plugs.get(i4).afterGroup();
    }

    @Override // com.badlogic.gdx.graphics.g3d.decals.GroupStrategy
    public void beforeGroup(int i4, Array<Decal> array) {
        this.plugs.get(i4).beforeGroup(array);
    }

    public void plugIn(GroupPlug groupPlug, int i4) {
        this.plugs.put(i4, groupPlug);
    }

    public GroupPlug unPlug(int i4) {
        return this.plugs.remove(i4);
    }
}
