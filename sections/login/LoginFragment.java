package com.moneyfarm.sections.login;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.ScreenLoginBinding;
import com.moneyfarm.databinding.UiComponentProfileInfobarBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.login.profilepensions.ProfilePensionsInfoSheetFragment;
import com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity;
import com.moneyfarm.sections.signup.SignupActivity;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.CellFormItemInputText;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LoginFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\u001bH\u0002J\b\u0010$\u001a\u00020\u001bH\u0003R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/login/LoginFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/login/LoginViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/login/LoginViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenLoginBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenLoginBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenLoginBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "showInvalidLoginDialog", "showPasswordResetRequiredNoRecentLogin", "showPasswordResetRequiredDataBreach", "showPasswordResetRequired", "showTooManyAttempts", "onLoginClick", "onPasswordHelpClick", "setupDebug", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginFragment extends MfAbsFragment {
    public ScreenLoginBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LoginFragment() {
        final LoginFragment loginFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = LoginFragment.viewModel_delegate$lambda$0(LoginFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.login.LoginFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LoginViewModel>() { // from class: com.moneyfarm.sections.login.LoginFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.login.LoginViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LoginViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LoginViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* compiled from: LoginFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/login/LoginFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/login/LoginFragment;", "email", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LoginFragment newInstance(String email) {
            LoginFragment loginFragment = new LoginFragment();
            loginFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(LoginActivity.PARAM_EMAIL, email)));
            return loginFragment;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Login;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoginViewModel getViewModel() {
        return (LoginViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(LoginFragment loginFragment) {
        String str;
        Bundle arguments = loginFragment.getArguments();
        if (arguments == null || (str = arguments.getString(LoginActivity.PARAM_EMAIL)) == null) {
            str = "";
        }
        return ParametersHolderKt.parametersOf(str);
    }

    public final ScreenLoginBinding getBinding() {
        ScreenLoginBinding screenLoginBinding = this.binding;
        if (screenLoginBinding != null) {
            return screenLoginBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenLoginBinding screenLoginBinding) {
        Intrinsics.checkNotNullParameter(screenLoginBinding, "<set-?>");
        this.binding = screenLoginBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLoginBinding inflate = ScreenLoginBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        final View onInflateView = onInflateView(root);
        MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14344getLoginTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
        UiComponentProfileInfobarBinding uiComponentProfileInfobarBinding = getBinding().ppInfoBar;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14341getLoginProfilePensionsInfobarJxLJQgU(), new MfSParam[0]);
        if (m12700smithersCeaDx_A.length() > 0 && !Intrinsics.areEqual(m12700smithersCeaDx_A, MfSSmithersKey.INSTANCE.m14341getLoginProfilePensionsInfobarJxLJQgU())) {
            TextView ppInfoBarText = uiComponentProfileInfobarBinding.ppInfoBarText;
            Intrinsics.checkNotNullExpressionValue(ppInfoBarText, "ppInfoBarText");
            DSExtensionsKt.setTextColorRes(ppInfoBarText, R.color.InterfaceFeedbackTipStrong);
            uiComponentProfileInfobarBinding.ppInfoBarText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14341getLoginProfilePensionsInfobarJxLJQgU(), new MfSParam[0]));
            AppCompatImageView appCompatImageView = uiComponentProfileInfobarBinding.ppInfoBarIconEnd;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            appCompatImageView.setColorFilter(DSExtensionsKt.tokenToColor(requireContext, R.color.InterfaceFeedbackTipStrong), PorterDuff.Mode.SRC_IN);
            AppCompatImageView appCompatImageView2 = uiComponentProfileInfobarBinding.ppInfoBarIconEnd;
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            appCompatImageView2.setImageDrawable(icon.drawable(requireContext2, 20, 0, android.R.color.white));
            uiComponentProfileInfobarBinding.ppInfoBarBorderBottom.setBackgroundResource(R.color.InterfaceNeutralLight);
            getBinding().ppInfoBar.getRoot().setVisibility(0);
            getBinding().ppInfoBar.getRoot().setBackgroundResource(R.color.InterfaceFeedbackTipLightest);
            getBinding().ppInfoBar.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoginFragment.onCreateView$lambda$2$lambda$1(LoginFragment.this, view);
                }
            });
        } else {
            getBinding().ppInfoBar.getRoot().setVisibility(8);
        }
        final CellFormItemInputText cellFormItemInputText = getBinding().emailField;
        cellFormItemInputText.setPaddingBottomRes(com.moneyfarm.R.dimen.CommonMargin4);
        cellFormItemInputText.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14290getLoginEmailLabelJxLJQgU(), new MfSParam[0]));
        EditText input = cellFormItemInputText.getInput();
        input.setId(com.moneyfarm.R.id.email);
        input.setInputType(32);
        input.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda9
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean onCreateView$lambda$6$lambda$4$lambda$3;
                onCreateView$lambda$6$lambda$4$lambda$3 = LoginFragment.onCreateView$lambda$6$lambda$4$lambda$3(LoginFragment.this, textView, i, keyEvent);
                return onCreateView$lambda$6$lambda$4$lambda$3;
            }
        });
        cellFormItemInputText.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$6$lambda$5;
                onCreateView$lambda$6$lambda$5 = LoginFragment.onCreateView$lambda$6$lambda$5(CellFormItemInputText.this, this, (Editable) obj);
                return onCreateView$lambda$6$lambda$5;
            }
        });
        CellFormItemInputSecure cellFormItemInputSecure = getBinding().passwordField;
        cellFormItemInputSecure.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14338getLoginPasswordLabelJxLJQgU(), new MfSParam[0]));
        EditText input2 = cellFormItemInputSecure.getInput();
        input2.setId(com.moneyfarm.R.id.password);
        ViewUtils.INSTANCE.setOnEditorEnterListener(input2, new ViewUtils.SimpleCallback() { // from class: com.moneyfarm.sections.login.LoginFragment$onCreateView$3$1$1
            @Override // com.moneyfarm.core.utils.ViewUtils.SimpleCallback
            public void onCallback() {
                LoginFragment.this.onLoginClick();
            }
        });
        cellFormItemInputSecure.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$9$lambda$8;
                onCreateView$lambda$9$lambda$8 = LoginFragment.onCreateView$lambda$9$lambda$8(LoginFragment.this, (Editable) obj);
                return onCreateView$lambda$9$lambda$8;
            }
        });
        LinkSimple linkSimple = getBinding().passwordHelp;
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14337getLoginPasswordHelpJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.this.onPasswordHelpClick();
            }
        });
        ButtonSimple buttonSimple = getBinding().button;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14289getLoginCtaSignInJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.this.onLoginClick();
            }
        });
        final String string = getString(com.moneyfarm.R.string.string_replace_sign_up);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LinkSimple.Companion companion = LinkSimple.INSTANCE;
        TextView signUp = getBinding().signUp;
        Intrinsics.checkNotNullExpressionValue(signUp, "signUp");
        companion.setupLinks(signUp, LinkStyle.Normal, MfS.INSTANCE.m12701smithersHtmlCeaDx_A(MfSSmithersKey.INSTANCE.m14342getLoginSignUpJxLJQgU(), new Pair[]{TuplesKt.to(string, new MfSParam(MfSParam.Key.SignUpLink.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14343getLoginSignUpCtaJxLJQgU(), new MfSParam[0])))}), new Function1() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$15;
                onCreateView$lambda$15 = LoginFragment.onCreateView$lambda$15(string, onInflateView, this, (String) obj);
                return onCreateView$lambda$15;
            }
        });
        setupDebug();
        return onInflateView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2$lambda$1(LoginFragment loginFragment, View view) {
        loginFragment.getViewModel().infoBarClicked();
        new ProfilePensionsInfoSheetFragment().show(loginFragment.getParentFragmentManager(), Reflection.getOrCreateKotlinClass(ProfilePensionsInfoSheetFragment.class).getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$6$lambda$4$lambda$3(LoginFragment loginFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5) {
            return false;
        }
        loginFragment.getBinding().passwordField.showKeyboard(0L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$6$lambda$5(CellFormItemInputText cellFormItemInputText, LoginFragment loginFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Editable editable = it;
        if (!Intrinsics.areEqual(it.toString(), StringsKt.trim(editable).toString())) {
            cellFormItemInputText.setText(StringsKt.trim(editable));
        } else {
            loginFragment.getViewModel().setEmail(it.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$9$lambda$8(LoginFragment loginFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginFragment.getViewModel().setPassword(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$15(String str, View view, final LoginFragment loginFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(str, it)) {
            SignupActivity.Companion.launch$default(SignupActivity.INSTANCE, view.getContext(), null, null, false, 14, null);
            view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    LoginFragment.onCreateView$lambda$15$lambda$14(LoginFragment.this);
                }
            }, 500L);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$15$lambda$14(LoginFragment loginFragment) {
        FragmentActivity activity = loginFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getViewModel().getStartEmail().length() > 0) {
            getBinding().emailField.setText(getViewModel().getStartEmail());
            CellFormItem.showKeyboard$default(getBinding().passwordField, null, 1, null);
        } else {
            CellFormItem.showKeyboard$default(getBinding().emailField, null, 1, null);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LoginFragment$onViewCreated$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new LoginFragment$onViewCreated$2(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new LoginFragment$onViewCreated$3(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInvalidLoginDialog() {
        MfAlertUtils.INSTANCE.showMessage(getActivity(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14294getLoginErrorAlertInvalidCredentialsTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14293getLoginErrorAlertInvalidCredentialsMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14291getLoginErrorAlertInvalidCredentialsActionResetJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LoginFragment.this.onPasswordHelpClick();
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14292getLoginErrorAlertInvalidCredentialsActionTryAgainJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPasswordResetRequiredNoRecentLogin() {
        MfAlertUtils.INSTANCE.showMessage(getActivity(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14301getLoginErrorAlertPasswordResetNeededNoRecentLoginTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14300x94036cc2(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14299x4dc68f4(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LoginFragment.this.onPasswordHelpClick();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPasswordResetRequiredDataBreach() {
        MfAlertUtils.INSTANCE.showMessage(getActivity(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14297getLoginErrorAlertPasswordResetNeededDataBreachTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14296getLoginErrorAlertPasswordResetNeededDataBreachMessageJxLJQgU(), new MfSParam[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPasswordResetRequired() {
        MfAlertUtils.INSTANCE.showMessage(getActivity(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14302getLoginErrorAlertPasswordResetNeededTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14298getLoginErrorAlertPasswordResetNeededMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14295getLoginErrorAlertPasswordResetNeededActionResetJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LoginFragment.this.onPasswordHelpClick();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTooManyAttempts() {
        MfAlertUtils.INSTANCE.showMessage(getActivity(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13654getErrorAccountLockedJxLJQgU(), new MfSParam[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginClick() {
        View view = getView();
        if (view != null && getViewModel().areFieldsValid()) {
            CommonUtils.INSTANCE.closeKeyboard(view);
            setLoading(true);
            getViewModel().login(getActivity(), getBinding().emailField.getText().toString(), getBinding().passwordField.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPasswordHelpClick() {
        View view = getView();
        if (view == null) {
            return;
        }
        ResetPasswordRequestActivity.INSTANCE.launch(view.getContext(), getBinding().emailField.getText().toString());
    }

    private final void setupDebug() {
        CellFormItemInputText emailField = getBinding().emailField;
        Intrinsics.checkNotNullExpressionValue(emailField, "emailField");
        isNotAttached.setupEmailDebug(emailField);
        CellFormItemInputSecure passwordField = getBinding().passwordField;
        Intrinsics.checkNotNullExpressionValue(passwordField, "passwordField");
        isNotAttached.setupPasswordDebug(passwordField, new Function0() { // from class: com.moneyfarm.sections.login.LoginFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                str = LoginFragment.setupDebug$lambda$19(LoginFragment.this);
                return str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setupDebug$lambda$19(LoginFragment loginFragment) {
        return loginFragment.getViewModel().getEmail();
    }
}
