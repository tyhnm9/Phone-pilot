package com.phonepilot.app;

import android.view.View;

public class ActionController {
        private boolean armed = false;

    public void start() {
        armed = true;
    }

    public void stop() {
        armed = false;
    }

    public boolean isArmed() {
        return armed;
    }

    private boolean consumeAction() {
        if (!armed) {
            return false;
        }

        armed = false;
        return true;
    }
    public boolean tap(View target) {
        PilotAccessibilityService service =
            PilotAccessibilityService.getInstance();

        if (service == null || target == null
                || !target.isShown()
                || !target.hasWindowFocus()
                || target.getWidth() <= 0
                || target.getHeight() <= 0) {
            return false;
        }
        if (!consumeAction()) {
            return false;
        }
        int[] location = new int[2];
        target.getLocationOnScreen(location);

        float x = location[0] + target.getWidth() / 2f;
        float y = location[1] + target.getHeight() / 2f;

        service.tap(x, y);
        return true;
    }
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
        if (!consumeAction()) {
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
