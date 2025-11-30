package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import com.salesforce.marketingcloud.push.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1", f = "VMPortfolioRecommendationPreview.kt", i = {0, 0, 0}, l = {TypedValues.CycleType.TYPE_PATH_ROTATE}, m = "invokeSuspend", n = {"$this$async", g.h, "$i$a$-let-VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes11.dex */
final class VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Theme> $availableThemes;
    final /* synthetic */ Ref.BooleanRef $failed;
    final /* synthetic */ List<VMPortfolioRecommendationPreview.PortfolioModelParam> $models;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1(List<VMPortfolioRecommendationPreview.PortfolioModelParam> list, VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, List<Theme> list2, Ref.BooleanRef booleanRef, Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1> continuation) {
        super(2, continuation);
        this.$models = list;
        this.this$0 = vMPortfolioRecommendationPreview;
        this.$availableThemes = list2;
        this.$failed = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1 vMPortfolioRecommendationPreview$getRecommendations$2$2$low$1 = new VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1(this.$models, this.this$0, this.$availableThemes, this.$failed, continuation);
        vMPortfolioRecommendationPreview$getRecommendations$2$2$low$1.L$0 = obj;
        return vMPortfolioRecommendationPreview$getRecommendations$2$2$low$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object recommendations$getRecommendation;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = this.$models.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (((VMPortfolioRecommendationPreview.PortfolioModelParam) obj2).getStatus() == Portfolio.Suitability.SuitableLowerRisk) {
                    break;
                }
            }
            final VMPortfolioRecommendationPreview.PortfolioModelParam portfolioModelParam = (VMPortfolioRecommendationPreview.PortfolioModelParam) obj2;
            if (portfolioModelParam != null) {
                final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = this.this$0;
                final List<Theme> list = this.$availableThemes;
                final Ref.BooleanRef booleanRef = this.$failed;
                String modelPortfolioId = portfolioModelParam.getModelPortfolioId();
                Function2 function2 = new Function2() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit invokeSuspend$lambda$3$lambda$1;
                        invokeSuspend$lambda$3$lambda$1 = VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1.invokeSuspend$lambda$3$lambda$1(VMPortfolioRecommendationPreview.this, portfolioModelParam, list, (ModelPortfolioEntity) obj3, (ModelPortfolioEntity.ExpectedPerformances) obj4);
                        return invokeSuspend$lambda$3$lambda$1;
                    }
                };
                Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$3$lambda$2;
                        invokeSuspend$lambda$3$lambda$2 = VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1.invokeSuspend$lambda$3$lambda$2(Ref.BooleanRef.this);
                        return invokeSuspend$lambda$3$lambda$2;
                    }
                };
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(portfolioModelParam);
                this.I$0 = 0;
                this.label = 1;
                recommendations$getRecommendation = VMPortfolioRecommendationPreview.getRecommendations$getRecommendation(vMPortfolioRecommendationPreview, modelPortfolioId, function2, function0, this);
                if (recommendations$getRecommendation == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.setPortfolioPreviewStateRiskLow(null);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3$lambda$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, VMPortfolioRecommendationPreview.PortfolioModelParam portfolioModelParam, List list, ModelPortfolioEntity modelPortfolioEntity, ModelPortfolioEntity.ExpectedPerformances expectedPerformances) {
        vMPortfolioRecommendationPreview.setPortfolioPreviewStateRiskLow(vMPortfolioRecommendationPreview.map(modelPortfolioEntity, PortfolioRisk.Low, expectedPerformances, portfolioModelParam.getCovipRiskComparison(), list));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3$lambda$2(Ref.BooleanRef booleanRef) {
        booleanRef.element = true;
        return Unit.INSTANCE;
    }
}
