package com.moneyfarm.sections.signup;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfApplication;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.ScreenSignupCredentialsValidationFeedbackBinding;
import com.moneyfarm.databinding.ScreenSignupStep2Binding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.mfa.MFAActivity;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity;
import com.moneyfarm.sections.pinPrompt.PinPromptActivity;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SignupStep2Fragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u001e\u0010\u001f\u001a\u00020\u00172\u0014\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\"0!H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupStep2Fragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/signup/SignupViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/signup/SignupViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenSignupStep2Binding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupObservers", "setupLocalizedContent", "signUp", "retrieveIntentParameter", "", "retrieveJourneyParameter", "onSignUp", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SignupStep2Fragment extends MfAbsFragment {
    public static final int $stable = 8;
    private ScreenSignupStep2Binding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public SignupStep2Fragment() {
        final SignupStep2Fragment signupStep2Fragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SignupViewModel>() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.signup.SignupViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final SignupViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function04.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SignupViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.SignupPassword;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SignupViewModel getViewModel() {
        return (SignupViewModel) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenSignupStep2Binding inflate = ScreenSignupStep2Binding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenSignupStep2Binding screenSignupStep2Binding = this.binding;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        HeaderSimple headerSimple = screenSignupStep2Binding.signupStep2Header;
        headerSimple.setCaptionColorRes(R.color.TextParagraphRegular);
        headerSimple.setPaddingRes(Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin24), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin24));
        ScreenSignupStep2Binding screenSignupStep2Binding2 = this.binding;
        if (screenSignupStep2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding2 = null;
        }
        CellFormItemInputSecure cellFormItemInputSecure = screenSignupStep2Binding2.signupStep2Password;
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputSecure, true, false, true, 2, null);
        final EditText input = cellFormItemInputSecure.getInput();
        input.setImeOptions(6);
        input.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda5
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean onViewCreated$lambda$7$lambda$3$lambda$2;
                onViewCreated$lambda$7$lambda$3$lambda$2 = SignupStep2Fragment.onViewCreated$lambda$7$lambda$3$lambda$2(input, this, textView, i, keyEvent);
                return onViewCreated$lambda$7$lambda$3$lambda$2;
            }
        });
        cellFormItemInputSecure.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$7$lambda$4;
                onViewCreated$lambda$7$lambda$4 = SignupStep2Fragment.onViewCreated$lambda$7$lambda$4(SignupStep2Fragment.this, (Editable) obj);
                return onViewCreated$lambda$7$lambda$4;
            }
        });
        cellFormItemInputSecure.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                SignupStep2Fragment.onViewCreated$lambda$7$lambda$5(SignupStep2Fragment.this, view2, z);
            }
        });
        Intrinsics.checkNotNull(cellFormItemInputSecure);
        isNotAttached.setupPasswordDebug(cellFormItemInputSecure, new Function0() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String onViewCreated$lambda$7$lambda$6;
                onViewCreated$lambda$7$lambda$6 = SignupStep2Fragment.onViewCreated$lambda$7$lambda$6(SignupStep2Fragment.this);
                return onViewCreated$lambda$7$lambda$6;
            }
        });
        ScreenSignupStep2Binding screenSignupStep2Binding3 = this.binding;
        if (screenSignupStep2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding3 = null;
        }
        DSExtensionsKt.setTextStyle(screenSignupStep2Binding3.signupStep2Terms.getTextView(), Integer.valueOf(R.style.Body2));
        ScreenSignupStep2Binding screenSignupStep2Binding4 = this.binding;
        if (screenSignupStep2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding4 = null;
        }
        screenSignupStep2Binding4.signupStep2Terms.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignupStep2Fragment.onViewCreated$lambda$8(SignupStep2Fragment.this, view2);
            }
        });
        ScreenSignupStep2Binding screenSignupStep2Binding5 = this.binding;
        if (screenSignupStep2Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding5 = null;
        }
        screenSignupStep2Binding5.signupStep2CTA.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignupStep2Fragment.onViewCreated$lambda$9(SignupStep2Fragment.this, view2);
            }
        });
        setupObservers();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new SignupStep2Fragment$onViewCreated$5(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new SignupStep2Fragment$onViewCreated$6(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$7$lambda$3$lambda$2(EditText editText, SignupStep2Fragment signupStep2Fragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        editText.clearFocus();
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        ScreenSignupStep2Binding screenSignupStep2Binding = signupStep2Fragment.binding;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        companion.closeKeyboard(screenSignupStep2Binding.getRoot());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$4(SignupStep2Fragment signupStep2Fragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        signupStep2Fragment.getViewModel().setPassword(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7$lambda$5(SignupStep2Fragment signupStep2Fragment, View view, boolean z) {
        signupStep2Fragment.getViewModel().onPasswordFocusChange(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onViewCreated$lambda$7$lambda$6(SignupStep2Fragment signupStep2Fragment) {
        return signupStep2Fragment.getViewModel().getMEmail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8(SignupStep2Fragment signupStep2Fragment, View view) {
        signupStep2Fragment.getViewModel().onTermsAndConditionsClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$9(SignupStep2Fragment signupStep2Fragment, View view) {
        signupStep2Fragment.getViewModel().onCTAClick(SignupViewModel.SignupStep.STEP_2);
    }

    private final void setupObservers() {
        getViewModel().getReferralCodeLiveData().observe(getViewLifecycleOwner(), new SignupStep2Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep2Fragment.setupObservers$lambda$11(SignupStep2Fragment.this, (SignupViewModel.ReferralCodeData) obj);
                return unit;
            }
        }));
        getViewModel().getPasswordValidationLiveData().observe(getViewLifecycleOwner(), new SignupStep2Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep2Fragment.setupObservers$lambda$13(SignupStep2Fragment.this, (SignupViewModel.PasswordValidationData) obj);
                return unit;
            }
        }));
        getViewModel().getMultiMarketingLiveData().observe(getViewLifecycleOwner(), new SignupStep2Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep2Fragment.setupObservers$lambda$15(SignupStep2Fragment.this, (SignupViewModel.MultiMarketingData) obj);
                return unit;
            }
        }));
        getViewModel().getStep2CTAEnabledLiveData().observe(getViewLifecycleOwner(), new SignupStep2Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep2Fragment.setupObservers$lambda$16(SignupStep2Fragment.this, (Boolean) obj);
                return unit;
            }
        }));
        getViewModel().getStep2NavigateNextLiveData().observe(getViewLifecycleOwner(), new SignupStep2Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep2Fragment.setupObservers$lambda$17(SignupStep2Fragment.this, (Boolean) obj);
                return unit;
            }
        }));
        getViewModel().getSignUpLiveData().observe(getViewLifecycleOwner(), new SignupStep2Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep2Fragment.setupObservers$lambda$18(SignupStep2Fragment.this, (LiveDataResult) obj);
                return unit;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$11(SignupStep2Fragment signupStep2Fragment, SignupViewModel.ReferralCodeData referralCodeData) {
        ScreenSignupStep2Binding screenSignupStep2Binding = signupStep2Fragment.binding;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        NotificationView notificationView = screenSignupStep2Binding.signupStep2ReferralCode;
        Intrinsics.checkNotNull(notificationView);
        notificationView.setVisibility(referralCodeData != null ? 0 : 8);
        if (referralCodeData != null) {
            NotificationView.setStyle$default(notificationView, referralCodeData.getType(), false, false, 6, null);
            notificationView.setTitle(referralCodeData.getTitle());
            notificationView.setText(referralCodeData.getText());
        }
        return Unit.INSTANCE;
    }

    private static final void setupObservers$lambda$13$setup(ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding, SignupViewModel.PasswordValidationTypeData passwordValidationTypeData) {
        ImageView imageView = screenSignupCredentialsValidationFeedbackBinding.fieldIcon;
        Illustration icon = passwordValidationTypeData.getIcon();
        if (icon instanceof Illustration.Drawable) {
            imageView.setImageResource(((Illustration.Drawable) passwordValidationTypeData.getIcon()).m11297unboximpl());
        } else if (icon instanceof Illustration.Icon) {
            IconInterface m11304unboximpl = ((Illustration.Icon) passwordValidationTypeData.getIcon()).m11304unboximpl();
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(IconInterface.drawable$default(m11304unboximpl, context, Unicons.Common.Check.getSize(), 0, android.R.color.white, 4, null));
        } else if (!(icon instanceof Illustration.Url)) {
            throw new NoWhenBranchMatchedException();
        }
        imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), passwordValidationTypeData.getIconTint()));
        TextView fieldLabel = screenSignupCredentialsValidationFeedbackBinding.fieldLabel;
        Intrinsics.checkNotNullExpressionValue(fieldLabel, "fieldLabel");
        DSExtensionsKt.setTextColorRes(fieldLabel, passwordValidationTypeData.getLabelColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$13(SignupStep2Fragment signupStep2Fragment, SignupViewModel.PasswordValidationData passwordValidationData) {
        ScreenSignupStep2Binding screenSignupStep2Binding = signupStep2Fragment.binding;
        ScreenSignupStep2Binding screenSignupStep2Binding2 = null;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        screenSignupStep2Binding.signupStep2Password.setError(passwordValidationData.getFieldError());
        ScreenSignupStep2Binding screenSignupStep2Binding3 = signupStep2Fragment.binding;
        if (screenSignupStep2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding3 = null;
        }
        ScreenSignupCredentialsValidationFeedbackBinding signupStep2PasswordLengthValidationFeedback = screenSignupStep2Binding3.signupStep2PasswordLengthValidationFeedback;
        Intrinsics.checkNotNullExpressionValue(signupStep2PasswordLengthValidationFeedback, "signupStep2PasswordLengthValidationFeedback");
        setupObservers$lambda$13$setup(signupStep2PasswordLengthValidationFeedback, passwordValidationData.getLength());
        ScreenSignupStep2Binding screenSignupStep2Binding4 = signupStep2Fragment.binding;
        if (screenSignupStep2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding4 = null;
        }
        ScreenSignupCredentialsValidationFeedbackBinding signupStep2PasswordLettersValidationFeedback = screenSignupStep2Binding4.signupStep2PasswordLettersValidationFeedback;
        Intrinsics.checkNotNullExpressionValue(signupStep2PasswordLettersValidationFeedback, "signupStep2PasswordLettersValidationFeedback");
        setupObservers$lambda$13$setup(signupStep2PasswordLettersValidationFeedback, passwordValidationData.getLetters());
        ScreenSignupStep2Binding screenSignupStep2Binding5 = signupStep2Fragment.binding;
        if (screenSignupStep2Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenSignupStep2Binding2 = screenSignupStep2Binding5;
        }
        ScreenSignupCredentialsValidationFeedbackBinding signupStep2PasswordOtherCharsValidationFeedback = screenSignupStep2Binding2.signupStep2PasswordOtherCharsValidationFeedback;
        Intrinsics.checkNotNullExpressionValue(signupStep2PasswordOtherCharsValidationFeedback, "signupStep2PasswordOtherCharsValidationFeedback");
        setupObservers$lambda$13$setup(signupStep2PasswordOtherCharsValidationFeedback, passwordValidationData.getOtherChars());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$15(final SignupStep2Fragment signupStep2Fragment, SignupViewModel.MultiMarketingData multiMarketingData) {
        ScreenSignupStep2Binding screenSignupStep2Binding = signupStep2Fragment.binding;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = screenSignupStep2Binding.signupStep2Terms;
        cellFormItemSelectionDetailed.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$setupObservers$3$1$1
            @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
            public void onCheckedChanged(boolean checked) {
            }
        });
        cellFormItemSelectionDetailed.showCheckbox(multiMarketingData.getAccepted(), multiMarketingData.getPartial());
        cellFormItemSelectionDetailed.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$setupObservers$3$1$2
            @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
            public void onCheckedChanged(boolean checked) {
                SignupViewModel viewModel;
                viewModel = SignupStep2Fragment.this.getViewModel();
                viewModel.onTermsAndConditionsCheckedChange(checked);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$16(SignupStep2Fragment signupStep2Fragment, Boolean bool) {
        ScreenSignupStep2Binding screenSignupStep2Binding = signupStep2Fragment.binding;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        ButtonSimple buttonSimple = screenSignupStep2Binding.signupStep2CTA;
        Intrinsics.checkNotNull(bool);
        buttonSimple.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$17(SignupStep2Fragment signupStep2Fragment, Boolean bool) {
        if (bool.booleanValue()) {
            signupStep2Fragment.getViewModel().consumeCTAClick(SignupViewModel.SignupStep.STEP_2);
            signupStep2Fragment.signUp();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$18(SignupStep2Fragment signupStep2Fragment, LiveDataResult liveDataResult) {
        if (liveDataResult == null) {
            return Unit.INSTANCE;
        }
        signupStep2Fragment.getViewModel().consumeSignUpClick();
        signupStep2Fragment.onSignUp(liveDataResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupLocalizedContent() {
        ScreenSignupStep2Binding screenSignupStep2Binding = this.binding;
        ScreenSignupStep2Binding screenSignupStep2Binding2 = null;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        screenSignupStep2Binding.signupStep2InfoBar.setText(getViewModel().getStep2InfoBarText());
        ScreenSignupStep2Binding screenSignupStep2Binding3 = this.binding;
        if (screenSignupStep2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding3 = null;
        }
        HeaderSimple headerSimple = screenSignupStep2Binding3.signupStep2Header;
        HeaderSimple.setTitle$default(headerSimple, getViewModel().getStep2Title(), 0, 2, null);
        HeaderSimple.setSubtitle$default(headerSimple, null, 0, 2, null);
        HeaderSimple.setCaption$default(headerSimple, getViewModel().getStep2Subtitle(), 0, 2, null);
        ScreenSignupStep2Binding screenSignupStep2Binding4 = this.binding;
        if (screenSignupStep2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding4 = null;
        }
        CellFormItemInputSecure cellFormItemInputSecure = screenSignupStep2Binding4.signupStep2Password;
        cellFormItemInputSecure.setLabelText(getViewModel().getPasswordLabel());
        cellFormItemInputSecure.setHintText(getViewModel().getPasswordHint());
        ScreenSignupStep2Binding screenSignupStep2Binding5 = this.binding;
        if (screenSignupStep2Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding5 = null;
        }
        screenSignupStep2Binding5.signupStep2PasswordLengthValidationFeedback.fieldLabel.setText(getViewModel().getPasswordMinLengthLabel());
        ScreenSignupStep2Binding screenSignupStep2Binding6 = this.binding;
        if (screenSignupStep2Binding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding6 = null;
        }
        screenSignupStep2Binding6.signupStep2PasswordLettersValidationFeedback.fieldLabel.setText(getViewModel().getPasswordLettersLabel());
        ScreenSignupStep2Binding screenSignupStep2Binding7 = this.binding;
        if (screenSignupStep2Binding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding7 = null;
        }
        screenSignupStep2Binding7.signupStep2PasswordOtherCharsValidationFeedback.fieldLabel.setText(getViewModel().getPasswordNumbersLabel());
        ScreenSignupStep2Binding screenSignupStep2Binding8 = this.binding;
        if (screenSignupStep2Binding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding8 = null;
        }
        ButtonSimple.setText$default(screenSignupStep2Binding8.signupStep2CTA, getViewModel().getStep2CTA(), false, 2, null);
        SignupViewModel viewModel = getViewModel();
        ScreenSignupStep2Binding screenSignupStep2Binding9 = this.binding;
        if (screenSignupStep2Binding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding9 = null;
        }
        viewModel.setupTermsAndConditionsLink(screenSignupStep2Binding9.signupStep2Terms.getTextView());
        SignupViewModel viewModel2 = getViewModel();
        ScreenSignupStep2Binding screenSignupStep2Binding10 = this.binding;
        if (screenSignupStep2Binding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenSignupStep2Binding2 = screenSignupStep2Binding10;
        }
        viewModel2.setupMultiMarketingLink(screenSignupStep2Binding2.signupStep2Terms.getAssistiveTextView());
        getViewModel().resetMultiMarketingLocalizedParams();
    }

    private final void signUp() {
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        ScreenSignupStep2Binding screenSignupStep2Binding = this.binding;
        ScreenSignupStep2Binding screenSignupStep2Binding2 = null;
        if (screenSignupStep2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep2Binding = null;
        }
        companion.closeKeyboard(screenSignupStep2Binding.getRoot());
        MfAlertUtils.Companion companion2 = MfAlertUtils.INSTANCE;
        ScreenSignupStep2Binding screenSignupStep2Binding3 = this.binding;
        if (screenSignupStep2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenSignupStep2Binding2 = screenSignupStep2Binding3;
        }
        companion2.showMessage(screenSignupStep2Binding2.getRoot().getContext(), getViewModel().getConfirmationAlertTitle(), getViewModel().getConfirmationAlertMessage(), getViewModel().getConfirmationAlertCTAConfirm(), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SignupStep2Fragment.signUp$lambda$21(SignupStep2Fragment.this, dialogInterface, i);
            }
        }, getViewModel().getConfirmationAlertCTACancel(), (DialogInterface.OnClickListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signUp$lambda$21(SignupStep2Fragment signupStep2Fragment, DialogInterface dialogInterface, int i) {
        signupStep2Fragment.setLoading(true);
        signupStep2Fragment.getViewModel().signUp(signupStep2Fragment.retrieveJourneyParameter(), signupStep2Fragment.retrieveIntentParameter());
    }

    private final String retrieveIntentParameter() {
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getStringExtra(SignupActivity.PARAM_INTENT);
    }

    private final String retrieveJourneyParameter() {
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getStringExtra(SignupActivity.PARAM_JOURNEY);
    }

    private final void onSignUp(LiveDataResult<List<Auth0Authenticator>> result) {
        setLoading(false);
        ScreenSignupStep2Binding screenSignupStep2Binding = null;
        if (result instanceof LiveDataResult.Success) {
            Context context = getContext();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            MfApplication mfApplication = applicationContext instanceof MfApplication ? (MfApplication) applicationContext : null;
            if (mfApplication != null) {
                AppRoute.RouteTo preSignupRoute = getViewModel().getPreSignupRoute();
                if (preSignupRoute == null) {
                    preSignupRoute = SignupViewModel.getLandingRoute$default(getViewModel(), retrieveIntentParameter(), retrieveJourneyParameter(), null, 4, null);
                }
                mfApplication.setLandingRoute(preSignupRoute);
            }
            if (getViewModel().isMFASignupEnabled()) {
                MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, getActivity(), MFAMode.RegisterDeviceAfterSignUp, null, getViewModel().getMEmail(), getViewModel().getMPassword(), null, null, null, 228, null);
            } else if (getViewModel().shouldPromptForPasscodeSetup()) {
                PinPromptActivity.INSTANCE.launch(getActivity());
            } else if (getViewModel().shouldPromptForNotificationsPermission()) {
                NotificationsPermissionPromptActivity.INSTANCE.launch(getActivity());
            } else {
                DashboardActivity.INSTANCE.launch(getActivity());
            }
            ScreenSignupStep2Binding screenSignupStep2Binding2 = this.binding;
            if (screenSignupStep2Binding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenSignupStep2Binding = screenSignupStep2Binding2;
            }
            Boolean.valueOf(screenSignupStep2Binding.getRoot().postDelayed(new Runnable() { // from class: com.moneyfarm.sections.signup.SignupStep2Fragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SignupStep2Fragment.onSignUp$lambda$22(SignupStep2Fragment.this);
                }
            }, 500L));
            return;
        }
        if (result instanceof LiveDataResult.ErrorException) {
            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
            ScreenSignupStep2Binding screenSignupStep2Binding3 = this.binding;
            if (screenSignupStep2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenSignupStep2Binding = screenSignupStep2Binding3;
            }
            companion.showError(screenSignupStep2Binding.getRoot().getContext(), MfError.INSTANCE.parse(((LiveDataResult.ErrorException) result).getErr()));
            return;
        }
        if (result instanceof LiveDataResult.Failure) {
            MfErrorEntity err = ((LiveDataResult.Failure) result).getErr();
            if (err instanceof MfErrorEntity.AlreadyRegistered) {
                onBackPressed();
                Unit unit = Unit.INSTANCE;
                return;
            }
            if (err instanceof MfErrorEntity.EmailValidationFailed) {
                MfAlertUtils.Companion companion2 = MfAlertUtils.INSTANCE;
                ScreenSignupStep2Binding screenSignupStep2Binding4 = this.binding;
                if (screenSignupStep2Binding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenSignupStep2Binding = screenSignupStep2Binding4;
                }
                companion2.showMessage(screenSignupStep2Binding.getRoot().getContext(), getViewModel().getEmailValidationFailedError());
                return;
            }
            if (err instanceof MfErrorEntity.SuspiciousSignup) {
                MfAlertUtils.Companion companion3 = MfAlertUtils.INSTANCE;
                ScreenSignupStep2Binding screenSignupStep2Binding5 = this.binding;
                if (screenSignupStep2Binding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenSignupStep2Binding = screenSignupStep2Binding5;
                }
                companion3.showMessage(screenSignupStep2Binding.getRoot().getContext(), getViewModel().getSuspiciousSignupError());
                return;
            }
            MfAlertUtils.Companion companion4 = MfAlertUtils.INSTANCE;
            ScreenSignupStep2Binding screenSignupStep2Binding6 = this.binding;
            if (screenSignupStep2Binding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenSignupStep2Binding = screenSignupStep2Binding6;
            }
            companion4.showError(screenSignupStep2Binding.getRoot().getContext(), err);
            return;
        }
        if (!(result instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        Unit unit2 = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSignUp$lambda$22(SignupStep2Fragment signupStep2Fragment) {
        FragmentActivity activity = signupStep2Fragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
