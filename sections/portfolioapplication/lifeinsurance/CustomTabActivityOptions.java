package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomTabActivityOptions.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/CustomTabActivityOptions;", "Landroidx/core/app/ActivityOptionsCompat;", "intent", "Landroidx/browser/customtabs/CustomTabsIntent;", "<init>", "(Landroidx/browser/customtabs/CustomTabsIntent;)V", "toBundle", "Landroid/os/Bundle;", "Lorg/jspecify/annotations/Nullable;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CustomTabActivityOptions extends ActivityOptionsCompat {
    public static final int $stable = 8;
    private final CustomTabsIntent intent;

    public CustomTabActivityOptions(CustomTabsIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.intent = intent;
    }

    @Override // androidx.core.app.ActivityOptionsCompat
    public Bundle toBundle() {
        return this.intent.startAnimationBundle;
    }
}
