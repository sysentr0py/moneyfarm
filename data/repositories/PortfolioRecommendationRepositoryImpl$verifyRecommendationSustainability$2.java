package com.moneyfarm.data.repositories;

import androidx.compose.material.TextFieldImplKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsSustainability;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsSustainabilityEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2", f = "PortfolioRecommendationRepositoryImpl.kt", i = {}, l = {TextFieldImplKt.AnimationDuration}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PortfolioRecommendationsSustainabilityEntity>>, Object> {
    final /* synthetic */ String $recommendationId;
    int label;
    final /* synthetic */ PortfolioRecommendationRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2(PortfolioRecommendationRepositoryImpl portfolioRecommendationRepositoryImpl, String str, Continuation<? super PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRecommendationRepositoryImpl;
        this.$recommendationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2(this.this$0, this.$recommendationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends PortfolioRecommendationsSustainabilityEntity>> continuation) {
        return invoke2((Continuation<? super List<PortfolioRecommendationsSustainabilityEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<PortfolioRecommendationsSustainabilityEntity>> continuation) {
        return ((PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioRecommendationsSustainabilityEntity.Status status;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.verifyRecommendationSustainability(this.$recommendationId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<PortfolioRecommendationsSustainability.Item> items = ((PortfolioRecommendationsSustainability) obj).getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (PortfolioRecommendationsSustainability.Item item : items) {
            String modelPortfolioId = item.getModelPortfolioId();
            String sustainabilityStatus = item.getSustainabilityStatus();
            if (Intrinsics.areEqual(sustainabilityStatus, "in-line")) {
                status = PortfolioRecommendationsSustainabilityEntity.Status.InLine;
            } else {
                status = Intrinsics.areEqual(sustainabilityStatus, "not-in-line") ? PortfolioRecommendationsSustainabilityEntity.Status.NotInLine : PortfolioRecommendationsSustainabilityEntity.Status.Undefined;
            }
            arrayList.add(new PortfolioRecommendationsSustainabilityEntity(modelPortfolioId, status));
        }
        return arrayList;
    }
}
