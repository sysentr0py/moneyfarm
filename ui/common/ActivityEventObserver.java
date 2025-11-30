package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfViewModel;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityEventObserver.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/common/ActivityEventObserver;", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/MfViewModel$ActivityEvent;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/MfAbsFragment;", "<init>", "(Lcom/moneyfarm/MfAbsFragment;)V", "onChanged", "", "value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ActivityEventObserver implements Observer<MfViewModel.ActivityEvent> {
    public static final int $stable = 8;
    private final MfAbsFragment fragment;

    public ActivityEventObserver(MfAbsFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(MfViewModel.ActivityEvent value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof MfViewModel.ActivityEvent.FinishActivity)) {
            throw new NoWhenBranchMatchedException();
        }
        this.fragment.finishActivity();
    }
}
