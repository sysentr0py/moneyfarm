package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.pension.GetOrCreateSippResult;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$onIntent$2", f = "FundingDetailsViewModel.kt", i = {1, 2, 3}, l = {136, 138, 145, 147}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$onIntent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$onIntent$2(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$onIntent$2> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$onIntent$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$onIntent$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r1.send(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent.NavigateTo(new com.moneyfarm.router.AppRoute.RouteToNewProductIntroPage(com.moneyfarm.sections.newproductintro.ProductIntroType.SIPP, com.moneyfarm.router.AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToNameIsTransfer, null, null, 12, null)), r12) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0102, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c9, code lost:
    
        if (r1.send(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent.NavigateTo(new com.moneyfarm.router.AppRoute.RouteToCreateSipp("?applicationId=" + r6)), r12) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0100, code lost:
    
        if (r1.send(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent.NavigateTo(new com.moneyfarm.router.AppRoute.RouteToOnBoardingCallback("?applicationId=" + r6)), r12) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x003c, code lost:
    
        if (r13 == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionsUseCase pensionsUseCase;
        Channel channel;
        Channel channel2;
        Channel channel3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionsUseCase = this.this$0.pensionsUseCase;
            this.label = 1;
            obj = pensionsUseCase.getOrCreateSippApplicationId(this);
        } else {
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        GetOrCreateSippResult getOrCreateSippResult = (GetOrCreateSippResult) obj;
        if (Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.CreateApplicationFailed.INSTANCE)) {
            channel3 = this.this$0._event;
            this.L$0 = SpillingKt.nullOutSpilledVariable(getOrCreateSippResult);
            this.label = 2;
        } else {
            if (!Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.GetOrUpdateApplicationFailed.INSTANCE)) {
                if (!(getOrCreateSippResult instanceof GetOrCreateSippResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                    channel2 = this.this$0._event;
                    String applicationId = ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(getOrCreateSippResult);
                    this.label = 3;
                } else {
                    channel = this.this$0._event;
                    String applicationId2 = ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(getOrCreateSippResult);
                    this.label = 4;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
