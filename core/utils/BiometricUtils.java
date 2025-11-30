package com.moneyfarm.core.utils;

import android.content.Context;
import android.content.DialogInterface;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BiometricUtils.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\fJ.\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/core/utils/BiometricUtils;", "", "<init>", "()V", "prompt", "Landroidx/biometric/BiometricPrompt;", "isHardwareAvailable", "", "context", "Landroid/content/Context;", "hasEnrolledBiometricData", "showNotEnrolledBiometricDataAlert", "", "cancelAuthentication", "authenticate", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "alertTitle", "", "alertSubtitle", "alertCancel", "callback", "Lcom/moneyfarm/core/utils/BiometricUtils$AuthenticationCallback;", "Companion", "AuthenticationCallback", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BiometricUtils {
    public static final long SHOW_ERROR_MILLIS = 2000;
    private BiometricPrompt prompt;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: BiometricUtils.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u001a\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/utils/BiometricUtils$AuthenticationCallback;", "", "onAuthenticationSucceeded", "", "onAuthenticationFailed", "onAuthenticationError", "errorCode", "", "errString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface AuthenticationCallback {
        void onAuthenticationError(int errorCode, CharSequence errString);

        void onAuthenticationFailed();

        void onAuthenticationSucceeded();
    }

    /* compiled from: BiometricUtils.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/core/utils/BiometricUtils$Companion;", "", "<init>", "()V", "SHOW_ERROR_MILLIS", "", "withAuthenticators", "", "getWithAuthenticators", "()I", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getWithAuthenticators() {
            return 255;
        }

        private Companion() {
        }
    }

    public final boolean isHardwareAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int canAuthenticate = BiometricManager.from(context).canAuthenticate(INSTANCE.getWithAuthenticators());
        return (canAuthenticate == 1 || canAuthenticate == 12) ? false : true;
    }

    public final boolean hasEnrolledBiometricData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return BiometricManager.from(context).canAuthenticate(INSTANCE.getWithAuthenticators()) != 11;
    }

    public final void showNotEnrolledBiometricDataAlert(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13090getBiometricNoDataTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13088getBiometricNoDataMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13089getBiometricNoDataOpenSettingsJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.BiometricUtils$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                BiometricUtils.showNotEnrolledBiometricDataAlert$lambda$0(context, dialogInterface, i);
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNotEnrolledBiometricDataAlert$lambda$0(Context context, DialogInterface dialogInterface, int i) {
        CommonUtils.INSTANCE.startSettingsActivity(context);
    }

    public final void cancelAuthentication() {
        BiometricPrompt biometricPrompt = this.prompt;
        if (biometricPrompt != null) {
            biometricPrompt.cancelAuthentication();
        }
        this.prompt = null;
    }

    public final void authenticate(Fragment fragment, String alertTitle, String alertSubtitle, String alertCancel, final AuthenticationCallback callback) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertSubtitle, "alertSubtitle");
        Intrinsics.checkNotNullParameter(alertCancel, "alertCancel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (fragment.isAdded() && (activity = fragment.getActivity()) != null) {
            BiometricPrompt biometricPrompt = this.prompt;
            if (biometricPrompt == null) {
                biometricPrompt = new BiometricPrompt(fragment, ContextCompat.getMainExecutor(activity), new BiometricPrompt.AuthenticationCallback() { // from class: com.moneyfarm.core.utils.BiometricUtils$authenticate$1$1
                    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
                    public void onAuthenticationError(int errorCode, CharSequence errString) {
                        Intrinsics.checkNotNullParameter(errString, "errString");
                        super.onAuthenticationError(errorCode, errString);
                        BiometricUtils.AuthenticationCallback.this.onAuthenticationError(errorCode, errString);
                    }

                    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
                    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        super.onAuthenticationSucceeded(result);
                        BiometricUtils.AuthenticationCallback.this.onAuthenticationSucceeded();
                    }

                    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
                    public void onAuthenticationFailed() {
                        super.onAuthenticationFailed();
                        BiometricUtils.AuthenticationCallback.this.onAuthenticationFailed();
                    }
                });
            }
            biometricPrompt.authenticate(new BiometricPrompt.PromptInfo.Builder().setTitle(alertTitle).setSubtitle(alertSubtitle).setNegativeButtonText(alertCancel).build());
            this.prompt = biometricPrompt;
        }
    }
}
