package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.interactor.UseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShouldShowEtnAlertUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/ShouldShowEtnAlertUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "", "<init>", "()V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ShouldShowEtnAlertUseCase implements UseCase<DetailedInstrumentEntity, Boolean> {
    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(DetailedInstrumentEntity detailedInstrumentEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends Boolean>> continuation) {
        return execute2(detailedInstrumentEntity, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) continuation);
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(final DetailedInstrumentEntity detailedInstrumentEntity, Continuation<? super Either<? extends MfErrorEntity, Boolean>> continuation) {
        if (detailedInstrumentEntity == null) {
            return new Either.Right(Boxing.boxBoolean(false));
        }
        Boolean bool = (Boolean) detailedInstrumentEntity.getDetails().asEtpDetail(new Function1() { // from class: com.moneyfarm.domain.interactor.trading.ShouldShowEtnAlertUseCase$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean execute$lambda$0;
                execute$lambda$0 = ShouldShowEtnAlertUseCase.execute$lambda$0(DetailedInstrumentEntity.this, (DetailedInstrumentEntity.Detail.Etp) obj);
                return Boolean.valueOf(execute$lambda$0);
            }
        });
        return new Either.Right(Boxing.boxBoolean(bool != null ? bool.booleanValue() : false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$0(DetailedInstrumentEntity detailedInstrumentEntity, DetailedInstrumentEntity.Detail.Etp detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        return detail.getEtpType() == DetailedInstrumentEntity.EtpType.NOTE && detailedInstrumentEntity.getComplexityClassification() == DetailedInstrumentEntity.Complexity.COMPLEX;
    }
}
