package io.github.pranto404.fakereels;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

/** A plain screen standing in for a reel feed in the emulator test. */
public class FakeReelsActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView view = new TextView(this);
        view.setText("FAKE REEL FEED");
        view.setTextSize(32);
        setContentView(view);
    }
}
