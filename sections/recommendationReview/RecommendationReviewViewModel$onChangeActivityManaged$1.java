package com.moneyfarm.sections.recommendationReview;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onChangeActivityManaged$1;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onChangeActivityManaged$1", f = "RecommendationReviewViewModel.kt", i = {}, l = {841}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$onChangeActivityManaged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $checked;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$onChangeActivityManaged$1(RecommendationReviewViewModel recommendationReviewViewModel, boolean z, Continuation<? super RecommendationReviewViewModel$onChangeActivityManaged$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
        this.$checked = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendationReviewViewModel$onChangeActivityManaged$1(this.this$0, this.$checked, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$onChangeActivityManaged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onChangeActivityManaged$1$1", f = "RecommendationReviewViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {845, 846, 848}, m = "invokeSuspend", n = {"state", "currentInvestmentAllocation", "state", "currentInvestmentAllocation", "state", "currentInvestmentAllocation"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onChangeActivityManaged$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $checked;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ RecommendationReviewViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecommendationReviewViewModel recommendationReviewViewModel, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recommendationReviewViewModel;
            this.$checked = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(View view) {
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$checked, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0094, code lost:
        
            if (r14.this$0.confirmInvestmentAllocation(r1, com.moneyfarm.domain.entities.product.InvestmentAllocationEntity.Managed, r14) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        
            if (r15 == r0) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:9:0x009b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object updateInvestmentAllocation;
            InvestmentAllocationEntity investmentAllocationEntity;
            Object updateInvestmentStyle;
            RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InvestmentAllocationEntity selectedInvestmentAllocation = recommendationReviewState.getSelectedInvestmentAllocation();
                RecommendationReviewState.changePortfolioProfile$default(recommendationReviewState, null, null, null, InvestmentAllocationEntity.Managed, null, 23, null);
                this.L$0 = recommendationReviewState;
                this.L$1 = selectedInvestmentAllocation;
                this.label = 1;
                updateInvestmentAllocation = this.this$0.updateInvestmentAllocation(recommendationReviewState.getProduct(), this);
                if (updateInvestmentAllocation != coroutine_suspended) {
                    investmentAllocationEntity = selectedInvestmentAllocation;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    investmentAllocationEntity = (InvestmentAllocationEntity) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    if (this.$checked && investmentAllocationEntity == InvestmentAllocationEntity.Fixed) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(investmentAllocationEntity);
                        this.label = 3;
                    }
                    if (!this.$checked) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!this.$checked) {
                    String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15918x18b1f4bd(), new MfSParam[0]);
                    String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15917x4f21c976(), new MfSParam[0]);
                    MfViewModel.BottomSheetCtaUI bottomSheetCtaUI = new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15915x1c84194f(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onChangeActivityManaged$1$1$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RecommendationReviewViewModel$onChangeActivityManaged$1.AnonymousClass1.invokeSuspend$lambda$0(view);
                        }
                    }, ButtonSimple.Style.Primary.INSTANCE);
                    String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15916x451411d7(), new MfSParam[0]);
                    final RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
                    this.this$0.showBottomSheet(new MfViewModel.BottomSheetUI(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, new MfViewModel.BottomSheetCtaUI(m12700smithersCeaDx_A3, new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onChangeActivityManaged$1$1$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RecommendationReviewViewModel$onChangeActivityManaged$1.AnonymousClass1.invokeSuspend$lambda$1(RecommendationReviewViewModel.this, view);
                        }
                    }, ButtonSimple.Style.Secondary.INSTANCE), bottomSheetCtaUI, 0, HugeIcons.INSTANCE.getIcon("information-circle"), null, MfViewModel.BottomSheetUI.Type.FullScreen, 64, null));
                }
                return Unit.INSTANCE;
            }
            investmentAllocationEntity = (InvestmentAllocationEntity) this.L$1;
            ResultKt.throwOnFailure(obj);
            this.L$0 = recommendationReviewState;
            this.L$1 = investmentAllocationEntity;
            this.label = 2;
            updateInvestmentStyle = this.this$0.updateInvestmentStyle(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(RecommendationReviewViewModel recommendationReviewViewModel, View view) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(recommendationReviewViewModel), null, null, new RecommendationReviewViewModel$onChangeActivityManaged$1$1$2$1(recommendationReviewViewModel, null), 3, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object onRecommendationReviewState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            onRecommendationReviewState = this.this$0.onRecommendationReviewState(new AnonymousClass1(this.this$0, this.$checked, null), this);
            if (onRecommendationReviewState == coroutine_suspended) {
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
