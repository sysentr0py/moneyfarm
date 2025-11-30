package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.PromoFreeFeesMapper;
import com.moneyfarm.data.publicApi.trading.PromoFreeFees;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$getPromoFreeFees$2", f = "TradingRepositoryImpl.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$getPromoFreeFees$2 extends SuspendLambda implements Function1<Continuation<? super PromoFreeFeesEntity>, Object> {
    final /* synthetic */ String $url;
    Object L$0;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$getPromoFreeFees$2(TradingRepositoryImpl tradingRepositoryImpl, String str, Continuation<? super TradingRepositoryImpl$getPromoFreeFees$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$getPromoFreeFees$2(this.this$0, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PromoFreeFeesEntity> continuation) {
        return ((TradingRepositoryImpl$getPromoFreeFees$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromoFreeFeesMapper promoFreeFeesMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        PromoFreeFeesMapper promoFreeFeesMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            promoFreeFeesMapper = this.this$0.promoFreeFeesMapper;
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.L$0 = promoFreeFeesMapper;
            this.label = 1;
            Object promoFreeFees = mfClientManagerDelegate.getPromoFreeFees(this.$url, this);
            if (promoFreeFees == coroutine_suspended) {
                return coroutine_suspended;
            }
            promoFreeFeesMapper2 = promoFreeFeesMapper;
            obj = promoFreeFees;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            promoFreeFeesMapper2 = (PromoFreeFeesMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return promoFreeFeesMapper2.mapFrom((PromoFreeFees) obj);
    }
}
