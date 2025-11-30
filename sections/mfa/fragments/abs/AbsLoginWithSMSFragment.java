package com.moneyfarm.sections.mfa.fragments.abs;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.mfa.MFAViewModel;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsLoginWithSMSFragment.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH$J\b\u0010\u000e\u001a\u00020\rH\u0016J\u001a\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\rH\u0004R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithSMSFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithMFAFragment;", "<init>", "()V", "sendNewCode", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getSendNewCode-JxLJQgU", "()Ljava/lang/String;", "newCodeSent", "getNewCodeSent-JxLJQgU", "sendNewCodeLink", "", "onSendNewCode", "", FirebaseAnalytics.Event.LOGIN, "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "updateCountdown", "countdown", "onCountdownFinished", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsLoginWithSMSFragment extends AbsLoginWithMFAFragment {
    public static final int $stable = 8;
    private final String sendNewCodeLink = "SEND_NEW_CODE";

    /* renamed from: getNewCodeSent-JxLJQgU, reason: not valid java name */
    public abstract String getNewCodeSent();

    /* renamed from: getSendNewCode-JxLJQgU, reason: not valid java name */
    public abstract String getSendNewCode();

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    public void login() {
    }

    protected abstract void onSendNewCode();

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HeaderSimpleMarkdown headerSimpleMarkdown = getBinding().mfaHeader;
        MfS.Companion companion = MfS.INSTANCE;
        String str = getHeaderTitle();
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
        Auth0Authenticator currentAuthenticator = getMVM().getCurrentAuthenticator();
        mfSParamArr[0] = new MfSParam(value, currentAuthenticator != null ? currentAuthenticator.getName() : null);
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, companion.m12700smithersCeaDx_A(str, mfSParamArr), 0, 2, null);
        TextView textView = getBinding().mfaFeedback;
        textView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(getNewCodeSent(), new MfSParam[0]));
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(getMVM().getNotifyCodeSent() ? 0 : 8);
        getMVM().getTimerLiveData().observe(getViewLifecycleOwner(), new AbsLoginWithSMSFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$1;
                onViewCreated$lambda$1 = AbsLoginWithSMSFragment.onViewCreated$lambda$1(AbsLoginWithSMSFragment.this, (MFAViewModel.TimerData) obj);
                return onViewCreated$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(AbsLoginWithSMSFragment absLoginWithSMSFragment, MFAViewModel.TimerData timerData) {
        absLoginWithSMSFragment.updateCountdown(timerData.getTime());
        if (timerData.getFinished()) {
            absLoginWithSMSFragment.onCountdownFinished();
        }
        return Unit.INSTANCE;
    }

    private final void updateCountdown(String countdown) {
        MarkdownView.setText$default(getBinding().mfaHelp, MfS.INSTANCE.m12700smithersCeaDx_A(getHelpMarkdown(), new MfSParam[0]) + " **" + countdown + "**", null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void onCountdownFinished() {
        if (isNotAttached.isNotAttached(this)) {
            return;
        }
        getMVM().setNotifyCodeSent(false);
        TextView mfaFeedback = getBinding().mfaFeedback;
        Intrinsics.checkNotNullExpressionValue(mfaFeedback, "mfaFeedback");
        mfaFeedback.setVisibility(getMVM().getNotifyCodeSent() ? 0 : 8);
        MarkdownView.setText$default(getBinding().mfaHelp, MfS.INSTANCE.m12700smithersCeaDx_A(getHelpMarkdown(), new MfSParam[0]) + " [" + MfS.INSTANCE.m12700smithersCeaDx_A(getSendNewCode(), new MfSParam[0]) + "](" + this.sendNewCodeLink + ")", null, new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean onCountdownFinished$lambda$4$lambda$3;
                onCountdownFinished$lambda$4$lambda$3 = AbsLoginWithSMSFragment.onCountdownFinished$lambda$4$lambda$3(AbsLoginWithSMSFragment.this, (String) obj);
                return Boolean.valueOf(onCountdownFinished$lambda$4$lambda$3);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCountdownFinished$lambda$4$lambda$3(AbsLoginWithSMSFragment absLoginWithSMSFragment, String str) {
        boolean areEqual = Intrinsics.areEqual(str, absLoginWithSMSFragment.sendNewCodeLink);
        absLoginWithSMSFragment.getMVM().setNotifyCodeSent(true);
        absLoginWithSMSFragment.onSendNewCode();
        return areEqual;
    }
}
