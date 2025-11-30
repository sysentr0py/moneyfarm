package com.moneyfarm.sections.signup;

import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavController;
import androidx.navigation.NavDirections;
import androidx.navigation.fragment.FragmentKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenSignupStep1Binding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimple;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SignupStep1Fragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupStep1Fragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/signup/SignupViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/signup/SignupViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenSignupStep1Binding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupObservers", "setupLocalizedContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SignupStep1Fragment extends MfAbsFragment {
    public static final int $stable = 8;
    private ScreenSignupStep1Binding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public SignupStep1Fragment() {
        final SignupStep1Fragment signupStep1Fragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SignupViewModel>() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$special$$inlined$activityViewModel$default$2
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
        return TrackableScreen.Signup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SignupViewModel getViewModel() {
        return (SignupViewModel) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenSignupStep1Binding inflate = ScreenSignupStep1Binding.inflate(inflater, container, false);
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
        ScreenSignupStep1Binding screenSignupStep1Binding = this.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        HeaderSimple headerSimple = screenSignupStep1Binding.signupStep1Header;
        headerSimple.setCaptionColorRes(R.color.TextParagraphRegular);
        headerSimple.setPaddingRes(Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin24), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin24));
        ScreenSignupStep1Binding screenSignupStep1Binding2 = this.binding;
        if (screenSignupStep1Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding2 = null;
        }
        CellFormItemInputText cellFormItemInputText = screenSignupStep1Binding2.signupStep1FirstName;
        cellFormItemInputText.setPaddingBottomRes(com.moneyfarm.R.dimen.CommonMargin4);
        EditText input = cellFormItemInputText.getInput();
        input.setSaveEnabled(false);
        input.setInputType(8288);
        input.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda7
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean onViewCreated$lambda$6$lambda$3$lambda$2;
                onViewCreated$lambda$6$lambda$3$lambda$2 = SignupStep1Fragment.onViewCreated$lambda$6$lambda$3$lambda$2(SignupStep1Fragment.this, textView, i, keyEvent);
                return onViewCreated$lambda$6$lambda$3$lambda$2;
            }
        });
        cellFormItemInputText.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$6$lambda$4;
                onViewCreated$lambda$6$lambda$4 = SignupStep1Fragment.onViewCreated$lambda$6$lambda$4(SignupStep1Fragment.this, (Editable) obj);
                return onViewCreated$lambda$6$lambda$4;
            }
        });
        cellFormItemInputText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                SignupStep1Fragment.onViewCreated$lambda$6$lambda$5(SignupStep1Fragment.this, view2, z);
            }
        });
        ScreenSignupStep1Binding screenSignupStep1Binding3 = this.binding;
        if (screenSignupStep1Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding3 = null;
        }
        final CellFormItemInputText cellFormItemInputText2 = screenSignupStep1Binding3.signupStep1Email;
        cellFormItemInputText2.setPaddingBottomRes(com.moneyfarm.R.dimen.CommonMargin4);
        final EditText input2 = cellFormItemInputText2.getInput();
        input2.setSaveEnabled(false);
        input2.setInputType(32);
        input2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda10
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean onViewCreated$lambda$11$lambda$8$lambda$7;
                onViewCreated$lambda$11$lambda$8$lambda$7 = SignupStep1Fragment.onViewCreated$lambda$11$lambda$8$lambda$7(input2, this, textView, i, keyEvent);
                return onViewCreated$lambda$11$lambda$8$lambda$7;
            }
        });
        cellFormItemInputText2.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$11$lambda$9;
                onViewCreated$lambda$11$lambda$9 = SignupStep1Fragment.onViewCreated$lambda$11$lambda$9(CellFormItemInputText.this, this, (Editable) obj);
                return onViewCreated$lambda$11$lambda$9;
            }
        });
        cellFormItemInputText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                SignupStep1Fragment.onViewCreated$lambda$11$lambda$10(SignupStep1Fragment.this, view2, z);
            }
        });
        Intrinsics.checkNotNull(cellFormItemInputText2);
        isNotAttached.setupEmailDebug(cellFormItemInputText2);
        ScreenSignupStep1Binding screenSignupStep1Binding4 = this.binding;
        if (screenSignupStep1Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding4 = null;
        }
        screenSignupStep1Binding4.signupStep1CTA.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SignupStep1Fragment.onViewCreated$lambda$12(SignupStep1Fragment.this, view2);
            }
        });
        setupObservers();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new SignupStep1Fragment$onViewCreated$5(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new SignupStep1Fragment$onViewCreated$6(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$6$lambda$3$lambda$2(SignupStep1Fragment signupStep1Fragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5) {
            return false;
        }
        ScreenSignupStep1Binding screenSignupStep1Binding = signupStep1Fragment.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        screenSignupStep1Binding.signupStep1Email.showKeyboard(0L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$4(SignupStep1Fragment signupStep1Fragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        signupStep1Fragment.getViewModel().setFirstName(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6$lambda$5(SignupStep1Fragment signupStep1Fragment, View view, boolean z) {
        signupStep1Fragment.getViewModel().onFirstNameFocusChange(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$11$lambda$8$lambda$7(EditText editText, SignupStep1Fragment signupStep1Fragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        editText.clearFocus();
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        ScreenSignupStep1Binding screenSignupStep1Binding = signupStep1Fragment.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        companion.closeKeyboard(screenSignupStep1Binding.getRoot());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11$lambda$9(CellFormItemInputText cellFormItemInputText, SignupStep1Fragment signupStep1Fragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.toString(), StringsKt.trim((CharSequence) it.toString()).toString())) {
            cellFormItemInputText.setText(StringsKt.trim(it));
        } else {
            signupStep1Fragment.getViewModel().setEmail(it.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$11$lambda$10(SignupStep1Fragment signupStep1Fragment, View view, boolean z) {
        signupStep1Fragment.getViewModel().onEmailFocusChange(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$12(SignupStep1Fragment signupStep1Fragment, View view) {
        signupStep1Fragment.getViewModel().onCTAClick(SignupViewModel.SignupStep.STEP_1);
    }

    private final void setupObservers() {
        getViewModel().getReferralCodeLiveData().observe(getViewLifecycleOwner(), new SignupStep1Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep1Fragment.setupObservers$lambda$14(SignupStep1Fragment.this, (SignupViewModel.ReferralCodeData) obj);
                return unit;
            }
        }));
        getViewModel().getFirstNameValidationLiveData().observe(getViewLifecycleOwner(), new SignupStep1Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep1Fragment.setupObservers$lambda$16(SignupStep1Fragment.this, (String) obj);
                return unit;
            }
        }));
        getViewModel().getEmailValidationLiveData().observe(getViewLifecycleOwner(), new SignupStep1Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep1Fragment.setupObservers$lambda$18(SignupStep1Fragment.this, (String) obj);
                return unit;
            }
        }));
        getViewModel().getStep1CTAEnabledLiveData().observe(getViewLifecycleOwner(), new SignupStep1Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep1Fragment.setupObservers$lambda$19(SignupStep1Fragment.this, (Boolean) obj);
                return unit;
            }
        }));
        getViewModel().getStep1NavigateNextLiveData().observe(getViewLifecycleOwner(), new SignupStep1Fragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupStep1Fragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupStep1Fragment.setupObservers$lambda$20(SignupStep1Fragment.this, (Boolean) obj);
                return unit;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$14(SignupStep1Fragment signupStep1Fragment, SignupViewModel.ReferralCodeData referralCodeData) {
        ScreenSignupStep1Binding screenSignupStep1Binding = signupStep1Fragment.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        NotificationView notificationView = screenSignupStep1Binding.signupStep1ReferralCode;
        Intrinsics.checkNotNull(notificationView);
        notificationView.setVisibility(referralCodeData != null ? 0 : 8);
        if (referralCodeData != null) {
            NotificationView.setStyle$default(notificationView, referralCodeData.getType(), false, false, 6, null);
            notificationView.setTitle(referralCodeData.getTitle());
            notificationView.setText(referralCodeData.getText());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$16(SignupStep1Fragment signupStep1Fragment, String str) {
        ScreenSignupStep1Binding screenSignupStep1Binding = signupStep1Fragment.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        CellFormItemInputText cellFormItemInputText = screenSignupStep1Binding.signupStep1FirstName;
        String str2 = str;
        cellFormItemInputText.setAssistiveText(str2);
        Intrinsics.checkNotNull(str);
        cellFormItemInputText.setError(str2.length() > 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$18(SignupStep1Fragment signupStep1Fragment, String str) {
        ScreenSignupStep1Binding screenSignupStep1Binding = signupStep1Fragment.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        CellFormItemInputText cellFormItemInputText = screenSignupStep1Binding.signupStep1Email;
        String str2 = str;
        cellFormItemInputText.setAssistiveText(str2);
        Intrinsics.checkNotNull(str);
        cellFormItemInputText.setError(str2.length() > 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$19(SignupStep1Fragment signupStep1Fragment, Boolean bool) {
        ScreenSignupStep1Binding screenSignupStep1Binding = signupStep1Fragment.binding;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        ButtonSimple buttonSimple = screenSignupStep1Binding.signupStep1CTA;
        Intrinsics.checkNotNull(bool);
        buttonSimple.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupObservers$lambda$20(SignupStep1Fragment signupStep1Fragment, Boolean bool) {
        if (bool.booleanValue()) {
            signupStep1Fragment.getViewModel().consumeCTAClick(SignupViewModel.SignupStep.STEP_1);
            NavController findNavController = FragmentKt.findNavController(signupStep1Fragment);
            NavDirections actionSignupStep1FragmentToSignupStep2Fragment = SignupStep1FragmentDirections.actionSignupStep1FragmentToSignupStep2Fragment();
            Intrinsics.checkNotNullExpressionValue(actionSignupStep1FragmentToSignupStep2Fragment, "actionSignupStep1Fragmen…oSignupStep2Fragment(...)");
            findNavController.navigate(actionSignupStep1FragmentToSignupStep2Fragment);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupLocalizedContent() {
        ScreenSignupStep1Binding screenSignupStep1Binding = this.binding;
        ScreenSignupStep1Binding screenSignupStep1Binding2 = null;
        if (screenSignupStep1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding = null;
        }
        screenSignupStep1Binding.signupStep1InfoBar.setText(getViewModel().getStep1InfoBarText());
        ScreenSignupStep1Binding screenSignupStep1Binding3 = this.binding;
        if (screenSignupStep1Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding3 = null;
        }
        HeaderSimple headerSimple = screenSignupStep1Binding3.signupStep1Header;
        HeaderSimple.setTitle$default(headerSimple, getViewModel().getStep1Title(), 0, 2, null);
        HeaderSimple.setSubtitle$default(headerSimple, null, 0, 2, null);
        HeaderSimple.setCaption$default(headerSimple, getViewModel().getStep1Subtitle(), 0, 2, null);
        ScreenSignupStep1Binding screenSignupStep1Binding4 = this.binding;
        if (screenSignupStep1Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding4 = null;
        }
        CellFormItemInputText cellFormItemInputText = screenSignupStep1Binding4.signupStep1FirstName;
        cellFormItemInputText.setLabelText(getViewModel().getFirstNameLabel());
        cellFormItemInputText.setHintText(getViewModel().getFirstNameHint());
        ScreenSignupStep1Binding screenSignupStep1Binding5 = this.binding;
        if (screenSignupStep1Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding5 = null;
        }
        CellFormItemInputText cellFormItemInputText2 = screenSignupStep1Binding5.signupStep1Email;
        cellFormItemInputText2.setLabelText(getViewModel().getEmailLabel());
        cellFormItemInputText2.setHintText(getViewModel().getEmailHint());
        ScreenSignupStep1Binding screenSignupStep1Binding6 = this.binding;
        if (screenSignupStep1Binding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenSignupStep1Binding6 = null;
        }
        ButtonSimple.setText$default(screenSignupStep1Binding6.signupStep1CTA, getViewModel().getStep1CTA(), false, 2, null);
        SignupViewModel viewModel = getViewModel();
        ScreenSignupStep1Binding screenSignupStep1Binding7 = this.binding;
        if (screenSignupStep1Binding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenSignupStep1Binding2 = screenSignupStep1Binding7;
        }
        TextView signupStep1Login = screenSignupStep1Binding2.signupStep1Login;
        Intrinsics.checkNotNullExpressionValue(signupStep1Login, "signupStep1Login");
        viewModel.setupLoginLink(signupStep1Login);
    }
}
