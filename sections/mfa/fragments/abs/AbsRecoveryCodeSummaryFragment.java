package com.moneyfarm.sections.mfa.fragments.abs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.databinding.ScreenMfaRecoveryCodeSummaryBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.SelectionBaseView;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsRecoveryCodeSummaryFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010 \u001a\u00020!H\u0014R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsRecoveryCodeSummaryFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "recoveryCodeTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getRecoveryCodeTitle-JxLJQgU", "()Ljava/lang/String;", "recoveryCodeCaption", "getRecoveryCodeCaption-JxLJQgU", "recoveryCodeCopiedLabel", "getRecoveryCodeCopiedLabel-JxLJQgU", "recoveryCodeCheckboxLabel", "getRecoveryCodeCheckboxLabel-JxLJQgU", "recoveryCode", "Lkotlin/Function0;", "", "getRecoveryCode", "()Lkotlin/jvm/functions/Function0;", "binding", "Lcom/moneyfarm/databinding/ScreenMfaRecoveryCodeSummaryBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "isContinueEnabled", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsRecoveryCodeSummaryFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    private ScreenMfaRecoveryCodeSummaryBinding binding;

    /* compiled from: AbsRecoveryCodeSummaryFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MFAMode.values().length];
            try {
                iArr[MFAMode.RegisterDevice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MFAMode.RemoveDevice.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract Function0<String> getRecoveryCode();

    /* renamed from: getRecoveryCodeCaption-JxLJQgU, reason: not valid java name */
    public abstract String getRecoveryCodeCaption();

    /* renamed from: getRecoveryCodeCheckboxLabel-JxLJQgU, reason: not valid java name */
    public abstract String getRecoveryCodeCheckboxLabel();

    /* renamed from: getRecoveryCodeCopiedLabel-JxLJQgU, reason: not valid java name */
    public abstract String getRecoveryCodeCopiedLabel();

    /* renamed from: getRecoveryCodeTitle-JxLJQgU, reason: not valid java name */
    public abstract String getRecoveryCodeTitle();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaRecoveryCodeSummaryBinding inflate = ScreenMfaRecoveryCodeSummaryBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        ScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenMfaRecoveryCodeSummaryBinding screenMfaRecoveryCodeSummaryBinding = this.binding;
        ScreenMfaRecoveryCodeSummaryBinding screenMfaRecoveryCodeSummaryBinding2 = null;
        if (screenMfaRecoveryCodeSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaRecoveryCodeSummaryBinding = null;
        }
        HeaderSimpleMarkdown headerSimpleMarkdown = screenMfaRecoveryCodeSummaryBinding.mfaRecoveryCodeSummaryHeader;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getRecoveryCodeTitle(), new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getRecoveryCodeCaption(), new MfSParam[0]), 0, Integer.valueOf(R.color.TextParagraphLight), 2, null);
        HeaderBaseMarkdown.setPaddingRes$default(headerSimpleMarkdown, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, 10, null);
        ScreenMfaRecoveryCodeSummaryBinding screenMfaRecoveryCodeSummaryBinding3 = this.binding;
        if (screenMfaRecoveryCodeSummaryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaRecoveryCodeSummaryBinding3 = null;
        }
        final CellFormItemSelectionDetailed cellFormItemSelectionDetailed = screenMfaRecoveryCodeSummaryBinding3.mfaRecoveryCodeSummaryCheck;
        CellFormItemSelectionDetailed.showCheckbox$default(cellFormItemSelectionDetailed, cellFormItemSelectionDetailed.isChecked(), false, 2, null);
        cellFormItemSelectionDetailed.setText(MfS.INSTANCE.m12700smithersCeaDx_A(getRecoveryCodeCheckboxLabel(), new MfSParam[0]));
        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbsRecoveryCodeSummaryFragment.onViewCreated$lambda$2$lambda$1(CellFormItemSelectionDetailed.this, view2);
            }
        });
        cellFormItemSelectionDetailed.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment$onViewCreated$2$2
            @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
            public void onCheckedChanged(boolean checked) {
                AbsRecoveryCodeSummaryFragment.this.checkContinue();
            }
        });
        checkContinue();
        String invoke = getRecoveryCode().invoke();
        ScreenMfaRecoveryCodeSummaryBinding screenMfaRecoveryCodeSummaryBinding4 = this.binding;
        if (screenMfaRecoveryCodeSummaryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenMfaRecoveryCodeSummaryBinding2 = screenMfaRecoveryCodeSummaryBinding4;
        }
        screenMfaRecoveryCodeSummaryBinding2.mfaRecoveryCodeSummaryField.setupCopyMode(invoke, MfS.INSTANCE.m12700smithersCeaDx_A(getRecoveryCodeCopiedLabel(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(getRecoveryCodeTitle(), new MfSParam[0]), invoke);
        switch (WhenMappings.$EnumSwitchMapping$0[getMVM().getMode().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, getMEnrollmentObserver());
                return;
            case 6:
                LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent2 = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                guardianEnrollmentLiveEvent2.observe(viewLifecycleOwner2, getMDeleteEnrollmentObserver());
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2$lambda$1(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, View view) {
        CellFormItemSelectionDetailed.showCheckbox$default(cellFormItemSelectionDetailed, !cellFormItemSelectionDetailed.isChecked(), false, 2, null);
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    protected boolean isContinueEnabled() {
        ScreenMfaRecoveryCodeSummaryBinding screenMfaRecoveryCodeSummaryBinding = this.binding;
        if (screenMfaRecoveryCodeSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaRecoveryCodeSummaryBinding = null;
        }
        return screenMfaRecoveryCodeSummaryBinding.mfaRecoveryCodeSummaryCheck.isChecked();
    }
}
