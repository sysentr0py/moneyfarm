package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.series.SeriesMapper;
import com.moneyfarm.data.publicApi.Series;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2 extends SuspendLambda implements Function1<Continuation<? super SeriesEntity>, Object> {
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, Continuation<? super PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2(this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super SeriesEntity> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        SeriesMapper seriesMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioHistoricalMarketValueSeries(this.$portfolioId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        seriesMapper = this.this$0.seriesMapper;
        return seriesMapper.mapFrom((Series) obj);
    }
}
