package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.None;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.interactor.UseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* compiled from: GetEtnAppropriatenessUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/GetEtnAppropriatenessUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Larrow/core/None;", "Lcom/moneyfarm/core/interactors/trading/EtnAppropriateness;", "<init>", "()V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Larrow/core/None;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetEtnAppropriatenessUseCase implements UseCase<None, EtnAppropriateness> {
    public static final int $stable = 0;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r3 == null) goto L16;
     */
    @Override // com.moneyfarm.domain.interactor.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(None none, Continuation<? super Either<? extends MfErrorEntity, ? extends EtnAppropriateness>> continuation) {
        EtnAppropriateness etnAppropriateness;
        EtnAppropriateness etnAppropriateness2;
        int i = 0;
        DefaultRaise defaultRaise = new DefaultRaise(false);
        try {
            DefaultRaise defaultRaise2 = defaultRaise;
            String str = (String) FeatureProviders.INSTANCE.getBehaviourValueOrNull(new Feature.XoEtnAppropriateness(), Reflection.getOrCreateKotlinClass(String.class));
            if (str != null) {
                EtnAppropriateness[] values = EtnAppropriateness.values();
                int length = values.length;
                while (true) {
                    if (i >= length) {
                        etnAppropriateness2 = null;
                        break;
                    }
                    etnAppropriateness2 = values[i];
                    EtnAppropriateness etnAppropriateness3 = etnAppropriateness2;
                    if (str != null && StringsKt.equals(str, etnAppropriateness3.getKey(), true)) {
                        break;
                    }
                    i++;
                }
                etnAppropriateness = etnAppropriateness2;
            }
            etnAppropriateness = EtnAppropriateness.ON;
            defaultRaise.complete();
            return new Either.Right(etnAppropriateness);
        } catch (RaiseCancellationException e) {
            defaultRaise.complete();
            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
        } catch (Throwable th) {
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
    }
}
