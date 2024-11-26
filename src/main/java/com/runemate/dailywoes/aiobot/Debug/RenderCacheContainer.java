package com.runemate.dailywoes.aiobot.Debug;

import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;
import javafx.scene.layout.VBox;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class RenderCacheContainer implements ObservableMap<Integer, VBox> {

    private final ObservableMap<Integer, VBox> delegate = FXCollections.observableHashMap();

    @Override
    public void addListener(final MapChangeListener<? super Integer, ? super VBox> mapChangeListener) {
        delegate.addListener(mapChangeListener);
    }

    @Override
    public void removeListener(final MapChangeListener<? super Integer, ? super VBox> mapChangeListener) {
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
    public VBox get(final Object key) {
        return delegate.get(key);
    }

    @Nullable
    @Override
    public VBox put(final Integer key, final VBox value) {
        return delegate.put(key, value);
    }

    @Override
    public VBox remove(final Object key) {
        return delegate.remove(key);
    }

    @Override
    public void putAll(@NotNull final Map<? extends Integer, ? extends VBox> m) {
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
    public Collection<VBox> values() {
        return delegate.values();
    }

    @NotNull
    @Override
    public Set<Entry<Integer, VBox>> entrySet() {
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
