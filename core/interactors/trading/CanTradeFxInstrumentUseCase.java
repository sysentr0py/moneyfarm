package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.interactor.UseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* compiled from: CanTradeFxInstrumentUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/CanTradeFxInstrumentUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "", "", "<init>", "()V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CanTradeFxInstrumentUseCase implements UseCase<Double, Boolean> {
    public static final int $stable = 0;

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(Double d, Continuation<? super Either<? extends MfErrorEntity, ? extends Boolean>> continuation) {
        return execute2(d, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) continuation);
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(Double d, Continuation<? super Either<? extends MfErrorEntity, Boolean>> continuation) {
        boolean z;
        if (d != null) {
            d.doubleValue();
            z = FeatureProviders.INSTANCE.isEnabled(new Feature.TradeAmountFxCurrency());
        } else {
            z = true;
        }
        return EitherKt.right(Boxing.boxBoolean(z));
    }
}
