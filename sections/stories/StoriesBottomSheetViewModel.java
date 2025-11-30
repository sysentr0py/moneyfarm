package com.moneyfarm.sections.stories;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.stories.IStoriesContentTracking;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoriesBottomSheetViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0018J\u0018\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u0018J\u0006\u0010\"\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesBottomSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "_data", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "data", "getData", "()Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "tracking", "Lcom/moneyfarm/sections/stories/StoriesContentTracking;", "hintPrevLabel", "", "getHintPrevLabel", "()Ljava/lang/String;", "hintNextLabel", "getHintNextLabel", "setData", "", "isHintEnabled", "", "disableHint", "navigateTo", "context", "Landroid/content/Context;", "route", "Lcom/moneyfarm/router/AppRoute;", "trackNext", "trackPrev", "trackStep", AnalyticsPropertyKeys.STEP, "", "trackCta", "cta", "Lcom/moneyfarm/sections/stories/IStoriesContentTracking$CTA;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesBottomSheetViewModel extends ViewModel {
    public static final int $stable = 8;
    private StoriesContentUIModel _data;
    private final AppRouter appRouter;
    private final PreferencesManager preferencesManager;
    private final Trackers trackers;
    private StoriesContentTracking tracking;

    public StoriesBottomSheetViewModel(AppRouter appRouter, PreferencesManager preferencesManager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.appRouter = appRouter;
        this.preferencesManager = preferencesManager;
        this.trackers = trackers;
    }

    public final StoriesContentUIModel getData() {
        StoriesContentUIModel storiesContentUIModel = this._data;
        if (storiesContentUIModel != null) {
            return storiesContentUIModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_data");
        return null;
    }

    public final String getHintPrevLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17172getStoryHintTapPreviousJxLJQgU(), new MfSParam[0]);
    }

    public final String getHintNextLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17171getStoryHintTapNextJxLJQgU(), new MfSParam[0]);
    }

    public final void setData(StoriesContentUIModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._data = data;
        this.tracking = new StoriesContentTracking(data.getStoryId(), this.trackers);
    }

    public final boolean isHintEnabled() {
        return this.preferencesManager.shouldShowStoryHint();
    }

    public final void disableHint() {
        this.preferencesManager.setStoryHintDismissed();
    }

    public final void navigateTo(Context context, AppRoute route) {
        Intrinsics.checkNotNullParameter(route, "route");
        AppRouter.navigateTo$default(this.appRouter, context, route, false, 4, null);
    }

    public final void trackNext() {
        StoriesContentTracking storiesContentTracking = this.tracking;
        if (storiesContentTracking == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracking");
            storiesContentTracking = null;
        }
        storiesContentTracking.onNext();
    }

    public final void trackPrev() {
        StoriesContentTracking storiesContentTracking = this.tracking;
        if (storiesContentTracking == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracking");
            storiesContentTracking = null;
        }
        storiesContentTracking.onPrev();
    }

    public final void trackStep(int step) {
        StoriesContentTracking storiesContentTracking = this.tracking;
        if (storiesContentTracking == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracking");
            storiesContentTracking = null;
        }
        storiesContentTracking.onStep(step);
    }

    public final void trackCta(IStoriesContentTracking.CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        StoriesContentTracking storiesContentTracking = this.tracking;
        if (storiesContentTracking == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracking");
            storiesContentTracking = null;
        }
        storiesContentTracking.onCta(cta);
    }
}
