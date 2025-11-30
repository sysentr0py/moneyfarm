package com.moneyfarm.showcase;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.R;
import com.moneyfarm.showcase.fragments.WizardShowcaseComponentsFragment;
import kotlin.Metadata;

/* compiled from: WizardShowcaseActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\u0006J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "create", "", "create$app_playStoreRelease", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardShowcaseActivity extends MfAbsUnsignedActivity {
    public static final int $stable = 8;

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, new WizardShowcaseComponentsFragment()).commit();
    }
}
