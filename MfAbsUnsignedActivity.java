package com.moneyfarm;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.splash.SplashUpdateActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfAbsUnsignedActivity.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0007\u001a\u00020\bH ¢\u0006\u0002\b\tJ\b\u0010\n\u001a\u00020\bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/MfAbsUnsignedActivity;", "Lcom/moneyfarm/MfAbsActivity;", "<init>", "()V", "mResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "create", "", "create$app_playStoreRelease", "onUpdateCopies", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public abstract class MfAbsUnsignedActivity extends MfAbsActivity {
    public static final int $stable = 8;
    private ActivityResultLauncher<Intent> mResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.MfAbsUnsignedActivity$$ExternalSyntheticLambda0
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            MfAbsUnsignedActivity.mResultLauncher$lambda$0(MfAbsUnsignedActivity.this, (ActivityResult) obj);
        }
    });

    public abstract void create$app_playStoreRelease();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mResultLauncher$lambda$0(MfAbsUnsignedActivity mfAbsUnsignedActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            mfAbsUnsignedActivity.create$app_playStoreRelease();
        }
    }

    public void onUpdateCopies() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.moneyfarm.MfApplication");
        if (((MfApplication) applicationContext).reloadAppTimeExpired()) {
            SplashUpdateActivity.INSTANCE.launchForResult(this, this.mResultLauncher);
        } else {
            MfAbsActivity.updateCopies$default(this, null, 1, null);
        }
    }
}
