package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.models.NotificationType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$2$loading$1", f = "VMPortfolioRecommendationPreview.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class VMPortfolioRecommendationPreview$getRecommendations$2$loading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $failed;
    final /* synthetic */ Function0<Unit> $onRetry;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step1Type;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step2Type;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step3Type;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step4Type;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$getRecommendations$2$loading$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Ref.ObjectRef<NotificationType> objectRef, Ref.ObjectRef<NotificationType> objectRef2, Ref.ObjectRef<NotificationType> objectRef3, Ref.BooleanRef booleanRef, Ref.ObjectRef<NotificationType> objectRef4, Function0<Unit> function0, Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$2$loading$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
        this.$step1Type = objectRef;
        this.$step2Type = objectRef2;
        this.$step3Type = objectRef3;
        this.$failed = booleanRef;
        this.$step4Type = objectRef4;
        this.$onRetry = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$getRecommendations$2$loading$1(this.this$0, this.$step1Type, this.$step2Type, this.$step3Type, this.$failed, this.$step4Type, this.$onRetry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$getRecommendations$2$loading$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object recommendations$keepLoading;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            recommendations$keepLoading = VMPortfolioRecommendationPreview.getRecommendations$keepLoading(this.this$0, this.$step1Type, this.$step2Type, this.$step3Type, this.$failed, this.$step4Type, this.$onRetry, this);
            if (recommendations$keepLoading == coroutine_suspended) {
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
