package com.moneyfarm.sections.thematics.fragments.confirm;

import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.databinding.ScreenThematicsSuccessScreenBinding;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2;
import com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmViewModel;
import com.moneyfarm.ui.ButtonSimple;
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

/* compiled from: ThematicConfirmFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2", f = "ThematicConfirmFragment.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicConfirmFragment$onViewCreated$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicConfirmFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicConfirmFragment$onViewCreated$2(ThematicConfirmFragment thematicConfirmFragment, Continuation<? super ThematicConfirmFragment$onViewCreated$2> continuation) {
        super(2, continuation);
        this.this$0 = thematicConfirmFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicConfirmFragment$onViewCreated$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicConfirmFragment$onViewCreated$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2$1", f = "ThematicConfirmFragment.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ThematicConfirmFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThematicConfirmFragment thematicConfirmFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = thematicConfirmFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ThematicConfirmFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03091<T> implements FlowCollector {
            final /* synthetic */ ThematicConfirmFragment this$0;

            C03091(ThematicConfirmFragment thematicConfirmFragment) {
                this.this$0 = thematicConfirmFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((ThematicConfirmViewModel.UIState) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final ThematicConfirmViewModel.UIState uIState, Continuation<? super Unit> continuation) {
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding;
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding2;
                OnBackPressedDispatcher onBackPressedDispatcher;
                ThematicConfirmFragment$callBack$1 thematicConfirmFragment$callBack$1;
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding3;
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding4;
                OnBackPressedDispatcher onBackPressedDispatcher2;
                ThematicConfirmFragment$callBack$1 thematicConfirmFragment$callBack$12;
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding5;
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding6;
                if (uIState instanceof ThematicConfirmViewModel.UIState.NoAmountToAdd) {
                    screenThematicsSuccessScreenBinding5 = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding5 = null;
                    }
                    MarkdownView.setText$default(screenThematicsSuccessScreenBinding5.headerSubtitle, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17436x65d3d831(), new MfSParam[0]), null, null, 6, null);
                    screenThematicsSuccessScreenBinding6 = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding6 = null;
                    }
                    ButtonSimple buttonSimple = screenThematicsSuccessScreenBinding6.navigate;
                    final ThematicConfirmFragment thematicConfirmFragment = this.this$0;
                    ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17440getThematicsPageSuccessScreenCtaGoToDashboardJxLJQgU(), new MfSParam[0]), false, 2, null);
                    buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2$1$1$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ThematicConfirmFragment$onViewCreated$2.AnonymousClass1.C03091.emit$lambda$1$lambda$0(ThematicConfirmFragment.this, view);
                        }
                    });
                } else if (uIState instanceof ThematicConfirmViewModel.UIState.AmountToAdd.MarketValueAboveThreshold) {
                    screenThematicsSuccessScreenBinding3 = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding3 = null;
                    }
                    MarkdownView.setText$default(screenThematicsSuccessScreenBinding3.headerSubtitle, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17437getThematicsPageSuccessScreenAboveThresholdSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, uIState.getAmountToAdd(), false, false, (String) null, false, 28, (Object) null))), null, null, 6, null);
                    screenThematicsSuccessScreenBinding4 = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding4 = null;
                    }
                    ButtonSimple buttonSimple2 = screenThematicsSuccessScreenBinding4.navigate;
                    final ThematicConfirmFragment thematicConfirmFragment2 = this.this$0;
                    ButtonSimple.setText$default(buttonSimple2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17439getThematicsPageSuccessScreenCtaAddFundsJxLJQgU(), new MfSParam[0]), false, 2, null);
                    buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2$1$1$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ThematicConfirmFragment$onViewCreated$2.AnonymousClass1.C03091.emit$lambda$3$lambda$2(ThematicConfirmFragment.this, uIState, view);
                        }
                    });
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null && (onBackPressedDispatcher2 = activity.getOnBackPressedDispatcher()) != null) {
                        LifecycleOwner viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        thematicConfirmFragment$callBack$12 = this.this$0.callBack;
                        onBackPressedDispatcher2.addCallback(viewLifecycleOwner, thematicConfirmFragment$callBack$12);
                    }
                } else if (uIState instanceof ThematicConfirmViewModel.UIState.AmountToAdd.MarketValueBelowThreshold) {
                    screenThematicsSuccessScreenBinding = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding = null;
                    }
                    MarkdownView.setText$default(screenThematicsSuccessScreenBinding.headerSubtitle, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17438getThematicsPageSuccessScreenBelowThresholdSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, uIState.getAmountToAdd(), false, false, (String) null, false, 28, (Object) null))), null, null, 6, null);
                    screenThematicsSuccessScreenBinding2 = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding2 = null;
                    }
                    ButtonSimple buttonSimple3 = screenThematicsSuccessScreenBinding2.navigate;
                    final ThematicConfirmFragment thematicConfirmFragment3 = this.this$0;
                    ButtonSimple.setText$default(buttonSimple3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17439getThematicsPageSuccessScreenCtaAddFundsJxLJQgU(), new MfSParam[0]), false, 2, null);
                    buttonSimple3.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$2$1$1$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ThematicConfirmFragment$onViewCreated$2.AnonymousClass1.C03091.emit$lambda$5$lambda$4(ThematicConfirmFragment.this, uIState, view);
                        }
                    });
                    FragmentActivity activity2 = this.this$0.getActivity();
                    if (activity2 != null && (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) != null) {
                        LifecycleOwner viewLifecycleOwner2 = this.this$0.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                        thematicConfirmFragment$callBack$1 = this.this$0.callBack;
                        onBackPressedDispatcher.addCallback(viewLifecycleOwner2, thematicConfirmFragment$callBack$1);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$1$lambda$0(ThematicConfirmFragment thematicConfirmFragment, View view) {
                AppRouter mAppRouter;
                mAppRouter = thematicConfirmFragment.getMAppRouter();
                AppRouter.navigateTo$default(mAppRouter, view.getContext(), new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$3$lambda$2(ThematicConfirmFragment thematicConfirmFragment, ThematicConfirmViewModel.UIState uIState, View view) {
                AppRouter mAppRouter;
                thematicConfirmFragment.finishFlow();
                mAppRouter = thematicConfirmFragment.getMAppRouter();
                AppRouter.navigateTo$default(mAppRouter, view.getContext(), new AppRoute.RouteToAddMoneyTopUp(uIState.getPortfolioId(), AppRoute.RouteToAddMoneyTopUp.FundingFrequency.ONE_OFF, Double.valueOf(uIState.getAmountToAdd()), null, null, null, 56, null), false, 4, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$5$lambda$4(ThematicConfirmFragment thematicConfirmFragment, ThematicConfirmViewModel.UIState uIState, View view) {
                ThematicConfirmViewModel mViewModel;
                AppRouter mAppRouter;
                mViewModel = thematicConfirmFragment.getMViewModel();
                mViewModel.trackPortfolioGracePeriod();
                thematicConfirmFragment.finishFlow();
                mAppRouter = thematicConfirmFragment.getMAppRouter();
                AppRouter.navigateTo$default(mAppRouter, view.getContext(), new AppRoute.RouteToAddMoneyTopUp(uIState.getPortfolioId(), AppRoute.RouteToAddMoneyTopUp.FundingFrequency.ONE_OFF, Double.valueOf(uIState.getAmountToAdd()), null, null, null, 56, null), false, 4, null);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThematicConfirmViewModel mViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mViewModel = this.this$0.getMViewModel();
                this.label = 1;
                if (mViewModel.getUiFlow().collect(new C03091(this.this$0), this) == coroutine_suspended) {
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
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.RESUMED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
