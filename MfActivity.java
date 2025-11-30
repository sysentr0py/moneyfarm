package com.moneyfarm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.splashscreen.SplashScreen;
import com.moneyfarm.sections.splash.AnimatedSplashActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfActivity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/MfActivity;", "Lcom/moneyfarm/MfAbsActivity;", "<init>", "()V", "activityResultCode", "", "Ljava/lang/Integer;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onNewIntent", "intent", "Landroid/content/Intent;", "mResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "handleRouteToExternalUri", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class MfActivity extends MfAbsActivity {
    public static final int $stable = 8;
    private Integer activityResultCode;
    private final ActivityResultLauncher<Intent> mResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.MfActivity$$ExternalSyntheticLambda0
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            MfActivity.mResultLauncher$lambda$1(MfActivity.this, (ActivityResult) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        SplashScreen.INSTANCE.installSplashScreen(this);
        super.onCreate(savedInstanceState);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        boolean isTaskRoot = isTaskRoot();
        boolean handleRouteToExternalUri = handleRouteToExternalUri(getIntent());
        super.onResume();
        if (!handleRouteToExternalUri && isTaskRoot) {
            AnimatedSplashActivity.INSTANCE.launch(this, true, this.activityResultCode);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.moneyfarm.MfActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MfActivity.this.finish();
                }
            }, 1000L);
        }
        if (handleRouteToExternalUri || isTaskRoot) {
            return;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        handleRouteToExternalUri(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mResultLauncher$lambda$1(MfActivity mfActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        mfActivity.activityResultCode = Integer.valueOf(result.getResultCode());
    }

    private final boolean handleRouteToExternalUri(Intent intent) {
        synchronized (this) {
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (getAppRouter().canHandleDeepLink(data.toString(), true)) {
                        return false;
                    }
                    try {
                        ActivityResultLauncher<Intent> activityResultLauncher = this.mResultLauncher;
                        Intent data2 = new Intent("android.intent.action.VIEW").setData(data);
                        Intrinsics.checkNotNullExpressionValue(data2, "setData(...)");
                        activityResultLauncher.launch(data2);
                    } catch (Exception unused) {
                    }
                    intent.setData(null);
                    return true;
                }
            }
            return false;
        }
    }
}
