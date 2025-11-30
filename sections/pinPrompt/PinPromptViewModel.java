package com.moneyfarm.sections.pinPrompt;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PinPromptViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J\u0006\u0010)\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010 \u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b!\u0010\u0019¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/pinPrompt/PinPromptViewModel;", "Lcom/moneyfarm/MfViewModel;", "authorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "biometricUtils", "Lcom/moneyfarm/core/utils/BiometricUtils;", "<init>", "(Lcom/moneyfarm/sections/signup/AuthorizationViewModel;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/utils/BiometricUtils;)V", "biometricsAvailable", "", "getBiometricsAvailable$annotations", "()V", "getBiometricsAvailable", "()Z", "setBiometricsAvailable", "(Z)V", "pinPromptIllustration", "", "getPinPromptIllustration", "()I", "pinPromptTitle", "", "getPinPromptTitle", "()Ljava/lang/String;", "pinPromptHeaderTitle", "getPinPromptHeaderTitle", "pinPromptHeaderMarkdown", "getPinPromptHeaderMarkdown", "pinPromptCtaCreate", "getPinPromptCtaCreate", "pinPromptCtaSkip", "getPinPromptCtaSkip", "checkForBiometrics", "", "context", "Landroid/content/Context;", "disablePromptForPasscodeSetup", "onPinCreation", "onPinCreationSkipped", "shouldPromptForNotificationsPermission", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PinPromptViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AuthorizationViewModel authorizationViewModel;
    private final BiometricUtils biometricUtils;
    private boolean biometricsAvailable;
    private final Trackers trackers;

    public static /* synthetic */ void getBiometricsAvailable$annotations() {
    }

    public PinPromptViewModel(AuthorizationViewModel authorizationViewModel, Trackers trackers, BiometricUtils biometricUtils) {
        Intrinsics.checkNotNullParameter(authorizationViewModel, "authorizationViewModel");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(biometricUtils, "biometricUtils");
        this.authorizationViewModel = authorizationViewModel;
        this.trackers = trackers;
        this.biometricUtils = biometricUtils;
    }

    public final boolean getBiometricsAvailable() {
        return this.biometricsAvailable;
    }

    public final void setBiometricsAvailable(boolean z) {
        this.biometricsAvailable = z;
    }

    public final int getPinPromptIllustration() {
        return this.biometricsAvailable ? R.drawable.illustration_mfa_biometric : R.drawable.illustration_mfa_pin;
    }

    public final String getPinPromptTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.biometricsAvailable ? MfSSmithersKey.INSTANCE.m16996getSetupPromptPinBiometricsTitleJxLJQgU() : MfSSmithersKey.INSTANCE.m17001getSetupPromptPinPinOnlyTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getPinPromptHeaderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.biometricsAvailable ? MfSSmithersKey.INSTANCE.m16995getSetupPromptPinBiometricsHeaderTitleJxLJQgU() : MfSSmithersKey.INSTANCE.m17000getSetupPromptPinPinOnlyHeaderTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getPinPromptHeaderMarkdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.biometricsAvailable ? MfSSmithersKey.INSTANCE.m16994getSetupPromptPinBiometricsHeaderMarkdownJxLJQgU() : MfSSmithersKey.INSTANCE.m16999getSetupPromptPinPinOnlyHeaderMarkdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getPinPromptCtaCreate() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.biometricsAvailable ? MfSSmithersKey.INSTANCE.m16992getSetupPromptPinBiometricsCtaContinueJxLJQgU() : MfSSmithersKey.INSTANCE.m16997getSetupPromptPinPinOnlyCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    public final String getPinPromptCtaSkip() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.biometricsAvailable ? MfSSmithersKey.INSTANCE.m16993getSetupPromptPinBiometricsCtaSkipJxLJQgU() : MfSSmithersKey.INSTANCE.m16998getSetupPromptPinPinOnlyCtaSkipJxLJQgU(), new MfSParam[0]);
    }

    public final void checkForBiometrics(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.biometricsAvailable = this.biometricUtils.isHardwareAvailable(context) && this.biometricUtils.hasEnrolledBiometricData(context);
    }

    public final void disablePromptForPasscodeSetup() {
        this.authorizationViewModel.disablePromptForPasscodeSetup();
    }

    public final void onPinCreation() {
        this.trackers.trackEvent(new TrackableEvent.PasscodeSetupPromptConfirmed());
    }

    public final void onPinCreationSkipped() {
        this.trackers.trackEvent(new TrackableEvent.PasscodeSetupPromptSkipped());
    }

    public final boolean shouldPromptForNotificationsPermission() {
        return this.authorizationViewModel.shouldPromptForNotificationsPermission();
    }
}
