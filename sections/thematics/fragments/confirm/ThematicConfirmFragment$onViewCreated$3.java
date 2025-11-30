package com.moneyfarm.sections.thematics.fragments.confirm;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.moneyfarm.databinding.ScreenThematicsSuccessScreenBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3;
import com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3", f = "ThematicConfirmFragment.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicConfirmFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicConfirmFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicConfirmFragment$onViewCreated$3(ThematicConfirmFragment thematicConfirmFragment, Continuation<? super ThematicConfirmFragment$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = thematicConfirmFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicConfirmFragment$onViewCreated$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicConfirmFragment$onViewCreated$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3$1", f = "ThematicConfirmFragment.kt", i = {}, l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3$1, reason: invalid class name */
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
        /* renamed from: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03101<T> implements FlowCollector {
            final /* synthetic */ ThematicConfirmFragment this$0;

            C03101(ThematicConfirmFragment thematicConfirmFragment) {
                this.this$0 = thematicConfirmFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((ThematicConfirmViewModel.DialogState) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(ThematicConfirmViewModel.DialogState dialogState, Continuation<? super Unit> continuation) {
                ScreenThematicsSuccessScreenBinding screenThematicsSuccessScreenBinding;
                if (dialogState instanceof ThematicConfirmViewModel.DialogState.Closed) {
                    this.this$0.getDialog().dismiss();
                } else if (dialogState instanceof ThematicConfirmViewModel.DialogState.Displayed) {
                    screenThematicsSuccessScreenBinding = this.this$0.binding;
                    if (screenThematicsSuccessScreenBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenThematicsSuccessScreenBinding = null;
                    }
                    Context context = screenThematicsSuccessScreenBinding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    BottomSheetContent style = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17443getThematicsPageSuccessScreenModalTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17442getThematicsPageSuccessScreenModalMarkdownJxLJQgU(), new MfSParam[0])).setStyle(BottomSheetContent.Style.Info);
                    ThematicConfirmFragment thematicConfirmFragment = this.this$0;
                    BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(this.this$0), style, null, 2, null);
                    final ThematicConfirmFragment thematicConfirmFragment2 = this.this$0;
                    BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17441getThematicsPageSuccessScreenCtaLaterJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3$1$1$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ThematicConfirmFragment$onViewCreated$3.AnonymousClass1.C03101.emit$lambda$2$lambda$0(ThematicConfirmFragment.this, view);
                        }
                    }, 4, null);
                    BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17439getThematicsPageSuccessScreenCtaAddFundsJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment$onViewCreated$3$1$1$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ThematicConfirmFragment$onViewCreated$3.AnonymousClass1.C03101.emit$lambda$2$lambda$1(ThematicConfirmFragment.this, view);
                        }
                    }, 4, null);
                    thematicConfirmFragment.setDialog(customView$default);
                    BottomSheetDialog dialog = this.this$0.getDialog();
                    final ThematicConfirmFragment thematicConfirmFragment3 = this.this$0;
                    dialog.setOnDismissListener(new BottomSheetDialog.OnDismissListener() { // from class: com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmFragment.onViewCreated.3.1.1.2
                        @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnDismissListener
                        public void onDismiss(BottomSheetDialog dialog2) {
                            ThematicConfirmViewModel mViewModel;
                            Intrinsics.checkNotNullParameter(dialog2, "dialog");
                            mViewModel = ThematicConfirmFragment.this.getMViewModel();
                            mViewModel.showDialog(false);
                        }
                    });
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$2$lambda$0(ThematicConfirmFragment thematicConfirmFragment, View view) {
                ThematicConfirmViewModel mViewModel;
                mViewModel = thematicConfirmFragment.getMViewModel();
                mViewModel.showDialog(false);
                thematicConfirmFragment.finishFlow();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$2$lambda$1(ThematicConfirmFragment thematicConfirmFragment, View view) {
                ThematicConfirmViewModel mViewModel;
                ThematicConfirmViewModel mViewModel2;
                AppRouter mAppRouter;
                ThematicConfirmViewModel mViewModel3;
                ThematicConfirmViewModel mViewModel4;
                mViewModel = thematicConfirmFragment.getMViewModel();
                mViewModel.trackPortfolioGracePeriod();
                mViewModel2 = thematicConfirmFragment.getMViewModel();
                mViewModel2.showDialog(false);
                thematicConfirmFragment.finishFlow();
                mAppRouter = thematicConfirmFragment.getMAppRouter();
                Context context = view.getContext();
                mViewModel3 = thematicConfirmFragment.getMViewModel();
                String portfolioId = mViewModel3.getUiFlow().getValue().getPortfolioId();
                AppRoute.RouteToAddMoneyTopUp.FundingFrequency fundingFrequency = AppRoute.RouteToAddMoneyTopUp.FundingFrequency.ONE_OFF;
                mViewModel4 = thematicConfirmFragment.getMViewModel();
                AppRouter.navigateTo$default(mAppRouter, context, new AppRoute.RouteToAddMoneyTopUp(portfolioId, fundingFrequency, Double.valueOf(mViewModel4.getUiFlow().getValue().getAmountToAdd()), null, null, null, 56, null), false, 4, null);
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
                if (mViewModel.getDialogState().collect(new C03101(this.this$0), this) == coroutine_suspended) {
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
