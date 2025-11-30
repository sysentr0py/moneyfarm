package com.moneyfarm.sections.mfa.fragments.abs;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.databinding.ScreenMfaPasswordBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.mfa.MFAViewModel;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPasswordFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0017\u001a\u00020\u00102\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0004J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010*\u001a\u00020+H\u0014R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u001bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPasswordFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "loginTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLoginTitle-JxLJQgU", "()Ljava/lang/String;", "loginCaption", "getLoginCaption-JxLJQgU", "passwordLabel", "getPasswordLabel-JxLJQgU", "passwordError", "getPasswordError-JxLJQgU", "onSuccess", "Lkotlin/Function0;", "", "getOnSuccess", "()Lkotlin/jvm/functions/Function0;", "mGuardianEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "onResult", OnfidoLauncher.KEY_RESULT, "onFailure", "binding", "Lcom/moneyfarm/databinding/ScreenMfaPasswordBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenMfaPasswordBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenMfaPasswordBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "isContinueEnabled", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsPasswordFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    protected ScreenMfaPasswordBinding binding;
    private final Observer<LiveDataResult<Enrollment>> mGuardianEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            AbsPasswordFragment.mGuardianEnrollmentObserver$lambda$3(AbsPasswordFragment.this, (LiveDataResult) obj);
        }
    };

    /* renamed from: getLoginCaption-JxLJQgU, reason: not valid java name */
    public abstract String getLoginCaption();

    /* renamed from: getLoginTitle-JxLJQgU, reason: not valid java name */
    public abstract String getLoginTitle();

    public abstract Function0<Unit> getOnSuccess();

    /* renamed from: getPasswordError-JxLJQgU, reason: not valid java name */
    public abstract String getPasswordError();

    /* renamed from: getPasswordLabel-JxLJQgU, reason: not valid java name */
    public abstract String getPasswordLabel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mGuardianEnrollmentObserver$lambda$3(final AbsPasswordFragment absPasswordFragment, final LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        absPasswordFragment.onResult(it, new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit mGuardianEnrollmentObserver$lambda$3$lambda$0;
                mGuardianEnrollmentObserver$lambda$3$lambda$0 = AbsPasswordFragment.mGuardianEnrollmentObserver$lambda$3$lambda$0(AbsPasswordFragment.this);
                return mGuardianEnrollmentObserver$lambda$3$lambda$0;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit mGuardianEnrollmentObserver$lambda$3$lambda$2;
                mGuardianEnrollmentObserver$lambda$3$lambda$2 = AbsPasswordFragment.mGuardianEnrollmentObserver$lambda$3$lambda$2(LiveDataResult.this, absPasswordFragment);
                return mGuardianEnrollmentObserver$lambda$3$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mGuardianEnrollmentObserver$lambda$3$lambda$0(AbsPasswordFragment absPasswordFragment) {
        absPasswordFragment.getOnSuccess().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mGuardianEnrollmentObserver$lambda$3$lambda$2(LiveDataResult liveDataResult, AbsPasswordFragment absPasswordFragment) {
        LiveDataResult.ErrorException errorException = liveDataResult instanceof LiveDataResult.ErrorException ? (LiveDataResult.ErrorException) liveDataResult : null;
        if ((errorException != null ? errorException.getErr() : null) instanceof AuthenticationException) {
            CellFormItemInputSecure cellFormItemInputSecure = absPasswordFragment.getBinding().mfaPasswordField;
            cellFormItemInputSecure.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(absPasswordFragment.getPasswordError(), new MfSParam[0]));
            cellFormItemInputSecure.setError(true);
        } else {
            MfAlertUtils.INSTANCE.showError(absPasswordFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void onResult(LiveDataResult<?> result, Function0<Unit> onSuccess, Function0<Unit> onFailure) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        CellFormItemInputSecure cellFormItemInputSecure = getBinding().mfaPasswordField;
        cellFormItemInputSecure.setAssistiveText(null);
        cellFormItemInputSecure.setError(false);
        if (result instanceof LiveDataResult.Loading) {
            getParent().setLoading(true);
            return;
        }
        if (result instanceof LiveDataResult.Success) {
            getParent().setLoading(false);
            onSuccess.invoke();
            return;
        }
        if (result instanceof LiveDataResult.ErrorException) {
            getParent().setLoading(false);
            onFailure.invoke();
            return;
        }
        if (!(result instanceof LiveDataResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        MfErrorEntity err = ((LiveDataResult.Failure) result).getErr();
        if (err instanceof MfErrorEntity.MfaAuthorizationRequired) {
            getParent().setLoading(false);
            MfErrorEntity.MfaAuthorizationRequired mfaAuthorizationRequired = (MfErrorEntity.MfaAuthorizationRequired) err;
            getMVM().setToken(mfaAuthorizationRequired.getMfaToken());
            MFAViewModel mvm = getMVM();
            List<Auth0Authenticator> authenticators = mfaAuthorizationRequired.getAuthenticators();
            Intrinsics.checkNotNull(authenticators, "null cannot be cast to non-null type kotlin.collections.List<com.moneyfarm.data.network.model.Auth0Authenticator>");
            mvm.setAuthenticators(authenticators);
            replaceCurrentPage(getMVM().getLoginPage(), true);
            return;
        }
        getParent().setLoading(false);
        onFailure.invoke();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ScreenMfaPasswordBinding getBinding() {
        ScreenMfaPasswordBinding screenMfaPasswordBinding = this.binding;
        if (screenMfaPasswordBinding != null) {
            return screenMfaPasswordBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    protected final void setBinding(ScreenMfaPasswordBinding screenMfaPasswordBinding) {
        Intrinsics.checkNotNullParameter(screenMfaPasswordBinding, "<set-?>");
        this.binding = screenMfaPasswordBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaPasswordBinding inflate = ScreenMfaPasswordBinding.inflate(inflater, null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HeaderSimpleMarkdown headerSimpleMarkdown = getBinding().mfaPasswordHeader;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getLoginTitle(), new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getLoginCaption(), new MfSParam[0]), 0, Integer.valueOf(R.color.TextParagraphLight), 2, null);
        HeaderBaseMarkdown.setPaddingRes$default(headerSimpleMarkdown, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, 10, null);
        final CellFormItemInputSecure cellFormItemInputSecure = getBinding().mfaPasswordField;
        cellFormItemInputSecure.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(getPasswordLabel(), new MfSParam[0]));
        cellFormItemInputSecure.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$7$lambda$6;
                onViewCreated$lambda$7$lambda$6 = AbsPasswordFragment.onViewCreated$lambda$7$lambda$6(CellFormItemInputSecure.this, this, (Editable) obj);
                return onViewCreated$lambda$7$lambda$6;
            }
        });
        checkContinue();
        LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, this.mGuardianEnrollmentObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6(CellFormItemInputSecure cellFormItemInputSecure, AbsPasswordFragment absPasswordFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cellFormItemInputSecure.setAssistiveText(null);
        cellFormItemInputSecure.setError(false);
        absPasswordFragment.checkContinue();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    protected boolean isContinueEnabled() {
        return getBinding().mfaPasswordField.getText().length() > 0;
    }
}
