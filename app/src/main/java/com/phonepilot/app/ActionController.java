package com.phonepilot.app;

import android.view.View;

public class ActionController {

    public boolean scrollUp(View area) {
        return scroll(area, true);
    }

    public boolean scrollDown(View area) {
        return scroll(area, false);
    }

    private boolean scroll(View area, boolean up) {
        PilotAccessibilityService service =
            PilotAccessibilityService.getInstance();

        if (service == null || area == null
                || !area.isShown()
                || !area.hasWindowFocus()
                || area.getHeight() <= 0) {
            return false;
        }

        int[] location = new int[2];
        area.getLocationOnScreen(location);

        float x = location[0] + area.getWidth() / 2f;
        float top = location[1] + area.getHeight() * 0.2f;
        float bottom = location[1] + area.getHeight() * 0.8f;

        if (up) {
            service.swipe(x, bottom, x, top);
        } else {
            service.swipe(x, top, x, bottom);
        }

        return true;
    }
}
