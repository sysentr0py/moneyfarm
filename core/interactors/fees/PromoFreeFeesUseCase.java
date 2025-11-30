package com.moneyfarm.core.interactors.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PromoFreeFeesUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PromoFreeFeesUseCase {
    public static final int $stable = 8;
    private final TradingRepository tradingRepository;

    public PromoFreeFeesUseCase(TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.tradingRepository = tradingRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Continuation<? super Either<? extends MfErrorEntity, PromoFreeFeesEntity>> continuation) {
        PromoFreeFeesUseCase$invoke$1 promoFreeFeesUseCase$invoke$1;
        int i;
        DefaultRaise defaultRaise;
        Throwable th;
        RaiseCancellationException e;
        Raise raise;
        if (continuation instanceof PromoFreeFeesUseCase$invoke$1) {
            promoFreeFeesUseCase$invoke$1 = (PromoFreeFeesUseCase$invoke$1) continuation;
            if ((promoFreeFeesUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                promoFreeFeesUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = promoFreeFeesUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = promoFreeFeesUseCase$invoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DefaultRaise defaultRaise2 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise3 = defaultRaise2;
                        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.IssuerPromoFreeFees())) {
                            defaultRaise3.raise(MfErrorEntity.EmptyError.INSTANCE);
                            throw new KotlinNothingValueException();
                        }
                        TradingRepository tradingRepository = this.tradingRepository;
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16822getPromoCashbackDataUrlJxLJQgU(), new MfSParam[0]);
                        promoFreeFeesUseCase$invoke$1.L$0 = defaultRaise2;
                        promoFreeFeesUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                        promoFreeFeesUseCase$invoke$1.L$2 = defaultRaise3;
                        promoFreeFeesUseCase$invoke$1.I$0 = 0;
                        promoFreeFeesUseCase$invoke$1.I$1 = 0;
                        promoFreeFeesUseCase$invoke$1.I$2 = 0;
                        promoFreeFeesUseCase$invoke$1.I$3 = 0;
                        promoFreeFeesUseCase$invoke$1.label = 1;
                        Object promoFreeFees = tradingRepository.getPromoFreeFees(m12700smithersCeaDx_A, promoFreeFeesUseCase$invoke$1);
                        if (promoFreeFees == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultRaise = defaultRaise2;
                        obj = promoFreeFees;
                        raise = defaultRaise3;
                    } catch (RaiseCancellationException e2) {
                        defaultRaise = defaultRaise2;
                        e = e2;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th2) {
                        defaultRaise = defaultRaise2;
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = promoFreeFeesUseCase$invoke$1.I$3;
                    int i3 = promoFreeFeesUseCase$invoke$1.I$2;
                    int i4 = promoFreeFeesUseCase$invoke$1.I$1;
                    int i5 = promoFreeFeesUseCase$invoke$1.I$0;
                    raise = (Raise) promoFreeFeesUseCase$invoke$1.L$2;
                    defaultRaise = (DefaultRaise) promoFreeFeesUseCase$invoke$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                PromoFreeFeesEntity promoFreeFeesEntity = (PromoFreeFeesEntity) raise.bind((Either) obj);
                defaultRaise.complete();
                return new Either.Right(promoFreeFeesEntity);
            }
        }
        promoFreeFeesUseCase$invoke$1 = new PromoFreeFeesUseCase$invoke$1(this, continuation);
        Object obj2 = promoFreeFeesUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = promoFreeFeesUseCase$invoke$1.label;
        if (i != 0) {
        }
        PromoFreeFeesEntity promoFreeFeesEntity2 = (PromoFreeFeesEntity) raise.bind((Either) obj2);
        defaultRaise.complete();
        return new Either.Right(promoFreeFeesEntity2);
    }
}
