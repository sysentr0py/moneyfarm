package com.moneyfarm.sections.pension.add;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.add.FindCheckTransferResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FindCheckTransferContract.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/pension/add/FindCheckTransferContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "Landroid/os/Bundle;", "Lcom/moneyfarm/sections/pension/add/FindCheckTransferResult;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "input", "parseResult", "resultCode", "", "intent", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FindCheckTransferContract extends ActivityResultContract<Bundle, FindCheckTransferResult> {
    public static final String EXTRA_SHOULD_CLOSE_PARENT = "should_close_parent";
    public static final int $stable = 8;

    @Override // androidx.activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, Bundle input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent(context, (Class<?>) AddPensionActivity.class);
        intent.putExtras(input);
        return intent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.activity.result.contract.ActivityResultContract
    public FindCheckTransferResult parseResult(int resultCode, Intent intent) {
        if (resultCode == -1) {
            if (intent != null && intent.getBooleanExtra(EXTRA_SHOULD_CLOSE_PARENT, false)) {
                return FindCheckTransferResult.Success.INSTANCE;
            }
            return FindCheckTransferResult.Cancelled.INSTANCE;
        }
        return FindCheckTransferResult.Cancelled.INSTANCE;
    }
}
