package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updateTimeHorizon$2", f = "RecommendationReviewViewModel.kt", i = {0, 1, 1, 1}, l = {386, TypedValues.CycleType.TYPE_CURVE_FIT}, m = "invokeSuspend", n = {"state", "state", "enabledTimeHorizon", "notification"}, s = {"L$0", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$updateTimeHorizon$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$updateTimeHorizon$2(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$updateTimeHorizon$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$updateTimeHorizon$2 recommendationReviewViewModel$updateTimeHorizon$2 = new RecommendationReviewViewModel$updateTimeHorizon$2(this.this$0, continuation);
        recommendationReviewViewModel$updateTimeHorizon$2.L$0 = obj;
        return recommendationReviewViewModel$updateTimeHorizon$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$updateTimeHorizon$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f4, code lost:
    
        if (r4.emit(new com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState.TimeHorizon(r0.getSelectedTimeHorizon(), r0.getSupportedTimeHorizonYears(), r2, r10), r9) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0111, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010f, code lost:
    
        if (r10.emit(null, r9) == r1) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        ArrayList supportedTimeHorizonYears;
        Pair pair;
        MutableStateFlow mutableStateFlow2;
        RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (!SetsKt.setOf((Object[]) new ProductEntity[]{ProductEntity.PipDiscretionary, ProductEntity.SIPPDiscretionary, ProductEntity.SIPPDiscretionaryV2, ProductEntity.SIPPDiscretionaryV2FAD}).contains(recommendationReviewState.getProduct())) {
            List<TimeHorizonEntity> supportedTimeHorizonYears2 = recommendationReviewState.getSupportedTimeHorizonYears();
            if (!(supportedTimeHorizonYears2 instanceof Collection) || !supportedTimeHorizonYears2.isEmpty()) {
                Iterator<T> it = supportedTimeHorizonYears2.iterator();
                while (it.hasNext()) {
                    if (((TimeHorizonEntity) it.next()) instanceof TimeHorizonEntity.Undefined) {
                    }
                }
            }
            if (recommendationReviewState.getSelectedInvestmentStyle() == InvestmentStyleEntity.Cash) {
                List<TimeHorizonEntity> supportedTimeHorizonYears3 = recommendationReviewState.getSupportedTimeHorizonYears();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : supportedTimeHorizonYears3) {
                    if (obj2 instanceof TimeHorizonEntity.Short) {
                        arrayList.add(obj2);
                    }
                }
                supportedTimeHorizonYears = arrayList;
                pair = TuplesKt.to(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15947x5b04169d(), new MfSParam[0]));
            } else {
                supportedTimeHorizonYears = recommendationReviewState.getSupportedTimeHorizonYears();
                pair = null;
            }
            mutableStateFlow2 = this.this$0.uiStateTimeHorizonFlow;
            this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
            this.L$1 = SpillingKt.nullOutSpilledVariable(supportedTimeHorizonYears);
            this.L$2 = SpillingKt.nullOutSpilledVariable(pair);
            this.label = 2;
        }
        mutableStateFlow = this.this$0.uiStateTimeHorizonFlow;
        this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
        this.label = 1;
    }
}
