package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolioInstrument.HistoryMarketPriceMapperKt;
import com.moneyfarm.data.publicApi.HistoryMarketPrice;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2", f = "InstrumentRepositoryImpl.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends HistoryMarketPriceEntity>>, Object> {
    final /* synthetic */ String $frequency;
    final /* synthetic */ Long $from;
    final /* synthetic */ String $id;
    final /* synthetic */ Long $to;
    int label;
    final /* synthetic */ InstrumentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, Long l, Long l2, String str2, Continuation<? super InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2> continuation) {
        super(1, continuation);
        this.this$0 = instrumentRepositoryImpl;
        this.$id = str;
        this.$from = l;
        this.$to = l2;
        this.$frequency = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2(this.this$0, this.$id, this.$from, this.$to, this.$frequency, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends HistoryMarketPriceEntity>> continuation) {
        return invoke2((Continuation<? super List<HistoryMarketPriceEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<HistoryMarketPriceEntity>> continuation) {
        return ((InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getMfClientManager().getSeriesOfHistoryMarketPrice(this.$id, this.$from, this.$to, this.$frequency, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return HistoryMarketPriceMapperKt.mapToEntityList(((HistoryMarketPrice) obj).getValues());
    }
}
