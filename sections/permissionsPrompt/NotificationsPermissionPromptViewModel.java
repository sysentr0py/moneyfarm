package com.moneyfarm.sections.permissionsPrompt;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationsPermissionPromptViewModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "Lcom/moneyfarm/MfViewModel;", "authorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/sections/signup/AuthorizationViewModel;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "promptIllustration", "", "getPromptIllustration", "()I", "promptTitle", "", "getPromptTitle", "()Ljava/lang/String;", "promptHeaderTitle", "getPromptHeaderTitle", "promptHeaderMarkdown", "getPromptHeaderMarkdown", "promptCtaCreate", "getPromptCtaCreate", "promptCtaSkip", "getPromptCtaSkip", "disablePromptForNotificationsPermission", "", "onNotificationsPermissionConfirmed", "onNotificationsPermissionSkipped", "onNotificationsPermissionGranted", "onNotificationsPermissionDenied", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class NotificationsPermissionPromptViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AuthorizationViewModel authorizationViewModel;
    private final Trackers trackers;

    public NotificationsPermissionPromptViewModel(AuthorizationViewModel authorizationViewModel, Trackers trackers) {
        Intrinsics.checkNotNullParameter(authorizationViewModel, "authorizationViewModel");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.authorizationViewModel = authorizationViewModel;
        this.trackers = trackers;
    }

    public final int getPromptIllustration() {
        return R.drawable.illustration_mfa_push_notifications;
    }

    public final String getPromptTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16991getSetupPromptNotificationsTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getPromptHeaderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16990getSetupPromptNotificationsHeaderTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getPromptHeaderMarkdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16989getSetupPromptNotificationsHeaderMarkdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getPromptCtaCreate() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16987getSetupPromptNotificationsCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    public final String getPromptCtaSkip() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16988getSetupPromptNotificationsCtaSkipJxLJQgU(), new MfSParam[0]);
    }

    public final void disablePromptForNotificationsPermission() {
        this.authorizationViewModel.disablePromptForNotificationsPermission();
    }

    public final void onNotificationsPermissionConfirmed() {
        this.trackers.trackEvent(new TrackableEvent.NotificationsPermissionPromptConfirmed());
    }

    public final void onNotificationsPermissionSkipped() {
        this.trackers.trackEvent(new TrackableEvent.NotificationsPermissionPromptSkipped());
    }

    public final void onNotificationsPermissionGranted() {
        this.trackers.trackEvent(new TrackableEvent.NotificationsPermissionGranted());
    }

    public final void onNotificationsPermissionDenied() {
        this.trackers.trackEvent(new TrackableEvent.NotificationsPermissionDenied());
    }
}
