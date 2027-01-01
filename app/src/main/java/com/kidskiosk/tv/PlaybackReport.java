package com.kidskiosk.tv;

import android.content.Context;
import android.content.Intent;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Arrays;
import java.util.List;

/** What the page's player is doing, passed on to the Tablet Control launcher. */
final class PlaybackReport {

    static final PlaybackReport NONE = new PlaybackReport("", "none");

    private static final String LAUNCHER = "com.moate.tabletcontrol";
    private static final String ACTION = LAUNCHER + ".PLAYBACK";
    private static final List<String> STATES = Arrays.asList("playing", "paused", "ended", "none");
    private static final int MAX_ID_LENGTH = 100;

    final String id;
    final String state;

    private PlaybackReport(String id, String state) {
        this.id = id;
        this.state = state;
    }

    /** Null for anything that isn't the shape the page is meant to send. */
    static PlaybackReport parse(String json) {
        if (json == null) return null;
        try {
            JSONObject o = new JSONObject(json);
            String id = o.getString("id");
            String state = o.getString("state");
            if (id.isEmpty() || id.length() > MAX_ID_LENGTH || !STATES.contains(state)) return null;
            return new PlaybackReport(id, state);
        } catch (JSONException e) {
            return null;
        }
    }

    void send(Context context) {
        context.sendBroadcast(new Intent(ACTION)
                .setClassName(LAUNCHER, LAUNCHER + ".VideoHold$Receiver")
                .addFlags(Intent.FLAG_RECEIVER_FOREGROUND)
                .putExtra("id", id)
                .putExtra("state", state));
    }
}
