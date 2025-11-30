package com.moneyfarm.sections.resetpassword;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenResetPasswordRequestBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ResetPasswordRequestActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\r\u0010\b\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/resetpassword/ResetPasswordRequestActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "Companion", "ResetPasswordRequestFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ResetPasswordRequestActivity extends MfAbsUnsignedActivity {
    private static final String PARAM_EMAIL = "PARAM_EMAIL";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ResetPasswordRequestActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/resetpassword/ResetPasswordRequestActivity$Companion;", "", "<init>", "()V", "PARAM_EMAIL", "", "launch", "", "context", "Landroid/content/Context;", "email", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String email) {
            Intent putExtra = new Intent(context, (Class<?>) ResetPasswordRequestActivity.class).putExtra("PARAM_EMAIL", email);
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            if (context != null) {
                context.startActivity(putExtra);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        create$app_playStoreRelease();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, ResetPasswordRequestFragment.INSTANCE.newInstance(getIntent().getStringExtra("PARAM_EMAIL"))).commitAllowingStateLoss();
    }

    /* compiled from: ResetPasswordRequestActivity.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u000fH\u0002J\b\u0010%\u001a\u00020\u0017H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/resetpassword/ResetPasswordRequestActivity$ResetPasswordRequestFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mSettingsViewModel", "Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "getMSettingsViewModel", "()Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "mSettingsViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenResetPasswordRequestBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mShowErrors", "", "startEmail", "", "mResetPasswordObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "isEmailValid", "checkEmail", "checkFields", "onResetPasswordClick", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ResetPasswordRequestFragment extends MfAbsFragment {
        private ScreenResetPasswordRequestBinding binding;
        private final Observer<LiveDataResult<Object>> mResetPasswordObserver;

        /* renamed from: mSettingsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mSettingsViewModel;
        private boolean mShowErrors;
        private String startEmail;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public ResetPasswordRequestFragment() {
            final ResetPasswordRequestFragment resetPasswordRequestFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mSettingsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SettingsViewModel>() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.security.SettingsViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final SettingsViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mResetPasswordObserver = new Observer() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$$ExternalSyntheticLambda4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ResetPasswordRequestActivity.ResetPasswordRequestFragment.mResetPasswordObserver$lambda$2(ResetPasswordRequestActivity.ResetPasswordRequestFragment.this, (LiveDataResult) obj);
                }
            };
        }

        /* compiled from: ResetPasswordRequestActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/resetpassword/ResetPasswordRequestActivity$ResetPasswordRequestFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/resetpassword/ResetPasswordRequestActivity$ResetPasswordRequestFragment;", "email", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ResetPasswordRequestFragment newInstance(String email) {
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_EMAIL", email);
                ResetPasswordRequestFragment resetPasswordRequestFragment = new ResetPasswordRequestFragment();
                resetPasswordRequestFragment.setArguments(bundle);
                return resetPasswordRequestFragment;
            }
        }

        private final SettingsViewModel getMSettingsViewModel() {
            return (SettingsViewModel) this.mSettingsViewModel.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.ResetPassword;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mResetPasswordObserver$lambda$2(final ResetPasswordRequestFragment resetPasswordRequestFragment, LiveDataResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof LiveDataResult.Success) {
                resetPasswordRequestFragment.setLoading(false);
                CommonUtils.Companion companion = CommonUtils.INSTANCE;
                View view = resetPasswordRequestFragment.getView();
                AlertDialog handleResetPassword = companion.handleResetPassword(view != null ? view.getContext() : null);
                if (handleResetPassword != null) {
                    handleResetPassword.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$$ExternalSyntheticLambda1
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ResetPasswordRequestActivity.ResetPasswordRequestFragment.mResetPasswordObserver$lambda$2$lambda$1(ResetPasswordRequestActivity.ResetPasswordRequestFragment.this, dialogInterface);
                        }
                    });
                    return;
                }
                return;
            }
            if (it instanceof LiveDataResult.ErrorException) {
                resetPasswordRequestFragment.setLoading(false);
                MfAlertUtils.Companion companion2 = MfAlertUtils.INSTANCE;
                View view2 = resetPasswordRequestFragment.getView();
                companion2.showError(view2 != null ? view2.getContext() : null, MfErrorEntity.EmptyError.INSTANCE);
                return;
            }
            if (it instanceof LiveDataResult.Failure) {
                resetPasswordRequestFragment.setLoading(false);
                MfAlertUtils.Companion companion3 = MfAlertUtils.INSTANCE;
                View view3 = resetPasswordRequestFragment.getView();
                companion3.showError(view3 != null ? view3.getContext() : null, ((LiveDataResult.Failure) it).getErr());
                return;
            }
            if (!(it instanceof LiveDataResult.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            resetPasswordRequestFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mResetPasswordObserver$lambda$2$lambda$1(final ResetPasswordRequestFragment resetPasswordRequestFragment, DialogInterface dialogInterface) {
            View view = resetPasswordRequestFragment.getView();
            if (view != null) {
                view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ResetPasswordRequestActivity.ResetPasswordRequestFragment.mResetPasswordObserver$lambda$2$lambda$1$lambda$0(ResetPasswordRequestActivity.ResetPasswordRequestFragment.this);
                    }
                }, 500L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mResetPasswordObserver$lambda$2$lambda$1$lambda$0(ResetPasswordRequestFragment resetPasswordRequestFragment) {
            FragmentActivity activity = resetPasswordRequestFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Bundle arguments = getArguments();
            this.startEmail = arguments != null ? arguments.getString("PARAM_EMAIL") : null;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenResetPasswordRequestBinding inflate = ScreenResetPasswordRequestBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16928getResetPasswordRequestSendEmailAlertTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding = this.binding;
            if (screenResetPasswordRequestBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding = null;
            }
            screenResetPasswordRequestBinding.email.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16926getResetPasswordRequestSendEmailAlertEmailLabelJxLJQgU(), new MfSParam[0]));
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding2 = this.binding;
            if (screenResetPasswordRequestBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding2 = null;
            }
            ButtonSimple.setText$default(screenResetPasswordRequestBinding2.button, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16925getResetPasswordRequestSendEmailAlertActionResetJxLJQgU(), new MfSParam[0]), false, 2, null);
            String str = this.startEmail;
            if (str != null && str.length() > 0) {
                ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding3 = this.binding;
                if (screenResetPasswordRequestBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenResetPasswordRequestBinding3 = null;
                }
                screenResetPasswordRequestBinding3.email.setText(this.startEmail);
            }
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding4 = this.binding;
            if (screenResetPasswordRequestBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding4 = null;
            }
            screenResetPasswordRequestBinding4.email.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreateView$lambda$3;
                    onCreateView$lambda$3 = ResetPasswordRequestActivity.ResetPasswordRequestFragment.onCreateView$lambda$3(ResetPasswordRequestActivity.ResetPasswordRequestFragment.this, (Editable) obj);
                    return onCreateView$lambda$3;
                }
            });
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding5 = this.binding;
            if (screenResetPasswordRequestBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding5 = null;
            }
            screenResetPasswordRequestBinding5.button.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.resetpassword.ResetPasswordRequestActivity$ResetPasswordRequestFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ResetPasswordRequestActivity.ResetPasswordRequestFragment.this.onResetPasswordClick();
                }
            });
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding6 = this.binding;
            if (screenResetPasswordRequestBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding6 = null;
            }
            CellFormItem.showKeyboard$default(screenResetPasswordRequestBinding6.email, null, 1, null);
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateView$lambda$3(ResetPasswordRequestFragment resetPasswordRequestFragment, Editable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            resetPasswordRequestFragment.checkEmail();
            return Unit.INSTANCE;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMSettingsViewModel().getResetPasswordLiveData().observe(getViewLifecycleOwner(), this.mResetPasswordObserver);
        }

        private final boolean isEmailValid() {
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding = this.binding;
            if (screenResetPasswordRequestBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding = null;
            }
            return mfStringUtils.isValidEmail(screenResetPasswordRequestBinding.email.getText().toString());
        }

        private final boolean checkEmail() {
            String m12700smithersCeaDx_A;
            boolean isEmailValid = isEmailValid();
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding = null;
            if (!isEmailValid && this.mShowErrors) {
                ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding2 = this.binding;
                if (screenResetPasswordRequestBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenResetPasswordRequestBinding2 = null;
                }
                CellFormItemInputText cellFormItemInputText = screenResetPasswordRequestBinding2.email;
                ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding3 = this.binding;
                if (screenResetPasswordRequestBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenResetPasswordRequestBinding3 = null;
                }
                if (screenResetPasswordRequestBinding3.email.getText().length() == 0) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new MfSParam[0]);
                } else {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16929x55ecd90f(), new MfSParam[0]);
                }
                cellFormItemInputText.setAssistiveText(m12700smithersCeaDx_A);
                ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding4 = this.binding;
                if (screenResetPasswordRequestBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenResetPasswordRequestBinding = screenResetPasswordRequestBinding4;
                }
                screenResetPasswordRequestBinding.email.setError(true);
                return isEmailValid;
            }
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding5 = this.binding;
            if (screenResetPasswordRequestBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenResetPasswordRequestBinding5 = null;
            }
            screenResetPasswordRequestBinding5.email.setAssistiveText("");
            ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding6 = this.binding;
            if (screenResetPasswordRequestBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenResetPasswordRequestBinding = screenResetPasswordRequestBinding6;
            }
            screenResetPasswordRequestBinding.email.setError(false);
            return isEmailValid;
        }

        private final synchronized boolean checkFields() {
            this.mShowErrors = true;
            return checkEmail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onResetPasswordClick() {
            if (checkFields()) {
                CommonUtils.INSTANCE.closeKeyboard(getView());
                SettingsViewModel mSettingsViewModel = getMSettingsViewModel();
                ScreenResetPasswordRequestBinding screenResetPasswordRequestBinding = this.binding;
                if (screenResetPasswordRequestBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenResetPasswordRequestBinding = null;
                }
                mSettingsViewModel.resetPassword(screenResetPasswordRequestBinding.email.getText().toString());
            }
        }
    }
}
