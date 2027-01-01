package com.kidskiosk.tv;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class PlaybackReportTest {
    @Test
    public void readsWhatThePageSends() {
        PlaybackReport r = PlaybackReport.parse("{\"id\":\"tt3121722:1:2\",\"state\":\"playing\"}");
        assertEquals("tt3121722:1:2", r.id);
        assertEquals("playing", r.state);
    }

    @Test
    public void ignoresAnythingElse() {
        assertNull(PlaybackReport.parse(null));
        assertNull(PlaybackReport.parse("playing"));
        assertNull(PlaybackReport.parse("{\"id\":\"a\"}"));
        assertNull(PlaybackReport.parse("{\"id\":\"\",\"state\":\"playing\"}"));
        assertNull(PlaybackReport.parse("{\"id\":\"a\",\"state\":\"dancing\"}"));
    }
}
