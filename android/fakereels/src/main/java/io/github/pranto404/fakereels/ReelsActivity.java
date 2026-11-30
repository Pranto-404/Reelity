package io.github.pranto404.fakereels;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/**
 * Stands in for TikTok's video feed: a full-screen container with the id TikTok's pager uses
 * (view_pager_layout_wrapper), so the reel detector sees "a reel viewer fills the screen".
 */
public class ReelsActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout pager = new FrameLayout(this);
        pager.setId(R.id.view_pager_layout_wrapper);
        pager.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_YES);
        pager.setBackgroundColor(Color.rgb(120, 60, 200));
        TextView label = new TextView(this);
        label.setText("FAKE REELS");
        label.setTextSize(32);
        label.setTextColor(Color.WHITE);
        pager.addView(label);
        setContentView(pager);
    }
}
