package com.runemate.dailywoes.aiobot.Debug;

import java.util.*;

public interface OverlayRenderSource {

    Collection<RenderTarget> renderables();

    Collection<String> texts();
}