package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsSustainabilityEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1", f = "VMPortfolioRecommendationPreview.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PortfolioRecommendationsSustainabilityEntity>>, Object> {
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PortfolioRecommendationsSustainabilityEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<PortfolioRecommendationsSustainabilityEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PortfolioRecommendationsSustainabilityEntity>> continuation) {
        return ((VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String recommendationId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PortfolioRecommendationRepository recommendationRepository = this.this$0.getRecommendationRepository();
            recommendationId = this.this$0.getRecommendationId();
            this.label = 1;
            obj = recommendationRepository.verifyRecommendationSustainability(recommendationId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object orNull = ((Either) obj).getOrNull();
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = this.this$0;
        List<PortfolioRecommendationsSustainabilityEntity> list = (List) orNull;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        vMPortfolioRecommendationPreview.setSustainabilityStatuses(list);
        return orNull;
    }
}
