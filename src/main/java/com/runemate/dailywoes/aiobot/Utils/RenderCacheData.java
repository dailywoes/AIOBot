package com.runemate.dailywoes.aiobot.Utils;

import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;
import javafx.scene.control.Label;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class RenderCacheData implements ObservableMap<Integer, Label> {

    private final ObservableMap<Integer, Label> delegate = FXCollections.observableHashMap();

    @Override
    public void addListener(final MapChangeListener<? super Integer, ? super Label> mapChangeListener) {
        delegate.addListener(mapChangeListener);
    }

    @Override
    public void removeListener(final MapChangeListener<? super Integer, ? super Label> mapChangeListener) {
        delegate.removeListener(mapChangeListener);
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public boolean isEmpty() {
        return delegate.isEmpty();
    }

    @Override
    public boolean containsKey(final Object key) {
        return delegate.containsKey(key);
    }

    @Override
    public boolean containsValue(final Object value) {
        return delegate.containsValue(value);
    }

    @Override
    public Label get(final Object key) {
        return delegate.get(key);
    }

    @Nullable
    @Override
    public Label put(final Integer key, final Label value) {
        return delegate.put(key, value);
    }

    @Override
    public Label remove(final Object key) {
        return delegate.remove(key);
    }

    @Override
    public void putAll(@NotNull final Map<? extends Integer, ? extends Label> m) {
        delegate.putAll(m);
    }

    @Override
    public void clear() {
        delegate.clear();
    }

    @NotNull
    @Override
    public Set<Integer> keySet() {
        return delegate.keySet();
    }

    @NotNull
    @Override
    public Collection<Label> values() {
        return delegate.values();
    }

    @NotNull
    @Override
    public Set<Entry<Integer, Label>> entrySet() {
        return delegate.entrySet();
    }

    @Override
    public void addListener(final InvalidationListener invalidationListener) {
        delegate.addListener(invalidationListener);
    }

    @Override
    public void removeListener(final InvalidationListener invalidationListener) {
        delegate.removeListener(invalidationListener);
    }
}
