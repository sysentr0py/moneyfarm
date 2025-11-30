package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: RecurringOrderDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a:\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00020\u0001*\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2", f = "RecurringOrderDetailsViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH}, m = "invokeSuspend", n = {"$this$coroutineScope", "marketFeesResult", "tradingFeesResult", "tradingRulesResult", "$this$coroutineScope", "marketFeesResult", "tradingFeesResult", "tradingRulesResult", "$this$coroutineScope", "marketFeesResult", "tradingFeesResult", "tradingRulesResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
final class RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends Either<? extends MfErrorEntity, ? extends MarketFeesEntity>, ? extends Either<? extends MfErrorEntity, ? extends TradingFeesEntity>, ? extends Either<? extends MfErrorEntity, ? extends InstrumentTradingRulesEntity>>>, Object> {
    final /* synthetic */ TradingRecurringOrderEntity $recurringOrder;
    final /* synthetic */ TradingRepository $this_getFeesAndTradingRules;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2(TradingRepository tradingRepository, TradingRecurringOrderEntity tradingRecurringOrderEntity, Continuation<? super RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2> continuation) {
        super(2, continuation);
        this.$this_getFeesAndTradingRules = tradingRepository;
        this.$recurringOrder = tradingRecurringOrderEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2 recurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2 = new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2(this.$this_getFeesAndTradingRules, this.$recurringOrder, continuation);
        recurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2.L$0 = obj;
        return recurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends Either<? extends MfErrorEntity, ? extends MarketFeesEntity>, ? extends Either<? extends MfErrorEntity, ? extends TradingFeesEntity>, ? extends Either<? extends MfErrorEntity, ? extends InstrumentTradingRulesEntity>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<? extends Either<? extends MfErrorEntity, MarketFeesEntity>, ? extends Either<? extends MfErrorEntity, TradingFeesEntity>, ? extends Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<? extends Either<? extends MfErrorEntity, MarketFeesEntity>, ? extends Either<? extends MfErrorEntity, TradingFeesEntity>, ? extends Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>>> continuation) {
        return ((RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0101  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        Deferred deferred;
        Deferred deferred2;
        Deferred deferred3;
        Object obj2;
        Object await;
        Object obj3;
        Object obj4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$marketFeesResult$1(this.$this_getFeesAndTradingRules, this.$recurringOrder, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1(this.$this_getFeesAndTradingRules, this.$recurringOrder, null), 3, null);
            async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1(this.$this_getFeesAndTradingRules, this.$recurringOrder, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
            this.L$2 = async$default2;
            this.L$3 = async$default3;
            this.label = 1;
            Object await2 = async$default.await(this);
            if (await2 != coroutine_suspended) {
                deferred = async$default;
                obj = await2;
                deferred2 = async$default2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj3 = this.L$5;
                obj4 = this.L$4;
                ResultKt.throwOnFailure(obj);
                return new Triple(obj4, obj3, obj);
            }
            obj2 = this.L$4;
            deferred3 = (Deferred) this.L$3;
            deferred2 = (Deferred) this.L$2;
            deferred = (Deferred) this.L$1;
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred3);
            this.L$4 = obj2;
            this.L$5 = obj;
            this.label = 3;
            await = deferred3.await(this);
            if (await != coroutine_suspended) {
                obj3 = obj;
                obj = await;
                obj4 = obj2;
                return new Triple(obj4, obj3, obj);
            }
            return coroutine_suspended;
        }
        async$default3 = (Deferred) this.L$3;
        Deferred deferred4 = (Deferred) this.L$2;
        Deferred deferred5 = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferred = deferred5;
        deferred2 = deferred4;
        deferred3 = async$default3;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$3 = deferred3;
        this.L$4 = obj;
        this.label = 2;
        Object await3 = deferred2.await(this);
        if (await3 != coroutine_suspended) {
            obj2 = obj;
            obj = await3;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred3);
            this.L$4 = obj2;
            this.L$5 = obj;
            this.label = 3;
            await = deferred3.await(this);
            if (await != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}
