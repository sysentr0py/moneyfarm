package com.moneyfarm.sections.login;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.mfa.MFAActivity;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity;
import com.moneyfarm.sections.pinPrompt.PinPromptActivity;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: LoginFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.login.LoginFragment$onViewCreated$3", f = "LoginFragment.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class LoginFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFragment$onViewCreated$3(LoginFragment loginFragment, Continuation<? super LoginFragment$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = loginFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginFragment$onViewCreated$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginFragment$onViewCreated$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoginFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.login.LoginFragment$onViewCreated$3$1", f = "LoginFragment.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.login.LoginFragment$onViewCreated$3$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LoginFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LoginFragment loginFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = loginFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoginViewModel viewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                viewModel = this.this$0.getViewModel();
                StateFlow<LiveDataResult<List<Auth0Authenticator>>> loginFlow = viewModel.getLoginFlow();
                final LoginFragment loginFragment = this.this$0;
                this.label = 1;
                if (loginFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.login.LoginFragment.onViewCreated.3.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LiveDataResult<List<Auth0Authenticator>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LiveDataResult<List<Auth0Authenticator>> liveDataResult, Continuation<? super Unit> continuation) {
                        LoginViewModel viewModel2;
                        LoginViewModel viewModel3;
                        LoginViewModel viewModel4;
                        LoginViewModel viewModel5;
                        LoginViewModel viewModel6;
                        LoginFragment.this.setLoading(false);
                        if (liveDataResult != null) {
                            if (liveDataResult instanceof LiveDataResult.Success) {
                                viewModel2 = LoginFragment.this.getViewModel();
                                if (!viewModel2.shouldEnrollMFA()) {
                                    viewModel3 = LoginFragment.this.getViewModel();
                                    if (viewModel3.shouldPromptForPasscodeSetup()) {
                                        PinPromptActivity.INSTANCE.launch(LoginFragment.this.getActivity());
                                    } else {
                                        viewModel4 = LoginFragment.this.getViewModel();
                                        if (viewModel4.shouldPromptForNotificationsPermission()) {
                                            NotificationsPermissionPromptActivity.INSTANCE.launch(LoginFragment.this.getActivity());
                                        } else {
                                            DashboardActivity.INSTANCE.launch(LoginFragment.this.getActivity());
                                        }
                                    }
                                } else {
                                    MFAActivity.Companion companion = MFAActivity.INSTANCE;
                                    FragmentActivity activity = LoginFragment.this.getActivity();
                                    MFAMode mFAMode = MFAMode.RegisterDeviceAfterSignIn;
                                    viewModel5 = LoginFragment.this.getViewModel();
                                    String email = viewModel5.getEmail();
                                    viewModel6 = LoginFragment.this.getViewModel();
                                    MFAActivity.Companion.launch$default(companion, activity, mFAMode, null, email, viewModel6.getPassword(), null, null, null, 228, null);
                                }
                            } else if (liveDataResult instanceof LiveDataResult.ErrorException) {
                                MfAlertUtils.INSTANCE.showError(LoginFragment.this.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
                            } else if (liveDataResult instanceof LiveDataResult.Failure) {
                                MfErrorEntity err = ((LiveDataResult.Failure) liveDataResult).getErr();
                                if (err instanceof MfErrorEntity.AuthenticationFailed) {
                                    LoginFragment.this.showInvalidLoginDialog();
                                } else if (err instanceof MfErrorEntity.PasswordResetRequired) {
                                    LoginFragment.this.showPasswordResetRequired();
                                } else if (err instanceof MfErrorEntity.PasswordResetRequiredNoRecentLogin) {
                                    LoginFragment.this.showPasswordResetRequiredNoRecentLogin();
                                } else if (err instanceof MfErrorEntity.PasswordResetRequiredDataBreach) {
                                    LoginFragment.this.showPasswordResetRequiredDataBreach();
                                } else if (err instanceof MfErrorEntity.MfaAuthorizationRequired) {
                                    MFAActivity.Companion companion2 = MFAActivity.INSTANCE;
                                    Context requireContext = LoginFragment.this.requireContext();
                                    MFAMode mFAMode2 = MFAMode.Login;
                                    MfErrorEntity.MfaAuthorizationRequired mfaAuthorizationRequired = (MfErrorEntity.MfaAuthorizationRequired) err;
                                    String mfaToken = mfaAuthorizationRequired.getMfaToken();
                                    List authenticators = mfaAuthorizationRequired.getAuthenticators();
                                    Intrinsics.checkNotNull(authenticators, "null cannot be cast to non-null type kotlin.collections.List<com.moneyfarm.data.network.model.Auth0Authenticator>");
                                    MFAActivity.Companion.launch$default(companion2, requireContext, mFAMode2, mfaToken, null, null, authenticators, null, null, 216, null);
                                } else if (err instanceof MfErrorEntity.TooManyAttempts) {
                                    LoginFragment.this.showTooManyAttempts();
                                } else {
                                    MfAlertUtils.INSTANCE.showError(LoginFragment.this.getActivity(), err);
                                }
                            } else if (!(liveDataResult instanceof LiveDataResult.Loading)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.CREATED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
