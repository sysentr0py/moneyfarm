package com.moneyfarm.sections.account.security;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenPasscodeBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PassCodeActivity.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/moneyfarm/sections/account/security/PassCodeActivity$PassCodeFragment$authenticate$1$1", "Lcom/moneyfarm/core/utils/BiometricUtils$AuthenticationCallback;", "onAuthenticationSucceeded", "", "onAuthenticationFailed", "onAuthenticationError", "errorCode", "", "errString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PassCodeActivity$PassCodeFragment$authenticate$1$1 implements BiometricUtils.AuthenticationCallback {
    final /* synthetic */ String $alertCancel;
    final /* synthetic */ String $alertSubtitle;
    final /* synthetic */ String $alertTitle;
    final /* synthetic */ String $correctPin;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ View $view;
    final /* synthetic */ PassCodeActivity.PassCodeFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PassCodeActivity$PassCodeFragment$authenticate$1$1(PassCodeActivity.PassCodeFragment passCodeFragment, View view, String str, Handler handler, String str2, String str3, String str4) {
        this.this$0 = passCodeFragment;
        this.$view = view;
        this.$correctPin = str;
        this.$handler = handler;
        this.$alertTitle = str2;
        this.$alertSubtitle = str3;
        this.$alertCancel = str4;
    }

    @Override // com.moneyfarm.core.utils.BiometricUtils.AuthenticationCallback
    public void onAuthenticationSucceeded() {
        ScreenPasscodeBinding screenPasscodeBinding;
        ScreenPasscodeBinding screenPasscodeBinding2;
        screenPasscodeBinding = this.this$0.binding;
        ScreenPasscodeBinding screenPasscodeBinding3 = null;
        if (screenPasscodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPasscodeBinding = null;
        }
        screenPasscodeBinding.fingerprintHeader.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14894getPinProtectionBiometricTitleJxLJQgU(), new MfSParam[0]), 17);
        screenPasscodeBinding2 = this.this$0.binding;
        if (screenPasscodeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenPasscodeBinding3 = screenPasscodeBinding2;
        }
        ImageView imageView = screenPasscodeBinding3.fingerprintIcon;
        Context context = this.$view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, R.color.InterfaceFeedbackPositiveStrong));
        this.this$0.setCurrentPin(this.$correctPin);
    }

    @Override // com.moneyfarm.core.utils.BiometricUtils.AuthenticationCallback
    public void onAuthenticationFailed() {
        ScreenPasscodeBinding screenPasscodeBinding;
        ScreenPasscodeBinding screenPasscodeBinding2;
        screenPasscodeBinding = this.this$0.binding;
        ScreenPasscodeBinding screenPasscodeBinding3 = null;
        if (screenPasscodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPasscodeBinding = null;
        }
        screenPasscodeBinding.fingerprintHeader.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13091getBiometricScanFailedJxLJQgU(), new MfSParam[0]), 17);
        screenPasscodeBinding2 = this.this$0.binding;
        if (screenPasscodeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenPasscodeBinding3 = screenPasscodeBinding2;
        }
        ImageView imageView = screenPasscodeBinding3.fingerprintIcon;
        Context context = this.$view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, R.color.InterfaceFeedbackNegativeStrong));
        this.this$0.getMBiometricUtils$app_playStoreRelease().cancelAuthentication();
        final Handler handler = this.$handler;
        final PassCodeActivity.PassCodeFragment passCodeFragment = this.this$0;
        final View view = this.$view;
        final String str = this.$alertTitle;
        final String str2 = this.$alertSubtitle;
        final String str3 = this.$alertCancel;
        handler.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$authenticate$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PassCodeActivity$PassCodeFragment$authenticate$1$1.onAuthenticationFailed$lambda$1(PassCodeActivity.PassCodeFragment.this, view, handler, str, str2, str3, this);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAuthenticationFailed$lambda$1(final PassCodeActivity.PassCodeFragment passCodeFragment, View view, Handler handler, final String str, final String str2, final String str3, final PassCodeActivity$PassCodeFragment$authenticate$1$1 passCodeActivity$PassCodeFragment$authenticate$1$1) {
        ScreenPasscodeBinding screenPasscodeBinding;
        ScreenPasscodeBinding screenPasscodeBinding2;
        ScreenPasscodeBinding screenPasscodeBinding3;
        if (isNotAttached.isNotAttached(passCodeFragment.getActivity())) {
            return;
        }
        screenPasscodeBinding = passCodeFragment.binding;
        ScreenPasscodeBinding screenPasscodeBinding4 = null;
        if (screenPasscodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPasscodeBinding = null;
        }
        if (Intrinsics.areEqual(screenPasscodeBinding.fingerprintHeader.getSubtitle().toString(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13091getBiometricScanFailedJxLJQgU(), new MfSParam[0]))) {
            screenPasscodeBinding2 = passCodeFragment.binding;
            if (screenPasscodeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeBinding2 = null;
            }
            screenPasscodeBinding2.fingerprintHeader.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14894getPinProtectionBiometricTitleJxLJQgU(), new MfSParam[0]), 17);
            screenPasscodeBinding3 = passCodeFragment.binding;
            if (screenPasscodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeBinding4 = screenPasscodeBinding3;
            }
            ImageView imageView = screenPasscodeBinding4.fingerprintIcon;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, R.color.AccentTokenSecondaryRegular));
            handler.post(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$authenticate$1$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PassCodeActivity$PassCodeFragment$authenticate$1$1.onAuthenticationFailed$lambda$1$lambda$0(PassCodeActivity.PassCodeFragment.this, str, str2, str3, passCodeActivity$PassCodeFragment$authenticate$1$1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAuthenticationFailed$lambda$1$lambda$0(PassCodeActivity.PassCodeFragment passCodeFragment, String str, String str2, String str3, PassCodeActivity$PassCodeFragment$authenticate$1$1 passCodeActivity$PassCodeFragment$authenticate$1$1) {
        passCodeFragment.getMBiometricUtils$app_playStoreRelease().authenticate(passCodeFragment, str, str2, str3, passCodeActivity$PassCodeFragment$authenticate$1$1);
    }

    @Override // com.moneyfarm.core.utils.BiometricUtils.AuthenticationCallback
    public void onAuthenticationError(int errorCode, CharSequence errString) {
        String obj;
        if (errorCode == 5) {
            onAuthenticationFailed();
            return;
        }
        if (errorCode == 10 || errorCode == 13) {
            PassCodeActivity.PassCodeFragment.showRetry$default(this.this$0, this.$handler, 0L, 2, null);
            return;
        }
        if (errString == null || (obj = errString.toString()) == null) {
            return;
        }
        AlertDialog showMessage = MfAlertUtils.INSTANCE.showMessage(this.this$0.getContext(), obj);
        if (showMessage != null) {
            showMessage.setCancelable(false);
            showMessage.setCanceledOnTouchOutside(false);
        }
        PassCodeActivity.PassCodeFragment.showRetry$default(this.this$0, this.$handler, 0L, 2, null);
    }
}
