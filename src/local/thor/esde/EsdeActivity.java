package local.thor.esde;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.Display;

/**
 * "ES-DE" icon for the Google home screen. It does what the Home button does: opens the chosen
 * home app (Mjolnir), which puts ES-DE on the top screen and ES-DE Companion on the bottom one.
 * Opening ES-DE's own icon would only change the top screen.
 */
public class EsdeActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Intent home = new Intent(Intent.ACTION_MAIN)
                .addCategory(Intent.CATEGORY_HOME)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            ActivityOptions opts = ActivityOptions.makeBasic();
            opts.setLaunchDisplayId(Display.DEFAULT_DISPLAY);
            startActivity(home, opts.toBundle());
        } catch (Exception e) {
            startActivity(home);
        }
        finish();
    }
}
