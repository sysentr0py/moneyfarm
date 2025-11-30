package com.moneyfarm.sections.account.fundingdetails;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$FundingDetailsScreen$2$1", f = "FundingDetailsScreen.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FundingDetailsScreenKt$FundingDetailsScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ ActivityResultLauncher<String> $permissionLauncher;
    final /* synthetic */ FundingDetailsViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsScreenKt$FundingDetailsScreen$2$1(FundingDetailsViewModel fundingDetailsViewModel, AppRouter appRouter, ComponentActivity componentActivity, ActivityResultLauncher<String> activityResultLauncher, MutableState<Boolean> mutableState, Continuation<? super FundingDetailsScreenKt$FundingDetailsScreen$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = fundingDetailsViewModel;
        this.$appRouter = appRouter;
        this.$activity = componentActivity;
        this.$permissionLauncher = activityResultLauncher;
        this.$loading$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsScreenKt$FundingDetailsScreen$2$1(this.$viewModel, this.$appRouter, this.$activity, this.$permissionLauncher, this.$loading$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsScreenKt$FundingDetailsScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<FundingDetailsEvent> event = this.$viewModel.getEvent();
            final AppRouter appRouter = this.$appRouter;
            final ComponentActivity componentActivity = this.$activity;
            final FundingDetailsViewModel fundingDetailsViewModel = this.$viewModel;
            final ActivityResultLauncher<String> activityResultLauncher = this.$permissionLauncher;
            final MutableState<Boolean> mutableState = this.$loading$delegate;
            this.label = 1;
            if (event.collect(new FlowCollector() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$FundingDetailsScreen$2$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((FundingDetailsEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(FundingDetailsEvent fundingDetailsEvent, Continuation<? super Unit> continuation) {
                    if (fundingDetailsEvent instanceof FundingDetailsEvent.NavigateTo) {
                        AppRouter.navigateTo$default(AppRouter.this, componentActivity, ((FundingDetailsEvent.NavigateTo) fundingDetailsEvent).getAppRoute(), false, 4, null);
                    } else if (Intrinsics.areEqual(fundingDetailsEvent, FundingDetailsEvent.Loading.INSTANCE)) {
                        FundingDetailsScreenKt.FundingDetailsScreen$lambda$3(mutableState, true);
                    } else if (Intrinsics.areEqual(fundingDetailsEvent, FundingDetailsEvent.StopLoading.INSTANCE)) {
                        FundingDetailsScreenKt.FundingDetailsScreen$lambda$3(mutableState, false);
                    } else if (fundingDetailsEvent instanceof FundingDetailsEvent.OpenPDF) {
                        FundingDetailsScreenKt.FundingDetailsScreen$lambda$3(mutableState, false);
                        CommonUtils.INSTANCE.startActivityPDF(componentActivity, ((FundingDetailsEvent.OpenPDF) fundingDetailsEvent).getUri());
                    } else if (Intrinsics.areEqual(fundingDetailsEvent, FundingDetailsEvent.ErrorException.INSTANCE)) {
                        FundingDetailsScreenKt.FundingDetailsScreen$lambda$3(mutableState, false);
                        MfAlertUtils.INSTANCE.showError(componentActivity, MfErrorEntity.EmptyError.INSTANCE);
                    } else if (fundingDetailsEvent instanceof FundingDetailsEvent.Failure) {
                        FundingDetailsScreenKt.FundingDetailsScreen$lambda$3(mutableState, false);
                        MfAlertUtils.INSTANCE.showError(componentActivity, ((FundingDetailsEvent.Failure) fundingDetailsEvent).getError());
                    } else {
                        if (!Intrinsics.areEqual(fundingDetailsEvent, FundingDetailsEvent.CheckPermission.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (PermissionUtils.INSTANCE.canWriteExternalStorage(componentActivity)) {
                            fundingDetailsViewModel.onIntent(FundingDetailsIntent.ReadWritePermissionGranted.INSTANCE);
                        } else {
                            PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(componentActivity, activityResultLauncher);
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
        return Unit.INSTANCE;
    }
}
