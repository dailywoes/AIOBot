package com.runemate.dailywoes.aiobot.Utils;

import java.util.*;
import java.util.concurrent.*;

public interface OverlayRenderSource {

    Collection<RenderTarget> renderables();

    Collection<String> texts();
}